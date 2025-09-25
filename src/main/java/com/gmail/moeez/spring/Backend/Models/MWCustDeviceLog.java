package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSKycStatus;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

@Entity
@Table(name = "mw_cust_devc_log")
public class MWCustDeviceLog implements IEntity<Long> {

    //Table has more columns, currently defined only that are used
    @Id
    private Long id;

    @Column(name = "AGENT")
    private String agent;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CUSTOMER")
    private MWCustomer customerId;

    @Column(name = "DEVICE_ID")
    private String deviceId;

    @Column(name = "DEVICE_MODEL")
    private String deviceModel;
    ////// added by fatima 18/6/25 /////////

    @Column(name = "OPERATING_SYSTEM")
    private String operatingSystem;

    @Column(name = "SCREEN_RESOLUTION")
    private String screen_resolution;

    @Column(name = "IS_ROOTED")
    private String isRooted;

    @Column(name = "BASE_INTEGRITY")
    private String baseIntegrity;

    @Column(name = "CTS_PROFILE")
    private String ctsProfile;

    @Column(name = "FIREBASETOKEN")
    private String fireBaseToken;

    @Column(name = "IMSI")
    private String IMSI;

    @Column(name = "IMEI")
    private String IMEI;

    @Column(name = "ICCID")
    private String ICCID;

    @Column(name = "UUID")
    private String UUID;

    ////// added by fatima 18/6/25 /////////


    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public MWCustomer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(MWCustomer customerId) {
        this.customerId = customerId;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }
    public String getDeviceModel() {
        return deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }
    ////// added by fatima 18/6/25 /////////

    public String getAgent() {
        return agent;
    }

    public void setAgent(String agent) {
        this.agent = agent;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    public String getScreen_resolution() {
        return screen_resolution;
    }

    public void setScreen_resolution(String screen_resolution) {
        this.screen_resolution = screen_resolution;
    }

    public String getIsRooted() {
        return isRooted;
    }

    public void setIsRooted(String isRooted) {
        this.isRooted = isRooted;
    }

    public String getBaseIntegrity() {
        return baseIntegrity;
    }

    public void setBaseIntegrity(String baseIntegrity) {
        this.baseIntegrity = baseIntegrity;
    }

    public String getCtsProfile() {
        return ctsProfile;
    }

    public void setCtsProfile(String ctsProfile) {
        this.ctsProfile = ctsProfile;
    }

    public String getFireBaseToken() {
        return fireBaseToken;
    }

    public void setFireBaseToken(String fireBaseToken) {
        this.fireBaseToken = fireBaseToken;
    }

    public String getIMSI() {
        return IMSI;
    }

    public void setIMSI(String IMSI) {
        this.IMSI = IMSI;
    }

    public String getIMEI() {
        return IMEI;
    }

    public void setIMEI(String IMEI) {
        this.IMEI = IMEI;
    }

    public String getICCID() {
        return ICCID;
    }

    public void setICCID(String ICCID) {
        this.ICCID = ICCID;
    }

    public String getUUID() {
        return UUID;
    }

    public void setUUID(String UUID) {
        this.UUID = UUID;
    }
    ////// added by fatima 18/6/25 /////////

}
