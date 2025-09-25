package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import com.gmail.moeez.spring.Backend.Models.Wallet.WalletWorkFlow;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.util.List;

/**
 * Created by HP on 4/27/2017.
 */
@Entity
@Table(name = "CMS_PRODUCTDETAIL")
//@PrimaryKeyJoinColumn(name = "PRODUCTDETAIL_ID")
public class CMSProductDetail implements IEntity<String> {
    @Id
    @GeneratedValue(generator="CMS_PRODDETAILS_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_PRODDETAILS_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_PRODDETAILS_SEQ")
            })
    private Long PRODUCTDETAIL_ID;

    private String PRODUCT_ID;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TRACKFORMAT_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="CMS_PRODUCTDETAIL_CMS_TRA_FK1")
    private CMSTrackFormat TRACKFORMAT_ID;

    private Long CARDMACHINE_ID;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PANFORMAT_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="CMS_PRODUCTDETAIL_CMS_PAN_FK1")
    private CMSPANFormat PANFORMAT_ID;

    private Long PRINTFORMAT_ID;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EMBOSSINGFORMAT_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="CMS_PRODUCTDETAIL_CMS_CAR_FK1")
    private CMSEmbossingFormat EMBOSSINGFORMAT_ID;

    private boolean TRACK1_REQ;
    private boolean TRACK2_REQ;
    private boolean TRACK3_REQ;
    private boolean RECARDABLE;
    private String PRODUCT_LIFE;
    private boolean CVVREQUIRED;
    private boolean CVV2REQUIRED;
    private boolean ISDEFAULT_ADC;
    private String VALIDYEARS_RENEWAL;
    private boolean REGENERATE_PAN;
    private boolean DEACTIVATE_ON_RENEW;
    private String MAX_SUPPLEMENTARY_ALLOWED;
    private String MAXCARDPERCUSTOMER;

    @Column(name="WALLET_ACCESS_TYPE")
    private String WalletAccessType;
//
//    @Column(name="QR_ACCOUNT_TYPE")
//    private String QRProductType;

    // Author: Asim Shahzad, Date: 20th Dec 2017, Desc: Added for enabling PAN range for card number generation
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PANRANGE_ID", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
    @ForeignKey(name="CMS_PRODUCTDETAIL_CMS_PRO_FK1")
    private CMSPANRange panRange;
    //=========================================================================================================

    @Column(name="AGENT_TYPE")
    private String AgentType;

    @Column(name="AGENT_PARENT")
    private String AgentParent;

    //Commented By Dawood Because of Invalid Identitifier error

//    @Column(name="SERVICE_CODE")
//    private String serviceCode;

    // Author: Asim Shahzad, Date: 2nd Aug 2019, Desc: Added for tagging work flow to the product
//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "WORK_FLOW_ID", insertable = true, updatable = true)
//    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//    @ForeignKey(name="CMS_PRODUCTDETAIL_WORK_FLOW_FK")
//    private WalletWorkFlow workFlow;
    //=========================================================================================================

    @Transient
    List<String> listQRPanConfig;

    @Transient
    List<String> listAgentTxns;

    @Transient
    List<String> listCustTxns;

    @Transient
    List<String> listAgentAccts;

    @Transient
    List<String> listAgentChannels;

    @Transient
    List<String> listAgentComm;

    @Transient
    private String amount;

    //Commented By Dawood because of Invalid Identifier Error

//    @Column(name="PREP_PROD_AMOUNT")
//    private String preAmount;

//    @Column(name="RENEWAL_DAYS")
//    private String renewalDays;

//    @Column(name="IS_RENEWABLE")
//    private boolean isRenewable;

//    @Column(name="FIRST_CARD_STATUS")
//    private String firstCardStatus;

