package com.gmail.moeez.spring.ui.views.MWCustomerSession;

import com.vaadin.flow.data.binder.Binder;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MWCustomerSessionFilters {

    private String usernameFilter = null;
    private String customeridFilter = null;
    private String mobilenumberFilter = null;
    private String token = null;

    //      Huzaifa Elahi Customer Device Session History 20/06/25
    private String rrn = null;
    private String deviceId = null;


    private LocalDate tranDateFromFilter = null;
    private LocalTime tranTimeFromFilter = null;
    private LocalDate tranDateToFilter = null;
    private LocalTime tranTimeToFilter = null;
    private String tranTimeFilter = null;
    private String transactionFromDateTime;
    private String transactionToDateTime;
    //      Huzaifa Elahi Customer Device Session History 20/06/25

    public Binder<MWCustomerSessionFilters> binder;

    public MWCustomerSessionFilters() {
        this.binder = new Binder<>();
    }

    public MWCustomerSessionFilters(String usernameFilter, String customeridFilter, String mobilenumberFilter, String token, String rrn, String deviceId, LocalDate tranDateFromFilter, LocalTime tranTimeFromFilter, LocalDate tranDateToFilter, LocalTime tranTimeToFilter, String tranTimeFilter, String transactionFromDateTime, String transactionToDateTime) {
        this.usernameFilter = usernameFilter;
        this.customeridFilter = customeridFilter;
        this.mobilenumberFilter = mobilenumberFilter;
        this.token = token;
        this.rrn = rrn;
        this.deviceId = deviceId;
        this.tranDateFromFilter = tranDateFromFilter;
        this.tranTimeFromFilter = tranTimeFromFilter;
        this.tranDateToFilter = tranDateToFilter;
        this.tranTimeToFilter = tranTimeToFilter;
        this.tranTimeFilter = tranTimeFilter;
        this.transactionFromDateTime = transactionFromDateTime;
        this.transactionToDateTime = transactionToDateTime;
    }

    public String getUsernameFilter() {
        return usernameFilter;
    }

    public void setUsernameFilter(String usernameFilter) {
        this.usernameFilter = usernameFilter;
    }

    public String getCustomeridFilter() { return customeridFilter; }

    public void setCustomeridFilter(String customeridFilter) { this.customeridFilter = customeridFilter; }

    public String getMobilenumberFilter() {
        return mobilenumberFilter;
    }

    public void setMobilenumberFilter(String mobilenumberFilter) {
        this.mobilenumberFilter = mobilenumberFilter;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    //      Huzaifa Elahi Customer Device Session History 20/06/25

    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }


    public void setTransactionDateTime() {
        this.transactionFromDateTime =
                (this.tranDateFromFilter != null ? this.tranDateFromFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                        .concat(
                                this.tranTimeFilter != null ? tranTimeFilter.replaceAll(":", "") : "000000"
                        ) : null);
    }

    public String getTransactionFromDateTime() {
        return transactionFromDateTime;
    }

    public void setTransactionFromDateTime() {
        this.transactionFromDateTime =
                (this.tranDateFromFilter != null ? this.tranDateFromFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                        .concat(
                                this.tranTimeFromFilter != null && !this.tranTimeFromFilter.equals("") ? this.tranTimeFromFilter.format(DateTimeFormatter.ofPattern("HHmmss")) : "000000"
                        ) : null);
    }

    public String getTransactionToDateTime() {
        return transactionToDateTime;
    }

    public void setTransactionToDateTime() {
        this.transactionToDateTime =
                (this.tranDateToFilter != null ? this.tranDateToFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                        .concat(
                                this.tranTimeToFilter != null && !this.tranTimeToFilter.equals("") ? this.tranTimeToFilter.format(DateTimeFormatter.ofPattern("HHmmss")) : "235959"
                        ) : null);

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

    public String getTranTimeFilter() {
        return tranTimeFilter;
    }

    public void setTranTimeFilter(String tranTimeFilter) {
        this.tranTimeFilter = tranTimeFilter;
    }

    public void setTransactionFromDateTime(String transactionFromDateTime) {
        this.transactionFromDateTime = transactionFromDateTime;
    }

    public void setTransactionToDateTime(String transactionToDateTime) {
        this.transactionToDateTime = transactionToDateTime;
    }

    //      Huzaifa Elahi Customer Device Session History 20/06/25


    @Override
    public String toString() {
        return "MWCustomerSessionFilters{" +
                "usernameFilter='" + usernameFilter + '\'' +
                ",customeridFilter='" + customeridFilter + '\'' +
                ",mobilenumberFilter='" + mobilenumberFilter + '\'' +
                '}';
    }
}
