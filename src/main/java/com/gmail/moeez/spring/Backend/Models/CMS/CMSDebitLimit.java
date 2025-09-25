package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelTransaction;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Created by HP on 30/08/2019.
 */

@Entity
@Table(name = "CMS_PRODUCT_DEBIT_LIMIT")
public class CMSDebitLimit implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="CMS_LIMIT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_LIMIT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_LIMIT_ID_SEQ")
            })
    private Long Id;

//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "product_id", insertable = true, updatable = true)
//    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT)
//    private CMSProduct productId;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "channel_id", referencedColumnName = "CHANNEL_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="CMS_LIMIT_NETWORK_INFO_FK1")
    //@Column(name = "channel_id")
    private ChannelUI channelId;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "transaction_type", referencedColumnName = "TXN_CODE", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="CMS_LIMIT_TRANSACTIONCODE_FK1")
    //@Column(name = "transaction_type")
    private TransactionCode transactionType;


    @Embedded
    @AttributeOverrides({@AttributeOverride(name = "LIMIT_TYPE", column = @Column(name = "limit_Type"))})
    private CMSLimitType limit_Type;

    @Embedded
    @AttributeOverrides({@AttributeOverride(name = "FREQUENCY_TYPE", column = @Column(name = "frequency_type"))})
    private CMSFrequencyCycleType frequency_Type;

    @Column(name = "amount")
    private String limitAmount;

    @Transient
    private String amount;

    @Column(name = "cycle_length")
    private String cycleLength;

    @Embedded
    @AttributeOverrides({@AttributeOverride(name = "CYCLE_LENGTH_TYPE", column = @Column(name = "cycle_length_type"))})
    private CMSCycleLengthType cycle_Length_Type;

    @Column(name = "frequency_length")
    private String frequencyLength;

    @Column(name = "frequency_length_type")
    private String frequencyLengthType;

    @Column(name = "IS_SHARED")
    private boolean isShared;

    @Column(name = "IS_ACTIVE")
    private boolean isActive;

    @Column(name = "EXTENDED_LIMIT")
    private String extendedLimit;

    @Column(name = "FRAUD_LIMIT_ENABLED")
    private boolean isFraudLimitEnabled;

    @Column(name = "GEN_OTP")
    private boolean isGenOTP;

    @Column(name = "THRESHOLD")
    private String threshold;

    //Moeez Edited, Dated: 18th April 2019
    @Column(name = "THRESHOLD_VALUE")
    private String thresholdValue;

    @Column(name = "PROFILE_LIMIT_AMOUNT")
    private String profileLimitAmount;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "FRM_RESP_CODE", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="LIMIT_RESP_CODE_FK1")
    private SwitchRespCodes frm_resp_code;

    @Column(name = "THRESHOLD_TYPE")
    private String thresholdType;

    // Author: Asim Shahzad, Dtae: 22nd July 2019, Desc: For making single table for normal and shared limits
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="PARENT_LIMIT_ID")
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    private CMSDebitLimit cmsLimit;

    @OneToMany(mappedBy="cmsLimit")
    private Set<CMSDebitLimit> sharedLimits = new HashSet<CMSDebitLimit>();
    //=====================================================================================

    // Author: Asim Shahzad, Date: 1st August 2019, Desc: For checking if the transaction is financial or not
    @Column(name = "LIMIT_CATEGORY")
    private String limitCategory;
    //======================================================================================

    @Transient
    private ChannelUI ProdChannel;

    @Transient
    private TransactionCode channelTransaction;

    @Transient
    private List<ChannelUI> ProductChannels;

    //USING FOR DROP DOWN LISTING PURPOSES ONLY
    @Transient
    private ChannelTransaction channelTransactionList;

    public ChannelUI getProdChannel() {
        return ProdChannel;
    }

    public void setProdChannel(ChannelUI prodChannel) {
        ProdChannel = prodChannel;
    }

    public ChannelTransaction getChannelTransactionList() {
        return channelTransactionList;
    }

    public void setChannelTransactionList(ChannelTransaction channelTransactionList) {
        this.channelTransactionList = channelTransactionList;
    }

    @Override
    public Long getId() {
        return Id;
    }

    @Override
    public void setId(Long id) {
        Id = id;
    }

