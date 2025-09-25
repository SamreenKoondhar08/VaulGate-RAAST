package com.gmail.moeez.spring.Configuration.SessionManagement.New;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.Configuration.security.SecurityUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

//@ComponentScan
//@Component("customLogoutHandler")
public class CustomLogoutHandler extends SecurityContextLogoutHandler  {        //implements LogoutHandler
    @Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;

    @Override
    public void logout(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Authentication authentication) {
        HttpSession session = httpServletRequest.getSession();
        if (SecurityUtils.isUserLoggedIn() && session != null){
            System.out.println("/////////////////////////////////\nLogging Out User: "+ ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername() + "\n/////////////////////////////////");
            this.generalUserManagementImplementation.logoutUser(((User) session.getAttribute("User")));
            SpringVaadinSession.getCurrent().getSession().invalidate();
            UI.getCurrent().getPage().executeJavaScript("window.location.href=''");

            //Default
            session.removeAttribute("user");
        }
    }
}
