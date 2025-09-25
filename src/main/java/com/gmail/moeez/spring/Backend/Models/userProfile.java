package com.gmail.moeez.spring.Backend.Models;

import com.vaadin.flow.component.html.Image;

public class userProfile {
    String username;
    String userID;
    String AgentType;
    String profilePictureBase64;
    String token;

    String agentID;


    private String loginTime;
    private String primaryColor;
    private String secondaryColor;
    Image profilePicture;
//    String deviceID;
//    String ip;
    private String credentials;
    private String encryptedKey;    //ChannelParams Identifier

    private ViewPriviledges viewPriviledges;

    private String mobileNumber;




    public userProfile() {
    }

    public userProfile(String loginTime, String userID, String credentials) {
        this.loginTime = loginTime;
        this.userID = userID;
        this.credentials = credentials;
    }

    public userProfile(String loginTime, String userID, String credentials, String encryptedKey) {
        this.loginTime = loginTime;
        this.userID = userID;
        this.credentials = credentials;
        this.encryptedKey = encryptedKey;
    }

    public userProfile(String loginTime, String userID, String primaryColor, String secondaryColor, Image profilePicture, String token, String deviceID, String ip, String credentials) {
        this.loginTime = loginTime;
        this.userID = userID;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
        this.profilePicture = profilePicture;
        this.token = token;
        this.credentials = credentials;
    }

    public String getProfilePictureBase64() {
        return profilePictureBase64;
    }

    public void setProfilePictureBase64(String profilePictureBase64) {
        this.profilePictureBase64 = profilePictureBase64;
    }

    public String getEncryptedKey() {
        return encryptedKey;
    }

    public void setEncryptedKey(String encryptedKey) {
        this.encryptedKey = encryptedKey;
    }

    public String getCredentials() {
        return credentials;
    }

    public void setCredentials(String credentials) {
        this.credentials = credentials;
    }


    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(String loginTime) {
        this.loginTime = loginTime;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getPrimaryColor() {
        return primaryColor;
    }

    public void setPrimaryColor(String primaryColor) {
        this.primaryColor = primaryColor;
    }

    public String getSecondaryColor() {
        return secondaryColor;
    }

    public void setSecondaryColor(String secondaryColor) {
        this.secondaryColor = secondaryColor;
    }

    public Image getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(Image profilePicture) {
        this.profilePicture = profilePicture;
    }

    public String getAgentType() {
        return AgentType;
    }

    public void setAgentType(String agentType) {
        AgentType = agentType;
    }

    public ViewPriviledges getViewPriviledges() {
        return viewPriviledges;
    }

    public void setViewPriviledges(ViewPriviledges viewPriviledges) {
        this.viewPriviledges = viewPriviledges;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAgentID() {
        return agentID;
    }

    public void setAgentID(String agentID) {
        this.agentID = agentID;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
}
