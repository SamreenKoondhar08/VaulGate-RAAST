package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Created by HP on 2/14/2018.
 */
@Entity
@Table(name = "CMS_CARDJOB")
//@PrimaryKeyJoinColumn(name = "ID")
public class CMSCardJob extends BaseEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="CMS_CARDJOB_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_CARDJOB_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CARDJOB_ID_SEQ")
            })
    private Long Id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PRODUCT_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="CMS_CARDJOB_PRODUCT_FK")
//    @Column(name="PRODUCT_ID")
    private CMSProduct productID;

    @Column(name="CARD_COUNT")
    private String cardCount;

    @Column(name="BRANCH_ID")
    private String branchID;

    @Column(name="CREATED_ON", updatable = false)
    private String creationDate;

    @Column(name="APPROVAL_STATUS")
    private boolean approvalStatus;

    public CMSCardJob()
    {}

    @Override
    public Long getId() {
        return Id;
    }

    @Override
    public void setId(Long id) {
        Id = id;
    }

    public CMSProduct getProductID() {
        return productID;
    }

    public void setProductID(CMSProduct productID) {
        this.productID = productID;
    }

    public String getCardCount() {
        return cardCount;
    }

    public void setCardCount(String cardCount) {
        this.cardCount = cardCount;
    }

    public String getBranchID() {
        return branchID;
    }

    public void setBranchID(String branchID) {
        this.branchID = branchID;
    }

    public String getCreationDate() {
        DateFormat format = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
        Date currSettDate = null;

        try {
            currSettDate = format.parse(creationDate);

            DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
            creationDate = df.format(currSettDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public boolean isApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(boolean approvalStatus) {
        this.approvalStatus = approvalStatus;
    }
}
