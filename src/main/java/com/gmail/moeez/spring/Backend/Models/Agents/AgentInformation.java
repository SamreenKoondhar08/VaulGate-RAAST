package com.gmail.moeez.spring.Backend.Models.Agents;

import java.util.List;

public class AgentInformation {
    private String agentID;
    private String base64ProfileImageData;
    private String walletUSDBalance;
    private String minimumWalletUSDBalanceLimit;
    private String walletCDFBalance;
    private String minimumWalletCDFBalanceLimit;
    private String userid;

    private String updateReason;

    private String address;
    private String businessname;

    //    private String merchantType;
    //    private String base64ProfileImageData;
//    private String merchantType;
//    private String walletUSDBalance;
//    private String minimumWalletUSDBalanceLimit;
//    private String walletCDFBalance;
//    private String minimumWalletCDFBalanceLimit;
//    private String userid;
    private List<SubAgentInformation> subAgentInformationList;





    private String rating;
    private String totalDailyCountUSD;
    private String totalDailyAmountUSD;
    private String totalDailyCommissionUSD;
    private String totalDailyCountCDF;
    private String totalDailyAmountCDF;
    private String totalDailyCommissionCDF;
    private String agentStatus;



    public AgentInformation() {
    }

    public AgentInformation(String agentID) {
        this.agentID = agentID;
    }

    public AgentInformation(String agentID, String base64ProfileImageData, String walletUSDBalance, String minimumWalletUSDBalanceLimit, String walletCDFBalance, String minimumWalletCDFBalanceLimit) {
        this.agentID = agentID;
        this.base64ProfileImageData = base64ProfileImageData;
        this.walletUSDBalance = walletUSDBalance;
        this.minimumWalletUSDBalanceLimit = minimumWalletUSDBalanceLimit;
        this.walletCDFBalance = walletCDFBalance;
        this.minimumWalletCDFBalanceLimit = minimumWalletCDFBalanceLimit;
    }

    public String getAgentID() {
        return agentID;
    }

    public void setAgentID(String agentID) {
        this.agentID = agentID;
    }

    public String getBase64ProfileImageData() {
        return base64ProfileImageData;
    }

    public void setBase64ProfileImageData(String base64ProfileImageData) {
        this.base64ProfileImageData = base64ProfileImageData;
    }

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

    public List<SubAgentInformation> getSubAgentInformationList() {
        return subAgentInformationList;
    }

    public void setSubAgentInformationList(List<SubAgentInformation> subAgentInformationList) {
        this.subAgentInformationList = subAgentInformationList;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getTotalDailyCountUSD() {
        return totalDailyCountUSD;
    }

    public void setTotalDailyCountUSD(String totalDailyCountUSD) {
        this.totalDailyCountUSD = totalDailyCountUSD;
    }

    public String getTotalDailyAmountUSD() {
        return totalDailyAmountUSD;
    }

    public void setTotalDailyAmountUSD(String totalDailyAmountUSD) {
        this.totalDailyAmountUSD = totalDailyAmountUSD;
    }

    public String getTotalDailyCommissionUSD() {
        return totalDailyCommissionUSD;
    }

    public void setTotalDailyCommissionUSD(String totalDailyCommissionUSD) {
        this.totalDailyCommissionUSD = totalDailyCommissionUSD;
    }

    public String getTotalDailyCountCDF() {
        return totalDailyCountCDF;
    }

    public void setTotalDailyCountCDF(String totalDailyCountCDF) {
        this.totalDailyCountCDF = totalDailyCountCDF;
    }

    public String getTotalDailyAmountCDF() {
        return totalDailyAmountCDF;
    }

    public void setTotalDailyAmountCDF(String totalDailyAmountCDF) {
        this.totalDailyAmountCDF = totalDailyAmountCDF;
    }

    public String getTotalDailyCommissionCDF() {
        return totalDailyCommissionCDF;
    }

    public void setTotalDailyCommissionCDF(String totalDailyCommissionCDF) {
        this.totalDailyCommissionCDF = totalDailyCommissionCDF;
    }

//ENUM METHODS TO DISPLAY MAPPED VALUES

//    public EnumCaptions.MerchantTypesEnum getMerchantTypesEnum() {
//        return EnumCaptions.MerchantTypesEnum.valueOfKey(this.merchantType);
////        return transactionResponseCode;
//    }


    public String getAgentStatus() {
        return agentStatus;
    }

    public void setAgentStatus(String agentStatus) {
        this.agentStatus = agentStatus;
    }

    public String getUpdateReason() {
        return updateReason;
    }

    public void setUpdateReason(String updateReason) {
        this.updateReason = updateReason;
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
