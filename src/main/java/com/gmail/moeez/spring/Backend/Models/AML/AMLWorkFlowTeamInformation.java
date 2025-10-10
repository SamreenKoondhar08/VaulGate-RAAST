package com.gmail.moeez.spring.Backend.Models.AML;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

@Entity
@Table(name = "AML_WORKFLOW_TEAM_INFO")
public class AMLWorkFlowTeamInformation extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="AML_WRKFLW_TEAM_INF_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "AML_WRKFLW_TEAM_INF_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "AML_WRKFLW_TEAM_INF_SEQ")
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

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "MANAGER_ID")
    @ForeignKey(name = "amlWorkflowTeam_fk")
    private User Manager;


    @Column(name = "USER_LEVEL")
    private String userLevel;

    @Column(name = "PRIVILEGE_ID")
    private String privilege;      //Multi select from AML_WORKFLOW_PRIVILEGE

//    @Column(name = "AML_RISK_ID")
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "AML_RISK_ID", referencedColumnName = "ID")
//    private AMLRiskConfig amlRiskConfig;

//    @Column(name = "USER_NAME")
//    private String userName;

//    @Column(name = "PARENT")
//    private String parent;      //defined in same table;

    @Column(name = "ESC_EMAIL")
    private String email;

    @Column(name = "ESC_PHONE")
    private String phone;

    @Column(name = "TEAM_NAME")
    private String teamName;

    @Column(name = "TEAM_ID")
    private String teamID;

    @Column(name = "TEAM_DESC")
    private String teamDescription;

    @Column(name = "ENABLED")
    private String enabled;

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }

    public User getManager() {
        return Manager;
    }

    public void setManager(User manager) {
        Manager = manager;
    }

    public String getUserLevel() {
        return userLevel;
    }

    public void setUserLevel(String userLevel) {
        this.userLevel = userLevel;
    }

    public String getPrivilege() {
        return privilege;
    }

    public void setPrivilege(String privilege) {
        this.privilege = privilege;
    }

//    public AMLRiskConfig getAmlRiskConfig() {
//        return amlRiskConfig;
//    }
//
//    public void setAmlRiskConfig(AMLRiskConfig amlRiskConfig) {
//        this.amlRiskConfig = amlRiskConfig;
//    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getTeamID() {
        return teamID;
    }

    public void setTeamID(String teamID) {
        this.teamID = teamID;
    }

    public String getTeamDescription() {
        return teamDescription;
    }

    public void setTeamDescription(String teamDescription) {
        this.teamDescription = teamDescription;
    }

    @Override
    public String toString() {
        return Manager.getUsername();
    }
}
