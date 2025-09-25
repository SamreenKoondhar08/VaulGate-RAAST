package com.gmail.moeez.spring.Backend.Models;

public class PaymentMonitoringRequest {
    String status;

    public PaymentMonitoringRequest() {
    }

    public PaymentMonitoringRequest(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
