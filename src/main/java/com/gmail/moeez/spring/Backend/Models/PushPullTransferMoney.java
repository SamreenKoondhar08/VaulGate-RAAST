package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Backend.Models.Agents.AgentInformation;
import com.gmail.moeez.spring.Backend.Models.Agents.SubAgentInformation;

public class PushPullTransferMoney {
    private String amount;
    private String pin;
    private String walletType;
    private LinkedAccount linkedAccount;
    private SubAgentInformation subAgentInformation;

    // User WalletGeneralLedger to same User's another WalletGeneralLedger (Commission to Normal)
//    private String fromWalletType;
//    private String toWalletType;


    private AgentInformation agentInformation;
//    private SubAgentInformation agentListObj;


    private AgentListObj agentListObj;


    public PushPullTransferMoney() {
    }

    public PushPullTransferMoney( String amount, String pin){//}, String fromWalletType, String toWalletType) {
        this.amount = amount;
        this.pin = pin;
//        this.fromWalletType = fromWalletType;
//        this.toWalletType = toWalletType;
    }

    public PushPullTransferMoney( String amount, String pin, String walletType, LinkedAccount linkedAccount) {
        this.amount = amount;
        this.pin = pin;
        this.walletType = walletType;
        this.linkedAccount = linkedAccount;
    }

    public PushPullTransferMoney( String amount, String pin, String walletType, AgentInformation agentInformation) {
        this.amount = amount;
        this.pin = pin;
        this.walletType = walletType;
        this.linkedAccount = linkedAccount;
        this.agentInformation = agentInformation;
    }

    public PushPullTransferMoney( String amount, String pin, String walletType, AgentListObj agentListObj) {
        this.amount = amount;
        this.pin = pin;
        this.walletType = walletType;
        this.agentListObj = agentListObj;
    }

    public AgentListObj getAgentListObj() {
        return agentListObj;
    }

    public void setAgentListObj(AgentListObj agentListObj) {
        this.agentListObj = agentListObj;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getWalletType() {
        return walletType;
    }

    public void setWalletType(String walletType) {
        this.walletType = walletType;
    }

    public LinkedAccount getLinkedAccount() {
        return linkedAccount;
    }

    public void setLinkedAccount(LinkedAccount linkedAccount) {
        this.linkedAccount = linkedAccount;
    }

    public AgentInformation getAgentInformation() {
        return agentInformation;
    }

    public void setAgentInformation(AgentInformation agentInformation) {
        this.agentInformation = agentInformation;
    }

    public SubAgentInformation getSubAgentInformation() {
        return subAgentInformation;
    }

    public void setSubAgentInformation(SubAgentInformation subAgentInformation) {
        this.subAgentInformation = subAgentInformation;
    }


    //    public String getFromWalletType() {
//        return fromWalletType;
//    }
//
//    public void setFromWalletType(String fromWalletType) {
//        this.fromWalletType = fromWalletType;
//    }
//
//    public String getToWalletType() {
//        return toWalletType;
//    }
//
//    public void setToWalletType(String toWalletType) {
//        this.toWalletType = toWalletType;
//    }

}
