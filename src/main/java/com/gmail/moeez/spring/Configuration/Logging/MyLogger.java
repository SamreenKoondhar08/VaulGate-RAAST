package com.gmail.moeez.spring.Configuration.Logging;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;

public class MyLogger implements Serializable {
    private Logger logger;

    private MyLogger(Logger logger) {
        this.logger = logger;
    }

    public static MyLogger getLogger(String cls) {
        return new MyLogger(LoggerFactory.getLogger(cls));
    }

    public static MyLogger getLogger(Class cls) {
        return new MyLogger(LoggerFactory.getLogger(cls));
    }

    public void error(Throwable e, String str, Object... params) {
        logger.error(logString(str, params), e);
    }

    public void error(String str, Object... params) {
        logger.error(logString(str, params));
    }

    public void warn(Throwable e, String str, Object... params) {
        logger.warn(logString(str, params), e);
    }

    public void warn(String str, Object... params) {
        logger.warn(logString(str, params));
    }

    public void info(Throwable e, String str, Object... params) {
        logger.info(logString(str, params), e);
    }

    public void info(String str, Object... params) {
        logger.info(logString(str, params));
    }

    public void debug(Throwable e, String str, Object... params) {
        logger.debug(logString(str, params), e);
    }

    public void debug(String str, Object... params) {
        logger.debug(logString(str, params));
    }

    public boolean isDebugEnabled() {
        return logger.isDebugEnabled();
    }
    //      Huzaifa Elahi Customer Device Session History 20/06/25
    private static String logString(String str, Object... params) {
        User user = ((User)(SpringVaadinSession.getCurrent().getAttribute("User")));
        String formattedMessage = String.format(str, params);
        if (user == null)
            return formattedMessage;
        else
            return String.format("[%s] %s", user, formattedMessage);
    }
    //      Huzaifa Elahi Customer Device Session History 20/06/25
}
