package com.gmail.moeez.spring.ui.views.TransactionFieldRule;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.vaadin.flow.data.binder.Binder;

public class TransactionFieldRuleKeyFilter {
    private String ruleName = null;
    private ChannelUI channelUI = null;
    private TransactionCode transactionCode = null;

    public Binder<TransactionFieldRuleKeyFilter> binder;

    public TransactionFieldRuleKeyFilter() {
        this.binder = new Binder<>();
    }

    public TransactionFieldRuleKeyFilter(String ruleName, ChannelUI channelUI, TransactionCode transactionCode) {
        this.ruleName = ruleName;
        this.channelUI = channelUI;
        this.transactionCode = transactionCode;
        this.binder = new Binder<>();
    }

    public Binder<TransactionFieldRuleKeyFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<TransactionFieldRuleKeyFilter> binder) {
        this.binder = binder;
    }


    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public ChannelUI getChannelUI() {
        return channelUI;
    }

    public void setChannelUI(ChannelUI channelUI) {
        this.channelUI = channelUI;
    }

    public TransactionCode getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(TransactionCode transactionCode) {
        this.transactionCode = transactionCode;
    }

    @Override
    public String toString() {
        return "TransactionFieldRuleKeyFilter{" +
                "ruleName='" + ruleName + '\'' +
                ", channelUI=" + channelUI +
                ", transactionCode=" + transactionCode +
                '}';
    }
}

