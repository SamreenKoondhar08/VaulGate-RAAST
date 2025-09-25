package com.gmail.moeez.spring.Backend.Models.CMS;


import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "CMS_CUSTOMER_GEN_MESG")
public class CMSCustomerKYCGeneratedMessage extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_CUST_GEN_MESG_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_CUST_GEN_MESG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CUST_GEN_MESG_SEQ")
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

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CMS_CUSTOMER_ID")
    private CMSCustomer cmsCustomer;

    @Column(name = "CREATEDATE")
    private Date createdDate;

    @Column(name = "GENERATE_MESSAGE")
    private String generateMessage;

    @Column(name = "IS_GENERATED")
    private String isGenerated;

    @Column(name = "NOTIF_TYPE")
    private String notificationType;


    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public String getGenerateMessage() {
        return generateMessage;
    }

    public void setGenerateMessage(String generateMessage) {
        this.generateMessage = generateMessage;
    }

    public CMSCustomer getCmsCustomer() {
        return cmsCustomer;
    }

    public void setCmsCustomer(CMSCustomer cmsCustomer) {
        this.cmsCustomer = cmsCustomer;
    }

    public String getIsGenerated() {
        return isGenerated;
    }

    public void setIsGenerated(String isGenerated) {
        this.isGenerated = isGenerated;
    }

    public String getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }
}
