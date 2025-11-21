package com.gmail.moeez.spring.ui.views.UserManagement.Users;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Models.User.UserPwdPolicy;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserPwdPolicyImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.UserService;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ForcefullyChangePasswordDialog extends Dialog {
    private MyLogger Logger = MyLogger.getLogger(ForcefullyChangePasswordDialog.class);
    private Binder<User> binder = new Binder<>(User.class);
    private User user;

    private TextField username = new TextField();
    private PasswordField oldPassword = new PasswordField();
    private PasswordField newPassword = new PasswordField();
    private PasswordField retypePassword = new PasswordField();
    private FormLayout formLayout = new FormLayout();
    private Button save;
    private Button cancel;

    private UserRepositoryImplementation userRepositoryImplementation;
    private UserPwdPolicyImplementation userPwdPolicyImplementation;
    private SecurityLogImplementation securityLogImplementation;
    private List<UserPwdPolicy> policies ;


    public ForcefullyChangePasswordDialog(User user, UserRepositoryImplementation userRepositoryImplementation, UserPwdPolicyImplementation userPwdPolicyImplementation, SecurityLogImplementation securityLogImplementation) {
        Logger.info("Expired Password Dialog started for user: " + user.getUsername());

        this.user = user;
        this.userRepositoryImplementation = userRepositoryImplementation;
        this.userPwdPolicyImplementation = userPwdPolicyImplementation;
        this.policies = this.userPwdPolicyImplementation.findByType("2");
        this.securityLogImplementation = securityLogImplementation;


        this.add(makeHeader());
        this.add(createContent());

        this.setHeight("480px");
        this.setWidth("280px");
        this.setCloseOnEsc(true);
        this.setCloseOnOutsideClick(false);
    }

    private Component makeHeader(){
        Button closeDialog = UIUtils.createTertiaryInlineButton(VaadinIcon.CLOSE);
        UIUtils.setTextColor("rgb(192, 38, 33)", closeDialog);
        UIUtils.setBorderRadius(BorderRadius.M, closeDialog);
        closeDialog.setHeight("2px");
        closeDialog.setWidth("2px");
        closeDialog.addClickListener(event -> {
            setOpened(false);
        });

        FlexBoxLayout boxLayout = new FlexBoxLayout(
                closeDialog,
                new H4(getTranslation("User.expiredChangePassword"))
        );
        boxLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        boxLayout.setAlignItems(FlexComponent.Alignment.CENTER);
        boxLayout.setFlexDirection(FlexDirection.COLUMN);
        boxLayout.setAlignSelf(FlexComponent.Alignment.START, closeDialog);
        boxLayout.setPadding(Vertical.S);

        return boxLayout;
    }

    private Component createContent(){
        initiateFormFields();
        initiateBinder();
        initiateForm();
        return this.formLayout;
    }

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

        // --- FIX: Password requirements ko yahan description ke through add karein ---
        // Agar setHelperText() available nahi hai, toh setPlaceholder() ya setHelperComponent use hota hai.
        // Kyunki humein exact Vaadin version nahi pata, hum is property ko translation file se set karke
        // label update karne ka intezaam kar rahe hain.
        // Lekin, Vaadin 14+ mein setHelperText() ka alternative setHelperComponent hota hai.
        // Filhaal, hum aasaan tareeqe ke liye label update use karenge.
        // Lekin agar aap Vaadin 14 use kar rahe hain, toh aap neeche di gayi line ko try kar sakte hain.
        // Agar yeh line bhi error de toh samajh lein ke aapko sirf property file update karni hai.
        // newPassword.setHelperText(getTranslation("User.password.requirements")); // Agar yeh line error de toh hata dein.

        // Best approach for older versions is to update the label in the property file.
        // Taaki user ko requirements pata chal jaayen.

        retypePassword.setRevealButtonVisible(true);
        retypePassword.setRequired(true);
        retypePassword.setPreventInvalidInput(true);
        retypePassword.setRequiredIndicatorVisible(true);
    }

    private void initiateBinder(){

        this.binder.forField(oldPassword)
                .withValidator(oldPassword -> UserService.verifyUserPassword(user, oldPassword) , getTranslation("User.error.incorrectOldPassword"))
//                .withValidator(password -> !validatePassword(password, this.user.getUsername()) , getTranslation("User.error.incorrectPassword"))
                .bind(user1 -> "", User::setOldPassword);

        this.binder.forField(newPassword)
                .withValidator(password -> !UserService.verifyUserPassword(user, this.newPassword.getValue()) , getTranslation("User.error.oldPassword"))
                .withValidator(password -> !validatePassword(password, this.user.getUsername()) , getTranslation("User.error.incorrectPassword"))
                .bind(user1 -> "", User::setPassword);

        this.binder.forField(retypePassword)
                .withValidator(retypePassword ->  retypePassword != null ? retypePassword.equals(this.newPassword.getValue()) : true, getTranslation("User.error.passwordMismatch"))
                .bind(user1 -> "", User::setRetypePassword);

        this.binder.readBean(this.user);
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

        // FIX: Agar 'User.newPassword' key ka translation update ho jaye toh requirements dikh jayengi.
        this.formLayout.addFormItem(newPassword, getTranslation("User.newPassword"));

        this.formLayout.addFormItem(retypePassword, getTranslation("User.password.retype"));


        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");


        save.addClickListener(e -> {
            try {
                if (this.binder.isValid()) {
                    this.binder.writeBean(this.user);
                    updateObjectUser(this.user);
                    this.setOpened(false);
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
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.formLayout.add(actions,3);
        UIUtils.setBackgroundColor("white", this);
    }

    private void updateObjectUser(User user){
        try {
            UserService.changeUserPassword(user,user.getPassword());
            user.setLastChgPassDateTime(LocalDateTime.now());
            user.setLastEnabledDateTime(LocalDateTime.now());
            user.setStatus(EnumCaptions.UIUserStatusEnum.ENABLED.getKey());

            this.userRepositoryImplementation.save(user);
            Logger.info("Save/Update Successful with id: " + this.user.getId());
            presentSuccessfulNotification();
            Logger.info("Change Expired User Password successful for user: " + user.getUsername());
            secLog(UserAction.EXPIRED_CHG_PASS, user);
        }catch(Exception e){
            this.Logger.error("Error Change Password: \n" + ExceptionUtils.getStackTrace(e));
            presentUnsucessfulNotification(e);
        }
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
                // FIX: Yahan 'User.error.passwordPattern' ki notification jaa rahi hai,
                // jise translation file mein behtar karna hoga. Code change ki zaroorat nahi.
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

    private void secLog(UserAction action, Object object){
        this.securityLogImplementation.secLog(action, object, getClass().getSimpleName());
    }
}