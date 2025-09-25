package com.gmail.moeez.spring.Backend.Models.Biller;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.*;

import javax.persistence.*;
import javax.persistence.Entity;
import javax.persistence.ForeignKey;
import javax.persistence.Table;

/**
 * Created by Dawood on 3/18/2020.
 */
@Entity
@DynamicUpdate
@Table(name = "BILLER_CONFIG")
public class BillerConfiguration implements IEntity<Long> {
        @Id
        @GeneratedValue(generator="BILLER_ID_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "BILLER_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "BILLER_ID_SEQ")
                })
        private Long Id;

//        @ManyToOne(fetch = FetchType.LAZY)
//        @JoinColumn(name = "CHANNEL_ID", referencedColumnName = "CHANNEL_ID")
//        private ChannelUI channelID;

        @Column(name = "BILLER_ID")
        private String billerID;

        @Column(name = "BILLER_NAME")
        private String billerName;

//        @Column(name = "BILLER_DESC")
//        private String billerDesc;
//
//        @Column(name = "CDF_ACCOUNT_ID")
//        private String cdfAccountID;
//
//        @Column(name = "ACCOUNT_TYPE")
//        private String accountType;
//
//        @Column(name = "ACCOUNT_CURR")
//        private String accountCurrency;
//
//        @Column(name = "MAXIMUM_PAYMENT_AMOUNT")
//        private String maxPaymentAmount;
//
//        @Column(name = "MINIMUM_PAYMENT_AMOUNT")
//        private String minPaymentAmount;
//
//        @Column(name = "BILLER_STATUS")
//        private String billerStatus;
//
//        @Column(name = "BILLING_PERIOD_TYPE")
//        private String billingPeriodType;
//
//        @Column(name = "BILLING_PERIOD_COUNT")
//        private Integer billingPeriodCount;
//
//        @Column(name = "IS_ROOT")
//        private boolean isRoot;
//
//        @Column(name = "PARENT_ID")
//        private String parentID;
//
//        @ManyToOne(fetch = FetchType.EAGER)
//        @JoinColumn(name = "creator_user")
//        @org.hibernate.annotations.ForeignKey(name = "fine_user_fk")
//        private User creatorUser;
//
//        @Column(name = "CREATED_DATE")
//        private String createdDate;
//
//        @Column(name = "CREATED_TIME")
//        private String createdTime;
//
//        @Column(name = "HAS_WALLET")
//        private Boolean hasWallet;
//
//        @Column(name = "USD_ACCOUNT_ID")
//        private String usdAccountID;
//
////        @Column(name = "USER_ID")
////        private String userID;
//
//        @Column(name = "CONVERSION_RATE")
//        private String conversionRate;
//
//        @Column(name = "CONVERSION_CURRENCY")
//        private String conversionCurrency;
//
//        @Column(name = "APPLY_CONVERSION")
//        private Boolean applyConversion;
//
//        @Column(name = "CURRENCY_CONVERT_ALLOWED")
//        private Boolean currencyConvertAllowed;


        public BillerConfiguration()
        {}

        @Override
        public Long getId() {
            return Id;
        }

        @Override
        public void setId(Long Id) {
            Id = Id;
        }

//        public ChannelUI getChannelID() {
//            return channelID;
//        }
//
//        public void setChannelID(ChannelUI channelID) {
//            this.channelID = channelID;
//        }
//
        public String getBillerID() {
            return billerID;
        }

        public void setBillerID(String billerID) {
            this.billerID = billerID;
        }

        public String getBillerName() {
            return billerName;
        }

        public void setBillerName(String billerName) {
            this.billerName = billerName;
        }
