package com.gmail.moeez.spring.Backend.Models;

import java.util.List;

public class TransactionLogServiceNamePieGraph2 {
    Long id;
    String serviceName;
    List<TransactionLog> transactionLog;
//    Double txnAmount;


    public TransactionLogServiceNamePieGraph2(String serviceName, List<TransactionLog> transactionLog) {
        this.serviceName = serviceName;
        this.transactionLog = transactionLog;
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

    public List<TransactionLog> getTransactionLog() {
        return transactionLog;
    }

    public void setTransactionLog(List<TransactionLog> transactionLog) {
        this.transactionLog = transactionLog;
    }

}
