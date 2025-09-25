package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "CMS_EMI_CUSTOMER")
public class CMSEMICustomer extends BaseEntity<Long> {
    @Id
    @Column(name = "ID")
    private Long id;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    @Column(name = "CUSTOMER_ID")
    private String customerId;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "FIRSTNAME")
    private String firstname;

    @Column(name = "MIDNAME")
    private String midName;

    @Column(name= "LASTNAME")
    private String lastName;

    @Column(name = "CNIC")
    private String cnic;

    @Column(name = "MOBILENUMBER")
    private String mobileNumber;

    @Column(name= "HOMENUMBER")
    private String homeNumber;

    @Column(name = "OFFFICENUMBER")
    private String officeNumber;

    @Column(name = "FATHERNAME")
    private String fatherName;

    @Column(name= "MOTHERNAME")
    private String motherName;

    @Column(name = "EMAILID")
    private String EmailId;

    @Column(name = "COMPANY")
    private String company;

    @Column(name = "CUSTOMERTYPE")
    private String CustomerType;

    @Column(name = "CITY")
    private String City;

    @Column(name = "COUNTRY")
    private String Country;

    @Column(name= "HOMEADDRESS")
    private String HomeAddress;

    @Column(name = "OFFICEADDRESS")
    private String OfficeAddress;

    @Column(name = "OCCUPATION")
    private String Occupation;

    @Column(name= "ACTIVATIONDATE")
    private Date ActivationDate;

    @Column(name = "LASTUPDATEDATE")
    private Date LastUpdateDate;

    @Column(name = "CREATEDATE")
    private Date CreateDate;

    @Column(name= "DATEOFBIRTH")
    private Date DateofBirth;

    @Column(name = "PROVINCE")
    private String Province;

    @Column(name = "GENDER")
    private String Gender;

    @Column(name= "CNICEXPIRY")
    private String cnicExpiry;

    @Column(name = "PLACEOFBIRTH")
    private String placeOfBirth;

    @Column(name = "BRANCHCODE")
    private String branchCode;

    @Column(name= "KYC_STATUS")
    private String kycStatus;

    @Column(name = "ALTERNATEEMAILID")
    private String alternateEmailId;

    @Column(name = "USER_ID")
    private String userId;

    @Column(name= "PASSPORT")
    private String passport;

    @Column(name = "DRIVING_LICENSE")
    private String drivingLicense;

    @Column(name = "RESIDENCE_ID")
    private String residenceId;

    @Column(name= "IDENTIFICATIONTYPE")
    private String identificationType;

    @Column(name = "POSTAL_CODE")
    private String postalCode;

    @Column(name = "CNICPICTUREFRONT")
    private String cnicPictureFront;

    @Column(name= "CUSTOMERPICTURE")
    private String customerPicture;

    @Column(name = "CNICPICTUREBACK")
    private String cnicPictureBack;

    @Column(name = "REGISTRATION_TYPE")
    private String registrationType;

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstName) {
        this.firstname = firstName;
    }

    public String getMidName() {
        return midName;
    }

    public void setMidName(String midName) {
        this.midName = midName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getHomeNumber() {
        return homeNumber;
    }

    public void setHomeNumber(String homeNumber) {
        this.homeNumber = homeNumber;
    }

    public String getOfficeNumber() {
        return officeNumber;
    }

    public void setOfficeNumber(String officeNumber) {
        this.officeNumber = officeNumber;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getEmailId() {
        return EmailId;
    }

    public void setEmailId(String emailId) {
        EmailId = emailId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getCustomerType() {
        return CustomerType;
    }

    public void setCustomerType(String customerType) {
        CustomerType = customerType;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public String getCountry() {
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    public String getHomeAddress() {
        return HomeAddress;
    }

    public void setHomeAddress(String homeAddress) {
        HomeAddress = homeAddress;
    }

    public String getOfficeAddress() {
        return OfficeAddress;
    }

    public void setOfficeAddress(String officeAddress) {
        OfficeAddress = officeAddress;
    }

    public String getOccupation() {
        return Occupation;
    }

    public void setOccupation(String occupation) {
        Occupation = occupation;
    }

    public Date getActivationDate() {
        return ActivationDate;
    }

    public void setActivationDate(Date activationDate) {
        ActivationDate = activationDate;
    }

    public Date getLastUpdateDate() {
        return LastUpdateDate;
    }

    public void setLastUpdateDate(Date lastUpdateDate) {
        LastUpdateDate = lastUpdateDate;
    }

    public Date getCreateDate() {
        return CreateDate;
    }

    public void setCreateDate(Date createDate) {
        CreateDate = createDate;
    }

    public Date getDateofBirth() {
        return DateofBirth;
    }

    public void setDateofBirth(Date dateofBirth) {
        DateofBirth = dateofBirth;
    }

    public String getProvince() {
        return Province;
    }

    public void setProvince(String province) {
        Province = province;
    }

    public String getGender() {
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    public String getCnicExpiry() {
        return cnicExpiry;
    }

    public void setCnicExpiry(String cnicExpiry) {
        this.cnicExpiry = cnicExpiry;
    }

    public String getPlaceOfBirth() {
        return placeOfBirth;
    }

    public void setPlaceOfBirth(String placeOfBirth) {
        this.placeOfBirth = placeOfBirth;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public String getKycStatus() {
        return kycStatus;
    }

    public void setKycStatus(String kycStatus) {
        this.kycStatus = kycStatus;
    }

    public String getAlternateEmailId() {
        return alternateEmailId;
    }

    public void setAlternateEmailId(String alternateEmailId) {
        this.alternateEmailId = alternateEmailId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassport() {
        return passport;
    }

    public void setPassport(String passport) {
        this.passport = passport;
    }

    public String getDrivingLicense() {
        return drivingLicense;
    }

    public void setDrivingLicense(String drivingLicense) {
        this.drivingLicense = drivingLicense;
    }

    public String getResidenceId() {
        return residenceId;
    }

    public void setResidenceId(String residenceId) {
        this.residenceId = residenceId;
    }

    public String getIdentificationType() {
        return identificationType;
    }

    public void setIdentificationType(String identificationType) {
        this.identificationType = identificationType;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCnicPictureFront() {
        return cnicPictureFront;
    }

    public void setCnicPictureFront(String cnicPictureFront) {
        this.cnicPictureFront = cnicPictureFront;
    }

    public String getCustomerPicture() {
        return customerPicture;
    }

    public void setCustomerPicture(String customerPicture) {
        this.customerPicture = customerPicture;
    }

    public String getCnicPictureBack() {
        return cnicPictureBack;
    }

    public void setCnicPictureBack(String cnicPictureBack) {
        this.cnicPictureBack = cnicPictureBack;
    }

    public String getRegistrationType() {
        return registrationType;
    }

    public void setRegistrationType(String registrationType) {
        this.registrationType = registrationType;
    }

    @Override
    public String toString() {
        return  firstname + " - " + lastName;
    }
}
