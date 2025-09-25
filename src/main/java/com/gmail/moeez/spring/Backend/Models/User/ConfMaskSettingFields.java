package com.gmail.moeez.spring.Backend.Models.User;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by HP on 30/01/2019.
 */
@Entity
@Table(name = "CONF_MASKSETTING_FIELDS")
public class ConfMaskSettingFields implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CONF_MASKSETT_FIELDS_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CONF_MASKSETT_FIELDS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CONF_MASKSETT_FIELDS_ID_SEQ")
            })
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "MASK_SETTINGS_ID")
//    @ForeignKey(name = "maskField_Setting_fk")
    private ConfMaskSettings maskSettingsID;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "MASK_FIELD_ID")
//    @ForeignKey(name = "maskField_Setting_fk")
    private ConfMaskingFields maskFieldID;

    @Column(name = "MASK_TYPE")
    private String maskType;

    @Column(name = "MASK_CHARACTER")
    private Character maskCharacter;

    @Column(name = "START_INDEX")
    private Integer startPosition;

    @Column(name = "MASK_LENGTH")
    private Integer maskLength;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public ConfMaskSettings getMaskSettingsID() {
        return maskSettingsID;
    }

    public void setMaskSettingsID(ConfMaskSettings maskSettingsID) {
        this.maskSettingsID = maskSettingsID;
    }

    public ConfMaskingFields getMaskFieldID() {
        return maskFieldID;
    }

    public void setMaskFieldID(ConfMaskingFields maskFieldID) {
        this.maskFieldID = maskFieldID;
    }

    public String getMaskType() {
        return maskType;
    }

    public void setMaskType(String maskType) {
        this.maskType = maskType;
    }

    public Character getMaskCharacter() {
        return maskCharacter;
    }

    public void setMaskCharacter(Character maskCharacter) {
        this.maskCharacter = maskCharacter;
    }

    public Integer getStartPosition() {
        return startPosition;
    }

    public void setStartPosition(Integer startPosition) {
        this.startPosition = startPosition;
    }

    public Integer getMaskLength() {
        return maskLength;
    }

    public void setMaskLength(Integer maskLength) {
        this.maskLength = maskLength;
    }
}
