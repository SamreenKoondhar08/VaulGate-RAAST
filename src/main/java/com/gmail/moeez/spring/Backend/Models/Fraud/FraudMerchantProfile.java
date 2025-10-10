package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.AML.AMLMerchant;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by Mati on 04/01/2019.
 */
@Entity
@Table(name = "FRM_MRM_PRO")
public class FraudMerchantProfile implements IEntity<Long> {
    @Id
    private Long id;

    @Column(name = "SINGLE_TXN_AMT")
    private String singleTxnAmt;

    @Column(name = "DAILY_TOTAL_AMT")
    private String dailyTxnAmt;

    @Column(name = "DUPLICATE_AMT_COUNT")
    private String duplicateAmtCount;

    @Column(name = "DUPLICATE_REL_COUNT")
    private String duplicateRelCount;

    @Column(name = "DAILY_TXN_COUNT")
    private String dailyTxnCount;

    @Column(name = "FRM_RESP_CODE")
    private String respCode;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MERCHANT", referencedColumnName = "MERCHANT_ID")
    private AMLMerchant merchant;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSingleTxnAmt() {
        return singleTxnAmt;
    }

    public void setSingleTxnAmt(String singleTxnAmt) {
        this.singleTxnAmt = singleTxnAmt;
    }

    public String getDailyTxnAmt() {
        return dailyTxnAmt;
    }

    public void setDailyTxnAmt(String dailyTxnAmt) {
        this.dailyTxnAmt = dailyTxnAmt;
    }

    public String getDuplicateAmtCount() {
        return duplicateAmtCount;
    }

    public void setDuplicateAmtCount(String duplicateAmtCount) {
        this.duplicateAmtCount = duplicateAmtCount;
    }

    public String getDuplicateRelCount() {
        return duplicateRelCount;
    }

    public void setDuplicateRelCount(String duplicateRelCount) {
        this.duplicateRelCount = duplicateRelCount;
    }

    public String getDailyTxnCount() {
        return dailyTxnCount;
    }

    public void setDailyTxnCount(String dailyTxnCount) {
        this.dailyTxnCount = dailyTxnCount;
    }

    public String getRespCode() {
        return respCode;
    }

    public void setRespCode(String respCode) {
        this.respCode = respCode;
    }

    public AMLMerchant getMerchant() {
        return merchant;
    }

    public void setMerchant(AMLMerchant merchant) {
        this.merchant = merchant;
    }
}
