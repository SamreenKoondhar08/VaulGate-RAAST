package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.util.List;

/**
 * Created by HP on 2/1/2018.
 */
@Entity
@Table(name = "CMS_SHARED_INDIVIDUAL_LIMIT")
public class CMSSharedIndividualLimit implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="CMS_LIMIT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_LIMIT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_LIMIT_ID_SEQ")
            })
    private Long Id;

    @Column(name = "product_id")
    private String productId;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "channel_id", referencedColumnName = "CHANNEL_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="CMS_LIMIT_NETWORK_INFO_FK1")
    private ChannelUI channelId;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "transaction_type", referencedColumnName = "TXN_CODE", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="CMS_LIMIT_TRANSACTIONCODE_FK1")
    private TransactionCode transactionType;

    @Embedded
    @AttributeOverrides({@AttributeOverride(name = "LIMIT_TYPE", column = @Column(name = "limit_Type"))})
    private CMSLimitType limit_Type;

    @Embedded
    @AttributeOverrides({@AttributeOverride(name = "FREQUENCY_TYPE", column = @Column(name = "frequency_type"))})
    private CMSFrequencyCycleType frequency_Type;

    @Column(name = "amount")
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

    @Column(name = "LIMIT_FK")
    private Long cmsLimit;

    @Column(name = "LIMIT_CATEGORY")
    private String limitCategory;

    @Column(name = "CARD_NUMBER")
    private String cardNumber;

    @Transient
    private ChannelUI ProdChannel;

    @Transient
    private TransactionCode channelTransaction;

    @Transient
    private List<ChannelUI> ProductChannels;

    @Transient
    private String channelName;

    @Transient
    private String transactionName;

    @Override
    public Long getId() {
        return Id;
    }

    @Override
    public void setId(Long id) {
        Id = id;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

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

    public Long getCmsLimit() {
        return cmsLimit;
    }

    public void setCmsLimit(Long cmsLimit) {
        this.cmsLimit = cmsLimit;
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

    public String getLimitCategory() {
        return limitCategory;
    }

    public void setLimitCategory(String limitCategory) {
        this.limitCategory = limitCategory;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
}
