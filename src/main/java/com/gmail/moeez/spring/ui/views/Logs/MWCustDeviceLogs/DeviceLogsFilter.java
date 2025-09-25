package com.gmail.moeez.spring.ui.views.Logs.MWCustDeviceLogs;

import com.vaadin.flow.data.binder.Binder;

public class DeviceLogsFilter {

    private String customerMobileNumber = null;
    private String deviceId = null;
    private Long customerId = null;

    public Binder<DeviceLogsFilter> binder = null;

    public DeviceLogsFilter() {
        this.binder = new Binder<>();
    }

    // Getters and Setters
    public String getCustomerMobileNumber() {
        return customerMobileNumber;
    }

    public void setCustomerMobileNumber(String customerMobileNumber) {
        this.customerMobileNumber = customerMobileNumber;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Binder<DeviceLogsFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<DeviceLogsFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "DeviceLogsFilter{" +
                "customerMobileNumber='" + customerMobileNumber + '\'' +
                ", deviceId='" + deviceId + '\'' +
                ", customerId=" + customerId +
                '}';
    }
}