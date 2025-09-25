package com.gmail.moeez.spring.Configuration;

import com.gmail.moeez.spring.services.RequestHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class URLConfiguration
{
    @Autowired
    public URLConfiguration(@Value("${openapi.URL}") String openapi,@Value("${middleware.URL}") String middleware) {
        System.out.println("================== " + openapi + "================== ");
        System.out.println("================== " + middleware + "================== ");

        System.out.println("Application Version : " + "1.8.100.100"); //Oops respcode handling


        RequestHandler.rawopenapi = openapi;
        RequestHandler.rawmiddleware = middleware;
//        RequestHandler.openapi = openapi;
    }
}
