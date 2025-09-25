package com.gmail.moeez.spring.Backend.Models.MessageRouting;



import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by HP on 10/4/2017.
 */
@Entity
@DynamicUpdate
@Table(name = "msg_routing")
public class MessageRoutingUI implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="MSG_ROU_UI_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "MSG_ROU_UI_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MSG_ROU_UI_SEQ")
            })
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CHANNEL_NAME", referencedColumnName = "NETNAME")
    private ChannelUI channelName;

    @Column(name = "BIN")
    private String BIN;

    @Column(name = "MSG_TYPE")
    private String msgType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TRAN_CODE", referencedColumnName = "TXN_CODE")
    private TransactionCode tranCode;

    @Column(name = "INSTITUTION_ID")
    private String institutionId;

    @Column(name = "ENTITY_TYPE")
    private String entityType;

    @Column(name = "SERVICE")
    private String service;

    @Column(name = "CARD_ISSUER")
    private String cardIssuer;

    @Column(name = "CARD_ACQUIRER")
    private String cardAcq;

    @Column(name = "CARD_RECEIVER")
    private String cardRecv;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DESTINATION", referencedColumnName = "NETNAME")
    private ChannelUI destination;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public ChannelUI getChannelName() {
        return channelName;
    }

    public void setChannelName(ChannelUI channelName) {
        this.channelName = channelName;
    }

    public String getBIN() {
        return BIN;
    }

    public void setBIN(String BIN) {
        this.BIN = BIN;
    }

    public String getMsgType() {
        return msgType;
    }

    public void setMsgType(String msgType) {
        this.msgType = msgType;
    }

    public TransactionCode getTranCode() {
        return tranCode;
    }

    public void setTranCode(TransactionCode tranCode) {
        this.tranCode = tranCode;
    }

    public String getInstitutionId() {
        return institutionId;
    }

    public void setInstitutionId(String institutionId) {
        this.institutionId = institutionId;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getCardIssuer() {
        return cardIssuer;
    }

    public void setCardIssuer(String cardIssuer) {
        this.cardIssuer = cardIssuer;
    }

    public String getCardAcq() {
        return cardAcq;
    }

    public void setCardAcq(String cardAcq) {
        this.cardAcq = cardAcq;
    }

    public String getCardRecv() {
        return cardRecv;
    }

    public void setCardRecv(String cardRecv) {
        this.cardRecv = cardRecv;
    }

    public ChannelUI getDestination() {
        return destination;
    }

    public void setDestination(ChannelUI destination) {
        this.destination = destination;
    }
}
