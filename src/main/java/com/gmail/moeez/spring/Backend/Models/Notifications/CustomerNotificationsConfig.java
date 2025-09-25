package com.gmail.moeez.spring.Backend.Models.Notifications;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by Dawood on 4/2/2020.
 */
@Entity
//@Table(name = "CUST_NOTIFICATION_CONFIG")
@Table(name = "NOTIFICATION_CONFIG")
public class CustomerNotificationsConfig implements IEntity<Long> {
        @Id
        @GeneratedValue(generator="CUST_NOTIF_CONFIG_ID_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "CUST_NOTIF_CONFIG_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CUST_NOTIF_CONFIG_ID_SEQ")
                })
        private Long id;

        @Column(name = "CATEGORY")
        private String category;

        @Column(name="CUSTOMER_TYPE")
        private String customerType;

        @Column(name="ENG_TITLE")
        private String engTitle;

        @Column(name="ENG_BODY")
        private String engBody;

        @Column(name="FIELDS")
        private String fields;

        @Column(name="REASON")
        private String reason;

        @Column(name="FRA_TITLE")
        private String fraTitle;

        @Column(name="FRA_BODY")
        private String fraBody;

        @Column(name="DEST_ENG_BODY")
        private String destEngBody;

        @Column(name="DEST_ENG_TITLE")
        private String destEngTitle;

        @Column(name="DEST_FIELDS")
        private String destFields;

        @Column(name="DEST_FRA_BODY")
        private String destFraBody;

        @Column(name="DEST_FRA_TITLE")
        private String destFraTitle;

        @Override
        public Long getId() {
            return id;
        }

        @Override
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

        public String getFields() {
            return fields;
        }

        public void setFields(String fields) {
            this.fields = fields;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getEngTitle() {
            return engTitle;
        }

        public void setEngTitle(String engTitle) {
            this.engTitle = engTitle;
        }

        public String getEngBody() {
            return engBody;
        }

        public void setEngBody(String engBody) {
            this.engBody = engBody;
        }

        public String getFraTitle() {
            return fraTitle;
        }

        public void setFraTitle(String fraTitle) {
            this.fraTitle = fraTitle;
        }

        public String getFraBody() {
            return fraBody;
        }

        public void setFraBody(String fraBody) {
            this.fraBody = fraBody;
        }

        public String getDestEngBody() {
            return destEngBody;
        }

        public void setDestEngBody(String destEngBody) {
            this.destEngBody = destEngBody;
        }

        public String getDestEngTitle() {
            return destEngTitle;
        }

        public void setDestEngTitle(String destEngTitle) {
            this.destEngTitle = destEngTitle;
        }

        public String getDestFields() {
            return destFields;
        }

        public void setDestFields(String destFields) {
            this.destFields = destFields;
        }

        public String getDestFraBody() {
            return destFraBody;
        }

        public void setDestFraBody(String destFraBody) {
            this.destFraBody = destFraBody;
        }

        public String getDestFraTitle() {
            return destFraTitle;
        }

        public void setDestFraTitle(String destFraTitle) {
            this.destFraTitle = destFraTitle;
        }
}
