package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "MV_MW_CUST_DEVC_SESS_LOG")


public class MWCustomerDeviceSessionLog implements IEntity<Long> {
        @Id
        @GeneratedValue(generator="MW_CUSTDVCSESS_ID_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "MW_CUSTDVCSESS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MW_CUSTDVCSESS_ID_SEQ")
                })
        private Long id;

        @Column(name = "TOKEN")
        private String token;

        @Column(name = "CREATE_DATE_TIME")
        private Long createdatetime;

        @Column(name = "EXPIRE_DATE_TIME_DT")
        //private Long expiredatetime;
        private Date expiredatetime;

        @Column(name = "IS_EXPIRED")
        private Boolean isExpired;   //private Date expireDate; Raza will update This

        @Column(name = "MANUAL_EXP_DATETIME")
        private Long manualexpiredate;   //private Date expireDate; Raza will update This

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "DEVICE")
        @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//        @ForeignKey(name="TOKEN_DVC_FK")
        private MWDeviceLog device;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "CUSTOMER")
        @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//        @ForeignKey(name="TOKEN_DVC_FK")
        private MWCustomer customer;

        @Override
        public Long getId() {
            return id;
        }
        @Override
        public void setId(Long id) {
            this.id = id;
        }
        public String getToken() {
            return token;
        }
        public void setToken(String token) {
            this.token = token;
        }
        public Long getCreatedatetime() {
            return createdatetime;
        }
        public void setCreatedatetime(Long createdatetime) {
            this.createdatetime = createdatetime;
        }
        public Date getExpiredatetime() {
            return expiredatetime;
        }
        public void setExpiredatetime(Date expiredatetime) {
            this.expiredatetime = expiredatetime;
        }
        public MWDeviceLog getDevice() {
            return device;
        }
        public void setDevice(MWDeviceLog device) {
            this.device = device;
        }
        public Boolean getExpired() {
            return isExpired;
        }
        public void setExpired(Boolean expired) {
            isExpired = expired;
        }
        public Long getManualexpiredate() {
            return manualexpiredate;
        }
        public void setManualexpiredate(Long manualexpiredate) {
            this.manualexpiredate = manualexpiredate;
        }
        public MWCustomer getCustomer() {
            return customer;
        }
        public void setCustomer(MWCustomer customer) {
            this.customer = customer;
        }
}
