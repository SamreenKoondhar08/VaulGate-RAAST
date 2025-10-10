package com.gmail.moeez.spring.Backend.Models.AML;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

/**
 * Created by HP on 17/01/2019.
 */
@Entity
@Table(name = "AML_RISK_CONFIG")
public class AMLRiskConfig implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="AML_RISK_CONFIG_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "AML_RISK_CONFIG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "AML_RISK_CONFIG_SEQ")
            })
    private Long id;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    ////////////////////////////////////////////////////////////////////////

    @Column(name = "RISK_TITLE")
    private String riskTitle;

    @Column(name = "RISK_DESCRIPTION")
    private String riskDescription;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CREATOR_USER")
    @ForeignKey(name = "amlSevConf_CreateUser_fk")
    private User creatorUser;

    @Column(name = "CREATION_DATE")
    private String creationDate;

    @Column(name = "LAST_UPDATE_DATE")
    private String lastUpdateDate;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "UPDATED_BY")
    @ForeignKey(name = "amlSevConf_ModifyUser_fk")
    private User updatedBy;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "COLOR_CODE", referencedColumnName = "ID")
    private AMLScoreColorSchemes scoreColorSchemes;

    @Transient
    private String testScoreValue;

    public String getTestScoreValue() {
        return testScoreValue!=null? testScoreValue : "High";
    }

    public void setTestScoreValue(String testScoreValue) {
        this.testScoreValue = testScoreValue;
    }

    public AMLScoreColorSchemes getScoreColorSchemes() {
        return scoreColorSchemes;
    }

    public void setScoreColorSchemes(AMLScoreColorSchemes scoreColorSchemes) {
        this.scoreColorSchemes = scoreColorSchemes;
    }

    public String getRiskTitle() {
        return riskTitle;
    }

    public void setRiskTitle(String riskTitle) {
        this.riskTitle = riskTitle;
    }

    public String getRiskDescription() {
        return riskDescription;
    }

    public void setRiskDescription(String riskDescription) {
        this.riskDescription = riskDescription;
    }

    public User getCreatorUser() {
        return creatorUser;
    }

    public void setCreatorUser(User creatorUser) {
        this.creatorUser = creatorUser;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public String getLastUpdateDate() {
        return lastUpdateDate;
    }

    public void setLastUpdateDate(String lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public User getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(User updatedBy) {
        this.updatedBy = updatedBy;
    }


    @Override
    public String toString() {
        return riskTitle ;
    }

    public static String SEVERITY_LEVEL_ELSE =  "color:black; background-color:#a7c0cd ;font-size: 10px; " +
                                                "font-weight: bold; border-radius: 25px;border: 2px solid #4b636e;" +
                                                "padding: 2px; width: 50px; height: 50px;";

}
