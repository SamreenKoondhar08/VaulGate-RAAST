package com.gmail.moeez.spring.Backend.Models.Merchants;


import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

@Entity
@DynamicUpdate
@Table(name="MERCHANT_ACTIVITY_LOGOUT")
public class MerchantActivityLogout implements IEntity<Long> {


    @Id
    @GeneratedValue(generator="CUSTOMER_ACTIVITY_LOGOUT_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CUSTOMER_ACTIVITY_LOGOUT_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CUSTOMER_ACTIVITY_LOGOUT_SEQ")
            })


    private Long id;



    @Column(name="UPDATED_DATE")
    private String updated_Date;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="LAST_UPDATED_USER")
    private User update_user;

    @Column(name = "REASON")
    private String reason;

    @Column(name="MW_ID")
    private long mw_id;

    @Column(name="MW_USER_NAME")
    private String mw_username;

    @Column(name="MW_MOBILENUMBER")
    private String mw_mobilenumber;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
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


    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public long getMw_id() {
        return mw_id;
    }

    public void setMw_id(long mw_id) {
        this.mw_id = mw_id;
    }

    public String getMw_username() {
        return mw_username;
    }

    public void setMw_username(String mw_username) {
        this.mw_username = mw_username;
    }

    public String getMw_mobilenumber() {
        return mw_mobilenumber;
    }

    public void setMw_mobilenumber(String mw_mobilenumber) {
        this.mw_mobilenumber = mw_mobilenumber;
    }
}

