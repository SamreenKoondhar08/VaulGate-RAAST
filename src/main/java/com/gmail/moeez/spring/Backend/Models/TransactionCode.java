package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Created by HP on 10/6/2017.
 */
@Entity
@Table(name = "TRANSACTIONCODES")
public class TransactionCode implements IEntity<Long> {
    @Id
    @Column(name="ID")
    private Long id;

//    @Id
//    @Column(name="TXN_ID")
//    private Long id;

    @Column(name="TXN_CODE")
    private String transactionCode;

    @Column(name = "TXN_NAME")
    private String transactionName;

    @Column(name = "TXN_DESC")
    private String transactionDescription;

    @Column(name = "IS_FINANCIAL")
    private boolean isFinancial;

    @Column(name = "IS_ENABLED")
    private boolean isEnabled;

    @Column(name = "ISO_TRAN_CODE")
    private String ISOTransactionCode;

    @Column(name="SERVICE_NAME")
    private String serviceName;

    @Column(name="API_NAME")
    private String apiName;

    public void TransactionCode()
    {}



    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long aLong) {
        id = aLong;
    }



    public String getISOTransactionCode() {
        return ISOTransactionCode;
    }

    public void setISOTransactionCode(String ISOTransactionCode) {
        this.ISOTransactionCode = ISOTransactionCode;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(String transactionCode) {
        this.transactionCode = transactionCode;
    }

    public String getTransactionName() {
        return transactionName;
    }

    public void setTransactionName(String transactionName) {
        this.transactionName = transactionName;
    }

    public String getTransactionDescription() {
        return transactionDescription;
    }

    public void setTransactionDescription(String transactionDescription) {
        this.transactionDescription = transactionDescription;
    }

    public boolean isEnabled() {
        return isEnabled;
    }

    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
    }

    public boolean isFinancial() {
        return isFinancial;
    }

    public void setFinancial(boolean financial) {
        isFinancial = financial;
    }

    public String getApiName() {
        return apiName;
    }

    public void setApiName(String apiName) {
        this.apiName = apiName;
    }

    @Override
    public String toString() {
        return transactionCode + "-" + transactionName;
    }

}
