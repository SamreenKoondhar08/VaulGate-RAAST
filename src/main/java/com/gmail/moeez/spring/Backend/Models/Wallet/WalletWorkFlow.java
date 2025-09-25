package com.gmail.moeez.spring.Backend.Models.Wallet;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by HP on 12/3/2018.
 */
@Entity
@Table(name="WALLET_WORKFLOW")
public class WalletWorkFlow implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="WALLET_WORK_FLOW_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "WALLET_WORK_FLOW_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "WALLET_WORK_FLOW_ID_SEQ")
            })
    private Long id;

    @Column(name="WORK_FLOW_TITLE")
    private String workFlowTitle;

    @Column(name="WORK_FLOW_DESC")
    private String workFlowDescription;

    @Column(name="STATUS")
    private boolean status;

    @Column(name="CREATED_ON")
    private String createdOn;

    @Column(name="LAST_UPDATED_ON")
    private String lastUpdatedOn;

    public WalletWorkFlow()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getWorkFlowTitle() {
        return workFlowTitle;
    }

    public void setWorkFlowTitle(String workFlowTitle) {
        this.workFlowTitle = workFlowTitle;
    }

    public String getWorkFlowDescription() {
        return workFlowDescription;
    }

    public void setWorkFlowDescription(String workFlowDescription) {
        this.workFlowDescription = workFlowDescription;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    public String getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(String lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
    }

    @Override
    public String toString() {
        return String.format("%s", this.workFlowTitle);
    }
}
