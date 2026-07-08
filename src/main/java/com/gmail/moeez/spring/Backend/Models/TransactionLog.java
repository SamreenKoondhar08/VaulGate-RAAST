package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerDeviceSessionLog;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.util.Date;

/**
 * Created by HP on 10/01/2019.
 */

@Entity
@DynamicUpdate
@Table(name = "WS_LOG")
public class TransactionLog extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="WSLOG_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "WSLOG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "WSLOG_SEQ")
            })
    private Long id;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    //////////////////////////////////////////////////////////////////////////////////
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "SECURITY_PARAMS")
    private WebServiceSecurityParameters webServiceSecurityParameters;

//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "CDFACCTID", referencedColumnName = "ACCT_ID")
//    private CMSWallet CDFAccountId;
//
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "USDACCTID", referencedColumnName = "ACCT_ID")
//    private CMSWallet USDAccountId;

    @Column(name = "CDFACCTID")
    private String CDFAccountId;

    @Column(name = "USDACCTID")
    private String USDAccountId;

    //////////////////////////////////////////////////////////////////////////////////
//    Moeez Edited, Dated: 11th July 2019
    @Column(name = "FRM_RESP_CODE")
    private String FRMResponseCode;

    @Column(name = "FRM_RULE_CAT")
    private String FRMRuleCategory;

    @Column(name = "FRM_RULE_NAME")
    private String FRMRuleName;

    @Column(name = "FRM_RULE_DETAIL")
    private String FRMRuleDetail;

    @Column(name = "SERVICENAME")
    private String serviceName;

    @Column(name = "API_NAME")
    private String apiName;

//    @Column(name = "NAYAPAYID")
//    private String nayapayID;

    @Column(name = "ACCOUNTNUMBER")
    private String accountNumber;

    @Column(name = "AMOUNTTRAN")
    private String amountTran;

    @Column(name = "CHARGEFLAG")
    private String chargeFlag;

    @Column(name = "MOBILENUMBER")
    private String mobileNumber;

    @Column(name = "CNIC")
    private String cnic;

    @Column(name = "SRCACCOUNT")
    private String srcAccount;

    @Column(name = "SRCACCOUNTCODE")
    private String srcAccountCode;

    @Column(name = "SRCACCOUNTCURRENCY")
    private String srcAccCurrency;

    @Column(name = "DESTMOBILENUMBER")
    private String destMobileNumber;

    @Column(name = "DESTACCOUNT")
    private String destAccount;

    @Column(name = "DESTACCOUNTCODE")
    private String destAccCode;

    @Column(name = "DESTACCOUNTCURRENCY")
    private String destAccCurrency;

    @Column(name = "TXNREFNUM")
    private String txnRefNumber;

    @Column(name = "MOTHERNAME")
    private String motherName;

    @Column(name = "DATEOFBIRTH")
    private String dOB;

    @Column(name = "WALLETCURRENCY")
    private String walletCurrency;

    @Column(name = "TRANSDATETIME")
    private String tranDateTime;

    @Column(name = "BANKCODE")
    private String bankCode;

    @Column(name = "BANKNAME")
    private String bankName;

    @Column(name = "OTP")
    private String oTP;

    @Column(name = "MPIN")
    private String mPIN;

    @Column(name = "SRCSETTLEACCOUNT")
    private String srcSettleAcc;

    @Column(name = "DESTSETTLEACCOUNT")
    private String destSettleAcc;

    @Column(name = "PINDATA")
    private String PINData;

    @Column(name = "OLDPINDATA")
    private String oldPINData;

    @Column(name = "NEWPINDATA")
    private String newPINData;

    @Column(name = "ENCRYPTEDKEY")
    private String encryptedKey;

    @Column(name = "BIOMETRICDATA")
    private String bioMetricData;


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESPCODE", referencedColumnName = "CODE")
    private SwitchRespCodes respCode;
//    @JoinColumn(name = "RESPCODE")
//    private SwitchRespCodes respCode;

    @Column(name = "ACCOUNTCURRENCY")
    private String accCurrency;

    @Column(name = "WALLETACCOUNT")
    private String walletAcc;

    @Column(name = "CNICPICTUREFRONT")
    private String cnicPictureFront;

    @Column(name = "CUSTOMERPICTURE")
    private String custPicture;

    @Column(name = "CNICPICTUREBACK")
    private String cnicPictureBack;

    @Column(name = "CNICEXPIRY")
    private String cnicExpiry;

    @Column(name = "PLACEOFBIRTH")
    private String placeOB;

    @Column(name = "PROVINCE")
    private String province;

    @Column(name = "TELECOMSP")
    private String telecomSP;

    @Column(name = "FATHERNAME")
    private String fatherName;

    @Column(name = "DESTBANKCODE")
    private String destBankCode;

//    @Column(name = "DESTNAYAPAYID")
//    private String destNayapayID;

    @Column(name = "SRCAMOUNTCHARGE")
    private String srcAmountCharge;

    @Column(name = "DESTAMOUNTCHARGE")
    private String destAmountCharge;

    @Column(name = "ORIG_DATA_ELEMENT")
    private String origDataElement;

    @Column(name = "ACCOUNTCODE")
    private String accCode;

    @Column(name = "ATMID")
    private String atmID;

    @Column(name = "CUSTOMERNAME")
    private String custName;

    @Column(name = "COREBANKCODE")
    private String coreBankCode;

    @Column(name = "COREACCOUNT")
    private String coreAccount;

    @Column(name = "COREACCOUNTCURRENCY")
    private String coreAccCurrency;

    @Column(name = "CARDNUMBER")
    private String cardNumber;

    @Column(name = "CARDPINDATA")
    private String cardPINData;

    @Column(name = "ENABLEFLAG")
    private String enableFlag;

    @Column(name = "MERCHANTID")
    private String merchantID;

    @Column(name = "DAILYLIMIT")
    private String dailyLimit;

    @Column(name = "MONTHLYLIMIT")
    private String monthlyLimit;

    @Column(name = "YEARLYLIMIT")
    private String yearlyLimit;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "STAN")
    private String stan;

    @Column(name = "RRN")
    private String rrn;

    @Column(name = "USERID")
    private String userID;

    @Column(name = "TRANCURRENCY")
    private String tranCurrency;

//    @Column(name = "CHANNELID")
//    private String channelID;

    //Moeez Edited: Channel_ID Field values are used in ws_log rather than Hibernate id of network_info
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CHANNELID", referencedColumnName = "CHANNEL_ID")
    private ChannelUI channel;

    @Column(name = "ALLOWED")
    private String allowed;

    @Column(name = "DELETETYPE")
    private String deleteType;

    @Column(name = "COMMENTS")
    private String comments;

    @Column(name = "ACCTID")
    private String accID;

    @Column(name = "ACCT_ALIAS")
    private String accAlias;

    @Column(name = "ISPRIMARY")
    private String isPrimary;

    @Column(name = "AVAILLIMIT")
    private String availLimit;

    @Column(name = "AVAILLIMITFREQ")
    private String availLimitFreq;

    @Column(name = "ACCTLIMIT")
    private String accLimit;

    @Column(name = "ACCTBALANCE")
    private String accBalance;

    @Column(name = "STATE")
    private String state;

    @Column(name = "BILLER_NAME")
    private String billerName;

