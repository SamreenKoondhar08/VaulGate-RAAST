package com.gmail.moeez.spring.Backend.Models;

public class ViewPriviledges {
    int homeIndex = 0;
    int accountsIndex = 1;
    int onlineTransactionsIndex = 2;
    int transfersIndex = 3;
    int reportingIndex = 4;
    int superAgentIndex = 5;
    int subAgentIndex = 6;
    int superMerchantIndex = 7;
    int merchantIndex = 8;
    int bulkPaymentIndex = 9;
    int superAgentPerspectiveAgentToAgentTransfersIndex = 10;   //For super agent only, he will se the transfers his agents has done among themselves
    int subMerchantIndex = 11;

//    Direct Agent: 111010000100

    //    Long id;
    String home;
    String accounts;
    String onlineTransactions;

    //When super agent signed in, he will see the transfers he did to his agents
    //When agent signed in, he will see the transfer he did to his fellow sub agents
    String transfers;

    //For super agent only, he will se the transfers his agents has done among themselves
    String superAgentPerspectiveAgentToAgentTransfers;

    String reporting;

    String superAgent;
    String subAgent;

    String superMerchant;
    String merchant;
    String subMerchant;

    String bulkPayment;


    String dashboard;
    String welcome_board;
    String agent;
    String accountants;
    String managers;
    String test_demo;
    String graphs;

    public String getHome() {
        return home;
    }

    public void setHome(String home) {
        this.home = home;
    }

    public String getDashboard() {
        return dashboard;
    }

    public void setDashboard(String dashboard) {
        this.dashboard = dashboard;
    }

    public String getWelcome_board() {
        return welcome_board;
    }

    public void setWelcome_board(String welcome_board) {
        this.welcome_board = welcome_board;
    }

    public String getAccounts() {
        return accounts;
    }

    public void setAccounts(String accounts) {
        this.accounts = accounts;
    }

    public String getOnlineTransactions() {
        return onlineTransactions;
    }

    public void setOnlineTransactions(String onlineTransactions) {
        this.onlineTransactions = onlineTransactions;
    }

    public String getAccountants() {
        return accountants;
    }

    public void setAccountants(String accountants) {
        this.accountants = accountants;
    }

    public String getManagers() {
        return managers;
    }

    public void setManagers(String managers) {
        this.managers = managers;
    }

    public String getTest_demo() {
        return test_demo;
    }

    public void setTest_demo(String test_demo) {
        this.test_demo = test_demo;
    }

    public String getGraphs() {
        return graphs;
    }

    public void setGraphs(String graphs) {
        this.graphs = graphs;
    }

    public String getReporting() {
        return reporting;
    }

    public void setReporting(String reporting) {
        this.reporting = reporting;
    }

    public String getMerchant() {
        return merchant;
    }

    public void setMerchant(String merchant) {
        this.merchant = merchant;
    }

    public String getSubMerchant() {
        return subMerchant;
    }

    public void setSubMerchant(String subMerchant) {
        this.subMerchant = subMerchant;
    }

    public String getSuperAgent() {
        return superAgent;
    }

    public void setSuperAgent(String superAgent) {
        this.superAgent = superAgent;
    }

    public String getAgent() {
        return agent;
    }

    public void setAgent(String agent) {
        this.agent = agent;
    }

    public String getSubAgent() {
        return subAgent;
    }

    public void setSubAgent(String subAgent) {
        this.subAgent = subAgent;
    }

    public String getTransfers() {
        return transfers;
    }

    public void setTransfers(String transfers) {
        this.transfers = transfers;
    }

    public String getBulkPayment() {
        return bulkPayment;
    }

    public void setBulkPayment(String bulkPayment) {
        this.bulkPayment = bulkPayment;
    }

    public String getSuperAgentPerspectiveAgentToAgentTransfers() {
        return superAgentPerspectiveAgentToAgentTransfers;
    }

    public void setSuperAgentPerspectiveAgentToAgentTransfers(String superAgentPerspectiveAgentToAgentTransfers) {
        this.superAgentPerspectiveAgentToAgentTransfers = superAgentPerspectiveAgentToAgentTransfers;
    }

    public String getSuperMerchant() {
        return superMerchant;
    }

    public void setSuperMerchant(String superMerchant) {
        this.superMerchant = superMerchant;
    }

    ///////////////////////////////////////////////////

    public int getHomeIndex() {
        return homeIndex;
    }

    public void setHomeIndex(int homeIndex) {
        this.homeIndex = homeIndex;
    }

    public int getAccountsIndex() {
        return accountsIndex;
    }

    public void setAccountsIndex(int accountsIndex) {
        this.accountsIndex = accountsIndex;
    }

    public int getOnlineTransactionsIndex() {
        return onlineTransactionsIndex;
    }

    public void setOnlineTransactionsIndex(int onlineTransactionsIndex) {
        this.onlineTransactionsIndex = onlineTransactionsIndex;
    }

    public int getTransfersIndex() {
        return transfersIndex;
    }

    public void setTransfersIndex(int transfersIndex) {
        this.transfersIndex = transfersIndex;
    }

    public int getReportingIndex() {
        return reportingIndex;
    }

    public void setReportingIndex(int reportingIndex) {
        this.reportingIndex = reportingIndex;
    }

    public int getSuperAgentIndex() {
        return superAgentIndex;
    }

    public void setSuperAgentIndex(int superAgentIndex) {
        this.superAgentIndex = superAgentIndex;
    }

    public int getSubAgentIndex() {
        return subAgentIndex;
    }

    public void setSubAgentIndex(int subAgentIndex) {
        this.subAgentIndex = subAgentIndex;
    }

    public int getMerchantIndex() {
        return merchantIndex;
    }

    public void setMerchantIndex(int merchantIndex) {
        this.merchantIndex = merchantIndex;
    }

    public int getSubMerchantIndex() {
        return subMerchantIndex;
    }

    public void setSubMerchantIndex(int subMerchantIndex) {
        this.subMerchantIndex = subMerchantIndex;
    }

    public int getBulkPaymentIndex() {
        return bulkPaymentIndex;
    }

    public void setBulkPaymentIndex(int bulkPaymentIndex) {
        this.bulkPaymentIndex = bulkPaymentIndex;
    }


    public int getSuperAgentPerspectiveAgentToAgentTransfersIndex() {
        return superAgentPerspectiveAgentToAgentTransfersIndex;
    }

    public void setSuperAgentPerspectiveAgentToAgentTransfersIndex(int superAgentPerspectiveAgentToAgentTransfersIndex) {
        this.superAgentPerspectiveAgentToAgentTransfersIndex = superAgentPerspectiveAgentToAgentTransfersIndex;
    }

    public int getSuperMerchantIndex() {
        return superMerchantIndex;
    }

    public void setSuperMerchantIndex(int superMerchantIndex) {
        this.superMerchantIndex = superMerchantIndex;
    }
}
