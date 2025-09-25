package com.gmail.moeez.spring.Backend.Models.SettingModels;


import com.gmail.moeez.spring.Backend.Models.TransactionCode;

import javax.persistence.*;

@Entity
@Table(name = "email_otp_setting")
public class EmailsSetting {

    @Id
    @GeneratedValue(generator = "EMAIL_OTP_SETTING_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "EMAIL_OTP_SETTING_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "EMAIL_OTP_SETTING_ID_SEQ")
            })
    private Long id;

    @Column(name = "CUSTOMER_TYPE")
    private String customer_type;

    @Column(name="DATA_TYPE")
    private String data_type;

    @Column(name="LENGTH")
    private String length;

    @Column(name="TRAN_TYPE")
    private String tran_type;

    @Column(name="ENABLED")
    private String enabled;

    public EmailsSetting() {
    }

    public EmailsSetting(Long id, String customer_type, String data_type, String length, String tran_type, String enabled) {
        this.id = id;
        this.customer_type = customer_type;
        this.data_type = data_type;
        this.length = length;
        this.tran_type = tran_type;
        this.enabled = enabled;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomer_type() {
        return customer_type;
    }

    public void setCustomer_type(String customer_type) {
        this.customer_type = customer_type;
    }

    public String getData_type() {
        return data_type;
    }

    public void setData_type(String data_type) {
        this.data_type = data_type;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public String getTran_type() {
        return tran_type;
    }

    public void setTran_type(String tran_type) {
        this.tran_type = tran_type;
    }

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }

    public String getCustomerType() {
        return getCustomer_type();
    }

    public void setCustomerType(String s) {
        setCustomer_type(s);
    }

    public Boolean getBoolEnabled() {
        if(getEnabled().equals("1"))
            return true;
        else return false;
    }
}
