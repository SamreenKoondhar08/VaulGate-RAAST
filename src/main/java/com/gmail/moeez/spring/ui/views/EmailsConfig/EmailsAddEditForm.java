package com.gmail.moeez.spring.ui.views.EmailsConfig;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.SwitchMessageFieldsDataProvider;
import com.gmail.moeez.spring.Backend.Models.Emails.EmailsConfig;
import com.gmail.moeez.spring.Backend.Models.SwitchMessageFields;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Emails.EmailsConfigImplementaion;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.charts.model.Label;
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
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by Hritik on 1/06/2023.
 */

public class EmailsAddEditForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(EmailsAddEditForm.class);
    private ConfigurableFilterDataProvider<EmailsConfig, Void, EmailsConfigFilter> dp;

    private Notification notification;
    private EmailsConfigImplementaion emailsConfigImplementaion;
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;
    private EmailsConfig emailsConfig;

    private Binder<EmailsConfig> binder = new Binder<>(EmailsConfig.class);
    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    private Button save;
    private Button cancel;

    //  Date : 29-06-2020  Raza Bhai Removal,
//    ComboBox<EnumCaptions.SmsCategoryEnum> categoryComboBox = new ComboBox();
    ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox();
    TextField subject = new TextField();
    TextField reason = new TextField();
    TextArea englishMessage = new TextArea();

    TextField frenchSubject = new TextField();
    TextArea frenchMessage = new TextArea();

    TextField destEnglishSubject = new TextField();
    TextArea destEnglishMessage = new TextArea();

    TextField destFrenchSubject = new TextField();
    TextArea destFrenchMessage = new TextArea();

    ComboBox<SwitchMessageFields> messageFieldsComboBox = new ComboBox<>();

    ComboBox<SwitchMessageFields> destinationMessageFieldsComboBox = new ComboBox<>();

    FlexBoxLayout listItemContainer = new FlexBoxLayout();
    FlexBoxLayout destinationlistItemContainer = new FlexBoxLayout();

    public EmailsAddEditForm(EmailsConfig emailsConfig, EmailsConfigImplementaion emailsConfigImplementaion,
                             SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.emailsConfig = emailsConfig;
        this.emailsConfigImplementaion = emailsConfigImplementaion;
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
        this.hasId = this.emailsConfig.getId() != null ? true : false;
        this.notification = new Notification();

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields(){
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("EmailsConfig.CustomerType"));

//        categoryComboBox.setItems(EnumCaptions.SmsCategoryEnum.listOfValues());
//        categoryComboBox.setItemLabelGenerator(smsCategoryEnum -> getTranslation(smsCategoryEnum.getName()));
//        categoryComboBox.setClearButtonVisible(true);
//        categoryComboBox.setPlaceholder(getTranslation("EmailsConfig.Category"));

        englishMessage.getStyle().set("minHeight", "120px");
        englishMessage.setRequired(true);
        englishMessage.setWidthFull();

        frenchMessage.getStyle().set("minHeight", "120px");
        frenchMessage.setRequired(true);
        frenchMessage.setWidthFull();

        destEnglishMessage.getStyle().set("minHeight", "120px");
        destEnglishMessage.setRequired(true);
        destEnglishMessage.setWidthFull();


        destFrenchMessage.getStyle().set("minHeight", "120px");
        destFrenchMessage.setRequired(true);
        destFrenchMessage.setWidthFull();

        this.messageFieldsComboBox.setDataProvider(getSwitchMessageFieldsDataProvider());
        this.messageFieldsComboBox.setItemLabelGenerator(messageFields -> messageFields.getFieldName().toString());
        this.messageFieldsComboBox.setClearButtonVisible(true);
        this.messageFieldsComboBox.setPlaceholder(getTranslation("EmailsConfig.Fields"));
        this.messageFieldsComboBox.addValueChangeListener(event -> {
            if(event.getValue() != null) {
                EmailsAddEditForm.FieldCodeListItem listItem = new EmailsAddEditForm.FieldCodeListItem("");
                listItem.setSwitchMessageFields(event.getValue());
                listItem.setPrimaryText(listItem.getSwitchMessageFields().getFieldName());
                listItem.addClickListener(e -> {
                    listItemContainer.remove(e.getSource());
                });
                listItemContainer.add(listItem);
            }
        });

        listItemContainer.setFlexDirection(FlexDirection.ROW);
        listItemContainer.setFlexWrap(FlexWrap.WRAP);
        if(this.emailsConfig.getId() != null){
            String[] fields = null;
            if(this.emailsConfig.getFields() != null && !this.emailsConfig.getFields().equals("")) {
                fields = this.emailsConfig.getFields().split(",");
                for (int initializer = 0; initializer < fields.length; initializer++) {
                    EmailsAddEditForm.FieldCodeListItem listItem = new EmailsAddEditForm.FieldCodeListItem("");
                    listItem.setSwitchMessageFields(this.findMessageFieldsByfieldCode(fields[initializer]));
                    listItem.setPrimaryText(listItem.getSwitchMessageFields() != null ? listItem.getSwitchMessageFields().getFieldName() : "");
                    listItem.addClickListener(e -> {
                        listItemContainer.remove(e.getSource());
                    });
                    listItemContainer.add(listItem);
                }
            }
        }

        //destination fields

        this.destinationMessageFieldsComboBox.setDataProvider(getSwitchMessageFieldsDataProvider());
        this.destinationMessageFieldsComboBox.setItemLabelGenerator(messageFields -> messageFields.getFieldName().toString());
        this.destinationMessageFieldsComboBox.setClearButtonVisible(true);
        this.destinationMessageFieldsComboBox.setPlaceholder(getTranslation("EmailsConfig.DestinationFields"));
        this.destinationMessageFieldsComboBox.addValueChangeListener(event -> {
            if(event.getValue() != null) {
                EmailsAddEditForm.FieldCodeListItem listItem = new EmailsAddEditForm.FieldCodeListItem("");
                listItem.setSwitchMessageFields(event.getValue());
                listItem.setPrimaryText(listItem.getSwitchMessageFields().getFieldName());
                listItem.addClickListener(e -> {
                    destinationlistItemContainer.remove(e.getSource());
                });
                destinationlistItemContainer.add(listItem);
            }
        });

        destinationlistItemContainer.setFlexDirection(FlexDirection.ROW);
        destinationlistItemContainer.setFlexWrap(FlexWrap.WRAP);
        if(this.emailsConfig.getId() != null){
            String[] fields = null;
            if(this.emailsConfig.getDestFields() != null && !this.emailsConfig.getDestFields().equals("")) {
                fields = this.emailsConfig.getDestFields().split(",");
                for (int initializer = 0; initializer < fields.length; initializer++) {
                    EmailsAddEditForm.FieldCodeListItem listItem = new EmailsAddEditForm.FieldCodeListItem("");
                    listItem.setSwitchMessageFields(this.findMessageFieldsByfieldCode(fields[initializer]));
                    listItem.setPrimaryText(listItem.getSwitchMessageFields() != null ? listItem.getSwitchMessageFields().getFieldName() : "");
                    listItem.addClickListener(e -> {
                        destinationlistItemContainer.remove(e.getSource());
                    });
                    destinationlistItemContainer.add(listItem);
                }
            }
        }

    }

    private void initiateBinder(){

        this.binder.forField(subject)
                .withValidator(subject -> subject != null && !subject.equals("") ,"Kindly provide subject ")
                .bind(EmailsConfig::getEngSubject, EmailsConfig::setEngSubject);

        this.binder.forField(englishMessage)
                .withValidator(message -> message != null ,"Kindly provide message body")
                .bind(EmailsConfig::getEngMessage, EmailsConfig::setEngMessage);

        this.binder.forField(frenchSubject)
                .bind(EmailsConfig::getFraSubject, EmailsConfig::setFraSubject);

        this.binder.forField(frenchMessage)
                .bind(EmailsConfig::getFraMessage, EmailsConfig::setFraMessage);

        this.binder.forField(destEnglishSubject)
                .bind(EmailsConfig::getDestEngSubject, EmailsConfig::setDestEngSubject);

        this.binder.forField(destEnglishMessage)
                .bind(EmailsConfig::getDestEngMessage, EmailsConfig::setDestEngMessage);

        this.binder.forField(destFrenchSubject)
                .bind(EmailsConfig::getDestFraSubject, EmailsConfig::setDestFraSubject);

        this.binder.forField(destFrenchMessage)
                .bind(EmailsConfig::getDestFraMessage, EmailsConfig::setDestFraMessage);

        this.binder.forField(reason)
                .withValidator(reason -> reason != null && !reason.equals("") ,"Kindly provide reason ")
                .bind(EmailsConfig::getReason, EmailsConfig::setReason);


        this.binder.forField(customerTypeEnumComboBox)
                .withValidator(customerTypeEnumComboBox -> customerTypeEnumComboBox != null && customerTypeEnumComboBox.getKey() != null && !customerTypeEnumComboBox.getKey().equals("")  ,"Kindly provide customer type ")
                .bind(customerEnum -> EnumCaptions.CustomerTypeEnum.valueOfKey(customerEnum.getCustomerType())
                        ,(customer,customerType) -> customer.setCustomerType(customerType != null ? customerType.getKey() : ""));

//        this.binder.forField(categoryComboBox)
//                .withValidator(categoryComboBox -> categoryComboBox != null && categoryComboBox.getKey() != null && !categoryComboBox.getKey().equals("")  ,"Kindly provide category ")
//                .bind(categoryEnum -> EnumCaptions.SmsCategoryEnum.valueOfKey(categoryEnum.getCategory())
//                        ,(entity,categoryEnum) -> entity.setCategory(categoryEnum != null ? categoryEnum.getKey() : ""));

        this.binder.readBean(this.emailsConfig);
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

//        this.addFormItem(categoryComboBox, getTranslation("EmailsConfig.Category"));
        this.addFormItem(customerTypeEnumComboBox, getTranslation("EmailsConfig.CustomerType"));
        this.addFormItem(subject, getTranslation("EmailsConfig.EnglishSubject"));
        this.addFormItem(englishMessage, getTranslation("EmailsConfig.EnglishMessage"));
        this.addFormItem(frenchSubject, getTranslation("EmailsConfig.FrenchSubject"));
        this.addFormItem(frenchMessage, getTranslation("EmailsConfig.FrenchMessage"));
        this.addFormItem(messageFieldsComboBox, getTranslation("EmailsConfig.Fields"));
        this.addFormItem(listItemContainer,"Selected Items (Click Item to remove)");

        this.addFormItem(reason, getTranslation("EmailsConfig.Reason"));

        this.addFormItem(destEnglishSubject, getTranslation("EmailsConfig.DestEnglishSubject"));
        this.addFormItem(destEnglishMessage, getTranslation("EmailsConfig.DestEnglishMessage"));
        this.addFormItem(destFrenchSubject, getTranslation("EmailsConfig.DestFrenchSubject"));
        this.addFormItem(destFrenchMessage, getTranslation("EmailsConfig.DestFrenchMessage"));
        this.addFormItem(destinationMessageFieldsComboBox, getTranslation("EmailsConfig.DestinationFields"));
        this.addFormItem(destinationlistItemContainer,"Selected Items (Click Item to remove)");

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
                    this.emailsConfig.setFields(makeFieldFromFieldsCode(listItemContainer));
                    this.emailsConfig.setDestFields(makeFieldFromFieldsCode(destinationlistItemContainer));
                    this.binder.writeBean(this.emailsConfig);
                    excludeNewLineCharacters(englishMessage.getValue(),frenchMessage.getValue(),destEnglishMessage.getValue(),destFrenchMessage.getValue());
                    if(hasId) {
                        updateObject(this.emailsConfig);
                    }else{
                        insertObject(this.emailsConfig);
                    }

                    Logger.info("Save/Update Successful with id: " + this.emailsConfig.getId() + "\n");
                    presentSuccessfulNotification("The Record has been saved successfully");
                    detailsDrawer.hide();
//                    this.detailsDrawer.setVisible(false);
                    this.dp.refreshAll();
                }
                else {
                    BinderValidationStatus<EmailsConfig> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
//
            }catch(Exception ex){
                this.binder.readBean(this.emailsConfig);
                presentUnsucessfulNotification(ex);
                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
//                ex.printStackTrace();
            }

            finally {
                save.setEnabled(true);

            }


        });
        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");
            this.binder.readBean(this.emailsConfig);
            destinationMessageFieldsComboBox.clear();
            messageFieldsComboBox.clear();
        });

