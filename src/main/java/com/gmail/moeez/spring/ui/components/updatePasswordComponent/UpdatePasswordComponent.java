package com.gmail.moeez.spring.ui.components.updatePasswordComponent;

import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.ForgotPasswordModel;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.services.RequestHandler;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Top;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.KeyDownEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.validator.StringLengthValidator;
import com.vaadin.flow.server.VaadinSession;

import java.util.Optional;
import java.util.stream.Collectors;

public class UpdatePasswordComponent extends Dialog{
    private String userName;
    private String action;
    private RequestHandler requestHandler;
    private Notification notification = new Notification();
    private AgentPortalWsEntity agentPortalWsEntity = new AgentPortalWsEntity();


    public static final String updateCredentials = "updateCredentials";
    public static final String updatePassword = "updatePassword";

    private Button save;

    //    Dialog dialog;
    public static String CLASS_NAME = "forgotPassword";

    public UpdatePasswordComponent(String userName, String action) {
//        dialog = new Dialog();
        this.setCloseOnEsc(true);
        this.setCloseOnOutsideClick(true);
        this.setMinWidth("200px");
        this.setMaxWidth("200px");
        this.userName = userName;
        this.action = action;

        FlexBoxLayout content = new FlexBoxLayout(createHeader() ,createUpdateCredentials());
        content.setFlexDirection(FlexDirection.COLUMN);

        this.add(content);
        this.setOpened(true);
    }


    public UpdatePasswordComponent(String action) {
        this.setCloseOnEsc(true);
        this.setCloseOnOutsideClick(true);
        this.setMinWidth("200px");
        this.setMaxWidth("200px");
        this.action = action;


        FlexBoxLayout content = new FlexBoxLayout(createHeader() ,createUpdateCredentials());
        content.setFlexDirection(FlexDirection.COLUMN);

        this.add(content);
        this.setOpened(true);
    }


    private FormLayout createUpdateCredentials() {
        Binder<ForgotPasswordModel> binder = new Binder<>();

        TextField username = new TextField();
        username.setRequiredIndicatorVisible(true);
        username.setRequired(true);

        TextField newUsername = new TextField();
//        newUsername.setRequiredIndicatorVisible(true);
//        newUsername.setRequired(true);
//        newUsername.setLabel("New Username");

        PasswordField pin = new PasswordField();
        pin.setRequiredIndicatorVisible(true);
        pin.setRequired(true);
        pin.setMaxLength(4);
        pin.setMinLength(4);

        PasswordField confirmPin = new PasswordField();
        confirmPin.setRequiredIndicatorVisible(true);
        confirmPin.setRequired(true);
        confirmPin.setMaxLength(4);
        confirmPin.setMinLength(4);

        confirmPin.addKeyDownListener(com.vaadin.flow.component.Key.ENTER, (ComponentEventListener<KeyDownEvent>) keyDownEvent -> {
            save.click();
        });
        confirmPin.setRequired(true);

//        if(this.userName != null && !this.userName.equals("")){
//            username.setValue(this.userName);
//            username.setEnabled(false);
//        }



//        if(this.action != null && this.action.equals(updatePassword) ){
//            newUsername.setVisible(false);
//            username.setValue(this.userName);
//            username.setEnabled(false);
//            pin.setVisible(false);
//        }
//        if(this.action != null && this.action.equals(updateCredentials) ){
//            newUsername.setVisible(true);
////            username.setValue(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
//            username.setValue(this.userName);
//            username.setEnabled(false);
//
//            pin.setVisible(true);
//            pin.setRequired(true);
//
//
////            binder.forField(username)
////                .withValidator(new StringLengthValidator(
////                        "Please provide username of appropriate length (min: 6, max: 20)", 6, 20))
////                .bind(ForgotPasswordModel::getNewUsername, ForgotPasswordModel::setNewUsername);
//        }

        PasswordField password = new PasswordField();
        password.setRequiredIndicatorVisible(true);
        password.setRequired(true);

        PasswordField confirmPassword = new PasswordField();
        confirmPassword.setRequiredIndicatorVisible(true);
        confirmPassword.addKeyDownListener(com.vaadin.flow.component.Key.ENTER, (ComponentEventListener<KeyDownEvent>) keyDownEvent -> {
            save.click();
        });
        confirmPassword.setRequired(true);

//        binder.forField(username)
//                .withValidator(new StringLengthValidator(
//                        "Please provide username of appropriate length (min: 6, max: 20)", 6, 20))
//                .bind(ForgotPasswordModel::getUsername, ForgotPasswordModel::setUsername);


        binder.forField(password)
                .withValidator(new StringLengthValidator(
                        getTranslation("main.Notification.PasswordLength")+ " (min: 6 , max: 16)", 6, 16))
//                .withValidator( newPassword -> !password.getValue().equals(confirmPassword.getValue()), "The passwords do not match!!")
                .bind(ForgotPasswordModel::getNewPassword, ForgotPasswordModel::setNewPassword);
//        binder.forField(pin)
//                .withValidator(new StringLengthValidator(
//                        "Please enter pin of length (4)", 4, 4))
//                .bind(ForgotPasswordModel::getNewPin, ForgotPasswordModel::setNewPin);

        // Form layout
        FormLayout form = new FormLayout();
        form.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.XS);
        form.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("600px", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("1024px", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP));

