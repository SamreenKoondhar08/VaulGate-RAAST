package com.gmail.moeez.spring.Backend.Models.Fraud;//package com.gmail.moeez.spring.Backend.Models.Fraud;
//
//import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
//import org.hibernate.annotations.ForeignKey;
//
//import javax.persistence.*;
//
///**
// * Created by HP on 08/01/2019.
// */
//@Entity
//@Table(name = "TXN_BLOCK_STAT")
//public class TxnBlockStats extends BaseEntity<Long> {
//    @javax.persistence.Id
//    private Long Id;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "RULE_ID")
//    @ForeignKey(name = "tbs_tbr_fk")
//    private TxnBlockKey txnBlockKey;
//
//    @Column(name = "DAILY_FRAUD_COUNT")
//    private String dailyFraudCount;
//
//    @Column(name = "DAILY_FRAUD_AMOUNT")
//    private String dailyFraudAmount;
//
//    @Column(name = "AVG_PERFORMANCE")
//    private String avgPerformance;
//
//    @AttributeOverrides({
//            @AttributeOverride(name = "dayDate.date", column = @Column(name = "LAST_UPDATE_DATE")),
//            @AttributeOverride(name = "dayTime.dayTime", column = @Column(name = "LAST_UPDATE_TIME"))
//    })
//    protected DateTime lastUpdateDateTime;
//
//    @Override
//    public Long getId() {
//        return Id;
//    }
//
//    @Override
//    public void setId(Long id) {
//        Id = id;
//    }
//
//    public TxnBlockKey getTxnBlockKey() {
//        return txnBlockKey;
//    }
//
//    public void setTxnBlockKey(TxnBlockKey txnBlockKey) {
//        this.txnBlockKey = txnBlockKey;
//    }
//
//    public String getDailyFraudCount() {
//        return dailyFraudCount;
//    }
//
//    public void setDailyFraudCount(String dailyFraudCount) {
//        this.dailyFraudCount = dailyFraudCount;
//    }
//
//    public String getDailyFraudAmount() {
//        return dailyFraudAmount;
//    }
//
//    public void setDailyFraudAmount(String dailyFraudAmount) {
//        this.dailyFraudAmount = dailyFraudAmount;
//    }
//
//    public String getAvgPerformance() {
//        return avgPerformance;
//    }
//
//    public void setAvgPerformance(String avgPerformance) {
//        this.avgPerformance = avgPerformance;
//    }
//
//    public DateTime getLastUpdateDateTime() {
//        return lastUpdateDateTime;
//    }
//
//    public void setLastUpdateDateTime(DateTime lastUpdateDateTime) {
//        this.lastUpdateDateTime = lastUpdateDateTime;
//    }
//}
