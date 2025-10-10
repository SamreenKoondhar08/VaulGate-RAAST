//package com.gmail.moeez.spring.Backend.Models.Fraud;
//
//import com.gmail.moeez.spring.Backend.Models.AML.AMLResponse;
//import com.gmail.moeez.spring.Backend.Models.AML.AMLRiskConfig;
//import com.gmail.moeez.spring.Backend.Models.AML.AMLWorkFlowTeamMembers;
//import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
//import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
//
//import javax.persistence.*;
//
///**
// * Created by HP on 10/01/2019.
// */
//
//@Entity
////@Table(name = "WSLOG")
////@Table(name = "WS_LOG")
//@Table(name = "MV_WS_LOG")
//public class TransactionLog extends BaseEntity<Long> {
//    @Id
//    @GeneratedValue(generator="WSLOG_SEQ-gen")
//    @org.hibernate.annotations.GenericGenerator(name = "WSLOG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
//            parameters = {
//                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
//                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
//                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "WSLOG_SEQ")
//            })
//    private Long id;
//
//    @Override
//    public Long getId() {
//        return id;
//    }
//
//    @Override
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    //////////////////////////////////////////////////////////////////////////////////
//    @Column(name = "AML_RULE_DETAIL")
//    private String AMLRuleDetail;
//
//    //    Moeez Edited, Dated: 11th July 2019
//    @Column(name = "FRM_RULE_CAT")
//    private String FRMRuleCategory;
//
//    @Column(name = "FRM_RULE_NAME")
//    private String FRMRuleName;
//
//    @Column(name = "FRM_RULE_DETAIL")
//    private String FRMRuleDetail;
//
//    //    @Column(name = "FRM_RESP_CODE")
////    private String FRMResponseCode;
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "FRM_RESP_CODE", referencedColumnName = "CODE")
//    private FRMResponse FRMResponseCode;
//
//    public String getAMLRuleDetail() {
//        return AMLRuleDetail;
//    }
//
//    public void setAMLRuleDetail(String AMLRuleDetail) {
//        this.AMLRuleDetail = AMLRuleDetail;
//    }
//
//    public String getFRMRuleCategory() {
//        return FRMRuleCategory;
//    }
//
//    public void setFRMRuleCategory(String FRMRuleCategory) {
//        this.FRMRuleCategory = FRMRuleCategory;
//    }
//
//    public String getFRMRuleName() {
//        return FRMRuleName;
//    }
//
//    public void setFRMRuleName(String FRMRuleName) {
//        this.FRMRuleName = FRMRuleName;
//    }
//
//    public String getFRMRuleDetail() {
//        return FRMRuleDetail;
//    }
//
//    public void setFRMRuleDetail(String FRMRuleDetail) {
//        this.FRMRuleDetail = FRMRuleDetail;
//    }
//
//    public FRMResponse getFRMResponseCode() {
//        return FRMResponseCode;
//    }
//
//    public void setFRMResponseCode(FRMResponse FRMResponseCode) {
//        this.FRMResponseCode = FRMResponseCode;
//    }
//
//
//    //////////////////////////////////////////////////////////////////////////////////
////    Moeez Edited, Dated: 23rd July 2019
//    @Column(name = "AML_CAT")
//    private String AMLCategory;
//
//    @Column(name = "AML_RULE_NAME")
//    private String AMLRuleName;
//
////    @ManyToOne(fetch = FetchType.LAZY)
////    @JoinColumn(name = "AML_RULE_NAME", referencedColumnName = "CODE")
////    private AMLTransactionRuleKey AMLRuleName;
//
////    @ManyToOne(fetch = FetchType.LAZY)
////    @JoinColumn(name = "AML_RESP_CODE", referencedColumnName = "CODE")
////    private FRMResponse AMLResponseCode;
//
////    @Column(name = "AML_RESP_CODE")
////    private String AMLResponseCode;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "AML_RESP_CODE", referencedColumnName = "CODE")
//    private AMLResponse AMLResponseCode;
//
//    public String getAMLCategory() {
//        return AMLCategory;
//    }
//
//    public void setAMLCategory(String AMLCategory) {
//        this.AMLCategory = AMLCategory;
//    }
//
//    public AMLResponse getAMLResponseCode() {
//        return AMLResponseCode;
//    }
//
//    public void setAMLResponseCode(AMLResponse AMLResponseCode) {
//        this.AMLResponseCode = AMLResponseCode;
//    }
//
//    public String getAMLRuleName() {
//        return AMLRuleName;
//    }
//
//    public void setAMLRuleName(String AMLRuleName) {
//        this.AMLRuleName = AMLRuleName;
//    }
//
//    //////////////////////////////////////////////////////////////////////////////////
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "AML_RISK_CONFIG_ID", referencedColumnName = "ID")
//    private AMLRiskConfig AMLRiskConfig;
//
//    public AMLRiskConfig getAMLRiskConfig() {
//        return AMLRiskConfig;
//    }
//
//    public void setAMLRiskConfig(AMLRiskConfig AMLRiskConfig) {
//        this.AMLRiskConfig = AMLRiskConfig;
//    }
//
////////////////////////////////////////////////////////////////////////////////////
//
//
//    @Column(name = "SERVICENAME")
//    private String serviceName;
//
//    @Column(name = "NAYAPAYID")
//    private String nayapayID;
//
//    @Column(name = "ACCOUNTNUMBER")
//    private String accountNumber;
//
//    @Column(name = "AMOUNTTRAN")
//    private String amountTran;
//
//    @Column(name = "CHARGEFLAG")
//    private String chargeFlag;
//
//    @Column(name = "MOBILENUMBER")
//    private String mobileNumber;
//
//    @Column(name = "CNIC")
//    private String cnic;
//
//    @Column(name = "SRCACCOUNT")
//    private String srcAccount;
//
//    @Column(name = "SRCACCOUNTCODE")
//    private String srcAccountCode;
//
//    @Column(name = "SRCACCOUNTCURRENCY")
//    private String srcAccCurrency;
//
//    @Column(name = "DESTACCOUNT")
//    private String destAccount;
//
//    @Column(name = "DESTACCOUNTCODE")
//    private String destAccCode;
//
//    @Column(name = "DESTACCOUNTCURRENCY")
//    private String destAccCurrency;
//
//    @Column(name = "TXNREFNUM")
//    private String txnRefNumber;
//
//    @Column(name = "MOTHERNAME")
//    private String motherName;
//
//    @Column(name = "DATEOFBIRTH")
//    private String dOB;
//
//    @Column(name = "WALLETCURRENCY")
//    private String walletCurrency;
//
//    @Column(name = "TRANSDATETIME")
//    private String tranDateTime;
//
//    @Column(name = "BANKCODE")
//    private String bankCode;
//
//    @Column(name = "BANKNAME")
//    private String bankName;
//
//    @Column(name = "OTP")
//    private String oTP;
//
////    @Column(name = "MPIN")
////    private String mPIN;
//
//    @Column(name = "SRCSETTLEACCOUNT")
//    private String srcSettleAcc;
//
//    @Column(name = "DESTSETTLEACCOUNT")
//    private String destSettleAcc;
//
////    @Column(name = "PINDATA")
////    private String PINData;
////
////    @Column(name = "OLDPINDATA")
////    private String oldPINData;
////
////    @Column(name = "NEWPINDATA")
////    private String newPINData;
////
////    @Column(name = "ENCRYPTEDKEY")
////    private String encryptedKey;
////
////    @Column(name = "BIOMETRICDATA")
////    private String bioMetricData;
//
////    @Column(name = "RESPCODE")
////    private String respCode;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "RESPCODE", referencedColumnName = "CODE")
//    private SwitchRespCodes respCode;
//
//    public SwitchRespCodes getRespCode() {
//        return respCode;
//    }
//
//    public void setRespCode(SwitchRespCodes respCode) {
//        this.respCode = respCode;
//    }
//
//    @Column(name = "ACCOUNTCURRENCY")
//    private String accCurrency;
//
//    @Column(name = "WALLETACCOUNT")
//    private String walletAcc;
//
////    @Column(name = "CNICPICTUREFRONT")
////    private String cnicPictureFront;
////
////    @Column(name = "CUSTOMERPICTURE")
////    private String custPicture;
////
////    @Column(name = "CNICPICTUREBACK")
////    private String cnicPictureBack;
//
//    @Column(name = "CNICEXPIRY")
//    private String cnicExpiry;
//
//    @Column(name = "PLACEOFBIRTH")
//    private String placeOB;
//
//    @Column(name = "PROVINCE")
//    private String province;
//
//    @Column(name = "TELECOMSP")
//    private String telecomSP;
//
//    @Column(name = "FATHERNAME")
//    private String fatherName;
//
//    @Column(name = "DESTBANKCODE")
//    private String destBankCode;
//
//    @Column(name = "DESTNAYAPAYID")
//    private String destNayapayID;
//
//    @Column(name = "SRCAMOUNTCHARGE")
//    private String srcAmountCharge;
//
//    @Column(name = "DESTAMOUNTCHARGE")
//    private String destAmountCharge;
//
//    @Column(name = "ORIG_DATA_ELEMENT")
//    private String origDataElement;
//
//    @Column(name = "ACCOUNTCODE")
//    private String accCode;
//
//    @Column(name = "ATMID")
//    private String atmID;
//
//    @Column(name = "CUSTOMERNAME")
//    private String custName;
//
//    @Column(name = "COREBANKCODE")
//    private String coreBankCode;
//
//    @Column(name = "COREACCOUNT")
//    private String coreAccount;
//
//    @Column(name = "COREACCOUNTCURRENCY")
//    private String coreAccCurrency;
//
//    @Column(name = "CARDNUMBER")
//    private String cardNumber;
//
////    @Column(name = "CARDPINDATA")
////    private String cardPINData;
//
//    @Column(name = "ENABLEFLAG")
//    private String enableFlag;
//
//    @Column(name = "MERCHANTID")
//    private String merchantID;
//
//    @Column(name = "DAILYLIMIT")
//    private String dailyLimit;
//
//    @Column(name = "MONTHLYLIMIT")
//    private String monthlyLimit;
//
//    @Column(name = "YEARLYLIMIT")
//    private String yearlyLimit;
//
//    @Column(name = "STATUS")
//    private String status;
//
//    @Column(name = "STAN")
//    private String stan;
//
//    @Column(name = "RRN")
//    private String rrn;
//
//    @Column(name = "USERID")
//    private String userID;
//
//    @Column(name = "CHANNELID")
//    private String channelID;
//
//    @Column(name = "ALLOWED")
//    private String allowed;
//
//    @Column(name = "DELETETYPE")
//    private String deleteType;
//
//    @Column(name = "COMMENTS")
//    private String comments;
//
//    @Column(name = "ACCTID")
//    private String accID;
//
//    @Column(name = "ACCT_ALIAS")
//    private String accAlias;
//
//    @Column(name = "ISPRIMARY")
//    private String isPrimary;
//
//    @Column(name = "AVAILLIMIT")
//    private String availLimit;
//
//    @Column(name = "AVAILLIMITFREQ")
//    private String availLimitFreq;
//
//    @Column(name = "ACCTLIMIT")
//    private String accLimit;
//
//    @Column(name = "ACCTBALANCE")
//    private String accBalance;
//
//    @Column(name = "STATE")
//    private String state;
//
//    @Column(name = "NAYAPAYCHARGES")
//    private String nayapayCharges;
//
//    @Column(name = "DESTUSERID")
//    private String destUserID;
//
//    @Column(name = "ADDRESS")
//    private String address;
//
//    @Column(name = "CITY")
//    private String city;
//
//    @Column(name = "COUNTRY")
//    private String country;
//
//    @Column(name = "ADVANCEFLAG")
//    private String advanceFlag;
//
//    @Column(name = "SECONDARYNUMBER")
//    private String secondaryNum;
//
//    @Column(name = "ACTIVATIONTIME")
//    private String activationTime;
//
//    @Column(name = "REQUESTTIME")
//    private String requestTime;
//
//    @Column(name = "USERTOKEN")
//    private String userToken;
//
//    @Column(name = "INOUTFILTER")
//    private String inOutFilter;
//
//    @Column(name = "TYPEFILTER")
//    private String typeFilter;
//
//    @Column(name = "SEARCHTEXT")
//    private String searchText;
//
//    @Column(name = "USERNAME")
//    private String userName;
//
//    @Column(name = "GPSLATITUDE")
//    private String gpsLatitude;
//
//    @Column(name = "GPSLONGITUDE")
//    private String gpsLongtitude;
//
//    @Column(name = "MERCHANTNAME")
//    private String merchantName;
//
//    @Column(name = "MERCHANTCATEGORYID")
//    private String mercCatID;
//
//    @Column(name = "TRUSTEDFLAG")
//    private String trustedFlag;
//
//    @Column(name = "PHONENUMBER")
//    private String phoneNumber;
//
//    @Column(name = "TRANSACTIONLIMIT")
//    private String tranLimit;
//
//    @Column(name = "CATEGORYNAME")
//    private String catName;
//
//    @Column(name = "MERCHANTSTATE")
//    private String merchantState;
//
//    @Column(name = "MERCHANTENABLED")
//    private String merchantEnabled;
//
//    @Column(name = "MERCHANTBLOCKED")
//    private String merchantBlocked;
//
//    @Column(name = "MINIMUMAMOUNT")
//    private String minAmount;
//
//    @Column(name = "MAXIMUMAMOUNT")
//    private String maxAmount;
//
//    @Column(name = "SOURCECHARGETYPE")
//    private String srcChargeType;
//
//    @Column(name = "DESTINATIONCHARGPE")
//    private String destCharge;
//
//    @Column(name = "CONSUMERNO")
//    private String consumerNum;
//
//    @Column(name = "UTILCOMPANYID")
//    private String utilCompanyID;
//
//    @Column(name = "CONSUMERDETAIL")
//    private String consumerDetail;
//
//    @Column(name = "BILLSTATUS")
//    private String billStatus;
//
//    @Column(name = "DUEDATE")
//    private String dueDate;
//
//    @Column(name = "AMTWITHINDUEDATE")
//    private String amtWithinDueDate;
//
//    @Column(name = "AMTAFTERDUEDATE")
//    private String amtAfterDueDate;
//
//    @Column(name = "BILLINGMONTH")
//    private String billingMonth;
//
//    @Column(name = "DATEPAID")
//    private String datePaid;
//
//    @Column(name = "AMOUNTPAID")
//    private String amtPaid;
//
//    @Column(name = "TRANAUTHID")
//    private String tranAuthID; //auth id response
//
//    @Column(name = "RESERVED")
//    private String reserved;
//
//    @Column(name = "IDENTIFICATIONNO")
//    private String IDNum;
//
//    @Column(name = "PING")
//    private String ping;
//
//    @Column(name = "NAYAPAYTRANTYPE")
//    private String nayapayTranType;
//
//    @Column(name = "DESTUSERNAME")
//    private String destUserName;
//
//    @Column(name = "AGENTID")
//    private String agentID;
//
//    @Column(name = "REFERENCENUMBER")
//    private String refNum;
//
//    @Column(name = "INVOICEID")
//    private String invoiceID;
//
//    @Column(name = "VERIFIEDFLAG")
//    private String verifiedFlag;
//
//    @Column(name = "STARTDATE")
//    private String startDate;
//
//    @Column(name = "ENDDATE")
//    private String endDate;
//
//    @Column(name = "BLOCKEDFLAG")
//    private String blockedFlag;
//
//    @Column(name = "BANKTXNFLAG")
//    private String bankFlag;
//
//    @Column(name = "NAYAPAYTXNID")
//    private String nayapayTxnID;
//
//    @Column(name = "CREATIONDATE")
//    private String creationDate;
//
//    @Column(name = "DESTCHANNEL")
//    private String destChannel;
//
//    @Column(name = "PARENTID")
//    private String parentID;
//
//    @Column(name = "TOTALAMOUNT")
//    private String totalAmount;
//
//    @Column(name = "BANKCHARGES")
//    private String bankCharges;
//
//    @Column(name = "BANKTAXAMOUNT")
//    private String bankTxnAmount;
//
//    @Column(name = "NAYAPAYTAXAMOUNT")
//    private String nayaPayTaxAmount;
//
//    @Column(name = "DEPOSITAMOUNT")
//    private String depositAmount;
//
//    @Column(name = "BANK_MNEMONIC")
//    private String bankmnemonic;
//
//    @Transient
//    private String maskcardNumber;
//
//    @Transient
//    private String maskAccountNumber;
//
//    @Transient
//    private String maskCNIC;
//
//    @Transient
//    private String maskMobileNumber;
//
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "SUP_ID", referencedColumnName = "ID")
//    private AMLWorkFlowTeamMembers supervisor;
//
//    ////////////////////////////////////////////////////////////////////////////
//    @Column(name = "PUSH")
//    private String push;
//
//    @Column(name = "PULL")
//    private String pull;
//
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "PUSH_SUP_ID", referencedColumnName = "ID")
//    private AMLWorkFlowTeamMembers pushedSupervisorID;
//
//    @Column(name = "SUP_TEAM_ID")       //AML_WORKFLOW_TEAM_INFO : TEAMID
//    private String superviseTeamID;
//
//    @Transient
//    private AMLWorkFlowTeamMembers pushedSupervisor;
//
//    public String getSuperviseTeamID() {
//        return superviseTeamID;
//    }
//
//    public void setSuperviseTeamID(String superviseTeamID) {
//        this.superviseTeamID = superviseTeamID;
//    }
//
//    public String getPush() {
//        return push != null ? push : "0";
////        return push;
//    }
//
//    public void setPush(String push) {
//        this.push = push;
//    }
//
//    public String getPull() {
//        return pull !=null ? pull : "0";
////        return pull;
//    }
//
//    public void setPull(String pull) {
//        this.pull = pull;
//    }
//
//    public AMLWorkFlowTeamMembers getPushedSupervisor() {
//        return pushedSupervisor;
//    }
//
//    public void setPushedSupervisor(AMLWorkFlowTeamMembers pushedSupervisor) {
//        this.pushedSupervisor = pushedSupervisor;
//    }
//
//    public AMLWorkFlowTeamMembers getSupervisor() {
//        return supervisor;
//    }
//
//    public void setSupervisor(AMLWorkFlowTeamMembers supervisor) {
//        this.supervisor = supervisor;
//    }
//
//    public AMLWorkFlowTeamMembers getPushedSupervisorID() {
//        return pushedSupervisorID;
//    }
//
//    public void setPushedSupervisorID(AMLWorkFlowTeamMembers pushedSupervisorID) {
//        this.pushedSupervisorID = pushedSupervisorID;
//    }
//
//    ///////////////////////////////////////////////////////////////////////////
//
////    public LocalDateTime getDateTimeObject(String stringDate) {
////        if(stringDate == null){return null;}
////        return new LocalDateTime(Long.parseLong(stringDate));
////    }
////
////    public DateTime getDateTimeTranDT() {
//////        String yearInString = String.valueOf((int) ((Calendar.getInstance()).YEAR) );
////
////        if(this.tranDateTime == null){return null;}
////        if(this.tranDateTime.length()!=0 && this.tranDateTime.length()<14){
////            Calendar now = Calendar.getInstance();
////            return new DateTime(Long.parseLong( (String.valueOf(now.get(Calendar.YEAR))) + this.tranDateTime)   );
////        }
////        return new DateTime(Long.parseLong(this.tranDateTime));
////    }
//
//    public String getServiceName() {
//        return serviceName;
//    }
//
//    public void setServiceName(String serviceName) {
//        this.serviceName = serviceName;
//    }
//
//    public String getNayapayID() {
//        return nayapayID;
//    }
//
//    public void setNayapayID(String nayapayID) {
//        this.nayapayID = nayapayID;
//    }
//
//    public String getAccountNumber() {
//        return accountNumber;
//    }
//
//    public void setAccountNumber(String accountNumber) {
//        this.accountNumber = accountNumber;
//    }
//
//    public String getAmountTran() {
//        return amountTran;
//    }
//
//    public void setAmountTran(String amountTran) {
//        this.amountTran = amountTran;
//    }
//
//    public String getChargeFlag() {
//        return chargeFlag;
//    }
//
//    public void setChargeFlag(String chargeFlag) {
//        this.chargeFlag = chargeFlag;
//    }
//
//    public String getMobileNumber() {
//        return mobileNumber;
//    }
//
//    public void setMobileNumber(String mobileNumber) {
//        this.mobileNumber = mobileNumber;
//    }
//
//    public String getCnic() {
//        return cnic;
//    }
//
//    public void setCnic(String cnic) {
//        this.cnic = cnic;
//    }
//
//    public String getSrcAccount() {
//        return srcAccount;
//    }
//
//    public void setSrcAccount(String srcAccount) {
//        this.srcAccount = srcAccount;
//    }
//
//    public String getSrcAccountCode() {
//        return srcAccountCode;
//    }
//
//    public void setSrcAccountCode(String srcAccountCode) {
//        this.srcAccountCode = srcAccountCode;
//    }
//
//    public String getSrcAccCurrency() {
//        return srcAccCurrency;
//    }
//
//    public void setSrcAccCurrency(String srcAccCurrency) {
//        this.srcAccCurrency = srcAccCurrency;
//    }
//
//    public String getDestAccount() {
//        return destAccount;
//    }
//
//    public void setDestAccount(String destAccount) {
//        this.destAccount = destAccount;
//    }
//
//    public String getDestAccCode() {
//        return destAccCode;
//    }
//
//    public void setDestAccCode(String destAccCode) {
//        this.destAccCode = destAccCode;
//    }
//
//    public String getDestAccCurrency() {
//        return destAccCurrency;
//    }
//
//    public void setDestAccCurrency(String destAccCurrency) {
//        this.destAccCurrency = destAccCurrency;
//    }
//
//    public String getTxnRefNumber() {
//        return txnRefNumber;
//    }
//
//    public void setTxnRefNumber(String txnRefNumber) {
//        this.txnRefNumber = txnRefNumber;
//    }
//
//    public String getMotherName() {
//        return motherName;
//    }
//
//    public void setMotherName(String motherName) {
//        this.motherName = motherName;
//    }
//
//    public String getdOB() {
//        return dOB;
//    }
//
//    public void setdOB(String dOB) {
//        this.dOB = dOB;
//    }
//
//    public String getWalletCurrency() {
//        return walletCurrency;
//    }
//
//    public void setWalletCurrency(String walletCurrency) {
//        this.walletCurrency = walletCurrency;
//    }
//
//    public String getTranDateTime() {
//        return tranDateTime;
//    }
//
//    public void setTranDateTime(String tranDateTime) {
//        this.tranDateTime = tranDateTime;
//    }
//
//    public String getBankCode() {
//        return bankCode;
//    }
//
//    public void setBankCode(String bankCode) {
//        this.bankCode = bankCode;
//    }
//
//    public String getBankName() {
//        return bankName;
//    }
//
//    public void setBankName(String bankName) {
//        this.bankName = bankName;
//    }
//
//    public String getoTP() {
//        return oTP;
//    }
//
//    public void setoTP(String oTP) {
//        this.oTP = oTP;
//    }
//
////    public String getmPIN() {
////        return mPIN;
////    }
////
////    public void setmPIN(String mPIN) {
////        this.mPIN = mPIN;
////    }
//
//    public String getSrcSettleAcc() {
//        return srcSettleAcc;
//    }
//
//    public void setSrcSettleAcc(String srcSettleAcc) {
//        this.srcSettleAcc = srcSettleAcc;
//    }
//
//    public String getDestSettleAcc() {
//        return destSettleAcc;
//    }
//
//    public void setDestSettleAcc(String destSettleAcc) {
//        this.destSettleAcc = destSettleAcc;
//    }
//
////    public String getPINData() {
////        return PINData;
////    }
////
////    public void setPINData(String PINData) {
////        this.PINData = PINData;
////    }
////
////    public String getOldPINData() {
////        return oldPINData;
////    }
////
////    public void setOldPINData(String oldPINData) {
////        this.oldPINData = oldPINData;
////    }
////
////    public String getNewPINData() {
////        return newPINData;
////    }
////
////    public void setNewPINData(String newPINData) {
////        this.newPINData = newPINData;
////    }
////
////    public String getEncryptedKey() {
////        return encryptedKey;
////    }
////
////    public void setEncryptedKey(String encryptedKey) {
////        this.encryptedKey = encryptedKey;
////    }
////
////    public String getBioMetricData() {
////        return bioMetricData;
////    }
////
////    public void setBioMetricData(String bioMetricData) {
////        this.bioMetricData = bioMetricData;
////    }
//
////    public String getRespCode() {
////        return respCode;
////    }
////
////    public void setRespCode(String respCode) {
////        this.respCode = respCode;
////    }
//
//    public String getAccCurrency() {
//        return accCurrency;
//    }
//
//    public void setAccCurrency(String accCurrency) {
//        this.accCurrency = accCurrency;
//    }
//
//    public String getWalletAcc() {
//        return walletAcc;
//    }
//
//    public void setWalletAcc(String walletAcc) {
//        this.walletAcc = walletAcc;
//    }
//
////    public String getCnicPictureFront() {
////        return cnicPictureFront;
////    }
////
////    public void setCnicPictureFront(String cnicPictureFront) {
////        this.cnicPictureFront = cnicPictureFront;
////    }
////
////    public String getCustPicture() {
////        return custPicture;
////    }
////
////    public void setCustPicture(String custPicture) {
////        this.custPicture = custPicture;
////    }
////
////    public String getCnicPictureBack() {
////        return cnicPictureBack;
////    }
////
////    public void setCnicPictureBack(String cnicPictureBack) {
////        this.cnicPictureBack = cnicPictureBack;
////    }
//
//    public String getCnicExpiry() {
//        return cnicExpiry;
//    }
//
//    public void setCnicExpiry(String cnicExpiry) {
//        this.cnicExpiry = cnicExpiry;
//    }
//
//    public String getPlaceOB() {
//        return placeOB;
//    }
//
//    public void setPlaceOB(String placeOB) {
//        this.placeOB = placeOB;
//    }
//
//    public String getProvince() {
//        return province;
//    }
//
//    public void setProvince(String province) {
//        this.province = province;
//    }
//
//    public String getTelecomSP() {
//        return telecomSP;
//    }
//
//    public void setTelecomSP(String telecomSP) {
//        this.telecomSP = telecomSP;
//    }
//
//    public String getFatherName() {
//        return fatherName;
//    }
//
//    public void setFatherName(String fatherName) {
//        this.fatherName = fatherName;
//    }
//
//    public String getDestBankCode() {
//        return destBankCode;
//    }
//
//    public void setDestBankCode(String destBankCode) {
//        this.destBankCode = destBankCode;
//    }
//
//    public String getDestNayapayID() {
//        return destNayapayID;
//    }
//
//    public void setDestNayapayID(String destNayapayID) {
//        this.destNayapayID = destNayapayID;
//    }
//
//    public String getSrcAmountCharge() {
//        return srcAmountCharge;
//    }
//
//    public void setSrcAmountCharge(String srcAmountCharge) {
//        this.srcAmountCharge = srcAmountCharge;
//    }
//
//    public String getDestAmountCharge() {
//        return destAmountCharge;
//    }
//
//    public void setDestAmountCharge(String destAmountCharge) {
//        this.destAmountCharge = destAmountCharge;
//    }
//
//    public String getOrigDataElement() {
//        return origDataElement;
//    }
//
//    public void setOrigDataElement(String origDataElement) {
//        this.origDataElement = origDataElement;
//    }
//
//    public String getAccCode() {
//        return accCode;
//    }
//
//    public void setAccCode(String accCode) {
//        this.accCode = accCode;
//    }
//
//    public String getAtmID() {
//        return atmID;
//    }
//
//    public void setAtmID(String atmID) {
//        this.atmID = atmID;
//    }
//
//    public String getCustName() {
//        return custName;
//    }
//
//    public void setCustName(String custName) {
//        this.custName = custName;
//    }
//
//    public String getCoreBankCode() {
//        return coreBankCode;
//    }
//
//    public void setCoreBankCode(String coreBankCode) {
//        this.coreBankCode = coreBankCode;
//    }
//
//    public String getCoreAccount() {
//        return coreAccount;
//    }
//
//    public void setCoreAccount(String coreAccount) {
//        this.coreAccount = coreAccount;
//    }
//
//    public String getCoreAccCurrency() {
//        return coreAccCurrency;
//    }
//
//    public void setCoreAccCurrency(String coreAccCurrency) {
//        this.coreAccCurrency = coreAccCurrency;
//    }
//
//    public String getCardNumber() {
//        return cardNumber;
//    }
//
//    public void setCardNumber(String cardNumber) {
//        this.cardNumber = cardNumber;
//    }
//
////    public String getCardPINData() {
////        return cardPINData;
////    }
////
////    public void setCardPINData(String cardPINData) {
////        this.cardPINData = cardPINData;
////    }
//
//    public String getEnableFlag() {
//        return enableFlag;
//    }
//
//    public void setEnableFlag(String enableFlag) {
//        this.enableFlag = enableFlag;
//    }
//
//    public String getMerchantID() {
//        return merchantID;
//    }
//
//    public void setMerchantID(String merchantID) {
//        this.merchantID = merchantID;
//    }
//
//    public String getDailyLimit() {
//        return dailyLimit;
//    }
//
//    public void setDailyLimit(String dailyLimit) {
//        this.dailyLimit = dailyLimit;
//    }
//
//    public String getMonthlyLimit() {
//        return monthlyLimit;
//    }
//
//    public void setMonthlyLimit(String monthlyLimit) {
//        this.monthlyLimit = monthlyLimit;
//    }
//
//    public String getYearlyLimit() {
//        return yearlyLimit;
//    }
//
//    public void setYearlyLimit(String yearlyLimit) {
//        this.yearlyLimit = yearlyLimit;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public String getStan() {
//        return stan;
//    }
//
//    public void setStan(String stan) {
//        this.stan = stan;
//    }
//
//    public String getRrn() {
//        return rrn;
//    }
//
//    public void setRrn(String rrn) {
//        this.rrn = rrn;
//    }
//
//    public String getUserID() {
//        return userID;
//    }
//
//    public void setUserID(String userID) {
//        this.userID = userID;
//    }
//
//    public String getChannelID() {
//        return channelID;
//    }
//
//    public void setChannelID(String channelID) {
//        this.channelID = channelID;
//    }
//
//    public String getAllowed() {
//        return allowed;
//    }
//
//    public void setAllowed(String allowed) {
//        this.allowed = allowed;
//    }
//
//    public String getDeleteType() {
//        return deleteType;
//    }
//
//    public void setDeleteType(String deleteType) {
//        this.deleteType = deleteType;
//    }
//
//    public String getComments() {
//        return comments;
//    }
//
//    public void setComments(String comments) {
//        this.comments = comments;
//    }
//
//    public String getAccID() {
//        return accID;
//    }
//
//    public void setAccID(String accID) {
//        this.accID = accID;
//    }
//
//    public String getAccAlias() {
//        return accAlias;
//    }
//
//    public void setAccAlias(String accAlias) {
//        this.accAlias = accAlias;
//    }
//
//    public String getIsPrimary() {
//        return isPrimary;
//    }
//
//    public void setIsPrimary(String isPrimary) {
//        this.isPrimary = isPrimary;
//    }
//
//    public String getAvailLimit() {
//        return availLimit;
//    }
//
//    public void setAvailLimit(String availLimit) {
//        this.availLimit = availLimit;
//    }
//
//    public String getAvailLimitFreq() {
//        return availLimitFreq;
//    }
//
//    public void setAvailLimitFreq(String availLimitFreq) {
//        this.availLimitFreq = availLimitFreq;
//    }
//
//    public String getAccLimit() {
//        return accLimit;
//    }
//
//    public void setAccLimit(String accLimit) {
//        this.accLimit = accLimit;
//    }
//
//    public String getAccBalance() {
//        return accBalance;
//    }
//
//    public void setAccBalance(String accBalance) {
//        this.accBalance = accBalance;
//    }
//
//    public String getState() {
//        return state;
//    }
//
//    public void setState(String state) {
//        this.state = state;
//    }
//
//    public String getNayapayCharges() {
//        return nayapayCharges;
//    }
//
//    public void setNayapayCharges(String nayapayCharges) {
//        this.nayapayCharges = nayapayCharges;
//    }
//
//    public String getDestUserID() {
//        return destUserID;
//    }
//
//    public void setDestUserID(String destUserID) {
//        this.destUserID = destUserID;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }
//
//    public String getCity() {
//        return city;
//    }
//
//    public void setCity(String city) {
//        this.city = city;
//    }
//
//    public String getCountry() {
//        return country;
//    }
//
//    public void setCountry(String country) {
//        this.country = country;
//    }
//
//    public String getAdvanceFlag() {
//        return advanceFlag;
//    }
//
//    public void setAdvanceFlag(String advanceFlag) {
//        this.advanceFlag = advanceFlag;
//    }
//
//    public String getSecondaryNum() {
//        return secondaryNum;
//    }
//
//    public void setSecondaryNum(String secondaryNum) {
//        this.secondaryNum = secondaryNum;
//    }
//
//    public String getActivationTime() {
//        return activationTime;
//    }
//
//    public void setActivationTime(String activationTime) {
//        this.activationTime = activationTime;
//    }
//
//    public String getRequestTime() {
//        return requestTime;
//    }
//
//    public void setRequestTime(String requestTime) {
//        this.requestTime = requestTime;
//    }
//
//    public String getUserToken() {
//        return userToken;
//    }
//
//    public void setUserToken(String userToken) {
//        this.userToken = userToken;
//    }
//
//    public String getInOutFilter() {
//        return inOutFilter;
//    }
//
//    public void setInOutFilter(String inOutFilter) {
//        this.inOutFilter = inOutFilter;
//    }
//
//    public String getTypeFilter() {
//        return typeFilter;
//    }
//
//    public void setTypeFilter(String typeFilter) {
//        this.typeFilter = typeFilter;
//    }
//
//    public String getSearchText() {
//        return searchText;
//    }
//
//    public void setSearchText(String searchText) {
//        this.searchText = searchText;
//    }
//
//    public String getUserName() {
//        return userName;
//    }
//
//    public void setUserName(String userName) {
//        this.userName = userName;
//    }
//
//    public String getGpsLatitude() {
//        return gpsLatitude;
//    }
//
//    public void setGpsLatitude(String gpsLatitude) {
//        this.gpsLatitude = gpsLatitude;
//    }
//
//    public String getGpsLongtitude() {
//        return gpsLongtitude;
//    }
//
//    public void setGpsLongtitude(String gpsLongtitude) {
//        this.gpsLongtitude = gpsLongtitude;
//    }
//
//    public String getMerchantName() {
//        return merchantName;
//    }
//
//    public void setMerchantName(String merchantName) {
//        this.merchantName = merchantName;
//    }
//
//    public String getMercCatID() {
//        return mercCatID;
//    }
//
//    public void setMercCatID(String mercCatID) {
//        this.mercCatID = mercCatID;
//    }
//
//    public String getTrustedFlag() {
//        return trustedFlag;
//    }
//
//    public void setTrustedFlag(String trustedFlag) {
//        this.trustedFlag = trustedFlag;
//    }
//
//    public String getPhoneNumber() {
//        return phoneNumber;
//    }
//
//    public void setPhoneNumber(String phoneNumber) {
//        this.phoneNumber = phoneNumber;
//    }
//
//    public String getTranLimit() {
//        return tranLimit;
//    }
//
//    public void setTranLimit(String tranLimit) {
//        this.tranLimit = tranLimit;
//    }
//
//    public String getCatName() {
//        return catName;
//    }
//
//    public void setCatName(String catName) {
//        this.catName = catName;
//    }
//
//    public String getMerchantState() {
//        return merchantState;
//    }
//
//    public void setMerchantState(String merchantState) {
//        this.merchantState = merchantState;
//    }
//
//    public String getMerchantEnabled() {
//        return merchantEnabled;
//    }
//
//    public void setMerchantEnabled(String merchantEnabled) {
//        this.merchantEnabled = merchantEnabled;
//    }
//
//    public String getMerchantBlocked() {
//        return merchantBlocked;
//    }
//
//    public void setMerchantBlocked(String merchantBlocked) {
//        this.merchantBlocked = merchantBlocked;
//    }
//
//    public String getMinAmount() {
//        return minAmount;
//    }
//
//    public void setMinAmount(String minAmount) {
//        this.minAmount = minAmount;
//    }
//
//    public String getMaxAmount() {
//        return maxAmount;
//    }
//
//    public void setMaxAmount(String maxAmount) {
//        this.maxAmount = maxAmount;
//    }
//
//    public String getSrcChargeType() {
//        return srcChargeType;
//    }
//
//    public void setSrcChargeType(String srcChargeType) {
//        this.srcChargeType = srcChargeType;
//    }
//
//    public String getDestCharge() {
//        return destCharge;
//    }
//
//    public void setDestCharge(String destCharge) {
//        this.destCharge = destCharge;
//    }
//
//    public String getConsumerNum() {
//        return consumerNum;
//    }
//
//    public void setConsumerNum(String consumerNum) {
//        this.consumerNum = consumerNum;
//    }
//
//    public String getUtilCompanyID() {
//        return utilCompanyID;
//    }
//
//    public void setUtilCompanyID(String utilCompanyID) {
//        this.utilCompanyID = utilCompanyID;
//    }
//
//    public String getConsumerDetail() {
//        return consumerDetail;
//    }
//
//    public void setConsumerDetail(String consumerDetail) {
//        this.consumerDetail = consumerDetail;
//    }
//
//    public String getBillStatus() {
//        return billStatus;
//    }
//
//    public void setBillStatus(String billStatus) {
//        this.billStatus = billStatus;
//    }
//
//    public String getDueDate() {
//        return dueDate;
//    }
//
//    public void setDueDate(String dueDate) {
//        this.dueDate = dueDate;
//    }
//
//    public String getAmtWithinDueDate() {
//        return amtWithinDueDate;
//    }
//
//    public void setAmtWithinDueDate(String amtWithinDueDate) {
//        this.amtWithinDueDate = amtWithinDueDate;
//    }
//
//    public String getAmtAfterDueDate() {
//        return amtAfterDueDate;
//    }
//
//    public void setAmtAfterDueDate(String amtAfterDueDate) {
//        this.amtAfterDueDate = amtAfterDueDate;
//    }
//
//    public String getBillingMonth() {
//        return billingMonth;
//    }
//
//    public void setBillingMonth(String billingMonth) {
//        this.billingMonth = billingMonth;
//    }
//
//    public String getDatePaid() {
//        return datePaid;
//    }
//
//    public void setDatePaid(String datePaid) {
//        this.datePaid = datePaid;
//    }
//
//    public String getAmtPaid() {
//        return amtPaid;
//    }
//
//    public void setAmtPaid(String amtPaid) {
//        this.amtPaid = amtPaid;
//    }
//
//    public String getTranAuthID() {
//        return tranAuthID;
//    }
//
//    public void setTranAuthID(String tranAuthID) {
//        this.tranAuthID = tranAuthID;
//    }
//
//    public String getReserved() {
//        return reserved;
//    }
//
//    public void setReserved(String reserved) {
//        this.reserved = reserved;
//    }
//
//    public String getIDNum() {
//        return IDNum;
//    }
//
//    public void setIDNum(String IDNum) {
//        this.IDNum = IDNum;
//    }
//
//    public String getPing() {
//        return ping;
//    }
//
//    public void setPing(String ping) {
//        this.ping = ping;
//    }
//
//    public String getNayapayTranType() {
//        return nayapayTranType;
//    }
//
//    public void setNayapayTranType(String nayapayTranType) {
//        this.nayapayTranType = nayapayTranType;
//    }
//
//    public String getDestUserName() {
//        return destUserName;
//    }
//
//    public void setDestUserName(String destUserName) {
//        this.destUserName = destUserName;
//    }
//
//    public String getAgentID() {
//        return agentID;
//    }
//
//    public void setAgentID(String agentID) {
//        this.agentID = agentID;
//    }
//
//    public String getRefNum() {
//        return refNum;
//    }
//
//    public void setRefNum(String refNum) {
//        this.refNum = refNum;
//    }
//
//    public String getInvoiceID() {
//        return invoiceID;
//    }
//
//    public void setInvoiceID(String invoiceID) {
//        this.invoiceID = invoiceID;
//    }
//
//    public String getVerifiedFlag() {
//        return verifiedFlag;
//    }
//
//    public void setVerifiedFlag(String verifiedFlag) {
//        this.verifiedFlag = verifiedFlag;
//    }
//
//    public String getStartDate() {
//        return startDate;
//    }
//
//    public void setStartDate(String startDate) {
//        this.startDate = startDate;
//    }
//
//    public String getEndDate() {
//        return endDate;
//    }
//
//    public void setEndDate(String endDate) {
//        this.endDate = endDate;
//    }
//
//    public String getBlockedFlag() {
//        return blockedFlag;
//    }
//
//    public void setBlockedFlag(String blockedFlag) {
//        this.blockedFlag = blockedFlag;
//    }
//
//    public String getBankFlag() {
//        return bankFlag;
//    }
//
//    public void setBankFlag(String bankFlag) {
//        this.bankFlag = bankFlag;
//    }
//
//    public String getNayapayTxnID() {
//        return nayapayTxnID;
//    }
//
//    public void setNayapayTxnID(String nayapayTxnID) {
//        this.nayapayTxnID = nayapayTxnID;
//    }
//
//    public String getCreationDate() {
//        return creationDate;
//    }
//
//    public void setCreationDate(String creationDate) {
//        this.creationDate = creationDate;
//    }
//
//    public String getDestChannel() {
//        return destChannel;
//    }
//
//    public void setDestChannel(String destChannel) {
//        this.destChannel = destChannel;
//    }
//
//    public String getParentID() {
//        return parentID;
//    }
//
//    public void setParentID(String parentID) {
//        this.parentID = parentID;
//    }
//
//    public String getTotalAmount() {
//        return totalAmount;
//    }
//
//    public void setTotalAmount(String totalAmount) {
//        this.totalAmount = totalAmount;
//    }
//
//    public String getBankCharges() {
//        return bankCharges;
//    }
//
//    public void setBankCharges(String bankCharges) {
//        this.bankCharges = bankCharges;
//    }
//
//    public String getBankTxnAmount() {
//        return bankTxnAmount;
//    }
//
//    public void setBankTxnAmount(String bankTxnAmount) {
//        this.bankTxnAmount = bankTxnAmount;
//    }
//
//    public String getNayaPayTaxAmount() {
//        return nayaPayTaxAmount;
//    }
//
//    public void setNayaPayTaxAmount(String nayaPayTaxAmount) {
//        this.nayaPayTaxAmount = nayaPayTaxAmount;
//    }
//
//    public String getDepositAmount() {
//        return depositAmount;
//    }
//
//    public void setDepositAmount(String depositAmount) {
//        this.depositAmount = depositAmount;
//    }
//
//    public String getBankmnemonic() {
//        return bankmnemonic;
//    }
//
//    public void setBankmnemonic(String bankmnemonic) {
//        this.bankmnemonic = bankmnemonic;
//    }
//
//    public String getMaskcardNumber() {
//        return maskcardNumber;
//    }
//
//    public void setMaskcardNumber(String maskcardNumber) {
//        this.maskcardNumber = maskcardNumber;
//    }
//
//    public String getMaskAccountNumber() {
//        return maskAccountNumber;
//    }
//
//    public void setMaskAccountNumber(String maskAccountNumber) {
//        this.maskAccountNumber = maskAccountNumber;
//    }
//
//    public String getMaskCNIC() {
//        return maskCNIC;
//    }
//
//    public void setMaskCNIC(String maskCNIC) {
//        this.maskCNIC = maskCNIC;
//    }
//
//    public String getMaskMobileNumber() {
//        return maskMobileNumber;
//    }
//
//    public void setMaskMobileNumber(String maskMobileNumber) {
//        this.maskMobileNumber = maskMobileNumber;
//    }
//
//    @Override
//    public String toString() {
//        return "WSLog: TxnRefNumber = " + txnRefNumber ;
//    }
//}
