package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Table;

/**
 * Created by HP on 04/09/2019.
 */

@Entity
@Table(name = "CMS_CREDIT_REMAININGLIMIT")
public class CMSCreditRemainingLimit implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="CMS_REM_CREDIT_LIMIT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_REM_CREDIT_LIMIT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_REM_CREDIT_LIMIT_ID_SEQ")
            })
    private Long Id;

    @Column(name = "limit_id")
    private Long limitId;

    @Column(name = "RELATION")
    private String relation;

    @Column(name = "remaining_amount")
    private String remainingAmount;

    @Column(name = "remaining_frequency")
    private String remainingFrequency;

    @Column(name = "cycle_start_date")
    private String cycleStartDate;

    @Column(name = "cycle_end_date")
    private String cycleEndDate;

    @Column(name = "IS_INDIVIDUAL")
    private boolean isIndividual;

    @Column(name = "REMAINING_PROFILE_LIMIT")
    private String remainingProfileLimit;

    @Column(name = "IS_CUST_PROFILE")
    private boolean isCustProfile;

    @Column(name = "MIN_AMOUNT")
    private String minAmount;

    @Column(name = "MAX_AMOUNT")
    private String maxAmount;

    @Column(name = "AVG_AMOUNT")
    private String avgAmount;

    @Column(name = "TXN_COUNT")
    private String txnCount;

    @Override
    public Long getId() {
        return Id;
    }

    @Override
    public void setId(Long id) {
        Id = id;
    }

    public Long getLimitId() {
        return limitId;
    }

    public void setLimitId(Long limitId) {
        this.limitId = limitId;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }

    public String getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(String remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public String getRemainingFrequency() {
        return remainingFrequency;
    }

    public void setRemainingFrequency(String remainingFrequency) {
        this.remainingFrequency = remainingFrequency;
    }

    public String getCycleStartDate() {
        return cycleStartDate;
    }

    public void setCycleStartDate(String cycleStartDate) {
        this.cycleStartDate = cycleStartDate;
    }

    public String getCycleEndDate() {
        return cycleEndDate;
    }

    public void setCycleEndDate(String cycleEndDate) {
        this.cycleEndDate = cycleEndDate;
    }

    public boolean isIndividual() {
        return isIndividual;
    }

    public void setIndividual(boolean individual) {
        isIndividual = individual;
    }


//    Make a repository that fetches the CMSCreditLimit
    //This method shouldnt be here
//    public CMSCreditLimit getCmsLimit() {
//        CMSCreditLimit cmsLimit = ProdLimitManagerService.Instance.load_CMSCreditLimit(this.getLimitId());
//        return cmsLimit;
//    }

    public String getRemainingProfileLimit() {
        return remainingProfileLimit;
    }

    public void setRemainingProfileLimit(String remainingProfileLimit) {
        this.remainingProfileLimit = remainingProfileLimit;
    }

    public boolean isCustProfile() {
        return isCustProfile;
    }

    public void setCustProfile(boolean custProfile) {
        isCustProfile = custProfile;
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

    public String getAvgAmount() {
        return avgAmount;
    }

    public void setAvgAmount(String avgAmount) {
        this.avgAmount = avgAmount;
    }

    public String getTxnCount() {
        return txnCount;
    }

    public void setTxnCount(String txnCount) {
        this.txnCount = txnCount;
    }
}
