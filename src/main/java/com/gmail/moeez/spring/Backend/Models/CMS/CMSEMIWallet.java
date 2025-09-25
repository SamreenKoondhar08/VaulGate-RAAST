package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@DynamicUpdate
@Table(name = "CMS_EMI_WALLET")
public class CMSEMIWallet extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_EMI_ACCOUNT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_EMI_ACCOUNT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_EMI_ACCOUNT_ID_SEQ")
            })

//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CMS_EMI_ACCOUNT_ID_SEQ")
//    @SequenceGenerator(sequenceName = "CMS_EMI_ACCOUNT_ID_SEQ", allocationSize = 1, name = "CMS_EMI_ACCOUNT_ID_SEQ")
    private Long id;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    @Column(name = "ACC_NUMBER", unique = true, updatable = false)
    private String accountNumber;

    @Column(name = "ACC_TITLE")
    private String accountTitle;

    @Column(name = "TYPE")
    private String type;

    @Column(name = "CURRENCY")
    private String currency;

    @Column(name = "AVAILABLE_BALANCE")
    private String availableBalance;

    @Column(name = "ACTUAL_BALANCE")
    private String actualBalance;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CUSTOMER_ID")
    private CMSEMICustomer cmsemiCustomer;

    @Column(name = "BRANCH_ID")
    private String branchID;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "LASTUPDATEDATE", columnDefinition = "TIMESTAMP")
    private LocalDateTime lastUpdateDate;

    @Column(name = "CREATEDATE", columnDefinition = "TIMESTAMP")
    private LocalDateTime createdDate;

//    @Column(name = "UPGRADE_DATE", columnDefinition = "TIMESTAMP")
//    private LocalDateTime upgradeDate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PRODUCT_ID")
    private CMSProduct cmsProduct;

    @Column(name = "ACC_LEVEL")
    private String accountLevel;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name = "ACCT_ID")
    private String accountID;

    @Column(name = "USER_ID")
    private String userID;


    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountTitle() {
        return accountTitle;
    }

    public void setAccountTitle(String accountTitle) {
        this.accountTitle = accountTitle;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getAvailableBalance() {
        return availableBalance;
    }

    public void setAvailableBalance(String availableBalance) {
        this.availableBalance = availableBalance;
    }

    public String getActualBalance() {
        return actualBalance;
    }

    public void setActualBalance(String actualBalance) {
        this.actualBalance = actualBalance;
    }

    public CMSEMICustomer getCmsemiCustomer() {
        return cmsemiCustomer;
    }

    public void setCmsemiCustomer(CMSEMICustomer cmsemiCustomer) {
        this.cmsemiCustomer = cmsemiCustomer;
    }

    public String getBranchID() {
        return branchID;
    }

    public void setBranchID(String branchID) {
        this.branchID = branchID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getLastUpdateDate() {
        return lastUpdateDate;
    }

    public void setLastUpdateDate(LocalDateTime lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public CMSProduct getCmsProduct() {
        return cmsProduct;
    }

    public void setCmsProduct(CMSProduct cmsProduct) {
        this.cmsProduct = cmsProduct;
    }

    public String getAccountLevel() {
        return accountLevel;
    }

    public void setAccountLevel(String accountLevel) {
        this.accountLevel = accountLevel;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getAccountID() {
        return accountID;
    }

    public void setAccountID(String accountID) {
        this.accountID = accountID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    @Override
    public String toString() {
        return  accountNumber + " - " + accountTitle ;
    }
}
