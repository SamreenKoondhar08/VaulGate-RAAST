package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

@Entity
@DynamicUpdate
@Table(name="CUSTOMER_ACTIVITY_LOGGING")
public class CustomerActivityLogging implements IEntity<Long> {


    @Id
    @GeneratedValue(generator="CUSTOMER_ACTIVITY_LOGGING_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CUSTOMER_ACTIVITY_LOGGING_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CUSTOMER_ACTIVITY_LOGGING_SEQ")
            })


    private Long id;


    @Column(name="OLD_STATUS")
    private String oldStatus;

    @Column(name="NEW_STATUS")
    private String newStatus;

    @Column(name="UPDATED_DATE")
    private String updated_Date;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="LAST_UPDATED_USER")
    private User update_user;

    ///////////////// Babar Added on 14/09/2022 ////////////////////

    @Column(name = "REASON")
    private String reason;

    ///////////////// Babar Added on 14/09/2022 ////////////////////



    ///////////////// Babar Added on 16/09/2022 ////////////////////


    @Column(name="MW_MOBILE_NUMBER")
    private String mw_mobile_number;

    @Column(name="MW_USER_NAME")
    private String mw_username;


    ///////////////// Babar Added on 16/09/2022 ////////////////////


    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }


    public String getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(String oldStatus) {
        this.oldStatus = oldStatus;
    }

    public String getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(String newStatus) {
        this.newStatus = newStatus;
    }

    public String getUpdated_Date() {
        return updated_Date;
    }

    public void setUpdated_Date(String updated_Date) {
        this.updated_Date = updated_Date;
    }

    public User getUpdate_user() {
        return update_user;
    }

    public void setUpdate_user(User update_user) {
        this.update_user = update_user;
    }

    public String getReason() { return reason; }

    public void setReason(String reason) { this.reason = reason; }

    public String getMw_mobile_number() {
        return mw_mobile_number;
    }

    public void setMw_mobile_number(String mw_mobile_number) {
        this.mw_mobile_number = mw_mobile_number;
    }

    public String getMw_username() {
        return mw_username;
    }

    public void setMw_username(String mw_username) {
        this.mw_username = mw_username;
    }
}
