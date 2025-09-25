package com.gmail.moeez.spring.ui.views.Settings;

import com.gmail.moeez.spring.Backend.Models.SettingModels.EmailsSetting;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.services.EnumCaptions;
//import com.gmail.moeez.spring.ui.views.Logs.EmailsLogs.EmailsLogsFilter;
import com.vaadin.flow.data.binder.Binder;

public class EmailsSettingFilter {

    public Binder<EmailsSettingFilter> binder = null;

    private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;

    private TransactionCode transactionCode;

    public TransactionCode getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(TransactionCode transactionCode) {
        this.transactionCode = transactionCode;
    }

    public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
        return customerTypeEnumFilter;
    }

    public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public EmailsSettingFilter() {
        this.binder = new Binder<>();
    }

    public EmailsSettingFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public Binder<EmailsSettingFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<EmailsSettingFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "EmailsSettingFilter{" +
                "customerTypeEnumFilter=" + customerTypeEnumFilter +
                '}';
    }
}
