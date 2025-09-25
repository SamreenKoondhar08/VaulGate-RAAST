package com.gmail.moeez.spring.ui.views.OldViews;


import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Models.User.UserPwdPolicy;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserPwdPolicyImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.ForgotPasswordModel;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.UserService;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.services.QRCode;
import com.gmail.moeez.spring.services.RequestHandler;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Top;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.BoxShadowBorders;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.*;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.InputStreamFactory;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

//@PageTitle("My Profile")
@Route(value = "myprofile", layout = MainLayout.class)
public class MyProfile extends SplitViewFrame {
	protected MyLogger Logger = MyLogger.getLogger(MyProfile.class);

	private ListItem MyUserId;
	private ListItem MyLoginTime;
	private ListItem lastLoginIP;
	private ListItem updatePassword;

	private DetailsDrawerHeader detailsDrawerHeader;
	private DetailsDrawer detailsDrawer;

	/**
	 * Update Form elements
	 */
	private Binder<User> binder = new Binder<>(User.class);
	private User user;
	private TextField username = new TextField();
	private PasswordField oldPassword = new PasswordField();
	private PasswordField newPassword = new PasswordField();
	private PasswordField retypePassword = new PasswordField();
	private Button save;
	private Button cancel;
	private FormLayout formLayout = new FormLayout();
	private List<UserPwdPolicy> policies ;


	@Autowired
	private UserRepositoryImplementation userRepositoryImplementation;

	@Autowired
	private UserPwdPolicyImplementation userPwdPolicyImplementation;

	@Autowired
	private SecurityLogImplementation securityLogImplementation;


    @Override
	protected void onAttach(AttachEvent attachEvent) {
		try {
			UI.getCurrent().getPage().setTitle(getTranslation("main.MyProfile"));
			this.user = ((User)SpringVaadinSession.getCurrent().getAttribute("User"));
			this.policies = this.userPwdPolicyImplementation.findByType("2");

			super.onAttach(attachEvent);
			initAppBar();
			createMainInstructions();

			this.MyUserId.setPrimaryText(((User)SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());
			this.MyUserId.setSecondaryText(getTranslation("MyProfile.MyUsername"));
			this.MyLoginTime.setPrimaryText(UIUtils.getLocalDateTime(((User)SpringVaadinSession.getCurrent().getAttribute("User")).getLastLoginDateTime()));
			this.MyLoginTime.setSecondaryText(getTranslation("MyProfile.LoginTime"));
			this.lastLoginIP.setPrimaryText(((User)SpringVaadinSession.getCurrent().getAttribute("User")).getLastIp());
			this.updatePassword.setSecondaryText(getTranslation("MyProfile.UpdatePassword"));
		}catch(Exception e){
			Logger.error("Error in making view(My Profile)"+ ExceptionUtils.getStackTrace(e));
		}
	}

	private com.gmail.moeez.spring.ui.components.navigation.bar.AppBar initAppBar() {
		com.gmail.moeez.spring.ui.components.navigation.bar.AppBar appBar = MainLayout.get().getAppBar();
		appBar.setTitle(getTranslation("main.MyProfile"));
		return appBar;
	}

	private void createMainInstructions(){
		createUpdatePassword();
		setViewContent(createContent());
		setViewDetails(createDetailsDrawer());
		detailsDrawer.hide();
	}

	private Component createContent() {
		FlexBoxLayout content = new FlexBoxLayout(createLogoSection());
		content.setFlexDirection(FlexDirection.COLUMN);
		content.setMargin(Horizontal.AUTO, Vertical.RESPONSIVE_L);
		content.setMaxWidth("840px");
		return content;
	}

	private FlexBoxLayout createLogoSection() {
		this.MyUserId = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER_CARD), "", "");
		this.MyUserId.getPrimary().addClassName(LumoStyles.Heading.H2);
		this.MyUserId.setDividerVisible(true);
		this.MyUserId.setId("MyUserId");
		this.MyUserId.setReverse(true);

		this.MyLoginTime = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.TIME_FORWARD), "", "");
		this.MyLoginTime.getPrimary().addClassName(LumoStyles.Heading.H2);
		this.MyLoginTime.setDividerVisible(true);
		this.MyLoginTime.setId("MyLoginTime");
		this.MyLoginTime.setReverse(true);


		this.lastLoginIP = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION), "", getTranslation("MyProfile.LoginIP"));
		this.lastLoginIP.setId("lastLoginIP");
		this.lastLoginIP.setReverse(true);
