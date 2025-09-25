package com.gmail.moeez.spring.Backend.Models.DeviceBind;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
@Entity
@DynamicUpdate
@Table(name = "GLOBAL_DEVICE_BIND_AUDIT")
public class DeviceBindGlobalAuditLogging {

    @Id
    @GeneratedValue(generator="DEVICE_BIND_GLOBAL_AUDIT_LOGGING_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "DEVICE_BIND_GLOBAL_AUDIT_LOGGING_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "DEVICE_BIND_GLOBAL_AUDIT_LOGGING_SEQ")
            })
//    SMS_OTP_LOGS_AUDIT_LOGGING_ID_SEQ
    private Long id;


//    @Column(name = "CATEGORY")
//    private String category;

    @Column(name="PREVIOUS_STATUS")
    private String previousStatus;

    @Column(name="UPDATED_STATUS")
    private String updatedStatus;



    @Column(name="UPDATE_DATETIME")
    private String updateDateTime;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "UPDATEBY_USERID")
    private User update_user;




    public User getUpdate_user() {
        return update_user;
    }

    public void setUpdate_user(User update_user) {
        this.update_user = update_user;
    }

    public String getUpdateDateTime() {
        return updateDateTime;
    }

    public void setUpdateDateTime(String updateDateTime) {
        this.updateDateTime = updateDateTime;
    }

    public String getUpdatedStatus() {
        return updatedStatus;
    }

    public void setUpdatedStatus(String updatedStatus) {
        this.updatedStatus = updatedStatus;
    }
    public String getPreviousStatus() {
        return previousStatus;
    }
    public void setPreviousStatus(String previousStatus) {
        this.previousStatus = previousStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}


