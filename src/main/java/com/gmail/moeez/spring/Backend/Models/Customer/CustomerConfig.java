package com.gmail.moeez.spring.Backend.Models.Customer;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

@Entity
@DynamicUpdate
@Table(name = "MW_CUST_CONFIG")
public class CustomerConfig implements IEntity<Long> {
    @Id
    @GeneratedValue(generator = "SMS_CONFIG_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "SMS_CONFIG_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "SMS_CONFIG_ID_SEQ")
            })
    private Long id;

    @Column(name = "CUSTOMER_TYPE")
    private String customerType;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name = "MOBILE_NUMBER")
    private String mobileNumber;

    @Column(name = "CUSTOMER_ID")
    private String customerId;

    @Column(name = "DEVICE_ID")
    private String deviceId;

    @Column(name = "FAIL_LOGIN_ATTEMPTS")
    private String failLoginAttempts;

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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getFailLoginAttempts() {
        return failLoginAttempts;
    }

    public void setFailLoginAttempts(String failLoginAttempts) {
        this.failLoginAttempts = failLoginAttempts;
    }
}
