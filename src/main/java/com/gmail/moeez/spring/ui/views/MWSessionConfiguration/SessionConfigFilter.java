package com.gmail.moeez.spring.ui.views.MWSessionConfiguration;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

public class SessionConfigFilter {
    private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;
    private String sessionTimeMinFilter = null;
    private String idleTimeMinFilter = null;
    private String deviceBindingFilter = null;

    public Binder<SessionConfigFilter> binder = null;

    public SessionConfigFilter() {
        this.binder = new Binder<>();
    }

    public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
        return customerTypeEnumFilter;
    }

    public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public String getSessionTimeMinFilter() {
        return sessionTimeMinFilter;
    }

    public void setSessionTimeMinFilter(String sessionTimeMinFilter) {
        this.sessionTimeMinFilter = sessionTimeMinFilter;
    }

    public String getIdleTimeMinFilter() {
        return idleTimeMinFilter;
    }

    public void setIdleTimeMinFilter(String idleTimeMinFilter) {
        this.idleTimeMinFilter = idleTimeMinFilter;
    }

    public String getDeviceBindingFilter() {
        return deviceBindingFilter;
    }

    public void setDeviceBindingFilter(String deviceBindingFilter) {
        this.deviceBindingFilter = deviceBindingFilter;
    }

    public Binder<SessionConfigFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<SessionConfigFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "SessionConfigFilter{" +
                "customerTypeEnumFilter=" + customerTypeEnumFilter +
                ", sessionTimeMinFilter='" + sessionTimeMinFilter + '\'' +
                ", idleTimeMinFilter='" + idleTimeMinFilter + '\'' +
                ", deviceBindingFilter='" + deviceBindingFilter + '\'' +
                ", binder=" + binder +
                '}';
    }
}
