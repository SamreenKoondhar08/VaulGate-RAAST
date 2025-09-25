package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@DynamicUpdate
@Table(name = "MW_CUSTOMER")
public class MWCustomerSearchEntity implements IEntity<Long> {

    @Id
    @GeneratedValue(generator="CMS_CUSTOMER_ID_SEQ-gen")
    @GenericGenerator(name = "CMS_CUSTOMER_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CUSTOMER_ID_SEQ")
            })
    private Long id;


    @Column(name = "IDENTIFICATION_TYPE")
    private String identificationType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "KYC_STATUS")
    private CMSKycStatus KYCStatus;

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

    @Column(name = "DATEOFBIRTH")
    private String DateofBirth;

    @Column(name = "GENDER")
    private String Gender;

    @Column(name = "FIRST_LOGIN")
    private String firstLogin;

//    @Column(name = "IS_MIGRATED_ACTIVE", insertable = false, updatable = false)
//    private String isMigrateActive;

    @Column(name = "IS_MIGRATED")
    private String isMigrated;

    @Column(name = "IS_MIGRATED_ACTIVE")
    private String isMigratedActive;

    @Column(name = "migrate_balance_enabled")
    private String migrateBalanceEnabled;

    @Column(name = "HAS_WALLET")
    private String hasWallet;

    ///////////////////////////Babar Added on 10/9/2022 /////////////////////////////



    @Column(name = "USER_NAME")
    private String username;

    @Column(name = "CUSTOMER_ID")
    private String customer_id;
	
	@Column(name = "DEVICE_BIND_ENABLED")
    private String deviceBindEnabled;

    ///////////////////////////Babar Added on 10/9/2022 /////////////////////////////



    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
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

    public String getMidname() {
        return midname;
    }

    public void setMidname(String midname) {
        this.midname = midname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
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

    public String getIsMigrated() {
        return isMigrated;
    }

    public void setIsMigrated(String isMigrated) {
        this.isMigrated = isMigrated;
    }

    public String getIsMigratedActive() {
        return isMigratedActive;
    }

    public void setIsMigratedActive(String isMigratedActive) {
        this.isMigratedActive = isMigratedActive;
    }

    public String getMigrateBalanceEnabled() {
        return migrateBalanceEnabled;
    }

    public void setMigrateBalanceEnabled(String migrateBalanceEnabled) {
        this.migrateBalanceEnabled = migrateBalanceEnabled;
    }

    public String getHasWallet() {
        return hasWallet;
    }

    public void setHasWallet(String hasWallet) {
        this.hasWallet = hasWallet;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
    }

    public void setDeviceBindEnabled(String deviceBindEnabled) {
        this.deviceBindEnabled = deviceBindEnabled;
    }

    public String getDeviceBindEnabled() {
        return deviceBindEnabled;
    }

    @Override
    public String toString() {
        return "MWCustomerSearchEntity{" +
                "firstname='" + firstname + '\'' +
                ", MobileNumber='" + MobileNumber + '\'' +
                '}';
    }
}
