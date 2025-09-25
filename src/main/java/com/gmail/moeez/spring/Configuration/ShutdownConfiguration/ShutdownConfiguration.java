package com.gmail.moeez.spring.Configuration.ShutdownConfiguration;

import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.Configuration.ApplicationProperties;
import com.gmail.moeez.spring.Configuration.PortalProperties;
import com.gmail.moeez.spring.Configuration.security.CustomAuthenticationProvider;
import com.vaadin.flow.server.VaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.core.env.PropertiesPropertySource;
import org.springframework.stereotype.Component;

import javax.annotation.PreDestroy;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.ArrayList;
import java.util.List;

//@Configuration
//@ComponentScan
@Component
public class ShutdownConfiguration  {

//    protected MyLogger Logger = MyLogger.getLogger(ShutdownConfiguration.class);
//    protected MyLogger Logger = MyLogger.getLogger(ShutdownConfiguration.class);
//    protected MyLogger Logger ;


    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;

    public ShutdownConfiguration(GeneralUserManagementImplementation generalUserManagementImplementation) {
        this.generalUserManagementImplementation = generalUserManagementImplementation;
    }

    @PreDestroy
    public void preDestroy() {
        try {
//        Logger  =  MyLogger.getLogger(ShutdownConfiguration.class);

            if (this.entityManager.isOpen()) {
                System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX\nXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX\nXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX\nShutdown Started");
                System.out.println("Number of Users Logged out: "
//                                + this.generalUserManagementImplementation.logoutAllUsersOfThisApplication((new ApplicationProperties()).getPropertyValue("application.name"))
                                    + this.generalUserManagementImplementation.logoutAllUsers()
                );
                System.out.println("Shutdown Finished\nXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX\nXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX\nXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");

            }

//            if(CustomAuthenticationProvider.LOGINED_SESSIONS != null && CustomAuthenticationProvider.LOGINED_SESSIONS.values() != null) {
//                for (List<VaadinSession> vaadinSessionList : CustomAuthenticationProvider.LOGINED_SESSIONS.values()) {
//                    for (VaadinSession vaadinSession : vaadinSessionList) {
//                        vaadinSession.getSession().invalidate();
//                    }
//                }
//            }

            List<List<VaadinSession>> vaadinSessionList = new ArrayList<>(CustomAuthenticationProvider.LOGINED_SESSIONS.values());
            for(int initializer = 0 ; initializer < vaadinSessionList.size() ; initializer++ ){
                List<VaadinSession> vaadinSession = vaadinSessionList.get(initializer);
                for(int innerInitializer = 0 ; innerInitializer < vaadinSession.size() ; innerInitializer ++ ){
                    vaadinSession.get(innerInitializer).getSession().invalidate();
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
