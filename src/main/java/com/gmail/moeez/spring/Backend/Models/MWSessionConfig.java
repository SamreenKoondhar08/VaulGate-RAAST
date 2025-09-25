package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "mw_session_config")
public class MWSessionConfig implements IEntity<Long> {

    @Id
    private Long id;

    @Column(name = "CUSTOMER_TYPE")
    private String customerType;

    @Column(name = "SESSIONTIME_MIN")
    private String sessionTimeMin;

    @Column(name = "IDLETIME_MIN")
    private String idleTimeMin;

    @Column(name = "DEVICE_BINDING")
    private String deviceBinding;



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

    public String getDeviceBinding() {
        return deviceBinding;
    }

    public void setDeviceBinding(String deviceBinding) {
        this.deviceBinding = deviceBinding;
    }

    public String getSessionTimeMin() {
        return sessionTimeMin;
    }

    public void setSessionTimeMin(String sessionTimeMin) {
        this.sessionTimeMin = sessionTimeMin;
    }

    public String getIdleTimeMin() {
        return idleTimeMin;
    }

    public void setIdleTimeMin(String idleTimeMin) {
        this.idleTimeMin = idleTimeMin;
    }
}
