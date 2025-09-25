package com.gmail.moeez.spring.Backend.Models.User;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Created by HP on 9/19/2019.
 */
@Entity
@Table(name = "USER_PWD_POLICY")
public class UserPwdPolicy implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="POLICY_DESC_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "POLICY_DESC_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "POLICY_DESC_SEQ")
            })
    private Long id;

    @Column(name = "POLICY_NAME")
    private String policyName;

    @Column(name = "POLICY_DESC")
    private String policyDesc;

    @Column(name = "POLICY_TYPE")
    private String policyType;

    @Column(name = "VALUE")
    private String value;

    @Column(name = "IS_APPLICABLE")
    private Boolean isApplicable;

    @Column(name = "CREATION_DATE", updatable = false)
    private String creationDate;

    @Column(name = "LAST_MODIFIED", updatable = false)
    private String lastModified;

//    @Column(name = "CREATOR_USER")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_user")
    private User creatorUser;

    @Column(name = "INSTITUTION_ID")
    private String institutionId;

    @Column(name = "POLICY_CODE")
    private String policyCode;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }

    public String getPolicyType() {
        return policyType;
    }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getPolicyDesc() {
        return policyDesc;
    }

    public void setPolicyDesc(String policyDesc) {
        this.policyDesc = policyDesc;
    }

    public Boolean getIsApplicable() {
        return isApplicable;
    }

    public void setIsApplicable(Boolean isApplicable) {
        this.isApplicable = isApplicable;
    }

    public String getCreationDate() {
        DateFormat format = new SimpleDateFormat("yyyyMMdd", Locale.US);
        Date currDate = null;
        if(creationDate != null) {
            try {
                currDate = format.parse(creationDate);

                DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
                creationDate = df.format(currDate);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public String getLastModified() {
        DateFormat format = new SimpleDateFormat("yyyyMMdd", Locale.US);
        Date currDate = null;
        if(lastModified != null) {
            try {
                currDate = format.parse(lastModified);

                DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
                lastModified = df.format(currDate);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return lastModified;
    }

    public void setLastModified(String lastModified) {
        this.lastModified = lastModified;
    }

    public User getCreatorUser() {
        return creatorUser;
    }

    public void setCreatorUser(User creatorUser) {
        this.creatorUser = creatorUser;
    }

    public String getInstitutionId() {
        return institutionId;
    }

    public void setInstitutionId(String institutionId) {
        this.institutionId = institutionId;
    }

    public String getPolicyCode() {
        return policyCode;
    }

    public void setPolicyCode(String policyCode) {
        this.policyCode = policyCode;
    }
}
