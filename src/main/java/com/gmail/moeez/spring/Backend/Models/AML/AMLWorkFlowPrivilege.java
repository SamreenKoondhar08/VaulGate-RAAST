package com.gmail.moeez.spring.Backend.Models.AML;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "AML_WORKFLOW_PRIVILEGE")
public class AMLWorkFlowPrivilege extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="AML_WORKFLOW_PRIVILEGE_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "AML_WORKFLOW_PRIVILEGE_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "AML_WORKFLOW_PRIVILEGE_SEQ")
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

    @Column(name = "PRIVILEGE")
    private String privilege;

    public String getPrivilege() {
        return privilege;
    }

    public void setPrivilege(String privilege) {
        this.privilege = privilege;
    }

    @Override
    public String toString() {
        return  privilege ;
    }
}
