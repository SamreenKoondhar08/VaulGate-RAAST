package com.gmail.moeez.spring.Backend.Models.SDC;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;

import javax.persistence.*;

@Entity
@Table(name = "mw_sdc")
public class MWSDC implements IEntity<Long> {

    @Id
    private Long id;

    @Column(name = "USER_NAME")
    private String username;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "EMAIL_ADDRESS")
    private String emailaddress;

    @Column(name = "MOBILE_NUMBER")
    private String mobilenumber;

    @Column(name = "SDC_ID")
    private String sdcid;

    @Column(name = "BUSINESS_NAME")
    private String businessname;

    @Column(name = "USER_ID")
    private String userid;

    @Column(name = "CDF_ACCT_ID")
    private String cdfaccountid;

    @Column(name = "USD_ACCT_ID")
    private String usdaccountid;

    @Column(name = "ADDRESS")
    private String address;

    @Column(name = "CNIC")
    private String cnic;

    @Column(name = "IDENTIFICATION_TYPE")
    private String identificationtype;

    @Column(name = "HAS_WALLET")
    private Boolean haswallet;

    @Column(name = "STATUS") //00-Active ;; 01-Disable ;; 02-Closed
    private String status;

    @Column(name = "FIRST_LOGIN")
    private Boolean firstlogin;

    @Column(name = "RESET_CREDENTIALS")
    private Boolean resetcredentials;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PICTURES")
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    private MWSDCPictures pictures;

    @Column(name = "PERMISSIONS")
    private String permissions;


    @Column(name = "DATEOFBIRTH")
    private String dateofbirth;

    @Transient
    private String product;

    @Transient
    private String language;

    @Transient
    private Long unreadnotifcount;

    @Transient
    private String producttype;

    @Column(name = "FIRSTNAME")
    private String firstname;

    @Column(name = "LASTNAME")
    private String lastname;

    @Transient
    private String kycstatus;

    @Transient
    private String billerid;

    @Transient
    private String notiflanguage;

    @Column(name = "IS_CHILD")
    private Boolean ischild;

    @Column(name = "SDCCODE")
    private String sdccode;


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

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmailaddress() {
        return emailaddress;
    }

    public void setEmailaddress(String emailaddress) {
        this.emailaddress = emailaddress;
    }

    public String getMobilenumber() {
        return mobilenumber;
    }

    public void setMobilenumber(String mobilenumber) {
        this.mobilenumber = mobilenumber;
    }

    public String getCdfaccountid() {
        return cdfaccountid;
    }

    public void setCdfaccountid(String cdfwalletalias) {
        this.cdfaccountid = cdfwalletalias;
    }

    public String getUsdaccountid() {
        return usdaccountid;
    }

    public void setUsdaccountid(String usdwalletalias) {
        this.usdaccountid = usdwalletalias;
    }

    public Boolean getHaswallet() {
        return haswallet;
    }

    public void setHaswallet(Boolean haswallet) {
        this.haswallet = haswallet;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }

    public String getIdentificationtype() {
        return identificationtype;
    }

    public void setIdentificationtype(String identificationtype) {
        this.identificationtype = identificationtype;
    }

    public String getBusinessname() {
        return businessname;
    }

    public void setBusinessname(String businessname) {
        this.businessname = businessname;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getFirstlogin() {
        if (this.getIschild().equals(true)){
            this.setFirstlogin(false);
        }
        return firstlogin;
    }

    public void setFirstlogin(Boolean firstlogin) {
        this.firstlogin = firstlogin;
    }

    public Boolean getResetcredentials() {
        return resetcredentials;
    }

    public void setResetcredentials(Boolean resetcredentials) {
        this.resetcredentials = resetcredentials;
    }

    public String getPermissions() {
        return permissions;
    }

    public void setPermissions(String permissions) {
        this.permissions = permissions;
    }

//    public String getRating() {
//        return rating;
//    }
//
//    public void setRating(String rating) {
//        this.rating = rating;
//    }

    public String getDateofbirth() {
        return dateofbirth;
    }

    public void setDateofbirth(String dateofbirth) {
        this.dateofbirth = dateofbirth;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Long getUnreadnotifcount() {
        return unreadnotifcount;
    }

    public void setUnreadnotifcount(Long unreadnotifcount) {
        this.unreadnotifcount = unreadnotifcount;
    }

    public String getProducttype() {
        return producttype;
    }

    public void setProducttype(String producttype) {
        this.producttype = producttype;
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

    public String getKycstatus() {
        return kycstatus;
    }

    public void setKycstatus(String kycstatus) {
        this.kycstatus = kycstatus;
    }

    public String getBillerid() {
        return billerid;
    }

    public void setBillerid(String billerid) {
        this.billerid = billerid;
    }

    public String getNotiflanguage() {
        return notiflanguage;
    }

    public void setNotiflanguage(String notiflanguage) {
        this.notiflanguage = notiflanguage;
    }


    public Boolean getIschild() {
        return ischild;
    }

    public void setIschild(Boolean ischild) {
        this.ischild = ischild;
    }

    public String getSdcid() {
        return sdcid;
    }

    public void setSdcid(String sdcid) {
        this.sdcid = sdcid;
    }

    public String getSdccode() {
        return sdccode;
    }

    public void setSdccode(String sdccode) {
        this.sdccode = sdccode;
    }

    public MWSDCPictures getPictures() {
        return pictures;
    }

    public void setPictures(MWSDCPictures pictures) {
        this.pictures = pictures;
    }

    public String getCustomerpicture() {
        if(this.getPictures() != null)
        {
            return this.getPictures().getCustomerpicture();
        }
        return null;
    }

    public void setCustomerpicture(String customerpicture) {
        if(this.getPictures() == null)
        {
            MWSDCPictures pics = new MWSDCPictures();
            pics.setCustomerpicture(customerpicture);
            this.setPictures(pics);
        }
        else
        {
            this.getPictures().setCustomerpicture(customerpicture);
        }
    }

    public String getCnicpicturefront() {
        if(this.getPictures() != null)
        {
            return this.getPictures().getCnicpicturefront();
        }
        return null;
    }

    public void setCnicpicturefront(String cnicpicturefront) {
        if(this.getPictures() == null)
        {
            MWSDCPictures pics = new MWSDCPictures();
            pics.setCnicpicturefront(cnicpicturefront);
            this.setPictures(pics);
        }
        else
        {
            this.getPictures().setCnicpicturefront(cnicpicturefront);
        }
    }

    public String getCnicpictureback() {
        if(this.getPictures() != null)
        {
            return this.getPictures().getCnicpictureback();
        }
        return null;
    }

    public void setCnicpictureback(String cnicpictureback) {
        if(this.getPictures() == null)
        {
            MWSDCPictures pics = new MWSDCPictures();
            pics.setCnicpictureback(cnicpictureback);
            this.setPictures(pics);
        }
        else
        {
            this.getPictures().setCnicpictureback(cnicpictureback);
        }
    }

}

