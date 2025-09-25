package com.gmail.moeez.spring.Backend.Models.Emails;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by Hritik on 13/06/2023.
 */

@Entity
@Table(name = "EMAIL_CONFIG")
public class EmailsConfig implements IEntity<Long> {

    @Id
    @GeneratedValue(generator = "EMAIL_CONFIG_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "EMAIL_CONFIG_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "EMAIL_CONFIG_ID_SEQ")
            })
    private Long id;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name="CUSTOMER_TYPE")
    private String customerType;

    @Column(name="ENG_SUBJECT")
    private String engSubject;

    @Column(name="ENG_MESSAGE")
    private String engMessage;

    @Column(name="FIELDS")
    private String fields;

    @Column(name="REASON")
    private String reason;

    @Column(name="FRA_SUBJECT")
    private String fraSubject;

    @Column(name="FRA_MESSAGE")
    private String fraMessage;

    @Column(name="DEST_ENG_MESSAGE")
    private String destEngMessage;

    @Column(name="DEST_FIELDS")
    private String destFields;

    @Column(name="DEST_FRA_MESSAGE")
    private String destFraMessage;

    @Column(name="SUBJECT_FIELDS")
    private String subjectFields;

    @Column(name="DEST_ENG_SUBJECT")
    private String destEngSubject;

    @Column(name="DEST_FRA_SUBJECT")
    private String destFraSubject;

    @Column(name="DEST_SUBJECT_FIELDS")
    private String destSubjectFields;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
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

    public String getEngSubject() {
        return engSubject;
    }

    public void setEngSubject(String engSubject) {
        this.engSubject = engSubject;
    }

    public String getEngMessage() {
        return engMessage;
    }

    public void setEngMessage(String engMessage) {
        this.engMessage = engMessage;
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

    public String getFraSubject() {
        return fraSubject;
    }

    public void setFraSubject(String fraSubject) {
        this.fraSubject = fraSubject;
    }

    public String getFraMessage() {
        return fraMessage;
    }

    public void setFraMessage(String fraMessage) {
        this.fraMessage = fraMessage;
    }

    public String getDestEngMessage() {
        return destEngMessage;
    }

    public void setDestEngMessage(String destEngMessage) {
        this.destEngMessage = destEngMessage;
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

    public String getSubjectFields() {
        return subjectFields;
    }

    public void setSubjectFields(String subjectFields) {
        this.subjectFields = subjectFields;
    }

    public String getDestEngSubject() {
        return destEngSubject;
    }

    public void setDestEngSubject(String destEngSubject) {
        this.destEngSubject = destEngSubject;
    }

    public String getDestFraSubject() {
        return destFraSubject;
    }

    public void setDestFraSubject(String destFraSubject) {
        this.destFraSubject = destFraSubject;
    }

    public String getDestSubjectFields() {
        return destSubjectFields;
    }

    public void setDestSubjectFields(String destSubjectFields) {
        this.destSubjectFields = destSubjectFields;
    }
}
