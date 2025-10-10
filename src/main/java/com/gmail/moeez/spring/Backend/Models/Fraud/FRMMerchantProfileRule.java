package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

@Entity
@Table(name = "FRM_MERCH_PRO_RULE")
public class FRMMerchantProfileRule extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="FRM_MERCH_PRO_RULE_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRM_MERCH_PRO_RULE_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRM_MERCH_PRO_RULE_SEQ")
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
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "CHANNEL_ID", referencedColumnName = "CHANNEL_ID")
//    private ChannelUI channelUI;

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

    @Column(name= "SINGLE_TXN_AMT")
    private String singleTransactionAmount;

    @Column(name= "SINGLE_TXN_AMT_OP")
    private String singleTransactionAmountOperator;

    @Column(name= "DAILY_TOTAL_AMT")
    private String dailyTotalAmount;

    @Column(name= "DAILY_TOTAL_AMT_OP")
    private String dailyTotalAmountOperator;

    @Column(name= "DUPLICATE_AMT_COUNT")
    private String duplicateAmountCount;

    @Column(name= "DUPLICATE_AMT_COUNT_OP")
    private String duplicateAmountCountOperator;

    @Column(name= "DUPLICATE_REL_COUNT")
    private String duplicateRelationIDCount;

    @Column(name= "DUPLICATE_REL_COUNT_OP")
    private String duplicateRelationIDCountOperator;

    @Column(name= "DAILY_TXN_COUNT")
    private String dailyTransactionCount;

    @Column(name= "DAILY_TXN_COUNT_OP")
    private String dailyTransactionCountOperator;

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

    public String getSingleTransactionAmountOperator() {
        return singleTransactionAmountOperator;
    }

    public void setSingleTransactionAmountOperator(String singleTransactionAmountOperator) {
        this.singleTransactionAmountOperator = singleTransactionAmountOperator;
    }

    public String getDailyTotalAmount() {
        return dailyTotalAmount;
    }

    public void setDailyTotalAmount(String dailyTotalAmount) {
        this.dailyTotalAmount = dailyTotalAmount;
    }

    public String getDailyTotalAmountOperator() {
        return dailyTotalAmountOperator;
    }

    public void setDailyTotalAmountOperator(String dailyTotalAmountOperator) {
        this.dailyTotalAmountOperator = dailyTotalAmountOperator;
    }

    public String getDuplicateAmountCount() {
        return duplicateAmountCount;
    }

    public void setDuplicateAmountCount(String duplicateAmountCount) {
        this.duplicateAmountCount = duplicateAmountCount;
    }

    public String getDuplicateAmountCountOperator() {
        return duplicateAmountCountOperator;
    }

    public void setDuplicateAmountCountOperator(String duplicateAmountCountOperator) {
        this.duplicateAmountCountOperator = duplicateAmountCountOperator;
    }

    public String getDuplicateRelationIDCount() {
        return duplicateRelationIDCount;
    }

    public void setDuplicateRelationIDCount(String duplicateRelationIDCount) {
        this.duplicateRelationIDCount = duplicateRelationIDCount;
    }

    public String getDuplicateRelationIDCountOperator() {
        return duplicateRelationIDCountOperator;
    }

    public void setDuplicateRelationIDCountOperator(String duplicateRelationIDCountOperator) {
        this.duplicateRelationIDCountOperator = duplicateRelationIDCountOperator;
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

    public String getSingleTransactionAmount() {
        return singleTransactionAmount;
    }

    public void setSingleTransactionAmount(String singleTransactionAmount) {
        this.singleTransactionAmount = singleTransactionAmount;
    }

    @Override
    public String toString() {
        return ruleName;
    }
}
