package com.gmail.moeez.spring.ui.views.SMSConfiguration;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.SwitchMessageFieldsDataProvider;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.Models.SwitchMessageFields;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsConfigImplementation;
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
 * Created by Dawood on 4/2/2020.
 */
public class SMSConfigAddEditForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(SMSConfigAddEditForm.class);
    private ConfigurableFilterDataProvider<SMSConfig,Void,SMSConfigFilter> dp;

    private Notification notification;
    private SmsConfigImplementation smsConfigImplementation;
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;
    private SMSConfig smsConfig;

    private Binder<SMSConfig> binder = new Binder<>(SMSConfig.class);
    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    private Button save;
    private Button cancel;

//  Date : 29-06-2020  Raza Bhai Removal,
//    ComboBox<EnumCaptions.SmsCategoryEnum> categoryComboBox = new ComboBox();
    ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox();
    TextField reason = new TextField();
    TextArea message = new TextArea();
//    TextArea FrenchMessage = new TextArea();
    TextArea DestinationEnglishMessage = new TextArea();
//    TextArea DestinationFrenchMessage = new TextArea();

    ComboBox<SwitchMessageFields> messageFieldsComboBox = new ComboBox<>();
    ComboBox<SwitchMessageFields> DestinationMessageFieldsComboBox = new ComboBox<>();

    FlexBoxLayout listItemContainer = new FlexBoxLayout();
    FlexBoxLayout destinationlistItemContainer = new FlexBoxLayout();

    public SMSConfigAddEditForm(SMSConfig smsConfig, SmsConfigImplementation smsConfigImplementation, SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.smsConfig = smsConfig;
        this.smsConfigImplementation = smsConfigImplementation;
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
        this.hasId = this.smsConfig.getId() != null ? true : false;
        this.notification = new Notification();

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("SmsConfig.CustomerType"));

//        categoryComboBox.setItems(EnumCaptions.SmsCategoryEnum.listOfValues());
//        categoryComboBox.setItemLabelGenerator(smsCategoryEnum -> getTranslation(smsCategoryEnum.getName()));
//        categoryComboBox.setClearButtonVisible(true);
//        categoryComboBox.setPlaceholder(getTranslation("SmsConfig.Category"));

        message.getStyle().set("minHeight", "120px");
        message.setRequired(true);
        message.setWidthFull();

//        FrenchMessage.getStyle().set("minHeight", "120px");
//        FrenchMessage.setRequired(true);
//        FrenchMessage.setWidthFull();

        DestinationEnglishMessage.getStyle().set("minHeight", "120px");
        DestinationEnglishMessage.setRequired(true);
        DestinationEnglishMessage.setWidthFull();

