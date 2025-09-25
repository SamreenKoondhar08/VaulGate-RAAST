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
@Table(name = "CMS_PANFORMAT_FILEDS")
public class CMSPANFormatDetail implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="CMS_PANFORMAT_FILEDS_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_PANFORMAT_FILEDS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_PANFORMAT_FILEDS_ID_SEQ")
            })
    private Long Id;

    @Column(name = "PANFORMATID_FK")
    private String panFormatID;

    @Column(name = "FIELDNAME")
    private String PANFieldName;

    @Column(name = "STARTINDEX")
    private String startIndex;

    @Column(name = "LENGTH")
    private String fieldLength;

    @Column(name = "VALUE")
    private String fieldValue;

    public CMSPANFormatDetail()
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

    public String getPANFieldName() {
        return PANFieldName;
    }

    public void setPANFieldName(String PANFieldName) {
        this.PANFieldName = PANFieldName;
    }

    public String getStartIndex() {
        return startIndex;
    }

    public void setStartIndex(String startIndex) {
        this.startIndex = startIndex;
    }

    public String getFieldLength() {
        return fieldLength;
    }

    public void setFieldLength(String fieldLength) {
        this.fieldLength = fieldLength;
    }

    public String getFieldValue() {
        return fieldValue;
    }

    public void setFieldValue(String fieldValue) {
        this.fieldValue = fieldValue;
    }

    @Override
    public String toString() {
        return panFormatID + PANFieldName;
    }
}
