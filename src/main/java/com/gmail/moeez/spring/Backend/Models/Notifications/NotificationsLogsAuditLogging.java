package com.gmail.moeez.spring.Backend.Models.Notifications;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;


/**
 * Created by Huzaifa on 10/6/2022.
 */

@Entity
@DynamicUpdate
@Table(name = "NOTIFICATIONS_LOGS_AUDIT_LOGGING")
public class NotificationsLogsAuditLogging implements IEntity<Long> {

    @Id
    @GeneratedValue(generator="NOTIFICATIONS_LOGS_AUDIT_LOGGING_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "NOTIFICATIONS_LOGS_AUDIT_LOGGING_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "NOTIFICATIONS_LOGS_AUDIT_LOGGING_ID_SEQ")
            })
    private Long id;

    @Column(name = "MOBILE_NUMBER")
    private String mobileNumber;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name="CUSTOMER_TYPE")
    private String customerType;

    @Column(name="SMS_MESSAGE")
    private String smsMessage;

    @Column(name="REASON")
    private String reason;

    @Column(name="UPDATE_DATETIME")
    private String updateDateTime;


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

    public String getUpdateDateTime() {
        return updateDateTime;
    }

    public void setUpdateDateTime(String updateDateTime) {
        this.updateDateTime = updateDateTime;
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

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

}

