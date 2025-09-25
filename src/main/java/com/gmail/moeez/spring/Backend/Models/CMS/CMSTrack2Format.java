package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by HP on 8/1/2017.
 */
@Entity
@Table(name = "CMS_TRACK2FORMAT")
//@PrimaryKeyJoinColumn(name = "TRACK_ID")
public class CMSTrack2Format implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_TRACK2FORMAT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_TRACK2FORMAT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_TRACK2FORMAT_ID_SEQ")
            })
    @Column(name="TRACK_ID")
    private Long id;

    @Column(name="START_SENTINAL")
    private String startSentinal;

    @Column(name="FORMAT_CODE")
    private String formatCode;

    @Column(name="PAN_REQ")
    private Boolean PANRequired;

    @Column(name="IMD_REQ")
    private Boolean IMDRequired;

    @Column(name="BRANCH_CODE_REQ")
    private Boolean branchCodeRequired;

    @Column(name="ACCOUNT_NO_REQ")
    private Boolean accountNumberRequired;

    @Column(name="CARD_NO_REQ")
    private Boolean cardNumberRequired;

    @Column(name="COUNTRY_CODE_REQ")
    private Boolean countryCodeRequired;

    @Column(name="COUNTRY_CODE")
    private String countryCode;

    @Column(name="SERVICE_CODE_REQ")
    private Boolean serviceCodeRequired;

    @Column(name="SERVICE_CODE")
    private String serviceCode;

    @Column(name="CARD_NAME_REQ")
    private Boolean cardNameRrequired;

    @Column(name="EXPIRY_DATE_REQ")
    private Boolean expiryDateRequired;

    @Column(name="END_SENTINAL")
    private String endSentinal;

    @Column(name="PVV_REQ")
    private Boolean PVVRequired;

    @Column(name="PVV")
    private String PVV;

    @Column(name="CVV_REQ")
    private Boolean CVVReqruied;

    @Column(name="CVV")
    private String CVV;

    @Column(name="CVV1_REQ")
    private Boolean CVV1Required;

    @Column(name="CVV1")
    private String CVV1;

    @Column(name="FIELD_NAME")
    private String fieldName;

    @Column(name="FIELD_DESCRIPTION")
    private String fieldDescription;

    @Column(name="DISC_DATA")
    private String discData;

    public CMSTrack2Format()
    {}


    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long trackID) {
        this.id = trackID;
    }

    public String getStartSentinal() {
        return startSentinal;
    }

    public void setStartSentinal(String startSentinal) {
        this.startSentinal = startSentinal;
    }

    public String getFormatCode() {
        return formatCode;
    }

    public void setFormatCode(String formatCode) {
        this.formatCode = formatCode;
    }

    public Boolean isPANRequired() {
        return PANRequired;
    }

    public void setPANRequired(Boolean PANRequired) {
        this.PANRequired = PANRequired;
    }

    public Boolean isIMDRequired() {
        return IMDRequired;
    }

    public void setIMDRequired(Boolean IMDRequired) {
        this.IMDRequired = IMDRequired;
    }

    public Boolean isBranchCodeRequired() {
        return branchCodeRequired;
    }

    public void setBranchCodeRequired(Boolean branchCodeRequired) {
        this.branchCodeRequired = branchCodeRequired;
    }

    public Boolean isAccountNumberRequired() {
        return accountNumberRequired;
    }

    public void setAccountNumberRequired(Boolean accountNumberRequired) {
        this.accountNumberRequired = accountNumberRequired;
    }

    public Boolean isCardNumberRequired() {
        return cardNumberRequired;
    }

    public void setCardNumberRequired(Boolean cardNumberRequired) {
        this.cardNumberRequired = cardNumberRequired;
    }

    public Boolean isCountryCodeRequired() {
        return countryCodeRequired;
    }

    public void setCountryCodeRequired(Boolean countryCodeRequired) {
        this.countryCodeRequired = countryCodeRequired;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public Boolean isServiceCodeRequired() {
        return serviceCodeRequired;
    }

    public void setServiceCodeRequired(Boolean serviceCodeRequired) {
        this.serviceCodeRequired = serviceCodeRequired;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }

    public Boolean isCardNameRrequired() {
        return cardNameRrequired;
    }

    public void setCardNameRrequired(Boolean cardNameRrequired) {
        this.cardNameRrequired = cardNameRrequired;
    }

    public Boolean isExpiryDateRequired() {
        return expiryDateRequired;
    }

    public void setExpiryDateRequired(Boolean expiryDateRequired) {
        this.expiryDateRequired = expiryDateRequired;
    }

    public String getEndSentinal() {
        return endSentinal;
    }

    public void setEndSentinal(String endSentinal) {
        this.endSentinal = endSentinal;
    }

    public Boolean isPVVRequired() {
        return PVVRequired;
    }

    public void setPVVRequired(Boolean PVVRequired) {
        this.PVVRequired = PVVRequired;
    }

    public String getPVV() {
        return PVV;
    }

    public void setPVV(String PVV) {
        this.PVV = PVV;
    }

    public Boolean isCVVReqruied() {
        return CVVReqruied;
    }

    public void setCVVReqruied(Boolean CVVReqruied) {
        this.CVVReqruied = CVVReqruied;
    }

    public String getCVV() {
        return CVV;
    }

    public void setCVV(String CVV) {
        this.CVV = CVV;
    }

    public Boolean isCVV1Required() {
        return CVV1Required;
    }

    public void setCVV1Required(Boolean CVV1Required) {
        this.CVV1Required = CVV1Required;
    }

    public String getCVV1() {
        return CVV1;
    }

    public void setCVV1(String CVV1) {
        this.CVV1 = CVV1;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldDescription() {
        return fieldDescription;
    }

    public void setFieldDescription(String fieldDescription) {
        this.fieldDescription = fieldDescription;
    }

    public String getDiscData() {
        return discData;
    }

    public void setDiscData(String discData) {
        this.discData = discData;
    }
}
