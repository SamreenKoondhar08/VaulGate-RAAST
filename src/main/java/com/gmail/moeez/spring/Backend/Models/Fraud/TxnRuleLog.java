package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by HP on 1/24/2020.
 */

@Entity
@Table(name = "tran_rule_log")
public class TxnRuleLog extends BaseEntity<Long> {

    @Id
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TXN_ID")
    private TransactionLog txnID;

    @Column(name = "RULE_TYPE")
    private String ruleType;

    @Column(name = "RESP_CODE")
    private String respCode;

    @Column(name = "DESCRIPTION")
    private String desc;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public TransactionLog getTxnID() {
        return txnID;
    }

    public void setTxnID(TransactionLog txnID) {
        this.txnID = txnID;
    }

    public String getRuleType() {
        return ruleType;
    }

    public void setRuleType(String ruleType) {
        this.ruleType = ruleType;
    }

    public String getRespCode() {
        return respCode;
    }

    public void setRespCode(String respCode) {
        this.respCode = respCode;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
