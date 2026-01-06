package com.gmail.moeez.spring.ui.views.RequestForCancellation;

import com.vaadin.flow.data.binder.Binder;

//MFahad: Created Search Form for Request for Cancellation

public class RequestForCancellationFilter {

    private String serviceName = null;
    private String transactionType = null;
    private String raastMsgId = null;
    private String txnRefNum = null;
    // Samreen Koondhar: Added rrn field 01-01-2026
    private String rrn = null;

    public Binder<RequestForCancellationFilter> binder = null;

    public RequestForCancellationFilter() {
        this.binder = new Binder<>(RequestForCancellationFilter.class);
    }

    // Getters and Setters

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getRaastMsgId() {
        return raastMsgId;
    }

    public void setRaastMsgId(String raastMsgId) {
        this.raastMsgId = raastMsgId;
    }

    public String getTxnRefNum() {
        return txnRefNum;
    }

    public void setTxnRefNum(String txnRefNum) {
        this.txnRefNum = txnRefNum;
    }

    // Samreen Koondhar: Added Getter and Setter for rrn 01-01-2026
    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public Binder<RequestForCancellationFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<RequestForCancellationFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        // Samreen Koondhar: Updated toString to include rrn and remove referenceNumber 01-01-2026
        return "RequestForCancellationFilter{" +
                "serviceName='" + serviceName + '\'' +
                ", transactionType='" + transactionType + '\'' +
                ", raastMsgId='" + raastMsgId + '\'' +
                ", txnRefNum='" + txnRefNum + '\'' +
                ", rrn='" + rrn + '\'' +
                '}';
    }
}