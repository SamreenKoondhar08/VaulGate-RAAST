package com.gmail.moeez.spring.Configuration.SessionManagement.New;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.Configuration.security.SecurityUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.session.SessionInformationExpiredEvent;
import org.springframework.security.web.session.SessionInformationExpiredStrategy;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import java.io.IOException;

//@Component("expiredSessionHandling")
public class ExpiredSessionHandling implements SessionInformationExpiredStrategy {

    @Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;

    @Override
    public void onExpiredSessionDetected(SessionInformationExpiredEvent sessionInformationExpiredEvent) throws IOException, ServletException {
        if (SecurityUtils.isUserLoggedIn() && sessionInformationExpiredEvent != null){
            System.out.println("/////////////////////////////////\nLogging Out User: "+ ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername() + "\n/////////////////////////////////");
            this.generalUserManagementImplementation.logoutUser(((User) sessionInformationExpiredEvent.getRequest().getSession().getAttribute("User")));
            SpringVaadinSession.getCurrent().getSession().invalidate();
            UI.getCurrent().getPage().executeJavaScript("window.location.href=''");

            //Default
            sessionInformationExpiredEvent.getRequest().getSession().removeAttribute("user");
        }

    }
}
