package com.gmail.moeez.spring;


import com.gmail.moeez.spring.Configuration.SessionManagement.New.ActiveUserStore;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;

import java.util.Collections;

/**
 * The entry point of the Spring Boot application.
 */
//@UIScope
@SpringBootApplication
//@PropertySources({
//        @PropertySource("classpath:application.properties"),
//        @PropertySource("classpath:portalProperties.properties")
//})
public class Application extends SpringBootServletInitializer  {

    public static void main(String[] args) {

       // ******When we run it locally, we will use this code.
       Access.init();
     SpringApplication.run(Application.class, args);


     //***** when we deploy it, we will use this one and comment out the above code.
//        SpringApplication.run(Application.class, args);
//
//        SpringApplication app = new SpringApplication(Application.class);
//
//        // Set external config location (folder or specific file)
//        app.setDefaultProperties(
//                Collections.singletonMap("spring.config.location", "file:application.properties")
//        );


//        app.run(args);
    }


//    @Bean
//    public CustomApplicationServlet1 customSessionServlet() {
//        return new CustomApplicationServlet1(this.generalUserManagementImplementation);
//    }


    //Somewhat Working
//    @Bean
//    public SessionDestroy2 customSessionServlet() {
//        return new SessionDestroy2();
//    }

    //Somewhat Working
//    @Bean
//    public SessionDestroy4 customSessionServlet() {
//        return new SessionDestroy4();
//    }

    //	Spring Class for session maintainence
//    @Bean
//    public SessionRegistry sessionRegistry() {
//        return new SessionRegistryImpl();
//    }

    @Bean
    public ActiveUserStore activeUserStore(){
        return new ActiveUserStore();
    }


//    @Bean
//    public SessionDestroy3 customSessionServlet() {
//        return new SessionDestroy3();
//    }


//    @Bean
//    public LogoutSuccessHandler logoutSuccessHandler() {
//        return new CustomLogoutSuccessHandler();
//    }
////
//    @Bean
//    public AuthenticationSuccessHandler loginSuccessHandler() {
//        return new CustomAuthenticationSuccessHandler();
//    }

//    @Bean
//	public SessionInformationExpiredStrategy expiredSessionHandling() {
//		return new ExpiredSessionHandling();
//	}

}
