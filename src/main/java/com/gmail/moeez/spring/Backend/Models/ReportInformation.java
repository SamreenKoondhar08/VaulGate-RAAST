package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.io.Serializable;

//import org.apache.axis2.databinding.types.soapencoding.String;

@Entity
@DynamicUpdate
@Table(name = "REPORT_INFO")
//public class ReportInformation implements Serializable{       //extends BaseEntity<Long>
public class ReportInformation extends BaseEntity<Long>
{
    @Id
    @GeneratedValue(generator="REPORT_INFO_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "REPORT_INFO_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "50"),
//                    @org.hibernate.annotations.Parameter(name = "initial_value", value = "616000"),
            @org.hibernate.annotations.Parameter(name = "sequence_name", value = "REPORT_INFO_SEQ")
            })
    private Long id;


    @Column(name = "REPORT_NAME" ) // , insertable = false, updatable = false
    private String reportName;

    @Column(name = "REPORT_FILE_NAME")
    private String reportFileName;

    @Column(name = "REPORT_DETAIL")
    private String reportDetail;

    @Column(name = "TXTPDFXLS_SIGNAL")
    private String txtpdfxlsSignal;

    @Column(name = "REPORT_FILE_LOCATION")
    private String reportFileLocation;

    @Column(name = "RPTLOC_BULK")
    private String jasperFileLocation;

    @Column(name = "REPORT_SPNAME")
    private String spName;

    @Column(name = "SFTP_FILE_LOCATION")
    private String sftpLocation;

    @Column(name = "REPORT_SCHEDULE_TIME")
    private String reportScheduleTime;

    @Column(name = "REPORT_FILE_EXT")
    private String reportFileExt;

    @Column(name = "CREATE_DATE")
    private String createdDate;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public String getReportFileName() {
        return reportFileName;
    }

    public void setReportFileName(String reportFileName) {
        this.reportFileName = reportFileName;
    }

    public String getReportDetail() {
        return reportDetail;
    }

    public void setReportDetail(String reportDetail) {
        this.reportDetail = reportDetail;
    }

    public String getTxtpdfxlsSignal() {
        return txtpdfxlsSignal;
    }

    public void setTxtpdfxlsSignal(String txtpdfxlsSignal) {
        this.txtpdfxlsSignal = txtpdfxlsSignal;
    }

    public String getReportFileLocation() {
        return reportFileLocation;
    }

    public void setReportFileLocation(String reportFileLocation) {
        this.reportFileLocation = reportFileLocation;
    }

    public String getJasperFileLocation() {
        return jasperFileLocation;
    }

    public void setJasperFileLocation(String jasperFileLocation) {
        this.jasperFileLocation = jasperFileLocation;
    }

    public String getSpName() {
        return spName;
    }

    public void setSpName(String spName) {
        this.spName = spName;
    }

    public String getSftpLocation() {
        return sftpLocation;
    }

    public void setSftpLocation(String sftpLocation) {
        this.sftpLocation = sftpLocation;
    }

    public String getReportScheduleTime(){ return reportScheduleTime;}

    public void setReportScheduleTime(String reportScheduleTime){ this.reportScheduleTime = reportScheduleTime;}

    public String getReportFileExt(){ return reportFileExt;}

    public void setReportFileExt(String reportFileExt){ this.reportFileExt = reportFileExt;}

    public String getReportCreateDate(){ return createdDate;}

    public void setReportCreateDate(String createdDate){ this.createdDate = createdDate;}


    @Override
    public String toString() {
        return reportName ;
    }
}
