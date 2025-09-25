package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by HP on 1/18/2018.
 */
// Author: Asim Shahzad, Date: 20th Dec 2017, Desc: Added this class for enabling the PAN range for card number generation
@Entity
@Table(name = "CMS_CARDPRODUCTION")
//@PrimaryKeyJoinColumn(name = "ID")
public class CMSCardProduction extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_CARD_PRODUCTION_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_CARD_PRODUCTION_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CARD_PRODUCTION_SEQ")
            })
    private Long id;

    @Column(name="CARDNUMBER_EXPIRY")
    private String cardNumberExpiry;

    @Column(name="PRODUCTION_STAGE")
    private String productionStage;

    @Column(name="IS_EXPORTED")
    private boolean isExported;

    public CMSCardProduction()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        id = id;
    }

    public String getCardNumberExpiry() {
        return cardNumberExpiry;
    }

    public void setCardNumberExpiry(String cardNumberExpiry) {
        this.cardNumberExpiry = cardNumberExpiry;
    }

    public String getProductionStage() {
        return productionStage;
    }

    public void setProductionStage(String productionStage) {
        this.productionStage = productionStage;
    }

    public boolean isExported() {
        return isExported;
    }

    public void setExported(boolean exported) {
        isExported = exported;
    }
}
