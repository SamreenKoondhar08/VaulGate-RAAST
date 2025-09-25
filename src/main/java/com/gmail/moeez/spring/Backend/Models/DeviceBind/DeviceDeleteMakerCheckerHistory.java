
package com.gmail.moeez.spring.Backend.Models.DeviceBind;
// Added by hiba //

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@DynamicUpdate
@Table(name = "DEVICE_DELETE_MAKER_CHECKER_HISTORY")
public class DeviceDeleteMakerCheckerHistory {

    @Id
    @GeneratedValue(generator="DEVICE_DELETE_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "DEVICE_DELETE_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "DEVICE_BIND_ID_SEQ")
            })
    private Long id;

//    @Column(name = "CUSTOMER_ID")
//    private String customerID;
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "CUSTOMER_ID")
//    private MWCustomerSearchEntity customerId;
    @Column(name = "CUSTOMER_ID")
    private String customerID;

    @Column(name = "MOBILE_NO")
    private String mobileNo;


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

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "DEVICE_ID")
    private MWCustDeviceLog deviceId;
//    @Column(name="DEVICE_ID")
//    private Boolean device_bind_check;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

//    public MWCustomerSearchEntity getCustomerId() {
//        return customerId;
//    }
//
//    public void setCustomerId(MWCustomerSearchEntity customerId) {
//        this.customerId = customerId;
//    }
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

    public MWCustDeviceLog getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(MWCustDeviceLog deviceId) {
        this.deviceId = deviceId;
    }

    // Add the toString method
    @Override
    public String toString() {
        return "DeviceBindMakerCheckerHistory{" +
                "id=" + id +
                ", customerID='" + customerID + '\'' +
                ", mobileNo='" + mobileNo + '\'' +
                ", make_time=" + make_time +
                ", check_time=" + check_time +
                ", makerusername='" + makerusername + '\'' +
                ", checkerusername='" + checkerusername + '\'' +
                ", checkerstatus='" + checkerstatus + '\'' +
                ", maker_id='" + maker_id + '\'' +
                ", api_response='" + api_response + '\'' +

                '}';
    }
}
