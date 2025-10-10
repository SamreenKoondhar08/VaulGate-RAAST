package com.gmail.moeez.spring.Backend.Models.AML;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Created by HP on 14/01/2019.
 */
@Entity
@Table(name = "AML_MERCH")
public class AMLMerchant implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="AML_CUST_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "AML_CUST_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "AML_CUST_ID_SEQ")
            })
    private Long h_id;

    @Column(name = "MERCH_HID")
    private String merchantHibernateID;

    @Column(name = "MERCHANT_ID")
    private String merchantId;

    @Column(name = "CB_WC_FLAG")
    private String CBWCFlag;        //Identifies the record came from world check or central bank

    @Column(name = "MERCHANT_NAME")
    private String merchantName;

    @Column(name = "LEGALNAME")
    private String legalName;

    @Column(name = "FIRSTNAME")
    private String firstName;

    @Column(name = "MIDNAME")
    private String midName;

    @Column(name = "LASTNAME")
    private String lastName;

    @Column(name = "CNIC")
    private String cnic;

    @Column(name = "MOBILENUMBER")
    private String mobileNumber;

    @Column(name = "HOMENUMBER")
    private String homeNumber;

    @Column(name = "OFFFICENUMBER")
    private String officeNumber;

    @Column(name = "FATHERNAME")
    private String fatherName;

    @Column(name = "MOTHERNAME")
    private String motherName;

    @Column(name = "EMAILID")
    private String emailId;

    @Column(name = "COMPANY")
    private String company;

    @Column(name = "MERCHANTTYPE")
    private String merchantType;

    @Column(name = "CITY")
    private String City;

    @Column(name = "COUNTRY")
    private String Country;

    @Column(name = "HOMEADDRESS")
    private String homeAddress;

    @Column(name = "OFFICEADDRESS")
    private String officeAddress;

    @Column(name = "OCCUPATION")
    private String Occupation;

    @Column(name = "ACTIVATIONDATE")
    private String activationDate;

    @Column(name = "BRANCHCODE")
    private String branchCode;

//    @Column(name = "DATEOFBIRTH")
//    private String dateOfBirth;

    @Column(name = "PROVINCE")
    private String Province;

    @Column(name = "GENDER")
    private String Gender;

    @Column(name = "AML_CUMM_SCORE")
    private Long amlCummulativeScore;

    @Column(name = "AML_LAST_UPDATE_DATE")
    private String amlLastUpdateDate;

    @Column(name = "AML_CHECK_DATE", updatable = false)
    private String amlCheckDate;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "AML_APPROVED_BY")
    @ForeignKey(name = "amlcust_user_fk")
    private User amlApprovedBy;

    @Column(name = "AML_STATUS")
    private String amlStatus;

    @Column(name = "MCC_COMMENTS")
    private String mccComments;

    @Transient
    private String amlSeverity;

    @Transient
    private String name;

    @Transient
    private String maskCNIC;

    @Transient
    private String maskMobileNumber;

    @Override
    public Long getId() {
        return this.h_id;
    }

    @Override
    public void setId(Long id) {
        this.h_id = id;
    }

    public String getCBWCFlag() {
        return CBWCFlag;
    }

    public void setCBWCFlag(String CBWCFlag) {
        this.CBWCFlag = CBWCFlag;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public void setMerchantName(String merchantName) {
        this.merchantName = merchantName;
    }

    public String getLegalName() {
        return legalName;
    }

    public void setLegalName(String legalName) {
        this.legalName = legalName;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getFirstname() {
        return firstName;
    }

    public void setFirstname(String firstname) {
        this.firstName = firstname;
    }

    public String getMidname() {
        return midName;
    }

    public void setMidname(String midname) {
        this.midName = midname;
    }

    public String getLastname() {
        return lastName;
    }

    public void setLastname(String lastname) {
        this.lastName = lastname;
    }

    public String getName() {
        return firstName+" "+midName+" "+lastName;
    }

    public void setName(String name) {
        this.name = name;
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
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getMerchantType() {
        return merchantType;
    }

    public void setMerchantType(String merchantType) {
        this.merchantType = merchantType;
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
        return homeAddress;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public String getOfficeAddress() {
        return officeAddress;
    }

    public void setOfficeAddress(String officeAddress) {
        this.officeAddress = officeAddress;
    }

    public String getOccupation() {
        return Occupation;
    }

    public void setOccupation(String occupation) {
        Occupation = occupation;
    }

    public String getActivationDate() {
        return activationDate;
    }

    public void setActivationDate(String activationDate) {
        this.activationDate = activationDate;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

//    public String getDateofBirth() {
//        return dateOfBirth;
//    }
//
//    public void setDateOfBirth(String dateOfBirth) {
//        this.dateOfBirth = dateOfBirth;
//    }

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

    public Long getAmlCummulativeScore() {
        return amlCummulativeScore;
    }

    public void setAmlCummulativeScore(Long amlCummulativeScore) {
        this.amlCummulativeScore = amlCummulativeScore;
    }

    public String getAmlLastUpdateDate() {
        return amlLastUpdateDate;
    }

    public void setAmlLastUpdateDate(String amlLastUpdateDate) {
        this.amlLastUpdateDate = amlLastUpdateDate;
    }

    public String getAmlCheckDate() {
//        DateFormat format = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
//        Date lastSettDate = null;
//        if(amlCheckDate != null) {
//
//            try {
//                lastSettDate = format.parse(amlCheckDate);
//
//                DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
//                amlCheckDate = df.format(lastSettDate);
//            } catch (ParseException e) {
//                e.printStackTrace();
//            }
//        }
        return amlCheckDate;
    }

    public void setAmlCheckDate(String amlCheckDate) {
        this.amlCheckDate = amlCheckDate;
    }

    public User getAmlApprovedBy() {
        return amlApprovedBy;
    }

    public void setAmlApprovedBy(User amlApprovedBy) {
        this.amlApprovedBy = amlApprovedBy;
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

    public String getAmlStatus() {
        return amlStatus;
    }

    public void setAmlStatus(String amlStatus) {
        this.amlStatus = amlStatus;
    }

    public String getMccComments() {
        return mccComments;
    }

    public void setMccComments(String mccComments) {
        this.mccComments = mccComments;
    }

    //Added 7th May 2019
    public String getMerchantHibernateID() {
        return merchantHibernateID;
    }

    public void setMerchantHibernateID(String merchantHibernateID) {
        this.merchantHibernateID = merchantHibernateID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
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

    public String formatedDate(){
        DateFormat format = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
        Date lastSettDate = null;
        String formatedDate = null;
        if(this.amlLastUpdateDate != null) {
            try {
                lastSettDate = format.parse(this.amlLastUpdateDate);

                DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
                formatedDate = df.format(lastSettDate);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return formatedDate;

    }

    @Override
    public String toString() {
        return merchantId + " : " + firstName + " " + midName + " " + lastName ;
    }
}
