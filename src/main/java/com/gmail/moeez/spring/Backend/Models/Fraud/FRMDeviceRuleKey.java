package com.gmail.moeez.spring.Backend.Models.Fraud;


import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

@Entity
@Table(name = "FRM_DEVICE_RULE_KEY")
public class FRMDeviceRuleKey implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="FRM_DEVICE_RULE_KEY_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRM_DEVICE_RULE_KEY_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRM_DEVICE_RULE_KEY_SEQ")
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

    //////////////////////////////////////////////////////////


    @Column(name = "RULE_NAME")
    private String ruleName;

    @Column(name = "RULE_DESCRIPTION")
    private String description;



    //////////////////////////////////////////////////////////////////////////////////
//    @Column(name = "APPLICABLE_ON")
//    private String applicableOn;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TXN_CODE", referencedColumnName = "TXN_CODE")
    private TransactionCode transactionCode;

    public TransactionCode getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(TransactionCode transactionCode) {
        this.transactionCode = transactionCode;
    }


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CHANNEL_ID", referencedColumnName = "CHANNEL_ID")
    private ChannelUI channelUI;

    public ChannelUI getChannelUI() {
        return channelUI;
    }

    public void setChannelUI(ChannelUI channelUI) {
        this.channelUI = channelUI;
    }

    //////////////////////////////////////////////////////////////////////////////////


//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "RESPONSE_CODE", referencedColumnName = "CODE")
//    private SwitchRespCodes respCodes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESPONSE_CODE", referencedColumnName = "CODE")
    private FRMResponse respCodes;


    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CREATOR_USER")
    @ForeignKey(name = "amlSevConf_CreateUser_fk")
    private User creatorUser;

    @Column(name = "CREATION_DATE")
    private String creationDate;

    @Column(name = "ENABLED")
    private String enabled;

    @Column(name = "IS_SYSTEM_RULE")
    private String isSystemRule;

    public String getIsSystemRule() {
        return isSystemRule;
    }

    public void setIsSystemRule(String isSystemRule) {
        this.isSystemRule = isSystemRule;
    }

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public FRMResponse getRespCodes() {
        return respCodes;
    }

    public void setRespCodes(FRMResponse respCodes) {
        this.respCodes = respCodes;
    }

    public User getCreatorUser() {
        return creatorUser;
    }

    public void setCreatorUser(User creatorUser) {
        this.creatorUser = creatorUser;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    @Override
    public String toString() {
        return ruleName ;
    }
}
