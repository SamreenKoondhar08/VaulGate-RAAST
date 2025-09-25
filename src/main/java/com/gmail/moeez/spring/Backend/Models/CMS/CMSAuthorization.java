package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

/**
 * Created by HP on 02/09/2019.
 */

@Entity
@Table(name="CMS_AUTH")
public class CMSAuthorization implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_CARD_AUTH_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_CARD_AUTH_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CARD_AUTH_ID_SEQ")
            })
    Long id;

    @Column(name="RELATIONSHIP", updatable = false)
    private String card_relid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CMS_CARD_ID")
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="CR_CARDNO_FK")
    private CMSCard card;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CMS_ACCOUNT_ID")
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="CR_ACCNO_FK")
    private CMSAccount account;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CMS_CUSTOMER_ID")
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="CR_CARDNO_FK")
    private CMSCustomer customer;

    @Column(name = "CHANNEL")
    private String channel;

    @Column(name="OFFSET")
    String offSet;

    @Column(name="REM_RETRIES")
    String remainingRetries;

    @Column(name="STATUS")
    String status;

    @Column(name="REASON_CODE")
    String reasonCode;

    @Column(name="MAX_RETRIES")
    String maximumRetries;

    @Column(name="IS_DEFAULT")
    Boolean isDefault;

    @Transient
    String cardNumber;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getCard_relid() {
        return card_relid;
    }

    public void setCard_relid(String card_relid) {
        this.card_relid = card_relid;
    }

    public CMSCard getCard() {
        return card;
    }

    public void setCard(CMSCard card) {
        this.card = card;
    }

    public CMSAccount getAccount() {
        return account;
    }

    public void setAccount(CMSAccount account) {
        this.account = account;
    }

    public CMSCustomer getCustomer() {
        return customer;
    }

    public void setCustomer(CMSCustomer customer) {
        this.customer = customer;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getOffSet() {
        return offSet;
    }

    public void setOffSet(String offSet) {
        this.offSet = offSet;
    }

    public String getRemainingRetries() {
        return remainingRetries;
    }

    public void setRemainingRetries(String remainingRetries) {
        this.remainingRetries = remainingRetries;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReasonCode() {
        return reasonCode;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public String getMaximumRetries() {
        return maximumRetries;
    }

    public void setMaximumRetries(String maximumRetries) {
        this.maximumRetries = maximumRetries;
    }

    public Boolean getDefault() {
        return isDefault;
    }

    public void setDefault(Boolean aDefault) {
        isDefault = aDefault;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
}
