package com.gmail.moeez.spring.Backend.Models.CMS;


import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@DynamicUpdate
@Table(name = "CMS_TXN_LEDGER_MAP")
public class CMSTransactionLedgerMap extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_TXN_LEDGER_MAP_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_TXN_LEDGER_MAP_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_TXN_LEDGER_MAP_SEQ")
            })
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
    @JoinColumn(name = "TRANSACTION")
    private TransactionLog transactionLog;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "DEBIT_ACCOUNT_TYPE")
    private CMSAccountType debitAccountType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CREDIT_ACCOUNT_TYPE")
    private CMSAccountType creditAccountType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CMS_EMI_WALLET")
    private CMSEMIWallet cmsemiWallet;

//    @Column(name = "LASTUPDATEDATE", columnDefinition = "TIMESTAMP")
//    private LocalDateTime lastUpdateDate;
//
//    @Column(name = "CREATEDATE", columnDefinition = "TIMESTAMP")
//    private LocalDateTime createdDate;

    public TransactionLog getTransactionLog() {
        return transactionLog;
    }

    public void setTransactionLog(TransactionLog transactionLog) {
        this.transactionLog = transactionLog;
    }

    public CMSAccountType getDebitAccountType() {
        return debitAccountType;
    }

    public void setDebitAccountType(CMSAccountType debitAccountType) {
        this.debitAccountType = debitAccountType;
    }

    public CMSAccountType getCreditAccountType() {
        return creditAccountType;
    }

    public void setCreditAccountType(CMSAccountType creditAccountType) {
        this.creditAccountType = creditAccountType;
    }

    public CMSEMIWallet getCmsemiWallet() {
        return cmsemiWallet;
    }

    public void setCmsemiWallet(CMSEMIWallet cmsemiWallet) {
        this.cmsemiWallet = cmsemiWallet;
    }

//    public LocalDateTime getLastUpdateDate() {
//        return lastUpdateDate;
//    }
//
//    public void setLastUpdateDate(LocalDateTime lastUpdateDate) {
//        this.lastUpdateDate = lastUpdateDate;
//    }
//
//    public LocalDateTime getCreatedDate() {
//        return createdDate;
//    }
//
//    public void setCreatedDate(LocalDateTime createdDate) {
//        this.createdDate = createdDate;
//    }
}
