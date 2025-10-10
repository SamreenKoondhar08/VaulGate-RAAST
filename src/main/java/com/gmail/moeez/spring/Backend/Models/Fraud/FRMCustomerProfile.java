package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.AML.AMLCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by HP on 04/01/2019.
 */
@Entity
@Table(name = "FRM_CUST_PROFILE")
public class FRMCustomerProfile implements IEntity<Long> {
    @Id
    @Column(name = "ID")
    private Long id;

//    @Column(name = "CUSTOMER_ID")
//    private String customerID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID", referencedColumnName = "CUSTOMER_ID")
    private AMLCustomer customerID;

    @Column(name = "RELATION")
    private Integer relation;

//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "CHANNEL")
//    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//    @ForeignKey(name="FRM_CHANNEL_ID_FK1")
//    private ChannelUI channel;

//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "TXN_ID")
//    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//    @ForeignKey(name="FRM_TXN_ID_FK1")
//    private TransactionCode transactionID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CHANNEL", referencedColumnName = "CHANNEL_ID")
    private ChannelUI channel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TXN_ID", referencedColumnName = "TXN_CODE")
    private TransactionCode transactionID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PRODUCT_ID", referencedColumnName = "PRODUCT_ID")
    private CMSProduct cmsProduct;

    @Column(name = "TXN_COUNT")
    private String transactionCount;

    @Column(name = "AVG_TXN_AMOUNT")
    private Integer avgTransactionAmount;

    @Column(name = "MIN_TXN_AMOUNT")
    private Integer minTransactionAmount;

    @Column(name = "MAX_TXN_AMOUNT")
    private Integer maxTransactionAmount;

    //Moeez Edited, Dated: 18th April 2019
    @Column(name = "AVG_TXN_DUR_FROM")
    private String averageTransactionRequestDurationFrom;

    @Transient
    private String averageTransactionRequestDurationFromTime;

    @Column(name = "AVG_TXN_DUR_TO")
    private String averageTransactionRequestDurationTo;

    @Transient
    private String averageTransactionRequestDurationToTime;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public AMLCustomer getCustomerID() {
        return customerID;
    }

    public void setCustomerID(AMLCustomer customerID) {
        this.customerID = customerID;
    }

    public Integer getRelation() {
        return relation;
    }

    public void setRelation(Integer relation) {
        this.relation = relation;
    }

    public ChannelUI getChannel() {
        return channel;
    }

    public void setChannel(ChannelUI channel) {
        this.channel = channel;
    }

    public TransactionCode getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(TransactionCode transactionID) {
        this.transactionID = transactionID;
    }

    public String getTransactionCount() {
        return transactionCount;
    }

    public void setTransactionCount(String transactionCount) {
        this.transactionCount = transactionCount;
    }

    public Integer getAvgTransactionAmount() {
        return avgTransactionAmount;
    }

    public void setAvgTransactionAmount(Integer avgTransactionAmount) {
        this.avgTransactionAmount = avgTransactionAmount;
    }

    public Integer getMinTransactionAmount() {
        return minTransactionAmount;
    }

    public void setMinTransactionAmount(Integer minTransactionAmount) {
        this.minTransactionAmount = minTransactionAmount;
    }

    public Integer getMaxTransactionAmount() {
        return maxTransactionAmount;
    }

    public void setMaxTransactionAmount(Integer maxTransactionAmount) {
        this.maxTransactionAmount = maxTransactionAmount;
    }

    public String getAverageTransactionRequestDurationFrom() {
        return averageTransactionRequestDurationFrom;
    }

    public void setAverageTransactionRequestDurationFrom(String averageTransactionRequestDurationFrom) {
        this.averageTransactionRequestDurationFrom = averageTransactionRequestDurationFrom;
    }

    public String getAverageTransactionRequestDurationTo() {
        return averageTransactionRequestDurationTo;
    }

    public void setAverageTransactionRequestDurationTo(String averageTransactionRequestDurationTo) {
        this.averageTransactionRequestDurationTo = averageTransactionRequestDurationTo;
    }

    public String getAverageTransactionRequestDurationFromTime() {
        if(this.averageTransactionRequestDurationFrom != null) {
            if (this.getAverageTransactionRequestDurationFrom().length() == 6) {
                return  averageTransactionRequestDurationFrom.substring(0,2)
                        + ":" + averageTransactionRequestDurationFrom.substring(2,4)
                        + ":" + averageTransactionRequestDurationFrom.substring(4,6);
            }
        }
        return this.averageTransactionRequestDurationFrom;
    }

    public void setAverageTransactionRequestDurationFromTime(String averageTransactionRequestDurationFromTime) {
        this.averageTransactionRequestDurationFromTime = averageTransactionRequestDurationFromTime;
    }

    public String getAverageTransactionRequestDurationToTime() {
        if(this.averageTransactionRequestDurationTo != null) {
            if (this.getAverageTransactionRequestDurationTo().length() == 6) {
                return  averageTransactionRequestDurationTo.substring(0,2)
                        + ":" + averageTransactionRequestDurationTo.substring(2,4)
                        + ":" + averageTransactionRequestDurationTo.substring(4,6);
            }
        }
        return this.averageTransactionRequestDurationTo;
    }

    public void setAverageTransactionRequestDurationToTime(String averageTransactionRequestDurationToTime) {
        this.averageTransactionRequestDurationToTime = averageTransactionRequestDurationToTime;
    }


    public CMSProduct getCmsProduct() {
        return cmsProduct;
    }

    public void setCmsProduct(CMSProduct cmsProduct) {
        this.cmsProduct = cmsProduct;
    }
}
