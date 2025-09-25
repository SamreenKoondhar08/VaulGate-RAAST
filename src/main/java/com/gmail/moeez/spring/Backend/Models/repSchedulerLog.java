package com.gmail.moeez.spring.Backend.Models;


import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "REPORTSCHED_LOG")
public class repSchedulerLog implements Serializable{      //extends BaseEntity<Long>

    @Id
    @GeneratedValue(generator="REPSCHED_LOG_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "REPSCHED_LOG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "01"),
            @org.hibernate.annotations.Parameter(name = "sequence_name", value = "REPSCHED_LOG_SEQ")
            })
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "REP_SCHEDID", referencedColumnName = "ID")
    private RepSchedulerDefinition repSchedulerDefinition;

    @Column(name = "REPORT_NAME")
    private String reportName;

    @Column(name = "REPORT_GENERATE_DATE")
    private String reportGenerateDate;

//    @Column(name = "REPORT_TYPE")
//    private String reportType;

    @Column(name = "NO_OF_RECORDS")
    private Long noOfRecords;

    @Column(name = "START_DATE_TIME")
    private String startDateTime;

    @Column(name = "END_DATE_TIME")
    private String endDateTime;

    @Column(name = "STATE")
    private String state;

    @Column(name = "STATE_DESCRIPTION")
    private String stateDecription;

    @Column(name = "DB_FAILURE_REASON")
    private String dbFailureReason;

    @Column(name = "DB_ERROR_CODE")
    private String dbErrorCode;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "FLOW_FAILURE_REASON")
    private String flowFailureReason;

    @Column(name = "IS_REPORT_GENERATED")
    private String isReportGenerated;

    @Column(name = "EXCEPTION")
    private String exception;

    @Transient
    private String reportGenerateDateDisplay;

//    public String getReportGenerateDateDisplay() {
//        if(this.reportGenerateDate!=null) {
//            if (this.getReportGenerateDate().length() == 14) {
//                return (new DateTime(Long.parseLong(this.getReportGenerateDate()))).toString();
//            }
//            if (this.getReportGenerateDate().length() == 8) {
//                return reportGenerateDate.substring(0,4)+"/"+ reportGenerateDate.substring(4,6)+"/"+reportGenerateDate.substring(6,8);
//            }
//        }
//        return this.reportGenerateDate;
//    }

    public void setReportGenerateDateDisplay(String reportGenerateDateDisplay) {
        this.reportGenerateDateDisplay = reportGenerateDateDisplay;
    }

    @Transient
    private String startDateTimeDisplay;

    @Transient
    private String endDateTimeDisplay;

    public void setStartDateTime(String startDateTime) {
        this.startDateTime = startDateTime;
    }

//    public String getStartDateTimeDisplay() {
//        if(this.startDateTime!=null) {
//            if (this.getStartDateTime().length() == 14) {
//                return (new DateTime(Long.parseLong(this.getStartDateTime()))).toString();
//            }
//        }
//        return this.startDateTime;
//    }

    public void setStartDateTimeDisplay(String startDateTimeDisplay) {
        this.startDateTimeDisplay = startDateTimeDisplay;
    }

//    public String getEndDateTimeDisplay() {
//        if(this.endDateTime!=null) {
//            if (this.getEndDateTime().length() == 14) {
//                return (new DateTime(Long.parseLong(this.getEndDateTime()))).toString();
//            }
//        }
//        return this.endDateTime;
//    }

    public void setEndDateTimeDisplay(String endDateTimeDisplay) {
        this.endDateTimeDisplay = endDateTimeDisplay;
    }

//    @Override
    public Long getId() {
        return id;
    }

//    @Override
    public void setId(Long id) {
    }

    public String getException() {
        return exception;
    }

    public void setException(String exception) {
        this.exception = exception;
    }

    public String getStartDateTime() {
        return startDateTime;
    }

    public RepSchedulerDefinition getRepSchedulerDefinition() {
        return repSchedulerDefinition;
    }

    public void setRepSchedulerDefinition(RepSchedulerDefinition repSchedulerDefinition) {
        this.repSchedulerDefinition = repSchedulerDefinition;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public String getReportGenerateDate() {
        return reportGenerateDate;
    }

    public void setReportGenerateDate(String reportGenerateDate) {
        this.reportGenerateDate = reportGenerateDate;
    }

//    public String getReportType() {
//        return reportType;
//    }
//
//    public void setReportType(String reportType) {
//        this.reportType = reportType;
//    }

    public Long getNoOfRecords() {
        return noOfRecords;
    }

    public void setNoOfRecords(Long noOfRecords) {
        this.noOfRecords = noOfRecords;
    }

    public String getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(String endDateTime) {
        this.endDateTime = endDateTime;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getStateDecription() {
        return stateDecription;
    }

    public void setStateDecription(String stateDecription) {
        this.stateDecription = stateDecription;
    }

    public String getDbFailureReason() {
        return dbFailureReason;
    }

    public void setDbFailureReason(String dbFailureReason) {
        this.dbFailureReason = dbFailureReason;
    }

    public String getDbErrorCode() {
        return dbErrorCode;
    }

    public void setDbErrorCode(String dbErrorCode) {
        this.dbErrorCode = dbErrorCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getFlowFailureReason() {
        return flowFailureReason;
    }

    public void setFlowFailureReason(String flowFailureReason) {
        this.flowFailureReason = flowFailureReason;
    }

    public String getIsReportGenerated() {
        return isReportGenerated;
    }

    public void setIsReportGenerated(String isReportGenerated) {
        this.isReportGenerated = isReportGenerated;
    }


    @Override
    public String toString() {
        return "Report: " + repSchedulerDefinition.getUserReportName() +
                ", GenerateDate: " + reportGenerateDate;
    }
}
