package com.gmail.moeez.spring.ui.views.SDC.MWSDCSession;

import com.vaadin.flow.data.binder.Binder;

public class MWSDCSessionFilters {

    private String usernameFilter = null;
    private String emailaddressFilter = null;
    private String businessnameFilter = null;
    private String sdcidFilter = null;
    private String sdccodeFilter = null;
    private String mobilenumberFilter = null;
    private String token = null;

    public Binder<MWSDCSessionFilters> binder;

    public MWSDCSessionFilters() {
        this.binder = new Binder<>();
    }

    public String getUsernameFilter() {
        return usernameFilter;
    }

    public void setUsernameFilter(String usernameFilter) {
        this.usernameFilter = usernameFilter;
    }

    public String getEmailaddressFilter() {
        return emailaddressFilter;
    }

    public void setEmailaddressFilter(String emailaddressFilter) {
        this.emailaddressFilter = emailaddressFilter;
    }

    public String getBusinessnameFilter() {
        return businessnameFilter;
    }

    public void setBusinessnameFilter(String businessnameFilter) {
        this.businessnameFilter = businessnameFilter;
    }

    public String getSdcidFilter() {
        return sdcidFilter;
    }

    public void setSdcidFilter(String sdcidFilter) {
        this.sdcidFilter = sdcidFilter;
    }

    public String getSdccodeFilter() {
        return sdccodeFilter;
    }

    public void setSdccodeFilter(String sdccodeFilter) {
        this.sdccodeFilter = sdccodeFilter;
    }

    public String getMobilenumberFilter() {
        return mobilenumberFilter;
    }

    public void setMobilenumberFilter(String mobilenumberFilter) {
        this.mobilenumberFilter = mobilenumberFilter;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    @Override
    public String toString() {
        return "MWSDCSessionFilters{" +
                "usernameFilter='" + usernameFilter + '\'' +
                ", emailaddressFilter='" + emailaddressFilter + '\'' +
                ", businessnameFilter='" + businessnameFilter + '\'' +
                ", sdcidFilter='" + sdcidFilter + '\'' +
                ", sdccodeFilter='" + sdccodeFilter + '\'' +
                ", mobilenumberFilter='" + mobilenumberFilter + '\'' +
                ", token='" + token + '\'' +
                '}';
    }

}
