package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.*;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Created by Raza on 24-Apr-17.
 */
@Entity
@DynamicUpdate
@Table(name = "cms_customer")
public class CMSCustomer extends BaseEntity<Long> { //Raza This Class should be ReadOnly, Not removing public Setter as this class is also used by UI

    @Id
    @GeneratedValue(generator="CMS_CUSTOMER_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_CUSTOMER_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CUSTOMER_ID_SEQ")
            })
    private Long id;

    @Column(name = "CUSTOMER_ID")
    private String CustomerId;

    @Column(name = "REGISTRATION_TYPE")
    private String registrationType;

    //New Fields///////////////////////////
    @Column(name = "IDENTIFICATIONTYPE")
    private String identificationType;

    @Column(name = "CNICPICTUREFRONT")
    private String cnicPictureFront;

    @Column(name = "CNICPICTUREBACK")
    private String cnicPictureBack;

    @Column(name = "CUSTOMERPICTURE")
    private String customerPicture;

    @Column(name = "KYC_STATUS")
    private String KYCStatus;
    //////////////////////////////////////

    @Column(name = "STATUS")
    private String Status;

    @Column(name = "FIRSTNAME")
    private String firstname;

    @Column(name = "MIDNAME")
    private String midname;

    @Column(name = "LASTNAME")
    private String lastname;

    @Column(name = "CNIC")
    private String cnic;

    @Column(name = "MOBILENUMBER")
    private String MobileNumber;

    @Column(name = "HOMENUMBER")
    private String HomeNumber;

    @Column(name = "OFFFICENUMBER")
    private String OfficeNumber;

    @Column(name = "FATHERNAME")
    private String FatherName;

    @Column(name = "MOTHERNAME")
    private String MotherName;

    @Column(name = "EMAILID")
    private String EmailId;

    @Column(name = "ALTERNATEEMAILID")
    private String AlternateEmailId;

    @Column(name = "COMPANY")
    private String company;

    @Column(name = "CUSTOMERTYPE")
    private String customerType;

    @Column(name = "CITY")
    private String City;

    @Column(name = "COUNTRY")
    private String Country;

    @Column(name = "HOMEADDRESS")
    private String HomeAddress;

    @Column(name = "OFFICEADDRESS")
    private String OfficeAddress;

    @Column(name = "OCCUPATION")
    private String Occupation;

    @Column(name = "ACTIVATIONDATE")
    private String ActivationDate;

//    @Column(name = "LASTUPDATEDATE")
//    private String LastUpdateDate;

    @Column(name = "LASTUPDATEDATE")
    private Date LastUpdateDate;

//    @Column(name = "CREATEDATE")
//    private String createDate;
//    @Column(name = "CREATEDATE")
//    private LocalDateTime createDate;

//    @Temporal(TemporalType.TIMESTAMP)

    @Column(name = "CREATEDATE", columnDefinition = "TIMESTAMP")
    private LocalDateTime createDate;

    @Column(name = "BRANCHCODE")
    private String BranchCode;

    @Column(name = "DATEOFBIRTH")
    private String DateofBirth;

    @Column(name = "PROVINCE")
    private String Province;

    @Column(name = "GENDER")
    private String Gender;

