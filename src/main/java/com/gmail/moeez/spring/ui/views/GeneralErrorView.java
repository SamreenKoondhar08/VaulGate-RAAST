package com.gmail.moeez.spring.ui.views;

import com.gmail.moeez.spring.ui.components.BugFixingSVG.BugFixingSVG;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H6;
import com.vaadin.flow.router.Route;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;

@Route(value=GeneralErrorView.ROUTE)
public class GeneralErrorView extends FlexBoxLayout{
    public static final String ROUTE = "errorview";


    public GeneralErrorView(HttpServletRequest request) {
        Button homeButton = UIUtils.createPrimaryButton(getTranslation("main.HomePage"));
        homeButton.addClickListener(event -> {
            UI.getCurrent().navigate(Home.class);
        });

        add(new H1(getTranslation("Whitelabel.oops")));
        add(new BugFixingSVG());
        add(new H6(getTranslation("Whitelabel.contact")));
        add(new H6("ERROR CODE: " + (request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE).toString() != null
                ? request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE).toString()
                : "General Error")
        ));
        add(homeButton);

        this.setPadding(Vertical.RESPONSIVE_L, Horizontal.RESPONSIVE_L);
        this.setFlexDirection(FlexDirection.COLUMN);
        this.setFlexWrap(FlexWrap.WRAP);
        this.setBoxSizing(BoxSizing.BORDER_BOX);
        this.setBorderRadius(BorderRadius.M);
        this.setJustifyContentMode(JustifyContentMode.CENTER);
        this.setAlignItems(Alignment.CENTER);
    }
}
