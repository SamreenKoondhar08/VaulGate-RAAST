package com.gmail.moeez.spring.Backend.Models.DeviceBind;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalDateTime;


@Entity
@DynamicUpdate
@Table(name = "GLOBAL_DEVICE_BIND_MAKER_CHECKER_HISTORY")
public class GlobalDeviceBindMakerCheckerHistory extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="GLOBAL_DEVICE_BIND_MAKER_CHECKER_HISTORY_SEQ-gen")
    @GenericGenerator(name = "GLOBAL_DEVICE_BIND_MAKER_CHECKER_HISTORY_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "GLOBAL_DEVICE_BIND_MAKER_CHECKER_HISTORY_SEQ")
            })
    private Long id;

    @Column(name = "MAKE_TIME", columnDefinition = "TIMESTAMP")
    private LocalDateTime makeTime;



    @Column(name = "CHECK_TIME", columnDefinition = "TIMESTAMP")
    private LocalDateTime checkTime;

    @Column(name = "MAKER_USER")
    private String makerUsername;

    @Column(name = "CHECKER_USER")
    private String checkerUsername;

    @Column(name = "CHECKER_STATUS")
    private String checkerStatus;

    @Column(name = "MAKER_STATUS")
    private String makerStatus;

    @Column(name="GLOBAL_DEVICE_BIND_CHECK")
    private Integer globalDeviceBindCheck;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getMakeTime() {
        return makeTime;
    }

    public void setMakeTime(LocalDateTime makeTime) {
        this.makeTime = makeTime;
    }

    public LocalDateTime getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(LocalDateTime checkTime) {
        this.checkTime = checkTime;
    }

    public String getMakerUsername() {
        return makerUsername;
    }

    public void setMakerUsername(String makerUsername) {
        this.makerUsername = makerUsername;
    }

    public String getCheckerUsername() {
        return checkerUsername;
    }

    public void setCheckerUsername(String checkerUsername) {
        this.checkerUsername = checkerUsername;
    }

    public String getCheckerStatus() {
        return checkerStatus;
    }

    public void setCheckerStatus(String checkerStatus) {
        this.checkerStatus = checkerStatus;
    }

    public String getMakerStatus() {
        return makerStatus;
    }

    public void setMakerStatus(String makerStatus) {
        this.makerStatus = makerStatus;
    }

    public Integer getGlobalDeviceBindCheck() {
        return globalDeviceBindCheck;
    }

    public void setGlobalDeviceBindCheck(Integer globalDeviceBindCheck) {
        this.globalDeviceBindCheck = globalDeviceBindCheck;
    }
}
