package com.gmail.moeez.spring.ui.components.forgorPasswordComponent;

import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.ForgotPasswordModel;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.services.RequestHandler;
import com.gmail.moeez.spring.Configuration.TranslationProvider;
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
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.validator.StringLengthValidator;
import com.vaadin.flow.server.VaadinSession;

import static java.lang.System.setProperty;

public class ForgotPasswordComponent extends Dialog {
    private RequestHandler requestHandler;
    private Notification notification = new Notification();

//    Dialog dialog;
    public static String CLASS_NAME = "forgotPassword";

    public ForgotPasswordComponent() {
        setProperty("vaadin.i18n.provider", TranslationProvider.class.getName());

//        dialog = new Dialog();
        this.setCloseOnEsc(true);
        this.setCloseOnOutsideClick(true);
        this.setMinWidth("200px");
        this.setMaxWidth("200px");

        FlexBoxLayout content = new FlexBoxLayout(createHeader() ,createForgotPassword());
        content.setFlexDirection(FlexDirection.COLUMN);

        this.add(content);
        this.setOpened(true);
    }


    private FormLayout createForgotPassword() {
        Binder<ForgotPasswordModel> binder = new Binder<>();

        TextField username = new TextField();
        username.setRequiredIndicatorVisible(true);
        username.setRequired(true);

        Button generateTemporaryPassword = UIUtils.createPrimaryButton(getTranslation("main.GetTemporaryPassword"));
        generateTemporaryPassword.addClassName("custom-primary-button");

//        Label message = new Label("Use this temporary password on next login");

        generateTemporaryPassword.addClickListener(e -> {
            try {

//			Custom Validation to check if any field is null
                if (username.getValue() != null && !username.getValue().equals("")) {
                    if (username.getValue().length() < 6) {
                        notification.setText(getTranslation("main.InvalidUsernameLength")+ "(min:6)");
                        notification.setDuration(3000);
                        notification.setPosition(Notification.Position.BOTTOM_END);
                        notification.setOpened(true);
                        throw new Exception("Invalid username length (min:6)");
                    }

//                    ForgotPasswordModel forgotPasswordModel = new ForgotPasswordModel(username.getValue());
                    generateTemporaryPasswordAPICall(username.getValue());

                }else{
                    notification.setText(getTranslation("main.EnterUsername"));
                    notification.setDuration(3000);
                    notification.setPosition(Notification.Position.BOTTOM_END);
                    notification.setOpened(true);
                }
            }catch(Exception ex){
                if(ex.getMessage() != null && ex.getMessage().equals("Invalid username length (min:6)")) {
                    System.out.println(ex.getMessage());
                }else{
                    ex.printStackTrace();
                }
            }

        });

        username.addKeyDownListener(com.vaadin.flow.component.Key.ENTER, (ComponentEventListener<KeyDownEvent>) keyDownEvent -> {
            generateTemporaryPassword.click();
        });

        binder.forField(username)
                .withValidator(new StringLengthValidator(
                        getTranslation("main.PleaseProvideUsernameOfAppropriateLength")+ " (min: 6, max: 20)", 6, 20))
                .bind(ForgotPasswordModel::getUsername, ForgotPasswordModel::setUsername);

        // Form layout
        FormLayout form = new FormLayout();
        form.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
        form.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("600px", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("1024px", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP));

        form.setWidth("200px");

        form.addFormItem(username, getTranslation("main.Username"));
        form.addFormItem(generateTemporaryPassword, "");
//        form.addFormItem(message, "");

        return form;
    }

    private Component createHeader() {
        Label title = UIUtils.createH4Label(getTranslation("main.ForgotPassword"));


        FlexBoxLayout header = new FlexBoxLayout(title);
        header.setAlignItems(FlexComponent.Alignment.CENTER);
        header.setMargin(Bottom.S, Horizontal.RESPONSIVE_M, Top.S);
        return header;
    }


    public void generateTemporaryPasswordAPICall(String userName){
        requestHandler = new RequestHandler();

        AgentPortalWsEntity agentPortalWsEntity = requestHandler.passwordResetAPICall(userName);
        try {
        if (agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey())) {
            notification.setText(getTranslation("main.Notification.ForgotPasswordSentMessage"));
            notification.setDuration(2000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            notification.setOpened(true);
            clearOutSession();

            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }


    public static void clearOutSession(){
        VaadinSession.getCurrent().getSession().invalidate();
        UI.getCurrent().getPage().executeJavaScript("window.location.href=''");
    }
}
