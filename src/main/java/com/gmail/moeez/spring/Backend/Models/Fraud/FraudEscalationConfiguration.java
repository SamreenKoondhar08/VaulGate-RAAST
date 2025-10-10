package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "FRAUD_ESCALATION_CONFIG")
public class FraudEscalationConfiguration  extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="FRAUD_ESCALATION_CONFIG_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRAUD_ESCALATION_CONFIG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRAUD_ESCALATION_CONFIG_SEQ")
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
    ///////////////////////////////////////////////////////////////////////////////////

    @Column(name = "RULE_ID")
    private Long ruleID;

    @Column(name = "RULE_TYPE")
    private String ruleType;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "ESCALATION_NAME")
    private String escalationName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREATOR_USER", referencedColumnName = "ID")
    private User creatorUser;

    @Column(name = "CREATION_DATE")
    private String creationDate;

    @Column(name = "ENABLED")
    private String enabled;

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }

    @Transient
    private FRMTransactionRules frmTransactionRule;

    @Transient
    private TxnBlockKey txnBlockKey;

    //Information About The FRMTransactionRules/TxnBlockKey is displayed in view through this String object
    @Transient
    private String transactionInfoView;


    ///////////////////////////////////////////////////////////////////////////////////


    public String getTransactionInfoView() {
        return transactionInfoView;
    }

    public void setTransactionInfoView(String transactionInfoView) {
        this.transactionInfoView = transactionInfoView;
    }

    public FRMTransactionRules getFrmTransactionRule() {
        return frmTransactionRule;
    }

    public void setFrmTransactionRule(FRMTransactionRules frmTransactionRule) {
        this.frmTransactionRule = frmTransactionRule;
    }

    public TxnBlockKey getTxnBlockKey() {
        return txnBlockKey;
    }

    public void setTxnBlockKey(TxnBlockKey txnBlockKey) {
        this.txnBlockKey = txnBlockKey;
    }

    public Long getRuleID() {
        return ruleID;
    }

    public void setRuleID(Long ruleID) {
        this.ruleID = ruleID;
    }

    public String getRuleType() {
        return ruleType;
    }

    public void setRuleType(String ruleType) {
        this.ruleType = ruleType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEscalationName() {
        return escalationName;
    }

    public void setEscalationName(String escalationName) {
        this.escalationName = escalationName;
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
        return  escalationName ;
    }
}
