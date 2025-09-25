package com.gmail.moeez.spring.ui.views.UserManagement.Users;

import com.gmail.moeez.spring.Backend.Models.User.UserStatus;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

public class UsersFilter {
    private String firstName = null;
    private String lastName = null;
    private String username = null;
    private EnumCaptions.YesNoBooleanEnum logged = null;
    private EnumCaptions.UIUserStatusEnum status = null;

    public Binder<UsersFilter> binder;

    public UsersFilter() {
        this.binder = new Binder<>();
    }

    public UsersFilter(String firstName, String lastName, String username, EnumCaptions.YesNoBooleanEnum logged, EnumCaptions.UIUserStatusEnum status) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.logged = logged;
        this.status = status;
        this.binder = new Binder<>();
    }

    public Binder<UsersFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<UsersFilter> binder) {
        this.binder = binder;
    }


    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public EnumCaptions.YesNoBooleanEnum getLogged() {
        return logged;
    }

    public void setLogged(EnumCaptions.YesNoBooleanEnum logged) {
        this.logged = logged;
    }

    public EnumCaptions.UIUserStatusEnum getStatus() {
        return status;
    }

    public void setStatus(EnumCaptions.UIUserStatusEnum status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Users Filter{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", username='" + username + '\'' +
                ", logged=" + logged +
                ", status=" + status +
                '}';
    }
}

