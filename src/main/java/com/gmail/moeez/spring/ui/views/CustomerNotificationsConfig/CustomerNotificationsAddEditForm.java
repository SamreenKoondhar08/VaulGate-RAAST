package com.gmail.moeez.spring.ui.views.CustomerNotificationsConfig;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.SwitchMessageFieldsDataProvider;
import com.gmail.moeez.spring.Backend.Models.ForexRates.ForexRates;
import com.gmail.moeez.spring.Backend.Models.Notifications.CustomerNotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.Models.SwitchMessageFields;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.CustomerNotificationsConfigImplementation;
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
public class CustomerNotificationsAddEditForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(CustomerNotificationsAddEditForm.class);
    private ConfigurableFilterDataProvider<CustomerNotificationsConfig,Void,CustomerNotificationsConfigFilter> dp;

    private Notification notification;
    private CustomerNotificationsConfigImplementation customerNotificationsConfigImplementation;
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;
    private CustomerNotificationsConfig customerNotificationsConfig;

    private Binder<CustomerNotificationsConfig> binder = new Binder<>(CustomerNotificationsConfig.class);
    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    private Button save;
    private Button cancel;

//  Date : 29-06-2020  Raza Bhai Removal,
//    ComboBox<EnumCaptions.SmsCategoryEnum> categoryComboBox = new ComboBox();
    ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox();
    TextField title = new TextField();
    TextField reason = new TextField();
    TextArea englishMessage = new TextArea();

    TextField frenchtitle = new TextField();
    TextArea frenchMessage = new TextArea();

    TextField destEnglishTitle = new TextField();
    TextArea destEnglishMessage = new TextArea();

    TextField destFrenchTitle = new TextField();
    TextArea destFrenchMessage = new TextArea();

    ComboBox<SwitchMessageFields> messageFieldsComboBox = new ComboBox<>();

    ComboBox<SwitchMessageFields> destinationMessageFieldsComboBox = new ComboBox<>();

    FlexBoxLayout listItemContainer = new FlexBoxLayout();
    FlexBoxLayout destinationlistItemContainer = new FlexBoxLayout();



    public CustomerNotificationsAddEditForm(CustomerNotificationsConfig customerNotificationsConfig, CustomerNotificationsConfigImplementation customerNotificationsConfigImplementation,
                                            SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.customerNotificationsConfig = customerNotificationsConfig;
        this.customerNotificationsConfigImplementation = customerNotificationsConfigImplementation;
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
        this.hasId = this.customerNotificationsConfig.getId() != null ? true : false;
        this.notification = new Notification();

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("CustomerNotificationsConfig.CustomerType"));

