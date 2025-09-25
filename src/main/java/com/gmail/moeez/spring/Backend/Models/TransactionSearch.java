package com.gmail.moeez.spring.Backend.Models;


public class TransactionSearch {
    private String txnRefNumber;
    private String tranDateTimeFrom;
    private String tranDateTimeTo;
    private String respCode;
    private String paymentMethod;
    private String tranCurrency;

    private String toSubAgent;
    private String rating;
    private String fromSubAgent;

    private String creditDebit;


    private String fileName;


    public TransactionSearch() {
    }

    public TransactionSearch(String txnRefNumber, String tranDateTimeFrom, String tranDateTimeTo, String respCode, String paymentMethod, String tranCurrency) {
        this.txnRefNumber = txnRefNumber;
        this.tranDateTimeFrom = tranDateTimeFrom;
        this.tranDateTimeTo = tranDateTimeTo;
        this.respCode = respCode;
        this.paymentMethod = paymentMethod;
        this.tranCurrency = tranCurrency;
    }

    public TransactionSearch(String txnRefNumber, String tranDateTimeFrom, String tranDateTimeTo, String respCode, String paymentMethod, String tranCurrency, String toSubAgent, String rating) {
        this.txnRefNumber = txnRefNumber;
        this.tranDateTimeFrom = tranDateTimeFrom;
        this.tranDateTimeTo = tranDateTimeTo;
        this.respCode = respCode;
        this.paymentMethod = paymentMethod;
        this.tranCurrency = tranCurrency;
        this.toSubAgent = toSubAgent;
        this.rating = rating;
    }

    public String getTxnRefNumber() {
        return txnRefNumber;
    }

    public void setTxnRefNumber(String txnRefNumber) {
        this.txnRefNumber = txnRefNumber;
    }

    public String getTranDateTimeFrom() {
        return tranDateTimeFrom;
    }

    public void setTranDateTimeFrom(String tranDateTimeFrom) {
        this.tranDateTimeFrom = tranDateTimeFrom;
    }

    public String getTranDateTimeTo() {
        return tranDateTimeTo;
    }

    public void setTranDateTimeTo(String tranDateTimeTo) {
        this.tranDateTimeTo = tranDateTimeTo;
    }

    public String getRespCode() {
        return respCode;
    }

    public void setRespCode(String respCode) {
        this.respCode = respCode;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getTranCurrency() {
        return tranCurrency;
    }

    public void setTranCurrency(String tranCurrency) {
        this.tranCurrency = tranCurrency;
    }

    public String getToSubAgent() {
        return toSubAgent;
    }

    public void setToSubAgent(String toSubAgent) {
        this.toSubAgent = toSubAgent;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getFromSubAgent() {
        return fromSubAgent;
    }

    public void setFromSubAgent(String fromSubAgent) {
        this.fromSubAgent = fromSubAgent;
    }

    public String getCreditDebit() {
        return creditDebit;
    }

    public void setCreditDebit(String creditDebit) {
        this.creditDebit = creditDebit;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}
