package com.gmail.moeez.spring.ui.components.login;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.security.CustomRequestCache;
import com.gmail.moeez.spring.Configuration.security.SecurityUtils;
import com.gmail.moeez.spring.Configuration.TranslationProvider;
import com.gmail.moeez.spring.ui.components.forgorPasswordComponent.ForgotPasswordComponent;
import com.gmail.moeez.spring.ui.components.navigation.drawer.BrandExpression;
import com.gmail.moeez.spring.ui.views.Home;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.login.LoginOverlay;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;

import static java.lang.System.setProperty;

public class loginComponent extends LoginOverlay implements AfterNavigationObserver, BeforeEnterObserver{

    private loginComponent loginComponent;
    private LoginI18n I18n;

    public loginComponent() {
    }

    @Autowired
    public loginComponent(AuthenticationManager authenticationManager, CustomRequestCache requestCache) {
        this.I18n = createDefaultI18n();
        this.loginComponent = new loginComponent();
        this.loginComponent.setI18n(this.I18n);
        this.loginComponent.setTitle(new BrandExpression(getTranslation("main.ProjectName")));

        this.loginComponent.setForgotPasswordButtonVisible(false);
        this.loginComponent.addForgotPasswordListener(e->{
            UI.getCurrent().add(new ForgotPasswordComponent());
        });


        this.loginComponent.setOpened(true);
        this.loginComponent.setDescription(null);
        this.loginComponent.addLoginListener(e -> { //
            try {
                // try to authenticate with given credentials, should always return not null or throw an {@link AuthenticationException}
                final Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(e.getUsername(), e.getPassword())); //

                // if authentication was successful we will update the security context and redirect to the page requested first
                SecurityContextHolder.getContext().setAuthentication(authentication); //
                this.loginComponent.close(); //
//                String temp = requestCache.resolveRedirectUrl();
//				UI.getCurrent().navigate(requestCache.resolveRedirectUrl()); //
                secLog(UserAction.LOGIN, (User)SpringVaadinSession.getCurrent().getAttribute("User"));
                UI.getCurrent().navigate(Home.class); //

            } catch (AuthenticationException ex) { //
                // show default error message
                // Note: You should not expose any detailed information here like "username is known but password is wrong"
                // as it weakens security.
                this.loginComponent.setError(true);
//                this.loginComponent.getI18n().getErrorMessage().setMessage(ex.getMessage());
            }
        });
    }

    private LoginI18n createDefaultI18n() {
        setProperty("vaadin.i18n.provider", TranslationProvider.class.getName());

        final LoginI18n i18n = LoginI18n.createDefault();

        i18n.setHeader(new LoginI18n.Header());
//        i18n.getHeader().setTitle(getTranslation("Login.setTitle"));
//        i18n.getHeader().setDescription(getTranslation("Login.setDescription"));
        i18n.getForm().setUsername(getTranslation("Login.setUsername"));
        i18n.getForm().setSubmit(getTranslation("Login.setSubmit"));
        i18n.getForm().setPassword(getTranslation("Login.setPassword"));
        i18n.getForm().setForgotPassword(getTranslation("Login.setForgotPassword"));
        i18n.getErrorMessage().setTitle(getTranslation("Login.setErrorMessageTitle"));
        i18n.getErrorMessage()
                .setMessage(getTranslation("Login.setErrorMessage"));
//        i18n.setAdditionalInformation("");
        return i18n;
    }

    public LoginI18n getI18n() {
        return I18n;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        if (SecurityUtils.isUserLoggedIn()) {
            event.forwardTo(Home.class);
        } else {
            setOpened(true);
        }
    }

    @Override
    public void afterNavigation(AfterNavigationEvent event) {
        setError(
                event.getLocation().getQueryParameters().getParameters().containsKey(
                        "error"));
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}