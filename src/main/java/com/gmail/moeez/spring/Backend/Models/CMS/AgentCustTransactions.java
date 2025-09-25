package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by HP on 5/14/2018.
 */
@Entity
@Table(name = "AGENT_CUST_TRANSACTIONS")
//@PrimaryKeyJoinColumn(name = "ID")
public class AgentCustTransactions extends BaseEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="AGENT_CUST_TRANSACTIONS_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "AGENT_CUST_TRANSACTIONS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "AGENT_CUST_TRANSACTIONS_ID_SEQ")
            })
    private Long Id;

    @Column(name="AGENT_ID")
    private Long AgentID;

    @Column(name="TXN_CODE")
    private String transactionCode;

    public AgentCustTransactions()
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

    public String getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(String transactionCode) {
        this.transactionCode = transactionCode;
    }
}
