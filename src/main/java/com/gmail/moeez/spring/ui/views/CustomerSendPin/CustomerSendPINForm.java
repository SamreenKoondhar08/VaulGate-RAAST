package com.gmail.moeez.spring.ui.views.CustomerSendPin;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.MWIsMigratedActiveCustomerDataProvider;
import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.CMS.CustomerSendPINHistory;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Optional;
import java.util.stream.Collectors;


public class CustomerSendPINForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(CustomerSendPINForm.class);
    private MWCustomerImplementation mwCustomerImplementation;
    private ConfigurableFilterDataProvider<CustomerSendPINHistory,Void,String> dp;

    private Notification notification;
    private CustomerSendPINHistory entity;
    private Binder<CustomerSendPINHistory> binder = new Binder<>(CustomerSendPINHistory.class);

    //Form Elements
    private MemoryBuffer buffer = new MemoryBuffer();
    private Upload upload = new Upload(buffer);
    private ComboBox<MWCustomer> mwCustomerComboBox = new ComboBox();

    private Button save;

    public CustomerSendPINForm(CustomerSendPINHistory customerSendPINHistory, MWCustomerImplementation mwCustomerImplementation) {
        this.entity = customerSendPINHistory;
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

        mwCustomerComboBox.setDataProvider(getMWCustomers());
        mwCustomerComboBox.setItemLabelGenerator(item -> item.getFirstname() + ": " + item.getMobileNumber());
        mwCustomerComboBox.setClearButtonVisible(true);
//        mwCustomerComboBox.setPlaceholder(getTranslation("CustomerSendPINHistory.MwCustomer"));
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

        this.addFormItem(upload, getTranslation("CustomerSendPINHistory.File"));
        this.addFormItem(mwCustomerComboBox,getTranslation("CustomerSendPINHistory.MwCustomer"));


        save = UIUtils.createPrimaryButton(getTranslation("CustomerSendPINHistory.Issue"));
        save.addClassName("custom-primary-button");
        save.setWidth("150px");

        save.addClickListener(e -> {
            try {
                if (this.binder.isValid()) {
                    if(buffer.getFileData() != null && mwCustomerComboBox.getValue() != null) {
                        this.entity.setMwCustomer(mwCustomerComboBox.getValue());
                        this.entity.setFile(convertStreamToString(buffer.getInputStream()));
                        this.entity.setFileName(buffer.getFileName());
                        this.binder.writeBean(this.entity);
                        insertObjectCustomerSendPINHistory(this.entity);
                    }
                    else{
                        presentUnsuccessfulNotification("CustomerSendPINHistory.IssueError");
                    }
                }
                else {
                    BinderValidationStatus<CustomerSendPINHistory> validate = this.binder.validate();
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

    //Working One
//    private void insertObjectCustomerSendPINHistory(CustomerSendPINHistory customerSendPINHistory){
//        this.entity.setSecretQuestionSendDate(LocalDateTime.now());
//        this.entity.setSystemIp(SpringVaadinSession.getCurrent().getBrowser().getAddress());
//        this.entity.setUser((User)SpringVaadinSession.getCurrent().getAttribute("User"));
//        this.mwCustomerImplementation.save(customerSendPINHistory);
//        Logger.info("Insert Successful of CustomerSendPINHistory with id: " + this.entity.getId());
//        secLog(UserAction.CREATE, customerSendPINHistory);
//        presentSuccessfulNotification();
////    }


    private void insertObjectCustomerSendPINHistory(CustomerSendPINHistory customerSendPINHistory){
        this.entity.setPinSendDate(LocalDateTime.now());
        this.entity.setSystemIp(SpringVaadinSession.getCurrent().getBrowser().getAddress());
        this.entity.setUser((User)SpringVaadinSession.getCurrent().getAttribute("User"));

        try {
            AgentPortalWsEntity agentPortalWsEntity =
                    this.mwCustomerImplementation.getRequestHandlerService().issueFinancialPINAPICall(customerSendPINHistory);
            if (agentPortalWsEntity != null && agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
                this.mwCustomerImplementation.save(customerSendPINHistory);
                secLog(UserAction.CREATE, customerSendPINHistory);
                Logger.info("Insert Successful of CustomerSendPINHistory with id: " + this.entity.getId());
                presentSuccessfulNotification();
            }

        }catch(Exception e){
            Logger.error("Error in CustomerSendPINHistory Insert/Issue_Sms : \n" + ExceptionUtils.getStackTrace(e));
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

    public ConfigurableFilterDataProvider<CustomerSendPINHistory, Void, String> getDp() {
        return dp;
    }

    private DataProvider getMWCustomers(){
        return (new MWIsMigratedActiveCustomerDataProvider(this.mwCustomerImplementation)).getDataProvider();
    }

    public void setDp(ConfigurableFilterDataProvider<CustomerSendPINHistory, Void, String> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}