//		this.lastLoginIP.setWhiteSpace(WhiteSpace.PRE_LINE);
		this.lastLoginIP.setDividerVisible(true);


		Button updatePasswordButton = UIUtils.createSmallButton( getTranslation("MyProfile.UpdatePassword"));
		updatePasswordButton.addClickListener(e -> showUpdatePassword());
		updatePasswordButton.setWidth("140");
		updatePasswordButton.addClassName("custom-primary-button");

//        this.AgentStatus = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.CASH), "", "");
		this.updatePassword = new ListItem( "", "");
		this.updatePassword.addComponentAsFirst(updatePasswordButton);
		this.updatePassword.setId("updatePassword");
		this.updatePassword.setReverse(true);
		this.updatePassword.setWhiteSpace(WhiteSpace.PRE_LINE);


//		FlexBoxLayout profilePictureItems = new FlexBoxLayout(image, updateProfile);
//		profilePictureItems.setFlexDirection(FlexDirection.COLUMN);

		FlexBoxLayout listItems = new FlexBoxLayout(this.MyUserId, this.MyLoginTime, this.lastLoginIP, this.updatePassword);
		listItems.setFlexDirection(FlexDirection.COLUMN);

//		FlexBoxLayout section = new FlexBoxLayout(profilePictureItems, listItems);
		FlexBoxLayout section = new FlexBoxLayout(listItems);
		section.addClassName(BoxShadowBorders.BOTTOM);
		section.setAlignItems(FlexComponent.Alignment.CENTER);
		section.setFlex("1", listItems);
		section.setFlexWrap(FlexWrap.WRAP);
		section.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
		section.setPadding(Bottom.L);
		return section;
	}

	private FormLayout createUpdatePassword() {
		initiateFormFields();
		initiateBinder();
		initiateForm();
		return this.formLayout;
	}

	private void showUpdatePassword() {
    	detailsDrawerHeader.setTitle(getTranslation("MyProfile.UpdatePassword"));
		detailsDrawer.setContent(this.formLayout);
		detailsDrawer.show();
	}

	private DetailsDrawer createDetailsDrawer() {
		detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);
		detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("MyProfile.UpdateProfile"));
		detailsDrawerHeader.addCloseListener(buttonClickEvent -> detailsDrawer.hide());
		detailsDrawer.setHeader(detailsDrawerHeader);
		return detailsDrawer;
	}

	private void initiateForm(){
		this.formLayout.addClassNames(LumoStyles.Padding.Bottom.L,
				LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
		this.formLayout.setResponsiveSteps(
				new FormLayout.ResponsiveStep("0", 1,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("600px", 3,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("1024px", 3,
						FormLayout.ResponsiveStep.LabelsPosition.TOP));

		this.formLayout.addFormItem(username, getTranslation("User.username"));
		this.formLayout.addFormItem(oldPassword, getTranslation("User.oldPassword"));
		this.formLayout.addFormItem(newPassword, getTranslation("User.newPassword"));
		this.formLayout.addFormItem(retypePassword, getTranslation("User.password.retype"));

		save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
		save.addClassName("custom-primary-button");
		cancel = UIUtils.createPrimaryButton(getTranslation("main.Cancel"));
		cancel.addClassName("custom-secondary-button");


		save.addClickListener(e -> {
			try {
				if (this.binder.isValid()) {
					this.binder.writeBean(this.user);
						updateObjectUser(this.user);
						this.detailsDrawer.hide();
				}
				else {
					BinderValidationStatus<User> validate = this.binder.validate();
					String errorText = validate.getFieldValidationStatuses()
							.stream().filter(BindingValidationStatus::isError)
							.map(BindingValidationStatus::getMessage)
							.map(Optional::get).distinct()
							.collect(Collectors.joining(", "));

					Logger.info("Validation Error: " + errorText);
				}
//
			}catch(Exception ex){
				this.binder.readBean(this.user);
				presentUnsucessfulNotification(ex);
				this.Logger.error("Error save/Update in Change Password: \n" + ExceptionUtils.getStackTrace(ex));
			}
		});
		cancel.addClickListener(e -> {
			this.binder.readBean(this.user);
			detailsDrawer.hide();
		});

		// Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(save, cancel);
		actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
		this.formLayout.add(actions,3);
		UIUtils.setBackgroundColor("white", this);
	}

	/**
	 * Update Password Form Methods
	 */
	private void initiateFormFields(){
		username.setValue(this.user.getUsername());
		username.setEnabled(false);
		username.setReadOnly(true);

		oldPassword.setRevealButtonVisible(true);
		oldPassword.setRequired(true);
		oldPassword.setPreventInvalidInput(true);
		oldPassword.setRequiredIndicatorVisible(true);

		newPassword.setRevealButtonVisible(true);
		newPassword.setRequired(true);
		newPassword.setPreventInvalidInput(true);
		newPassword.setRequiredIndicatorVisible(true);

		retypePassword.setRevealButtonVisible(true);
		retypePassword.setRequired(true);
		retypePassword.setPreventInvalidInput(true);
		retypePassword.setRequiredIndicatorVisible(true);
	}

	private void initiateBinder(){

		this.binder.forField(oldPassword)
				.withValidator(oldPassword -> UserService.verifyUserPassword(this.user, oldPassword) , getTranslation("User.error.incorrectOldPassword"))
//                .withValidator(password -> !validatePassword(password, this.user.getUsername()) , getTranslation("User.error.incorrectPassword"))
				.bind(user1 -> "", User::setOldPassword);

		this.binder.forField(newPassword)
				.withValidator(password -> !UserService.verifyUserPassword(this.user, this.newPassword.getValue()) , getTranslation("User.error.oldPassword"))
				.withValidator(password -> !validatePassword(password, this.user.getUsername()) , getTranslation("User.error.incorrectPassword"))
				.bind(user1 -> "", User::setPassword);

		this.binder.forField(retypePassword)
				.withValidator(retypePassword ->  retypePassword != null ? retypePassword.equals(this.newPassword.getValue()) : true, getTranslation("User.error.passwordMismatch"))
				.bind(user1 -> "", User::setRetypePassword);

		this.binder.readBean(this.user);
	}

	private Boolean validatePassword(String password, String username){
		Boolean err = false;
		for (UserPwdPolicy policy : policies) {
			if ("P_LEN".equals(policy.getPolicyCode()) && password.length() < Integer.parseInt(policy.getValue())) {
				err = true;
				presentUnsucessfulNotification("User.error.passwordLength");
				break;
			} else if ("P_UNAME".equals(policy.getPolicyCode()) && password.toLowerCase().contains(username.toLowerCase())) {
				err = true;
				presentUnsucessfulNotification("User.error.passwordContainsUsername");
				break;
			} else if ("P_PATT".equals(policy.getPolicyCode()) && !Pattern.matches(policy.getValue(), password)) {
				err = true;
				presentUnsucessfulNotification("User.error.passwordPattern");
				break;
			}
		}
		if(err) {return null;}
		return err;
	}

	private void presentSuccessfulNotification(){
		Notification notification = new Notification();
		notification.setPosition(Notification.Position.BOTTOM_START);
		notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
		notification.setDuration(10000);
		notification.setText(getTranslation("main.SaveSuccessful"));
		notification.setOpened(true);
	}

	private void presentRefreshNotification(){
		Notification refreshNotification = new Notification();
		refreshNotification.setPosition(Notification.Position.BOTTOM_START);
		refreshNotification.setThemeName(NotificationVariant.LUMO_CONTRAST.getVariantName());
		refreshNotification.setDuration(10000);
		refreshNotification.setText(getTranslation("main.refreshNotification"));
		refreshNotification.setOpened(true);
	}

	private void presentUnsucessfulNotification(Exception message){
		Notification notification = new Notification();
		notification.setPosition(Notification.Position.BOTTOM_END);
		notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
		notification.setDuration(10000);
		notification.setText("Error: " + message.getCause());
		notification.setOpened(true);
	}

	private void presentUnsucessfulNotification(String message){
		Notification notification = new Notification();
		notification.setPosition(Notification.Position.BOTTOM_END);
		notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
		notification.setDuration(10000);
		notification.setText("Error: " + getTranslation(message));
		notification.setOpened(true);
	}

	private void updateObjectUser(User user){
		try {
			UserService.changeUserPassword(user,user.getPassword());
			user.setLastChgPassDateTime(LocalDateTime.now());

			this.userRepositoryImplementation.save(user);
			Logger.info("Save/Update successful for user: " + user.getUsername());
			presentSuccessfulNotification();
			Logger.info("Update password successful for user: " + user.getUsername());
			secLog(UserAction.BACKOFFICE_UPDATE_PASS, user);


		}catch(Exception e){
			this.Logger.error("Error Change Password: \n" + ExceptionUtils.getStackTrace(e));
			presentUnsucessfulNotification(e);
		}
	}

	private void secLog(UserAction action, Object object){
		this.securityLogImplementation.secLog(action, object, getClass().getSimpleName());
	}

}
