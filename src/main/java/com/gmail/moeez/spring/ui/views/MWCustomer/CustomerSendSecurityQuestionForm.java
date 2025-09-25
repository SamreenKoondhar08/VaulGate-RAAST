package com.gmail.moeez.spring.ui.views.MWCustomer;

import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.CMS.CustomerSendSecurityQuestionsHistory;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.services.RequestHandler;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Optional;
import java.util.stream.Collectors;

public class CustomerSendSecurityQuestionForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(CustomerSendSecurityQuestionForm.class);
    private MWCustomerImplementation mwCustomerImplementation;
    private ConfigurableFilterDataProvider<CustomerSendSecurityQuestionsHistory,Void,String> dp;

    private Notification notification;
    private CustomerSendSecurityQuestionsHistory entity;
    private Binder<CustomerSendSecurityQuestionsHistory> binder = new Binder<>(CustomerSendSecurityQuestionsHistory.class);

    //Form Elements
    private MemoryBuffer buffer = new MemoryBuffer();
    private Upload upload = new Upload(buffer);
//    private Upload upload;

    private Button save;


    public CustomerSendSecurityQuestionForm(CustomerSendSecurityQuestionsHistory customerSendSecurityQuestionsHistory, MWCustomerImplementation mwCustomerImplementation) {
        this.entity = customerSendSecurityQuestionsHistory;
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.notification = new Notification();

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }
    private void initiateFormFields(){
        upload.setAutoUpload(true);
        upload.setMaxFileSize(512000);
        upload.setMaxFiles(1);
        upload.addClassName("custom-upload-button");
    }

    private void initiateBinder(){
        this.binder.readBean(this.entity);
    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 1,
                        ResponsiveStep.LabelsPosition.TOP));

        this.addFormItem(upload, getTranslation("CustomerSendSecurityQuestionsHistory.File"));


        save = UIUtils.createPrimaryButton(getTranslation("CustomerSendSecurityQuestionsHistory.Issue"));
        save.addClassName("custom-primary-button");
        save.setWidth("150px");

        save.addClickListener(e -> {
            try {
                if (this.binder.isValid()) {
                    if(buffer.getFileData() != null) {
                        this.entity.setFile(convertStreamToString(buffer.getInputStream()));
                        this.entity.setFileName(buffer.getFileName());
                        this.binder.writeBean(this.entity);
                        insertObjectCustomerSendSecurityQuestionsHistory(this.entity);
                    }
                    else{
                        presentUnsuccessfulNotification("CustomerSendSecurityQuestionsHistory.IssueError");
                    }
                }
                else {
                    BinderValidationStatus<CustomerSendSecurityQuestionsHistory> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText);
                }
//
            }catch(Exception ex){
                this.binder.readBean(this.entity);
                presentUnsucessfulNotification(ex);
                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
            }
        });

        this.add(save);
        UIUtils.setBackgroundColor("white", this);
    }
    private String convertStreamToString(InputStream is) throws IOException {
        byte[] targetArray = IOUtils.toByteArray(is);
        return Base64.getEncoder().encodeToString(targetArray);
    }
    private void insertObjectCustomerSendSecurityQuestionsHistory(CustomerSendSecurityQuestionsHistory customerSendSecurityQuestionsHistory){
        this.entity.setSecretQuestionSendDate(LocalDateTime.now());
        this.entity.setSystemIp(SpringVaadinSession.getCurrent().getBrowser().getAddress());
        this.entity.setUser((User)SpringVaadinSession.getCurrent().getAttribute("User"));

        try {
            RequestHandler requestHandler = new RequestHandler();
            AgentPortalWsEntity agentPortalWsEntity = requestHandler.issueSecurityQuestionAnswerAPICall(customerSendSecurityQuestionsHistory);
            if (agentPortalWsEntity != null && agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
                this.mwCustomerImplementation.save(customerSendSecurityQuestionsHistory);
                secLog(UserAction.CREATE, customerSendSecurityQuestionsHistory);
                Logger.info("Insert Successful of CustomerSendSecurityQuestionsHistory with id: " + this.entity.getId());
                presentSuccessfulNotification();
            }

        }catch(Exception e){
            Logger.error("Error in customerSendSecurityQuestionsHistory Insert/Issue_Sms : \n" + ExceptionUtils.getStackTrace(e));
        }

    }
    private void presentSuccessfulNotification(){
        this.notification.setPosition(Notification.Position.BOTTOM_START);
        this.notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        this.notification.setDuration(10000);
        this.notification.setText(getTranslation("main.SaveSuccessful"));
        this.notification.setOpened(true);

        Notification notification1 = new Notification();
        notification1.setPosition(Notification.Position.BOTTOM_START);
        notification1.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        notification1.setDuration(10000);
        notification1.setText(getTranslation("KYCMonitoring.MessageSent"));
        notification1.setOpened(true);
    }
    private void presentUnsuccessfulNotification(String message){
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        this.notification.setDuration(10000);
        this.notification.setText(getTranslation(message));
        this.notification.setOpened(true);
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
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
        this.notification.setDuration(10000);
        this.notification.setText("Error: " + message.getCause());
        this.notification.setOpened(true);
    }
    private void presentUnsucessfulNotification(String message){
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
        this.notification.setDuration(10000);
        this.notification.setText(getTranslation(message));
        this.notification.setOpened(true);
    }
    public ConfigurableFilterDataProvider<CustomerSendSecurityQuestionsHistory, Void, String> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<CustomerSendSecurityQuestionsHistory, Void, String> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }







}







