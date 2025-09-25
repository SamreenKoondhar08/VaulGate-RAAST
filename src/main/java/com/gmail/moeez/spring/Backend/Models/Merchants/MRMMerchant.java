package com.gmail.moeez.spring.Backend.Models.Merchants;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.contact.City;
import com.gmail.moeez.spring.Backend.Models.contact.Country;
import com.gmail.moeez.spring.Backend.Models.contact.State;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.*;
import org.springframework.data.repository.cdi.Eager;

import javax.persistence.*;
import javax.persistence.Entity;
import javax.persistence.ForeignKey;
import javax.persistence.Table;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;

/**
 * Created by Dawood on 3/5/2020.
 */

@Entity
@DynamicUpdate
@Table(name = "MRM_MERCHANT")
public class MRMMerchant implements IEntity<Long> {
        @Id
        @GeneratedValue(generator="MRM_MERCHANT_ID_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "MRM_MERCHANT_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MRM_MERCHANT_ID_SEQ")
                })
        private Long id;

        @Column(name = "MERCHANT_ID")
        private String merchantID;

        @Column(name = "MERCHANT_NAME")
        private String merchantName;

        @Column(name = "LEGAL_NAME")
        private String legalName;

        @Column(name = "ACCOUNT_TITLE")
        private String accountTitle;

        @Column(name = "ACCOUNT_TYPE")
        private String accountType;

        @Column(name = "ACCOUNT_NO")
        private String accountNumber;

        @Column(name = "PAYMENT_MODE")
        private String paymentMode;

        @Column(name = "MERCHANT_TYPE")
        private String merchantType;

        @Column(name = "STATUS")
        private String status;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "category")
        private MerchantCategory merchantCategory;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "sett_bank")
        private MRMSettlementBank settBank;

        @Column(name = "sett_period")
        private String settPeriod;


        @Column(name = "sett_type")
        private String settType;

        @Column(name = "sett_duration")
        private String settDuration;


        @Column(name = "ADDRESS")
        private String address;

        @Column(name = "CONTACT_NO")
        private String contactNumber;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "CITY")
        @org.hibernate.annotations.ForeignKey(name = "mrm_merchant_city_fk")
        private City city;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "STATE")
        @org.hibernate.annotations.ForeignKey(name = "mrm_merchant_state_fk")
        private State state;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "COUNTRY")
        @org.hibernate.annotations.ForeignKey(name = "mrm_merchant_state_fk")
        private Country country;

        @Column(name = "PARENT_MERCHANT_ID")
        private String parentMerchantId;

//    @Column(name = "CONTRACT_START_DATE")
//    private String contractStartDate;
//
//    @Column(name = "CONTRACT_END_DATE")
//    private String contractEndDate;

//        @Embedded
//        @AttributeOverrides({
//                @AttributeOverride(name = "startDate.date", column = @Column(name = "contract_start_date")),
//                @AttributeOverride(name = "endDate.date", column = @Column(name = "contract_end_date")),
//                @AttributeOverride(name = "contractNumber", column = @Column(name = "contract_num"))})
//        protected Contract contract;
//
//        public Contract getContract() {
//            return contract;
//        }
//
//        public void setContract(Contract contract) {
//            this.contract = contract;
//        }

        @Column(name = "CONTRACT_START_DATE")
        private String contractStartDate;

        @Column(name = "CONTRACT_END_DATE")
        private String contractEndDate;

        @Column(name = "CONTRACT_NUM")
        private String contractNumber;


        @Column(name = "CREATION_DATE")
        private String createdDate;