//        DestinationFrenchMessage.getStyle().set("minHeight", "120px");
//        DestinationFrenchMessage.setRequired(true);
//        DestinationFrenchMessage.setWidthFull();

        this.messageFieldsComboBox.setDataProvider(getSwitchMessageFieldsDataProvider());
        this.messageFieldsComboBox.setItemLabelGenerator(messageFields -> messageFields.getFieldName().toString());
        this.messageFieldsComboBox.setClearButtonVisible(true);
        this.messageFieldsComboBox.setPlaceholder(getTranslation("SmsConfig.Fields"));
        this.messageFieldsComboBox.addValueChangeListener(event -> {
            if(event.getValue() != null) {
                TCodeListItem listItem = new TCodeListItem("");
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
        if(this.smsConfig.getId() != null){
            String[] fields = null;
            if(this.smsConfig.getFields() != null && !this.smsConfig.getFields().equals("")) {
                fields = this.smsConfig.getFields().split(",");
                for (int initializer = 0; initializer < fields.length; initializer++) {
                    TCodeListItem listItem = new TCodeListItem("");
                    listItem.setSwitchMessageFields(this.findMessageFieldsByfieldCode(fields[initializer]));
                    listItem.setPrimaryText(listItem.getSwitchMessageFields() != null ? listItem.getSwitchMessageFields().getFieldName() : "");
                    listItem.addClickListener(e -> {
                        listItemContainer.remove(e.getSource());
                    });
                    listItemContainer.add(listItem);
                }
            }
        }

        this.DestinationMessageFieldsComboBox.setDataProvider(getSwitchMessageFieldsDataProvider());
        this.DestinationMessageFieldsComboBox.setItemLabelGenerator(messageFields -> messageFields.getFieldName().toString());
        this.DestinationMessageFieldsComboBox.setClearButtonVisible(true);
        this.DestinationMessageFieldsComboBox.setPlaceholder(getTranslation("SmsConfig.DestinationFields"));
        this.DestinationMessageFieldsComboBox.addValueChangeListener(event -> {
            if(event.getValue() != null) {
                TCodeListItem listItem = new TCodeListItem("");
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
        if(this.smsConfig.getId() != null){
            String[] fields = null;
            if(this.smsConfig.getDestFields() != null && !this.smsConfig.getDestFields().equals("")) {
                fields = this.smsConfig.getDestFields().split(",");
                for (int initializer = 0; initializer < fields.length; initializer++) {
                    TCodeListItem listItem = new TCodeListItem("");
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

        this.binder.forField(reason)
                .withValidator(reason -> reason != null && !reason.equals("") ,"Kindly provide reason ")
                .bind(SMSConfig::getReason, SMSConfig::setReason);

        this.binder.forField(message)
                .withValidator(message -> message != null ,"Kindly provide message ")
                .bind(SMSConfig::getEngMessage, SMSConfig::setEngMessage);

//        this.binder.forField(FrenchMessage)
//                .withValidator(message -> message != null ,"Kindly provide message ")
//                .bind(SMSConfig::getFraMessage, SMSConfig::setFraMessage);

        this.binder.forField(DestinationEnglishMessage)
                .withValidator(message -> message != null ,"Kindly provide message ")
                .bind(SMSConfig::getDestEngMesage, SMSConfig::setDestEngMesage);

//        this.binder.forField(DestinationFrenchMessage)
//                .withValidator(message -> message != null ,"Kindly provide message ")
//                .bind(SMSConfig::getDestFraMessage, SMSConfig::setDestFraMessage);


        this.binder.forField(customerTypeEnumComboBox)
                .withValidator(customerTypeEnumComboBox -> customerTypeEnumComboBox != null && customerTypeEnumComboBox.getKey() != null && !customerTypeEnumComboBox.getKey().equals("")  ,"Kindly provide customer type ")
                .bind(customerEnum -> EnumCaptions.CustomerTypeEnum.valueOfKey(customerEnum.getCustomerType())
                        ,(customer,customerType) -> customer.setCustomerType(customerType != null ? customerType.getKey() : ""));

//        this.binder.forField(categoryComboBox)
//                .withValidator(categoryComboBox -> categoryComboBox != null && categoryComboBox.getKey() != null && !categoryComboBox.getKey().equals("")  ,"Kindly provide category ")
//                .bind(categoryEnum -> EnumCaptions.SmsCategoryEnum.valueOfKey(categoryEnum.getCategory())
//                        ,(entity,categoryEnum) -> entity.setCategory(categoryEnum != null ? categoryEnum.getKey() : ""));

        this.binder.readBean(this.smsConfig);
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

//        this.addFormItem(categoryComboBox, getTranslation("SmsConfig.Category"));
        this.addFormItem(customerTypeEnumComboBox, getTranslation("SmsConfig.CustomerType"));
        this.addFormItem(reason, getTranslation("SmsConfig.Reason"));
        this.addFormItem(message, getTranslation("SmsConfig.EnglishMessage"));
//        this.addFormItem(FrenchMessage, getTranslation("SmsConfig.FrenchMessage"));
        this.addFormItem(messageFieldsComboBox, getTranslation("SmsConfig.Fields"));
        this.addFormItem(listItemContainer,"Selected Items (Click Item to remove)");

        this.addFormItem(DestinationEnglishMessage, getTranslation("SmsConfig.DestinationEnglishMessage"));
//        this.addFormItem(DestinationFrenchMessage, getTranslation("SmsConfig.DestinationFrenchMessage"));
        this.addFormItem(DestinationMessageFieldsComboBox, getTranslation("SmsConfig.DestinationFields"));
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
                    this.smsConfig.setFields(makeFieldFromFieldsCode(listItemContainer));
                    this.smsConfig.setDestFields(makeFieldFromFieldsCode(destinationlistItemContainer));
                    this.binder.writeBean(this.smsConfig);
//                    excludeNewLineCharacters(message.getValue(),FrenchMessage.getValue(),DestinationEnglishMessage.getValue(),DestinationFrenchMessage.getValue());
                    if(hasId) {
                        updateObject(this.smsConfig);
                    }else{
                        insertObject(this.smsConfig);
                    }
                    Logger.info("Save/Update Successful with id: " + this.smsConfig.getId() +"\n");
                    presentSuccessfulNotification("The Record has been saved successfully");
                    detailsDrawer.hide();
//                    this.detailsDrawer.setVisible(false);
                    this.dp.refreshAll();
                }
                else {
                    BinderValidationStatus<SMSConfig> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
//
            }catch(Exception ex){
                this.binder.readBean(this.smsConfig);
                presentUnsucessfulNotification(ex);
                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
//                ex.printStackTrace();
            }

            finally {
                save.setEnabled(true);

            }

        });
        cancel.addClickListener(e -> {
            Logger.info("The resert button is pressed \n");
            this.binder.readBean(this.smsConfig);
            messageFieldsComboBox.clear();
            DestinationMessageFieldsComboBox.clear();
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);

        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.add(actions,1);

//        HorizontalLayout actions = new HorizontalLayout();
//        actions.add(save, cancel);
//        this.addFormItem(actions,"");
    }

    private String makeFieldFromFieldsCode(FlexBoxLayout listItemContainer){
        StringBuilder fieldCodeString = new StringBuilder();
        try {
            for (int initializer = 0; initializer < listItemContainer.getComponentCount(); initializer++) {
                if (listItemContainer.getComponentAt(initializer) != null && ((TCodeListItem) listItemContainer.getComponentAt(initializer)) != null) {
                    fieldCodeString.append(((TCodeListItem) listItemContainer.getComponentAt(initializer)).getSwitchMessageFields().getField()).append(",");
                }
            }
            return fieldCodeString.toString();
        }catch(Exception e){
            this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(e));
            return fieldCodeString.toString();
        }
    }

    private void updateObject(SMSConfig smsConfig){
        this.smsConfigImplementation.save(smsConfig);
        secLog(UserAction.EDIT,smsConfig);
    }

    private void insertObject(SMSConfig smsConfig){
        this.smsConfigImplementation.save(smsConfig);
        secLog(UserAction.CREATE,smsConfig);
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


    private DataProvider getSwitchMessageFieldsDataProvider() {
        return (new SwitchMessageFieldsDataProvider(this.switchMessageFieldsImplementation)).getDataProvider();
    }

    private SwitchMessageFields findMessageFieldsByfieldCode(String fieldCode){
        return this.switchMessageFieldsImplementation.findByFieldCode(fieldCode);
    }

    private class TCodeListItem extends ListItem {
        private Label primary;
        SwitchMessageFields switchMessageFields;

        public TCodeListItem(String primary) {
            super(primary, "");

        }


        public SwitchMessageFields getSwitchMessageFields() {
            return switchMessageFields;
        }

        public void setSwitchMessageFields(SwitchMessageFields switchMessageFields) {
            this.switchMessageFields = switchMessageFields;
        }
    }

//    private void excludeNewLineCharacters(String englishMessage,String frenchMessage, String destinationEnglishMessage,String destinationFrenchMessage){
//        if(englishMessage.contains("\n")){
//            this.smsConfig.setEngMessage(englishMessage.replaceAll("\\n"," "));
//        }
//        if(frenchMessage.contains("\n")){
//            this.smsConfig.setFraMessage(frenchMessage.replaceAll("\\n"," "));
//        }
//        if(destinationEnglishMessage.contains("\n")){
//            this.smsConfig.setDestEngMesage(destinationEnglishMessage.replaceAll("\\n"," "));
//        }
//        if(destinationFrenchMessage.contains("\n")){
//            this.smsConfig.setDestFraMessage(destinationFrenchMessage.replaceAll("\\n"," "));
//        }
//    }

    public ConfigurableFilterDataProvider<SMSConfig, Void,SMSConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<SMSConfig, Void, SMSConfigFilter> dp) {
        this.dp = dp;
    }

    public DetailsDrawer getDetailsDrawer() {
        return detailsDrawer;
    }

    public void setDetailsDrawer(DetailsDrawer detailsDrawer) {
        this.detailsDrawer = detailsDrawer;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}

