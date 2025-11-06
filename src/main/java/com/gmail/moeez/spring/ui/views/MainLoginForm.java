package com.gmail.moeez.spring.ui.views;

import com.gmail.moeez.spring.Backend.Models.loginModel;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.*;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.WebResource;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.html.NativeButton;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.login.LoginOverlay;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.SpringVaadinSession;

import javax.ws.rs.core.MediaType;
import java.util.Locale;
import java.util.logging.Logger;

@PageTitle("Login")
@Route(value="mainLoginForm")
//@Route(value = "notTrue")
public class MainLoginForm
//	extends FlexBoxLayout
		extends VerticalLayout
//		implements AfterNavigationObserver, BeforeEnterObserver
{
	public static final String URL = "http://10.5.219.76:7801/Services/";
//	protected loginModel loginModel = new loginModel();


	public MainLoginForm() {
//		VaadinSession.getCurrent().getBrowser().getBrowserApplication().


//		setSummaryid("login");
//		setSizeFull();;
//		createContent();
//		setViewContent(createContent());
//		createLoginForm();

//		set("background-color","black");
//		getContent.addClassName("login");

//		add(createLoginForm2());
//		add(joinFlexBoxes());

//		add(verticalLayoutJoin());

		add(horizontalLayoutJoin());
	}

//	public MainLoginForm() {
//		VerticalLayout todosList = new VerticalLayout(); // (1)
//		TextField taskField = new TextField(); // (2)
//		Button addButton = new Button("Add"); // (3)
//		addButton.addClickShortcut(Key.ENTER);
//		addButton.addClickListener(click -> {
//			// (4)
//			Checkbox checkbox = new Checkbox(taskField.getValue());
//			todosList.add(checkbox);
//		});
//		add( // (5)
//				new H1("Vaadin Todo"),
//				todosList,
//				new HorizontalLayout(
//						taskField,
//						addButton
//				)
//		);
//	}


	private Component rightMostComponent(){
		Header header = new Header();
		header.setHeight("10%");
		header.setWidthFull();
		header.setTitle("Agent Portal");
		header.setMaxWidth("840px");
		header.getElement().setAttribute("background-color","black");



		loginModel loginModelEditedBean = new loginModel();
//		FormLayout layoutWithBinder = new FormLayout();
		Binder<loginModel> binder = new Binder<>();
		TextField username = new TextField();
		username.setLabel("Username");
		PasswordField password = new PasswordField();
		password.setLabel("Password");

//		layoutWithBinder.addFormItem(username, "User Name");
//		layoutWithBinder.addFormItem(password, "Password");

		binder.forField(username)
				// Finalize by doing the actual binding
				// to the Person class
				.bind(
						// Callback that loads the title
						// from a person instance
						loginModel::getUsername,
						// Callback that saves the title
						// in a person instance
						loginModel::setUsername);

		binder.forField(password)
				// Finalize by doing the actual binding
				// to the Person class
				.bind(
						// Callback that loads the title
						// from a person instance
						loginModel::getPassword,
						// Callback that saves the title
						// in a person instance
						loginModel::setPassword
				);


		Button addNewBtn = new Button("Login", VaadinIcon.CHECK.create());
		addNewBtn.addClickListener(e -> {
			boolean valid = binder.writeBeanIfValid(loginModelEditedBean);
			loginModel loginModelResponse = buttonClickedRaza(loginModelEditedBean);
			if(loginModelResponse.getResponse()!=null && loginModelResponse.getResponse().equals("00")){
				UI.getCurrent().navigate(Home.class);
			}
		});
//		addNewBtn.setWidth("");

//		FlexBoxLayout content = new FlexBoxLayout(layoutWithBinder, username,password, addNewBtn);


		FlexBoxLayout content = new FlexBoxLayout(header,username,password, addNewBtn);
		content.setFlexDirection(FlexDirection.COLUMN);
		content.setMargin(Horizontal.AUTO);
//		content.setMaxWidth("840px");
//		content.setPadding(Uniform.RESPONSIVE_L);
		content.setBackgroundColor("white");
		content.setPadding(Horizontal.RESPONSIVE_X, Top.RESPONSIVE_X, Vertical.RESPONSIVE_X, Bottom.RESPONSIVE_X);

//		content.setPosition(FlexBoxLayout.);
		return content;

	}


	private Component joinFlexBoxes(){

//		FlexBoxLayout leftmostFlexBox = new FlexBoxLayout();
//		leftmostFlexBox.setFlexDirection(FlexDirection.COLUMN);
//		leftmostFlexBox.setMargin(Horizontal.AUTO);
//		leftmostFlexBox.setMaxWidth("840px");
//		leftmostFlexBox.setPadding(Uniform.RESPONSIVE_L);
//		leftmostFlexBox.setBackgroundColor("black");
//		content.setPosition(FlexBoxLayout.);


		SplitLayout layout = new SplitLayout(leftMostComponent(),rightMostComponent());
		FlexBoxLayout centreFlexBox = new FlexBoxLayout(layout);
		centreFlexBox.setFlexDirection(FlexDirection.COLUMN);
		centreFlexBox.setMargin(Horizontal.AUTO);
		centreFlexBox.setMaxWidth("840px");
		centreFlexBox.setPadding(Uniform.RESPONSIVE_L);
		centreFlexBox.setBackgroundColor("black");

		FlexBoxLayout outermostFlexBox = new FlexBoxLayout(layout);
		outermostFlexBox.setHeightFull();
		outermostFlexBox.setWidthFull();
		outermostFlexBox.setBackgroundColor("#76b947");

		return outermostFlexBox;
	}


	private void createLoginForm(){
		FormLayout layoutWithBinder = new FormLayout();
		Binder<loginModel> binder = new Binder<>();

// The object that will be edited
		loginModel loginModelBeingEdited = new loginModel();

// Create the fields
		TextField username = new TextField();
		username.setValueChangeMode(ValueChangeMode.EAGER);

		PasswordField password = new PasswordField();
//		password.setLabel("Password");
		Label infoLabel = new Label();
		NativeButton save = new NativeButton("Login");
		NativeButton reset = new NativeButton("Reset");

		layoutWithBinder.addFormItem(username, "User Name");
		layoutWithBinder.addFormItem(password, "Password");

// Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(save, reset);
		save.getStyle().set("marginRight", "10px");



// First name and last name are required fields
		username.setRequiredIndicatorVisible(true);
		password.setRequiredIndicatorVisible(true);


// Click listeners for the buttons
		save.addClickListener(event -> {
//			if (binder.writeBeanIfValid(loginModelBeingEdited)) {
//				infoLabel.setText("Saved bean values: " + loginModelBeingEdited);
//			} else {
//				BinderValidationStatus<loginModel> validate = binder.validate();
//				String errorText = validate.getFieldValidationStatuses()
//						.stream().filter(BindingValidationStatus::isError)
//						.map(BindingValidationStatus::getMessage)
//						.map(Optional::get).distinct()
//						.collect(Collectors.joining(", "));
//				infoLabel.setText("There are errors: " + errorText);
//			}

			loginModel temp2 = binder.getBean();
			loginModel temp = buttonClickedRaza((loginModel)binder.getBean());
			if(temp.getResponse()!=null && temp.getResponse().equals("00")){
				UI.getCurrent().navigate(Home.class);
			}


		});
		reset.addClickListener(event -> {
			// clear fields by setting null
			binder.readBean(null);
			infoLabel.setText("");
//			doNotCall.setValue(false);
		});

		add( // (5)
				layoutWithBinder,
				actions,
				username,
				password,
				save,
				reset
		);
	}



	private Component createContent() {

//		LoginOverlay component = new LoginOverlay();
////		component.addLoginListener(e -> component.close());
////		Button open = new Button("Open login overlay",
////				e -> component.setOpened(true));
//
//		LoginI18n i18n = LoginI18n.createDefault();
//		i18n.setAdditionalInformation("To close the login form submit non-empty username and password");
//		component.setI18n(i18n);


		LoginOverlay component = new LoginOverlay();
		H1 title = new H1();
		title.getStyle().set("color", "var(--lumo-base-color)");
		Icon icon = VaadinIcon.VAADIN_H.create();
		icon.setSize("30px");
		icon.getStyle().set("top", "-4px");
		title.add(icon);
		title.add(new Text(" My App"));
		component.setTitle(title);
		component.addLoginListener(e -> component.close());

		LoginI18n i18n = LoginI18n.createDefault();
		i18n.setAdditionalInformation("To close the login form submit non-empty username and password");
		component.setI18n(i18n);

//		Button open = new Button("Open login overlay",
//				e -> component.setOpened(true));




		return component;
	}




	public loginModel buttonClickedRaza(loginModel loginModel){
		Client client = Client.create();
		loginModel cr;
		try {
			WebResource webResource = client.resource(URL + "testModelLoginAPI");

			cr = webResource.type(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.post(loginModel.class, new loginModel(loginModel.getUsername(),loginModel.getPassword()));

			System.out.println("Response Received [" + cr.toString() + "]");
			return cr;
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return new loginModel();
	}


	private Component leftMostComponent(){
		FlexBoxLayout leftmostFlexBox = new FlexBoxLayout();
		leftmostFlexBox.setFlexDirection(FlexDirection.COLUMN);
		leftmostFlexBox.setMargin(Horizontal.AUTO);
//		leftmostFlexBox.setMaxWidth("840px");
//		leftmostFlexBox.setPadding(Uniform.RESPONSIVE_L);
		leftmostFlexBox.setPadding(Horizontal.RESPONSIVE_X, Top.RESPONSIVE_X, Vertical.RESPONSIVE_X, Bottom.RESPONSIVE_X);
		leftmostFlexBox.setBackgroundColor("black");

		return leftmostFlexBox;
	}



	private Component verticalLayoutJoin(){

		VerticalLayout layout = new VerticalLayout();
//		layout.setHeight("200px");
//		layout.getStyle().set("border", "1px solid #9E9E9E");

		Component component = horizontalLayoutJoin();
		layout.add(component);
		layout.setHorizontalComponentAlignment(Alignment.CENTER, component);
		layout.setJustifyContentMode(JustifyContentMode.CENTER);


		return layout;
	}


	private Component horizontalLayoutJoin(){
		HorizontalLayout layout = new HorizontalLayout();
//		layout.getStyle().set("border", "1px solid #9E9E9E");


		layout.add(leftMostComponent(), rightMostComponent());

// shorthand methods for changing the component theme variants
		layout.setPadding(false);
		layout.setMargin(true);
// just a demonstration of the API, by default the spacing is on
		layout.setSpacing(false);
		layout.setVerticalComponentAlignment(Alignment.CENTER, layout);

		return layout;
	}

}
