package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import com.gmail.moeez.spring.Backend.Models.Currency;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "CMS_LINKED_ACCOUNT")
public class CMSLinkedAccount  extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="CMS_LINKED_ACCOUNT_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_LINKED_ACCOUNT_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_LINKED_ACCOUNT_SEQ")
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


    @Column(name = "ACC_NUMBER")
    private String AccountNumber;

    @Column(name = "ACC_TITLE")
    private String AccountTitle;

    @Column(name = "TYPE", updatable = false)   ////EnumCaptions -> CMS_ACCOUNT_TYPE
    private String AccountType;

//    @Column(name = "CURRENCY", updatable = false)
//    private String Currency;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CURRENCY", referencedColumnName = "code" , updatable = false)
    private Currency currency;

    @Column(name = "AVAILABLE_BALANCE")
    private String AvailableBalance;

    @Column(name = "ACTUAL_BALANCE")
    private String ActualBalance;

//    @Column(name = "CUSTOMER_ID")
//    private String CustomerID;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID", referencedColumnName = "ID" )
    private CMSCustomer customer;


    //Commenting out this field
    //Not implementing fine classes
//    @Column(name = "BRANCH_ID")
//    private String BranchId;
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "BRANCH_ID", referencedColumnName = "BRANCHCODE" )
//    private Branch branch;

    @Column(name = "STATUS") //EnumCaptions -> ACCOUNT_STATUS
    private String Status;

    @Column(name = "LASTUPDATEDATE")
    private Date LastUpdateDate;

    @Column(name = "CREATEDATE")
    private Date CreateDate;

    ///////////////////////////
//    @Column(name = "PRODUCT_ID")
//    private Long productID;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PRODUCT_ID", referencedColumnName = "PRODUCT_ID" )
    private CMSProduct product;

    @Column(name = "ACC_LEVEL")
    private String accountLevel;

    @Column(name = "UPGRADE_DATE")
    private Date upgradeDate;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name = "ACCT_ALIAS1")
    private String accountAlias;

    @Column(name = "ISPRIMARY")
    private String isPrimary;

    @Column(name = "ACCT_ID") //For linked account Nayapay usage
    private String accountID;

    @Column(name = "USER_ID") // For WalletGeneralLedger Nayapay Usage
    private String userID;

    @Transient
    private String maskAccountNumber;

    public String getAccountNumber() {
        return AccountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        AccountNumber = accountNumber;
    }

    public String getAccountTitle() {
        return AccountTitle;
    }

    public void setAccountTitle(String accountTitle) {
        AccountTitle = accountTitle;
    }

    public String getAccountType() {
        return AccountType;
    }

    public void setAccountType(String accountType) {
        AccountType = accountType;
    }

    public String getAvailableBalance() {
        return AvailableBalance;
    }

    public void setAvailableBalance(String availableBalance) {
        AvailableBalance = availableBalance;
    }

    public String getActualBalance() {
        return ActualBalance;
    }

    public void setActualBalance(String actualBalance) {
        ActualBalance = actualBalance;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public Date getLastUpdateDate() {
        return LastUpdateDate;
    }

    public void setLastUpdateDate(Date lastUpdateDate) {
        LastUpdateDate = lastUpdateDate;
    }

    public Date getCreateDate() {
        return CreateDate;
    }

    public void setCreateDate(Date createDate) {
        CreateDate = createDate;
    }

    public String getAccountLevel() {
        return accountLevel;
    }

    public void setAccountLevel(String accountLevel) {
        this.accountLevel = accountLevel;
    }

    public Date getUpgradeDate() {
        return upgradeDate;
    }

    public void setUpgradeDate(Date upgradeDate) {
        this.upgradeDate = upgradeDate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getAccountAlias() {
        return accountAlias;
    }

    public void setAccountAlias(String accountAlias) {
        this.accountAlias = accountAlias;
    }

    public String getIsPrimary() {
        return isPrimary;
    }

    public void setIsPrimary(String isPrimary) {
        this.isPrimary = isPrimary;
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

    public CMSProduct getProduct() {
        return product;
    }

    public void setProduct(CMSProduct product) {
        this.product = product;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public CMSCustomer getCustomer() {
        return customer;
    }

    public void setCustomer(CMSCustomer customer) {
        this.customer = customer;
    }

//    public Branch getBranch() {
//        return branch;
//    }
//
//    public void setBranch(Branch branch) {
//        this.branch = branch;
//    }

    public String getMaskAccountNumber() {
        return maskAccountNumber;
    }

    public void setMaskAccountNumber(String maskAccountNumber) {
        this.maskAccountNumber = maskAccountNumber;
    }

    @Override
    public String toString() {
        return AccountTitle;
    }
}
