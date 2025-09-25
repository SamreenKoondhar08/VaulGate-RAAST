package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by HP on 5/14/2018.
 */
@Entity
@Table(name = "AGENT_ACCOUNT_TYPES")
//@PrimaryKeyJoinColumn(name = "ID")
public class AgentAccountTypes extends BaseEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="AGENT_ACCOUNT_TYPES_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "AGENT_ACCOUNT_TYPES_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "AGENT_ACCOUNT_TYPES_ID_SEQ")
            })
    private Long Id;

    @Column(name="AGENT_ID")
    private Long AgentID;

    @Column(name="ACCOUNT_TYPE")
    private String accountType;

    public AgentAccountTypes()
    {}

    @Override
    public Long getId() {
        return Id;
    }

    @Override
    public void setId(Long id) {
        Id = id;
    }

    public Long getAgentID() {
        return AgentID;
    }

    public void setAgentID(Long agentID) {
        AgentID = agentID;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
