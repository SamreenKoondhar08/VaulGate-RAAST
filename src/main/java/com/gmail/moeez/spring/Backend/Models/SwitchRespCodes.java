package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "SWITCH_RESPCODES")
public class SwitchRespCodes extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="SWITCH_RESPCODES_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "SWITCH_RESPCODES_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "SWITCH_RESPCODES_SEQ")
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

    //////////////////////////////////////////////////////////////////////////////////

    @Column(name = "CODE", unique = true)
    private String code;

    @Column(name = "ENTITY")
    private String entity;

    //Nofel-RespCodeTitleEditable
    @Column(name = "TITLE")
    private String title;

    @Column(name = "FRA_TITLE")
    private String fraTitle;
    //end

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "DISPLAY_NAME")
    private String displayName;

    @Column(name = "FRA_DESCRIPTION")
    private String fraDescription;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
            return code + " - " + description;
    }

    public String getEntity() {
        return entity;
    }

    public void setEntity(String entity) {
        this.entity = entity;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getFraDescription() {
        return fraDescription;
    }

    public void setFraDescription(String fraDescription) {
        this.fraDescription = fraDescription;
    }

    //Nofel-RespCodeTitleEditable
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFraTitle() {
        return fraTitle;
    }

    public void setFraTitle(String fraTitle) {
        this.fraTitle = fraTitle;
    }

//end
}
