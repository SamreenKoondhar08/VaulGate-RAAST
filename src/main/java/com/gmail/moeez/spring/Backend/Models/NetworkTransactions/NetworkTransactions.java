package com.gmail.moeez.spring.Backend.Models.NetworkTransactions;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import com.sun.xml.bind.v2.schemagen.xmlschema.List;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Dawood on 3/11/2020.
 */
@Entity
@Table(name = "NETWORK_TRAN")
public class NetworkTransactions implements IEntity<Long> {

        @Id
        @Column(name="ID")
        @GeneratedValue(generator="NETWORK_TRANSACTIONS_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "NETWORK_TRANSACTIONS_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "NETWORK_TRANSACTIONS_SEQ")
                })
        private Long id;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "SRCCHANNEL", referencedColumnName = "NETNAME")
        private ChannelUI srcChannel;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "DESTCHANNEL", referencedColumnName = "NETNAME")
        private ChannelUI destChannel;

        @Column(name="TRANSACTIONS")
        private String transactionCodes;


        public void NetworkTransactions()
        {}

        @Override
        public Long getId() {
            return id;
        }

        @Override
        public void setId(Long id) {
            this.id = id;
        }

        public ChannelUI getSrcChannel() {
            return srcChannel;
        }

        public void setSrcChannel(ChannelUI srcChannel) {
            this.srcChannel = srcChannel;
        }

        public ChannelUI getDestChannel() {
            return destChannel;
        }

        public void setDestChannel(ChannelUI destChannel) {
            this.destChannel = destChannel;
        }

        public String getTransactionCodes() {
            return transactionCodes;
        }

        public void setTransactionCodes(String transactionCodes) {
            this.transactionCodes = transactionCodes;
        }
}
