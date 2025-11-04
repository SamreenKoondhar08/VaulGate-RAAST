package com.gmail.moeez.spring.ui.components.detailsdrawer;


import com.vaadin.flow.component.Component;

public class FullWidthDetailsDrawer extends DetailsDrawer {

    private static final String FULL_WIDTH_CLASS = "full-width-drawer-override";


    public FullWidthDetailsDrawer(Position position, Component... components) {
        super(position, components);


        addClassName(FULL_WIDTH_CLASS);
    }


    public FullWidthDetailsDrawer(Position position) {
        super(position);
        addClassName(FULL_WIDTH_CLASS);
    }

}