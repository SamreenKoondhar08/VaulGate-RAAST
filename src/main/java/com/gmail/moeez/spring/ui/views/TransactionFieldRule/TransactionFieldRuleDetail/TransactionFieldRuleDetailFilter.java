package com.gmail.moeez.spring.ui.views.TransactionFieldRule.TransactionFieldRuleDetail;

import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
import com.vaadin.flow.data.binder.Binder;

public class TransactionFieldRuleDetailFilter {
    private TxnBlockKey txnBlockKey = null;

    public Binder<TransactionFieldRuleDetailFilter> binder;

    public TransactionFieldRuleDetailFilter() {
        this.binder = new Binder<>();
    }

    public TransactionFieldRuleDetailFilter(TxnBlockKey txnBlockKey) {
        this.txnBlockKey = txnBlockKey;
        this.binder = new Binder<>();
    }

    public Binder<TransactionFieldRuleDetailFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<TransactionFieldRuleDetailFilter> binder) {
        this.binder = binder;
    }

    public TxnBlockKey getTxnBlockKey() {
        return txnBlockKey;
    }

    public void setTxnBlockKey(TxnBlockKey txnBlockKey) {
        this.txnBlockKey = txnBlockKey;
    }

    @Override
    public String toString() {
        return "TransactionFieldRuleDetailFilter{" +
                "txnBlockKey=" + txnBlockKey +
                '}';
    }
}

