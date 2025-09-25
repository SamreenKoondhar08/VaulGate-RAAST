package com.gmail.moeez.spring.ui.views.Settings;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.SwitchMessageFieldsDataProvider;
import com.gmail.moeez.spring.Backend.Models.Emails.EmailsConfig;
import com.gmail.moeez.spring.Backend.Models.SettingModels.EmailsSetting;
import com.gmail.moeez.spring.Backend.Models.SwitchMessageFields;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Emails.EmailsConfigImplementaion;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SettingRepos.EmailsSettingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionCodeImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.UserService;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.views.EmailsConfig.EmailsAddEditForm;
import com.gmail.moeez.spring.ui.views.EmailsConfig.EmailsConfigFilter;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.charts.model.Label;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dependency.CssImport;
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
import org.hibernate.Transaction;

import java.util.*;
import java.util.stream.Collectors;

//@CssImport("./styles/combo-box-styles.css") // Import the custom CSS file
public class EmailsSettingAddEditForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(EmailsSettingAddEditForm.class);
    private ConfigurableFilterDataProvider<EmailsSetting, Void, EmailsSettingFilter> dp;

    private Notification notification;
    private EmailsSettingImplementation emailsSettingImplementaion;
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;
    private EmailsSetting emailsSetting;

    private Binder<EmailsSetting> binder = new Binder<>(EmailsSetting.class);
    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    private Button save;
    private Button cancel;

    //  Date : 29-06-2020  Raza Bhai Removal,
