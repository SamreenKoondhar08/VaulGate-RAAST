package com.gmail.moeez.spring.Configuration.SessionManagement;

import com.beust.jcommander.internal.Lists;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.CustomAuthenticationProvider;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.server.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class CustomSessionDestroyManagement implements VaadinServiceInitListener, SessionDestroyListener, SessionInitListener {

    @Value("${mzServlet.globalIndividualSession.maxIntervalBeforeDestroy}")
    private Integer globalSessionTimeoutProperty;

    @Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;

    protected MyLogger Logger = MyLogger.getLogger(CustomSessionDestroyManagement.class);
    private static final Map<User, List<VaadinSession>> LOGINED_SESSIONS = new HashMap<>();

    public CustomSessionDestroyManagement(GeneralUserManagementImplementation generalUserManagementImplementation) {
        this.generalUserManagementImplementation = generalUserManagementImplementation;
    }

    @Override
    public void serviceInit(ServiceInitEvent serviceInitEvent) {
        serviceInitEvent.getSource().addSessionInitListener(this::sessionInit);
        serviceInitEvent.getSource().addSessionDestroyListener(this::sessionDestroy);
    }


    @Override
    public void sessionDestroy(SessionDestroyEvent sessionDestroyEvent) {
        if(((User)sessionDestroyEvent.getSession().getAttribute("User")) != null){
            if(CustomAuthenticationProvider.LOGINED_SESSIONS.get(((User)sessionDestroyEvent.getSession().getAttribute("User")))
                    .contains(sessionDestroyEvent.getSession())
            ){
                CustomAuthenticationProvider.LOGINED_SESSIONS.get(((User)sessionDestroyEvent.getSession().getAttribute("User")))
                        .remove(sessionDestroyEvent.getSession());
            }

        }

        if((User) sessionDestroyEvent.getSession().getAttribute("User") != null) {
            Logger.info("Logging out", ((User) sessionDestroyEvent.getSession().getAttribute("User")).getUsername());
            this.generalUserManagementImplementation.logoutUser((User) sessionDestroyEvent.getSession().getAttribute("User"));

//            Session is already destroyed, these lines wont work/ throw Exception
//            SpringVaadinSession.getCurrent().getSession().invalidate();
//            VaadinSession.getCurrent().getSession().invalidate();
//            sessionDestroyEvent.getSession().close();
//            UI.getCurrent().getPage().executeJavaScript("window.location.href=''");
        }
    }

    @Override
    public void sessionInit(SessionInitEvent sessionInitEvent) throws ServiceException {
//        if(((User)sessionInitEvent.getSession().getAttribute("User")) != null){
//            if(CustomAuthenticationProvider.LOGINED_SESSIONS.get(((User)sessionInitEvent.getSession().getAttribute("User"))) != null){
//                CustomAuthenticationProvider.LOGINED_SESSIONS.get(((User)sessionInitEvent.getSession().getAttribute("User"))).add(sessionInitEvent.getSession());
//            }else{
//                CustomAuthenticationProvider.LOGINED_SESSIONS.put(((User)sessionInitEvent.getSession().getAttribute("User")) , Lists.newArrayList(sessionInitEvent.getSession()));
//            }
//        }

//        Integer Temp = this.globalSessionTimeoutProperty * 60;
        sessionInitEvent.getSession().getSession().setMaxInactiveInterval(this.globalSessionTimeoutProperty * 60);
    }


    public static void destroyAllSessionsOfUser(User user){
        if(user != null && CustomAuthenticationProvider.LOGINED_SESSIONS.get(user) != null){
//            for(VaadinSession springVaadinSession : CustomAuthenticationProvider.LOGINED_SESSIONS.get(user)){
//                springVaadinSession.getSession().invalidate();
//            }
            for(int initializer = 0; initializer < CustomAuthenticationProvider.LOGINED_SESSIONS.get(user).size() ; initializer++){
                CustomAuthenticationProvider.LOGINED_SESSIONS.get(user).get(initializer).getSession().invalidate();
            }

        }
    }
}