//    @OneToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "FRAUD_PROFILE_ID")
//    @ForeignKey(name = "product_fraud_fk")
//    private FraudProfile fraudProfileID;

    public CMSProductDetail()
    {}

    public Long getPRODUCTDETAIL_ID() {
        return PRODUCTDETAIL_ID;
    }

    public void setPRODUCTDETAIL_ID(Long ProdDetail_ID) {
        this.PRODUCTDETAIL_ID = ProdDetail_ID;
    }

    public String getPRODUCT_ID() {
        return PRODUCT_ID;
    }

    public void setPRODUCT_ID(String productID) {
        this.PRODUCT_ID = productID;
    }

    public CMSTrackFormat getTRACKFORMAT_ID() {
        return TRACKFORMAT_ID;
    }

    public void setTRACKFORMAT_ID(CMSTrackFormat trackFormat) {
        this.TRACKFORMAT_ID = trackFormat;
    }

    public Long getCARDMACHINE_ID() {
        return CARDMACHINE_ID;
    }

    public void setCARDMACHINE_ID(Long cardMachineID) {
        this.CARDMACHINE_ID = cardMachineID;
    }

    public CMSPANFormat getPANFORMAT_ID() {
        return PANFORMAT_ID;
    }

    public void setPANFORMAT_ID(CMSPANFormat PANFormatID) {
        this.PANFORMAT_ID = PANFormatID;
    }

    public Long getPRINTFORMAT_ID() {
        return PRINTFORMAT_ID;
    }

    public void setPRINTFORMAT_ID(Long printFormatID) {
        this.PRINTFORMAT_ID = printFormatID;
    }

    public CMSEmbossingFormat getEMBOSSINGFORMAT_ID() {
        return EMBOSSINGFORMAT_ID;
    }

    public void setEMBOSSINGFORMAT_ID(CMSEmbossingFormat embossingFormatID) {
        this.EMBOSSINGFORMAT_ID = embossingFormatID;
    }

    public boolean isTRACK1_REQ() {
        return TRACK1_REQ;
    }

    public void setTRACK1_REQ(boolean isTrack1Required) {
        this.TRACK1_REQ = isTrack1Required;
    }

    public boolean isTRACK2_REQ() {
        return TRACK2_REQ;
    }

    public void setTRACK2_REQ(boolean isTrack2Required) {
        this.TRACK2_REQ = isTrack2Required;
    }

    public boolean isTRACK3_REQ() {
        return TRACK3_REQ;
    }

    public void setTRACK3_REQ(boolean isTrack3Required) {
        this.TRACK3_REQ = isTrack3Required;
    }

    public boolean isRECARDABLE() {
        return RECARDABLE;
    }

    public void setRECARDABLE(boolean isRecardable) {
        this.RECARDABLE = isRecardable;
    }

    public String getPRODUCT_LIFE() {
        return PRODUCT_LIFE;
    }

    public void setPRODUCT_LIFE(String productLife) {
        this.PRODUCT_LIFE = productLife;
    }

    public boolean isCVVREQUIRED() {
        return CVVREQUIRED;
    }

    public void setCVVREQUIRED(boolean isCVVRequired) {
        this.CVVREQUIRED = isCVVRequired;
    }

    public boolean isCVV2REQUIRED() {
        return CVV2REQUIRED;
    }

    public void setCVV2REQUIRED(boolean isCVV2Required) {
        this.CVV2REQUIRED = isCVV2Required;
    }

    public boolean ISDEFAULT_ADC() {
        return ISDEFAULT_ADC;
    }

    public void setISDEFAULT_ADC(boolean isDefaultADC) {
        this.ISDEFAULT_ADC = isDefaultADC;
    }

    public String getVALIDYEARS_RENEWAL() {
        return VALIDYEARS_RENEWAL;
    }

    public void setVALIDYEARS_RENEWAL(String validYearsRenewal) {
        this.VALIDYEARS_RENEWAL = validYearsRenewal;
    }

    public boolean isREGENERATE_PAN() {
        return REGENERATE_PAN;
    }

    public void setREGENERATE_PAN(boolean regeneratePan) {
        this.REGENERATE_PAN = regeneratePan;
    }

    public boolean isDEACTIVATE_ON_RENEW() {
        return DEACTIVATE_ON_RENEW;
    }

    public void setDEACTIVATE_ON_RENEW(boolean deactivateOnRenew) {
        this.DEACTIVATE_ON_RENEW = deactivateOnRenew;
    }

    public String getMAX_SUPPLEMENTARY_ALLOWED() {
        return MAX_SUPPLEMENTARY_ALLOWED;
    }

    public void setMAX_SUPPLEMENTARY_ALLOWED(String maxSupplementaryAllowed) {
        this.MAX_SUPPLEMENTARY_ALLOWED = maxSupplementaryAllowed;
    }

    public String getMAXCARDPERCUSTOMER() {
        return MAXCARDPERCUSTOMER;
    }

    public void setMAXCARDPERCUSTOMER(String max_card_per_customer) {
        this.MAXCARDPERCUSTOMER = max_card_per_customer;
    }

    @Override
    public String getId() {
        return null;
    }

    @Override
    public void setId(String s) {

    }

    // Author: Asim Shahzad, Date: 20th Dec 2017, Desc: Added for enabling PAN range for card number generation
    public CMSPANRange getPanRange() {
        return panRange;
    }

    public void setPanRange(CMSPANRange panRange) {
        this.panRange = panRange;
    }
    //=========================================================================================================


    public String getWalletAccessType() {
        return WalletAccessType;
    }

    public void setWalletAccessType(String walletAccessType) {
        WalletAccessType = walletAccessType;
    }

