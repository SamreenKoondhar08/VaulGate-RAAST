package com.gmail.moeez.spring.ui.views.UserManagement.Roles;

import com.vaadin.flow.data.binder.Binder;

public class UserRolesFilter {
    private String name = null;

    public Binder<UserRolesFilter> binder;

    public UserRolesFilter() {
        this.binder = new Binder<>();
    }

    public UserRolesFilter(String name) {
        this.name = name;

        this.binder = new Binder<>();
    }

    public Binder<UserRolesFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<UserRolesFilter> binder) {
        this.binder = binder;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "User Roles Filter{" +
                "name='" + name + '\'' +
                '}';
    }
}

