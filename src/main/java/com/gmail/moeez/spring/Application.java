package com.gmail.moeez.spring;

import com.gmail.moeez.spring.Configuration.SessionManagement.New.ActiveUserStore;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;

/**
 * The entry point of the Spring Boot application.
 */
@SpringBootApplication
public class Application extends SpringBootServletInitializer {

    public static void main(String[] args) {
        // Works for BOTH local and production - no need to comment/uncomment anything
        Access.init();
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public ActiveUserStore activeUserStore() {
        return new ActiveUserStore();
    }
}