package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by HP on 10/1/2018.
 */
@Entity
@Table(name = "FRAUD_PRODUCT")
public class FraudProduct extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_PROD_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_PROD_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_PROD_ID_SEQ")
            })
    private Long id;

    @Column(name="PRODUCT_ID")
    private String productID;

    @Column(name="PRODUCT_NAME")
    private String productName;

    @Column(name="PRODUCT_DECS")
    private String productDesc;

    @Column(name="STATUS")
    private String status;

    @Column(name="PRODUCT_TYPE")
    private String productType;

    @Column(name="PROFILE_ID")
    private FraudProfile fraudProfile;

    @Column(name="CREATEDATE")
    private String creationDate;

    @Column(name="LASTUPDATEDATE")
    private String lastUpdateDate;

    public FraudProduct()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getProductID() {
        return productID;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDesc() {
        return productDesc;
    }

    public void setProductDesc(String productDesc) {
        this.productDesc = productDesc;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public FraudProfile getFraudProfile() {
        return fraudProfile;
    }

    public void setFraudProfile(FraudProfile fraudProfile) {
        this.fraudProfile = fraudProfile;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public String getLastUpdateDate() {
        return lastUpdateDate;
    }

    public void setLastUpdateDate(String lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    @Override
    public String toString() {
        return productName;
    }
}
