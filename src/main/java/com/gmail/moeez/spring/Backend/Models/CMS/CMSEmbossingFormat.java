package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by HP on 5/18/2017.
 */
@Entity
@Table(name = "CMS_EMBOSSING_FORMAT")
public class CMSEmbossingFormat implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_EMBOSSING_FORMAT_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_EMBOSSING_FORMAT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_EMBOSSING_FORMAT_ID_SEQ")
            })
    private Long id;

    @Column(name = "EMBOSSING_FORMAT_ID")
    private String embossingFormatID;

    @Column(name = "EMBOSSING_FORMAT_TITLE")
    private String embossingFormatTitle;

    @Column(name = "DESCRIPTION")
    private String embossingFormatDesc;

    @Column(name = "CREATIONDATE")
    private String creationDate;

    @Column(name = "FRONTIMAGE")
    private String cardFrontImage;

    @Column(name = "REARIMAGE")
    private String cardRearImage;

    @Column(name = "IS_DELETED")
    private boolean isDeleted = false;

    public CMSEmbossingFormat()
    {}


    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long aLong) {
        this.id = aLong;
    }

    public String getEmbossingFormatID() {
        return embossingFormatID;
    }

    public void setEmbossingFormatID(String embossingFormatID) {
        this.embossingFormatID = embossingFormatID;
    }

    public String getEmbossingFormatTitle() {
        return embossingFormatTitle;
    }

    public void setEmbossingFormatTitle(String embossingFormatTitle) {
        this.embossingFormatTitle = embossingFormatTitle;
    }

    public String getEmbossingFormatDesc() {
        return embossingFormatDesc;
    }

    public void setEmbossingFormatDesc(String embossingFormatDesc) {
        this.embossingFormatDesc = embossingFormatDesc;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public String getCardFrontImage() {
        return cardFrontImage;
    }

    public void setCardFrontImage(String cardFrontImage) {
        this.cardFrontImage = cardFrontImage;
    }

    public String getCardRearImage() {
        return cardRearImage;
    }

    public void setCardRearImage(String cardRearImage) {
        this.cardRearImage = cardRearImage;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    @Override
    public String toString() {
        return embossingFormatTitle;
    }
}
