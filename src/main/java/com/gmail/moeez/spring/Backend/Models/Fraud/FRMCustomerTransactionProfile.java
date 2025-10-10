package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.AML.AMLCustomer;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

/**
 * Created by HP on 04/01/2019.
 */
@Entity
@Table(name = "FRM_CUST_TXN_PRO")
public class FRMCustomerTransactionProfile implements IEntity<Long> {
    @Id
    @Column(name = "ID")
    private Long id;

//    @Column(name = "CUSTOMER_ID")
//    private String customerID;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID", referencedColumnName = "CUSTOMER_ID")
    private AMLCustomer customerID;

    @Column(name = "RELATION")
    private Integer relation;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CHANNEL")
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="FRM_CUST_TP_CHANNEL_ID_FK1")
    private ChannelUI channel;

    @Column(name = "DEST_REL")
    private String destinationRelation;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "TXN_TYPE")
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="FRM_CUST_TP_TXN_ID_FK1")
    private TransactionCode transactionID;

    @Column(name = "TXN_COUNT")
    private String transactionCount;

    @Column(name = "AVG_TXN_AMOUNT")
    private Integer avgTransactionAmount;

    @Column(name = "MIN_TXN_AMOUNT")
    private Integer minTransactionAmount;

    @Column(name = "MAX_TXN_AMOUNT")
    private Integer maxTransactionAmount;

    @Column(name = "PROFILE_LIMIT")
    private String profileLimit;


//    ADD LATER
//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "MERCHANT")
//    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//    @ForeignKey(name="FRM_CUST_TP_MERCHANT_ID_FK1")
//    private Merchant merchant;

    @Column(name = "IS_OTP")
    private boolean isOTP;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public AMLCustomer getCustomerID() {
        return customerID;
    }

    public void setCustomerID(AMLCustomer customerID) {
        this.customerID = customerID;
    }

    public Integer getRelation() {
        return relation;
    }

    public void setRelation(Integer relation) {
        this.relation = relation;
    }

    public ChannelUI getChannel() {
        return channel;
    }

    public void setChannel(ChannelUI channel) {
        this.channel = channel;
    }

    public String getDestinationRelation() {
        return destinationRelation;
    }

    public void setDestinationRelation(String destinationRelation) {
        this.destinationRelation = destinationRelation;
    }

    public TransactionCode getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(TransactionCode transactionID) {
        this.transactionID = transactionID;
    }

    public String getTransactionCount() {
        return transactionCount;
    }

    public void setTransactionCount(String transactionCount) {
        this.transactionCount = transactionCount;
    }

    public Integer getAvgTransactionAmount() {
        return avgTransactionAmount;
    }

    public void setAvgTransactionAmount(Integer avgTransactionAmount) {
        this.avgTransactionAmount = avgTransactionAmount;
    }

    public Integer getMinTransactionAmount() {
        return minTransactionAmount;
    }

    public void setMinTransactionAmount(Integer minTransactionAmount) {
        this.minTransactionAmount = minTransactionAmount;
    }

    public Integer getMaxTransactionAmount() {
        return maxTransactionAmount;
    }

    public void setMaxTransactionAmount(Integer maxTransactionAmount) {
        this.maxTransactionAmount = maxTransactionAmount;
    }

    public String getProfileLimit() {
        return profileLimit;
    }

    public void setProfileLimit(String profileLimit) {
        this.profileLimit = profileLimit;
    }

//    public Merchant getMerchant() {
//        return merchant;
//    }
//
//    public void setMerchant(Merchant merchant) {
//        this.merchant = merchant;
//    }

    public boolean isOTP() {
        return isOTP;
    }

    public void setOTP(boolean OTP) {
        isOTP = OTP;
    }
}
