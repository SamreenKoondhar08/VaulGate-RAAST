package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@DynamicUpdate
@Table(name = "MW_CUSTOMER")
public class MWCustomer implements IEntity<Long> {

    @Id
    @GeneratedValue(generator="CMS_CUSTOMER_ID_SEQ-gen")
    @GenericGenerator(name = "CMS_CUSTOMER_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CUSTOMER_ID_SEQ")
            })
    private Long id;

    @Column(name = "USER_NAME")
    private String username;

    /**
     * Deliberately commenting password
     */
//    @Column(name = "PASSWORD")
//    private String password;

    @Column(name = "IDENTIFICATION_TYPE")
    private String identificationType;

//    @Column(name = "KYC_STATUS")
//    private String KYCStatus;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "KYC_STATUS")
    private CMSKycStatus KYCStatus;

//    @Column(name = "CUSTOMER_ID")
//    private String customerId;


    @Column(name = "STATUS")
    private String Status;

    @Column(name = "FIRSTNAME")
    private String firstname;

    @Column(name = "MIDDLENAME")
    private String midname;

    @Column(name = "LASTNAME")
    private String lastname;

    @Column(name = "OCCUPATION")
    private String occupation;

    @Column(name = "CNIC")
    private String cnic;

    @Column(name = "MOBILE_NUMBER")
    private String MobileNumber;

    @Column(name = "EMAIL_ADDRESS")
    private String EmailAddress;

    @Column(name = "DATEOFBIRTH")
    private String DateofBirth;

    @Column(name = "GENDER")
    private String Gender;

    @Column(name = "FIRST_LOGIN")
    private String firstLogin;

    @Column(name = "IS_MIGRATED_ACTIVE", insertable = false, updatable = false)
    private String isMigrateActive;

    @Column(name = "IS_MIGRATED")
    private String isMigrated;

    @Column(name = "HAS_WALLET")
    private String hasWallet;

//    @OneToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "PICTURES")
//    private MWCustomerPictures pictures;

    @Column(name = "NOTIF_LANGUAGE")
    private String notificationLanguage;

    @Column(name = "RESET_CREDENTIALS")
    private String resetCredentials;

    @Column(name = "LANGUAGE")
    private String language;

    @Column(name = "UNREAD_NOTIF_MESSAGES")
    private String unreadNotificationMessages;

    @Column(name = "MIGRATED_PIN")
    private String migratedPIN;

    @Column(name = "IS_MIGRATED_ACTIVE")
    private String isMigratedActive;

    @Column(name = "FIRST_LOGIN_LONGITUDE")
    private String firstLoginLongitude;

    @Column(name = "FIRST_LOGIN_LATITUDE")
    private String firstLoginLatitude;

    @Column(name = "LAST_LOGIN_LONGITUDE")
    private String lastLoginLongitude;

    @Column(name = "LAST_LOGIN_LATITUDE")
    private String lastLoginLatitude;

    @Column(name = "REM_LOGIN_ATTEMPTS")
    private String remainingLoginAttempts;



    @Column(name = "DEVICE_BIND_ENABLED")
    private Boolean deviceBindEnabled;

    ///////////////// Babar Added on 14/09/2022 ////////////////////

    @Column(name = "REASON")
    private String reason;

    @Column(name = "CUSTOMER_ID")
    private String customer_id;

    ///////////////// Babar Added on 14/09/2022 ////////////////////


    ///////////////////////////////////////////////////////////////////////////////////////////

//    @Column(name = "CDF_ACCT_ID")
//    private String cdfAccountID;
//
//    @Column(name = "USD_ACCT_ID")
//    private String usdAccountID;
//
//    @Column(name = "USER_ID")
//    private String userId;
//
//    @Column(name = "PRODUCT")
//    private String product;
//
//    @Column(name = "FIREBASETOKEN")
//    private String firebaseToken;
//
//    @Column(name = "PRODUCT_TYPE")
//    private String productType;
//
//    @Column(name = "PERMISSIONS")
//    private String permissions;

    //////////////////////////////////////////////////////////////////////////////////////////

