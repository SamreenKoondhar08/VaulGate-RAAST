package com.gmail.moeez.spring.Backend.Models.SMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Created by Dawood on 3/30/2020.
 */
@Entity
@Table(name = "SMS_OTP_LOG")
public class SMSOTPLogs implements IEntity<Long> {

   @Id
   @Column(name="ID")
   private Long id;

   @Column(name = "MOBILE_NUMBER")
   private String mobileNumber;

   @Column(name = "OTP")
   private String OTP;

   @Column(name="CUSTOMER_TYPE")
   private String customerType;

   @Column(name="SMS_MESSAGE")
   private String smsMessage;

   @Column(name="IS_EXPIRED")
   private boolean isExpired;

   @Column(name="IS_VERIFIED")
   private boolean isVerified;

   @Column(name="REASON")
   private String reason;

   @Column(name="SENT_DATE_TIME")
   private String sentDateTime;

   @Column(name="CREATE_DATE_TIME")
   private String creationDateTime;

   @Column(name="EXPIRY_DATE_TIME")
   private String expiryDateTime;

   @Column(name="VERIFY_DATE_TIME")
   private String verifyDateTime;

   @Column(name="TXNREFNUM")
   private String txnRefNumber;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getOTP() {
        return OTP;
    }

    public void setOTP(String OTP) {
        this.OTP = OTP;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public String getSmsMessage() {
        return smsMessage;
    }

    public void setSmsMessage(String smsMessage) {
        this.smsMessage = smsMessage;
    }

    public boolean isExpired() {
        return isExpired;
    }

    public void setExpired(boolean expired) {
        isExpired = expired;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public void setVerified(boolean verified) {
        isVerified = verified;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getSentDateTime() {
        return sentDateTime;
    }

    public void setSentDateTime(String sentDateTime) {
        this.sentDateTime = sentDateTime;
    }

    public String getCreationDateTime() {
        return creationDateTime;
    }

    public void setCreationDateTime(String creationDateTime) {
        this.creationDateTime = creationDateTime;
    }

    public String getExpiryDateTime() {
        return expiryDateTime;
    }

    public void setExpiryDateTime(String expiryDateTime) {
        this.expiryDateTime = expiryDateTime;
    }

    public String getVerifyDateTime() {
        return verifyDateTime;
    }

    public void setVerifyDateTime(String verifyDateTime) {
        this.verifyDateTime = verifyDateTime;
    }

    public String getTxnRefNumber() {
        return txnRefNumber;
    }

    public void setTxnRefNumber(String txnRefNumber) {
        this.txnRefNumber = txnRefNumber;
    }
}
