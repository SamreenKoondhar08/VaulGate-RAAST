package com.gmail.moeez.spring.Backend.Models.SMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Dawood on 4/2/2020.
 */
@Entity
@DynamicUpdate
@Table(name = "SMS_CONFIG")
public class SMSConfig implements IEntity<Long> {
        @Id
        @GeneratedValue(generator="SMS_CONFIG_ID_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "SMS_CONFIG_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "SMS_CONFIG_ID_SEQ")
            })
        private Long id;

        @Column(name = "CATEGORY")
        private String category;

        @Column(name="CUSTOMER_TYPE")
        private String customerType;

        @Column(name="ENG_MESSAGE")
        private String engMessage;

        @Column(name="FIELDS")
        private String fields;

        @Column(name="REASON")
        private String reason;

        @Column(name="FRA_MESSAGE")
        private String fraMessage;

        @Column(name="DEST_ENG_MESSAGE")
        private String destEngMesage;

        @Column(name = "DEST_FIELDS")
        private String destFields;

        @Column(name="DEST_FRA_MESSAGE")
        private String destFraMessage;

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

        public String getEngMessage() {
            return engMessage;
        }

        public void setEngMessage(String engMessage) {
            this.engMessage = engMessage;
        }

        public String getFraMessage() {
            return fraMessage;
        }

        public void setFraMessage(String fraMessage) {
            this.fraMessage = fraMessage;
        }

        public String getDestEngMesage() {
            return destEngMesage;
        }

        public void setDestEngMesage(String destEngMesage) {
            this.destEngMesage = destEngMesage;
        }

        public String getDestFields() {
            return destFields;
        }

        public void setDestFields(String destFields) {
            this.destFields = destFields;
        }

        public String getDestFraMessage() {
            return destFraMessage;
        }

        public void setDestFraMessage(String destFraMessage) {
            this.destFraMessage = destFraMessage;
        }
}