//    public String getQRProductType() {
//        return QRProductType;
//    }
//
//    public void setQRProductType(String QRProductType) {
//        this.QRProductType = QRProductType;
//    }

    public List<String> getListQRPanConfig() {
        return listQRPanConfig;
    }

    public void setListQRPanConfig(List<String> listQRPanConfig) {
        this.listQRPanConfig = listQRPanConfig;
    }

    public String getAgentType() {
        return AgentType;
    }

    public void setAgentType(String agentType) {
        AgentType = agentType;
    }

    public String getAgentParent() {
        return AgentParent;
    }

    public void setAgentParent(String agentParent) {
        AgentParent = agentParent;
    }

    public List<String> getListAgentTxns() {
        return listAgentTxns;
    }

    public void setListAgentTxns(List<String> listAgentTxns) {
        this.listAgentTxns = listAgentTxns;
    }

    public List<String> getListCustTxns() {
        return listCustTxns;
    }

    public void setListCustTxns(List<String> listCustTxns) {
        this.listCustTxns = listCustTxns;
    }

    public List<String> getListAgentAccts() {
        return listAgentAccts;
    }

    public void setListAgentAccts(List<String> listAgentAccts) {
        this.listAgentAccts = listAgentAccts;
    }

    public List<String> getListAgentChannels() {
        return listAgentChannels;
    }

    public void setListAgentChannels(List<String> listAgentChannels) {
        this.listAgentChannels = listAgentChannels;
    }

    public List<String> getListAgentComm() {
        return listAgentComm;
    }

    public void setListAgentComm(List<String> listAgentComm) {
        this.listAgentComm = listAgentComm;
    }


//    public FraudProfile getFraudProfileID() {
//        return fraudProfileID;
//    }
//
//    public void setFraudProfileID(FraudProfile fraudProfileID) {
//        this.fraudProfileID = fraudProfileID;
//    }

//    public String getServiceCode() {
//        return serviceCode;
//    }
//
//    public void setServiceCode(String serviceCode) {
//        this.serviceCode = serviceCode;
//    }

    public String getAmount() {
        return amount;
    }

//    public String getPreAmount() {
//        return preAmount;
//    }
//
//    public void setPreAmount(String preAmount) {
//        this.preAmount = preAmount;
//    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

//    public String getRenewalDays() {
//        return renewalDays;
//    }
//
//    public void setRenewalDays(String renewalDays) {
//        this.renewalDays = renewalDays;
//    }

//    public boolean getIsRenewable() {
//        return isRenewable;
//    }
//
//    public void setIsRenewable(boolean isRenewable) {
//        this.isRenewable = isRenewable;
//    }

//    public String isFirstCardStatus() {
//        return firstCardStatus;
//    }
//
//    public String getFirstCardStatus() {
//        return firstCardStatus;
//    }
//
//    public void setFirstCardStatus(String firstCardStatus) {
//        this.firstCardStatus = firstCardStatus;
//    }

//    public boolean isRenewable() {
//        return isRenewable;
//    }
//
//    public void setRenewable(boolean renewable) {
//        isRenewable = renewable;
//    }

//    public WalletWorkFlow getWorkFlow() {
//        return workFlow;
//    }
//
//    public void setWorkFlow(WalletWorkFlow workFlow) {
//        this.workFlow = workFlow;
//    }

//    public String getFormattedAmount(){
//        String str = "";
//        if(getPreAmount()!=null) {
//            str = getPreAmount();
//            str = String.valueOf(Long.parseLong(str));
//            return str.substring(0, str.length() - 2) + "." + str.substring(str.length() - 2);
//        }
//        return str;
//    }

    @Override
    public String toString() {
        return PRODUCT_ID + PRODUCTDETAIL_ID;
    }
}