        form.setWidth("200px");

//        form.addFormItem(username, "Username");
//        form.addFormItem(newUsername, "");
//        form.addFormItem(password, "New Password");
//        form.addFormItem(confirmPassword, "Confirm Password");
//        form.addFormItem(pin, "PIN");
//        form.addFormItem(confirmPin, "Confirm PIN");

        if(this.action != null && this.action.equals(updateCredentials) ) {
            newUsername.setRequiredIndicatorVisible(true);
            newUsername.setRequired(true);
            newUsername.setVisible(true);

            username.setValue(this.userName);
            username.setEnabled(false);
            pin.setVisible(true);
            pin.setRequired(true);

            form.addFormItem(username, getTranslation("main.Username"));
            form.addFormItem(newUsername, getTranslation("main.NewUsername"));
            form.addFormItem(password, getTranslation("main.NewPassword"));
            form.addFormItem(confirmPassword, getTranslation("main.ConfirmPassword"));
            form.addFormItem(pin, getTranslation("main.PIN"));
            form.addFormItem(confirmPin, getTranslation("main.ConfirmPIN"));
        }


        if(this.action != null && this.action.equals(updatePassword) ){
            username.setValue(this.userName);
            username.setEnabled(false);

            form.addFormItem(username, getTranslation("main.Username"));
            form.addFormItem(password,  getTranslation("main.NewPassword"));
            form.addFormItem(confirmPassword, getTranslation("main.ConfirmPassword"));
        }



