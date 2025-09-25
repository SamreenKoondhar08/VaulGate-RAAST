package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;


@Entity
@DynamicUpdate
@Table(name = "WS_SECURITY_PARAMS")
public class WebServiceSecurityParameters extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="SWITCH_REGEXID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "SWITCH_REGEXID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "SWITCH_REGEXID_SEQ")
            })
    private Long id;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    //////////////////////////////////////////////////////////////////////////////////

    @Column(name = "FIREBASETOKEN")
    private String firebaseToken;

    @Column(name = "DEVICEMODEL")
    private String deviceModel;

    @Column(name = "OPERATINGSYSTEM")
    private String operatingSystem;

    @Column(name = "SCREENRESOLUTION")
    private String screenResolution;

    @Column(name = "GPSLATITUDE")
    private String GPSLatitude;

    @Column(name = "GPSLONGITUDE")
    private String GPSLongtitude;

    @Column(name = "ROOTEDFLAG")
    private String rootedFlag;

    @Column(name = "BASEINTEGRITYFLAG")
    private String baseIntegrityFlag;

    @Column(name = "CTSPROFILEFLAG")
    private String ctsProfileFlag;

    @Column(name = "DEVICEID")
    private String deviceId;

    public String getFirebaseToken() {
        return firebaseToken;
    }

    public void setFirebaseToken(String firebaseToken) {
        this.firebaseToken = firebaseToken;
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

    public String getGPSLatitude() {
        return GPSLatitude;
    }

    public void setGPSLatitude(String GPSLatitude) {
        this.GPSLatitude = GPSLatitude;
    }

    public String getGPSLongtitude() {
        return GPSLongtitude;
    }

    public void setGPSLongtitude(String GPSLongtitude) {
        this.GPSLongtitude = GPSLongtitude;
    }

    public String getRootedFlag() {
        return rootedFlag;
    }

    public void setRootedFlag(String rootedFlag) {
        this.rootedFlag = rootedFlag;
    }

    public String getBaseIntegrityFlag() {
        return baseIntegrityFlag;
    }

    public void setBaseIntegrityFlag(String baseIntegrityFlag) {
        this.baseIntegrityFlag = baseIntegrityFlag;
    }

    public String getCtsProfileFlag() {
        return ctsProfileFlag;
    }

    public void setCtsProfileFlag(String ctsProfileFlag) {
        this.ctsProfileFlag = ctsProfileFlag;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

}
