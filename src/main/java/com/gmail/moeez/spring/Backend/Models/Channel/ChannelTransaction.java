package com.gmail.moeez.spring.Backend.Models.Channel;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by HP on 10/6/2017.
 */
@Entity
@DynamicUpdate
@Table(name = "CHANNELTRANSACTION")
//@PrimaryKeyJoinColumn(name = "CHANNELTRX_ID")
public class ChannelTransaction implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CHANNEL_TRAN_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CHANNEL_TRAN_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CHANNEL_TRAN_SEQ")
            })
    @Column(name="CHANNELTRX_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CHANNEL_ID", referencedColumnName = "id")
    private ChannelUI channelId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TRAN_ID", referencedColumnName = "ID")
    private TransactionCode transactionID;

    public ChannelUI getChannelId() {
        return channelId;
    }

    public void setChannelId(ChannelUI channelId) {
        this.channelId = channelId;
    }

    public TransactionCode getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(TransactionCode transactionID) {
        this.transactionID = transactionID;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long channelTxnID) {
        this.id = channelTxnID;
    }


    @Override
    public String toString() {
        if(channelId != null && transactionID !=null ){
            return "ChannelParams:" + channelId.getChannelName() +
                    ", Transaction:" + transactionID.getTransactionName() ;
        }
        return "";
    }
}