//    public CMSProduct getProductId() {
//        return productId;
//    }
//
//    public void setProductId(CMSProduct productId) {
//        this.productId = productId;
//    }

    public ChannelUI getChannelId() {
        return channelId;
    }

    public void setChannelId(ChannelUI channelId) {
        this.channelId = channelId;
    }

    public TransactionCode getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionCode transactionType) {
        this.transactionType = transactionType;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getLimitAmount() {
        return limitAmount;
    }

    public void setLimitAmount(String limitAmount) {
        this.limitAmount = limitAmount;
    }

    public String getFormattedAmount(){
        String str = "";
        if(getLimitAmount() != null ) {
            str = getLimitAmount();
            str = String.valueOf(Long.parseLong(str));
            return str.substring(0, str.length() - 2) + "." + str.substring(str.length() - 2);
        }
        return str;
    }

    public String getCycleLength() {
        return cycleLength;
    }

    public void setCycleLength(String cycleLength) {
        this.cycleLength = cycleLength;
    }

    public String getFrequencyLength() {
        return frequencyLength;
    }

    public void setFrequencyLength(String frequencyLength) {
        this.frequencyLength = frequencyLength;
    }

    public String getFrequencyLengthType() {
        return frequencyLengthType;
    }

    public void setFrequencyLengthType(String frequencyLengthType) {
        this.frequencyLengthType = frequencyLengthType;
    }

    public ChannelUI getList_ProdChannels() {
        return ProdChannel;
    }

    public void setList_ProdChannels(ChannelUI list_ProdChannels) {
        this.ProdChannel = list_ProdChannels;
    }

    public TransactionCode getChannelTransactions() {
        return channelTransaction;
    }

    public void setChannelTransactions(TransactionCode channelTransactions) {
        this.channelTransaction = channelTransactions;
    }

    public List<ChannelUI> getProductChannels() {
        return ProductChannels;
    }

    public void setProductChannels(List<ChannelUI> productChannels) {
        ProductChannels = productChannels;
    }

    public boolean isShared() {
        return isShared;
    }

    public void setShared(boolean shared) {
        isShared = shared;
    }

    public CMSLimitType getLimit_Type() {
        return limit_Type;
    }

    public void setLimit_Type(CMSLimitType limit_Type) {
        this.limit_Type = limit_Type;
    }

    public CMSFrequencyCycleType getFrequency_Type() {
        return frequency_Type;
    }

    public void setFrequency_Type(CMSFrequencyCycleType frequency_Type) {
        this.frequency_Type = frequency_Type;
    }

    public CMSCycleLengthType getCycle_Length_Type() {
        return cycle_Length_Type;
    }

    public void setCycle_Length_Type(CMSCycleLengthType cycle_Length_Type) {
        this.cycle_Length_Type = cycle_Length_Type;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getExtendedLimit() {
        return extendedLimit;
    }

    public void setExtendedLimit(String extendedLimit) {
        this.extendedLimit = extendedLimit;
    }

    public boolean isFraudLimitEnabled() {
        return isFraudLimitEnabled;
    }

    public void setFraudLimitEnabled(boolean fraudLimitEnabled) {
        isFraudLimitEnabled = fraudLimitEnabled;
    }

    public boolean isGenOTP() {
        return isGenOTP;
    }

    public void setGenOTP(boolean genOTP) {
        isGenOTP = genOTP;
    }

    public String getThreshold() {
        return threshold;
    }

    public void setThreshold(String threshold) {
        this.threshold = threshold;
    }

    public String getProfileLimitAmount() {
        return profileLimitAmount;
    }

    public void setProfileLimitAmount(String profileLimitAmount) {
        this.profileLimitAmount = profileLimitAmount;
    }

    public String getThresholdType() {
        return thresholdType;
    }

    public void setThresholdType(String thresholdType) {
        this.thresholdType = thresholdType;
    }

    public String getThresholdValue() {
        return thresholdValue;
    }

    public void setThresholdValue(String thresholdValue) {
        this.thresholdValue = thresholdValue;
    }

    //    public String getFraudResponseCode() {
//        return fraudResponseCode;
//    }
//
//    public void setFraudResponseCode(String fraudResponseCode) {
//        this.fraudResponseCode = fraudResponseCode;
//    }


    public CMSDebitLimit getCmsLimit() {
        return cmsLimit;
    }

    public void setCmsLimit(CMSDebitLimit cmsLimit) {
        this.cmsLimit = cmsLimit;
    }

    public Set<CMSDebitLimit> getSharedLimits() {
        return sharedLimits;
    }

    public void setSharedLimits(Set<CMSDebitLimit> sharedLimits) {
        this.sharedLimits = sharedLimits;
    }

    // Author: Asim Shahzad, Date: 1st August 2019, Desc: For checking if the transaction is financial or not

    public String getLimitCategory() {
        return limitCategory;
    }

    public void setLimitCategory(String limitCategory) {
        this.limitCategory = limitCategory;
    }

    //======================================================================================
}
