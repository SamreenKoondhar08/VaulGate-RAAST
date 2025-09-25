package com.gmail.moeez.spring.Backend.Models.User;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

/**
 * Created by HP on 30/01/2019.
 */
@Entity
@Table(name = "CONF_MASKSETTINGS")
public class ConfMaskSettings implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CONF_MASKSETTINGS_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CONF_MASKSETTINGS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CONF_MASKSETTINGS_ID_SEQ")
            })
    private Long id;

    @Column(name = "MASK_SETTING_NAME")
    private String maskSettingName;

    @Column(name = "MASK_SETTING_DESC")
    private String maskSettingDesc;

    @Column(name = "MASK_SETTING_STATUS")
    private Boolean maskSettingStatus;

    @Column(name = "CREATED_ON")
    private String createdOn;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CREATED_BY")
    @ForeignKey(name = "maskSettings_User_fk")
    private User createdBy;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getMaskSettingName() {
        return maskSettingName;
    }

    public void setMaskSettingName(String maskSettingName) {
        this.maskSettingName = maskSettingName;
    }

    public String getMaskSettingDesc() {
        return maskSettingDesc;
    }

    public void setMaskSettingDesc(String maskSettingDesc) {
        this.maskSettingDesc = maskSettingDesc;
    }

    public Boolean getMaskSettingStatus() {
        return maskSettingStatus;
    }

    public void setMaskSettingStatus(Boolean maskSettingStatus) {
        this.maskSettingStatus = maskSettingStatus;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public String toString() {
        return maskSettingName;
    }
}
