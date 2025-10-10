package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCycleLengthType;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSFrequencyCycleType;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSLimitType;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "FRAUD_LIMIT")
public class FraudLimit implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="FRAUD_LIMIT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRAUD_LIMIT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRAUD_LIMIT_ID_SEQ")
            })
    private Long Id;

    @Column(name = "LIMIT_NAME")
    private String limitName;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "channel_id", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="MERCHANT_LIMIT_NETWORK_INFO_FK1")
    //@Column(name = "channel_id")
    private ChannelUI channelId;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "transaction_type", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="MERCHANT_LIMIT_TRANSACTIONCODE_FK1")
    //@Column(name = "transaction_type")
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

    @Column(name = "IS_ACTIVE")
    private boolean isActive;

    @Column(name = "OTP_RETRIES")
    private String OTPRetries;

    @Column(name = "IS_EXTENDED")
    private boolean isExtended;

    @Transient
    private ChannelUI Channel;

    @Transient
    private TransactionCode channelTransaction;

    @Transient
    private List<ChannelUI> ProductChannels;

    @Override
    public Long getId() {
        return Id;
    }

    @Override
    public void setId(Long id) {
        Id = id;
    }

    public String getLimitName() {
        return limitName;
    }

    public void setLimitName(String limitName) {
        this.limitName = limitName;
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
        return Channel;
    }

    public void setList_ProdChannels(ChannelUI list_ProdChannels) {
        this.Channel = list_ProdChannels;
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

    public boolean isExtended() {
        return isExtended;
    }

    public void setExtended(boolean extended) {
        isExtended = extended;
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

    public String getOTPRetries() {
        return OTPRetries;
    }

    public void setOTPRetries(String OTPRetries) {
        this.OTPRetries = OTPRetries;
    }

    @Override
    public String toString() {
        return this.limitName;
    }
}
