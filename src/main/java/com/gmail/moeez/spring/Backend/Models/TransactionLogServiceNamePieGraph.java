package com.gmail.moeez.spring.Backend.Models;

public class TransactionLogServiceNamePieGraph {
    Long id;
    String serviceName;
//    List<TransactionLog> transactionLog;
    Double txnAmount;

    public TransactionLogServiceNamePieGraph(String serviceName, Double txnAmount) {
        this.serviceName = serviceName;
        this.txnAmount = txnAmount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

//    public List<TransactionLog> getTransactionLog() {
//        return transactionLog;
//    }
//
//    public void setTransactionLog(List<TransactionLog> transactionLog) {
//        this.transactionLog = transactionLog;
//    }


    public Double getTxnAmount() {
        return txnAmount;
    }

    public void setTxnAmount(Double txnAmount) {
        this.txnAmount = txnAmount;
    }
}
