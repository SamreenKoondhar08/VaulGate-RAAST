package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "mw_cust_config")
public class MWCustConfig implements IEntity<Long> {

    @Id
    private Long id;

    @Column(name = "CUSTOMER_TYPE")
    private String customertype;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name = "MOBILE_NUMBER")
    private String mobilenumber;

    @Column(name = "CUSTOMER_ID")
    private String customerid;

    @Column(name = "DEVICE_ID")
    private String deviceid;

    @Column(name = "FAIL_LOGIN_ATTEMPTS")
    private String failloginattempts;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomertype() {
        return customertype;
    }

    public void setCustomertype(String customertype) {
        this.customertype = customertype;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getMobilenumber() {
        return mobilenumber;
    }

    public void setMobilenumber(String mobilenumber) {
        this.mobilenumber = mobilenumber;
    }

    public String getCustomerid() {
        return customerid;
    }

    public void setCustomerid(String customerid) {
        this.customerid = customerid;
    }

    public String getDeviceid() {
        return deviceid;
    }

    public void setDeviceid(String deviceid) {
        this.deviceid = deviceid;
    }

    public String getFailloginattempts() {
        return failloginattempts;
    }

    public void setFailloginattempts(String failloginattempts) {
        this.failloginattempts = failloginattempts;
    }
}
