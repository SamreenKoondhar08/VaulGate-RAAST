package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.services.EnumCaptions;

import javax.xml.bind.annotation.XmlRootElement;
import java.time.LocalDateTime;
@XmlRootElement
public class TransactionPortal {
    private String agentid;
    private String destagentid;

    private String trantype;

    private String txnRefNumber;
    private String tranDateTime;
    private String amountTran;
    private String respCode;
    private String paymentMethod;
    private String tranCurrency;


    //FOR REFUND PURPOSES
    private String refundMemo;
    private String refundDocumentBase64;
    private String refundDocumentName;
    private String refundUploadDateTime;


//    //FOR SUB AGENT TRANSFERS
//    private SubAgentInformation toSubAgent;
//    private String subAgentRating;

    //FOR SUB AGENT TRANSFERS
    private AgentListObj toSubAgent;
    private String subAgentRating;

    //FOR SuperAgentPerspectiveAgentToAgentTransfers
    private AgentListObj fromSubAgent;


    //Adding Commission Filed
    private String commission;

    private String businessname;
    private String address;
    private String destbusinessname;
    private String destaddress;


    public TransactionPortal() {
    }

    public TransactionPortal(String txnRefNumber, String tranDateTime, String amountTran, String respCode, String paymentMethod, String tranCurrency) {
        this.txnRefNumber = txnRefNumber;
        this.tranDateTime = tranDateTime;
        this.amountTran = amountTran;
        this.respCode = respCode;
        this.paymentMethod = paymentMethod;
        this.tranCurrency = tranCurrency;
    }

    public TransactionPortal(String txnRefNumber, String tranDateTime, String amountTran, String respCode, String paymentMethod, String tranCurrency, String refundMemo, String refundDocumentBase64, String refundDocumentName, String refundUploadDateTime) {
        this.txnRefNumber = txnRefNumber;
        this.tranDateTime = tranDateTime;
        this.amountTran = amountTran;
        this.respCode = respCode;
        this.paymentMethod = paymentMethod;
        this.tranCurrency = tranCurrency;
        this.refundMemo = refundMemo;
        this.refundDocumentBase64 = refundDocumentBase64;
        this.refundDocumentName = refundDocumentName;
        this.refundUploadDateTime = refundUploadDateTime;
    }

    public String getTxnRefNumber() {
        return txnRefNumber;
    }

    public void setTxnRefNumber(String txnRefNumber) {
        this.txnRefNumber = txnRefNumber;
    }

    public String getTranDateTime() {
        return tranDateTime;
    }

    public void setTranDateTime(String tranDateTime) {
        this.tranDateTime = tranDateTime;
    }

    public String getAmountTran() {
        return amountTran;
    }

    public void setAmountTran(String amountTran) {
        this.amountTran = amountTran;
    }

    public String getRespCode() {
        return respCode;
    }

    public void setRespCode(String respCode) {
        this.respCode = respCode;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getTranCurrency() {
        return tranCurrency;
    }

    public void setTranCurrency(String tranCurrency) {
        this.tranCurrency = tranCurrency;
    }

    public LocalDateTime getDateTimeTranDT() {
        if(this.tranDateTime == null){return null;}
        if(this.tranDateTime.length()!=0 && this.tranDateTime.length()==14){
            return LocalDateTime.of(
                    Integer.parseInt(this.tranDateTime.substring(0,4))
                    , Integer.parseInt(this.tranDateTime.substring(4,6))
                    , Integer.parseInt(this.tranDateTime.substring(6,8))
                    , Integer.parseInt(this.tranDateTime.substring(8,10))
                    , Integer.parseInt(this.tranDateTime.substring(10,12))
                    , Integer.parseInt(this.tranDateTime.substring(12,14))
            );
        }

        return null;
    }

    public String getRefundMemo() {
        return refundMemo;
    }

    public void setRefundMemo(String refundMemo) {
        this.refundMemo = refundMemo;
    }


    public String getRefundUploadDateTime() {
        return refundUploadDateTime;
    }

    public void setRefundUploadDateTime(String refundUploadDateTime) {
        this.refundUploadDateTime = refundUploadDateTime;
    }

    public String getRefundDocumentBase64() {
        return refundDocumentBase64;
    }

    public void setRefundDocumentBase64(String refundDocumentBase64) {
        this.refundDocumentBase64 = refundDocumentBase64;
    }

    public String getRefundDocumentName() {
        return refundDocumentName;
    }

    public void setRefundDocumentName(String refundDocumentName) {
        this.refundDocumentName = refundDocumentName;
    }

    public AgentListObj getToSubAgent() {
        return toSubAgent;
    }

    public void setToSubAgent(AgentListObj toSubAgent) {
        this.toSubAgent = toSubAgent;
    }

    public String getSubAgentRating() {
        return subAgentRating;
    }

    public void setSubAgentRating(String subAgentRating) {
        this.subAgentRating = subAgentRating;
    }

    public String getCommission() {
        return commission;
    }

    public void setCommission(String commission) {
        this.commission = commission;
    }


    //ENUM METHODS TO DISPLAY MAPPED VALUES

    public EnumCaptions.TransactionResponseCodeEnum getTransactionResponseCodeEnumName() {
        return EnumCaptions.TransactionResponseCodeEnum.valueOfKey(this.respCode);
//        return transactionResponseCode;
    }

    public EnumCaptions.TransactionPaymentMethodEnum getTransactionPaymentMethodEnumName() {
        return EnumCaptions.TransactionPaymentMethodEnum.valueOfKey(this.paymentMethod);
//        return transactionResponseCode;
    }

    public AgentListObj getFromSubAgent() {
        return fromSubAgent;
    }

    public void setFromSubAgent(AgentListObj fromSubAgent) {
        this.fromSubAgent = fromSubAgent;
    }

    public String getTrantype() {
        return trantype;
    }

    public void setTrantype(String trantype) {
        this.trantype = trantype;
    }

    public String getAgentid() {
        return agentid;
    }

    public void setAgentid(String agentid) {
        this.agentid = agentid;
    }

    public String getDestagentid() {
        return destagentid;
    }

    public void setDestagentid(String destagentid) {
        this.destagentid = destagentid;
    }

    public String getBusinessname() {
        return businessname;
    }

    public void setBusinessname(String businessname) {
        this.businessname = businessname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDestbusinessname() {
        return destbusinessname;
    }

    public void setDestbusinessname(String destbusinessname) {
        this.destbusinessname = destbusinessname;
    }

    public String getDestaddress() {
        return destaddress;
    }

    public void setDestaddress(String destaddress) {
        this.destaddress = destaddress;
    }
}
