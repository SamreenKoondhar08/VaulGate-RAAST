package com.gmail.moeez.spring.Configuration.SessionManagement.New;

import com.gmail.moeez.spring.Backend.Models.User.User;

import java.util.ArrayList;
import java.util.List;

public class ActiveUserStore {
    public List<User> users;

    public ActiveUserStore() {
        users = new ArrayList<User>();
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }
}
