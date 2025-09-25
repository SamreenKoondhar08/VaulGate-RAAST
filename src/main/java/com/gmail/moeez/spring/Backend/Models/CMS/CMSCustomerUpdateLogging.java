package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import com.gmail.moeez.spring.Backend.Models.User.User;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Raza on 24-Apr-17.
 */
@Entity
@DynamicUpdate
@Table(name = "CMS_CUSTOMER_UPDATE_LOGGING")
public class CMSCustomerUpdateLogging extends BaseEntity<Long> { //Raza This Class should be ReadOnly, Not removing public Setter as this class is also used by UI

    @Id
    @GeneratedValue(generator="CMSCUST_UPDATE_LOG_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMSCUST_UPDATE_LOG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMSCUST_UPDATE_LOG_SEQ")
            })
    private Long id;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CMSCUSTOMER_ID")
    private CMSCustomer cmsCustomer;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "UPDATEBY_USERID")
    private User updateByUser;

    @Column(name = "UPDATE_DATETIME")
    private String updateDateTime;

    @Column(name = "USER_COMMENTS")
    private String updateComments;

    @Column(name = "KYC_STATUS")
    private String KycStatus;

    public CMSCustomer getCmsCustomer() {
        return cmsCustomer;
    }

    public void setCmsCustomer(CMSCustomer cmsCustomer) {
        this.cmsCustomer = cmsCustomer;
    }

    public User getUpdateByUser() {
        return updateByUser;
    }

    public void setUpdateByUser(User scrutinyUser) {
        this.updateByUser = scrutinyUser;
    }

    public String getUpdateDateTime() {
        return updateDateTime;
    }

    public void setUpdateDateTime(String updateDateTime) {
        this.updateDateTime = updateDateTime;
    }

    public String getUpdateComments() {
        return updateComments;
    }

    public void setUpdateComments(String updateComments) {
        this.updateComments = updateComments;
    }

    public String getKycStatus() {
        return KycStatus;
    }

    public void setKycStatus(String kycStatus) {
        KycStatus = kycStatus;
    }

    @Override
    public String toString() {
        return updateByUser.getUsername() +
                "- Update DateTime: " + updateDateTime ;
    }
}
