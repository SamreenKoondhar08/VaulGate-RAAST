package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by HP on 10/5/2018.
 */
@Entity
@Table(name = "FRAUD_TXN_LIMIT")
public class FraudTxnLimit implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="FRAUD_TXNLIMIT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRAUD_TXNLIMIT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRAUD_TXNLIMIT_ID_SEQ")
            })
    private Long id;

//    @OneToMany(fetch = FetchType.EAGER)
//    @JoinColumn(name = "PROFILE_ID", insertable = true, updatable = true)
//    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
//    @ForeignKey(name="FRAUD_TXN_LIMIT_FK")
    @Column(name = "PROFILE_ID")
    private Long fraudProfileID;

    @Column(name = "TRNTYPE")
    private String tranCode;

    @Column(name = "CHANNEL")
    private String channelID;

    @Column(name = "THRESHOLD")
    private String txnThreshold;

    @Column(name = "THRESHOLDTYPE")
    private String txnThresholdType;

    @Column(name = "NORMAL_LIMIT")
    private String normalLimit;

    @Column(name = "EXTENDED_LIMIT")
    private String extendedLimit;

    @Transient
    private FraudProfile FraudProfile;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public Long getFraudProfileID() {
        return fraudProfileID;
    }

    public void setFraudProfileID(Long fraudProfileID) {
        this.fraudProfileID = fraudProfileID;
    }

    public String getTranCode() {
        return tranCode;
    }

    public void setTranCode(String tranCode) {
        this.tranCode = tranCode;
    }

    public String getChannelID() {
        return channelID;
    }

    public void setChannelID(String channelID) {
        this.channelID = channelID;
    }

    public String getTxnThreshold() {
        return txnThreshold;
    }

    public void setTxnThreshold(String txnThreshold) {
        this.txnThreshold = txnThreshold;
    }

    public String getTxnThresholdType() {
        return txnThresholdType;
    }

    public void setTxnThresholdType(String txnThresholdType) {
        this.txnThresholdType = txnThresholdType;
    }

    public String getNormalLimit() {
        return normalLimit;
    }

    public void setNormalLimit(String normalLimit) {
        this.normalLimit = normalLimit;
    }

    public String getExtendedLimit() {
        return extendedLimit;
    }

    public void setExtendedLimit(String extendedLimit) {
        this.extendedLimit = extendedLimit;
    }

    public FraudProfile getFraudProfile() {
        return FraudProfile;
    }

    public void setFraudProfile(FraudProfile fraudProfile) {
        FraudProfile = fraudProfile;
    }
}
