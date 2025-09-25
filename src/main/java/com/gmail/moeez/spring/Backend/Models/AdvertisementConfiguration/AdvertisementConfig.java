package com.gmail.moeez.spring.Backend.Models.AdvertisementConfiguration;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Dawood on 4/2/2020.
 */
@Entity
@DynamicUpdate
@Table(name = "ADVERTISEMENT_CONFIG")
public class AdvertisementConfig implements IEntity<Long> {
    @Id
    @GeneratedValue(generator = "ADV_CONFIG_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "ADV_CONFIG_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "ADV_CONFIG_ID_SEQ")
            })
    private Long id;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name="CUSTOMER_TYPE")
    private String customerType;

    @Column(name="AGE")
    private String age;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PRODUCT", referencedColumnName = "PRODUCT_ID")
    private CMSProduct product;

    @Column(name="ADV_TYPE")
    private String advertisementType;

    @Column(name="ADVERTISEMENT1")
    private String advertisementFirstImage;

    @Column(name="ADVERTISEMENT2")
    private String advertisementSecondImage;

    @Column(name="ADVERTISEMENT3")
    private String advertisementThirdImage;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public CMSProduct getProduct() {
        return product;
    }

    public void setProduct(CMSProduct product) {
        this.product = product;
    }

    public String getAdvertisementType() {
        return advertisementType;
    }

    public void setAdvertisementType(String advertisementType) {
        this.advertisementType = advertisementType;
    }

    public String getAdvertisementFirstImage() {
        return advertisementFirstImage;
    }

    public void setAdvertisementFirstImage(String advertisementFirstImage) {
        this.advertisementFirstImage = advertisementFirstImage;
    }

    public String getAdvertisementSecondImage() {
        return advertisementSecondImage;
    }

    public void setAdvertisementSecondImage(String advertisementSecondImage) {
        this.advertisementSecondImage = advertisementSecondImage;
    }

    public String getAdvertisementThirdImage() {
        return advertisementThirdImage;
    }

    public void setAdvertisementThirdImage(String advertisementThirdImage) {
        this.advertisementThirdImage = advertisementThirdImage;
    }
}
