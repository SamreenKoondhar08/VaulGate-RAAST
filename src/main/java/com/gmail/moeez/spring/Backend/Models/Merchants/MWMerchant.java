package com.gmail.moeez.spring.Backend.Models.Merchants;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;

import javax.persistence.*;

@Entity
@Table(name = "mw_merchant")
public class MWMerchant implements IEntity<Long> {

    @Id
    @GeneratedValue(generator="MW_MRCHNTDATA_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "MW_MRCHNTDATA_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MW_MRCHNTDATA_ID_SEQ")
            })
    private Long id;

    @Column(name = "USER_NAME")
    private String username;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "EMAIL_ADDRESS")
    private String emailaddress;

    @Column(name = "MOBILE_NUMBER")
    private String mobilenumber;

    @Column(name = "PARENT_ID")
    private String parentid;

    @Column(name = "MERCHANT_ID")
    private String merchantid;

    @Column(name = "MERCHANT_TYPE")
    private String merchanttype;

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
//    @ForeignKey(name="MW_MERC_PICS_FK")
    private MWMerchantPictures pictures;

    @Column(name = "PERMISSIONS")
    private String permissions;

    @Column(name = "RATING")
    private String rating;

//    @OneToMany(fetch = FetchType.LAZY, mappedBy="merchant")
//    @Cascade(value = {org.hibernate.annotations.CascadeType.ALL})
//    private List<MWMerchantDashBoard> dashboard;

    @Column(name = "DATEOFBIRTH")
    private String dateofbirth;

    @Column(name = "PRODUCT")
    private String product;

    @Column(name = "LANGUAGE")
    private String language;

    @Column(name = "UNREAD_NOTIF_MESSAGES")
    private Long unreadnotifcount;

    @Column(name = "PRODUCT_TYPE")
    private String producttype;

    @Column(name = "FIRSTNAME")
    private String firstname;

    @Column(name = "LASTNAME")
    private String lastname;

    @Column(name = "KYC_STATUS")
    private String kycstatus;

    @Column(name = "BILLER_ID")
    private String billerid;

    @Column(name = "NOTIF_LANGUAGE")
    private String notiflanguage;

    @Column(name = "IS_CHILD")
    private Boolean ischild;

    @Column(name = "MERCHANTCODE")
    private String merchantcode;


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

    public String getParentid() {
        return parentid;
    }

    public void setParentid(String parentid) {
        this.parentid = parentid;
    }

    public String getMerchantid() {
        return merchantid;
    }

    public void setMerchantid(String merchantid) {
        this.merchantid = merchantid;
    }

    public String getMerchanttype() {
        return merchanttype;
    }

    public void setMerchanttype(String merchanttype) {
        this.merchanttype = merchanttype;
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
        if (this.getIschild() != null && this.getIschild().equals(true)){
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

//    public List<MWMerchantDashBoard> getDashboard() {
//        return dashboard;
//    }
//
//    public void setDashboard(List<MWMerchantDashBoard> dashboard) {
//        this.dashboard = dashboard;
//    }
//
//    public MWMerchantDashBoard getDashBoardbyFilter(String filter)
//    {
//        if(this.getDashboard() != null && this.getDashboard().size() > 0)
//        {
//            for(MWMerchantDashBoard db : this.getDashboard())
//            {
//                        if(db.getTimeperiod().equals(filter))
//                        {
//                            return db;
//                        }
//            }
//        }
//        return null;
//    }


    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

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


    public MWMerchantPictures getPictures() {
        return pictures;
    }

    public void setPictures(MWMerchantPictures pictures) {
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
            MWMerchantPictures pics = new MWMerchantPictures();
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
            MWMerchantPictures pics = new MWMerchantPictures();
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
            MWMerchantPictures pics = new MWMerchantPictures();
            pics.setCnicpictureback(cnicpictureback);
            this.setPictures(pics);
        }
        else
        {
            this.getPictures().setCnicpictureback(cnicpictureback);
        }
    }


    public Boolean getIschild() {
        return ischild;
    }

    public void setIschild(Boolean ischild) {
        this.ischild = ischild;
    }

    public String getMerchantcode() {
        return merchantcode;
    }

    public void setMerchantcode(String merchantcode) {
        this.merchantcode = merchantcode;
    }
}
