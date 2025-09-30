package com.gmail.moeez.spring.ui.views.SystemConfiguration;


import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Samreen Koondhar on 29/09/2025.
 */
public class SystemConfigurationFilter {

    private String identifierFilter = null;

    public Binder<SystemConfigurationFilter> binder = null;

    public SystemConfigurationFilter() {
        this.binder = new Binder<>();
    }

    public String getIdentifierFilter() {
        return identifierFilter;
    }

    public void setIdentifierFilter(String identifierFilter) {
        this.identifierFilter = identifierFilter;
    }

    public Binder<SystemConfigurationFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<SystemConfigurationFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "SystemConfigurationFilter{" +
                "identifierFilter=" + identifierFilter +
                '}';
    }

}