//    ComboBox<EnumCaptions.SmsCategoryEnum> categoryComboBox = new ComboBox();
    ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox();
    ComboBox<String> transactionTypes = new ComboBox();

    String enabled;
    String typeCode;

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

    TransactionCodeImplementation transactionCodeImplementation;

    public EmailsSettingAddEditForm(TransactionCodeImplementation transactionCodeImplementation, EmailsSetting es, EmailsSettingImplementation esi,
                                    SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.emailsSetting = es;
        this.transactionCodeImplementation = transactionCodeImplementation;
        this.emailsSettingImplementaion = esi;
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
        this.hasId = this.emailsSetting.getId() != null ? true : false;
        this.notification = new Notification();

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    ComboBox <String> enabledCombobox = new ComboBox<>();
    private static final Map<String, String> Types = new HashMap<>();

    static {
        Types.put("Alphabets", "A");
        Types.put("Alphanumeric", "AN");
        Types.put("Numbers", "N");
        Types.put("Special Characters", "S");
        Types.put("Alphabets + Numbers", "A+N");
        Types.put("Alphabets + Special Characters", "A+S");
        Types.put("Numbers + Special Characters", "N+S");
        Types.put("Alphanumeric + Special Characters", "AN+S");
        Types.put("Mixed (Alphabets + Numbers + Special Characters)", "A+N+S");
    }

    public static Map<String, String> getTypes() {
        return Types;
    }
    TextField length = new TextField();

    ComboBox<String> typesComboBox = new ComboBox<>();


    private void initiateFormFields(){
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("EmailsConfig.CustomerType"));

        List<String> list = new ArrayList<>();

        if(list.size() == 0)
        for (TransactionCode t : transactionCodeImplementation.findAllTransactionCode()){
            list.add(t.getTransactionName());
        }
        else System.out.println("Already fetched data for Transaction Codes... Not going to DB");

        System.out.println("Size of the list is: " + list.size());

        transactionTypes.setItems(list);
        transactionTypes.setItemLabelGenerator( transactionCode -> getTranslation(transactionCode));
        transactionTypes.setClearButtonVisible(true);
        transactionTypes.setPlaceholder("Choose Transaction type");

        enabledCombobox.setPlaceholder("Enable/Disable");
        enabledCombobox.setItems("Enabled", "Disabled");

        length.setPlaceholder("Length");

        Map<String, String> types = getTypes();
        typesComboBox.setItems(types.keySet());
        typesComboBox.setWidthFull();
        typesComboBox.addClassName("custom-combo-box-item");

        typesComboBox.addValueChangeListener(event -> {
            String selectedType = event.getValue();
            typeCode = types.get(selectedType);

            // Process the selected type (here we simply print it)
            System.out.println("Selected Type: " + selectedType + " (Code: " + typeCode + ")");
        });


//        categoryComboBox.setItems(EnumCaptions.SmsCategoryEnum.listOfValues());
//        categoryComboBox.setItemLabelGenerator(smsCategoryEnum -> getTranslation(smsCategoryEnum.getName()));
//        categoryComboBox.setClearButtonVisible(true);
//        categoryComboBox.setPlaceholder(getTranslation("EmailsConfig.Category"));

    }

    private void initiateBinder(){

        this.binder.forField(customerTypeEnumComboBox)
                .withValidator(customerTypeEnumComboBox -> customerTypeEnumComboBox != null && customerTypeEnumComboBox.getKey() != null && !customerTypeEnumComboBox.getKey().equals("")  ,"Kindly provide customer type ")
                .bind(customerEnum -> EnumCaptions.CustomerTypeEnum.valueOfKey(customerEnum.getCustomerType())
                        ,(customer,customerType) -> customer.setCustomerType(customerType != null ? customerType.getKey() : ""));


        this.binder.forField(transactionTypes)
                .withValidator(transactionCode -> transactionCode != null && transactionCode != null && !transactionCode.equals("")  ,"Kindly provide Transaction type ")
                .bind(EmailsSetting::getTran_type, EmailsSetting::setTran_type);

        transactionTypes.addValueChangeListener(e -> {
            Logger.info("Transaction Type Value changed to: " + e.getValue());
        });
//        Object value = this.binder.forField(transactionTypes).getField().getValue();

        this.binder.forField(enabledCombobox)
                .withValidator(enable -> enable != null && enable != null && !enable.equals("")  ,"Kindly provide Enable/Disable Config ")
                .bind(EmailsSetting::getEnabled, EmailsSetting::setEnabled);

        enabledCombobox.addValueChangeListener(e -> {
            String s = e.getValue();
            Logger.info("Enable/Disable ComboBox Value changed to: " + s );
            if(s.equals("Enabled"))
                enabled = "1";
            else if (s.equals("Disabled")) {
                enabled = "0";
            }
            else enabled = "N";
        });

        this.binder.forField(length)
                .withValidator(l -> l != null && !l.equals(""),"Kindly provide Length ")
                .bind(EmailsSetting::getLength, EmailsSetting::setLength);

        this.binder.forField(typesComboBox)
                .withValidator(t -> t != null && t != null && !t.equals("")  ,"Kindly provide Data Type ")
                .bind(EmailsSetting::getData_type, EmailsSetting::setData_type);

        //  .bind(customerEnum -> EnumCaptions.CustomerTypeEnum.valueOfKey(customerEnum.getCustomerType())
        //                        ,(customer,customerType) -> customer.setCustomerType(customerType != null ? customerType.getKey() : ""));

        this.binder.readBean(this.emailsSetting);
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
        this.addFormItem(transactionTypes, "Transaction Types");
        this.addFormItem(enabledCombobox,"Enable/Disable");
        this.addFormItem(length, "Length");
        this.addFormItem(typesComboBox, "Data Types");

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
//                    this.emailsSetting.setCustomer_type(); setFields(makeFieldFromFieldsCode(listItemContainer));
//                    this.emailsConfig.setDestFields(makeFieldFromFieldsCode(destinationlistItemContainer));
                    this.emailsSetting.setEnabled(enabled);
                    this.emailsSetting.setData_type(typeCode);
                    Logger.info("Setting datatype as: " + typeCode);
                    this.binder.writeBean(this.emailsSetting);
                    //excludeNewLineCharacters(englishMessage.getValue(),frenchMessage.getValue(),destEnglishMessage.getValue(),destFrenchMessage.getValue());
                    if(hasId) {
                        updateObject(this.emailsSetting);
                    }else{
                        insertObject(this.emailsSetting);
                    }

                    Logger.info("Save/Update Successful with id: " + this.emailsSetting.getId() + "\n");
                    presentSuccessfulNotification("The Record has been saved successfully");
                    detailsDrawer.hide();
//                    this.detailsDrawer.setVisible(false);
                    this.dp.refreshAll();
                }
                else {
                    BinderValidationStatus<EmailsSetting> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
//
            }catch(Exception ex){
                this.binder.readBean(this.emailsSetting);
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
            this.binder.readBean(this.emailsSetting);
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

//    private String makeFieldFromFieldsCode(FlexBoxLayout listItemContainer){
//        StringBuilder fieldCodeString = new StringBuilder();
//        try {
//            for (int initializer = 0; initializer < listItemContainer.getComponentCount(); initializer++) {
//                if (listItemContainer.getComponentAt(initializer) != null && ((EmailsAddEditForm.FieldCodeListItem) listItemContainer.getComponentAt(initializer)) != null) {
//                    fieldCodeString.append(((EmailsAddEditForm.FieldCodeListItem) listItemContainer.getComponentAt(initializer)).getSwitchMessageFields().getField()).append(",");
//                }
//            }
//            return fieldCodeString.toString();
//        }catch(Exception e){
//            this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(e));
//            return fieldCodeString.toString();
//        }
//    }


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
        this.notification = new Notification();
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        this.notification.setDuration(10000);

        if(message == null){
            notification.setText(" ");
            notification.setOpened(false);
        }
        else{
            this.notification.setText("Error: " + message.getCause().getMessage());
            this.notification.setOpened(true);
        }

    }

    private void updateObject(EmailsSetting emailsConfig){
        Logger.info("Into Update function");

        String s = emailsConfig.getEnabled();
        if(s.equals("Enabled"))
            enabled = "1";
        else if (s.equals("Disabled")) {
            enabled = "0";
        }
        else enabled = "N";

        Logger.info("Updating as: " + s + " and in DB as: " + enabled);

        emailsConfig.setEnabled(enabled);
        this.emailsSettingImplementaion.save(emailsConfig);
        secLog(UserAction.EDIT,emailsConfig);
    }

    private void insertObject(EmailsSetting emailsConfig){
        Logger.info("Into Insert function");

        String s = emailsConfig.getEnabled();
        if(s.equals("Enabled"))
            enabled = "1";
        else if (s.equals("Disabled")) {
            enabled = "0";
        }
        else enabled = "N";

        Logger.info("Inserting as: " + s + " and in DB as: " + enabled);

        emailsConfig.setEnabled(enabled);
        this.emailsSettingImplementaion.save(emailsConfig);
        // secLog(UserAction.CREATE,emailsConfig);
    }

    public ConfigurableFilterDataProvider<EmailsSetting, Void, EmailsSettingFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<EmailsSetting, Void, EmailsSettingFilter> dp) {
        this.dp = dp;
    }

    public DetailsDrawer getDetailsDrawer() {
        return detailsDrawer;
    }

    public void setDetailsDrawer(DetailsDrawer detailsDrawer) {
        this.detailsDrawer = detailsDrawer;
    }
}
