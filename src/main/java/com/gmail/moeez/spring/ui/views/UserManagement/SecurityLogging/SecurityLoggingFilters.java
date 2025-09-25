package com.gmail.moeez.spring.ui.views.UserManagement.SecurityLogging;

import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.vaadin.flow.data.binder.Binder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SecurityLoggingFilters {
    private String username = null;
    private UserAction action = null;

    private LocalDate tranDateFromFilter = null;
    private LocalTime tranTimeFromFilter = null;
    private LocalDate tranDateToFilter = null;
    private LocalTime tranTimeToFilter = null;

    private String tranTimeFilter = null;

//    private String transactionFromDateTime;
//    private String transactionToDateTime;

    private LocalDateTime transactionFromDateTime;
    private LocalDateTime transactionToDateTime;

    public Binder<SecurityLoggingFilters> binder;

    public SecurityLoggingFilters() {
        this.binder = new Binder<>();
    }


    public Binder<SecurityLoggingFilters> getBinder() {
        return binder;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public UserAction getAction() {
        return action;
    }

    public void setAction(UserAction action) {
        this.action = action;
    }

    public void setBinder(Binder<SecurityLoggingFilters> binder) {
        this.binder = binder;
    }

    public void setTransactionDateTime() {
//        this.transactionFromDateTime =
//                (this.tranDateFromFilter != null ? this.tranDateFromFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
//                        .concat(
//                                this.tranTimeFilter != null ? tranTimeFilter.replaceAll(":", "") : "000000"
//                        ) : null);
    }

    public LocalDateTime getTransactionFromDateTime() {
        return transactionFromDateTime;
    }

    public void setTransactionFromDateTime() {
        this.transactionFromDateTime = LocalDateTime.of(
                this.tranDateFromFilter != null ? this.tranDateFromFilter : LocalDate.of(1900,01,01)
                , this.tranTimeFromFilter != null ? this.tranTimeFromFilter : LocalTime.of(00,00,00)
        );
    }

    public LocalDateTime getTransactionToDateTime() {
        return transactionToDateTime;
    }

    public void setTransactionToDateTime() {
        this.transactionToDateTime =  LocalDateTime.of(
                this.tranDateToFilter != null ? this.tranDateToFilter : LocalDate.of(2300,12,31)
                , this.tranTimeToFilter != null ? this.tranTimeToFilter : LocalTime.of(23,59,59)
        );
    }

    public LocalDate getTranDateFromFilter() {
        return tranDateFromFilter;
    }

    public void setTranDateFromFilter(LocalDate tranDateFromFilter) {
        this.tranDateFromFilter = tranDateFromFilter;
    }

    public LocalTime getTranTimeFromFilter() {
        return tranTimeFromFilter;
    }

    public void setTranTimeFromFilter(LocalTime tranTimeFromFilter) {
        this.tranTimeFromFilter = tranTimeFromFilter;
    }

    public LocalDate getTranDateToFilter() {
        return tranDateToFilter;
    }

    public void setTranDateToFilter(LocalDate tranDateToFilter) {
        this.tranDateToFilter = tranDateToFilter;
    }

    public LocalTime getTranTimeToFilter() {
        return tranTimeToFilter;
    }

    public void setTranTimeToFilter(LocalTime tranTimeToFilter) {
        this.tranTimeToFilter = tranTimeToFilter;
    }

    public void setTransactionFromDateTime(LocalDateTime transactionFromDateTime) {
        this.transactionFromDateTime = transactionFromDateTime;
    }

    public void setTransactionToDateTime(LocalDateTime transactionToDateTime) {
        this.transactionToDateTime = transactionToDateTime;
    }

    public String getTranTimeFilter() {
        return tranTimeFilter;
    }

    public void setTranTimeFilter(String tranTimeFilter) {
        this.tranTimeFilter = tranTimeFilter;
    }

    @Override
    public String toString() {
        return "SecurityLoggingFilters{" +
                "username='" + username + '\'' +
                ", action=" + action +
                ", tranDateFromFilter=" + tranDateFromFilter +
                ", tranTimeFromFilter=" + tranTimeFromFilter +
                ", tranDateToFilter=" + tranDateToFilter +
                ", tranTimeToFilter=" + tranTimeToFilter +
                ", tranTimeFilter='" + tranTimeFilter + '\'' +
                ", transactionFromDateTime=" + transactionFromDateTime +
                ", transactionToDateTime=" + transactionToDateTime +
                '}';
    }
}
