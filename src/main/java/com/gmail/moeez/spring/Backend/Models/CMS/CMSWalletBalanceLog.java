package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "CMS_WALLETBAL_LOG")
public class CMSWalletBalanceLog extends BaseEntity<Long> {
    @Id
    @Column(name = "ID")
    private Long id;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ACCOUNT")
    private CMSAccount account;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "LINKED_ACCOUNT")
    private CMSLinkedAccount linkedAccount;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "EMI_WALLET")
    private CMSEMIWallet emiWallet;


    @Column(name = "TXN_NAME")
    private String transactionName;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "TRANSACTION")
    private TransactionLog transactionLog;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CHANNEL_ID", referencedColumnName = "CHANNEL_ID")
    private ChannelUI channel;

    @Column(name= "TXN_NATURE")
    private String transactionNature;

    @Column(name = "ORIGINAL_BALANCE")
    private String originalBalance;

    @Column(name = "UPDATEED_BALANCE")
    private String updatedBalance;

    public CMSAccount getAccount() {
        return account;
    }

    public void setAccount(CMSAccount account) {
        this.account = account;
    }

    public CMSLinkedAccount getLinkedAccount() {
        return linkedAccount;
    }

    public void setLinkedAccount(CMSLinkedAccount linkedAccount) {
        this.linkedAccount = linkedAccount;
    }

    public CMSEMIWallet getEmiWallet() {
        return emiWallet;
    }

    public void setEmiWallet(CMSEMIWallet emiWallet) {
        this.emiWallet = emiWallet;
    }

    public String getTransactionName() {
        return transactionName;
    }

    public void setTransactionName(String transactionName) {
        this.transactionName = transactionName;
    }

    public TransactionLog getTransactionLog() {
        return transactionLog;
    }

    public void setTransactionLog(TransactionLog transactionLog) {
        this.transactionLog = transactionLog;
    }

    public ChannelUI getChannel() {
        return channel;
    }

    public void setChannel(ChannelUI channel) {
        this.channel = channel;
    }

    public String getTransactionNature() {
        return transactionNature;
    }

    public void setTransactionNature(String transactionNature) {
        this.transactionNature = transactionNature;
    }

    public String getOriginalBalance() {
        return originalBalance;
    }

    public void setOriginalBalance(String originalBalance) {
        this.originalBalance = originalBalance;
    }

    public String getUpdatedBalance() {
        return updatedBalance;
    }

    public void setUpdatedBalance(String updatedBalance) {
        this.updatedBalance = updatedBalance;
    }
}
