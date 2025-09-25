package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import com.gmail.moeez.spring.Backend.Models.User.User;

import javax.persistence.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Created by HP on 4/27/2017.
 */

// Author: Asim Shahzad, Date: 20th Dec 2017, Desc: Added this class for enabling the PAN range for card number generation
@Entity
@Table(name = "CMS_PRODUCT_PANRANGE")
//@PrimaryKeyJoinColumn(name = "ID")
public class CMSPANRange extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_PRODUCT_PANRANGE_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_PRODUCT_PANRANGE_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_PRODUCT_PANRANGE_ID_SEQ")
            })
    private Long id;

//    @Column(name="RANGE_ID")
//    private String panRangeID;

    // Commented By Dawood Because of Invalid Identifier error on middleware db

//    @Column(name="RANGE_DESC")
//    private String panRangeDescription;

//    @Column(name="PRODUCT_ID")
//    private String productID;

    @Column(name="LOW_RANGE")
    private String lowRange;

    @Column(name="HIGH_RANGE")
    private String highRange;

    @Column(name="STATUS")
    private String status;

    @Column(name="LAST_VALUE")
    private String lastValue;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "creator_user", updatable = false)
//    protected User creatorUser;

//    @Column(name = "creation_date", updatable = false)
//    private String creationDate;
	
	
	
	
    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        id = id;
    }

//    public String getPanRangeID() {
//        return panRangeID;
//    }
//
//    public void setPanRangeID(String panRangeID) {
//        this.panRangeID = panRangeID;
//    }

//    public String getPanRangeDescription() {
//        return panRangeDescription;
//    }
//
//    public void setPanRangeDescription(String panRangeDescription) {
//        this.panRangeDescription = panRangeDescription;
//    }
//
//    public String getProductID() {
//        return productID;
//    }
//
//    public void setProductID(String productID) {
//        this.productID = productID;
//    }


    public String getLowRange() {
        return lowRange;
    }

    public void setLowRange(String lowRange) {
        this.lowRange = lowRange;
    }

    public String getHighRange() {
        return highRange;
    }

    public void setHighRange(String highRange) {
        this.highRange = highRange;
    }

    public String getLastValue() {
        return lastValue;
    }


    public void setLastValue(String lastValue) {
        this.lastValue = lastValue;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

//    public User getCreatorUser() {
//        return creatorUser;
//    }
//
//    public void setCreatorUser(User creatorUser) {
//        this.creatorUser = creatorUser;
//    }

//    public String getCreationDate() {
//
//        DateFormat format = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
//        Date lastSettDate = null;
//
//        if(creationDate != null) {
//            try {
//                lastSettDate = format.parse(creationDate);
//
//                DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
//                creationDate = df.format(lastSettDate);
//            } catch (ParseException e) {
//                e.printStackTrace();
//            }
//        }
//
//        return creationDate;
//    }
//
//    public void setCreationDate(String creationDate) {
//
//        Date lastSettDate = new Date();
//        try {
//            DateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
//            creationDate = df.format(lastSettDate);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        this.creationDate = creationDate;
//    }

//    @Override
//    public String toString() {
//        return panRangeDescription;
//    }
}

