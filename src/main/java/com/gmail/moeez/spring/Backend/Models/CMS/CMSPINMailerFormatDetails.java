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
@Table(name = "CMS_PIN_MAILER_FORMAT_FIELDS")
public class CMSPINMailerFormatDetails implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="CMS_PIN_MAILER_FIELDS_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_PIN_MAILER_FIELDS_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_PIN_MAILER_FIELDS_SEQ")
            })
    private Long id;

    @Column(name = "PIN_MAILER_FORMAT_ID")
    private String pinMailerFormatID;

    @Column(name = "FIELD_SEQUENCE")
    private String fieldSequence;

    @Column(name = "FIELD_NAME")
    private String fieldName;

    @Column(name = "FIELD_REGEX")
    private String fieldRegularExp;

    @Column(name = "DEFAULT_VALUE")
    private String defaultValue;

    @Column(name = "FONT")
    private String fontName;

    @Column(name = "FONT_SIZE")
    private String fontSize;

    @Column(name = "X_COORDINATE")
    private String xLocation;

    @Column(name = "Y_COORDINATE")
    private String yLocation;

    @Column(name = "COLOR")
    private String colorCode;

    @Column(name = "IS_BOLD")
    private boolean isBold;

    @Column(name = "IS_ITALIC")
    private boolean isItalic;

    @Column(name = "FIELD_LENGTH")
    private String fieldLength;

    public CMSPINMailerFormatDetails()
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

    public String getFieldSequence() {
        return fieldSequence;
    }

    public void setFieldSequence(String fieldSequence) {
        this.fieldSequence = fieldSequence;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldRegularExp() {
        return fieldRegularExp;
    }

    public void setFieldRegularExp(String fieldRegularExp) {
        this.fieldRegularExp = fieldRegularExp;
    }

    public String getDefaultValue() {
        return defaultValue;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    public String getFontName() {
        return fontName;
    }

    public void setFontName(String fontName) {
        this.fontName = fontName;
    }

    public String getFontSize() {
        return fontSize;
    }

    public void setFontSize(String fontSize) {
        this.fontSize = fontSize;
    }

    public String getxLocation() {
        return xLocation;
    }

    public void setxLocation(String xLocation) {
        this.xLocation = xLocation;
    }

    public String getyLocation() {
        return yLocation;
    }

    public void setyLocation(String yLocation) {
        this.yLocation = yLocation;
    }

    public String getColorCode() {
        return colorCode;
    }

    public void setColorCode(String colorCode) {
        this.colorCode = colorCode;
    }

    public boolean isBold() {
        return isBold;
    }

    public void setBold(boolean bold) {
        isBold = bold;
    }

    public boolean isItalic() {
        return isItalic;
    }

    public void setItalic(boolean italic) {
        isItalic = italic;
    }

    public String getFieldLength() {
        return fieldLength;
    }

    public void setFieldLength(String fieldLength) {
        this.fieldLength = fieldLength;
    }

    @Override
    public String toString() {
        return fieldName + pinMailerFormatID;
    }
}
