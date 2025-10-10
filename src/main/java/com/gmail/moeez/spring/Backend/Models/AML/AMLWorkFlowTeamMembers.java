package com.gmail.moeez.spring.Backend.Models.AML;


import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "AML_WORKFLOW_TEAM_DETAIL")
public class AMLWorkFlowTeamMembers extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="AML_WRKFLW_TEAM_DET_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "AML_WRKFLW_TEAM_DET_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "AML_WRKFLW_TEAM_DET_SEQ")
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

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "WRKFLW_TEAM_ID", referencedColumnName = "ID")
    private AMLWorkFlowTeamInformation AMLWorkFlowTeamInformation;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "USER_ID")
    @ForeignKey(name = "amlWorkflowTeam_fk")
    private User DetailUser;


    @Column(name = "USER_LEVEL")
    private String DetailUserLevel;

    @Column(name = "PRIVILEGE_ID")
    private String DetailPrivilege;      //Multi select from AML_WORKFLOW_PRIVILEGE

    @Transient
    private List<AMLWorkFlowPrivilege> DetailPrivilegeList;      //Multi select from AML_WORKFLOW_PRIVILEGE

//    @Column(name = "AML_RISK_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AML_RISK_ID", referencedColumnName = "ID")
    private AMLRiskConfig DetailAmlRiskConfig;

//    @Column(name = "USER_NAME")
//    private String userName;

//    @Column(name = "PARENT")
//    private String parent;      //defined in same table;

    @Column(name = "ESC_EMAIL")
    private String DetailEmail;

    @Column(name = "ESC_PHONE")
    private String DetailPhone;

    @Column(name = "ENABLED")
    private String enabled;


//    @Column(name = "NO_CASES_PR_DAY")
//    private Long NumOfCasesPerDay;

    @Column(name = "NO_CASES_PR_DAY_TRAN")
    private Long NumOfCasesPerDayTran;

    @Column(name = "NO_CASES_PR_DAY_GRAY")
    private Long NumOfCasesPerDayGray;

    @Transient
    private String workflowCategory;

    public String getWorkflowCategory() {
        return workflowCategory;
    }

    public void setWorkflowCategory(String workflowCategory) {
        this.workflowCategory = workflowCategory;
    }

    public Long getNumOfCasesPerDayTran() {
        return NumOfCasesPerDayTran;
    }

    public void setNumOfCasesPerDayTran(Long numOfCasesPerDayTran) {
        NumOfCasesPerDayTran = numOfCasesPerDayTran;
    }

    public Long getNumOfCasesPerDayGray() {
        return NumOfCasesPerDayGray;
    }

    public void setNumOfCasesPerDayGray(Long numOfCasesPerDayGray) {
        NumOfCasesPerDayGray = numOfCasesPerDayGray;
    }

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }


    public AMLWorkFlowTeamInformation getAMLWorkFlowTeamInformation() {
        return AMLWorkFlowTeamInformation;
    }

    public void setAMLWorkFlowTeamInformation(AMLWorkFlowTeamInformation AMLWorkFlowTeamInformation) {
        this.AMLWorkFlowTeamInformation = AMLWorkFlowTeamInformation;
    }

    public User getDetailUser() {
        return DetailUser;
    }

    public void setDetailUser(User detailUser) {
        DetailUser = detailUser;
    }

    public String getDetailUserLevel() {
        return DetailUserLevel;
    }

    public void setDetailUserLevel(String detailUserLevel) {
        DetailUserLevel = detailUserLevel;
    }

    public String getDetailPrivilege() {
        return DetailPrivilege;
    }

    public void setDetailPrivilege(String detailPrivilege) {
        DetailPrivilege = detailPrivilege;
    }

    public AMLRiskConfig getDetailAmlRiskConfig() {
        return DetailAmlRiskConfig;
    }

    public void setDetailAmlRiskConfig(AMLRiskConfig detailAmlRiskConfig) {
        DetailAmlRiskConfig = detailAmlRiskConfig;
    }

    public String getDetailEmail() {
        return DetailEmail;
    }

    public void setDetailEmail(String detailEmail) {
        DetailEmail = detailEmail;
    }

    public String getDetailPhone() {
        return DetailPhone;
    }

    public void setDetailPhone(String detailPhone) {
        DetailPhone = detailPhone;
    }

    public List<AMLWorkFlowPrivilege> getDetailPrivilegeList() {
        return DetailPrivilegeList;
    }

    public void setDetailPrivilegeList(List<AMLWorkFlowPrivilege> detailPrivilegeList) {
        DetailPrivilegeList = detailPrivilegeList;
    }

    @Override
    public String toString() {
        return DetailUser + "";
    }
}
