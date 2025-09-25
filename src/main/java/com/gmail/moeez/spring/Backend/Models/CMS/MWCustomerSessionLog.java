package com.gmail.moeez.spring.Backend.Models.CMS;


import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;


@Entity
@Table(name = "mw_cust_devc_sess_log")
public class MWCustomerSessionLog implements IEntity<Long> {

    @Id
    @GeneratedValue(generator = "MW_CUSTDVCSESS_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "MW_CUSTDVCSESS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MW_CUSTDVCSESS_ID_SEQ")
            })
    private Long id;

    @Column(name = "TOKEN")
    private String token;

    @Column(name = "CREATE_DATE_TIME")
    private String createdatetime;

    @Column(name = "EXPIRE_DATE_TIME")
    private String expiredatetime;

    @Column(name = "IS_EXPIRED")
    private Boolean isExpired;

    @Column(name = "MANUAL_EXP_DATETIME")
    private Long manualexpiredate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CUSTOMER")
    private MWCustomerSearchEntity mwCustomerSearchEntity;


    ///////////////////   Babar Added on 10/9/2022   /////////////////////////////


    @Column(name = "REASON")
    private String reason;


    /////////////////////////  Babar Added on 10/9/2022 ///////////////////////////////


    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getCreatedatetime() {
        return createdatetime;
    }

    public void setCreatedatetime(String createdatetime) {
        this.createdatetime = createdatetime;
    }

    public String getExpiredatetime() {
        return expiredatetime;
    }

    public void setExpiredatetime(String expiredatetime) {
        this.expiredatetime = expiredatetime;
    }

    public Boolean getExpired() {
        return isExpired;
    }

    public void setExpired(Boolean expired) {
        isExpired = expired;
    }

    public Long getManualexpiredate() {
        return manualexpiredate;
    }

    public void setManualexpiredate(Long manualexpiredate) {
        this.manualexpiredate = manualexpiredate;
    }

    public MWCustomerSearchEntity getMwCustomerSearchEntity() {
        return mwCustomerSearchEntity;
    }

    public void setMwCustomerSearchEntity(MWCustomerSearchEntity mwCustomerSearchEntity) {
        this.mwCustomerSearchEntity = mwCustomerSearchEntity;
    }

    public String getReason() { return reason; }

    public void setReason(String reason) {
        this.reason = reason;
    }


}
