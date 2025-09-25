package com.gmail.moeez.spring.ui.views.CustomerSendPin;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class CustomerSendPINFilter {
    private User user;
    private MWCustomer mwCustomer;
    private LocalDate statusFromDateFilter = null;
    private LocalTime statusFromTimeFilter = null;
    private LocalDate statusToDateFilter = null;
    private LocalTime statusToTimeFilter = null;

    private LocalDateTime statusFromDateTime;
    private LocalDateTime statusToDateTime;
    public Binder<CustomerSendPINFilter> binder;

    public CustomerSendPINFilter() {
        this.binder = new Binder<>();
    }

    public CustomerSendPINFilter(User user, MWCustomer mwCustomer, LocalDate statusFromDateFilter, LocalTime statusFromTimeFilter, LocalDate statusToDateFilter, LocalTime statusToTimeFilter, LocalDateTime statusFromDateTime, LocalDateTime statusToDateTime, EnumCaptions.CurrencyEnum walletTypesEnum) {
        this.statusFromDateFilter = statusFromDateFilter;
        this.statusFromTimeFilter = statusFromTimeFilter;
        this.statusToDateFilter = statusToDateFilter;
        this.statusToTimeFilter = statusToTimeFilter;
        this.statusFromDateTime = statusFromDateTime;
        this.statusToDateTime = statusToDateTime;
        this.mwCustomer = mwCustomer;

        this.binder = new Binder<>();
    }

    public void setStatusFromDateTime() {
        if(this.statusFromDateFilter != null){
            this.statusFromDateTime = LocalDateTime.of(this.statusFromDateFilter, this.statusFromTimeFilter != null ? this.statusFromTimeFilter : LocalTime.of(00,00,00));
        }
    }

    public void setStatusToDateTime() {
        if(this.statusToDateFilter != null){
            this.statusToDateTime = LocalDateTime.of(this.statusToDateFilter, this.statusToTimeFilter != null ? this.statusToTimeFilter : LocalTime.of(00,00,00));
        }
    }

    public LocalDate getStatusFromDateFilter() {
        return statusFromDateFilter;
    }

    public void setStatusFromDateFilter(LocalDate statusFromDateFilter) {
        this.statusFromDateFilter = statusFromDateFilter;
    }

    public LocalTime getStatusFromTimeFilter() {
        return statusFromTimeFilter;
    }

    public void setStatusFromTimeFilter(LocalTime statusFromTimeFilter) {
        this.statusFromTimeFilter = statusFromTimeFilter;
    }

    public LocalDate getStatusToDateFilter() {
        return statusToDateFilter;
    }

    public void setStatusToDateFilter(LocalDate statusToDateFilter) {
        this.statusToDateFilter = statusToDateFilter;
    }

    public LocalTime getStatusToTimeFilter() {
        return statusToTimeFilter;
    }

    public void setStatusToTimeFilter(LocalTime statusToTimeFilter) {
        this.statusToTimeFilter = statusToTimeFilter;
    }

    public LocalDateTime getStatusFromDateTime() {
        return statusFromDateTime;
    }

    public void setStatusFromDateTime(LocalDateTime statusFromDateTime) {
        this.statusFromDateTime = statusFromDateTime;
    }

    public LocalDateTime getStatusToDateTime() {
        return statusToDateTime;
    }

    public void setStatusToDateTime(LocalDateTime statusToDateTime) {
        this.statusToDateTime = statusToDateTime;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Binder<CustomerSendPINFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<CustomerSendPINFilter> binder) {
        this.binder = binder;
    }

    public MWCustomer getMwCustomer() {
        return mwCustomer;
    }

    public void setMwCustomer(MWCustomer mwCustomer) {
        this.mwCustomer = mwCustomer;
    }

    @Override
    public String toString() {
        return "CustomerWalletStatusHistoryFilter{" +
                ", statusFromDateFilter=" + statusFromDateFilter +
                ", statusFromTimeFilter=" + statusFromTimeFilter +
                ", statusToDateFilter=" + statusToDateFilter +
                ", statusToTimeFilter=" + statusToTimeFilter +
                ", statusFromDateTime=" + statusFromDateTime +
                ", statusToDateTime=" + statusToDateTime +
                ", user="+ user+
                ", mwCustomer="+ mwCustomer+
                '}';
    }
}