//        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);

        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.add(actions,1);

//        HorizontalLayout actions = new HorizontalLayout();
//        actions.add(save, cancel);
//        this.addFormItem(actions,"");
    }




    private DataProvider getSwitchMessageFieldsDataProvider() {
        return (new SwitchMessageFieldsDataProvider(this.switchMessageFieldsImplementation)).getDataProvider();
    }

    private SwitchMessageFields findMessageFieldsByfieldCode(String fieldCode){
        return this.switchMessageFieldsImplementation.findByFieldCode(fieldCode);
    }

    private class FieldCodeListItem extends ListItem {
        private Label primary;
        SwitchMessageFields switchMessageFields;

        public FieldCodeListItem(String primary) {
            super(primary, "");

        }

        public SwitchMessageFields getSwitchMessageFields() {
            return switchMessageFields;
        }

        public void setSwitchMessageFields(SwitchMessageFields switchMessageFields) {
            this.switchMessageFields = switchMessageFields;
        }
    }

    private String makeFieldFromFieldsCode(FlexBoxLayout listItemContainer){
        StringBuilder fieldCodeString = new StringBuilder();
        try {
            for (int initializer = 0; initializer < listItemContainer.getComponentCount(); initializer++) {
                if (listItemContainer.getComponentAt(initializer) != null && ((FieldCodeListItem) listItemContainer.getComponentAt(initializer)) != null) {
                    fieldCodeString.append(((FieldCodeListItem) listItemContainer.getComponentAt(initializer)).getSwitchMessageFields().getField()).append(",");
                }
            }
            return fieldCodeString.toString();
        }catch(Exception e){
            this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(e));
            return fieldCodeString.toString();
        }
    }

    private void excludeNewLineCharacters(String englishMessage,String frenchMessage, String destinationEnglishMessage,String destinationFrenchMessage){
        if(englishMessage.contains("\n")){
            this.emailsConfig.setEngMessage(englishMessage.replaceAll("\\n"," "));
        }
        if(frenchMessage.contains("\n")){
            this.emailsConfig.setFraMessage(frenchMessage.replaceAll("\\n"," "));
        }
        if(destinationEnglishMessage.contains("\n")){
            this.emailsConfig.setDestEngMessage(destinationEnglishMessage.replaceAll("\\n"," "));
        }
        if(destinationFrenchMessage.contains("\n")){
            this.emailsConfig.setDestFraMessage(destinationFrenchMessage.replaceAll("\\n"," "));
        }
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void presentSuccessfulNotification(String message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_START);
        this.notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        this.notification.setDuration(10000);
        this.notification.setText(message);
        this.notification.setOpened(true);
    }

    private void presentUnsucessfulNotification(Exception message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        this.notification.setDuration(10000);
        this.notification.setText("Error: " + message.getCause().getMessage());
        this.notification.setOpened(true);
    }

    private void updateObject(EmailsConfig emailsConfig){
        this.emailsConfigImplementaion.save(emailsConfig);
        secLog(UserAction.EDIT,emailsConfig);
    }

    private void insertObject(EmailsConfig emailsConfig){
        this.emailsConfigImplementaion.save(emailsConfig);
        secLog(UserAction.CREATE,emailsConfig);
    }

    public ConfigurableFilterDataProvider<EmailsConfig, Void, EmailsConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<EmailsConfig, Void, EmailsConfigFilter> dp) {
        this.dp = dp;
    }

    public DetailsDrawer getDetailsDrawer() {
        return detailsDrawer;
    }

    public void setDetailsDrawer(DetailsDrawer detailsDrawer) {
        this.detailsDrawer = detailsDrawer;
    }
}
