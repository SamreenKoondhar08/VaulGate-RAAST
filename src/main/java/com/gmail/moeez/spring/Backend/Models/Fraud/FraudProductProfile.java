package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by HP on 10/1/2018.
 */
@Entity
@Table(name = "FRAUD_PRODUCT_PROFILE")
public class FraudProductProfile extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="FRAUD_PRODUCT_PROFILE_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRAUD_PRODUCT_PROFILE_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRAUD_PRODUCT_PROFILE_ID_SEQ")
            })
    private Long id;

    @Column(name="FRAUD_PRODUCT_ID")
    private FraudProduct fraudProductID;

    @Column(name="FRAUD_PROFILE_ID")
    private FraudProfile fraudProfileID;

    public FraudProductProfile()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public FraudProduct getFraudProductID() {
        return fraudProductID;
    }

    public void setFraudProductID(FraudProduct fraudProductID) {
        this.fraudProductID = fraudProductID;
    }

    public FraudProfile getFraudProfileID() {
        return fraudProfileID;
    }

    public void setFraudProfileID(FraudProfile fraudProfileID) {
        this.fraudProfileID = fraudProfileID;
    }
}
