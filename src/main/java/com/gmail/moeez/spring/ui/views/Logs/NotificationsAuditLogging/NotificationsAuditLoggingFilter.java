package com.gmail.moeez.spring.ui.views.Logs.NotificationsAuditLogging;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.views.Logs.NotificationsLogs.NotificationsLogsFilter;
import com.vaadin.flow.data.binder.Binder;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class NotificationsAuditLoggingFilter {

    private String notificationTitle = null;
    private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;
    private String categoryFilter = null;
    private MWCustomer customerNameFilter = null;

    private LocalDate sentDateFromFilter = null;
    private LocalTime sentTimeFromFilter = null;

    private LocalDate sentDateToFilter = null;
    private LocalTime sentTimeToFilter = null;

    private String sentFromDateTime;
    private String sentToDateTime;

    public Binder<NotificationsAuditLoggingFilter> binder = null;

    public NotificationsAuditLoggingFilter() {
        this.binder = new Binder<>();
    }

    public String getNotificationTitle() {
        return notificationTitle;
    }

    public void setNotificationTitle(String notificationTitle) {
        this.notificationTitle = notificationTitle;
    }

    public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
        return customerTypeEnumFilter;
    }

    public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public String getCategoryFilter() {
        return categoryFilter;
    }

    public void setCategoryFilter(String categoryFilter) {
        this.categoryFilter = categoryFilter;
    }

    public LocalDate getSentDateFromFilter() {
        return sentDateFromFilter;
    }

    public void setSentDateFromFilter(LocalDate sentDateFromFilter) {
        this.sentDateFromFilter = sentDateFromFilter;
    }

    public LocalTime getSentTimeFromFilter() {
        return sentTimeFromFilter;
    }

    public void setSentTimeFromFilter(LocalTime sentTimeFromFilter) {
        this.sentTimeFromFilter = sentTimeFromFilter;
    }

    public LocalDate getSentDateToFilter() {
        return sentDateToFilter;
    }

    public void setSentDateToFilter(LocalDate sentDateToFilter) {
        this.sentDateToFilter = sentDateToFilter;
    }

    public LocalTime getSentTimeToFilter() {
        return sentTimeToFilter;
    }

    public void setSentTimeToFilter(LocalTime sentTimeToFilter) {
        this.sentTimeToFilter = sentTimeToFilter;
    }

    public void setSentFromDateTime() {
        this.sentFromDateTime =
                (this.sentDateFromFilter != null ? this.sentDateFromFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                        .concat(
                                this.sentTimeFromFilter != null && !this.sentTimeFromFilter.equals("") ? this.sentTimeFromFilter.format(DateTimeFormatter.ofPattern("HHmmss")) : "000000"
                        ) : null);
    }

    public String getSentFromDateTime() {
        return sentFromDateTime;
    }

    public void setSentToDateTime() {
        this.sentToDateTime =
                (this.sentDateToFilter != null ? this.sentDateToFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                        .concat(
                                this.sentTimeToFilter != null && !this.sentTimeToFilter.equals("") ? this.sentTimeToFilter.format(DateTimeFormatter.ofPattern("HHmmss")) : "235959"
                        ) : null);
    }

    public String getSentToDateTime() {
        return sentToDateTime;
    }

    public Binder<NotificationsAuditLoggingFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<NotificationsAuditLoggingFilter> binder) {
        this.binder = binder;
    }

    public MWCustomer getCustomerNameFilter() {
        return customerNameFilter;
    }

    public void setCustomerNameFilter(MWCustomer customerNameFilter) {
        this.customerNameFilter = customerNameFilter;
    }

    @Override
    public String toString() {
        return "NotificationsLogsFilter{" +
                "notificationTitle=" + notificationTitle +
                ", customerName=" + customerNameFilter +
                ", customerType=" + customerTypeEnumFilter +
                ", category=" + categoryFilter +
                ", sentDateTimeFrom=" + sentFromDateTime +
                ", sentDateTimeTo=" + sentToDateTime +
                '}';
    }
}
