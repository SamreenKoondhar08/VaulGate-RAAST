package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Table;

/**
 * Created by HP on 10/8/2018.
 */
@Entity
@Table(name = "CMS_PROD_PRODUCTION")
public class CMSProdProductionCycle implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="CMS_PROD_PRODUCTION_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_PROD_PRODUCTION_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_PROD_PRODUCTION_SEQ")
            })
    private Long id;

    @Column(name = "PRODUCTION_STEP_NAME", updatable = false)
    private String productionStepName;

    @Column(name = "PRODUCTION_STEP_SEQUENCE")
    private Integer productionStepSequence;

    @Column(name = "IS_INCLUDED")
    private boolean isIncluded;

    @Column(name = "PREREQ_STEP", updatable = false)
    private String preReqStep;

    @Column(name = "PRODUCTION_STEP_CODE")
    private String productionStepCode;

    @Column(name = "CHANNEL_TYPE", updatable = false)
    private String channelType;

    @Column(name = "PRODUCT_ID")
    private String productID;

    public CMSProdProductionCycle()
    {}

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getProductionStepName() {
        return productionStepName;
    }

    public void setProductionStepName(String productionStepName) {
        this.productionStepName = productionStepName;
    }

    public Integer getProductionStepSequence() {
        return productionStepSequence;
    }

    public void setProductionStepSequence(Integer productionStepSequence) {
        this.productionStepSequence = productionStepSequence;
    }

    public boolean isIncluded() {
        return isIncluded;
    }

    public void setIncluded(boolean included) {
        isIncluded = included;
    }

    public String getPreReqStep() {
        return preReqStep;
    }

    public void setPreReqStep(String preReqStep) {
        this.preReqStep = preReqStep;
    }

    public String getProductionStepCode() {
        return productionStepCode;
    }

    public void setProductionStepCode(String productionStepCode) {
        this.productionStepCode = productionStepCode;
    }

    public String getChannelType() {
        return channelType;
    }

    public void setChannelType(String channelType) {
        this.channelType = channelType;
    }

    public String getProductID() {
        return productID;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    @Override
    public String toString() {
        return productionStepName;
    }
}
