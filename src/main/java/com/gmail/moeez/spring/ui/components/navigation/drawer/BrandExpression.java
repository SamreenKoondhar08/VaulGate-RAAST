package com.gmail.moeez.spring.ui.components.navigation.drawer;

import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

@CssImport("./styles/components/brand-expression.css")
public class BrandExpression extends Div {

	private String CLASS_NAME = "brand-expression";

	private Image logo;
	private Label title;

	public BrandExpression(String text) {
		setClassName(CLASS_NAME);

//		logo = new Image(UIUtils.IMG_PATH + "logos/18.png", "");
//		logo = new Image(UIUtils.IMG_PATH + "logos/illico_cash.png", "");
//		logo = new Image(UIUtils.IMG_PATH + "logos/illico_cash.png", "");

		logo = new Image(UIUtils.IMG_PATH + "logos/vs_logo.png", "");
		logo = new Image(UIUtils.IMG_PATH + "logos/vs_logo.png", "");

		logo.setWidth("110px");
		logo.setHeight("40px");

		logo.setAlt(text + " logo");
		logo.setClassName(CLASS_NAME + "__logo");

		title = UIUtils.createH3Label(text);
		title.addClassName(CLASS_NAME + "__title");

		add(logo, title);
	}

	public BrandExpression(String text, String identifier) {
//		setClassName(CLASS_NAME);
//		VerticalLayout logoVertical = new VerticalLayout();
//		logoVertical.addClassName(CLASS_NAME);


//		logo = new Image(UIUtils.IMG_PATH + "logos/18.png", "");
//		logo = new Image(UIUtils.IMG_PATH + "logos/illico_cash.png", "");
		logo = new Image(UIUtils.IMG_PATH + "logos/vs_logo.png", "");
		logo.setAlt(text + " logo");
		logo.setClassName(CLASS_NAME + "__logo");
//
//		title = UIUtils.createH3Label(text);
//		title.addClassName(CLASS_NAME + "__title");

//		logoVertical.add(logo, title);
//		logoVertical.add(logo);
//		add(logoVertical);

		add(logo);
	}

}
