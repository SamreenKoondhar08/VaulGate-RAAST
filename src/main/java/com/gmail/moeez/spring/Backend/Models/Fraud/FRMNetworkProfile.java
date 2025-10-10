package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by HP on 08/01/2019.
 */
@Entity
@Table(name = "FRM_NET_PRO")
public class FRMNetworkProfile extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="FRM_NET_PRO_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRM_NET_PRO_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRM_NET_PRO_SEQ")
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

    //////////////////////////////////////////////////////////////////////////////////
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "SRC_CHANNEL", referencedColumnName = "CHANNEL_ID")
    @Column(name = "SRC_CHANNEL")
    private String srcChannel;

    //    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "DEST_CHANNEL", referencedColumnName = "CHANNEL_ID")
    @Column(name = "DEST_CHANNEL")
    private String destChannel;

    @Column(name = "TXN_TYPE")
    private String txnType;

    @Column(name = "FRM_RESP_CODE")
    private String respCode;

    @Column(name = "MIN_AMOUNT")
    private String minAmount;

    @Column(name = "MAX_AMOUNT")
    private String maxAmount;

    @Column(name = "DAILY_TXN_COUNT")
    private Long dailyTxnCount;

    @Column(name = "LAST_TXN_DATE")
    private String lastTxnDate;

    @Transient
    private TransactionCode transactionCode;

    //////////////////////////////////////////////////////////////////////////////////


    public String getSrcChannel() {
        return srcChannel;
    }

    public void setSrcChannel(String srcChannel) {
        this.srcChannel = srcChannel;
    }

    public String getDestChannel() {
        return destChannel;
    }

    public void setDestChannel(String destChannel) {
        this.destChannel = destChannel;
    }

    public String getTxnType() {
        return txnType;
    }

    public void setTxnType(String txnType) {
        this.txnType = txnType;
    }


    public String getRespCode() {
        return respCode;
    }

    public void setRespCode(String respCode) {
        this.respCode = respCode;
    }

    public String getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(String minAmount) {
        this.minAmount = minAmount;
    }

    public String getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(String maxAmount) {
        this.maxAmount = maxAmount;
    }

    public Long getDailyTxnCount() {
        return dailyTxnCount;
    }

    public void setDailyTxnCount(Long dailyTxnCount) {
        this.dailyTxnCount = dailyTxnCount;
    }

    public String getLastTxnDate() {
        return lastTxnDate;
    }

    public void setLastTxnDate(String lastTxnDate) {
        this.lastTxnDate = lastTxnDate;
    }

    public TransactionCode getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(TransactionCode transactionCode) {
        this.transactionCode = transactionCode;
    }
}
