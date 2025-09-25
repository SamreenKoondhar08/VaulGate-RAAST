package com.gmail.moeez.spring.ui.views.MWCustDeviceBindConfiguration;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

public class MWCustDeviceBindConfigFilter {
    private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;
    private String maxAllowedDevicesFilter = null;

    public Binder<MWCustDeviceBindConfigFilter> binder = null;

    public MWCustDeviceBindConfigFilter() {
        this.binder = new Binder<>();
    }

    public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
        return customerTypeEnumFilter;
    }

    public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public String getMaxAllowedDevicesFilter() {
        return maxAllowedDevicesFilter;
    }

    public void setMaxAllowedDevicesFilter(String maxAllowedDevicesFilter) {
        this.maxAllowedDevicesFilter = maxAllowedDevicesFilter;
    }

    public Binder<MWCustDeviceBindConfigFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<MWCustDeviceBindConfigFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "MWCustDeviceBindConfigFilter{" +
                "customerTypeEnumFilter=" + customerTypeEnumFilter +
                ", maxAllowedDevicesFilter='" + maxAllowedDevicesFilter + '\'' +
                ", binder=" + binder +
                '}';
    }
}