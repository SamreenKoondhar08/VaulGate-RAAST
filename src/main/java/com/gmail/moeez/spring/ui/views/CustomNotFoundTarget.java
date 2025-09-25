package com.gmail.moeez.spring.ui.views;


import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.router.*;

import javax.servlet.http.HttpServletResponse;

@ParentLayout(MainLayout.class)
public class CustomNotFoundTarget
        extends RouteNotFoundError {

    @Override
    public int setErrorParameter(BeforeEnterEvent event, ErrorParameter<NotFoundException> parameter) {
//        getElement().setText("My custom not found class!");

        Notification.show("Page does not exist");
        event.rerouteTo(Home.class);
        return HttpServletResponse.SC_NOT_FOUND;
    }
}


