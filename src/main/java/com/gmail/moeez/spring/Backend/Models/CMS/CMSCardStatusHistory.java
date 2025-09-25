package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Created by HP on 1/2/2018.
 */
@Entity
@Table(name = "CMS_CARD_STATUS_HISTORY")
//@PrimaryKeyJoinColumn(name = "ID")
public class CMSCardStatusHistory implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_CARD_STATUS_CHANGE_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_CARD_STATUS_CHANGE_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CARD_STATUS_CHANGE_SEQ")
            })
    @Column(name = "ID")
    private Long id;

    @Column(name = "USERNAME")
    private String userName;

    @Column(name = "SYSTEM_IP")
    private String systemIp;

    @Column(name = "CARD_NUMBER", updatable = false)
    private String cardNumber;

    @Column(name = "PREV_STATUS")
    private String previousStatus;

    @Column(name = "CHANGED_STATUS")
    private String changedStatus;

    @Column(name = "STATUS_CHANGE_DATE", updatable = false)
    private String statusChangeDate;

    @Column(name = "CUSTOMER_ID")
    private String customerID;

    @Transient
    private String maskCardNumber;

    public CMSCardStatusHistory()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long aLong) {
        id = aLong;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getSystemIp() {
        return systemIp;
    }

    public void setSystemIp(String systemIp) {
        this.systemIp = systemIp;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getPreviousStatus() {
        return previousStatus;
    }

    public void setPreviousStatus(String previousStatus) {
        this.previousStatus = previousStatus;
    }

    public String getChangedStatus() {
        return changedStatus;
    }

    public void setChangedStatus(String changedStatus) {
        this.changedStatus = changedStatus;
    }

    public String getStatusChangeDate() {
        DateFormat format = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
        Date currSettDate = null;

        try {
            currSettDate = format.parse(statusChangeDate);

            DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
            statusChangeDate = df.format(currSettDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return statusChangeDate;
        //return statusChangeDate;
    }

    public void setStatusChangeDate(String statusChangeDate) {
        this.statusChangeDate = statusChangeDate;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getMaskCardNumber() {
        return maskCardNumber;
    }

    public void setMaskCardNumber(String maskCardNumber) {
        this.maskCardNumber = maskCardNumber;
    }
}
