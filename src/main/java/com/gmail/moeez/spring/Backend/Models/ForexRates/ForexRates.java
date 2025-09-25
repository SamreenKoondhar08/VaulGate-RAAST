package com.gmail.moeez.spring.Backend.Models.ForexRates;

import com.gmail.moeez.spring.Backend.Models.contact.Country;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Dawood on 3/4/2020.
 */
@Entity
@DynamicUpdate
@Table(name = "FOREX_RATES")
    public class ForexRates implements IEntity<Long> {
        @Id
        @GeneratedValue(generator="FOREX_ID_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "FOREX_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FOREX_ID_SEQ")
                })

        @Column(name="ID")
        private Long id;

        @Column(name = "DESCRIPTION")
        private String description;

        @Column(name = "CURRECNY")
        private String currency;

        @Column(name="BUYING_RATE")
        private String buyingRate;

        @Column(name="SELLING_RATE")
        private String sellingRate;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "COUNTRY")
        @org.hibernate.annotations.ForeignKey(name = "mrm_merchant_state_fk")
        private Country country;

        @Override
        public Long getId() {
            return id;
        }

        @Override
        public void setId(Long id) {
            this.id = id;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getCurrency() {
            return currency;
        }

        public void setCurrency(String currency) {
            this.currency = currency;
        }

        public String getBuyingRate() {
            return buyingRate;
        }

        public void setBuyingRate(String buyingRate) {
            this.buyingRate = buyingRate;
        }

        public String getSellingRate() {
            return sellingRate;
        }

        public void setSellingRate(String sellingRate) {
            this.sellingRate = sellingRate;
        }

        public Country getCountry() {
        return country;
    }

        public void setCountry(Country country) {
        this.country = country;
    }

}
