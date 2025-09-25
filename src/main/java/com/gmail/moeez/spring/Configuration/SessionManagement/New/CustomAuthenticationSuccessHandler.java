package com.gmail.moeez.spring.Configuration.SessionManagement.New;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

//@ComponentScan
//@Component("customAuthenticationSuccessHandler")
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

//    @Autowired
//    ActiveUserStore activeUserStore;

    @Autowired
    UserService userService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {

        HttpSession session = request.getSession(false);
        try {
            if (session != null) {
                User requestUser = this.userService.authenticate(authentication.getName(), authentication.getCredentials().toString(), request.getRemoteAddr());
//                LoggedUser user = new LoggedUser(requestUser, activeUserStore);
//                session.setAttribute("user", user);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}