//    @Column(name = "POSTAL_CODE")
//    private String postalCode;

    @Column(name = "INCOME")
    private String income;

    @OneToMany(
            fetch = FetchType.LAZY
    )
    @JoinTable(
            name = "CMS_CUSTPROD",
            joinColumns = {            @JoinColumn(
                    name = "CUSTOMER_ID"
            )},
            inverseJoinColumns = {            @JoinColumn(
                    name = "PRODUCT_ID"
            )}
    )
    @ForeignKey(
            name = "customer_products_fk"
    )
    private List<CMSProduct> list_CustProducts;

    @Transient
    private String maskCNIC;

    @Transient
    private String maskMobileNumber;

    public String getCustomerId() {
        return CustomerId;
    }

    public void setCustomerId(String customerId) {
        CustomerId = customerId;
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

    public String getHomeNumber() {
        return HomeNumber;
    }

    public void setHomeNumber(String homeNumber) {
        HomeNumber = homeNumber;
    }

    public String getOfficeNumber() {
        return OfficeNumber;
    }

    public void setOfficeNumber(String officeNumber) {
        OfficeNumber = officeNumber;
    }

    public String getFatherName() {
        return FatherName;
    }

    public void setFatherName(String fatherName) {
        FatherName = fatherName;
    }

    public String getMotherName() {
        return MotherName;
    }

    public void setMotherName(String motherName) {
        MotherName = motherName;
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
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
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

    public String getActivationDate() {
        return ActivationDate;
    }

    public void setActivationDate(String activationDate) {
        ActivationDate = activationDate;
    }

//    public String getLastUpdateDate() {
//        return LastUpdateDate;
//    }
//
//    public void setLastUpdateDate(String lastUpdateDate) {
//        LastUpdateDate = lastUpdateDate;
//    }


    public Date getLastUpdateDate() {
        return LastUpdateDate;
    }

    public void setLastUpdateDate(Date lastUpdateDate) {
        LastUpdateDate = lastUpdateDate;
    }

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }

    public String getBranchCode() {
        return BranchCode;
    }

    public void setBranchCode(String branchCode) {
        BranchCode = branchCode;
    }

    public String getDateofBirth() {
        return DateofBirth;
    }

    public void setDateofBirth(String dateofBirth) {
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

    public String getIncome() {
        return income;
    }

    public void setIncome(String income) {
        this.income = income;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<CMSProduct> getList_CustProducts() {
        return list_CustProducts;
    }

    public void setList_CustProducts(List<CMSProduct> list_CustProducts) {
        this.list_CustProducts = list_CustProducts;
    }

    public void addProductChannel(CMSProduct customerProducts) {
        if(this.list_CustProducts == null) {
            this.list_CustProducts = new ArrayList(1);
        }

        this.list_CustProducts.add(customerProducts);
    }

    public String getMaskCNIC() {
        return maskCNIC;
    }

    public void setMaskCNIC(String maskCNIC) {
        this.maskCNIC = maskCNIC;
    }

    public String getMaskMobileNumber() {
        return maskMobileNumber;
    }

    public void setMaskMobileNumber(String maskMobileNumber) {
        this.maskMobileNumber = maskMobileNumber;
    }

//    public String getPostalCode() {
//        return postalCode;
//    }
//
//    public void setPostalCode(String postalCode) {
//        this.postalCode = postalCode;
//    }

    public String getIdentificationType() {
        return identificationType;
    }

    public void setIdentificationType(String identificationType) {
        this.identificationType = identificationType;
    }

    public String getCnicPictureFront() {
        return cnicPictureFront;
    }

    public void setCnicPictureFront(String cnicPictureFront) {
        this.cnicPictureFront = cnicPictureFront;
    }

    public String getCnicPictureBack() {
        return cnicPictureBack;
    }

    public void setCnicPictureBack(String cnicPictureBack) {
        this.cnicPictureBack = cnicPictureBack;
    }

    public String getCustomerPicture() {
        return customerPicture;
    }

    public void setCustomerPicture(String customerPicture) {
        this.customerPicture = customerPicture;
    }

    public String getKYCStatus() {
        return KYCStatus;
    }

    public void setKYCStatus(String KYCStatus) {
        this.KYCStatus = KYCStatus;
    }

    public String getAlternateEmailId() {
        return AlternateEmailId;
    }

    public void setAlternateEmailId(String alternateEmailId) {
        AlternateEmailId = alternateEmailId;
    }

    public String getRegistrationType() {
        return registrationType;
    }

    public void setRegistrationType(String registrationType) {
        this.registrationType = registrationType;
    }

    @Override
    public String toString() {
        return CustomerId +" - "+ firstname ;
    }
}