//    @Formula(value="(SELECT count(mw.id) FROM mw_cust_devc_sess_log mw WHERE mw.IS_EXPIRED = 0 and mw.CUSTOMER=id)")
//    @Basic(fetch = FetchType.EAGER)
//    private Integer isloginExp;

    @Transient
    private Boolean isLoggedIn;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setDeviceBindEnabled(Boolean deviceBindEnabled) {
        this.deviceBindEnabled = deviceBindEnabled;
    }

    public Boolean getDeviceBindEnabled() {
        return deviceBindEnabled;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getIdentificationType() {
        return identificationType;
    }

    public void setIdentificationType(String identificationType) {
        this.identificationType = identificationType;
    }

    public CMSKycStatus getKYCStatus() {
        return KYCStatus;
    }

    public void setKYCStatus(CMSKycStatus KYCStatus) {
        this.KYCStatus = KYCStatus;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }

    public String getMobileNumber() {
        return MobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        MobileNumber = mobileNumber;
    }

    public String getEmailAddress() {
        return EmailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        EmailAddress = emailAddress;
    }

    public String getDateofBirth() {
        return DateofBirth;
    }

    public void setDateofBirth(String dateofBirth) {
        DateofBirth = dateofBirth;
    }

    public String getGender() {
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    public String getFirstLogin() {
        return firstLogin;
    }

    public void setFirstLogin(String firstLogin) {
        this.firstLogin = firstLogin;
    }

    public String getHasWallet() {
        return hasWallet;
    }

    public void setHasWallet(String hasWallet) {
        this.hasWallet = hasWallet;
    }

//    public MWCustomerPictures getPictures() {
//        return pictures;
//    }
//
//    public void setPictures(MWCustomerPictures pictures) {
//        this.pictures = pictures;
//    }

    public String getNotificationLanguage() {
        return notificationLanguage;
    }

    public void setNotificationLanguage(String notificationLanguage) {
        this.notificationLanguage = notificationLanguage;
    }

    public String getResetCredentials() {
        return resetCredentials;
    }

    public void setResetCredentials(String resetCredentials) {
        this.resetCredentials = resetCredentials;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getUnreadNotificationMessages() {
        return unreadNotificationMessages;
    }

    public void setUnreadNotificationMessages(String unreadNotificationMessages) {
        this.unreadNotificationMessages = unreadNotificationMessages;
    }

    public String getMigratedPIN() {
        return migratedPIN;
    }

    public void setMigratedPIN(String migratedPIN) {
        this.migratedPIN = migratedPIN;
    }

    public String getIsMigratedActive() {
        return isMigratedActive;
    }

    public void setIsMigratedActive(String isMigratedActive) {
        this.isMigratedActive = isMigratedActive;
    }

    public String getFirstLoginLongitude() {
        return firstLoginLongitude;
    }

    public void setFirstLoginLongitude(String firstLoginLongitude) {
        this.firstLoginLongitude = firstLoginLongitude;
    }

    public String getFirstLoginLatitude() {
        return firstLoginLatitude;
    }

    public void setFirstLoginLatitude(String firstLoginLatitude) {
        this.firstLoginLatitude = firstLoginLatitude;
    }

    public String getLastLoginLongitude() {
        return lastLoginLongitude;
    }

    public void setLastLoginLongitude(String lastLoginLongitude) {
        this.lastLoginLongitude = lastLoginLongitude;
    }

    public String getLastLoginLatitude() {
        return lastLoginLatitude;
    }

    public void setLastLoginLatitude(String lastLoginLatitude) {
        this.lastLoginLatitude = lastLoginLatitude;
    }


    public Boolean getLoggedIn() {
        return isLoggedIn;
    }

    public void setLoggedIn(Boolean loggedIn) {
        isLoggedIn = loggedIn;
    }

//    public Integer getIsloginExp() {
//        return isloginExp;
//    }
//
//    public void setIsloginExp(Integer isloginExp) {
//        this.isloginExp = isloginExp;
//    }


//    public String getCustomerId() {
//        return customerId;
//    }
//
//    public void setCustomerId(String customerId) {
//        this.customerId = customerId;
//    }

    public String getMidname() {
        return midname;
    }

    public void setMidname(String midname) {
        this.midname = midname;
    }


    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getIsMigrateActive() {
        return isMigrateActive;
    }

    public void setIsMigrateActive(String isMigrateActive) {
        this.isMigrateActive = isMigrateActive;
    }

    public String getIsMigrated() {
        return isMigrated;
    }

    public void setIsMigrated(String isMigrated) {
        this.isMigrated = isMigrated;
    }
	
	public String getRemainingLoginAttempts() {
        return remainingLoginAttempts;
    }

    public void setRemainingLoginAttempts(String remainingLoginAttempts) {
        this.remainingLoginAttempts = remainingLoginAttempts;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
    }

    @Override
    public String toString() {
        return username ;
    }
}
