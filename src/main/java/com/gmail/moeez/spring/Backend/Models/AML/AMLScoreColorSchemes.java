package com.gmail.moeez.spring.Backend.Models.AML;


import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "AML_SCORE_COLOR_SCHEMES")
public class AMLScoreColorSchemes extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="AML_SCORE_COLOR_SCHEMES_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "AML_SCORE_COLOR_SCHEMES_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "AML_SCORE_COLOR_SCHEMES_SEQ")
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

    /////////////////////////////////////////////////////

    @Column(name = "COLOR_SCHEME_NAME")
    private String schemeName;

    @Column(name = "CONSTANT_CSS")
    private String constantCSSValues;

    @Column(name = "BORDER_CSS")
    private String borderCSS;

    @Column(name = "BACKGROUND_COLOR")
    private String backgroundColor;

    @Column(name = "TEXT_CSS")
    private String textCSS;

    @Column(name = "TEXT_ONLY_CSS_FLAG")
    private String textOnlyCSSFlag;


    public String getSchemeName() {
        return schemeName;
    }

    public void setSchemeName(String schemeName) {
        this.schemeName = schemeName;
    }

    public String getConstantCSSValues() {
        return constantCSSValues;
    }

    public void setConstantCSSValues(String constantCSSValues) {
        this.constantCSSValues = constantCSSValues;
    }

    public String getBorderCSS() {
        return borderCSS;
    }

    public void setBorderCSS(String borderCSS) {
        this.borderCSS = borderCSS;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public String getTextCSS() {
        return textCSS;
    }

    public void setTextCSS(String textCSS) {
        this.textCSS = textCSS;
    }

    public String getTextOnlyCSSFlag() {
        return textOnlyCSSFlag;
    }

    public void setTextOnlyCSSFlag(String textOnlyCSSFlag) {
        this.textOnlyCSSFlag = textOnlyCSSFlag;
    }

    @Override
    public String toString() {
        return  schemeName ;
    }
}