//        //@Column(name = "CREATED_TIME")
//        private String createdTime;

        @Column(name = "UPDATED_DATE")
        private String updatedDate;

        @Column(name = "UPDATED_TIME")
        private String updatedTime;

        @Column(name = "MCC_STATUS")
        private String mccStatus;

        @Column(name = "MCC_COMMENTS")
        private String mccComments;

        @Column(name = "IS_ONLINE")
        private String isOnline;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "creator_user")
        @org.hibernate.annotations.ForeignKey(name = "fine_user_fk")
        private User creatorUser;

        @Transient
        private String maskAccountNumber;

        @Transient
        private String maskContactNumber;

        @Override
        public Long getId() {
            return this.id;
        }

        @Override
        public void setId(Long id) {
            this.id = id;
        }

        public String getMerchantID() {
            return merchantID;
        }

        public void setMerchantID(String merchantID) {
            this.merchantID = merchantID;
        }

        public String getMerchantName() {
            return merchantName;
        }

        public void setMerchantName(String merchantName) {
            this.merchantName = merchantName;
        }

        public String getLegalName() {
            return legalName;
        }

        public void setLegalName(String legalName) {
            this.legalName = legalName;
        }

        public String getAccountTitle() {
            return accountTitle;
        }

        public void setAccountTitle(String accountTitle) {
            this.accountTitle = accountTitle;
        }

        public String getAccountType() {
            return accountType;
        }

        public void setAccountType(String accountType) {
            this.accountType = accountType;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public void setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
        }

        public String getPaymentMode() {
            return paymentMode;
        }

        public void setPaymentMode(String paymentMode) {
            this.paymentMode = paymentMode;
        }

        public String getMerchantType() {
            return merchantType;
        }

        public void setMerchantType(String merchantType) {
            this.merchantType = merchantType;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public MerchantCategory getMerchantCategory() {
            return merchantCategory;
        }

        public void setMerchantCategory(MerchantCategory merchantCategory) {
            this.merchantCategory = merchantCategory;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getContactNumber() {
            return contactNumber;
        }

        public void setContactNumber(String contactNumber) {
            this.contactNumber = contactNumber;
        }

        public City getCity() {
            return city;
        }

        public void setCity(City city) {
            this.city = city;
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            this.state = state;
        }

        public Country getCountry() {
            return country;
        }

        public void setCountry(Country country) {
            this.country = country;
        }

        public String getParentMerchantId() {
            return parentMerchantId;
        }

        public void setParentMerchantId(String parentMerchantId) {
            this.parentMerchantId = parentMerchantId;
        }
//    public String getContractStartDate() {
//        return contractStartDate;
//    }
//
//    public void setContractStartDate(String contractStartDate) {
//        this.contractStartDate = contractStartDate;
//    }
//
//    public String getContractEndDate() {
//        return contractEndDate;
//    }
//
//    public void setContractEndDate(String contractEndDate) {
//        this.contractEndDate = contractEndDate;
//    }

        public String getCreatedDate() {

            String convertedDate = "";

            SimpleDateFormat parser = new SimpleDateFormat("yyyyMMdd");
            SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yy");
            try {
                convertedDate = formatter.format(parser.parse(createdDate));
            } catch (ParseException e) {
                e.printStackTrace();
            }

            return convertedDate;
        }

        public void setCreatedDate(String createdDate) {
            this.createdDate = createdDate;
        }

//        public String getCreatedTime() {
//            return createdTime;
//        }
//
//        public void setCreatedTime(String createdTime) {
//            this.createdTime = createdTime;
//        }

//        public String getUpdatedDate() {
//
//            String convertedDate = "";
//
//            if(Util.hasText(updatedDate)) {
//                SimpleDateFormat parser = new SimpleDateFormat("yyyyMMdd");
//                SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yy");
//                try {
//                    convertedDate = formatter.format(parser.parse(updatedDate));
//                } catch (ParseException e) {
//                    e.printStackTrace();
//                }
//            }
//
//            return convertedDate;
//        }
//
//        public void setUpdatedDate(String updatedDate) {
//            this.updatedDate = updatedDate;
//        }

        public String getUpdatedTime() {
            return updatedTime;
        }

        public void setUpdatedTime(String updatedTime) {
            this.updatedTime = updatedTime;
        }

        public String getMccStatus() {
            return mccStatus;
        }

        public void setMccStatus(String mccStatus) {
            this.mccStatus = mccStatus;
        }

        public String getMccComments() {
            return mccComments;
        }

        public void setMccComments(String mccComments) {
            this.mccComments = mccComments;
        }

        public String getIsOnline() {
            return isOnline;
        }

        public void setIsOnline(String isOnline) {
            this.isOnline = isOnline;
        }

        public MRMSettlementBank getSettBank() {
            return settBank;
        }

        public void setSettBank(MRMSettlementBank settBank) {
            this.settBank = settBank;
        }

        public String getSettPeriod() {
            return settPeriod;
        }

        public void setSettPeriod(String settPeriod) {
            this.settPeriod = settPeriod;
        }

        public String getSettType() {
            return settType;
        }

        public void setSettType(String settType) {
            this.settType = settType;
        }

        public String getSettDuration() {
            return settDuration;
        }

        public void setSettDuration(String settDuration) {
            this.settDuration = settDuration;
        }

        public String getMaskAccountNumber() {
            return maskAccountNumber;
        }

        public void setMaskAccountNumber(String maskAccountNumber) {
            this.maskAccountNumber = maskAccountNumber;
        }

        public String getMaskContactNumber() {
            return maskContactNumber;
        }

        public void setMaskContactNumber(String maskContactNumber) {
            this.maskContactNumber = maskContactNumber;
        }

        public User getCreatorUser() {
            return creatorUser;
        }

        public void setCreatorUser(User creatorUser) {
            this.creatorUser = creatorUser;
        }

        public String getContractStartDate() {
            return contractStartDate;
        }

        public void setContractStartDate(String contractStartDate) {
            this.contractStartDate = contractStartDate;
        }

        public String getContractEndDate() {
            return contractEndDate;
        }

        public void setContractEndDate(String contractEndDate) {
            this.contractEndDate = contractEndDate;
        }

        public String getContractNumber() {
            return contractNumber;
        }

        public void setContractNumber(String contractNumber) {
            this.contractNumber = contractNumber;
        }

        public String getUpdatedDate() {
            return updatedDate;
        }

        public void setUpdatedDate(String updatedDate) {
            this.updatedDate = updatedDate;
        }

        @Override
            public String toString() {
                return merchantName;
            }
        }
