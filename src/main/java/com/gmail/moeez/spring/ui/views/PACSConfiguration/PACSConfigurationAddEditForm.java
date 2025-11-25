package com.gmail.moeez.spring.ui.views.PACSConfiguration;

import com.gmail.moeez.spring.Backend.Models.PACSConfiguration.PACSConfiguration;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.PACSConfigurationImplementation.PACSConfigurationImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Created by Samreen Koondhar on 2025/09/29.
 */
public class PACSConfigurationAddEditForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(PACSConfigurationAddEditForm.class);
    private ConfigurableFilterDataProvider<PACSConfiguration,Void,PACSConfigurationFilter> dp;

    private Notification notification;
    private PACSConfigurationImplementation pacsConfigurationImplementation;
    private PACSConfiguration pacsConfig;

    private Binder<PACSConfiguration> binder = new Binder<>(PACSConfiguration.class);
    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    private Button save;
    private Button cancel;

    private TextField reqType = new TextField();
    private TextField origMsgType = new TextField();
    private TextField tranStatus = new TextField();
    private TextField reasonCode = new TextField();
    private TextArea reasonDesc = new TextArea();
    private ComboBox<String> isEnabled = new ComboBox<>();
    private ComboBox<String> actionRevert = new ComboBox<>();


    public PACSConfigurationAddEditForm(PACSConfiguration pacsConfig, PACSConfigurationImplementation pacsConfigurationImplementation) {
        this.pacsConfig = pacsConfig;
        this.pacsConfigurationImplementation = pacsConfigurationImplementation;
        this.hasId = this.pacsConfig.getId() != null;
        this.notification = new Notification();

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){

        reqType.setPlaceholder(getTranslation("PACSConfig.ReqType"));
        reqType.setRequiredIndicatorVisible(true);
        reqType.setWidthFull();



        origMsgType.setPlaceholder(getTranslation("PACSConfig.OrigMsgType"));
        origMsgType.setRequiredIndicatorVisible(true);
        origMsgType.setWidthFull();

        tranStatus.setPlaceholder(getTranslation("PACSConfig.TranStatus"));
        tranStatus.setRequiredIndicatorVisible(true);
        tranStatus.setWidthFull();

        reasonCode.setPlaceholder(getTranslation("PACSConfig.ReasonCode"));
        reasonCode.setRequiredIndicatorVisible(true);
        reasonCode.setWidthFull();

        reasonDesc.getStyle().set("minHeight", "120px");
        reasonDesc.setPlaceholder(getTranslation("PACSConfig.ReasonDesc"));
        reasonDesc.setWidthFull();
        reasonDesc.setRequiredIndicatorVisible(true);

        // ISENABLED (1 = Enable, 0 = Disable)
        isEnabled.setItems(Stream.of("Enable", "Disable"));
        isEnabled.setClearButtonVisible(true);
        isEnabled.setPlaceholder(getTranslation("PACSConfig.IsEnabled"));
        isEnabled.setRequiredIndicatorVisible(true);
        if (this.pacsConfig.getId() != null) {
            isEnabled.setValue(this.pacsConfig.getIsEnabled() != null && this.pacsConfig.getIsEnabled() == 1 ? "Enable" : "Disable");
        }

        // ACTIONREVERT (1 = Yes, 0 = No)
        actionRevert.setItems(Stream.of("Yes", "No"));
        actionRevert.setClearButtonVisible(true);
        actionRevert.setPlaceholder(getTranslation("PACSConfig.ActionRevert"));
        actionRevert.setRequiredIndicatorVisible(true);
        if (this.pacsConfig.getId() != null) {
            actionRevert.setValue(this.pacsConfig.getActionRevert() != null && this.pacsConfig.getActionRevert() == 1 ? "Yes" : "No");
        }

    }

    private void initiateBinder(){

        this.binder.forField(reqType)
                .withValidator(req -> req != null && !req.trim().isEmpty() ,"Kindly provide Request Type")
                .bind(PACSConfiguration::getReqType, PACSConfiguration::setReqType);

        this.binder.forField(origMsgType)
                .withValidator(orig -> orig != null && !orig.trim().isEmpty() ,"Kindly provide Original Message Type")
                .bind(PACSConfiguration::getOrigMsgType, PACSConfiguration::setOrigMsgType);

        this.binder.forField(tranStatus)
                .withValidator(status -> status != null && !status.trim().isEmpty() ,"Kindly provide Transaction Status")
                .bind(PACSConfiguration::getTranStatus, PACSConfiguration::setTranStatus);

        this.binder.forField(reasonCode)
                .withValidator(code -> code != null && !code.trim().isEmpty() ,"Kindly provide Reason Code")
                .bind(PACSConfiguration::getReasonCode, PACSConfiguration::setReasonCode);

        this.binder.forField(reasonDesc)
                .withValidator(desc -> desc != null && !desc.trim().isEmpty() ,"Kindly provide Reason Description")
                .bind(PACSConfiguration::getReasonDesc, PACSConfiguration::setReasonDesc);

        this.binder.forField(isEnabled)
                .withValidator(value -> value != null ,"Kindly select Is Enabled")
                .bind(pacsConfig -> pacsConfig.getIsEnabled() != null && pacsConfig.getIsEnabled() == 1 ? "Enable" : (pacsConfig.getIsEnabled() != null && pacsConfig.getIsEnabled() == 0 ? "Disable" : null) ,
                        (pacsConfig, value) -> {
                            if (value == null) {
                                pacsConfig.setIsEnabled(null);
                            } else {
                                pacsConfig.setIsEnabled(value.equals("Enable") ? 1 : 0);
                            }
                        });


        this.binder.forField(actionRevert)
                .withValidator(value -> value != null ,"Kindly select Action Revert")
                .bind(pacsConfig -> pacsConfig.getActionRevert() != null && pacsConfig.getActionRevert() == 1 ? "Yes" : (pacsConfig.getActionRevert() != null && pacsConfig.getActionRevert() == 0 ? "No" : null) ,
                        (pacsConfig, value) -> {
                            if (value == null) {
                                pacsConfig.setActionRevert(null);
                            } else {
                                pacsConfig.setActionRevert(value.equals("Yes") ? 1 : 0);
                            }
                        });


        this.binder.readBean(this.pacsConfig);
    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
        this.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("600px", 2,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("1024px", 4,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP));


        this.add(reqType, 1);
        this.add(origMsgType, 1);
        this.add(tranStatus, 1);
        this.add(reasonCode, 1);
        this.add(isEnabled, 1);
        this.add(actionRevert, 1);
        this.add(reasonDesc, 2);


        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        save.setDisableOnClick(true);

        save.addClickListener(e ->
        {
            try {
                Logger.info("The save button is pressed \n");
                if (this.binder.isValid()) {

                    this.binder.writeBean(this.pacsConfig);
                    excludeNewLineCharacters(reasonDesc.getValue());


                    String currentReqType = this.pacsConfig.getReqType();


                    PACSConfiguration existingConfig = pacsConfigurationImplementation.findByReqType(currentReqType);

                    boolean isDuplicate = false;

                    if (existingConfig != null) {
                        if (hasId) {
                            if (!existingConfig.getId().equals(this.pacsConfig.getId())) {
                                isDuplicate = true;
                            }
                        } else {

                            isDuplicate = true;
                        }
                    }

                    if (isDuplicate) {
                        presentUnsucessfulNotification(new Exception("Request Type '" + currentReqType + "'It already exists. Please use a unique Request Type."));
                        Logger.info("Error: Unique Request Type violation for: " + currentReqType + "\n");
                        save.setEnabled(true);
                        return;
                    }



                    if(hasId) {
                        updateObject(this.pacsConfig);
                    }else{
                        insertObject(this.pacsConfig);
                    }
                    Logger.info("Save/Update Successful with id: " + this.pacsConfig.getId() +"\n");
                    presentSuccessfulNotification("The Record has been saved successfully");

                    if (detailsDrawer != null) {
                        detailsDrawer.hide();
                    }
                    if (this.dp != null) {
                        this.dp.refreshAll();
                    }
                }

                else {
                    BinderValidationStatus<PACSConfiguration> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }

            }catch(Exception ex){
                this.binder.readBean(this.pacsConfig);
                presentUnsucessfulNotification(ex);
                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
            }

            finally {
                save.setEnabled(true);
            }

        });
        cancel.addClickListener(e -> {
            Logger.info("The resert button is pressed \n");
            this.binder.readBean(this.pacsConfig);
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);

        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.add(actions,4);

    }


    private void updateObject(PACSConfiguration pacsConfig){
        this.pacsConfigurationImplementation.save(pacsConfig);
        secLog(UserAction.EDIT,pacsConfig);
    }

    private void insertObject(PACSConfiguration pacsConfig){
        this.pacsConfigurationImplementation.save(pacsConfig);
        secLog(UserAction.CREATE,pacsConfig);
    }

    private void presentSuccessfulNotification(String message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_START);
        this.notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        this.notification.setDuration(10000);
        this.notification.setText(message);
        this.notification.setOpened(true);
    }


    private void presentUnsucessfulNotification(Exception ex){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.addThemeVariants(NotificationVariant.LUMO_ERROR);

        String errorMessage = "An unknown error occurred. Please check server logs.";

        if (ex.getCause() != null && ex.getCause().getMessage() != null) {
            errorMessage = "Database Error: " + ex.getCause().getMessage();
        }

        else if (ex.getMessage() != null) {
            errorMessage = "Processing Error: " + ex.getMessage();
        }


        this.notification.setText("Error: " + errorMessage);
        this.notification.setOpened(true);
    }


    private void excludeNewLineCharacters(String reasonDesc){
        if(reasonDesc.contains("\n")){
            this.pacsConfig.setReasonDesc(reasonDesc.replaceAll("\\n"," "));
        }
    }

    public ConfigurableFilterDataProvider<PACSConfiguration, Void,PACSConfigurationFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<PACSConfiguration, Void, PACSConfigurationFilter> dp) {
        this.dp = dp;
    }

    public DetailsDrawer getDetailsDrawer() {
        return detailsDrawer;
    }

    public void setDetailsDrawer(DetailsDrawer detailsDrawer) {
        this.detailsDrawer = detailsDrawer;
    }


    private void secLog(UserAction action, Object object){

        try {
            Object logObject = SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation");
            if (logObject instanceof SecurityLogImplementation) {
                ((SecurityLogImplementation) logObject).secLog(action, object, getClass().getSimpleName());
            } else {
                Logger.error("SecurityLogImplementation object not found in session or is of wrong type. Cannot log user action.");
            }
        } catch (Exception e) {

            Logger.error("Error during security logging: \n" + ExceptionUtils.getStackTrace(e));
        }
    }

}