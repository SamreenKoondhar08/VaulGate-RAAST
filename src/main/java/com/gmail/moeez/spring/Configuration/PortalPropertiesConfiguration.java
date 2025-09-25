package com.gmail.moeez.spring.Configuration;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PropertiesLoaderUtils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


//@Configuration
//@ComponentScan
//@PropertySource("classpath:application-portal.properties")
public class PortalPropertiesConfiguration {
    InputStream inputStream ;
    Properties prop;

    public PortalPropertiesConfiguration() {
        try{
        Resource resource = new ClassPathResource("/application-portal.properties");
        Properties props = PropertiesLoaderUtils.loadProperties(resource);
        }catch(Exception e){
            e.printStackTrace();
        }

    }

    public String getPropertyValue(String property) throws IOException {
            return prop.getProperty(property);
    }
}
