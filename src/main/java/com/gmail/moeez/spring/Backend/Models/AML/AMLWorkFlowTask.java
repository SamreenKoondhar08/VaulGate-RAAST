package com.gmail.moeez.spring.Backend.Models.AML;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "AML_WORKFLOW_TASK")
public class AMLWorkFlowTask extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="AML_WORKFLOW_TASK_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "AML_WORKFLOW_TASK_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "AML_WORKFLOW_TASK_SEQ")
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AML_RISK_ID", referencedColumnName = "ID")
    private AMLRiskConfig amlRiskConfig;

    @Column(name = "POLICY_TYPE")
    private String policyType;

    public AMLRiskConfig getAmlRiskConfig() {
        return amlRiskConfig;
    }

    public void setAmlRiskConfig(AMLRiskConfig amlRiskConfig) {
        this.amlRiskConfig = amlRiskConfig;
    }

    public String getPolicyType() {
        return policyType;
    }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }
}
