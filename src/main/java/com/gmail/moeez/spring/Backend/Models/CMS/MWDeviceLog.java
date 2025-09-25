package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;

import javax.persistence.*;

@Entity
@Table(name = "mw_cust_devc_log")
public class MWDeviceLog implements IEntity<Long> {
        @Id
        @GeneratedValue(generator="MW_CUSTDVCDATA_ID_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "MW_CUSTDVCDATA_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MW_CUSTDVCDATA_ID_SEQ")
                })
        private Long id;

        @Column(name = "DEVICE_ID")
        private String deviceid;

        @Column(name = "DEVICE_MODEL")
        private String devicemodel;

        @Column(name = "OPERATING_SYSTEM")
        private String operatingsystem;

        @Column(name = "SCREEN_RESOLUTION")
        private String screenresolution;

        @Column(name = "IS_ROOTED")
        private Boolean isrooted;

        @Column(name = "BASE_INTEGRITY")
        private Boolean baseintegrity;

        @Column(name = "CTS_PROFILE")
        private Boolean ctsprofile;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "CUSTOMER")
        @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//        @ForeignKey(name="DVC_CUST_FK")
        private MWCustomer customer;

        @Column(name = "FIREBASETOKEN")
        private String firebasetoken;

        @Override
        public Long getId() {
            return id;
        }
        @Override
        public void setId(Long id) {
            this.id = id;
        }
        public String getDeviceid() {
            return deviceid;
        }
        public void setDeviceid(String deviceid) {
            this.deviceid = deviceid;
        }
        public String getDevicemodel() {
            return devicemodel;
        }
        public void setDevicemodel(String devicemodel) {
            this.devicemodel = devicemodel;
        }
        public String getOperatingsystem() {
            return operatingsystem;
        }
        public void setOperatingsystem(String operatingsystem) {
            this.operatingsystem = operatingsystem;
        }
        public String getScreenresolution() {
            return screenresolution;
        }
        public void setScreenresolution(String screenresolution) {
            this.screenresolution = screenresolution;
        }
        public Boolean getIsrooted() {
            return isrooted;
        }
        public void setIsrooted(Boolean isrooted) {
            this.isrooted = isrooted;
        }
        public Boolean getBaseintegrity() {
            return baseintegrity;
        }
        public void setBaseintegrity(Boolean baseintegrity) {
            this.baseintegrity = baseintegrity;
        }
        public Boolean getCtsprofile() {
            return ctsprofile;
        }
        public void setCtsprofile(Boolean ctsprofile) {
            this.ctsprofile = ctsprofile;
        }
        public MWCustomer getCustomer() {
            return customer;
        }
        public void setCustomer(MWCustomer customer) {
            this.customer = customer;
        }
        public String getFirebasetoken() {
            return firebasetoken;
        }
        public void setFirebasetoken(String firebasetoken) {
            this.firebasetoken = firebasetoken;
        }
}
