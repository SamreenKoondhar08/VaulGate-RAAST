package com.gmail.moeez.spring.Backend.Models.Merchants;


import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

/**
 * Created by Raza on 10/04/2019.
 */

@Entity
@Table(name = "mw_merchant_sess_log")
    public class MWMerchantSessionLog implements IEntity<Long> {

    @Id
    @GeneratedValue(generator="MW_MRCHNTSESS_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "MW_MRCHNTSESS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MW_MRCHNTSESS_ID_SEQ")
            })
    private Long id;

    @Column(name = "TOKEN")
    private String token;

    @Column(name = "CREATE_DATE_TIME")
    private String createdatetime;

    @Column(name = "EXPIRE_DATE_TIME")
    private String expiredatetime;

    @Column(name = "IS_EXPIRED")
    private Boolean isExpired;   // private Date expireDate; Raza will update This

    @Column(name = "MANUAL_EXP_DATETIME")
    private Long manualexpiredate;   // private Date expireDate; Raza will update This

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "merchant")
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="MW_SESS_AGNT_FK")
    private MWMerchant merchant;

    @Column(name = "REASON")
    private String reason;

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


    public MWMerchant getMerchant() {
        return merchant;
    }

    public void setMerchant(MWMerchant merchant) {
        this.merchant = merchant;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
