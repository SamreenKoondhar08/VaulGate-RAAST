package com.gmail.moeez.spring.ui.views.CustomerConfiguration;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Fatima on 17/06/25.
 */
public class CustomerConfigFilter {
    private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;
    private String mobileNumberFilter = null;
    private String customerIdFilter = null;
    private String deviceIdFilter = null;
    private String categoryFilter = null;
    private String failLoginAttempts = null;

    public Binder<CustomerConfigFilter> binder = null;

    public CustomerConfigFilter() {
        this.binder = new Binder<>();
    }

    public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
        return customerTypeEnumFilter;
    }

    public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public String getMobileNumberFilter() {
        return mobileNumberFilter;
    }

    public void setMobileNumberFilter(String mobileNumberFilter) {
        this.mobileNumberFilter = mobileNumberFilter;
    }

    public String getCustomerIdFilter() {
        return customerIdFilter;
    }

    public void setCustomerIdFilter(String customerIdFilter) {
        this.customerIdFilter = customerIdFilter;
    }

    public String getDeviceIdFilter() {
        return deviceIdFilter;
    }

    public void setDeviceIdFilter(String deviceIdFilter) {
        this.deviceIdFilter = deviceIdFilter;
    }


    public Binder<CustomerConfigFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<CustomerConfigFilter> binder) {
        this.binder = binder;
    }

    public String getCategoryFilter() {
        return categoryFilter;
    }

    public String getFailLoginAttempts() {
        return failLoginAttempts;
    }

    public void setFailLoginAttempts(String failLoginAttempts) {
        this.failLoginAttempts = failLoginAttempts;
    }

    public void setCategoryFilter(String categoryFilter) {
        this.categoryFilter = categoryFilter;
    }

    @Override
    public String toString() {
        return "CustomerConfigFilter{" +
                "customerTypeEnumFilter=" + customerTypeEnumFilter +
                ", mobileNumberFilter='" + mobileNumberFilter + '\'' +
                ", customerIdFilter='" + customerIdFilter + '\'' +
                ", deviceIdFilter='" + deviceIdFilter + '\'' +
                ", categoryFilter='" + categoryFilter + '\'' +
                ", failLoginAttempts='" + failLoginAttempts + '\'' +
                ", binder=" + binder +
                '}';
    }
}
