package com.gmail.moeez.spring.Backend.Models.SMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Dawood on 3/30/2020.
 */
@Entity
@DynamicUpdate
@Table(name = "SMS_LOG")
public class SMSLogs implements IEntity<Long> {

    @Id
    @Column(name="ID")
    private Long id;

    @Column(name = "MOBILE_NUMBER")
    private String mobileNumber;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name="CUSTOMER_TYPE")
    private String customerType;

    @Column(name="SMS_MESSAGE")
    private String smsMessage;

    @Column(name="FIELDS")
    private String fields;

    @Column(name="REASON")
    private String reason;

    @Column(name="SENT_DATE_TIME")
    private String sentDateTime;

    @Column(name="CREATION_DATE_TIME")
    private String creationDateTime;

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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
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

    public String getFields() {
        return fields;
    }

    public void setFields(String fields) {
        this.fields = fields;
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
}
