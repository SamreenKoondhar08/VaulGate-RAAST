package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.AML.AMLMerchant;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by Mati on 04/01/2019.
 */
@Entity
@Table(name = "FRM_MRM_TXN_PRO")
public class FraudMerchantTxnProfile implements IEntity<Long> {
    @Id
    private Long id;

    @Column(name = "DAILY_TXN_COUNT")
    private String dailyTxnCount;

    @Column(name = "MAX_TXN_AMT")
    private String maxTxnAmt;

    @Column(name = "DAILY_TXN_AMT")
    private String dailyTxnAmt;

    @Column(name = "TXN_TYPE")
    private String txnType;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MERCHANT", referencedColumnName = "MERCHANT_ID")
    private AMLMerchant merchant;

    @Column(name = "LAST_TXN_DATE")
    private String lastTxnDate;

    @Column(name = "LAST_TXN_TIME")
    private String lastTxnTime;

    @Transient
    private String lastTxnDateTime;

    @Column(name = "FRM_RESP_CODE")
    private String respCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDailyTxnCount() {
        return dailyTxnCount;
    }

    public void setDailyTxnCount(String dailyTxnCount) {
        this.dailyTxnCount = dailyTxnCount;
    }

    public String getMaxTxnAmt() {
        return maxTxnAmt;
    }

    public void setMaxTxnAmt(String maxTxnAmt) {
        this.maxTxnAmt = maxTxnAmt;
    }

    public String getDailyTxnAmt() {
        return dailyTxnAmt;
    }

    public void setDailyTxnAmt(String dailyTxnAmt) {
        this.dailyTxnAmt = dailyTxnAmt;
    }

    public String getTxnType() {
        return txnType;
    }

    public void setTxnType(String txnType) {
        this.txnType = txnType;
    }

    public AMLMerchant getMerchant() {
        return this.merchant;
    }

    public void setMerchant(AMLMerchant merchant) {
        this.merchant = merchant;
    }

    public String getRespCode() {
        return respCode;
    }

    public void setRespCode(String respCode) {
        this.respCode = respCode;
    }

    public String getLastTxnDateTime() {
        return getLastTxnDate() + getLastTxnTime();
    }

//    public void setLastTxnDateTime(String lastTxnDateTime) {
//        this.lastTxnDateTime = lastTxnDateTime;
//    }

    public String getLastTxnDate() {
        return lastTxnDate;
    }

    public void setLastTxnDate(String lastTxnDate) {
        this.lastTxnDate = lastTxnDate;
    }

    public String getLastTxnTime() {
        return lastTxnTime;
    }

    public void setLastTxnTime(String lastTxnTime) {
        this.lastTxnTime = lastTxnTime;
    }
}
