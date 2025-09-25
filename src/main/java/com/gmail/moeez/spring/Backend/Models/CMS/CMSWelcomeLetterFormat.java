package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Table;

/**
 * Created by HP on 9/19/2018.
 */
@Entity
@Table(name = "CMS_WELCOME_LETTER_FORMAT")
public class CMSWelcomeLetterFormat implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="CMS_WELCOME_LETTER_FORMAT_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_WELCOME_LETTER_FORMAT_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_WELCOME_LETTER_FORMAT_SEQ")
            })
    private Long id;

    @Column(name = "WELCOME_LETTER_FORMAT_ID")
    private String welcomeLetterFormatID;

    @Column(name = "FORMAT_NAME")
    private String welcomeLetterFormatTitle;

    @Column(name = "DESCRIPTION")
    private String welcomeLetterDescription;

    @Column(name = "CREATIONDATE")
    private String welcomeLetterCreationDate;

    @Column(name = "PAGE_SIZE")
    private String welcomeLetterPageSize;

    @Column(name = "ISDELETED")
    private boolean deleted;

    public CMSWelcomeLetterFormat()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getWelcomeLetterFormatID() {
        return welcomeLetterFormatID;
    }

    public void setWelcomeLetterFormatID(String welcomeLetterFormatID) {
        this.welcomeLetterFormatID = welcomeLetterFormatID;
    }

    public String getWelcomeLetterFormatTitle() {
        return welcomeLetterFormatTitle;
    }

    public void setWelcomeLetterFormatTitle(String welcomeLetterFormatTitle) {
        this.welcomeLetterFormatTitle = welcomeLetterFormatTitle;
    }

    public String getWelcomeLetterDescription() {
        return welcomeLetterDescription;
    }

    public void setWelcomeLetterDescription(String welcomeLetterDescription) {
        this.welcomeLetterDescription = welcomeLetterDescription;
    }

    public String getWelcomeLetterCreationDate() {
        return welcomeLetterCreationDate;
    }

    public void setWelcomeLetterCreationDate(String welcomeLetterCreationDate) {
        this.welcomeLetterCreationDate = welcomeLetterCreationDate;
    }

    public String getWelcomeLetterPageSize() {
        return welcomeLetterPageSize;
    }

    public void setWelcomeLetterPageSize(String welcomeLetterPageSize) {
        this.welcomeLetterPageSize = welcomeLetterPageSize;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    @Override
    public String toString() {
        return welcomeLetterFormatTitle;
    }
}
