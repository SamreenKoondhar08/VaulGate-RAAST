package com.gmail.moeez.spring.Backend.Models.Fraud;//package com.gmail.moeez.spring.Backend.Models.Fraud;
//
//import com.gmail.moeez.spring.Backend.Models.AML.AMLCustomer;
//import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
//import com.gmail.moeez.spring.Backend.Models.TransactionCode;
//import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
//
//import javax.persistence.*;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "FRM_CUST_TXN")
//public class FRMCustomerTransaction  extends BaseEntity<Long> {
//    @Id
//    @GeneratedValue(generator="FRM_CUST_TXN-gen")
//    @org.hibernate.annotations.GenericGenerator(name = "FRM_CUST_TXN-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
//            parameters = {
//                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
//                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
//                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRM_CUST_TXN_SEQ")
//            })
//    private Long id;
//
//    @Override
//    public Long getId() {
//        return id;
//    }
//
//    @Override
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "TXN", referencedColumnName = "TXN_CODE")
//    private TransactionCode transactionCode;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "RESP_CODE", referencedColumnName = "CODE")
//    private SwitchRespCodes switchRespCodes;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "CUSTOMER_ID", referencedColumnName = "CUSTOMER_ID")
//    private AMLCustomer customer;
//
//    @Embedded
//    @AttributeOverrides({
//            @AttributeOverride(name = "dayDate.date", column = @Column(name = "TXN_DATE")),
//            @AttributeOverride(name = "dayTime.dayTime", column = @Column(name = "TXN_TIME"))
//    })
//    private LocalDateTime dateTime;
//
//    @Column(name = "REL_ID")
//    private String relationshipID;
//
//    @Column(name = "AMOUNT")
//    private String txnAmount;
//
//
//    public TransactionCode getTransactionCode() {
//        return transactionCode;
//    }
//
//    public void setTransactionCode(TransactionCode transactionCode) {
//        this.transactionCode = transactionCode;
//    }
//
//    public SwitchRespCodes getSwitchRespCodes() {
//        return switchRespCodes;
//    }
//
//    public void setSwitchRespCodes(SwitchRespCodes switchRespCodes) {
//        this.switchRespCodes = switchRespCodes;
//    }
//
//    public AMLCustomer getCustomer() {
//        return customer;
//    }
//
//    public void setCustomer(AMLCustomer customer) {
//        this.customer = customer;
//    }
//
//    public LocalDateTime getDateTime() {
//        return dateTime;
//    }
//
//    public void setDateTime(LocalDateTime dateTime) {
//        this.dateTime = dateTime;
//    }
//
//    public String getRelationshipID() {
//        return relationshipID;
//    }
//
//    public void setRelationshipID(String relationshipID) {
//        this.relationshipID = relationshipID;
//    }
//
//    public String getTxnAmount() {
//        return txnAmount;
//    }
//
//    public void setTxnAmount(String txnAmount) {
//        this.txnAmount = txnAmount;
//    }
//}
