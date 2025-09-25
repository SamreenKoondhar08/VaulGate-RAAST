package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.util.Date;

/**
 * Created by HP on 4/21/2017.
 */
@Entity
@Table(name = "cms_account")
public class CMSAccount implements IEntity<Long> { //Raza This Class should be ReadOnly, Not removing public Setter as this class is also used by UI

    @Id
    @GeneratedValue(generator="CMS_ACCOUNT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_ACCOUNT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_ACCOUNT_ID_SEQ")
            })
    private Long id;

    @Column(name = "ACC_NUMBER", updatable = false)
    private String AccountNumber;

    @Column(name = "ACC_TITLE")
    private String AccountTitle;

    @Column(name = "TYPE", updatable = false)
    private String AccountType;

    @Column(name = "CURRENCY", updatable = false)
    private String Currency;

    @Column(name = "AVAILABLE_BALANCE")
    private String AvailableBalance;

    @Column(name = "ACTUAL_BALANCE")
    private String ActualBalance;

    @Column(name = "CUSTOMER_ID")
    private String CustomerID;

    @Column(name = "BRANCH_ID")
    private String BranchId;

    @Column(name = "STATUS")
    private String Status;

    @Column(name = "LASTUPDATEDATE")
    private String LastUpdateDate;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PRODUCT_ID", referencedColumnName = "PRODUCT_ID")
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="WALLET_ACCOUNT_CMS_PRODUC_FK1")
    private CMSProduct product;

    @Column(name = "CREATEDATE")
    private Date CreateDate;

    @Column(name = "ACC_LEVEL")
    private String accLevel;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name = "ACCT_ALIAS1")
    private String accAlias;

    @Column(name = "ISPRIMARY")
    private String isPrimary;

    @Transient
    private String maskAccNumber;

    //m.rehman: to avoid any field update due to available balance
    @Transient
    private String updatedAvailableBalance;

    //m.rehman: to avoid any field update due to wallet amount
    @Transient
    private String walletAmount;

    public CMSAccount()
    {}

    public Long getId()
    {
        return this.id;
    }

    public void setId(Long Id)
    {
        this.id = Id;
    }

    public String getAccountNumber()
    {
        return this.AccountNumber;
    }

    public void setAccountNumber(String accNumber)
    {
        this.AccountNumber = accNumber;
    }

    public String getAccountTitle()
    {
        return this.AccountTitle;
    }

    public void setAccountTitle(String accTitle)
    {
        this.AccountTitle = accTitle;
    }


    public String getAccountType() {
        return AccountType;
    }

    public void setAccountType(String accountType) {
        AccountType = accountType;
    }


    public String getCurrency() {
        return Currency;
    }

    public void setCurrency(String currency) {
        Currency = currency;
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

    public String getCustomerID() {
        return CustomerID;
    }

    public void setCustomerID(String customerID) {
        CustomerID = customerID;
    }

    public String getBranchId() {
        return BranchId;
    }

    public void setBranchId(String branchId) {
        BranchId = branchId;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getLastUpdateDate() {
        return LastUpdateDate;
    }

    public void setLastUpdateDate(String lastUpdateDate) {
        LastUpdateDate = lastUpdateDate;
    }

    public Date getCreateDate() {
        return CreateDate;
    }

    public void setCreateDate(Date createDate) {
        CreateDate = createDate;
    }

    public CMSProduct getProduct() {
        return product;
    }

    public void setProduct(CMSProduct product) {
        this.product = product;
    }

    public String getAccLevel() {
        return accLevel;
    }

    public void setAccLevel(String accLevel) {
        this.accLevel = accLevel;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getAccAlias() {
        return accAlias;
    }

    public void setAccAlias(String accAlias) {
        this.accAlias = accAlias;
    }

    public String getIsPrimary() {
        return isPrimary;
    }

    public void setIsPrimary(String isPrimary) {
        this.isPrimary = isPrimary;
    }

    public String getMaskAccNumber() {
        return maskAccNumber;
    }

    public void setMaskAccNumber(String maskAccNumber) {
        this.maskAccNumber = maskAccNumber;
    }

    public String getUpdatedAvailableBalance() {
        return updatedAvailableBalance;
    }

    public void setUpdatedAvailableBalance(String updatedAvailableBalance) {
        this.updatedAvailableBalance = updatedAvailableBalance;
    }

    public String getWalletAmount() {
        return walletAmount;
    }

    public void setWalletAmount(String walletAmount) {
        this.walletAmount = walletAmount;
    }

    @Override
    public String toString() {
        return AccountNumber;
    }
}
