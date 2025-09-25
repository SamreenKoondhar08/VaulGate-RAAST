package com.gmail.moeez.spring.Backend.Models.Merchants;

public class SubMerchantInformation {
    private String subMerchantID;
    private String base64ProfileImageData;
//    private String merchantType;

    private String walletUSDBalance;
    private String minimumWalletUSDBalanceLimit;

    private String walletCDFBalance;
    private String minimumWalletCDFBalanceLimit;



    public SubMerchantInformation() {
    }

    public SubMerchantInformation(String subMerchantID) {
        this.subMerchantID = subMerchantID;
    }

    public SubMerchantInformation(String subMerchantID, String base64ProfileImageData, String walletUSDBalance, String minimumWalletUSDBalanceLimit, String walletCDFBalance, String minimumWalletCDFBalanceLimit) {
        this.subMerchantID = subMerchantID;
        this.base64ProfileImageData = base64ProfileImageData;
        this.walletUSDBalance = walletUSDBalance;
        this.minimumWalletUSDBalanceLimit = minimumWalletUSDBalanceLimit;
        this.walletCDFBalance = walletCDFBalance;
        this.minimumWalletCDFBalanceLimit = minimumWalletCDFBalanceLimit;
    }

    public String getSubMerchantID() {
        return subMerchantID;
    }

    public void setSubMerchantID(String subMerchantID) {
        this.subMerchantID = subMerchantID;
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





    //ENUM METHODS TO DISPLAY MAPPED VALUES

//    public EnumCaptions.MerchantTypesEnum getMerchantTypesEnum() {
//        return EnumCaptions.MerchantTypesEnum.valueOfKey(this.merchantType);
////        return transactionResponseCode;
//    }
}
