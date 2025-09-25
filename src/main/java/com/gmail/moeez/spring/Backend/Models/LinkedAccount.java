package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.services.EnumCaptions;

public class LinkedAccount {
    String accountNumber;
    String accountID;

    String accountCurrency;
    String bankCode;

    String accountBalance;
    String accountStatus;

    public LinkedAccount() {
    }

    public LinkedAccount(String accountNumber, String accountCurrency, String bankCode, String accountBalance, String accountStatus) {
        this.accountNumber = accountNumber;
        this.accountCurrency = accountCurrency;
        this.bankCode = bankCode;
        this.accountBalance = accountBalance;
        this.accountStatus = accountStatus;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountCurrency() {
        return accountCurrency;
    }

    public void setAccountCurrency(String accountCurrency) {
        this.accountCurrency = accountCurrency;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(String accountBalance) {
        this.accountBalance = accountBalance;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public String getAccountID() {
        return accountID;
    }

    public void setAccountID(String accountID) {
        this.accountID = accountID;
    }

//ENUM METHODS TO DISPLAY MAPPED VALUES

    public EnumCaptions.AccountStatusEnum getAccountStatusEnumName() {
        return EnumCaptions.AccountStatusEnum.valueOfKey(this.accountStatus);
//        return transactionResponseCode;
    }
}
