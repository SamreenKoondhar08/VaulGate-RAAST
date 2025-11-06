package com.gmail.moeez.spring.Configuration.security;

import com.beust.jcommander.internal.Lists;
import com.gmail.moeez.spring.Backend.Models.*;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserPwdPolicyImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.DisabledUserException;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.EncryptionException;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.ExpiredUserException;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.UserService;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.UserManagement.Users.ForcefullyChangePasswordDialog;
import com.gmail.moeez.spring.services.RequestHandler;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.server.*;
import com.vaadin.flow.spring.SpringVaadinSession;
import com.vaadin.flow.spring.annotation.VaadinSessionScope;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AccountStatusException;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.stereotype.Component;

import javax.security.auth.login.LoginException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

@Component
    public class CustomAuthenticationProvider implements AuthenticationProvider, LogoutHandler {        //, AuthenticationSuccessHandler, LogoutSuccessHandler

    @Autowired
    UserService userService;

    @Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;

    @Autowired
    private SecurityLogImplementation securityLogImplementation;

    private MyLogger Logger = MyLogger.getLogger(CustomAuthenticationProvider.class);
    public static final Map<User, List<VaadinSession>> LOGINED_SESSIONS = new HashMap<>();
    private User user;

//    private RequestHandler requestHandler;
    public CustomAuthenticationProvider(UserService userService) {
        this.userService = userService;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {

        try {
            this.user = this.userService.authenticate(authentication.getName(), authentication.getCredentials().toString(), SpringVaadinSession.getCurrent().getBrowser().getAddress());
            makeSessionAttributes(user);

            if (user != null) {
                Logger.info("Logged in User: "+ ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());
                showPasswordExpiryReminder(user);
                return new UsernamePasswordAuthenticationToken(
                        authentication.getName(), authentication.getCredentials(), new ArrayList<>());
            }
        }

        catch(ExpiredUserException expiredUserException){
            Logger.error("Expired User Exception. Username: " + authentication.getName());
            ForcefullyChangePasswordDialog forcefullyChangePasswordDialog = new ForcefullyChangePasswordDialog(this.userService.userRepositoryImplementation.findUserByUsername(authentication.getName()), this.userService.userRepositoryImplementation, this.userService.userPwdPolicyImplementation, this.securityLogImplementation);
            forcefullyChangePasswordDialog.setOpened(true);
        }catch(LoginException e){
            Logger.error("Login Authentication Error. Username: "+ authentication.getName() +"\n" + e.getMessage() != null ? e.getMessage() : "");
        }catch(DisabledUserException e){
            Logger.error("Disabled User Exception. Username: " + authentication.getName());
        }catch(EncryptionException e){
            Logger.error("Encryption Exception. Username: " + authentication.getName());
        }catch (Exception e) {
            Logger.error("General Authentication Error: \n" + ExceptionUtils.getStackTrace(e));
            UI.getCurrent().close();
        }


        return null;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }


    @Override
    public void logout(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Authentication authentication) {
        HttpSession session = httpServletRequest.getSession();
        if (SecurityUtils.isUserLoggedIn() && session != null){
            Logger.info("Logging Out User: "+ ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());
            this.generalUserManagementImplementation.logoutUser(((User) session.getAttribute("User")));
            SpringVaadinSession.getCurrent().getSession().invalidate();
            UI.getCurrent().getPage().executeJavaScript("window.location.href=''");

            //Default
            session.removeAttribute("User");
        }
    }

    public void showPasswordExpiryReminder(User user){
        if((Boolean)SpringVaadinSession.getCurrent().getAttribute("ShowPasswordExpiryReminder") != null && (Boolean)SpringVaadinSession.getCurrent().getAttribute("ShowPasswordExpiryReminder")){
            Logger.error("Password Expiry Reminder. Username: " + user.getUsername());
            clickableNotificationComponent();
        }
    }

    public void clickableNotificationComponent(){
        Dialog dialog = new Dialog();
        dialog.setHeight("100px");
        dialog.setWidth("610px");
        dialog.setCloseOnEsc(true);
        dialog.setCloseOnOutsideClick(true);
        dialog.setOpened(true);

        H4 h4 = new H4("Alert");
        Button button = UIUtils.createErrorPrimaryButton("You password will be expired in near future. Click here to update password.", VaadinIcon.EDIT);
        button.addClickListener(event -> {
            ForcefullyChangePasswordDialog forcefullyChangePasswordDialog = new ForcefullyChangePasswordDialog(this.userService.userRepositoryImplementation.findUserByUsername(user.getUsername()), this.userService.userRepositoryImplementation, this.userService.userPwdPolicyImplementation, this.securityLogImplementation);
            forcefullyChangePasswordDialog.setOpened(true);
            dialog.setOpened(false);
        });

        dialog.add(h4, button);
    }


    private void makeSessionAttributes(User user){
        SpringVaadinSession.getCurrent().setAttribute("User", user);
        SpringVaadinSession.getCurrent().setAttribute("language", Locale.ENGLISH);
        SpringVaadinSession.getCurrent().setAttribute("SecurityLogImplementation", this.securityLogImplementation);
//        if(user.getId() != null){
            if(LOGINED_SESSIONS.get(user) != null){
                LOGINED_SESSIONS.get(user).add(VaadinSession.getCurrent());
            }else{
                LOGINED_SESSIONS.put(user , Lists.newArrayList(VaadinSession.getCurrent()));
            }
//        }
    }

}