package com.gmail.moeez.spring.Backend.Models;


import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;


import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "mw_cust_devc_bind_log")
public class MWCustDeviceBindLog implements IEntity<Long> {

    //Table has more columns, currently defined only that are used
    @Id
    private Long id;

    @Column(name = "STATUS")
    private String status;


//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "CUSTOMER")
//    private MWCustomer customerId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CUSTOMER")
    private MWCustomerSearchEntity customerId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "DEVICE")
    private MWCustDeviceLog deviceId;

//    @Column(name = "DEVICE")
//    private String deviceId;

    @Column(name = "CREATE_DATE")
    private LocalDate createDate;

    @Column(name = "LAST_UPDATE_DATE")
    private LocalDate updateDate;


    @Column(name = "REASON")
    private String reason;


    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public MWCustomerSearchEntity getCustomerId() {
        return customerId;
    }

    public void setCustomerId(MWCustomerSearchEntity customerId) {
        this.customerId = customerId;
    }

    public MWCustDeviceLog getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(MWCustDeviceLog deviceId) {
        this.deviceId = deviceId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDeviceModel() {
        return deviceId != null ? deviceId.getDeviceModel() : null;
    }

    public Long getDeviceIdValue() {
        return deviceId != null ? deviceId.getId() : null;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDate getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDate createDate) {
        this.createDate = createDate;
    }

    public LocalDate getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(LocalDate updateDate) {
        this.updateDate = updateDate;
    }

    @Override
    public String toString() {
        return "MWCustDeviceBindLog{" +
                "id=" + id +
                ", status='" + status + '\'' +
                ", customerId=" + (customerId != null ? customerId.getId() : null) +
                ", deviceId=" + (deviceId != null ? deviceId.getId() : null) +
                ", createDate='" + createDate + '\'' +
                ", updateDate='" + updateDate + '\'' +
                '}';
    }

}
