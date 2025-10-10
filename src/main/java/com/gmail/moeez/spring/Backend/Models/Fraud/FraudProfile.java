package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;
import java.util.Date;

/**
 * Created by Asim Shahzad on 7/31/2018.
 * For merchant limits functionality
 */
@Entity
@Table(name = "FRAUD_PROFILE")
public class FraudProfile implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="FRAUD_PROFILE_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRAUD_PROFILE_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRAUD_PROFILE_ID_SEQ")
            })
    private Long Id;

    @Column(name = "PROFILE_NAME")
    private String profileName;

    @Column(name = "PROFILE_DESC")
    private String profileDescription;

    @Embedded
    @AttributeOverrides({@AttributeOverride(name = "PROFILE_TYPE", column = @Column(name = "profile_Type"))})
    private FraudProfileType profile_Type;

//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "NORMAL_LIMIT_ID", insertable = true, updatable = true)
//    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
//    @ForeignKey(name="FRAUD_PROFILE_NORMAL_LIMIT_FK1")
//    private FraudLimit normalLimit;
//
//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "EXT_LIMIT_ID", insertable = true, updatable = true)
//    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
//    @ForeignKey(name="FRAUD_PROFILE_EXT_LIMIT_FK1")
//    private FraudLimit extendedLimit;
//
//    @Column(name = "MIN_NUM_TXN")
//    private String minNumberOfTxns;
//
//    @Column(name = "TXN_THRESHOLD")
//    private String txnsThreshold;

    @Column(name = "CREATEDATE")
    private Date creationDate;

    @Column(name = "LASTUPDATEDATE")
    private Date lastUpdateDate;

    @Column(name = "FRAUD_TXN_LIMIT")
    private String fraudTxnLimit;

    @Column(name = "OTP_RETRIES")
    private String otpRetries;

    @Override
    public Long getId() {
        return Id;
    }

    @Override
    public void setId(Long id) {
        Id = id;
    }

    public String getProfileName() {
        return profileName;
    }

    public void setProfileName(String profileName) {
        this.profileName = profileName;
    }

    public String getProfileDescription() {
        return profileDescription;
    }

    public void setProfileDescription(String profileDescription) {
        this.profileDescription = profileDescription;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public Date getLastUpdateDate() {
        return lastUpdateDate;
    }

    public void setLastUpdateDate(Date lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public String getFraudTxnLimit() {
        return fraudTxnLimit;
    }

    public void setFraudTxnLimit(String fraudTxnLimit) {
        this.fraudTxnLimit = fraudTxnLimit;
    }

    public String getOtpRetries() {
        return otpRetries;
    }

    public void setOtpRetries(String otpRetries) {
        this.otpRetries = otpRetries;
    }

    @Override
    public String toString() {
        return this.profileName;
    }
}
