package com.gmail.moeez.spring.Backend.Models.Fraud;


import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "TXN_BLOCK_RULE")
public class TxnBlockRule extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="TXN_BLOCK_RULE_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "TXN_BLOCK_RULE_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "TXN_BLOCK_RULE_SEQ")
            })
    private Long code;

    @Override
    public Long getId() {
        return code;
    }

    @Override
    public void setId(Long code) {
        this.code = code;
    }

    //////////////////////////////////////////////////////////////////////////////////
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "RESPONSE", referencedColumnName = "CODE")
//    private SwitchRespCodes switchRespCodes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESPONSE", referencedColumnName = "CODE")
    private FRMResponse frmResponse;


    public FRMResponse getFrmResponse() {
        return frmResponse;
    }

    public void setFrmResponse(FRMResponse switchRespCodes) {
        this.frmResponse = switchRespCodes;
    }

    //////////////////////////////////////////////////////////////////////////////////

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FIELD_ID", referencedColumnName = "FIELD_ID")
    private FieldInfo fieldInfo;

    public FieldInfo getFieldInfo() {
        return fieldInfo;
    }

    public void setFieldInfo(FieldInfo fieldInfo) {
        this.fieldInfo = fieldInfo;
    }

    //////////////////////////////////////////////////////////////////////////////////

    @Column(name = "CONDITION")
    private String condition;

    @Column(name = "VALUE")
    private String value;

    @Column(name = "PRIORITY")
    private String priority;

//    @Column(name = "PARENT_KEY")
//    private Long parentKey;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PARENT_KEY")
    private TxnBlockKey txnBlockKey;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TXN_TYPE_RULE_DETAIL_ID", referencedColumnName = "ID")
    private FRMTransactionTypeRuleDetail frmTransactionTypeRuleDetail;

    @Column(name = "ENABLED")
    private String enabled;

    public TxnBlockRule() {
    }

    public TxnBlockRule(TxnBlockKey txnBlockKey) {
        this.txnBlockKey = txnBlockKey;
    }

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }

    public FRMTransactionTypeRuleDetail getFrmTransactionTypeRuleDetail() {
        return frmTransactionTypeRuleDetail;
    }

    public void setFrmTransactionTypeRuleDetail(FRMTransactionTypeRuleDetail frmTransactionTypeRuleDetail) {
        this.frmTransactionTypeRuleDetail = frmTransactionTypeRuleDetail;
    }

//    public Long getParentKey() {
//        return parentKey;
//    }
//
//    public void setParentKey(Long parentKey) {
//        this.parentKey = parentKey;
//    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public TxnBlockKey getTxnBlockKey() {
        return txnBlockKey;
    }

    public void setTxnBlockKey(TxnBlockKey txnBlockKey) {
        this.txnBlockKey = txnBlockKey;
    }
}
