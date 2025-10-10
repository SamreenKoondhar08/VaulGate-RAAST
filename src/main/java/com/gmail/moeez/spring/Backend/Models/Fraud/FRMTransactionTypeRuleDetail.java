package com.gmail.moeez.spring.Backend.Models.Fraud;


import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "FRM_TXN_TYPE_RULE_DETAIL")
public class FRMTransactionTypeRuleDetail extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="FRM_TXN_TYPE_DETAIL_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRM_TXN_TYPE_DETAIL_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRM_TXN_TYPE_DETAIL_SEQ")
            })
    private Long id;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TXN_TYPE_RULE_KEY_ID", referencedColumnName = "ID")
    private FRMTransactionTypeRuleKey frmTransactionTypeRuleKey;

    ///////////////////////////////////

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LAST_TXN", referencedColumnName = "TXN_CODE")
    private TransactionCode lastTransaction;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "NEXT_TXN", referencedColumnName = "TXN_CODE")
    private TransactionCode nextTransaction;

    @Column(name = "OP_TXN_COUNT")
    private String operatorTxnCount;

    @Column(name = "LAST_TXN_COUNT")
    private String lastTxnCount;

    //////////////////////////////////

    @Column(name = "RULE_TYPE_FLAG")
    private String ruleTypeFlag;

    @Column(name = "TIME_INTERVAL_MIN")
    private String timeIntervalInMinutes;

    @Column(name = "OP_AMOUNT")
    private String amountOperator;

    @Column(name = "LAST_TXN_AMOUNT_MIN")
    private String lastTxnMinAmount;

    @Column(name = "LAST_TXN_AMOUNT_MAX")
    private String lastTxnMaxAmount;

    @Column(name = "AMOUNT_VALUE")
    private String amountValue;

    @Column(name = "ENABLED")
    private String enabled;

    @Transient
    private String delete;

    /////////////////////////////////////////////////


    public FRMTransactionTypeRuleDetail() {
    }

    public FRMTransactionTypeRuleDetail(FRMTransactionTypeRuleKey frmTransactionTypeRuleKey) {
        this.frmTransactionTypeRuleKey = frmTransactionTypeRuleKey;
    }

    public String getOperatorTxnCount() {
        return operatorTxnCount;
    }

    public void setOperatorTxnCount(String operatorTxnCount) {
        this.operatorTxnCount = operatorTxnCount;
    }

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }

    public String getAmountValue() {
        return amountValue;
    }

    public void setAmountValue(String amountValue) {
        this.amountValue = amountValue;
    }

    public FRMTransactionTypeRuleKey getFrmTransactionTypeRuleKey() {
        return frmTransactionTypeRuleKey;
    }

    public void setFrmTransactionTypeRuleKey(FRMTransactionTypeRuleKey frmTransactionTypeRuleKey) {
        this.frmTransactionTypeRuleKey = frmTransactionTypeRuleKey;
    }

    public TransactionCode getLastTransaction() {
        return lastTransaction;
    }

    public void setLastTransaction(TransactionCode lastTransaction) {
        this.lastTransaction = lastTransaction;
    }

    public TransactionCode getNextTransaction() {
        return nextTransaction;
    }

    public void setNextTransaction(TransactionCode nextTransaction) {
        this.nextTransaction = nextTransaction;
    }

    public String getTimeOperator() {
        return operatorTxnCount;
    }

    public void setTimeOperator(String operatorTxnCount) {
        this.operatorTxnCount = operatorTxnCount;
    }

    public String getLastTxnCount() {
        return lastTxnCount;
    }

    public void setLastTxnCount(String lastTxnCount) {
        this.lastTxnCount = lastTxnCount;
    }

    public String getRuleTypeFlag() {
        return ruleTypeFlag;
    }

    public void setRuleTypeFlag(String ruleTypeFlag) {
        this.ruleTypeFlag = ruleTypeFlag;
    }

    public String getTimeIntervalInMinutes() {
        return timeIntervalInMinutes;
    }

    public void setTimeIntervalInMinutes(String timeIntervalInMinutes) {
        this.timeIntervalInMinutes = timeIntervalInMinutes;
    }

    public String getAmountOperator() {
        return amountOperator;
    }

    public void setAmountOperator(String amountOperator) {
        this.amountOperator = amountOperator;
    }

    public String getLastTxnMinAmount() {
        return lastTxnMinAmount;
    }

    public void setLastTxnMinAmount(String lastTxnMinAmount) {
        this.lastTxnMinAmount = lastTxnMinAmount;
    }

    public String getLastTxnMaxAmount() {
        return lastTxnMaxAmount;
    }

    public void setLastTxnMaxAmount(String lastTxnMaxAmount) {
        this.lastTxnMaxAmount = lastTxnMaxAmount;
    }

    public String getDelete() {
        return delete;
    }

    public void setDelete(String delete) {
        this.delete = delete;
    }
}
