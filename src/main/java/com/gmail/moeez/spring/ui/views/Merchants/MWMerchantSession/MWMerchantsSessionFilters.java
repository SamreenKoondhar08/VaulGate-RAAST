package com.gmail.moeez.spring.ui.views.Merchants.MWMerchantSession;

import com.vaadin.flow.data.binder.Binder;

public class MWMerchantsSessionFilters {

    private String usernameFilter = null;
    private String emailaddressFilter = null;
    private String businessnameFilter = null;
    private String merchantidFilter = null;
    private String merchantcodeFilter = null;
    private String mobilenumberFilter = null;
    private String token = null;

    public Binder<MWMerchantsSessionFilters> binder;

    public MWMerchantsSessionFilters() {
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

    public String getMerchantidFilter() {
        return merchantidFilter;
    }

    public void setMerchantidFilter(String merchantidFilter) {
        this.merchantidFilter = merchantidFilter;
    }

    public String getMerchantcodeFilter() {
        return merchantcodeFilter;
    }

    public void setMerchantcodeFilter(String merchantcodeFilter) {
        this.merchantcodeFilter = merchantcodeFilter;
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
        return "MWMerchantsSessionFilters{" +
                "usernameFilter='" + usernameFilter + '\'' +
                ", emailaddressFilter='" + emailaddressFilter + '\'' +
                ", businessnameFilter='" + businessnameFilter + '\'' +
                ", merchantidFilter='" + merchantidFilter + '\'' +
                ", merchantcodeFilter='" + merchantcodeFilter + '\'' +
                ", mobilenumberFilter='" + mobilenumberFilter + '\'' +
                ", token='" + token + '\'' +
                '}';
    }
}
