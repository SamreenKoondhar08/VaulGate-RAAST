package com.gmail.moeez.spring.Configuration.AutoLogout;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SimpleUrlLogoutSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Configuration
@ComponentScan
@Component
public class SpringAutoLogout  extends SimpleUrlLogoutSuccessHandler {
    @Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;

//    public SpringAutoLogout() {
//        completeLogout();
//    }


    //    public SpringAutoLogout(GeneralUserManagementImplementation generalUserManagementImplementation) {
//        this.generalUserManagementImplementation = generalUserManagementImplementation;
//    }

    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response,
                                Authentication authentication) throws IOException, ServletException {
        System.out.println("Entered Logout Success");

        if (authentication != null) {
            System.out.println("/////////////////////////////////\nDestroying Session Started\nLogging Out User: "+ ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername() + "\n/////////////////////////////////");
            this.generalUserManagementImplementation.logoutUser(((User) SpringVaadinSession.getCurrent().getAttribute("User")));
            SecurityContextHolder.getContext().getAuthentication().setAuthenticated(false);
            SpringVaadinSession.getCurrent().getSession().invalidate();
            UI.getCurrent().getPage().executeJavaScript("window.location.href=''");        }

//        setDefaultTargetUrl("/login");
        super.onLogoutSuccess(request, response, authentication);
    }

    public void completeLogout(){
        System.out.println("/////////////////////////////////\nDestroying Session Started\nLogging Out User: "+ ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername() + "\n/////////////////////////////////");
        this.generalUserManagementImplementation.logoutUser(((User) SpringVaadinSession.getCurrent().getAttribute("User")));
        SecurityContextHolder.getContext().getAuthentication().setAuthenticated(false);
        SpringVaadinSession.getCurrent().getSession().invalidate();
        UI.getCurrent().getPage().executeJavaScript("window.location.href=''");
    }


}
