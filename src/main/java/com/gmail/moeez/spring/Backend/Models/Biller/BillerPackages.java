package com.gmail.moeez.spring.Backend.Models.Biller;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Dawood on 3/19/2020.
 */
@Entity
@DynamicUpdate
@Table(name = "BILLER_PACKAGES")
public class BillerPackages implements IEntity<Long> {
        @javax.persistence.Id
        @GeneratedValue(generator="BILLER_PACKAGES_ID_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "BILLER_PACKAGES_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "BILLER_PACKAGES_ID_SEQ")
                })
        private Long Id;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "BILLER", referencedColumnName = "ID")
        private BillerConfiguration biller;

        @Column(name = "PACKAGE_ID")
        private String packageID;

        @Column(name = "PACKAGE_NAME")
        private String packageName;

        @Column(name = "DURATION")
        private String duration;

        @Column(name = "DURATION_TYPE")
        private String durationType;

        @Column(name = "AMOUNT")
        private String amount;

        @Column(name = "CURRENCY")
        private String currency;

        @Column(name = "STATUS")
        private String status;

        public BillerPackages()
        {}

        @Override
        public Long getId() {
            return Id;
        }

        @Override
        public void setId(Long Id) {
            Id = Id;
        }

        public BillerConfiguration getBiller() {
            return biller;
        }

        public void setBiller(BillerConfiguration biller) {
            this.biller = biller;
        }

        public String getPackageID() {
            return packageID;
        }

        public void setPackageID(String packageID) {
            this.packageID = packageID;
        }

        public String getPackageName() {
            return packageName;
        }

        public void setPackageName(String packageName) {
            this.packageName = packageName;
        }

        public String getDuration() {
            return duration;
        }

        public void setDuration(String duration) {
            this.duration = duration;
        }

        public String getDurationType() {
            return durationType;
        }

        public void setDurationType(String durationType) {
            this.durationType = durationType;
        }

        public String getAmount() {
            return amount;
        }

        public void setAmount(String amount) {
            this.amount = amount;
        }

        public String getCurrency() {
            return currency;
        }

        public void setCurrency(String currency) {
            this.currency = currency;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
