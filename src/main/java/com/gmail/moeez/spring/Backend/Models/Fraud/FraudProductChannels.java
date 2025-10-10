package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.util.List;

/**
 * Created by HP on 10/2/2018.
 */

@Entity
@Table(name = "FRAUD_PRODUCT_CHANNELS")
public class FraudProductChannels extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="FRAUD_PROD_CHANNELS_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRAUD_PROD_CHANNELS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRAUD_PROD_CHANNELS_ID_SEQ")
            })
    private Long id;

    @Column(name = "PRODUCT_ID")
    private String productID;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CHANNEL_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="FRAUD_PRODUCT_CHANNEL_ID")
    private ChannelUI channelID;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "TRANSACTIONCODES", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="FRAUD_PRODUCT_CHANNEL_TXN_ID")
    private TransactionCode TxnCode;

    @Transient
    private List<TransactionCode> lst_ProdChannelTxns;

    public FraudProductChannels()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getProductID() {
        return productID;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public ChannelUI getChannelID() {
        return channelID;
    }

    public void setChannelID(ChannelUI channelID) {
        this.channelID = channelID;
    }

    public TransactionCode getTxnCode() {
        return TxnCode;
    }

    public void setTxnCode(TransactionCode txnCode) {
        TxnCode = txnCode;
    }

    public List<TransactionCode> getLst_ProdChannelTxns() {
        return lst_ProdChannelTxns;
    }

    public void setLst_ProdChannelTxns(List<TransactionCode> lst_ProdChannelTxns) {
        this.lst_ProdChannelTxns = lst_ProdChannelTxns;
    }
}
