package com.gmail.moeez.spring.ui.views.SDC.MWSDC;

import com.vaadin.flow.data.binder.Binder;

public class MWSDCFilters {
    private String usernameFilter = null;
    private String emailaddressFilter = null;
    private String businessnameFilter = null;
    private String sdcidFilter = null;
    private String sdccodeFilter = null;
    private String mobilenumberFilter = null;

    public Binder<MWSDCFilters> binder;

    public MWSDCFilters() {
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

    @Override
    public String toString() {
        return "MWSDCFilters{" +
                "usernameFilter='" + usernameFilter + '\'' +
                ", emailaddressFilter='" + emailaddressFilter + '\'' +
                ", businessnameFilter='" + businessnameFilter + '\'' +
                ", sdcidFilter='" + sdcidFilter + '\'' +
                ", sdccodeFilter='" + sdccodeFilter + '\'' +
                ", mobilenumberFilter='" + mobilenumberFilter + '\'' +
                '}';
    }
}
