package com.gmail.moeez.spring.Backend.Models.Agents;

import java.util.List;

public class SuperAgentInformation {
    private String superAgentID;
    private String base64ProfileImageData;
//    private String merchantType;

    private String walletUSDBalance;
    private String minimumWalletUSDBalanceLimit;

    private String walletCDFBalance;
    private String minimumWalletCDFBalanceLimit;

    private String userid;

    private String address;
    private String businessname;

    private List<AgentInformation> agentInformationList;
//    private List<SubAgentInformation> subAgentInformationList;


    public SuperAgentInformation() {
    }

    public String getSuperAgentID() {
        return superAgentID;
    }

    public void setSuperAgentID(String superAgentID) {
        this.superAgentID = superAgentID;
    }

    public String getBase64ProfileImageData() {
        return base64ProfileImageData;
    }

    public void setBase64ProfileImageData(String base64ProfileImageData) {
        this.base64ProfileImageData = base64ProfileImageData;
    }

//    public String getMerchantType() {
//        return merchantType;
//    }
//
//    public void setMerchantType(String merchantType) {
//        this.merchantType = merchantType;
//    }

    public String getWalletUSDBalance() {
        return walletUSDBalance;
    }

    public void setWalletUSDBalance(String walletUSDBalance) {
        this.walletUSDBalance = walletUSDBalance;
    }

    public String getWalletCDFBalance() {
        return walletCDFBalance;
    }

    public void setWalletCDFBalance(String walletCDFBalance) {
        this.walletCDFBalance = walletCDFBalance;
    }

    public String getMinimumWalletUSDBalanceLimit() {
        return minimumWalletUSDBalanceLimit;
    }

    public void setMinimumWalletUSDBalanceLimit(String minimumWalletUSDBalanceLimit) {
        this.minimumWalletUSDBalanceLimit = minimumWalletUSDBalanceLimit;
    }

    public String getMinimumWalletCDFBalanceLimit() {
        return minimumWalletCDFBalanceLimit;
    }

    public void setMinimumWalletCDFBalanceLimit(String minimumWalletCDFBalanceLimit) {
        this.minimumWalletCDFBalanceLimit = minimumWalletCDFBalanceLimit;
    }

//    public List<SubAgentInformation> getSubAgentInformationList() {
//        return subAgentInformationList;
//    }
//
//    public void setSubAgentInformationList(List<SubAgentInformation> subAgentInformationList) {
//        this.subAgentInformationList = subAgentInformationList;
//    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

//ENUM METHODS TO DISPLAY MAPPED VALUES
//
//    public EnumCaptions.MerchantTypesEnum getMerchantTypesEnum() {
//        return EnumCaptions.MerchantTypesEnum.valueOfKey(this.merchantType);
////        return transactionResponseCode;
//    }


    public List<AgentInformation> getAgentInformationList() {
        return agentInformationList;
    }

    public void setAgentInformationList(List<AgentInformation> agentInformationList) {
        this.agentInformationList = agentInformationList;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBusinessname() {
        return businessname;
    }

    public void setBusinessname(String businessname) {
        this.businessname = businessname;
    }
}
