package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

@Entity
@Table(name = "FRM_BILLER_PRO_RULE")
public class FRMBillerProfileRule extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="FRM_BILLER_PRO_RULE_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRM_BILLER_PRO_RULE_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRM_BILLER_PRO_RULE_SEQ")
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

    @Column(name = "RULE_NAME")
    private String ruleName;

    @Column(name= "DESCRIPTION")
    private String description;

    @Column(name= "ENABLED")
    private String enabled;

    @Column(name= "CREATED_DATE")
    private String createdDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TXN_CODE", referencedColumnName = "TXN_CODE")
    private TransactionCode transactionCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESP_CODE", referencedColumnName = "CODE")
    private SwitchRespCodes respCodes;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CREATED_USER")
    @ForeignKey(name = "amlSevConf_CreateUser_fk")
    private User createdUser;

    @Column(name= "MODIFIED_DATE")
    private String modifiedDate;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "MODIFIED_USER")
    @ForeignKey(name = "amlSevConf_CreateUser_fk")
    private User modifiedUser;

    @Column(name= "DAILY_TXN_COUNT")
    private String dailyTransactionCount;

    @Column(name= "DAILY_TXN_COUNT_OP")
    private String dailyTransactionCountOperator;

    @Column(name= "MAX_TXN_AMT")
    private String maximumTransactionAmount;

    @Column(name= "MAX_TXN_AMT_OP")
    private String maximumTransactionAmountOperator;

    @Column(name= "DAILY_TXN_AMT")
    private String dailyTransactionAmount;

    @Column(name= "DAILY_TXN_AMT_OP")
    private String dailyTransactionAmountOperator;

    @Transient
    private String modifiedDateDateTime;

    @Transient
    private String createdDateDateTime;

    @Column(name = "IS_SYSTEM_RULE")
    private String isSystemRule;


    public String getIsSystemRule() {
        return isSystemRule;
    }

    public void setIsSystemRule(String isSystemRule) {
        this.isSystemRule = isSystemRule;
    }

//    public String getModifiedDateDateTime() {
//        if(this.modifiedDate!=null) {
//            if (this.getModifiedDate().length() == 14) {
//                return (new DateTime(Long.parseLong(this.getModifiedDate()))).toString();
//            }
//        }
//        return this.modifiedDate;
//    }

    public void setModifiedDateDateTime(String modifiedDateDateTime) {
        this.modifiedDateDateTime = modifiedDateDateTime;
    }

//    public String getCreatedDateDateTime() {
//        if(this.createdDate!=null) {
//            if (this.getCreatedDate().length() == 14) {
//                return (new DateTime(Long.parseLong(this.getCreatedDate()))).toString();
//            }
//        }
//        return this.createdDate;
//    }

    public void setCreatedDateDateTime(String createdDateDateTime) {
        this.createdDateDateTime = createdDateDateTime;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(String modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public User getCreatedUser() {
        return createdUser;
    }

    public void setCreatedUser(User createdUser) {
        this.createdUser = createdUser;
    }

    public User getModifiedUser() {
        return modifiedUser;
    }

    public void setModifiedUser(User modifiedUser) {
        this.modifiedUser = modifiedUser;
    }

    public TransactionCode getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(TransactionCode transactionCode) {
        this.transactionCode = transactionCode;
    }

    public SwitchRespCodes getRespCodes() {
        return respCodes;
    }

    public void setRespCodes(SwitchRespCodes respCodes) {
        this.respCodes = respCodes;
    }

    public String getDailyTransactionCount() {
        return dailyTransactionCount;
    }

    public void setDailyTransactionCount(String dailyTransactionCount) {
        this.dailyTransactionCount = dailyTransactionCount;
    }

    public String getDailyTransactionCountOperator() {
        return dailyTransactionCountOperator;
    }

    public void setDailyTransactionCountOperator(String dailyTransactionCountOperator) {
        this.dailyTransactionCountOperator = dailyTransactionCountOperator;
    }

    public String getMaximumTransactionAmount() {
        return maximumTransactionAmount;
    }

    public void setMaximumTransactionAmount(String maximumTransactionAmount) {
        this.maximumTransactionAmount = maximumTransactionAmount;
    }

    public String getMaximumTransactionAmountOperator() {
        return maximumTransactionAmountOperator;
    }

    public void setMaximumTransactionAmountOperator(String maximumTransactionAmountOperator) {
        this.maximumTransactionAmountOperator = maximumTransactionAmountOperator;
    }

    public String getDailyTransactionAmount() {
        return dailyTransactionAmount;
    }

    public void setDailyTransactionAmount(String dailyTransactionAmount) {
        this.dailyTransactionAmount = dailyTransactionAmount;
    }

    public String getDailyTransactionAmountOperator() {
        return dailyTransactionAmountOperator;
    }

    public void setDailyTransactionAmountOperator(String dailyTransactionAmountOperator) {
        this.dailyTransactionAmountOperator = dailyTransactionAmountOperator;
    }

    @Override
    public String toString() {
        return ruleName;
    }
}
