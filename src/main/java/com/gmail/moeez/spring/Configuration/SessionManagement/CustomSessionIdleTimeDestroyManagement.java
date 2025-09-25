package com.gmail.moeez.spring.Configuration.SessionManagement;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.SecurityUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.server.ServiceInitEvent;
import com.vaadin.flow.server.VaadinServiceInitListener;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.server.VaadinSessionState;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CustomSessionIdleTimeDestroyManagement implements VaadinServiceInitListener {

    @Value("${heartbeatInterval}")
    private Long heartbeatInterval;

    @Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;

    protected MyLogger Logger = MyLogger.getLogger(CustomSessionIdleTimeDestroyManagement.class);

    public CustomSessionIdleTimeDestroyManagement(GeneralUserManagementImplementation generalUserManagementImplementation) {
        this.generalUserManagementImplementation = generalUserManagementImplementation;
    }

    @Override
    public void serviceInit(ServiceInitEvent serviceInitEvent) {

        /*
        This listener checks if session is valid
        on EVERY CLICK EVENT, and works on idle time allowed between requests
         */
        serviceInitEvent.getSource().addUIInitListener(uiInitEvent -> {
            final UI ui = uiInitEvent.getUI();
            ui.addBeforeEnterListener(this::destroySessionIfTimeout);
        });



    }

    private void destroySessionIfTimeout(BeforeEnterEvent event) {
        try {
            if(     SecurityUtils.isUserLoggedIn()
                    && ((User) SpringVaadinSession.getCurrent().getAttribute("User")) != null
                    && !isSessionActive(SpringVaadinSession.getCurrent())
            ){
                SecurityContextHolder.getContext().getAuthentication().setAuthenticated(false);
                Logger.info("Logging out Idle", ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());
                SpringVaadinSession.getCurrent().getSession().invalidate();
                UI.getCurrent().getPage().executeJavaScript("window.location.href=''");
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    private boolean isSessionActive(VaadinSession session) {
        if (session.getState() == VaadinSessionState.OPEN && session.getSession() != null) {
            if(session.getSession().getCreationTime() == session.getSession().getLastAccessedTime()){
                return true;
            }

            Long now = System.currentTimeMillis();
            Long timeout = 1000 * this.getUidlRequestTimeout();

            return now - session.getSession().getLastAccessedTime() < timeout;
        } else {
            return false;
        }
    }

    private Long getUidlRequestTimeout() {
        Long heartBeat = 2000L;
        try{
//            heartBeat = Long.parseLong((new ApplicationProperties()).getPropertyValue("heartbeatInterval"));
            heartBeat = this.heartbeatInterval;
        }catch(Exception e){
            e.printStackTrace();
        }

        return heartBeat;
    }
}
