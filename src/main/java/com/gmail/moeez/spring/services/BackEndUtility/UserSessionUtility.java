package com.gmail.moeez.spring.services.BackEndUtility;

import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.AccessService;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Service;

@ComponentScan
@Service
public class UserSessionUtility {

//    @PersistenceContext
//    private EntityManager entityManager;

    @Autowired
    GeneralUserManagementImplementation generalUserManagementImplementation;


    public UserSessionUtility() {
    }

    public UserSessionUtility(GeneralUserManagementImplementation generalUserManagementImplementation) {
        this.generalUserManagementImplementation = generalUserManagementImplementation;
    }

    public static Boolean checkUserHasPermission(Access access){
//        if(SpringVaadinSession.getCurrent().getAttribute("AllowedPermissions") != null && access != null) {
//            return AccessService.hasPermission(((byte[]) SpringVaadinSession.getCurrent().getAttribute("AllowedPermissions")), access);
//        }

        if(SpringVaadinSession.getCurrent().getAttribute("User") != null && access != null) {
            return AccessService.hasPermission(((User) SpringVaadinSession.getCurrent().getAttribute("User")).getAllAllowedPermissions(), access);
        }

        return false;
    }

    public static Boolean checkUserHasPermission(Access access, User user){
        if(user != null && access != null) {
            return AccessService.hasPermission(user.getAllAllowedPermissions(), access);
        }
        return false;
    }

    public Integer logoutUser(User user){
        return this.generalUserManagementImplementation.logoutUser(user);
    }

//    public void logoutUser(User currentUser){
//        Integer temp = entityManager.createQuery("update User user set user.logged = '0' where user = :currentUser").executeUpdate();
//        System.out.println(temp);
//        //        return this.generalUserManagementImplementation.logoutUser(user);
//    }

}
