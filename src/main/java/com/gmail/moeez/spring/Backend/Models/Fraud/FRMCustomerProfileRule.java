package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomerType;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

@Entity
@Table(name = "FRM_CUST_PRO_RULE")
public class FRMCustomerProfileRule extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="FRM_CUST_PRO_RULE_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRM_CUST_PRO_RULE_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRM_CUST_PRO_RULE_SEQ")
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PRODUCT_ID", referencedColumnName = "PRODUCT_ID")
    private CMSProduct cmsProduct;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CHANNEL_ID", referencedColumnName = "CHANNEL_ID")
    private ChannelUI channelUI;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TXN_CODE", referencedColumnName = "TXN_CODE")
    private TransactionCode transactionCode;

//    @Column(name= "CUST_TYPE")
//    private String customerType;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUST_TYPE", referencedColumnName = "CODE")
    private CMSCustomerType customerType;

    @Column(name= "TIME_WINDOW")
    private String timeWindow;

    @Column(name= "AMOUNT_ALLOWED")
    private String amountAllowed;

    @Column(name= "CREATED_DATE")
    private String createdDate;

//    @Column(name= "CREATED_USER")
//    private String createdUser;
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CREATED_USER")
    @ForeignKey(name = "amlSevConf_CreateUser_fk")
    private User createdUser;

    @Column(name= "MODIFIED_DATE")
    private String modifiedDate;

//    @Column(name= "MODIFIED_USER")
//    private String modifiedUser;
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "MODIFIED_USER")
    @ForeignKey(name = "amlSevConf_CreateUser_fk")
    private User modifiedUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESPONSE_CODE", referencedColumnName = "code")
    private FRMResponse response;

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

    public CMSProduct getCmsProduct() {
        return cmsProduct;
    }

    public void setCmsProduct(CMSProduct cmsProduct) {
        this.cmsProduct = cmsProduct;
    }

    public ChannelUI getChannelUI() {
        return channelUI;
    }

    public void setChannelUI(ChannelUI channelUI) {
        this.channelUI = channelUI;
    }

    public CMSCustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CMSCustomerType customerType) {
        this.customerType = customerType;
    }

    public String getTimeWindow() {
        return timeWindow;
    }

    public void setTimeWindow(String timeWindow) {
        this.timeWindow = timeWindow;
    }

    public String getAmountAllowed() {
        return amountAllowed;
    }

    public void setAmountAllowed(String amountAllowed) {
        this.amountAllowed = amountAllowed;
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

    public FRMResponse getResponse() {
        return response;
    }

    public void setResponse(FRMResponse response) {
        this.response = response;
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

    @Override
    public String toString() {
        return ruleName;
    }
}
