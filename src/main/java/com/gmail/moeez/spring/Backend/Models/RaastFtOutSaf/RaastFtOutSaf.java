package com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.util.Date;

/**
 * Created by Samreen Koondhar on 30/09/2025.
 */
@Entity
@DynamicUpdate
@Table(name = "RAAST_FT_OUT_SAF")
public class RaastFtOutSaf extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="RAAST_FT_OUT_SAF_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "RAAST_FT_OUT_SAF_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "RAAST_FT_OUT_SAF_SEQ")
            })
    private Long id;

    @Column(name = "TRANSACTION")
    private Long transaction;

    @Column(name = "COUNTER")
    private Long counter;

    @Column(name = "LOG_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date logDate;

    @Lob
    @Column(name = "DOCUMENT")
    private String document;

    @Column(name = "IS_DELETED", length = 1)
    private String isDeleted;

    @Column(name = "RESPCODE", length = 30)
    private String respcode;

    @Column(name = "RETRANSMIT_SIGNAL", length = 1)
    private String retransmitSignal;

    @Column(name = "TXNREFNUM", length = 100)
    private String txnRefNum;

    @Lob
    @Column(name = "INQUIRY_DOCUMENT")
    private String inquiryDocument;

    @Column(name = "IS_FIRST_ATTEMPT", length = 1)
    private String isFirstAttempt;

    @Column(name = "INQ_TRANSACTION")
    private Long inqTransaction;

    @Column(name = "SERVICENAME", length = 50)
    private String serviceName;

    @Column(name = "IS_ONLY_REVERSAL", length = 2)
    private String isOnlyReversal;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public Long getTransaction() {
        return transaction;
    }

    public void setTransaction(Long transaction) {
        this.transaction = transaction;
    }

    public Long getCounter() {
        return counter;
    }

    public void setCounter(Long counter) {
        this.counter = counter;
    }

    public Date getLogDate() {
        return logDate;
    }

    public void setLogDate(Date logDate) {
        this.logDate = logDate;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getRespcode() {
        return respcode;
    }

    public void setRespcode(String respcode) {
        this.respcode = respcode;
    }

    public String getRetransmitSignal() {
        return retransmitSignal;
    }

    public void setRetransmitSignal(String retransmitSignal) {
        this.retransmitSignal = retransmitSignal;
    }

    public String getTxnRefNum() {
        return txnRefNum;
    }

    public void setTxnRefNum(String txnRefNum) {
        this.txnRefNum = txnRefNum;
    }

    public String getInquiryDocument() {
        return inquiryDocument;
    }

    public void setInquiryDocument(String inquiryDocument) {
        this.inquiryDocument = inquiryDocument;
    }

    public String getIsFirstAttempt() {
        return isFirstAttempt;
    }

    public void setIsFirstAttempt(String isFirstAttempt) {
        this.isFirstAttempt = isFirstAttempt;
    }

    public Long getInqTransaction() {
        return inqTransaction;
    }

    public void setInqTransaction(Long inqTransaction) {
        this.inqTransaction = inqTransaction;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getIsOnlyReversal() {
        return isOnlyReversal;
    }

    public void setIsOnlyReversal(String isOnlyReversal) {
        this.isOnlyReversal = isOnlyReversal;
    }
}