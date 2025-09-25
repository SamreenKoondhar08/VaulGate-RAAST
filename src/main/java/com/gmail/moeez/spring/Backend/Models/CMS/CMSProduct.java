package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by HP on 4/24/2017.
 */
@Entity
@Table(name = "CMS_PRODUCT")
//@PrimaryKeyJoinColumn(name = "PRODUCT_ID")
public class CMSProduct extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_PROD_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_PROD_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_PROD_ID_SEQ")
            })
    private Long ID;
    private String PRODUCT_ID;
    private String PRODUCT_NAME;
    private String PRODUCT_DECS;
    private String PRODUCT_TYPE;
    private String STATUS;
    private boolean IS_SUPPLEMENTRY;
    private String BIN;
    private String PRODUCT_NATURE;
    private String PARENT_PRODUCT_ID;
    private Integer RETRIES_COUNT;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PRODUCTDETAIL_ID", insertable = true, updatable = true)
    @Cascade(value = CascadeType.ALL )
    @ForeignKey(name="CMS_PRODUCTDETAIL_ID")
    private CMSProductDetail PRODUCTDETAIL_ID;

    @OneToMany(
            fetch = FetchType.EAGER
    )
    @JoinTable(
            name = "CMS_PRODUCTCHANNELS",
            joinColumns = {            @JoinColumn(
                    name = "PRODUCT_ID"
            )},
            inverseJoinColumns = {            @JoinColumn(
                    name = "CHANNEL_ID"
            )}
    )
    @ForeignKey(
            name = "product_channel_fk"
    )
    private List<ChannelUI> list_ProdChannels;

//    @OneToMany(fetch = FetchType.LAZY)
//    @JoinColumn(name = "productId") //"PRODUCT_IDENTIFIER")
//    @ForeignKey(name = "CMS_DEBITE_LIMIT_CMS_PRODUCT_FK1")
//    private List<CMSDebitLimit> list_cmsDebitLimits;

//    @OneToMany(fetch = FetchType.LAZY)
//    @JoinColumn(name = "productId") //"productId") //
//    @ForeignKey(name = "CMS_CREDIT_LIMIT_CMS_PRODUCT_FK1")
//    private List<CMSCreditLimit> list_cmsCreditLimits;

    @Column(name = "is_fraud_enabled")
    private Boolean fraudEnabled;

    @Transient
    private List<CMSProdChannelTran> list_ProdChannelsTrans;
    @Transient
    private CMSPANRange prodPANRange;
//
//    @Column(name = "MAX_BALANCE_LIMIT")
//    private String balance;

    @Transient
    private String maxBalanceLimit;

    public CMSProduct()
    {}

    @Override
    public Long getId() {
        return this.ID;
    }

    @Override
    public void setId(Long s) {
        this.ID = s;
    }

    public String getPRODUCT_ID()
    {
        return PRODUCT_ID;
    }

    public void setPRODUCT_ID(String product_id) {
        this.PRODUCT_ID = product_id;
    }

    public String getPRODUCT_NAME() {
        return PRODUCT_NAME;
    }

    public void setPRODUCT_NAME(String productName) {
        this.PRODUCT_NAME = productName;
    }

    public String getPRODUCT_DECS() {
        return PRODUCT_DECS;
    }

    public void setPRODUCT_DECS(String productDescription) {
        this.PRODUCT_DECS = productDescription;
    }

    public String getPRODUCTTYPE() {
        return PRODUCT_TYPE;
    }

    public void setPRODUCTTYPE(String productType) {
        this.PRODUCT_TYPE = productType;
    }

    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String productStatus) {
        this.STATUS = productStatus;
    }

    public boolean IS_SUPPLEMENTRY() {
        return IS_SUPPLEMENTRY;
    }

    public void setIS_SUPPLEMENTRY(boolean Is_Supplementry) {
        this.IS_SUPPLEMENTRY = Is_Supplementry;
    }

    public String getBIN() {
        return BIN;
    }

    public void setBIN(String productBin) {
        this.BIN = productBin;
    }

    public String getPRODUCT_NATURE() {
        return PRODUCT_NATURE;
    }

    public void setPRODUCT_NATURE(String productNature) {
        this.PRODUCT_NATURE = productNature;
    }

    public String getPARENT_PRODUCT_ID() {
        return PARENT_PRODUCT_ID;
    }

    public void setPARENT_PRODUCT_ID(String parentProductID) {
        this.PARENT_PRODUCT_ID = parentProductID;
    }

    public CMSProductDetail getProdDetail() {
        return PRODUCTDETAIL_ID;
    }

    public void setProdDetail(CMSProductDetail productDetail) {
        this.PRODUCTDETAIL_ID = productDetail;
    }

    public List<ChannelUI> getList_ProdChannels() {
        return list_ProdChannels;
    }

    public void setList_ProdChannels(List<ChannelUI> list_ProductChannels) {
        this.list_ProdChannels = list_ProductChannels;
    }

    public void addProductChannel(ChannelUI productChannel) {
        if(this.list_ProdChannels == null) {
            this.list_ProdChannels = new ArrayList(1);
        }

        this.list_ProdChannels.add(productChannel);
    }

    public List<CMSProdChannelTran> getList_ProdChannelsTrans() {
        return list_ProdChannelsTrans;
    }

    public void setList_ProdChannelsTrans(List<CMSProdChannelTran> list_ProductChannelsTrans) {
        this.list_ProdChannelsTrans = list_ProductChannelsTrans;
    }

    public CMSPANRange getProdPANRange() {
        return prodPANRange;
    }

    public void setProdPANRange(CMSPANRange productPANRange) {
        this.prodPANRange = productPANRange;
    }

    public Integer getRETRIES_COUNT() {
        return RETRIES_COUNT;
    }

    public void setRETRIES_COUNT(Integer RETRIES_COUNT) {
        this.RETRIES_COUNT = RETRIES_COUNT;
    }

//    public List<CMSDebitLimit> getCmsLimit() {
//        return list_cmsDebitLimits;
//    }
//
//    public void setCmsLimit(List<CMSDebitLimit> cmsLimit) {
//        this.list_cmsDebitLimits = cmsLimit;
//    }

//    public List<CMSCreditLimit> getList_cmsCreditLimits() {
//        return list_cmsCreditLimits;
//    }
//
//    public void setList_cmsCreditLimits(List<CMSCreditLimit> list_cmsCreditLimits) {
//        this.list_cmsCreditLimits = list_cmsCreditLimits;
//    }

//    public String getBalance() {
//        return balance;
//    }
//
//    public void setBalance(String balance) {
//        this.balance = balance;
//    }

    public String getMaxBalanceLimit() {
        return maxBalanceLimit;
    }

    public void setMaxBalanceLimit(String maxBalanceLimit) {
        this.maxBalanceLimit = maxBalanceLimit;
    }

//    public String getFormattedBalance(){
//        String str = "";
//        if(getBalance() != null ) {
//            str = getBalance();
//            str = String.valueOf(Long.parseLong(str));
//            return str.substring(0, str.length() - 2) + "." + str.substring(str.length() - 2);
//        }
//        return str;
//    }

    public Boolean getFraudEnabled() {
        return fraudEnabled;
    }

    public void setFraudEnabled(Boolean fraudEnabled) {
        this.fraudEnabled = fraudEnabled;
    }

    @Override
    public String toString() {
        return PRODUCT_ID+"-"+PRODUCT_NAME;
    }
}
