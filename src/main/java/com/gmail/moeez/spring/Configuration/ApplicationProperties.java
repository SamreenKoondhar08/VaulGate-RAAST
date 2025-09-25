package com.gmail.moeez.spring.Configuration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApplicationProperties {
    InputStream inputStream ;
    Properties prop;

    public ApplicationProperties() {
        inputStream = getClass().getClassLoader().getResourceAsStream("application.properties");
        prop = new Properties();
        try {
            prop.load(inputStream);
            inputStream.close();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

    public String getPropertyValue(String property) throws IOException {
            return prop.getProperty(property);
    }
}