//    @Column(name = "NAYAPAYCHARGES")
//    private String nayapayCharges;

    @Column(name = "DESTUSERID")
    private String destUserID;

    @Column(name = "ADDRESS")
    private String address;

    @Column(name = "CITY")
    private String city;

    @Column(name = "COUNTRY")
    private String country;

    @Column(name = "ADVANCEFLAG")
    private String advanceFlag;

    @Column(name = "SECONDARYNUMBER")
    private String secondaryNum;

    @Column(name = "ACTIVATIONTIME")
    private String activationTime;

    @Column(name = "REQUESTTIME")
    private String requestTime;

    @Column(name = "USERTOKEN")
    private String userToken;

    @Column(name = "INOUTFILTER")
    private String inOutFilter;

    @Column(name = "TYPEFILTER")
    private String typeFilter;

    @Column(name = "SEARCHTEXT")
    private String searchText;

    @Column(name = "USERNAME")
    private String userName;

    @Column(name = "GPSLATITUDE")
    private String gpsLatitude;

    @Column(name = "GPSLONGITUDE")
    private String gpsLongtitude;

    @Column(name = "MERCHANTNAME")
    private String merchantName;

    @Column(name = "MERCHANTCATEGORYID")
    private String mercCatID;

    @Column(name = "TRUSTEDFLAG")
    private String trustedFlag;

    @Column(name = "PHONENUMBER")
    private String phoneNumber;

    @Column(name = "TRANSACTIONLIMIT")
    private String tranLimit;

    @Column(name = "CATEGORYNAME")
    private String catName;

    @Column(name = "MERCHANTSTATE")
    private String merchantState;

    @Column(name = "MERCHANTENABLED")
    private String merchantEnabled;

    @Column(name = "MERCHANTBLOCKED")
    private String merchantBlocked;

    @Column(name = "MINIMUMAMOUNT")
    private String minAmount;

    @Column(name = "MAXIMUMAMOUNT")
    private String maxAmount;

    @Column(name = "SOURCECHARGETYPE")
    private String srcChargeType;

    @Column(name = "DESTINATIONCHARGPE")
    private String destCharge;

    @Column(name = "CONSUMERNO")
    private String consumerNum;

    @Column(name = "UTILCOMPANYID")
    private String utilCompanyID;

    @Column(name = "CONSUMERDETAIL")
    private String consumerDetail;

    @Column(name = "BILLSTATUS")
    private String billStatus;

    @Column(name = "DUEDATE")
    private String dueDate;

    @Column(name = "AMTWITHINDUEDATE")
    private String amtWithinDueDate;

    @Column(name = "AMTAFTERDUEDATE")
    private String amtAfterDueDate;

    @Column(name = "BILLINGMONTH")
    private String billingMonth;

    @Column(name = "DATEPAID")
    private String datePaid;

    @Column(name = "AMOUNTPAID")
    private String amtPaid;

    @Column(name = "TRANAUTHID")
    private String tranAuthID; //auth id response

    @Column(name = "RESERVED")
    private String reserved;

    @Column(name = "IDENTIFICATIONNO")
    private String IDNum;

    @Column(name = "PING")
    private String ping;

//    @Column(name = "NAYAPAYTRANTYPE")
//    private String nayapayTranType;

    @Column(name = "DESTUSERNAME")
    private String destUserName;

    @Column(name = "AGENTID")
    private String agentID;

    @Column(name = "REFERENCENUMBER")
    private String refNum;

    @Column(name = "INVOICEID")
    private String invoiceID;

    @Column(name = "VERIFIEDFLAG")
    private String verifiedFlag;

    @Column(name = "STARTDATE")
    private String startDate;

    @Column(name = "ENDDATE")
    private String endDate;

    @Column(name = "BLOCKEDFLAG")
    private String blockedFlag;

    @Column(name = "BANKTXNFLAG")
    private String bankFlag;

//    @Column(name = "NAYAPAYTXNID")
//    private String nayapayTxnID;

    @Column(name = "CREATIONDATE")
    private String creationDate;

    /**** Closed temporarily ****/
//    @Column(name = "DESTCHANNEL")
//    private String destChannel;

    @Column(name = "PARENTID")
    private String parentID;

    /**** Closed temporarily ****/
//    @Column(name = "TOTALAMOUNT")
//    private String totalAmount;

//    @Column(name = "BANKCHARGES")
//    private String bankCharges;

//    @Column(name = "BANKTAXAMOUNT")
//    private String bankTxnAmount;