//
//        public String getBillerDesc() {
//            return billerDesc;
//        }
//
//        public void setBillerDesc(String billerDesc) {
//            this.billerDesc = billerDesc;
//        }
//
//        public String getCdfAccountID() {
//            return cdfAccountID;
//        }
//
//        public void setCdfAccountID(String cdfAccountID) {
//            this.cdfAccountID = cdfAccountID;
//        }
//
//        public String getAccountType() {
//            return accountType;
//        }
//
//        public void setAccountType(String accountType) {
//            this.accountType = accountType;
//        }
//
//        public String getAccountCurrency() {
//            return accountCurrency;
//        }
//
//        public void setAccountCurrency(String accountCurrency) {
//            this.accountCurrency = accountCurrency;
//        }
//
//        public String getMaxPaymentAmount() {
//            return maxPaymentAmount;
//        }
//
//        public void setMaxPaymentAmount(String maxPaymentAmount) {
//            this.maxPaymentAmount = maxPaymentAmount;
//        }
//
//        public String getMinPaymentAmount() {
//            return minPaymentAmount;
//        }
//
//        public void setMinPaymentAmount(String minPaymentAmount) {
//            this.minPaymentAmount = minPaymentAmount;
//        }
//
//        public String getBillerStatus() {
//            return billerStatus;
//        }
//
//        public void setBillerStatus(String billerStatus) {
//            this.billerStatus = billerStatus;
//        }
//
//        public String getBillingPeriodType() {
//            return billingPeriodType;
//        }
//
//        public void setBillingPeriodType(String billingPeriodType) {
//            this.billingPeriodType = billingPeriodType;
//        }
//
//        public Integer getBillingPeriodCount() {
//            return billingPeriodCount;
//        }
//
//        public void setBillingPeriodCount(Integer billingPeriodCount) {
//            this.billingPeriodCount = billingPeriodCount;
//        }
//
//        public boolean isRoot() {
//            return isRoot;
//        }
//
//        public void setRoot(boolean root) {
//            isRoot = root;
//        }
//
//        public String getParentID() {
//            return parentID;
//        }
//
//        public void setParentID(String parentID) {
//            this.parentID = parentID;
//        }
//
//        public User getCreatorUser() {
//            return creatorUser;
//        }
//
//        public void setCreatorUser(User creatorUser) {
//            this.creatorUser = creatorUser;
//        }
//
//        public String getCreatedDate() {
//            return createdDate;
//        }
//
//        public void setCreatedDate(String createdDate) {
//            this.createdDate = createdDate;
//        }
//
//        public String getCreatedTime() {
//            return createdTime;
//        }
//
//        public void setCreatedTime(String createdTime) {
//            this.createdTime = createdTime;
//        }
//
//        public Boolean getHasWallet() {
//            return hasWallet;
//        }
//
//        public void setHasWallet(Boolean hasWallet) {
//            this.hasWallet = hasWallet;
//        }
//
//        public String getUsdAccountID() {
//            return usdAccountID;
//        }
//
//        public void setUsdAccountID(String usdAccountID) {
//            this.usdAccountID = usdAccountID;
//        }
//
////        public String getUserID() {
////            return userID;
////        }
////
////        public void setUserID(String userID) {
////            this.userID = userID;
////        }
//
//        public String getConversionRate() {
//            return conversionRate;
//        }
//
//        public void setConversionRate(String conversionRate) {
//            this.conversionRate = conversionRate;
//        }
//
//        public String getConversionCurrency() {
//            return conversionCurrency;
//        }
//
//        public void setConversionCurrency(String conversionCurrency) {
//            this.conversionCurrency = conversionCurrency;
//        }
//
//        public Boolean getApplyConversion() {
//            return applyConversion;
//        }
//
//        public void setApplyConversion(Boolean applyConversion) {
//            this.applyConversion = applyConversion;
//        }
//
//        public Boolean getCurrencyConvertAllowed() {
//            return currencyConvertAllowed;
//        }
//
//        public void setCurrencyConvertAllowed(Boolean currencyConvertAllowed) {
//            this.currencyConvertAllowed = currencyConvertAllowed;
//        }
}
