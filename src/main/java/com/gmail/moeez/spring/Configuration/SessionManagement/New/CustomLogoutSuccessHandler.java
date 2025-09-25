package com.gmail.moeez.spring.Configuration.SessionManagement.New;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.Configuration.security.SecurityUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

//@ComponentScan
//@Component("customLogoutSuccessHandler")
public class CustomLogoutSuccessHandler implements LogoutSuccessHandler {
    @Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;

    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        HttpSession session = request.getSession();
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
