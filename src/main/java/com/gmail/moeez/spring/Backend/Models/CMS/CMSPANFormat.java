package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Table;

/**
 * Created by HP on 5/12/2017.
 */
@Entity
@Table(name = "CMS_PANFORMAT")
public class CMSPANFormat implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="CMS_PANFORMAT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_PANFORMAT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_PANFORMAT_ID_SEQ")
            })
    private Long Id;

    @Column(name = "PAN_FORMAT_ID")
    private String panFormatID;

    @Column(name = "FORMAT_TITLE")
    private String panFormatTitle;

    @Column(name = "CREATIONDATE")
    private String panFormatCreationDate;

    @Column(name = "PANDESCRIPTION")
    private String panFormatDesc;

    @Column(name = "PANLENGTH")
    private String panLength;

    @Column(name = "ISDELETED")
    private boolean deleted;

    public CMSPANFormat()
    {}

    @Override
    public Long getId() {
        return Id;
    }

    @Override
    public void setId(Long aLong) {
        this.Id = aLong;
    }

    public String getPanFormatID() {
        return panFormatID;
    }

    public void setPanFormatID(String panFormatID) {
        this.panFormatID = panFormatID;
    }

    public String getPanFormatTitle() {
        return panFormatTitle;
    }

    public void setPanFormatTitle(String panFormatTitle) {
        this.panFormatTitle = panFormatTitle;
    }

    public String getPanFormatCreationDate() {
        return panFormatCreationDate;
    }

    public void setPanFormatCreationDate(String panFormatCreationDate) {
        this.panFormatCreationDate = panFormatCreationDate;
    }

    public String getPanFormatDesc() {
        return panFormatDesc;
    }

    public void setPanFormatDesc(String panFormatDesc) {
        this.panFormatDesc = panFormatDesc;
    }

    public String getPanLength() {
        return panLength;
    }

    public void setPanLength(String panLength) {
        this.panLength = panLength;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    @Override
    public String toString() {
        return panFormatTitle;
    }
}
