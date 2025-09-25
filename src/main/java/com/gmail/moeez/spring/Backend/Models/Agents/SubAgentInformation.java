package com.gmail.moeez.spring.Backend.Models.Agents;

public class SubAgentInformation {


    private String subAgentID;
    private String base64ProfileImageData;
//    private String merchantType;

    private String walletUSDBalance;
    private String minimumWalletUSDBalanceLimit;

    private String walletCDFBalance;
    private String minimumWalletCDFBalanceLimit;

    private String userid;

    private String rating;
    private String totalDailyCountUSD;
    private String totalDailyAmountUSD;
    private String totalDailyCommissionUSD;
    private String totalDailyCountCDF;
    private String totalDailyAmountCDF;
    private String totalDailyCommissionCDF;


    private String agentStatus;

    public SubAgentInformation() {
    }

    public SubAgentInformation(String subAgentID) {
        this.subAgentID = subAgentID;
    }

    public SubAgentInformation(String subAgentID, String base64ProfileImageData, String walletUSDBalance, String minimumWalletUSDBalanceLimit, String walletCDFBalance, String minimumWalletCDFBalanceLimit) {
        this.subAgentID = subAgentID;
        this.base64ProfileImageData = base64ProfileImageData;
        this.walletUSDBalance = walletUSDBalance;
        this.minimumWalletUSDBalanceLimit = minimumWalletUSDBalanceLimit;
        this.walletCDFBalance = walletCDFBalance;
        this.minimumWalletCDFBalanceLimit = minimumWalletCDFBalanceLimit;
    }

    public String getAgentID() {
        return subAgentID;
    }

    public void setAgentID(String subAgentID) {
        this.subAgentID = subAgentID;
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

    public String getSubAgentID() {
        return subAgentID;
    }

    public void setSubAgentID(String subAgentID) {
        this.subAgentID = subAgentID;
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

    public String getAgentStatus() {
        return agentStatus;
    }

    public void setAgentStatus(String agentStatus) {
        this.agentStatus = agentStatus;
    }

    @Override
    public String toString() {
        return subAgentID ;
    }

//ENUM METHODS TO DISPLAY MAPPED VALUES

//    public EnumCaptions.MerchantTypesEnum getMerchantTypesEnum() {
//        return EnumCaptions.MerchantTypesEnum.valueOfKey(this.merchantType);
////        return transactionResponseCode;
//    }
}
