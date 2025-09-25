package com.gmail.moeez.spring.Configuration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PortalProperties {
    InputStream inputStream ;
    Properties prop;

    public PortalProperties() {
        inputStream = getClass().getClassLoader().getResourceAsStream("application-portal.properties");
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
