package com.gmail.moeez.spring.Configuration.SessionManagement.New;

import com.gmail.moeez.spring.Backend.Models.User.User;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionBindingListener;
import java.util.List;

@Component
public class LoggedUser implements HttpSessionBindingListener {
    private User user;
    private ActiveUserStore activeUserStore;

    public LoggedUser(User user, ActiveUserStore activeUserStore) {
        this.user = user;
        this.activeUserStore = activeUserStore;
    }

    public LoggedUser() {}

    @Override
    public void valueBound(HttpSessionBindingEvent event) {
        List<User> users = activeUserStore.getUsers();
        LoggedUser loggedUser = (LoggedUser) event.getValue();
        if (!users.contains(loggedUser.user)) {
            users.add(loggedUser.user);
        }
    }

    @Override
    public void valueUnbound(HttpSessionBindingEvent event) {
        List<User> users = activeUserStore.getUsers();
        LoggedUser loggedUser = (LoggedUser) event.getValue();
        if (users.contains(loggedUser.user.getUsername())) {
            users.remove(loggedUser.user.getUsername());
        }
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ActiveUserStore getActiveUserStore() {
        return activeUserStore;
    }

    public void setActiveUserStore(ActiveUserStore activeUserStore) {
        this.activeUserStore = activeUserStore;
    }
}
