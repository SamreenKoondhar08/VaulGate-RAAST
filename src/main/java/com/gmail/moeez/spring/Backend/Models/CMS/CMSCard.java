package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.util.List;

/**
 * Created by HP on 5/31/2017.
 */
@Entity
@Table(name="cms_card")
public class CMSCard implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_CARD_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_CARD_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CARD_ID_SEQ")
            })
    private Long id;

    @Column(name="card_number", updatable = false)
    private String cardNumber;

    @Column(name="card_name")
    private String cardName;

    @Column(name="request_date")
    private String requestDate;

    @Column(name="create_date", updatable = false)
    private String createDate;

    @Column(name="activation_date", updatable = false)
    private String activationDate;

    @Column(name="expiry_date", updatable = false)
    private String expiryDate;

    @Column(name="delivery_date")
    private String deliveryDate;

    @Column(name="cardnumber_expiry_relation", updatable = false)
    private String cardNumberExpiryRelation;

    @Column(name="is_supplementary")
    private boolean isSupplementary;

    @Column(name="card_status")
    private String cardStatus;

    @Column(name="branch")
    String branch;
    //Branch branch; //Raza commenting not using Branch Object

    @Column(name="primary_card_number")
    private String primaryCardNumber;

    @Column(name="last_card_number")
    private String lastCardNumber;

    @Column(name="CUSTOMER_ID")
    private String customerID;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PRODUCT_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="CMS_CARD_CMS_PRODUCT_FK1")
    private CMSProduct product;

    @Column(name="CARD_TYPE")
    private String cardType;

    @Column(name="RENEWABLE_FLAG")
    private String renewFlag;

    @Transient
    private List<CMSProduct> list_CustProducts;

    @Transient
    private List<CMSAccount> list_CustAccounts;

    // Author: Asim Shahzad, Date:16th Dec 2017, Desc: Added transient field for bulk card generation
    @Transient
    private String bulkCardCount;
    //===============================================================================================

    // Author: Asim Shahzad, Date:16th Dec 2017, Desc: Added HASH_KEY column to store hash encrypted number against each card
    @Column(name="HASH_KEY")
    private String hashKey;

    // Author: Asim Shahzad, Date:18th Dec 2017, Desc: Added IS_EXPORTED column to track export status of cards
    @Column(name="IS_EXPORTED")
    private boolean isExported;
    //===============================================================================================

    @Transient
    private String maskCardNumber;

    @Transient
    private String maskExpiryDate;

    @Transient
    private String maskCardNumberExpiryRelation;

    public CMSCard()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public String getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(String requestDate) {
        this.requestDate = requestDate;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public String getActivationDate() {
        return activationDate;
    }

    public void setActivationDate(String activationDate) {
        this.activationDate = activationDate;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getCardNumberExpiryRelation() {
        return cardNumberExpiryRelation;
    }

    public void setCardNumberExpiryRelation(String cardNumberExpiryRelation) {
        this.cardNumberExpiryRelation = cardNumberExpiryRelation;
    }

    public boolean getSupplementary() {
        return isSupplementary;
    }

    public void setSupplementary(boolean supplementary) {
        isSupplementary = supplementary;
    }

    public String getCardStatus() {
        return cardStatus;
    }

    public void setCardStatus(String cardStatus) {
        this.cardStatus = cardStatus;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getPrimaryCardNumber() {
        return primaryCardNumber;
    }

    public void setPrimaryCardNumber(String primaryCardNumber) {
        this.primaryCardNumber = primaryCardNumber;
    }

    public String getLastCardNumber() {
        return lastCardNumber;
    }

    public void setLastCardNumber(String lastCardNumber) {
        this.lastCardNumber = lastCardNumber;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public CMSProduct getProduct() {
        return product;
    }

    public void setProduct(CMSProduct product) {
        this.product = product;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public List<CMSAccount> getList_CustAccounts() {
        return list_CustAccounts;
    }

    public void setList_CustAccounts(List<CMSAccount> list_CustAccounts) {
        this.list_CustAccounts = list_CustAccounts;
    }

    public List<CMSProduct> getList_CustProducts() {
        return list_CustProducts;
    }

    public void setList_CustProducts(List<CMSProduct> list_CustProducts) {
        this.list_CustProducts = list_CustProducts;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    // Author: Asim Shahzad, Date:16th Dec 2017, Desc: Added transient field for bulk card generation

    public String getBulkCardCount() {
        return bulkCardCount;
    }

    public void setBulkCardCount(String bulkCardCount) {
        this.bulkCardCount = bulkCardCount;
    }

    //===============================================================================================

    // Author: Asim Shahzad, Date:16th Dec 2017, Desc: Added HASH_KEY column to store hash encrypted number against each card

    public String getHashKey() {
        return hashKey;
    }

    public void setHashKey(String hashKey) {
        this.hashKey = hashKey;
    }

    // Author: Asim Shahzad, Date:18th Dec 2017, Desc: Added IS_EXPORTED column to track export status of cards

    public boolean isExported() {
        return isExported;
    }

    public void setExported(boolean exported) {
        isExported = exported;
    }

    public String getRenewFlag() {
        return renewFlag;
    }

    public void setRenewFlag(String renewFlag) {
        this.renewFlag = renewFlag;
    }

    //===============================================================================================

    public String getMaskCardNumber() {
        return maskCardNumber;
    }

    public void setMaskCardNumber(String maskCardNumber) {
        this.maskCardNumber = maskCardNumber;
    }

    public String getMaskExpiryDate() {
        return maskExpiryDate;
    }

    public void setMaskExpiryDate(String maskExpiryDate) {
        this.maskExpiryDate = maskExpiryDate;
    }

    public String getMaskCardNumberExpiryRelation() {
        return maskCardNumberExpiryRelation;
    }

    public void setMaskCardNumberExpiryRelation(String maskCardNumberExpiryRelation) {
        this.maskCardNumberExpiryRelation = maskCardNumberExpiryRelation;
    }
}
