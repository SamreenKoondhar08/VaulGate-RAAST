package com.gmail.moeez.spring.Backend.Models;


public class TransactionRefund {
    private TransactionPortal transactionPortal;
    private String memo;
    private String documentBase64;
    private String documentName;
    private String uploadDateTime;
    private String pin;

    public TransactionRefund() {
    }

    public TransactionRefund(TransactionPortal transactionPortal, String memo, String documentBase64, String documentName, String uploadDateTime, String pin) {
        this.transactionPortal = transactionPortal;
        this.memo = memo;
        this.documentBase64 = documentBase64;
        this.documentName = documentName;
        this.uploadDateTime = uploadDateTime;
        this.pin = pin;
    }

    public String getUploadDateTime() {
        return uploadDateTime;
    }

    public void setUploadDateTime(String uploadDateTime) {
        this.uploadDateTime = uploadDateTime;
    }

    public TransactionPortal getTransactionPortal() {
        return transactionPortal;
    }

    public void setTransactionPortal(TransactionPortal transactionPortal) {
        this.transactionPortal = transactionPortal;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getDocumentBase64() {
        return documentBase64;
    }

    public void setDocumentBase64(String documentBase64) {
        this.documentBase64 = documentBase64;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }
}
