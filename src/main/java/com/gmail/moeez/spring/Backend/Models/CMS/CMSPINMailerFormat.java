package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Table;

/**
 * Created by HP on 9/18/2018.
 */
@Entity
@Table(name = "CMS_PIN_MAILER_FORMAT")
public class CMSPINMailerFormat implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="CMS_PIN_MAILER_FORMAT_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_PIN_MAILER_FORMAT_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_PIN_MAILER_FORMAT_SEQ")
            })
    private Long id;

    @Column(name = "PIN_MAILER_FORMAT_ID")
    private String pinMailerFormatID;

    @Column(name = "FORMAT_TITLE")
    private String pinMailerFormatTitle;

    @Column(name = "DESCRIPTION")
    private String pinMailerDescription;

    @Column(name = "CREATIONDATE")
    private String pinMailerCreationDate;

    @Column(name = "NEXT_MAILER_POSITION")
    private String nextMailerPosition;

    @Column(name = "ISDELETED")
    private boolean deleted;

    @Column(name = "IS_EXPORTED")
    private boolean exported;

    public CMSPINMailerFormat()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getPinMailerFormatID() {
        return pinMailerFormatID;
    }

    public void setPinMailerFormatID(String pinMailerFormatID) {
        this.pinMailerFormatID = pinMailerFormatID;
    }

    public String getPinMailerFormatTitle() {
        return pinMailerFormatTitle;
    }

    public void setPinMailerFormatTitle(String pinMailerFormatTitle) {
        this.pinMailerFormatTitle = pinMailerFormatTitle;
    }

    public String getPinMailerDescription() {
        return pinMailerDescription;
    }

    public void setPinMailerDescription(String pinMailerDescription) {
        this.pinMailerDescription = pinMailerDescription;
    }

    public String getPinMailerCreationDate() {
        return pinMailerCreationDate;
    }

    public void setPinMailerCreationDate(String pinMailerCreationDate) {
        this.pinMailerCreationDate = pinMailerCreationDate;
    }

    public String getNextMailerPosition() {
        return nextMailerPosition;
    }

    public void setNextMailerPosition(String nextMailerPosition) {
        this.nextMailerPosition = nextMailerPosition;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public boolean isExported() {
        return exported;
    }

    public void setExported(boolean exported) {
        this.exported = exported;
    }

    @Override
    public String toString() {
        return pinMailerFormatTitle;
    }

}
