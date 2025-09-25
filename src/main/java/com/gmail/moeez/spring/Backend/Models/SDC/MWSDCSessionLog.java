package com.gmail.moeez.spring.Backend.Models.SDC;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;

import javax.persistence.*;

@Entity
@Table(name = "mw_sdc_sess_log")
public class MWSDCSessionLog implements IEntity<Long> {

    @Id
    private Long id;

    @Column(name = "TOKEN")
    private String token;

    @Column(name = "CREATE_DATE_TIME")
    private String createdatetime;

    @Column(name = "EXPIRE_DATE_TIME")
    private String expiredatetime;

    @Column(name = "IS_EXPIRED")
    private Boolean isExpired;   //private Date expireDate; Raza will update This

    @Column(name = "MANUAL_EXP_DATETIME")
    private Long manualexpiredate;   //private Date expireDate; Raza will update This

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sdc")
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    private MWSDC mwsdc;


    @Column(name = "REASON")
    private String  reason;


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

    public MWSDC getMwsdc() {
        return mwsdc;
    }

    public void setMwsdc(MWSDC mwsdc) {
        this.mwsdc = mwsdc;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
