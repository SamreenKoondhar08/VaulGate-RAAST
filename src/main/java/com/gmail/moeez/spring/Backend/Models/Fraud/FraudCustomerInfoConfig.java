package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Created by Mati on 09/01/2019.
 */
@Entity
@Table(name = "FRM_CUST_INFO_CONFIG")
public class FraudCustomerInfoConfig extends BaseEntity<Long> {
    @Id
    private Long id;

    @Column(name = "ENTITY")
    private String entity;

    @Column(name = "MINIMUM")
    private String minimum;

    @Column(name = "MAXIMUM")
    private String maximum;

    @Column(name = "RESP_CODE")
    private String respCode;

    @Column(name = "TXN")
    private String transaction;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getEntity() {
        return entity;
    }

    public void setEntity(String entity) {
        this.entity = entity;
    }

    public String getMinimum() {
        return minimum;
    }

    public void setMinimum(String minimum) {
        this.minimum = minimum;
    }

    public String getMaximum() {
        return maximum;
    }

    public void setMaximum(String maximum) {
        this.maximum = maximum;
    }

    public String getRespCode() {
        return respCode;
    }

    public void setRespCode(String respCode) {
        this.respCode = respCode;
    }

    public String getTransaction() {
        return transaction;
    }

    public void setTransaction(String transaction) {
        this.transaction = transaction;
    }
}
