package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

/**
 * Created by HP on 12/03/2019.
 */
@Entity
@Table(name = "CMS_CUST_DEVICE_INFO")
public class CMSCustomerDeviceInfo extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_CUST_DEVICE_INFO_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_CUST_DEVICE_INFO_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CUST_DEVICE_INFO_ID_SEQ")
            })
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "TXN_ID")
    @ForeignKey(name = "cust_device_txn_fk")
    private TransactionLog transactionID;

    @Column(name="CUST_ID")
    private String customerID;

    @Column(name="FIRE_BASE_TOKEN")
    private String fireBaseToken;

    @Column(name="DEVICE_MODEL")
    private String deviceModel;

    @Column(name="OS")
    private String operatingSystem;

    @Column(name="SCREEN_RESOLUTION")
    private String screenResolution;

    @Column(name="GPS_LATITUDE")
    private String gpsLatitude;

    @Column(name="GPS_LONGITUDE")
    private String gpslongitude;

    @Column(name="ROOTED_FLAG")
    private Boolean isRooted;

    @Column(name="BASE_INTEGRITY_FLAG")
    private Boolean isBaseIntegrated;

    @Column(name="CTS_PROFILE_FLAG")
    private Boolean isCTS;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public TransactionLog getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(TransactionLog transactionID) {
        this.transactionID = transactionID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getFireBaseToken() {
        return fireBaseToken;
    }

    public void setFireBaseToken(String fireBaseToken) {
        this.fireBaseToken = fireBaseToken;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    public String getScreenResolution() {
        return screenResolution;
    }

    public void setScreenResolution(String screenResolution) {
        this.screenResolution = screenResolution;
    }

    public String getGpsLatitude() {
        return gpsLatitude;
    }

    public void setGpsLatitude(String gpsLatitude) {
        this.gpsLatitude = gpsLatitude;
    }

    public String getGpslongitude() {
        return gpslongitude;
    }

    public void setGpslongitude(String gpslongitude) {
        this.gpslongitude = gpslongitude;
    }

    public Boolean getRooted() {
        return isRooted;
    }

    public void setRooted(Boolean rooted) {
        isRooted = rooted;
    }

    public Boolean getBaseIntegrated() {
        return isBaseIntegrated;
    }

    public void setBaseIntegrated(Boolean baseIntegrated) {
        isBaseIntegrated = baseIntegrated;
    }

    public Boolean getCTS() {
        return isCTS;
    }

    public void setCTS(Boolean CTS) {
        isCTS = CTS;
    }
}
