package com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindChecker;

import com.vaadin.flow.data.binder.Binder;

public class DeviceBindCheckerFilter {
    private String mobileNumberFilter = null;


    public Binder<DeviceBindCheckerFilter> binder;

    public DeviceBindCheckerFilter() {
        this.binder = new Binder<>();
    }

    public DeviceBindCheckerFilter(String mobilenumberFilter) {
        this.mobileNumberFilter = mobilenumberFilter;

    }


    public String getMobilenumberFilter() {
        return mobileNumberFilter;
    }

    public void setMobilenumberFilter(String mobilenumberFilter) {
        this.mobileNumberFilter = mobilenumberFilter;
    }


    public Binder<DeviceBindCheckerFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<DeviceBindCheckerFilter> binder) {
        this.binder = binder;
    }


    @Override
    public String toString() {
        return "MWCustomerFilter{" +
                "mobileNumberFilter='" + mobileNumberFilter +
                '}';
    }


}
