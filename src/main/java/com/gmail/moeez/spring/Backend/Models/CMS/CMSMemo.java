package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import com.gmail.moeez.spring.Backend.Models.User.User;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

/**
 * Created by HP on 10/22/2018.
 */
@Entity
@Table(name = "CMS_MEMO")
public class CMSMemo extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_MEMO_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_MEMO_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_MEMO_ID_SEQ")
            })
    private Long id;

    @Column(name="MEMO_LOG_DATE")
    private String memoLogDate;

    @Column(name="MEMO_LOG_TIME")
    private String memoLogTime;

//    @Column(name="USER_ID")
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "USER_ID")
    @ForeignKey(name = "memo_user_fk")
    private User userID;

    @Column(name="CUSTOMER_ID")
    private String customerID;

    @Column(name="MEMO_DESCRIPTION")
    private String memoDescription;

//    @Column(name="MEMO_TYPE")
    @Embedded
    @AttributeOverrides({@AttributeOverride(name = "MEMO_TYPE", column = @Column(name = "memo_Type"))})
    private CMSMemoType memo_Type;

    @Column(name="MEMO_STATUS")
//    @Embedded
//    @AttributeOverrides({@AttributeOverride(name = "MEMO_STATUS", column = @Column(name = "memo_Status"))})
    private String memoStatus;

    @Column(name="COMPLAIN_ID")
    private String complaintID;

//    @Column(name="SEVERITY")
    @Embedded
    @AttributeOverrides({@AttributeOverride(name = "SEVERITY", column = @Column(name = "severity"))})
    private CMSMemoSeverity severity;

//    @Column(name="ASSIGNED_TO")
    @OneToOne(fetch = FetchType.EAGER, targetEntity = User.class)
    @JoinColumn(name = "ASSIGNED_TO")
    @ForeignKey(name = "memo_user_fk")
    private User assignedTo;

    @Column(name="MEMO_TAT")
    private String memoTAT;

//    @Column(name="MEMO_TAT_DURATION")
    @Embedded
    @AttributeOverrides({@AttributeOverride(name = "MEMO_TAT_DURATION", column = @Column(name = "memo_TAT_Duration"))})
    private CMSMemoTATDuration memo_TAT_Duration;

    @Column(name="ALTERNATE_EMAIL")
    private String alternateEmail;

    @Column(name="ALTERNATE_PHONE")
    private String alternatePhone;

    public CMSMemo()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getMemoLogDate() {
        return memoLogDate;
    }

    public void setMemoLogDate(String memoLogDate) {
        this.memoLogDate = memoLogDate;
    }

    public String getMemoLogTime() {
        return memoLogTime;
    }

    public void setMemoLogTime(String memoLogTime) {
        this.memoLogTime = memoLogTime;
    }

    public User getUserID() {
        return userID;
    }

    public void setUserID(User userID) {
        this.userID = userID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getMemoDescription() {
        return memoDescription;
    }

    public void setMemoDescription(String memoDescription) {
        this.memoDescription = memoDescription;
    }

//    public String getMemoType() {
//        return memoType;
//    }
//
//    public void setMemoType(String memoType) {
//        this.memoType = memoType;
//    }

    public String getMemoStatus() {
        return memoStatus;
    }

    public void setMemoStatus(String memoStatus) {
        this.memoStatus = memoStatus;
    }

    public String getComplaintID() {
        return complaintID;
    }

    public void setComplaintID(String complaintID) {
        this.complaintID = complaintID;
    }

//    public String getSeverity() {
//        return severity;
//    }
//
//    public void setSeverity(String severity) {
//        this.severity = severity;
//    }

    public User getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(User assignedTo) {
        this.assignedTo = assignedTo;
    }

    public String getMemoTAT() {
        return memoTAT;
    }

    public void setMemoTAT(String memoTAT) {
        this.memoTAT = memoTAT;
    }

//    public String getMemoTATDuration() {
//        return memoTATDuration;
//    }
//
//    public void setMemoTATDuration(String memoTATDuration) {
//        this.memoTATDuration = memoTATDuration;
//    }

    public String getAlternateEmail() {
        return alternateEmail;
    }

    public void setAlternateEmail(String alternateEmail) {
        this.alternateEmail = alternateEmail;
    }

    public String getAlternatePhone() {
        return alternatePhone;
    }

    public void setAlternatePhone(String alternatePhone) {
        this.alternatePhone = alternatePhone;
    }


    @Override
    public String toString() {
        return customerID;
    }
}
