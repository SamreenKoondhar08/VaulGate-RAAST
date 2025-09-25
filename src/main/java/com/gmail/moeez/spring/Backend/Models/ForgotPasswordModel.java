package com.gmail.moeez.spring.Backend.Models;


public class ForgotPasswordModel {
    private String username;
    private String newUsername;
//    private String otp;
    private String newPassword;
//    private String newPasswordReEnter;

    private String newPin;
    private String pin;

    public ForgotPasswordModel() {
    }

    public ForgotPasswordModel(String username) {
        this.username = username;
    }

    public ForgotPasswordModel(String username,  String newPassword) {
        this.username = username;
        this.newPassword = newPassword;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getNewUsername() {
        return newUsername;
    }

    public void setNewUsername(String newUsername) {
        this.newUsername = newUsername;
    }

    public String getNewPin() {
        return newPin;
    }

    public void setNewPin(String newPin) {
        this.newPin = newPin;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }
}
