package com.gmail.moeez.spring.ui.views.DeviceBind.DeviceDeleteChecker;

import com.vaadin.flow.data.binder.Binder;

public class DeviceDeleteCheckerFilter {
    private String customerIdFilter = null;


    public Binder<DeviceDeleteCheckerFilter> binder;

    public DeviceDeleteCheckerFilter() {
        this.binder = new Binder<>();
    }

    public DeviceDeleteCheckerFilter(String customerIdFilter) {
        this.customerIdFilter = customerIdFilter;

    }


    public String getcustomerIdFilter() {
        return customerIdFilter;
    }

    public void setcustomerIdFilter(String customerIdFilter) {
        this.customerIdFilter = customerIdFilter;
    }


    public Binder<DeviceDeleteCheckerFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<DeviceDeleteCheckerFilter> binder) {
        this.binder = binder;
    }


    @Override
    public String toString() {
        return "MWCustomerFilter{" +
                "customerIdFilter='" + customerIdFilter +
                '}';
    }


}