//    @Column(name = "NAYAPAYTAXAMOUNT")
//    private String nayaPayTaxAmount;

    @Column(name = "DEPOSITAMOUNT")
    private String depositAmount;

    @Column(name = "BANK_MNEMONIC")
    private String bankmnemonic;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Token",referencedColumnName = "Token")
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//        @ForeignKey(name="TOKEN_DVC_FK")
    private MWCustomerDeviceSessionLog mwCustomerDeviceSessionLog;


    @Column(name = "BILLERTXNID")
    private String billerTxnId;

    @Column(name = "BILLERRESPCODE")
    private String billerRespCode;

    @Column(name = "BILLERRESPCODEDESC")
    private String billerRespCodeDesc;

    @Transient
    private String maskcardNumber;

    @Transient
    private String maskAccountNumber;

    @Transient
    private String maskCNIC;

    @Transient
    private String maskMobileNumber;

    // Added by Samreen Koondhar on 7/10/2025 Start

    @Column(name = "SRC_AMT")
    private String srcAmt;

    @Column(name = "SRC_CURRENCY")
    private String srcCurrency;

    @Column(name = "RAAST_REQUEST_ID")
    private String raastRequestId;

    @Column(name = "RAAST_RECORD_ID")
    private String raastRecordId;

    @Column(name = "RAAST_MSG_ID")
    private String raastMsgId;

    @Column(name = "RAAST_ID")
    private String raastId;

    @Column(name = "IS_PAYMENT_POSTED")
    private Integer isPaymentPosted;

    @Column(name = "IS_PAYMENT_STATUS_RECEIVED")
    private Integer isPaymentStatusReceived;

    @Column(name = "IS_PAYMENT_ACCEPTED")
    private Integer isPaymentAccepted;

    @Column(name = "IS_PAYMENT_RECEIVED")
    private Integer isPaymentReceived;

    @Column(name = "IS_PAYMENT_STATUS_SENT")
    private Integer isPaymentStatusSent;

    @Column(name = "PAYMENT_CREDIT_DATE_TIME")
    private Date paymentCreditDateTime;

    @Column(name = "SRC_ACCOUNT_TITLE")
    private String srcAccountTitle;

    @Column(name = "SRC_BANK_CODE")
    private String srcBankCode;

    @Column(name = "SERVICER")
    private String servicer;

    @Column(name = "ALIAS_STATUS")
    private String aliasStatus;

    @Column(name = "ALIAS_EXPIRY")
    private String aliasExpiry;

    @Column(name = "ALIAS_START_DATE")
    private String aliasStartDate;

    @Column(name = "ALIAS_VALUE")
    private String aliasValue;

    @Column(name = "ALIAS_TYPE")
    private String aliasType;

    @Column(name = "USER_DOC_VALUE")
    private String userDocValue;

    @Column(name = "USER_DOC_TYPE")
    private String userDocType;

    @Column(name = "ERROR_DESC")
    private String errorDesc;

    @Column(name = "ERROR_CODE")
    private String errorCode;

    @Column(name = "ALIAS_RECORD_ID")
    private String aliasRecordId;

    @Column(name = "ACCOUNT_RECORD_ID")
    private String accountRecordId;

    @Column(name = "SETTLEMENT_DELAY_WALLET")
    private String settlementDelayWallet;

    @Column(name = "SRC_CHARGE_TYPE")
    private String SrcChargeType;

    @Column(name = "SETTLEMENT_DELAY_BANK")
    private String settlementDelayBank;

    @Column(name = "MERCHANT_PREFIX")
    private String merchantPrefix;

    @Column(name = "IS_REGISTERED")
    private String isRegistered;

    @Column(name = "DEST_CHARGE_WLLT")
    private String destChargeWllt;

    @Column(name = "DEST_CHARGE_TYPE_WLLT")
    private String destChargeTypeWllt;

    @Column(name = "DEST_CHARGE_BANK")
    private String destChargeBank;

    @Column(name = "DEST_CHARGE_TYPE_BANK")
    private String destChargeTypeBank;

    @Column(name = "CLOSURE_REASON")
    private String closureReason;

    @Column(name = "CLOSING_AUTHORIZER")
    private String closingAuthorizer;

    @Column(name = "CLOSURE_DATETIME")
    private String closureDatetime;

    @Column(name = "BUSINESS_NAME")
    private String businessName;

    @Column(name = "BATCH_STATUS_FILTER")
    private String batchStatusFilter;

    @Column(name = "BANK_ID")
    private String bankId;

    @Column(name = "RAAST_TRACE_REF_NO")
    private String raastTraceRefNo;

    @Column(name = "RAAST_END_TO_END_ID")
    private String raastEndToEndId;

    @Column(name = "RAAST_RECON_MSG_ID")
    private String raastReconMsgId;

    @Column(name = "RAAST_RECON_REPORT_ID")
    private String raastReconReportId;

    @Column(name = "RAAST_RECON_DEBIT_AMOUNT")
    private String raastReconDebitAmount;

    @Column(name = "RAAST_RECON_CREDIT_AMOUNT")
    private String raastReconCreditAmount;

    @Column(name = "RAAST_RECON_TOTAL_NET_ENTRIES")
    private String raastReconTotalNetEntries;

    @Column(name = "RAAST_RECON_TOTAL_NET_AMOUNT")
    private String raastReconTotalNetAmount;

    @Column(name = "RAAST_RECON_TOTAL_NET_INDICATOR")
    private String raastReconTotalNetIndicator;

    @Column(name = "RAAST_RECON_TOTAL_CREDIT_NET_ENTRIES")
    private String raastReconTotalCreditNetEntries;

    @Column(name = "RAAST_RECON_TOTAL_CREDIT_NET_AMOUNT")
    private String raastReconTotalCreditNetAmount;

    @Column(name = "RAAST_RECON_TOTAL_DEBIT_NET_ENTRIES")
    private String raastReconTotalDebitNetEntries;

    @Column(name = "RAAST_RECON_TOTAL_DEBIT_NET_AMOUNT")
    private String raastReconTotalDebitNetAmount;

    //end //Samreen

// Added by Samreen Koondhar on 03/11/2025
    @Column(name = "IS_ALIAS_REGISTERED", length = 1)
    private String isAliasRegistered;

    @Column(name = "IS_ALIAS_DEFAULT", length = 1)
    private String isAliasDefault;

    @Column(name = "BENEFICIARY_ID", length = 100)
    private String beneficiaryId;

    @Column(name = "BENE_BANK_CODE", length = 20)
    private String beneBankCode;

    @Column(name = "BENE_ACCT_TITLE", length = 200)
    private String beneAcctTitle;

    @Column(name = "IS_BENEFICIARY_ALIAS", length = 1)
    private String isBeneficiaryAlias;

    @Column(name = "PAYMENT_PURPOSE", length = 200)
    private String paymentPurpose;

    @Column(name = "CHANNEL_ID", length = 50)
    private String channelId;

    @Column(name = "IS_REVERSAL_INITIATED", length = 1)
    private String isReversalInitiated;

    @Column(name = "IS_REVERSAL_SUCCESS", length = 1)
    private String isReversalSuccess;

    @Column(name = "REVERSAL_REASON", length = 255)
    private String reversalReason;

    @Column(name = "IS_MERCHANT_TXN", length = 1)
    private String isMerchantTxn;

    @Column(name = "RULE_ID")
    private Long ruleId;

    @Column(name = "BENE_BANK_ACCT_NO", length = 30)
    private String beneBankAcctNo;

    @Column(name = "PURPOSE_OF_TXN", length = 255)
    private String purposeOfTxn;

    @Column(name = "MAP_ID", length = 50)
    private String mapId;

    @Column(name = "CANCEL_REQ_SUBMITTED")
    private String cancelReqSubmitted;

    @Column(name = "IBAN", length = 34)
    private String iban;

    //end //Samreen Koondhar
//    public DateTime getDateTimeObject(String stringDate) {
//        if(stringDate == null){return null;}
//        return new DateTime(Long.parseLong(stringDate));
//    }
//
//    public DateTime getDateTimeTranDT() {
////        String yearInString = String.valueOf((int) ((Calendar.getInstance()).YEAR) );
//
//        if(this.tranDateTime == null){return null;}
//        if(this.tranDateTime.length()!=0 && this.tranDateTime.length()<14){
//            Calendar now = Calendar.getInstance();
//            return new DateTime(Long.parseLong( (String.valueOf(now.get(Calendar.YEAR))) + this.tranDateTime)   );
//        }
//        return new DateTime(Long.parseLong(this.tranDateTime));
//    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

