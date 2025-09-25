package com.gmail.moeez.spring.ui.views.DeviceBind;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindChecker.DeviceBindCheckerFilter;
import com.vaadin.flow.data.binder.Binder;

public class DeviceBindFilter {
    private String mobileNumberFilter = null;


    public Binder<DeviceBindFilter> binder;

    public DeviceBindFilter() {
        this.binder = new Binder<>();
    }

    public DeviceBindFilter(String mobilenumberFilter) {
        this.mobileNumberFilter = mobilenumberFilter;

    }


    public String getMobileNumberFilter() {
        return mobileNumberFilter;
    }

    public void setMobileNumberFilter(String mobileNumberFilter) {
        this.mobileNumberFilter = mobileNumberFilter;
    }


    public Binder<DeviceBindFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<DeviceBindFilter> binder) {
        this.binder = binder;
    }


    @Override
    public String toString() {
        return "MWCustomerFilter{" +
                "mobileNumberFilter='" + mobileNumberFilter +
                '}';
    }


}
