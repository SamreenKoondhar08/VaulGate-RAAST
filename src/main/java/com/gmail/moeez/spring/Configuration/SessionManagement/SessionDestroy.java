package com.gmail.moeez.spring.Configuration.SessionManagement;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.SessionDestroyEvent;
import com.vaadin.flow.server.SessionDestroyListener;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.security.core.context.SecurityContextHolder;

import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;


public class SessionDestroy {
    private GeneralUserManagementImplementation generalUserManagementImplementation;

    public SessionDestroy(GeneralUserManagementImplementation generalUserManagementImplementation) {
        this.generalUserManagementImplementation = generalUserManagementImplementation;
        sessionDestroy();
    }

    public void sessionDestroy() {
        System.out.println("/////////////////////////////////\nDestroying Session Started\nLogging Out User: "+ ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername() + "\n/////////////////////////////////");
        this.generalUserManagementImplementation.logoutUser(((User) SpringVaadinSession.getCurrent().getAttribute("User")));
        SecurityContextHolder.getContext().getAuthentication().setAuthenticated(false);
        SpringVaadinSession.getCurrent().getSession().invalidate();
        UI.getCurrent().getPage().executeJavaScript("window.location.href=''");
    }
}