//    public String getNayapayID() {
//        return nayapayID;
//    }
//
//    public void setNayapayID(String nayapayID) {
//        this.nayapayID = nayapayID;
//    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAmountTran() {
        return amountTran;
    }

    public void setAmountTran(String amountTran) {
        this.amountTran = amountTran;
    }

    public String getChargeFlag() {
        return chargeFlag;
    }

    public void setChargeFlag(String chargeFlag) {
        this.chargeFlag = chargeFlag;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }

    public String getSrcAccount() {
        return srcAccount;
    }

    public void setSrcAccount(String srcAccount) {
        this.srcAccount = srcAccount;
    }

    public String getSrcAccountCode() {
        return srcAccountCode;
    }

    public void setSrcAccountCode(String srcAccountCode) {
        this.srcAccountCode = srcAccountCode;
    }

    public String getSrcAccCurrency() {
        return srcAccCurrency;
    }

    public void setSrcAccCurrency(String srcAccCurrency) {
        this.srcAccCurrency = srcAccCurrency;
    }

    public String getDestAccount() {
        return destAccount;
    }

    public void setDestAccount(String destAccount) {
        this.destAccount = destAccount;
    }

    public String getDestAccCode() {
        return destAccCode;
    }

    public void setDestAccCode(String destAccCode) {
        this.destAccCode = destAccCode;
    }

    public String getDestAccCurrency() {
        return destAccCurrency;
    }

    public void setDestAccCurrency(String destAccCurrency) {
        this.destAccCurrency = destAccCurrency;
    }

    public String getTxnRefNumber() {
        return txnRefNumber;
    }

    public void setTxnRefNumber(String txnRefNumber) {
        this.txnRefNumber = txnRefNumber;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getdOB() {
        return dOB;
    }

    public void setdOB(String dOB) {
        this.dOB = dOB;
    }

    public String getWalletCurrency() {
        return walletCurrency;
    }

    public void setWalletCurrency(String walletCurrency) {
        this.walletCurrency = walletCurrency;
    }

    public String getTranDateTime() {
        return tranDateTime;
    }

    public void setTranDateTime(String tranDateTime) {
        this.tranDateTime = tranDateTime;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getoTP() {
        return oTP;
    }

    public void setoTP(String oTP) {
        this.oTP = oTP;
    }

    public String getmPIN() {
        return mPIN;
    }

    public void setmPIN(String mPIN) {
        this.mPIN = mPIN;
    }

    public String getSrcSettleAcc() {
        return srcSettleAcc;
    }

    public void setSrcSettleAcc(String srcSettleAcc) {
        this.srcSettleAcc = srcSettleAcc;
    }

    public String getDestSettleAcc() {
        return destSettleAcc;
    }

    public void setDestSettleAcc(String destSettleAcc) {
        this.destSettleAcc = destSettleAcc;
    }

    public String getPINData() {
        return PINData;
    }

    public void setPINData(String PINData) {
        this.PINData = PINData;
    }

    public String getOldPINData() {
        return oldPINData;
    }

    public void setOldPINData(String oldPINData) {
        this.oldPINData = oldPINData;
    }

    public String getNewPINData() {
        return newPINData;
    }

    public void setNewPINData(String newPINData) {
        this.newPINData = newPINData;
    }

    public String getEncryptedKey() {
        return encryptedKey;
    }

    public void setEncryptedKey(String encryptedKey) {
        this.encryptedKey = encryptedKey;
    }

    public String getBioMetricData() {
        return bioMetricData;
    }

    public void setBioMetricData(String bioMetricData) {
        this.bioMetricData = bioMetricData;
    }

    public SwitchRespCodes getRespCode() {
        return respCode;
    }

    public void setRespCode(SwitchRespCodes respCode) {
        this.respCode = respCode;
    }

    public String getAccCurrency() {
        return accCurrency;
    }

    public void setAccCurrency(String accCurrency) {
        this.accCurrency = accCurrency;
    }

    public String getWalletAcc() {
        return walletAcc;
    }

    public void setWalletAcc(String walletAcc) {
        this.walletAcc = walletAcc;
    }

    public String getCnicPictureFront() {
        return cnicPictureFront;
    }

    public void setCnicPictureFront(String cnicPictureFront) {
        this.cnicPictureFront = cnicPictureFront;
    }

    public String getCustPicture() {
        return custPicture;
    }

    public void setCustPicture(String custPicture) {
        this.custPicture = custPicture;
    }

    public String getCnicPictureBack() {
        return cnicPictureBack;
    }

    public void setCnicPictureBack(String cnicPictureBack) {
        this.cnicPictureBack = cnicPictureBack;
    }

    public String getCnicExpiry() {
        return cnicExpiry;
    }

    public void setCnicExpiry(String cnicExpiry) {
        this.cnicExpiry = cnicExpiry;
    }

    public String getPlaceOB() {
        return placeOB;
    }

    public void setPlaceOB(String placeOB) {
        this.placeOB = placeOB;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getTelecomSP() {
        return telecomSP;
    }

    public void setTelecomSP(String telecomSP) {
        this.telecomSP = telecomSP;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getDestBankCode() {
        return destBankCode;
    }

    public void setDestBankCode(String destBankCode) {
        this.destBankCode = destBankCode;
    }

//    public String getDestNayapayID() {
//        return destNayapayID;
//    }
//
//    public void setDestNayapayID(String destNayapayID) {
//        this.destNayapayID = destNayapayID;
//    }

    public String getSrcAmountCharge() {
        return srcAmountCharge;
    }

    public void setSrcAmountCharge(String srcAmountCharge) {
        this.srcAmountCharge = srcAmountCharge;
    }

    public String getDestAmountCharge() {
        return destAmountCharge;
    }

    public void setDestAmountCharge(String destAmountCharge) {
        this.destAmountCharge = destAmountCharge;
    }

    public String getOrigDataElement() {
        return origDataElement;
    }

    public void setOrigDataElement(String origDataElement) {
        this.origDataElement = origDataElement;
    }

    public String getAccCode() {
        return accCode;
    }

    public void setAccCode(String accCode) {
        this.accCode = accCode;
    }

    public String getAtmID() {
        return atmID;
    }

    public void setAtmID(String atmID) {
        this.atmID = atmID;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public String getCoreBankCode() {
        return coreBankCode;
    }

    public void setCoreBankCode(String coreBankCode) {
        this.coreBankCode = coreBankCode;
    }

    public String getCoreAccount() {
        return coreAccount;
    }

    public void setCoreAccount(String coreAccount) {
        this.coreAccount = coreAccount;
    }

    public String getCoreAccCurrency() {
        return coreAccCurrency;
    }

    public void setCoreAccCurrency(String coreAccCurrency) {
        this.coreAccCurrency = coreAccCurrency;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardPINData() {
        return cardPINData;
    }

    public void setCardPINData(String cardPINData) {
        this.cardPINData = cardPINData;
    }

    public String getEnableFlag() {
        return enableFlag;
    }

    public void setEnableFlag(String enableFlag) {
        this.enableFlag = enableFlag;
    }

    public String getMerchantID() {
        return merchantID;
    }

    public void setMerchantID(String merchantID) {
        this.merchantID = merchantID;
    }

    public String getDailyLimit() {
        return dailyLimit;
    }

    public void setDailyLimit(String dailyLimit) {
        this.dailyLimit = dailyLimit;
    }

    public String getMonthlyLimit() {
        return monthlyLimit;
    }

    public void setMonthlyLimit(String monthlyLimit) {
        this.monthlyLimit = monthlyLimit;
    }

    public String getYearlyLimit() {
        return yearlyLimit;
    }

    public void setYearlyLimit(String yearlyLimit) {
        this.yearlyLimit = yearlyLimit;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStan() {
        return stan;
    }

    public void setStan(String stan) {
        this.stan = stan;
    }

    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getAllowed() {
        return allowed;
    }

    public void setAllowed(String allowed) {
        this.allowed = allowed;
    }

    public String getDeleteType() {
        return deleteType;
    }

    public void setDeleteType(String deleteType) {
        this.deleteType = deleteType;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getAccID() {
        return accID;
    }

    public void setAccID(String accID) {
        this.accID = accID;
    }

    public String getAccAlias() {
        return accAlias;
    }

    public void setAccAlias(String accAlias) {
        this.accAlias = accAlias;
    }

    public String getIsPrimary() {
        return isPrimary;
    }

    public void setIsPrimary(String isPrimary) {
        this.isPrimary = isPrimary;
    }

    public String getAvailLimit() {
        return availLimit;
    }

    public void setAvailLimit(String availLimit) {
        this.availLimit = availLimit;
    }

    public String getAvailLimitFreq() {
        return availLimitFreq;
    }

    public void setAvailLimitFreq(String availLimitFreq) {
        this.availLimitFreq = availLimitFreq;
    }

    public String getAccLimit() {
        return accLimit;
    }

    public void setAccLimit(String accLimit) {
        this.accLimit = accLimit;
    }

    public String getAccBalance() {
        return accBalance;
    }

    public void setAccBalance(String accBalance) {
        this.accBalance = accBalance;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

//    public String getNayapayCharges() {
//        return nayapayCharges;
//    }
//
//    public void setNayapayCharges(String nayapayCharges) {
//        this.nayapayCharges = nayapayCharges;
//    }

    public String getDestUserID() {
        return destUserID;
    }

    public void setDestUserID(String destUserID) {
        this.destUserID = destUserID;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getAdvanceFlag() {
        return advanceFlag;
    }

    public void setAdvanceFlag(String advanceFlag) {
        this.advanceFlag = advanceFlag;
    }

    public String getSecondaryNum() {
        return secondaryNum;
    }

    public void setSecondaryNum(String secondaryNum) {
        this.secondaryNum = secondaryNum;
    }

    public String getActivationTime() {
        return activationTime;
    }

    public void setActivationTime(String activationTime) {
        this.activationTime = activationTime;
    }

    public String getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(String requestTime) {
        this.requestTime = requestTime;
    }

    public String getUserToken() {
        return userToken;
    }

    public void setUserToken(String userToken) {
        this.userToken = userToken;
    }

    public String getInOutFilter() {
        return inOutFilter;
    }

    public void setInOutFilter(String inOutFilter) {
        this.inOutFilter = inOutFilter;
    }

    public String getTypeFilter() {
        return typeFilter;
    }

    public void setTypeFilter(String typeFilter) {
        this.typeFilter = typeFilter;
    }

    public String getSearchText() {
        return searchText;
    }

    public void setSearchText(String searchText) {
        this.searchText = searchText;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getGpsLatitude() {
        return gpsLatitude;
    }

    public void setGpsLatitude(String gpsLatitude) {
        this.gpsLatitude = gpsLatitude;
    }

    public String getGpsLongtitude() {
        return gpsLongtitude;
    }

    public void setGpsLongtitude(String gpsLongtitude) {
        this.gpsLongtitude = gpsLongtitude;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public void setMerchantName(String merchantName) {
        this.merchantName = merchantName;
    }

    public String getMercCatID() {
        return mercCatID;
    }

    public void setMercCatID(String mercCatID) {
        this.mercCatID = mercCatID;
    }

    public String getTrustedFlag() {
        return trustedFlag;
    }

    public void setTrustedFlag(String trustedFlag) {
        this.trustedFlag = trustedFlag;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getTranLimit() {
        return tranLimit;
    }

    public void setTranLimit(String tranLimit) {
        this.tranLimit = tranLimit;
    }

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public String getMerchantState() {
        return merchantState;
    }

    public void setMerchantState(String merchantState) {
        this.merchantState = merchantState;
    }

    public String getMerchantEnabled() {
        return merchantEnabled;
    }

    public void setMerchantEnabled(String merchantEnabled) {
        this.merchantEnabled = merchantEnabled;
    }

    public String getMerchantBlocked() {
        return merchantBlocked;
    }

    public void setMerchantBlocked(String merchantBlocked) {
        this.merchantBlocked = merchantBlocked;
    }

    public String getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(String minAmount) {
        this.minAmount = minAmount;
    }

    public String getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(String maxAmount) {
        this.maxAmount = maxAmount;
    }

    public String getSrcChargeType() {
        return srcChargeType;
    }

    public void setSrcChargeType(String srcChargeType) {
        this.srcChargeType = srcChargeType;
    }

    public String getDestCharge() {
        return destCharge;
    }

    public void setDestCharge(String destCharge) {
        this.destCharge = destCharge;
    }

    public String getConsumerNum() {
        return consumerNum;
    }

    public void setConsumerNum(String consumerNum) {
        this.consumerNum = consumerNum;
    }

    public String getUtilCompanyID() {
        return utilCompanyID;
    }

    public void setUtilCompanyID(String utilCompanyID) {
        this.utilCompanyID = utilCompanyID;
    }

    public String getConsumerDetail() {
        return consumerDetail;
    }

    public void setConsumerDetail(String consumerDetail) {
        this.consumerDetail = consumerDetail;
    }

    public String getBillStatus() {
        return billStatus;
    }

    public void setBillStatus(String billStatus) {
        this.billStatus = billStatus;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getAmtWithinDueDate() {
        return amtWithinDueDate;
    }

    public void setAmtWithinDueDate(String amtWithinDueDate) {
        this.amtWithinDueDate = amtWithinDueDate;
    }

    public String getAmtAfterDueDate() {
        return amtAfterDueDate;
    }

    public void setAmtAfterDueDate(String amtAfterDueDate) {
        this.amtAfterDueDate = amtAfterDueDate;
    }

    public String getBillingMonth() {
        return billingMonth;
    }

    public void setBillingMonth(String billingMonth) {
        this.billingMonth = billingMonth;
    }

    public String getDatePaid() {
        return datePaid;
    }

    public void setDatePaid(String datePaid) {
        this.datePaid = datePaid;
    }

    public String getAmtPaid() {
        return amtPaid;
    }

    public void setAmtPaid(String amtPaid) {
        this.amtPaid = amtPaid;
    }

    public String getTranAuthID() {
        return tranAuthID;
    }

    public void setTranAuthID(String tranAuthID) {
        this.tranAuthID = tranAuthID;
    }

    public String getReserved() {
        return reserved;
    }

    public void setReserved(String reserved) {
        this.reserved = reserved;
    }

    public String getIDNum() {
        return IDNum;
    }

    public void setIDNum(String IDNum) {
        this.IDNum = IDNum;
    }

    public String getPing() {
        return ping;
    }

    public void setPing(String ping) {
        this.ping = ping;
    }

//    public String getNayapayTranType() {
//        return nayapayTranType;
//    }
//
//    public void setNayapayTranType(String nayapayTranType) {
//        this.nayapayTranType = nayapayTranType;
//    }

    public String getDestUserName() {
        return destUserName;
    }

    public void setDestUserName(String destUserName) {
        this.destUserName = destUserName;
    }

    public String getAgentID() {
        return agentID;
    }

    public void setAgentID(String agentID) {
        this.agentID = agentID;
    }

    public String getRefNum() {
        return refNum;
    }

    public void setRefNum(String refNum) {
        this.refNum = refNum;
    }

    public String getInvoiceID() {
        return invoiceID;
    }

    public void setInvoiceID(String invoiceID) {
        this.invoiceID = invoiceID;
    }

    public String getVerifiedFlag() {
        return verifiedFlag;
    }

    public void setVerifiedFlag(String verifiedFlag) {
        this.verifiedFlag = verifiedFlag;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getBlockedFlag() {
        return blockedFlag;
    }

    public void setBlockedFlag(String blockedFlag) {
        this.blockedFlag = blockedFlag;
    }

    public String getBankFlag() {
        return bankFlag;
    }

    public void setBankFlag(String bankFlag) {
        this.bankFlag = bankFlag;
    }

//    public String getNayapayTxnID() {
//        return nayapayTxnID;
//    }
//
//    public void setNayapayTxnID(String nayapayTxnID) {
//        this.nayapayTxnID = nayapayTxnID;
//    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

//    public String getDestChannel() {
//        return destChannel;
//    }
//
//    public void setDestChannel(String destChannel) {
//        this.destChannel = destChannel;
//    }

    public String getParentID() {
        return parentID;
    }

    public void setParentID(String parentID) {
        this.parentID = parentID;
    }

//    public String getTotalAmount() {
//        return totalAmount;
//    }
//
//    public void setTotalAmount(String totalAmount) {
//        this.totalAmount = totalAmount;
//    }

//    public String getBankCharges() {
//        return bankCharges;
//    }
//
//    public void setBankCharges(String bankCharges) {
//        this.bankCharges = bankCharges;
//    }

//    public String getBankTxnAmount() {
//        return bankTxnAmount;
//    }
//
//    public void setBankTxnAmount(String bankTxnAmount) {
//        this.bankTxnAmount = bankTxnAmount;
//    }

//    public String getNayaPayTaxAmount() {
//        return nayaPayTaxAmount;
//    }
//
//    public void setNayaPayTaxAmount(String nayaPayTaxAmount) {
//        this.nayaPayTaxAmount = nayaPayTaxAmount;
//    }

    public String getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(String depositAmount) {
        this.depositAmount = depositAmount;
    }

    public String getBankmnemonic() {
        return bankmnemonic;
    }

    public void setBankmnemonic(String bankmnemonic) {
        this.bankmnemonic = bankmnemonic;
    }

    public String getMaskcardNumber() {
        return maskcardNumber;
    }

    public void setMaskcardNumber(String maskcardNumber) {
        this.maskcardNumber = maskcardNumber;
    }

    public String getMaskAccountNumber() {
        return maskAccountNumber;
    }

    public void setMaskAccountNumber(String maskAccountNumber) {
        this.maskAccountNumber = maskAccountNumber;
    }

    public String getMaskCNIC() {
        return maskCNIC;
    }

    public void setMaskCNIC(String maskCNIC) {
        this.maskCNIC = maskCNIC;
    }

    public String getMaskMobileNumber() {
        return maskMobileNumber;
    }

    public void setMaskMobileNumber(String maskMobileNumber) {
        this.maskMobileNumber = maskMobileNumber;
    }

    public ChannelUI getChannel() {
        return channel;
    }

    public void setChannel(ChannelUI channelID) {
        this.channel = channelID;
    }

    public String getFRMResponseCode() {
        return FRMResponseCode;
    }

    public void setFRMResponseCode(String FRMResponseCode) {
        this.FRMResponseCode = FRMResponseCode;
    }

    public String getFRMRuleCategory() {
        return FRMRuleCategory;
    }

    public void setFRMRuleCategory(String FRMRuleCategory) {
        this.FRMRuleCategory = FRMRuleCategory;
    }

    public String getFRMRuleName() {
        return FRMRuleName;
    }

    public void setFRMRuleName(String FRMRuleName) {
        this.FRMRuleName = FRMRuleName;
    }

    public String getFRMRuleDetail() {
        return FRMRuleDetail;
    }

    public void setFRMRuleDetail(String FRMRuleDetail) {
        this.FRMRuleDetail = FRMRuleDetail;
    }

    public WebServiceSecurityParameters getWebServiceSecurityParameters() {
        return webServiceSecurityParameters;
    }

    public void setWebServiceSecurityParameters(WebServiceSecurityParameters webServiceSecurityParameters) {
        this.webServiceSecurityParameters = webServiceSecurityParameters;
    }

    public String getCDFAccountId() {
        return CDFAccountId;
    }

    public void setCDFAccountId(String CDFAccountId) {
        this.CDFAccountId = CDFAccountId;
    }

    public String getUSDAccountId() {
        return USDAccountId;
    }

    public void setUSDAccountId(String USDAccountId) {
        this.USDAccountId = USDAccountId;
    }

    public String getDestMobileNumber() {
        return destMobileNumber;
    }

    public void setDestMobileNumber(String destMobileNumber) {
        this.destMobileNumber = destMobileNumber;
    }

    public String getApiName() {
        return apiName;
    }

    public void setApiName(String apiName) {
        this.apiName = apiName;
    }

    public String getTranCurrency() {
        return tranCurrency;
    }

    public void setTranCurrency(String tranCurrency) {
        this.tranCurrency = tranCurrency;
    }

    public String getBillerName() {
        return billerName;
    }

    public void setBillerName(String billerName) {
        this.billerName = billerName;
    }

//    public String getTaxAmount() {
//        if(!StringUtils.isBlank(taxAmount))
//        {
//            return taxAmount.replaceAll("[%D]","");
//        }
//        return taxAmount;
//    }
//
//    public void setTaxAmount(String taxAmount) {
//        this.taxAmount = taxAmount;
//    }

    public String getBillerTxnId() {
        return billerTxnId;
    }

    public void setBillerTxnId(String billerTxnId) {
        this.billerTxnId = billerTxnId;
    }

    public String getBillerRespCode() {
        return billerRespCode;
    }

    public void setBillerRespCode(String billerRespCode) {
        this.billerRespCode = billerRespCode;
    }

    public String getBillerRespCodeDesc() {
        return billerRespCodeDesc;
    }

    public void setBillerRespCodeDesc(String billerRespCodeDesc) {
        this.billerRespCodeDesc = billerRespCodeDesc;
    }
	
	 public MWCustomerDeviceSessionLog getMwCustomerDeviceSessionLog() {
        return mwCustomerDeviceSessionLog;
    }

    public void setMwCustomerDeviceSessionLog(MWCustomerDeviceSessionLog mwCustomerDeviceSessionLog) {
        this.mwCustomerDeviceSessionLog = mwCustomerDeviceSessionLog;
    }

//Added By Samreen start
    // SRC_AMT
    public String getSrcAmt() {
        return srcAmt;
    }

    public void setSrcAmt(String srcAmt) {
        this.srcAmt = srcAmt;
    }

    // SRC_CURRENCY
    public String getSrcCurrency() {
        return srcCurrency;
    }

    public void setSrcCurrency(String srcCurrency) {
        this.srcCurrency = srcCurrency;
    }

    // RAAST_REQUEST_ID
    public String getRaastRequestId() {
        return raastRequestId;
    }

    public void setRaastRequestId(String raastRequestId) {
        this.raastRequestId = raastRequestId;
    }

    // RAAST_RECORD_ID
    public String getRaastRecordId() {
        return raastRecordId;
    }

    public void setRaastRecordId(String raastRecordId) {
        this.raastRecordId = raastRecordId;
    }

    // RAAST_MSG_ID
    public String getRaastMsgId() {
        return raastMsgId;
    }

    public void setRaastMsgId(String raastMsgId) {
        this.raastMsgId = raastMsgId;
    }

    // RAAST_ID
    public String getRaastId() {
        return raastId;
    }

    public void setRaastId(String raastId) {
        this.raastId = raastId;
    }

    // IS_PAYMENT_POSTED
    public Integer getIsPaymentPosted() {
        return isPaymentPosted;
    }

    public void setIsPaymentPosted(Integer isPaymentPosted) {
        this.isPaymentPosted = isPaymentPosted;
    }

    // IS_PAYMENT_STATUS_RECEIVED
    public Integer getIsPaymentStatusReceived() {
        return isPaymentStatusReceived;
    }

    public void setIsPaymentStatusReceived(Integer isPaymentStatusReceived) {
        this.isPaymentStatusReceived = isPaymentStatusReceived;
    }

    // IS_PAYMENT_ACCEPTED
    public Integer getIsPaymentAccepted() {
        return isPaymentAccepted;
    }

    public void setIsPaymentAccepted(Integer isPaymentAccepted) {
        this.isPaymentAccepted = isPaymentAccepted;
    }

    // IS_PAYMENT_RECEIVED
    public Integer getIsPaymentReceived() {
        return isPaymentReceived;
    }

    public void setIsPaymentReceived(Integer isPaymentReceived) {
        this.isPaymentReceived = isPaymentReceived;
    }

    // IS_PAYMENT_STATUS_SENT
    public Integer getIsPaymentStatusSent() {
        return isPaymentStatusSent;
    }

    public void setIsPaymentStatusSent(Integer isPaymentStatusSent) {
        this.isPaymentStatusSent = isPaymentStatusSent;
    }

    // PAYMENT_CREDIT_DATE_TIME
    public Date getPaymentCreditDateTime() {
        return paymentCreditDateTime;
    }

    public void setPaymentCreditDateTime(Date paymentCreditDateTime) {
        this.paymentCreditDateTime = paymentCreditDateTime;
    }

    // SRC_ACCOUNT_TITLE
    public String getSrcAccountTitle() {
        return srcAccountTitle;
    }

    public void setSrcAccountTitle(String srcAccountTitle) {
        this.srcAccountTitle = srcAccountTitle;
    }

    // SRC_BANK_CODE
    public String getSrcBankCode() {
        return srcBankCode;
    }

    public void setSrcBankCode(String srcBankCode) {
        this.srcBankCode = srcBankCode;
    }

    // SERVICER
    public String getServicer() {
        return servicer;
    }

    public void setServicer(String servicer) {
        this.servicer = servicer;
    }

    // ALIAS_STATUS
    public String getAliasStatus() {
        return aliasStatus;
    }

    public void setAliasStatus(String aliasStatus) {
        this.aliasStatus = aliasStatus;
    }

    // ALIAS_EXPIRY
    public String getAliasExpiry() {
        return aliasExpiry;
    }

    public void setAliasExpiry(String aliasExpiry) {
        this.aliasExpiry = aliasExpiry;
    }

    // ALIAS_START_DATE
    public String getAliasStartDate() {
        return aliasStartDate;
    }

    public void setAliasStartDate(String aliasStartDate) {
        this.aliasStartDate = aliasStartDate;
    }

    // ALIAS_VALUE
    public String getAliasValue() {
        return aliasValue;
    }

    public void setAliasValue(String aliasValue) {
        this.aliasValue = aliasValue;
    }

    // ALIAS_TYPE
    public String getAliasType() {
        return aliasType;
    }

    public void setAliasType(String aliasType) {
        this.aliasType = aliasType;
    }

    // USER_DOC_VALUE
    public String getUserDocValue() {
        return userDocValue;
    }

    public void setUserDocValue(String userDocValue) {
        this.userDocValue = userDocValue;
    }

    // USER_DOC_TYPE
    public String getUserDocType() {
        return userDocType;
    }

    public void setUserDocType(String userDocType) {
        this.userDocType = userDocType;
    }

    // ERROR_DESC
    public String getErrorDesc() {
        return errorDesc;
    }

    public void setErrorDesc(String errorDesc) {
        this.errorDesc = errorDesc;
    }

    // ERROR_CODE
    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    // ALIAS_RECORD_ID
    public String getAliasRecordId() {
        return aliasRecordId;
    }

    public void setAliasRecordId(String aliasRecordId) {
        this.aliasRecordId = aliasRecordId;
    }

    // ACCOUNT_RECORD_ID
    public String getAccountRecordId() {
        return accountRecordId;
    }

    public void setAccountRecordId(String accountRecordId) {
        this.accountRecordId = accountRecordId;
    }

    // SETTLEMENT_DELAY_WALLET
    public String getSettlementDelayWallet() {
        return settlementDelayWallet;
    }

    public void setSettlementDelayWallet(String settlementDelayWallet) {
        this.settlementDelayWallet = settlementDelayWallet;
    }

    // SRC_CHARGE_TYPE
    public String getsrcChargeType() {
        return SrcChargeType;
    }

    public void setsrcChargeType(String SrcChargeType) {
        this.SrcChargeType = SrcChargeType;
    }

    // SETTLEMENT_DELAY_BANK
    public String getSettlementDelayBank() {
        return settlementDelayBank;
    }

    public void setSettlementDelayBank(String settlementDelayBank) {
        this.settlementDelayBank = settlementDelayBank;
    }

    // MERCHANT_PREFIX
    public String getMerchantPrefix() {
        return merchantPrefix;
    }

    public void setMerchantPrefix(String merchantPrefix) {
        this.merchantPrefix = merchantPrefix;
    }

    // IS_REGISTERED
    public String getIsRegistered() {
        return isRegistered;
    }

    public void setIsRegistered(String isRegistered) {
        this.isRegistered = isRegistered;
    }

    // DEST_CHARGE_WLLT
    public String getDestChargeWllt() {
        return destChargeWllt;
    }

    public void setDestChargeWllt(String destChargeWllt) {
        this.destChargeWllt = destChargeWllt;
    }

    // DEST_CHARGE_TYPE_WLLT
    public String getDestChargeTypeWllt() {
        return destChargeTypeWllt;
    }

    public void setDestChargeTypeWllt(String destChargeTypeWllt) {
        this.destChargeTypeWllt = destChargeTypeWllt;
    }

    // DEST_CHARGE_BANK
    public String getDestChargeBank() {
        return destChargeBank;
    }

    public void setDestChargeBank(String destChargeBank) {
        this.destChargeBank = destChargeBank;
    }

    // DEST_CHARGE_TYPE_BANK
    public String getDestChargeTypeBank() {
        return destChargeTypeBank;
    }

    public void setDestChargeTypeBank(String destChargeTypeBank) {
        this.destChargeTypeBank = destChargeTypeBank;
    }

    // CLOSURE_REASON
    public String getClosureReason() {
        return closureReason;
    }

    public void setClosureReason(String closureReason) {
        this.closureReason = closureReason;
    }

    // CLOSING_AUTHORIZER
    public String getClosingAuthorizer() {
        return closingAuthorizer;
    }

    public void setClosingAuthorizer(String closingAuthorizer) {
        this.closingAuthorizer = closingAuthorizer;
    }

    // CLOSURE_DATETIME
    public String getClosureDatetime() {
        return closureDatetime;
    }

    public void setClosureDatetime(String closureDatetime) {
        this.closureDatetime = closureDatetime;
    }

    // BUSINESS_NAME
    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    // BATCH_STATUS_FILTER
    public String getBatchStatusFilter() {
        return batchStatusFilter;
    }

    public void setBatchStatusFilter(String batchStatusFilter) {
        this.batchStatusFilter = batchStatusFilter;
    }

    // BANK_ID
    public String getBankId() {
        return bankId;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }

    // RAAST_TRACE_REF_NO
    public String getRaastTraceRefNo() {
        return raastTraceRefNo;
    }

    public void setRaastTraceRefNo(String raastTraceRefNo) {
        this.raastTraceRefNo = raastTraceRefNo;
    }

    // RAAST_END_TO_END_ID
    public String getRaastEndToEndId() {
        return raastEndToEndId;
    }

    public void setRaastEndToEndId(String raastEndToEndId) {
        this.raastEndToEndId = raastEndToEndId;
    }

    // RAAST_RECON_MSG_ID
    public String getRaastReconMsgId() {
        return raastReconMsgId;
    }

    public void setRaastReconMsgId(String raastReconMsgId) {
        this.raastReconMsgId = raastReconMsgId;
    }

    // RAAST_RECON_REPORT_ID
    public String getRaastReconReportId() {
        return raastReconReportId;
    }

    public void setRaastReconReportId(String raastReconReportId) {
        this.raastReconReportId = raastReconReportId;
    }

    // RAAST_RECON_DEBIT_AMOUNT
    public String getRaastReconDebitAmount() {
        return raastReconDebitAmount;
    }

    public void setRaastReconDebitAmount(String raastReconDebitAmount) {
        this.raastReconDebitAmount = raastReconDebitAmount;
    }

    // RAAST_RECON_CREDIT_AMOUNT
    public String getRaastReconCreditAmount() {
        return raastReconCreditAmount;
    }

    public void setRaastReconCreditAmount(String raastReconCreditAmount) {
        this.raastReconCreditAmount = raastReconCreditAmount;
    }

    // RAAST_RECON_TOTAL_NET_ENTRIES
    public String getRaastReconTotalNetEntries() {
        return raastReconTotalNetEntries;
    }

    public void setRaastReconTotalNetEntries(String raastReconTotalNetEntries) {
        this.raastReconTotalNetEntries = raastReconTotalNetEntries;
    }

    // RAAST_RECON_TOTAL_NET_AMOUNT
    public String getRaastReconTotalNetAmount() {
        return raastReconTotalNetAmount;
    }

    public void setRaastReconTotalNetAmount(String raastReconTotalNetAmount) {
        this.raastReconTotalNetAmount = raastReconTotalNetAmount;
    }

    // RAAST_RECON_TOTAL_NET_INDICATOR
    public String getRaastReconTotalNetIndicator() {
        return raastReconTotalNetIndicator;
    }

    public void setRaastReconTotalNetIndicator(String raastReconTotalNetIndicator) {
        this.raastReconTotalNetIndicator = raastReconTotalNetIndicator;
    }

    // RAAST_RECON_TOTAL_CREDIT_NET_ENTRIES
    public String getRaastReconTotalCreditNetEntries() {
        return raastReconTotalCreditNetEntries;
    }

    public void setRaastReconTotalCreditNetEntries(String raastReconTotalCreditNetEntries) {
        this.raastReconTotalCreditNetEntries = raastReconTotalCreditNetEntries;
    }

    // RAAST_RECON_TOTAL_CREDIT_NET_AMOUNT
    public String getRaastReconTotalCreditNetAmount() {
        return raastReconTotalCreditNetAmount;
    }

    public void setRaastReconTotalCreditNetAmount(String raastReconTotalCreditNetAmount) {
        this.raastReconTotalCreditNetAmount = raastReconTotalCreditNetAmount;
    }

    // RAAST_RECON_TOTAL_DEBIT_NET_ENTRIES
    public String getRaastReconTotalDebitNetEntries() {
        return raastReconTotalDebitNetEntries;
    }

    public void setRaastReconTotalDebitNetEntries(String raastReconTotalDebitNetEntries) {
        this.raastReconTotalDebitNetEntries = raastReconTotalDebitNetEntries;
    }

    // RAAST_RECON_TOTAL_DEBIT_NET_AMOUNT
    public String getRaastReconTotalDebitNetAmount() {
        return raastReconTotalDebitNetAmount;
    }

    public void setRaastReconTotalDebitNetAmount(String raastReconTotalDebitNetAmount) {
        this.raastReconTotalDebitNetAmount = raastReconTotalDebitNetAmount;
    }
//end//Samreen


    // Added by Samreen Koondhar on 03/11/2025
    public String getIsAliasRegistered() {
        return isAliasRegistered;
    }

    public void setIsAliasRegistered(String isAliasRegistered) {
        this.isAliasRegistered = isAliasRegistered;
    }

    public String getIsAliasDefault() {
        return isAliasDefault;
    }

    public void setIsAliasDefault(String isAliasDefault) {
        this.isAliasDefault = isAliasDefault;
    }

    public String getBeneficiaryId() {
        return beneficiaryId;
    }

    public void setBeneficiaryId(String beneficiaryId) {
        this.beneficiaryId = beneficiaryId;
    }

    public String getBeneBankCode() {
        return beneBankCode;
    }

    public void setBeneBankCode(String beneBankCode) {
        this.beneBankCode = beneBankCode;
    }

    public String getBeneAcctTitle() {
        return beneAcctTitle;
    }

    public void setBeneAcctTitle(String beneAcctTitle) {
        this.beneAcctTitle = beneAcctTitle;
    }

    public String getIsBeneficiaryAlias() {
        return isBeneficiaryAlias;
    }

    public void setIsBeneficiaryAlias(String isBeneficiaryAlias) {
        this.isBeneficiaryAlias = isBeneficiaryAlias;
    }

    public String getPaymentPurpose() {
        return paymentPurpose;
    }

    public void setPaymentPurpose(String paymentPurpose) {
        this.paymentPurpose = paymentPurpose;
    }

    public String getChannelId() {
        return channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public String getIsReversalInitiated() {
        return isReversalInitiated;
    }

    public void setIsReversalInitiated(String isReversalInitiated) {
        this.isReversalInitiated = isReversalInitiated;
    }

    public String getIsReversalSuccess() {
        return isReversalSuccess;
    }

    public void setIsReversalSuccess(String isReversalSuccess) {
        this.isReversalSuccess = isReversalSuccess;
    }

    public String getReversalReason() {
        return reversalReason;
    }

    public void setReversalReason(String reversalReason) {
        this.reversalReason = reversalReason;
    }

    public String getIsMerchantTxn() {
        return isMerchantTxn;
    }

    public void setIsMerchantTxn(String isMerchantTxn) {
        this.isMerchantTxn = isMerchantTxn;
    }

    public Long getRuleId() {
        return ruleId;
    }

    public void setRuleId(Long ruleId) {
        this.ruleId = ruleId;
    }

    public String getBeneBankAcctNo() {
        return beneBankAcctNo;
    }


    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }
    public void setBeneBankAcctNo(String beneBankAcctNo) {
        this.beneBankAcctNo = beneBankAcctNo;
    }

    public String getPurposeOfTxn() {
        return purposeOfTxn;
    }

    public void setPurposeOfTxn(String purposeOfTxn) {
        this.purposeOfTxn = purposeOfTxn;
    }

    public String getMapId() {
        return mapId;
    }

    public void setMapId(String mapId) {
        this.mapId = mapId;
    }

    public String getCancelReqSubmitted(){
        return this.cancelReqSubmitted;
    }

    public void setCancelReqSubmitted(String cancelReqSubmitted){
        this.cancelReqSubmitted = cancelReqSubmitted;
    }

    //end// Samreen Koondhar
    @Override
    public String toString() {
        //return "WSLog: TxnRefNumber = " + txnRefNumber ;
        return txnRefNumber;
    }

}
