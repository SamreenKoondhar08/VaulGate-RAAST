package com.gmail.moeez.spring.ui.views.TransactionFieldRule;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.ChannelUIDataProvider;
import com.gmail.moeez.spring.Backend.GeneralDataProviders.TransactionCodeDataProvider;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.FraudRepositoryImplementation.FraudConfigurationImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.services.EnumCaptions;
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
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionFieldRuleKeyEditForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(TransactionFieldRuleKeyEditForm.class);


    private TxnBlockKey entity;
    private TxnBlockKey entityUpdated;
    private FraudConfigurationImplementation fraudConfigurationImplementation;
    private Binder<TxnBlockKey> binder = new Binder<>(TxnBlockKey.class);

    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    //Form Elements
    private TextField ruleName = new TextField();
    private ComboBox<TransactionCode> transactionCodeComboBox = new ComboBox();
    private ComboBox<ChannelUI> channelUIComboBox = new ComboBox();
    private TextArea description = new TextArea();

    private Button save;
    private Button cancel;

    public TransactionFieldRuleKeyEditForm(FraudConfigurationImplementation fraudConfigurationImplementation, TxnBlockKey entity, DetailsDrawer detailsDrawer) {
        this.entity = entity;
        this.entityUpdated = this.entity;
        this.hasId = this.entity.getId() != null ? true : false;
        this.fraudConfigurationImplementation = fraudConfigurationImplementation;
        this.detailsDrawer = detailsDrawer;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields(){
        ruleName.setPlaceholder(getTranslation("FRM.TransactionType.Key.ruleName"));
        ruleName.setRequiredIndicatorVisible(true);
        ruleName.setReadOnly(this.entity.getId() != null);
        ruleName.setWidth("100%");

        channelUIComboBox.setPlaceholder(getTranslation("FRM.TransactionType.Key.channelUI"));
        channelUIComboBox.setRequiredIndicatorVisible(true);
        channelUIComboBox.setDataProvider(getChannelUIList());
        channelUIComboBox.setItemLabelGenerator(ChannelUI::getChannelName);
        channelUIComboBox.setClearButtonVisible(true);
        channelUIComboBox.setWidth("100%");

        transactionCodeComboBox.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.txnCodeName"));
        transactionCodeComboBox.setRequiredIndicatorVisible(true);
        transactionCodeComboBox.setDataProvider(getTransactionCodeList());
        transactionCodeComboBox.setItemLabelGenerator(TransactionCode::getTransactionName);
        transactionCodeComboBox.setClearButtonVisible(true);
        transactionCodeComboBox.setWidth("100%");

        description.getStyle().set("minHeight", "200px");
        description.setRequiredIndicatorVisible(true);
        description.setRequired(true);
        description.setWidthFull();

    }

    private void initiateBinder(){

        this.binder.forField(ruleName)
                .withValidator(ruleName -> ruleName != null ,"Kindly provide rule name")
                .withValidator(ruleName -> !ruleNameExists(ruleName), "Rule Name Already Present")
                .bind(TxnBlockKey::getRuleName, TxnBlockKey::setRuleName);

        this.binder.forField(channelUIComboBox)
                .withValidator(channelUIComboBox -> channelUIComboBox != null ,"Kindly select Channel")
                .bind(TxnBlockKey::getChannelUI, TxnBlockKey::setChannelUI);

        this.binder.forField(transactionCodeComboBox)
                .withValidator(transactionCodeComboBox -> transactionCodeComboBox != null ,"Kindly select transaction type")
                .bind(TxnBlockKey::getTransactionCode, TxnBlockKey::setTransactionCode);

        this.binder.forField(description)
                .withValidator(description -> description != null ,"Kindly provide description")
                .bind(TxnBlockKey::getDesc, TxnBlockKey::setDesc);

        this.binder.readBean(this.entity);
    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 2,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 3,
                        ResponsiveStep.LabelsPosition.TOP));

        this.addFormItem(ruleName, getTranslation("FRM.TransactionType.Key.ruleName"));
        this.addFormItem(channelUIComboBox, getTranslation("FRM.TransactionType.Key.channelUI"));
        this.addFormItem(transactionCodeComboBox, getTranslation("FRM.TransactionFieldRule.Key.txnCodeName"));
        this.addFormItem(description, getTranslation("FRM.TransactionType.Key.description"));

        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        cancel = UIUtils.createContrastPrimaryButton(getTranslation("main.Reset"));


        save.addClickListener(e -> {
            try {
                if (this.binder.isValid()) {
                    this.binder.writeBean(this.entityUpdated);

                    if(hasId) {
                        updateObject(this.entityUpdated);
                    }else{
                        insertObject(this.entityUpdated);
                    }

                    Logger.info("Save/Update Successful for " + getClass().getSimpleName() + " with id: " + this.entityUpdated.getId());
                    presentSuccessfulNotification();
                    detailsDrawer.hide();
                }
                else {
                    BinderValidationStatus<TxnBlockKey> validate = this.binder.validate();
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
//                ex.printStackTrace();
            }
        });
        cancel.addClickListener(e -> {
            this.binder.readBean(this.entity);
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.add(actions,1);
    }


    private void updateObject(TxnBlockKey entity){
        entity.setTxnCodeName(entity.getTransactionCode() != null ? entity.getTransactionCode().getTransactionName(): "");
        entity.setChannelName(entity.getChannelUI() != null ? entity.getChannelUI().getChannelName(): "");

        entity.setCreatorUser((User)SpringVaadinSession.getCurrent().getAttribute("User"));
        this.fraudConfigurationImplementation.save(entity);
        secLog(UserAction.UPDATE, entity);
    }

    private void insertObject(TxnBlockKey entity){
        entity.setTxnCodeName(entity.getTransactionCode() != null ? entity.getTransactionCode().getTransactionName(): "");
        entity.setChannelName(entity.getChannelUI() != null ? entity.getChannelUI().getChannelName(): "");

        entity.setEnabled(EnumCaptions.EnableDisableEnum.ENABLED.getKey());
        entity.setIsSystemRule(EnumCaptions.YesNoEnum.NO.getKey());
//        entity.setCreationDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("YYYYMMddHHmmss")));
        entity.setCreationDate(LocalDateTime.now().toString());
        entity.setCreatorUser((User)SpringVaadinSession.getCurrent().getAttribute("User"));
        this.fraudConfigurationImplementation.save(entity);
        secLog(UserAction.CREATE, entity);
    }

    private Boolean ruleNameExists(String ruleName){
        if(!hasId && this.fraudConfigurationImplementation.countDistinctByRuleName(ruleName) > 0){
            return true;
        }
        return false;
    }

    private DataProvider getTransactionCodeList(){
        return (new TransactionCodeDataProvider(this.fraudConfigurationImplementation.getTransactionCodeImplementation())).getDataProvider();
    }

    private DataProvider getChannelUIList(){
        return (new ChannelUIDataProvider(this.fraudConfigurationImplementation.getChannelUIImplementation())).getDataProvider();
    }

    private void presentSuccessfulNotification(){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_START);
        notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        notification.setDuration(10000);
        notification.setText(getTranslation("main.SaveSuccessful"));
        notification.setOpened(true);
    }

    private void presentUnsucessfulNotification(Exception message){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_END);
        notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        notification.setDuration(10000);
        notification.setText("Error: " + message.getCause().getMessage());
        notification.setOpened(true);
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}
