
package com.gmail.moeez.spring.Backend.Models.DeviceBind;
// Added by hiba //

import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@DynamicUpdate
@Table(name = "DEVICE_BIND_MAKER_CHECKER_HISTORY")
public class DeviceBindMakerCheckerHistory {

    @Id
    @GeneratedValue(generator="DEVICE_BIND_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "DEVICE_BIND_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "DEVICE_BIND_ID_SEQ")
            })
    private Long id;

    @Column(name = "CUSTOMER_ID")
    private String customerID;

    @Column(name = "MOBILE_NO")
    private String mobileNo;

    @Column(name = "REASON")
    private String reason;

    @Column(name = "MAKE_TIME", columnDefinition = "TIMESTAMP")
    private LocalDateTime make_time;


    @Column(name = "CHECK_TIME", columnDefinition = "TIMESTAMP")
    private LocalDateTime check_time;

    @Column(name = "MAKER_USER")
    private String makerusername;


    @Column(name = "CHECKER_USER")
    private String checkerusername;

    @Column(name = "CHECKER_STATUS")
    private String checkerstatus;

    @Column(name = "MAKER_ID")
    private String maker_id;


    @Column(name="API_RESPONSE")
    private String api_response;


    @Column(name="COMMENTS")
    private String comment;

    @Column(name="DEVICE_BIND_CHECK")
    private Boolean device_bind_check;

    @Column(name="GLOBAL_DEVICE_BIND_CHECK")
    private Boolean global_device_bind_check;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getMake_time() {
        return make_time;
    }

    public void setMake_time(LocalDateTime make_time) {
        this.make_time = make_time;
    }

    public LocalDateTime getCheck_time() {
        return check_time;
    }

    public void setCheck_time(LocalDateTime check_time) {
        this.check_time = check_time;
    }


    public String getMakerusername() {
        return makerusername;
    }

    public void setMakerusername(String makerusername) {
        this.makerusername = makerusername;
    }

    public String getCheckerusername() {
        return checkerusername;
    }

    public void setCheckerusername(String checkerusername) {
        this.checkerusername = checkerusername;
    }

    public String getCheckerstatus() {
        return checkerstatus;
    }

    public void setCheckerstatus(String checkerstatus) {
        this.checkerstatus = checkerstatus;
    }

    public String getMaker_id() {
        return maker_id;
    }

    public void setMaker_id(String maker_id) {
        this.maker_id = maker_id;
    }

    public String getApi_response() {
        return api_response;
    }

    public void setApi_response(String api_response) {
        this.api_response = api_response;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Boolean getDeviceBindCheck() {
        return device_bind_check;
    }

    public void setDeviceBindCheck(Boolean device_bind_check) {
        this.device_bind_check = device_bind_check;
    }

    public Boolean getGlobalDeviceBindCheck() {
        return global_device_bind_check;
    }

    public void setGlobalBindCheck(Boolean global_device_bind_check) {
        this.global_device_bind_check = global_device_bind_check;
    }

    // Add the toString method
    @Override
    public String toString() {
        return "DeviceBindMakerCheckerHistory{" +
                "id=" + id +
                ", customerID='" + customerID + '\'' +
                ", mobileNo='" + mobileNo + '\'' +
                ", reason='" + reason + '\'' +
                ", make_time=" + make_time +
                ", check_time=" + check_time +
                ", makerusername='" + makerusername + '\'' +
                ", checkerusername='" + checkerusername + '\'' +
                ", checkerstatus='" + checkerstatus + '\'' +
                ", maker_id='" + maker_id + '\'' +
                ", api_response='" + api_response + '\'' +
                ", comment='" + comment + '\'' +
                ", device_bind_check=" + device_bind_check +
                ", global_device_bind_check=" + global_device_bind_check +
                '}';
    }
}
