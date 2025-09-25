package com.gmail.moeez.spring.Configuration.SessionManagement;

import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.spring.boot.internal.VaadinServletConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;


//@SpringComponent
//@ConfigurationProperties(
//        prefix = "vaadin.servlet"
//)
public class CustomVaadinServletConfigurationProperties extends VaadinServletConfigurationProperties {
    private boolean productionMode = true;
    private int resourceCacheTime = 3600;
    private int heartbeatInterval = 20;
    private boolean closeIdleSessions = true;
    private String resources = null;
    private String urlMapping = null;

    public CustomVaadinServletConfigurationProperties() {
    }

    public boolean isProductionMode() {
        return this.productionMode;
    }

    public int getResourceCacheTime() {
        return this.resourceCacheTime;
    }

    public int getHeartbeatInterval() {
        return this.heartbeatInterval;
    }

    public boolean isCloseIdleSessions() {
        return this.closeIdleSessions;
    }

    public String getResources() {
        return this.resources;
    }

    public String getUrlMapping() {
        return this.urlMapping;
    }

    public void setProductionMode(boolean productionMode) {
        this.productionMode = productionMode;
    }

    public void setResourceCacheTime(int resourceCacheTime) {
        this.resourceCacheTime = resourceCacheTime;
    }

    public void setHeartbeatInterval(int heartbeatInterval) {
        this.heartbeatInterval = heartbeatInterval;
    }

    public void setCloseIdleSessions(boolean closeIdleSessions) {
        this.closeIdleSessions = closeIdleSessions;
    }

    public void setResources(String resources) {
        this.resources = resources;
    }

    public void setUrlMapping(String urlMapping) {
        this.urlMapping = urlMapping;
    }

}
