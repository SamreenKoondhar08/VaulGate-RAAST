package com.gmail.moeez.spring.Backend.Models;

import java.util.List;

public class WalletsAndLinkedAccounts {
    String walletUSDBalance;
    String walletUSDStatus;

    String walletCDFBalance;
    String walletCDFStatus;

    String walletCommissionUSDBalance;
    String walletCommissionUSDStatus;

    String walletCommissionCDFStatus;
    String walletCommissionCDFBalance;

    List<LinkedAccount> linkedAccounts;


    public String getWalletUSDBalance() {
        return walletUSDBalance;
    }

    public void setWalletUSDBalance(String walletUSDBalance) {
        this.walletUSDBalance = walletUSDBalance;
    }

    public String getWalletUSDStatus() {
        return walletUSDStatus;
    }

    public void setWalletUSDStatus(String walletUSDStatus) {
        this.walletUSDStatus = walletUSDStatus;
    }

    public String getWalletCDFBalance() {
        return walletCDFBalance;
    }

    public void setWalletCDFBalance(String walletCDFBalance) {
        this.walletCDFBalance = walletCDFBalance;
    }

    public String getWalletCDFStatus() {
        return walletCDFStatus;
    }

    public void setWalletCDFStatus(String walletCDFStatus) {
        this.walletCDFStatus = walletCDFStatus;
    }

    public String getWalletCommissionUSDBalance() {
        return walletCommissionUSDBalance;
    }

    public void setWalletCommissionUSDBalance(String walletCommissionUSDBalance) {
        this.walletCommissionUSDBalance = walletCommissionUSDBalance;
    }

    public String getWalletCommissionUSDStatus() {
        return walletCommissionUSDStatus;
    }

    public void setWalletCommissionUSDStatus(String walletCommissionUSDStatus) {
        this.walletCommissionUSDStatus = walletCommissionUSDStatus;
    }

    public String getWalletCommissionCDFStatus() {
        return walletCommissionCDFStatus;
    }

    public void setWalletCommissionCDFStatus(String walletCommissionCDFStatus) {
        this.walletCommissionCDFStatus = walletCommissionCDFStatus;
    }

    public String getWalletCommissionCDFBalance() {
        return walletCommissionCDFBalance;
    }

    public void setWalletCommissionCDFBalance(String walletCommissionCDFBalance) {
        this.walletCommissionCDFBalance = walletCommissionCDFBalance;
    }

    public List<LinkedAccount> getLinkedAccounts() {
        return linkedAccounts;
    }

    public void setLinkedAccounts(List<LinkedAccount> linkedAccounts) {
        this.linkedAccounts = linkedAccounts;
    }
}
