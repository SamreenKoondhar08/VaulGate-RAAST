package com.gmail.moeez.spring.Backend.Models.Merchants;

import java.util.List;

public class MerchantInformation {
    private String merchantID;
    private String base64ProfileImageData;
//    private String merchantType;

    private String walletUSDBalance;
    private String minimumWalletUSDBalanceLimit;

    private String walletCDFBalance;
    private String minimumWalletCDFBalanceLimit;

    private List<SubMerchantInformation> subMerchantInformationList;

    public MerchantInformation() {
    }

    public String getMerchantID() {
        return merchantID;
    }

    public void setMerchantID(String merchantID) {
        this.merchantID = merchantID;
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

    public List<SubMerchantInformation> getSubMerchantInformationList() {
        return subMerchantInformationList;
    }

    public void setSubMerchantInformationList(List<SubMerchantInformation> subMerchantInformationList) {
        this.subMerchantInformationList = subMerchantInformationList;
    }




    //ENUM METHODS TO DISPLAY MAPPED VALUES
//
//    public EnumCaptions.MerchantTypesEnum getMerchantTypesEnum() {
//        return EnumCaptions.MerchantTypesEnum.valueOfKey(this.merchantType);
////        return transactionResponseCode;
//    }
}
