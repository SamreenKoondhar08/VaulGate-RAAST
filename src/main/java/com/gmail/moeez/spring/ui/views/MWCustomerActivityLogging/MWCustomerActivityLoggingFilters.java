package com.gmail.moeez.spring.ui.views.MWCustomerActivityLogging;

import com.vaadin.flow.data.binder.Binder;

public class MWCustomerActivityLoggingFilters {

    private String usernameFilter = null;
    private String customeridFilter = null;
    private String mobilenumberFilter = null;
    private String token = null;
    private  String activityUser =null;

    public Binder<MWCustomerActivityLoggingFilters> binder;

    public MWCustomerActivityLoggingFilters() {
        this.binder = new Binder<>();
    }

    public String getUsernameFilter() {
        return usernameFilter;
    }

    public void setUsernameFilter(String usernameFilter) {
        this.usernameFilter = usernameFilter;
    }

    public String getCustomeridFilter() { return customeridFilter; }

    public void setCustomeridFilter(String customeridFilter) { this.customeridFilter = customeridFilter; }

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

    public String getActivityUser() {
        return activityUser;
    }

    public void setActivityUser(String activityUser) {
        this.activityUser = activityUser;
    }

    @Override
    public String toString() {
        return "MWCustomerSessionFilters{" +
                "usernameFilter='" + usernameFilter + '\'' +
                ",mobilenumberFilter='" + mobilenumberFilter + '\'' +
                '}';
    }
}
