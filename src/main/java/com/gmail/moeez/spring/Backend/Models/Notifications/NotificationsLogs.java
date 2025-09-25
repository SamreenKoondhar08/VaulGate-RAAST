package com.gmail.moeez.spring.Backend.Models.Notifications;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Dawood on 3/31/2020.
 */
@Entity
@Table(name = "NOTIFICATION_LOG")
public class NotificationsLogs implements IEntity<Long> {

        @Id
        @Column(name="ID")
        private Long id;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "CUSTOMER")
        private MWCustomer customer;

        @Column(name = "CATEGORY")
        private String category;

        @Column(name="CUSTOMER_TYPE")
        private String customerType;

        @Column(name="NOTIFICATION_TITLE")
        private String notificationTitle;

        @Column(name="NOTIFICATION_BODY")
        private String notificationBody;

        @Column(name="FIELDS")
        private String fields;

        @Column(name="REASON")
        private String reason;

        @Column(name="SENT_DATE_TIME")
        private String sentDateTime;

        @Column(name="CREATION_DATE_TIME")
        private String creationDateTime;

        @Override
        public Long getId() {
            return id;
        }

        @Override
        public void setId(Long id) {
            this.id = id;
        }

        public MWCustomer getCustomer() {
            return customer;
        }

        public void setCustomer(MWCustomer customer) {
            this.customer = customer;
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

        public String getNotificationTitle() {
            return notificationTitle;
        }

        public void setNotificationTitle(String notificationTitle) {
            this.notificationTitle = notificationTitle;
        }

        public String getNotificationBody() {
            return notificationBody;
        }

        public void setNotificationBody(String notificationBody) {
            this.notificationBody = notificationBody;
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

        public String getSentDateTime() {
            return sentDateTime;
        }

        public void setSentDateTime(String sentDateTime) {
            this.sentDateTime = sentDateTime;
        }

        public String getCreationDateTime() {
            return creationDateTime;
        }

        public void setCreationDateTime(String creationDateTime) {
            this.creationDateTime = creationDateTime;
        }
}