//        categoryComboBox.setItems(EnumCaptions.SmsCategoryEnum.listOfValues());
//        categoryComboBox.setItemLabelGenerator(smsCategoryEnum -> getTranslation(smsCategoryEnum.getName()));
//        categoryComboBox.setClearButtonVisible(true);
//        categoryComboBox.setPlaceholder(getTranslation("CustomerNotificationsConfig.Category"));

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
        this.messageFieldsComboBox.setPlaceholder(getTranslation("CustomerNotificationsConfig.Fields"));
        this.messageFieldsComboBox.addValueChangeListener(event -> {
            if(event.getValue() != null) {
                FieldCodeListItem listItem = new FieldCodeListItem("");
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
        if(this.customerNotificationsConfig.getId() != null){
            String[] fields = null;
            if(this.customerNotificationsConfig.getFields() != null && !this.customerNotificationsConfig.getFields().equals("")) {
                fields = this.customerNotificationsConfig.getFields().split(",");
                for (int initializer = 0; initializer < fields.length; initializer++) {
                    FieldCodeListItem listItem = new FieldCodeListItem("");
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
        this.destinationMessageFieldsComboBox.setPlaceholder(getTranslation("CustomerNotificationsConfig.DestinationFields"));
        this.destinationMessageFieldsComboBox.addValueChangeListener(event -> {
            if(event.getValue() != null) {
                FieldCodeListItem listItem = new FieldCodeListItem("");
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
        if(this.customerNotificationsConfig.getId() != null){
            String[] fields = null;
            if(this.customerNotificationsConfig.getDestFields() != null && !this.customerNotificationsConfig.getDestFields().equals("")) {
                fields = this.customerNotificationsConfig.getDestFields().split(",");
                for (int initializer = 0; initializer < fields.length; initializer++) {
                    FieldCodeListItem listItem = new FieldCodeListItem("");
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

        this.binder.forField(title)
                .withValidator(title -> title != null && !title.equals("") ,"Kindly provide title ")
                .bind(CustomerNotificationsConfig::getEngTitle, CustomerNotificationsConfig::setEngTitle);

        this.binder.forField(englishMessage)
                .withValidator(message -> message != null ,"Kindly provide message body")
                .bind(CustomerNotificationsConfig::getEngBody, CustomerNotificationsConfig::setEngBody);

        this.binder.forField(frenchtitle)
                .bind(CustomerNotificationsConfig::getFraTitle, CustomerNotificationsConfig::setFraTitle);

        this.binder.forField(frenchMessage)
                .bind(CustomerNotificationsConfig::getFraBody, CustomerNotificationsConfig::setFraBody);

        this.binder.forField(destEnglishTitle)
                .bind(CustomerNotificationsConfig::getDestEngTitle, CustomerNotificationsConfig::setDestEngTitle);

        this.binder.forField(destEnglishMessage)
                .bind(CustomerNotificationsConfig::getDestEngBody, CustomerNotificationsConfig::setDestEngBody);

        this.binder.forField(destFrenchTitle)
                .bind(CustomerNotificationsConfig::getDestFraTitle, CustomerNotificationsConfig::setDestFraTitle);

        this.binder.forField(destFrenchMessage)
                .bind(CustomerNotificationsConfig::getDestFraBody, CustomerNotificationsConfig::setDestFraBody);

        this.binder.forField(reason)
                .withValidator(reason -> reason != null && !reason.equals("") ,"Kindly provide reason ")
                .bind(CustomerNotificationsConfig::getReason, CustomerNotificationsConfig::setReason);


        this.binder.forField(customerTypeEnumComboBox)
                .withValidator(customerTypeEnumComboBox -> customerTypeEnumComboBox != null && customerTypeEnumComboBox.getKey() != null && !customerTypeEnumComboBox.getKey().equals("")  ,"Kindly provide customer type ")
                .bind(customerEnum -> EnumCaptions.CustomerTypeEnum.valueOfKey(customerEnum.getCustomerType())
                        ,(customer,customerType) -> customer.setCustomerType(customerType != null ? customerType.getKey() : ""));

//        this.binder.forField(categoryComboBox)
//                .withValidator(categoryComboBox -> categoryComboBox != null && categoryComboBox.getKey() != null && !categoryComboBox.getKey().equals("")  ,"Kindly provide category ")
//                .bind(categoryEnum -> EnumCaptions.SmsCategoryEnum.valueOfKey(categoryEnum.getCategory())
//                        ,(entity,categoryEnum) -> entity.setCategory(categoryEnum != null ? categoryEnum.getKey() : ""));

        this.binder.readBean(this.customerNotificationsConfig);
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

//        this.addFormItem(categoryComboBox, getTranslation("CustomerNotificationsConfig.Category"));
        this.addFormItem(customerTypeEnumComboBox, getTranslation("CustomerNotificationsConfig.CustomerType"));
        this.addFormItem(title, getTranslation("CustomerNotificationsConfig.EnglishTitle"));
        this.addFormItem(englishMessage, getTranslation("CustomerNotificationsConfig.EnglishMessage"));
        this.addFormItem(frenchtitle, getTranslation("CustomerNotificationsConfig.FrenchTitle"));
        this.addFormItem(frenchMessage, getTranslation("CustomerNotificationsConfig.FrenchMessage"));
        this.addFormItem(messageFieldsComboBox, getTranslation("CustomerNotificationsConfig.Fields"));
        this.addFormItem(listItemContainer,"Selected Items (Click Item to remove)");

        this.addFormItem(reason, getTranslation("CustomerNotificationsConfig.Reason"));

        this.addFormItem(destEnglishTitle, getTranslation("CustomerNotificationsConfig.DestEnglishTitle"));
        this.addFormItem(destEnglishMessage, getTranslation("CustomerNotificationsConfig.DestEnglishMessage"));
        this.addFormItem(destFrenchTitle, getTranslation("CustomerNotificationsConfig.DestFrenchTitle"));
        this.addFormItem(destFrenchMessage, getTranslation("CustomerNotificationsConfig.DestFrenchMessage"));
        this.addFormItem(destinationMessageFieldsComboBox, getTranslation("CustomerNotificationsConfig.DestinationFields"));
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
                    this.customerNotificationsConfig.setFields(makeFieldFromFieldsCode(listItemContainer));
                    this.customerNotificationsConfig.setDestFields(makeFieldFromFieldsCode(destinationlistItemContainer));
                    this.binder.writeBean(this.customerNotificationsConfig);
                      excludeNewLineCharacters(englishMessage.getValue(),frenchMessage.getValue(),destEnglishMessage.getValue(),destFrenchMessage.getValue());
                    if(hasId) {
                        updateObject(this.customerNotificationsConfig);
                    }else{
                        insertObject(this.customerNotificationsConfig);
                    }

                    Logger.info("Save/Update Successful with id: " + this.customerNotificationsConfig.getId() + "\n");
                    presentSuccessfulNotification("The Record has been saved successfully");
                    detailsDrawer.hide();
//                    this.detailsDrawer.setVisible(false);
                    this.dp.refreshAll();
                }
                else {
                    BinderValidationStatus<CustomerNotificationsConfig> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
//
            }catch(Exception ex){
                this.binder.readBean(this.customerNotificationsConfig);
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
            this.binder.readBean(this.customerNotificationsConfig);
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

//    private String makeFieldFromFieldsCode(FlexBoxLayout listItemContainer){
//        StringBuilder fieldCodeString = new StringBuilder();
//        for(int initializer = 0 ; initializer < listItemContainer.getComponentCount() ; initializer++){
//                fieldCodeString.append(((FieldCodeListItem) listItemContainer.getComponentAt(initializer)).getSwitchMessageFields().getField()).append(",");
//        }
//        return fieldCodeString.toString();
//    }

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


//    private String makeDestinationFieldFromFieldsCode(FlexBoxLayout listItemContainer){
//        StringBuilder fieldCodeString = new StringBuilder();
//        for(int initializer = 0 ; initializer < listItemContainer.getComponentCount() ; initializer++){
//            fieldCodeString.append(((DestinationCodeListItem) listItemContainer.getComponentAt(initializer)).getSwitchMessageFields().getField()).append(",");
//        }
//        return fieldCodeString.toString();
//    }


    private void updateObject(CustomerNotificationsConfig customerNotificationsConfig){
        this.customerNotificationsConfigImplementation.save(customerNotificationsConfig);
        secLog(UserAction.EDIT,customerNotificationsConfig);
    }

    private void insertObject(CustomerNotificationsConfig customerNotificationsConfig){
        this.customerNotificationsConfigImplementation.save(customerNotificationsConfig);
        secLog(UserAction.CREATE,customerNotificationsConfig);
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

    private void excludeNewLineCharacters(String englishMessage,String frenchMessage, String destinationEnglishMessage,String destinationFrenchMessage){
        if(englishMessage.contains("\n")){
            this.customerNotificationsConfig.setEngBody(englishMessage.replaceAll("\\n"," "));
        }
        if(frenchMessage.contains("\n")){
            this.customerNotificationsConfig.setFraBody(frenchMessage.replaceAll("\\n"," "));
        }
        if(destinationEnglishMessage.contains("\n")){
            this.customerNotificationsConfig.setDestEngBody(destinationEnglishMessage.replaceAll("\\n"," "));
        }
        if(destinationFrenchMessage.contains("\n")){
            this.customerNotificationsConfig.setDestFraBody(destinationFrenchMessage.replaceAll("\\n"," "));
        }
    }


    public ConfigurableFilterDataProvider<CustomerNotificationsConfig, Void, CustomerNotificationsConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<CustomerNotificationsConfig, Void, CustomerNotificationsConfigFilter> dp) {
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


