package com.gmail.moeez.spring.Backend.Models.Notifications;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by Dawood on 4/1/2020.
 */
@Entity
//@Table(name = "NOTIFICATION_CONFIG")
@Table(name = "NOTIFICATION_SETTING")
public class NotificationsConfig implements IEntity<Long> {
        @Id
        @GeneratedValue(generator="NOTIFICATION_CONFIG_ID_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "NOTIFICATION_CONFIG_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "NOTIFICATION_CONFIG_ID_SEQ")
                })
        private Long id;

        @Column(name="CUSTOMER_TYPE")
        private String customerType;

        @Column(name="NOTIFICATION_COUNT")
        private String notificationCount;

        @Column(name="CATEGORY")
        private String category;

        @Column(name="PATTERN_TO_REPLACE")
        private String patternToReplace;

        @Column(name="PATTERN_REPLACED_BY")
        private String patternReplacedBy;

        @Override
        public Long getId() {
            return id;
        }

        @Override
        public void setId(Long id) {
            this.id = id;
        }

        public String getCustomerType() {
            return customerType;
        }

        public void setCustomerType(String customerType) {
            this.customerType = customerType;
        }

        public String getNotificationCount() {
            return notificationCount;
        }

        public void setNotificationCount(String notificationCount) {
            this.notificationCount = notificationCount;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getPatternToReplace() {
            return patternToReplace;
        }

        public void setPatternToReplace(String patternToReplace) {
            this.patternToReplace = patternToReplace;
        }

        public String getPatternReplacedBy() {
            return patternReplacedBy;
        }

        public void setPatternReplacedBy(String patternReplacedBy) {
            this.patternReplacedBy = patternReplacedBy;
        }
}
