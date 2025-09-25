package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "mw_cust_devc_bind_config")
public class MWCustDeviceBindConfig implements IEntity<Long> {

    @Id
    private Long id;

    @Column(name = "CUSTOMER_TYPE")
    private String customerType;


    @Column(name = "MAX_ALLOWED_DEVICES")
    private String maxAllowedDevices;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public String getMaxAllowedDevices() {
        return maxAllowedDevices;
    }

    public void setMaxAllowedDevices(String maxAllowedDevices) {
        this.maxAllowedDevices = maxAllowedDevices;
    }


}
