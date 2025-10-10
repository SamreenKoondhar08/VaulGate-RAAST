package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by HP on 12/03/2019.
 */
@Entity
@Table(name = "FRM_DEVICE_RULE")
public class FRMDeviceRule extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="FRM_DEVICE_RULE_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRM_DEVICE_RULE_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRM_DEVICE_RULE_ID_SEQ")
            })
    private Long id;

    @Column(name="ENTITY")
    private String entity;

    @Column(name="OPERATOR")
    private String operator;

    @Column(name = "VALUE")
    private String value;

    @Column(name="LOWER_VALUE")
    private String lowerValue;

    @Column(name="UPPER_VALUE")
    private String upperValue;

    @Column(name="APPLICABLE_ON")
    private String applicableOn;

    @Column(name="RULE_DESCRIPTION")
    private String ruleDescription;

    @Transient
    private String entityDescription;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getEntity() {
        return entity;
    }

    public void setEntity(String entity) {
        this.entity = entity;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getLowerValue() {
        return lowerValue;
    }

    public void setLowerValue(String lowerValue) {
        this.lowerValue = lowerValue;
    }

    public String getUpperValue() {
        return upperValue;
    }

    public void setUpperValue(String upperValue) {
        this.upperValue = upperValue;
    }

    public String getApplicableOn() {
        return applicableOn;
    }

    public void setApplicableOn(String applicableOn) {
        this.applicableOn = applicableOn;
    }

    public String getRuleDescription() {
        return ruleDescription;
    }

    public void setRuleDescription(String ruleDescription) {
        this.ruleDescription = ruleDescription;
    }

    public String getEntityDescription() {

        if(this.getEntity().equals("IMEI"))
            entityDescription = "IMEI";
        if(this.getEntity().equals("LAST_TXN_DT"))
            entityDescription = "Last Transaction Date Time";
        if(this.getEntity().equals("LAST_IP"))
            entityDescription = "Last IP Address";
        if(this.getEntity().equals("LAST_GPS_LAT"))
            entityDescription = "Last GPS Latitude";
        if(this.getEntity().equals("LAST_GPS_LON"))
            entityDescription = "Last GPS Longitude";
        if(this.getEntity().equals("LAST_TXN_TIME"))
            entityDescription = "Last Transaction Time";
        if(this.getEntity().equals("APP_VERSION"))
            entityDescription = "App Version";
        if(this.getEntity().equals("MODEL"))
            entityDescription = "Model";
        if(this.getEntity().equals("OS"))
            entityDescription = "Operating System";
        if(this.getEntity().equals("SCREEN_RES"))
            entityDescription = "Screen Resolution";

        return entityDescription;
    }

    public void setEntityDescription(String entityDescription) {
        this.entityDescription = entityDescription;
    }
}