        save = UIUtils.createPrimaryButton(getTranslation("main.UpdateCredentials"));
        save.addClassName("custom-primary-button");
        save.addClickListener(e -> {
            try {

//			Custom Validation to check if any field is null
                if (username.getValue() != null && !username.getValue().equals("")
                        && password.getValue() != null && !password.getValue().equals("")
                        && confirmPassword.getValue() != null && !confirmPassword.getValue().equals("")

                ) {

                    if(this.action.equals(updateCredentials) ){

                        if (newUsername.getValue().length() < 6) {
                            notification.setText(getTranslation("main.Notification.InvalidNewUsernameLength") + " (min:6)");
                            notification.setDuration(30000);
                            notification.setPosition(Notification.Position.BOTTOM_END);
                            notification.setOpened(true);
                            throw new Exception("Invalid new username length (min:6)");
                        }

                        if(newUsername.getValue()== null && newUsername.getValue().equals("")){
                            notification.setText(getTranslation("main.Notification.EnterNewUserName"));
                            notification.setDuration(20000);
                            notification.setPosition(Notification.Position.BOTTOM_END);
                            notification.setOpened(true);
                            throw new Exception("Enter new user name");
                        }

                        if( pin.getValue()== null && pin.getValue().equals("")  && confirmPin.getValue()== null && confirmPin.getValue().equals("")){
                            notification.setText(getTranslation("main.EnterPinConfirmPin"));
                            notification.setDuration(20000);
                            notification.setPosition(Notification.Position.BOTTOM_END);
                            notification.setOpened(true);
                            throw new Exception("Enter Pin/Confirm Pin");
                        }

                        if(!pin.getValue().matches("[0-9]+")){
                            notification.setText(getTranslation("main.InvalidPIN"));
                            notification.setDuration(20000);
                            notification.setPosition(Notification.Position.BOTTOM_END);
                            notification.setOpened(true);
                            throw new Exception("Invalid PIN");
                        }

                        if(!pin.getValue().equals(confirmPin.getValue())){
                            notification.setText(getTranslation("main.ThePinsDoNotMatch"));
                            notification.setDuration(20000);
                            notification.setPosition(Notification.Position.BOTTOM_END);
                            notification.setOpened(true);
                            throw new Exception("The pins do not match");
                        }
                    }

                    if(!password.getValue().equals(confirmPassword.getValue())){
                        notification.setText(getTranslation("main.ThePasswordsDoNotMatch"));
                        notification.setDuration(20000);
                        notification.setPosition(Notification.Position.BOTTOM_END);
                        notification.setOpened(true);
                        throw new Exception("The passwords do not match");
                    }


                    if (binder.isValid()) {
//                        ForgotPasswordModel forgotPasswordModel = new ForgotPasswordModel(username.getValue(), password.getValue());
                        ForgotPasswordModel forgotPasswordModel = new ForgotPasswordModel();
                        forgotPasswordModel.setUsername(username.getValue());
                        forgotPasswordModel.setNewUsername((newUsername.getValue() != null && !newUsername.getValue().equals("")) ? newUsername.getValue() : "" );
                        forgotPasswordModel.setNewPassword(password.getValue());

                        //Setting PIN
                        forgotPasswordModel.setNewPin((pin.getValue() != null && !pin.getValue().equals("")) ? pin.getValue() : "" );

                        updatePasswordAPICall(forgotPasswordModel);


                    }
                    //Remove Block later because this block may never be used
                    else {
                        BinderValidationStatus<ForgotPasswordModel> validate = binder.validate();
                        String errorText = validate.getFieldValidationStatuses()
                                .stream().filter(BindingValidationStatus::isError)
                                .map(BindingValidationStatus::getMessage)
                                .map(Optional::get).distinct()
                                .collect(Collectors.joining(", "));

                        this.notification.setText(errorText);
                        this.notification.setDuration(10000);
                        this.notification.setPosition(Notification.Position.BOTTOM_END);
                        this.notification.setOpened(true);
                    }
                } else {
                    this.notification.setText(getTranslation("main.KindlyProvideInformationError"));
                    this.notification.setDuration(10000);
                    this.notification.setPosition(Notification.Position.BOTTOM_END);
                    this.notification.setOpened(true);
                }
            }catch(Exception ex){
                if(ex.getMessage() != null && ex.getMessage().equals("The passwords do not match")) {
                    System.out.println(ex.getMessage());
                }else{
                    ex.printStackTrace();
                }
            }

        });

        // Button bar
//        HorizontalLayout actions = new HorizontalLayout();
//        actions.add(save);
//        save.getStyle().set("marginRight", "10px");
        form.add(save);
        return form;
    }

    private Component createHeader() {
        Label title = UIUtils.createH4Label(getTranslation("main.UpdateCredentials"));


        FlexBoxLayout header = new FlexBoxLayout(title);
        header.setAlignItems(FlexComponent.Alignment.CENTER);
        header.setMargin(Bottom.S, Horizontal.RESPONSIVE_M, Top.S);
        return header;
    }


    public void updatePasswordAPICall(ForgotPasswordModel forgotPasswordModel){
        requestHandler = new RequestHandler();
//        AgentPortalWsEntity agentPortalWsEntity = new AgentPortalWsEntity();

        if(this.action.equals(updateCredentials)) {
            this.agentPortalWsEntity = requestHandler.firstLoginAPICall(forgotPasswordModel);
            notification.setText(getTranslation("main.Notification.CredentialsSuccessfullyUpdated"));
        }

        if(this.action.equals(updatePassword)) {
            this.agentPortalWsEntity = requestHandler.updatePasswordAPICall(forgotPasswordModel);
            notification.setText(getTranslation("main.Notification.PasswordSuccessfullyUpdated"));
        }

        if (this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey())) {
//            notification.setText("Password successfully updated. Kindly use your new password to login");
            notification.setDuration(2000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            notification.setOpened(true);
            clearOutSession();
        }
    }


    public static void clearOutSession(){
        VaadinSession.getCurrent().getSession().invalidate();
        UI.getCurrent().getPage().executeJavaScript("window.location.href=''");
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

}
