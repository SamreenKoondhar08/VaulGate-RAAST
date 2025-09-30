package com.gmail.moeez.spring.Backend.Models.PACSConfiguration;


import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Samreen Koondhar on 2025/09/29.
 */
@Entity
@DynamicUpdate
@Table(name = "PACS_CONFIGURATION")
public class PACSConfiguration implements IEntity<Long> {

    @Id
    @GeneratedValue(generator="PACS_CONFIG_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "PACS_CONFIG_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "PACS_CONFIG_ID_SEQ")
            })
    private Long id;

    @Column(name = "REQTYPE")
    private String reqType;

    @Column(name = "ORIGMSGTYPE")
    private String origMsgType;

    @Column(name = "TRANSTATUS")
    private String tranStatus;

    @Column(name = "REASONCODE")
    private String reasonCode;

    @Column(name = "REASONDESC")
    private String reasonDesc;

    @Column(name = "ISENABLED")
    private Integer isEnabled;

    @Column(name = "ACTIONREVERT")
    private Integer actionRevert;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getReqType() {
        return reqType;
    }

    public void setReqType(String reqType) {
        this.reqType = reqType;
    }

    public String getOrigMsgType() {
        return origMsgType;
    }

    public void setOrigMsgType(String origMsgType) {
        this.origMsgType = origMsgType;
    }

    public String getTranStatus() {
        return tranStatus;
    }

    public void setTranStatus(String tranStatus) {
        this.tranStatus = tranStatus;
    }

    public String getReasonCode() {
        return reasonCode;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public String getReasonDesc() {
        return reasonDesc;
    }

    public void setReasonDesc(String reasonDesc) {
        this.reasonDesc = reasonDesc;
    }

    public Integer getIsEnabled() {
        return isEnabled;
    }

    public void setIsEnabled(Integer isEnabled) {
        this.isEnabled = isEnabled;
    }

    public Integer getActionRevert() {
        return actionRevert;
    }

    public void setActionRevert(Integer actionRevert) {
        this.actionRevert = actionRevert;
    }
}