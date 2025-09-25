package com.gmail.moeez.spring.Backend.Models;

import org.hibernate.annotations.DynamicUpdate;
import org.springframework.util.StringUtils;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

//import org.apache.axis2.databinding.types.soapencoding.String;

@Entity
// It compares the current and the modified states of the entity.
//This means that @DynamicUpdate has a performance overhead associated with it.
// Therefore, we should only use it when it's actually required.
@DynamicUpdate      //
@Table(name = "REPORT_SCHEDULER_DEF")
public class RepSchedulerDefinition implements Serializable {       //extends BaseEntity<Long>

    @Id
    @GeneratedValue(generator="REP_SCHED_DEF_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "REP_SCHED_DEF_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "01"),
//                    @org.hibernate.annotations.Parameter(name = "initial_value", value = "616000"),
            @org.hibernate.annotations.Parameter(name = "sequence_name", value = "REP_SCHED_DEF_SEQ")
            })
    private Long id;

    public RepSchedulerDefinition() {
    }

    @Column(name = "UREPORT_ID" ) // , insertable = false, updatable = false
    private String userReportID;

    public String getUserReportID() {
        return userReportID;
    }

    public void setUserReportID(String userReportID) {
        this.userReportID = userReportID;
    }

    @Column(name = "UREPORT_NAME")
    private String userReportName;

    @Column(name = "DESCRIPTION")
    private String desc;

    @Column(name = "SCHEDULE_DATETIME")
    private String scheduleDT;

    @Transient
    private LocalDateTime scheduleLocalDateTime;

    @Transient
    private LocalDate schedulLocalDate;

    @Transient
    private LocalTime scheduleLocalTime;

    @Column(name = "EXPIRY_DATETIME")
    private String expiryTime;

    @Column(name = "CREATED_DATETIME")
    private String createdDateTime;

    @Column(name = "RE_OCCURING")
    private String reOccur;

    @Column(name = "IS_ACTIVE")
    private String isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "REPORT_FILE_NAME", referencedColumnName = "REPORT_FILE_NAME")
    private ReportInformation ReportInformation;

    @Column(name = "FROM_DATETIME")
    private String fromDate;

    @Column(name = "TO_DATETIME")
    private String toDate;

    public RepSchedulerDefinition(String userReportName, String scheduleDT) {
        this.userReportName = userReportName;
        this.scheduleDT = scheduleDT;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserReportName() {
        return userReportName;
    }

    public void setUserReportName(String userReportName) {
        this.userReportName = userReportName;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getScheduleDT() {
        return scheduleDT;
    }

    public void setScheduleDT(String scheduleDT) {
        this.scheduleDT = scheduleDT;
    }

    public String getExpiryTime() {
        return expiryTime;
    }

    public void setExpiryTime(String expiryTime) {
        this.expiryTime = expiryTime;
    }

    public String getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(String createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public String getReOccur() {
        return reOccur;
    }

    public void setReOccur(String reOccur) {
        this.reOccur = reOccur;
    }

    public String getIsActive() {
        return isActive;
    }

    public void setIsActive(String isActive) {
        this.isActive = isActive;
    }

    public ReportInformation getReportInformation() {
        return ReportInformation;
    }

    public void setReportInformation(ReportInformation ReportInformation) {
        this.ReportInformation = ReportInformation;
    }

    public String getFromDate() {
        return fromDate;
    }

    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    public String getToDate() {
        return toDate;
    }

    public void setToDate(String toDate) {
        this.toDate = toDate;
    }

    public LocalDateTime getScheduleLocalDateTime() {
        return getDateTimeTranDT(this.scheduleDT);
    }

    public void setScheduleLocalDateTime(LocalDateTime scheduleLocalDateTime) {
        this.scheduleLocalDateTime = scheduleLocalDateTime;
        this.scheduleDT = scheduleLocalDateTime.toString();
    }

    public LocalDateTime getDateTimeTranDT(String dateTime) {
        if(dateTime == null){return null;}
        if(dateTime.length()!=0 && dateTime.length()==14){
            return LocalDateTime.of(
                    Integer.parseInt(dateTime.substring(0,4))
                    , Integer.parseInt(dateTime.substring(4,6))
                    , Integer.parseInt(dateTime.substring(6,8))
                    , Integer.parseInt(dateTime.substring(8,10))
                    , Integer.parseInt(dateTime.substring(10,12))
                    , Integer.parseInt(dateTime.substring(12,14))
            );
        }
        return null;
    }

    public LocalDate getSchedulLocalDate() {
        return schedulLocalDate;
    }

    public void setSchedulLocalDate(LocalDate schedulLocalDate) {
        this.schedulLocalDate = schedulLocalDate;

//        if(schedulLocalDate != null && !StringUtils.isEmpty(this.scheduleDT)){
        if(schedulLocalDate != null ){
            this.scheduleDT = this.schedulLocalDate.toString().replaceAll("[^\\d.]", "");
            if(this.getScheduleLocalTime() != null){
                this.setScheduleLocalTime(this.scheduleLocalTime);
            }
        }
    }

    public LocalTime getScheduleLocalTime() {
        return scheduleLocalTime;
    }

    public void setScheduleLocalTime(LocalTime scheduleLocalTime) {
        this.scheduleLocalTime = scheduleLocalTime;

        if(!StringUtils.isEmpty(this.scheduleDT) && (this.scheduleDT.length() == 8)){
//            this.scheduleDT.concat(this.scheduleLocalTime.toString().replaceAll("[^\\d.]", ""));
            this.scheduleDT = this.scheduleDT + this.scheduleLocalTime.toString().replaceAll("[^\\d.]", "");
        }

        if(!StringUtils.isEmpty(this.scheduleDT) && this.scheduleDT.length() == 12){
            this.scheduleDT = this.scheduleDT + "00";
        }
    }

    @Override
    public String toString() {
        return userReportID +  " - "+ userReportName ;
    }

}
