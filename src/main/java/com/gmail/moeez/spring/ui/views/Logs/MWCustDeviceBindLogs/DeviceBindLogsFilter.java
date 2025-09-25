package com.gmail.moeez.spring.ui.views.Logs.MWCustDeviceBindLogs;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import com.vaadin.flow.data.binder.Binder;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Created by Fatima on 17/6/25.
 */
public class DeviceBindLogsFilter {

    private String statusFilter = null;
    private String customerNumberFilter = null;
    private String customerIdFilter;

    // Date fields for form binding
    private LocalDate createDateFromFilter = null;
    private LocalDate createDateToFilter = null;

    // Date fields for actual filtering (these should be the same as above)
    private LocalDate createFromDateTime = null;
    private LocalDate createToDateTime = null;

    public Binder<DeviceBindLogsFilter> binder = null;

    public DeviceBindLogsFilter() {
        this.binder = new Binder<>();
    }

    // Getters and Setters
    public String getStatusFilter() {
        return statusFilter;
    }

    public void setStatusFilter(String statusFilter) {
        this.statusFilter = statusFilter;
    }

    public String getCustomerNumberFilter() {
        return customerNumberFilter;
    }

    public void setCustomerNumberFilter(String customerNumberFilter) {
        this.customerNumberFilter = customerNumberFilter;
    }

    public LocalDate getCreateDateFromFilter() {
        return createDateFromFilter;
    }

    public void setCreateDateFromFilter(LocalDate createDateFromFilter) {
        this.createDateFromFilter = createDateFromFilter;
        // Also set the actual filtering field
        this.createFromDateTime = createDateFromFilter;
    }

    public LocalDate getCreateDateToFilter() {
        return createDateToFilter;
    }

    public void setCreateDateToFilter(LocalDate createDateToFilter) {
        this.createDateToFilter = createDateToFilter;
        // Also set the actual filtering field
        this.createToDateTime = createDateToFilter;
    }

    public Binder<DeviceBindLogsFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<DeviceBindLogsFilter> binder) {
        this.binder = binder;
    }

    public LocalDate getCreateFromDateTime() {
        return createFromDateTime;
    }

    public void setCreateFromDateTime(LocalDate createFromDateTime) {
        this.createFromDateTime = createFromDateTime;
    }

    public LocalDate getCreateToDateTime() {
        return createToDateTime;
    }

    public void setCreateToDateTime(LocalDate createToDateTime) {
        this.createToDateTime = createToDateTime;
    }

    public String getCustomerIdFilter() {
        return customerIdFilter;
    }

    public void setCustomerIdFilter(String customerIdFilter) {
        this.customerIdFilter = customerIdFilter;
    }

    @Override
    public String toString() {
        return "DeviceBindLogsFilter{" +
                "status=" + statusFilter +
                ", customerName=" + customerNumberFilter +
                ", customerId=" + customerIdFilter +
                ", createFromDateTime=" + createFromDateTime +
                ", createToDateTime=" + createToDateTime +
                '}';
    }
}