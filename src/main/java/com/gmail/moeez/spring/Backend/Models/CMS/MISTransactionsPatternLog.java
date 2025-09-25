package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by HP on 2/9/2018.
 */
@Entity
@Table(name = "MIS_TXNPATTERN_LOG")
//@PrimaryKeyJoinColumn(name = "ID")
public class MISTransactionsPatternLog  implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="MIS_TXNPATTERN_LOG_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "MIS_TXNPATTERN_LOG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MIS_TXNPATTERN_LOG_SEQ")
            })
    @Column(name = "ID")
    private Long Id;

    @Column(name = "CUSTOMER_ID")
    private String customerID;

    @Column(name = "CARD_NUMBER")
    private String cardNumber;

    @Column(name = "CHANNELNAME")
    private String channelName;

    @Column(name = "TOTAL_TXN_AMOUNT")
    private String totalTxnAmount;

//    @Column(name = "TRNTYPE")
//    @Embedded
//    @AttributeOverrides({@AttributeOverride(name = "type", column = @Column(name = "TRNTYPE"))})
//    private TrnType transactionType;

    @Column(name = "TXN_TYPE_COUNT")
    private String txnTypeCount;

    @Column(name = "AVG_TXN_AMOUNT")
    private String avgTxnAmount;

    @Column(name = "ALLOWED_TXN_AMOUNT")
    private String allowedTxnAmount;

    @Column(name = "fraud_type", updatable = false)
    private String fraudType;

    public MISTransactionsPatternLog()
    {}

    @Override
    public Long getId() {
        return Id;
    }

    @Override
    public void setId(Long aLong) {
        Id = aLong;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public String getTotalTxnAmount() {
        return totalTxnAmount;
    }

    public void setTotalTxnAmount(String totalTxnAmount) {
        this.totalTxnAmount = totalTxnAmount;
    }

//    public String getTransactionType() {
//        return transactionType;
//    }
//
//    public void setTransactionType(String transactionType) {
//        this.transactionType = transactionType;
//    }

    public String getTxnTypeCount() {
        return txnTypeCount;
    }

    public void setTxnTypeCount(String txnTypeCount) {
        this.txnTypeCount = txnTypeCount;
    }

    public String getAvgTxnAmount() {
        return avgTxnAmount;
    }

    public void setAvgTxnAmount(String avgTxnAmount) {
        this.avgTxnAmount = avgTxnAmount;
    }

    public String getAllowedTxnAmount() {
        return allowedTxnAmount;
    }

    public void setAllowedTxnAmount(String allowedTxnAmount) {
        this.allowedTxnAmount = allowedTxnAmount;
    }

    public String getFraudType() {
        return fraudType;
    }

    public void setFraudType(String fraudType) {
        this.fraudType = fraudType;
    }
}
