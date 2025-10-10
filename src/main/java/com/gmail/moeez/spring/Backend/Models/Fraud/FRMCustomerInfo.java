package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.AML.AMLCustomer;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by HP on 04/01/2019.
 */
@Entity
@Table(name = "FRM_CUST_DEVICE")
public class FRMCustomerInfo implements IEntity<Long> {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "IMEI")
    private String imei;

    @Column(name = "LAST_TXN_DT")
    private String lastTransactionDT;

    @Column(name = "LAST_IP")
    private String lastIP;

    @Column(name = "LAST_GPS_LAT")
    private String lastGPSLatitude;

    @Column(name = "LAST_GPS_LON")
    private String lastGPSLongitude;

//    @Column(name = "CUSTOMER_ID")
//    private String customerID;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID", referencedColumnName = "CUSTOMER_ID")
    private AMLCustomer customerID;

    @Column(name = "LAST_TXN_TIME")
    private String lastTxnTime;

    @Column(name = "APP_VERSION")
    private String appVersion;

    @Column(name = "FULL_CONTROL")
    private boolean fullControl;

    @Column(name = "IS_ROOT")
    private boolean isRoot;

    @Column(name = "MODEL")
    private String model;

    @Column(name = "OS")
    private String operatingSystem;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getImei() {
        return imei;
    }

    public void setImei(String imei) {
        this.imei = imei;
    }

    public String getLastTransactionDT() {
        return lastTransactionDT;
    }

    public void setLastTransactionDT(String lastTransactionDT) {
        this.lastTransactionDT = lastTransactionDT;
    }

    public String getLastIP() {
        return lastIP;
    }

    public void setLastIP(String lastIP) {
        this.lastIP = lastIP;
    }

    public String getLastGPSLatitude() {
        return lastGPSLatitude;
    }

    public void setLastGPSLatitude(String lastGPSLatitude) {
        this.lastGPSLatitude = lastGPSLatitude;
    }

    public String getLastGPSLongitude() {
        return lastGPSLongitude;
    }

    public void setLastGPSLongitude(String lastGPSLongitude) {
        this.lastGPSLongitude = lastGPSLongitude;
    }

    public AMLCustomer getCustomerID() {
        return customerID;
    }

    public void setCustomerID(AMLCustomer customerID) {
        this.customerID = customerID;
    }

    public String getLastTxnTime() {
        return lastTxnTime;
    }

    public void setLastTxnTime(String lastTxnTime) {
        this.lastTxnTime = lastTxnTime;
    }

    public String getAppVersion() {
        return appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    public boolean isFullControl() {
        return fullControl;
    }

    public void setFullControl(boolean fullControl) {
        this.fullControl = fullControl;
    }

    public boolean isRoot() {
        return isRoot;
    }

    public void setRoot(boolean root) {
        isRoot = root;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }
}
