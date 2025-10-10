package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

/**
 * Created by HP on 23/01/2019.
 */
@Entity
@Table(name = "FRM_TXN_RULE")
public class FRMTransactionRules implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="FRM_TXN_RULE_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRM_TXN_RULE_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRM_TXN_RULE_ID_SEQ")
            })
    private Long id;

    @Column(name = "TXN_RULE_NAME")
    private String transactionRuleName;

    @Column(name = "TXN_RULE_DESC")
    private String transactionRuleDesc;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "LAST_TXN", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="RULE_LAST_TXNCODE_FK1")
    private TransactionCode lastTransaction;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "NEXT_TXN", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="RULE_NEXT_TXNCODE_FK1")
    private TransactionCode nextTransaction;

    @Column(name = "TIME_INTERVAL_MIN")
    private String timeIntervalInMinutes;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CHANNEL", referencedColumnName = "CHANNEL_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="RULE_CHNL_TXNCODE_FK1")
    private ChannelUI channel;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "LAST_TXN_RESP_CODE", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="RULE_RESP_CODE_FK1")
    private SwitchRespCodes lastTransactionRespCode;

    @Column(name = "LAST_TXN_AMOUNT_MIN")
    private String lastTxnMinAmount;

    @Column(name = "OP_AMOUNT")
    private String amountOperator;

    @Column(name = "OP_TIME")
    private String timeOperator;

    @Column(name = "TIME_INTERVAL_MAX")
    private String maxTimeInterval;

    @Column(name = "LAST_TXN_AMOUNT_MAX")
    private String lastTxnMaxAmount;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "TXN_BLOCK_RULE_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="RULE_BLOCK_KEY_FK1")
    private TxnBlockKey txnBlockRuleID;

    @Column(name = "LAST_TXN_COUNT")
    private String lastTxnCount;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getTransactionRuleName() {
        return transactionRuleName;
    }

    public void setTransactionRuleName(String transactionRuleName) {
        this.transactionRuleName = transactionRuleName;
    }

    public String getTransactionRuleDesc() {
        return transactionRuleDesc;
    }

    public void setTransactionRuleDesc(String transactionRuleDesc) {
        this.transactionRuleDesc = transactionRuleDesc;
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

    public String getTimeIntervalInMinutes() {
        return timeIntervalInMinutes;
    }

    public void setTimeIntervalInMinutes(String timeIntervalInMinutes) {
        this.timeIntervalInMinutes = timeIntervalInMinutes;
    }

    public ChannelUI getChannel() {
        return channel;
    }

    public void setChannel(ChannelUI channel) {
        this.channel = channel;
    }

    public SwitchRespCodes getLastTransactionRespCode() {
        return lastTransactionRespCode;
    }

    public void setLastTransactionRespCode(SwitchRespCodes lastTransactionRespCode) {
        this.lastTransactionRespCode = lastTransactionRespCode;
    }

    public String getLastTxnMinAmount() {
        return lastTxnMinAmount;
    }

    public void setLastTxnMinAmount(String lastTxnMinAmount) {
        this.lastTxnMinAmount = lastTxnMinAmount;
    }

    public String getAmountOperator() {
        return amountOperator;
    }

    public void setAmountOperator(String amountOperator) {
        this.amountOperator = amountOperator;
    }

    public String getTimeOperator() {
        return timeOperator;
    }

    public void setTimeOperator(String timeOperator) {
        this.timeOperator = timeOperator;
    }

    public String getMaxTimeInterval() {
        return maxTimeInterval;
    }

    public void setMaxTimeInterval(String maxTimeInterval) {
        this.maxTimeInterval = maxTimeInterval;
    }

    public String getLastTxnMaxAmount() {
        return lastTxnMaxAmount;
    }

    public void setLastTxnMaxAmount(String lastTxnMaxAmount) {
        this.lastTxnMaxAmount = lastTxnMaxAmount;
    }

    public TxnBlockKey getTxnBlockRuleID() {
        return txnBlockRuleID;
    }

    public void setTxnBlockRuleID(TxnBlockKey txnBlockRuleID) {
        this.txnBlockRuleID = txnBlockRuleID;
    }

    public String getLastTxnCount() {
        return lastTxnCount;
    }

    public void setLastTxnCount(String lastTxnCount) {
        this.lastTxnCount = lastTxnCount;
    }

    @Override
    public String toString() {
        return transactionRuleName;
    }
}
