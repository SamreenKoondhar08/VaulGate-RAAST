package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "FRAUD_ESCALATION_CONFIG_DETAIL")
public class FraudEscalationConfigurationDetail extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="FRAUD_ESC_CONF_DETAIL_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRAUD_ESC_CONF_DETAIL_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRAUD_ESC_CONF_DETAIL_SEQ")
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ESC_CONF_ID", referencedColumnName = "ID")
    private FraudEscalationConfiguration fraudEscalationConfiguration;

    @Column(name = "ESCALATION_LEVEL")
    private String escalationLevel;

    @Column(name = "ESCALATION_INT_MIN")
    private String escalationIntervalInMin;

    @Column(name = "STATUS")
    private Boolean status;

    @Column(name = "ATTRIBUTE_CODE")
    private String attributeCode;

    @Column(name = "ATTRIBUTE_VALUE")
    private String attributeValue;

    @Column(name = "ATTRIBUTE_MESSAGE")
    private String attributeMessage;

    @Column(name = "ENABLED")
    private String enabled;

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }
    ///////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////////////////////////////////////////////////


    public FraudEscalationConfiguration getFraudEscalationConfiguration() {
        return fraudEscalationConfiguration;
    }

    public void setFraudEscalationConfiguration(FraudEscalationConfiguration fraudEscalationConfiguration) {
        this.fraudEscalationConfiguration = fraudEscalationConfiguration;
    }

    public String getEscalationLevel() {
        return escalationLevel;
    }

    public void setEscalationLevel(String escalationLevel) {
        this.escalationLevel = escalationLevel;
    }

    public String getEscalationIntervalInMin() {
        return escalationIntervalInMin;
    }

    public void setEscalationIntervalInMin(String escalationIntervalInMin) {
        this.escalationIntervalInMin = escalationIntervalInMin;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getAttributeCode() {
        return attributeCode;
    }

    public void setAttributeCode(String attributeCode) {
        this.attributeCode = attributeCode;
    }

    public String getAttributeValue() {
        return attributeValue;
    }

    public void setAttributeValue(String attributeValue) {
        this.attributeValue = attributeValue;
    }

    public String getAttributeMessage() {
        return attributeMessage;
    }

    public void setAttributeMessage(String attributeMessage) {
        this.attributeMessage = attributeMessage;
    }


}
