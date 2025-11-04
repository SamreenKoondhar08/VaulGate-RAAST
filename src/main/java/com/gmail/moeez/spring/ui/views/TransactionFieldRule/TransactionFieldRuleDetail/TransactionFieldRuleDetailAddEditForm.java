package com.gmail.moeez.spring.ui.views.TransactionFieldRule.TransactionFieldRuleDetail;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.FRMResponseDataProvider;
import com.gmail.moeez.spring.Backend.GeneralDataProviders.FieldInfoDataProvider;
import com.gmail.moeez.spring.Backend.Models.Fraud.FRMResponse;
import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockRule;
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
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import com.gmail.moeez.spring.Backend.Models.Fraud.FieldInfo;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionFieldRuleDetailAddEditForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(TransactionFieldRuleDetailAddEditForm.class);

    private TxnBlockRule entity;
    private TxnBlockRule entityUpdated;
    private FraudConfigurationImplementation fraudConfigurationImplementation;
    private Binder<TxnBlockRule> binder = new Binder<>(TxnBlockRule.class);
    private ConfigurableFilterDataProvider<TxnBlockRule,Void, TransactionFieldRuleDetailFilter> dp;


    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    //Form Elements
    private ComboBox<FieldInfo> fieldInfoComboBox = new ComboBox();
    private ComboBox<EnumCaptions.OperatorConditions> conditionsComboBox = new ComboBox();
    private TextField value = new TextField();
    private ComboBox<FRMResponse> frmResponseComboBox = new ComboBox();
    private TextField priority = new TextField();

    private Button save;
    private Button cancel;

    public TransactionFieldRuleDetailAddEditForm(FraudConfigurationImplementation fraudConfigurationImplementation, TxnBlockRule entity, DetailsDrawer detailsDrawer, ConfigurableFilterDataProvider<TxnBlockRule,Void, TransactionFieldRuleDetailFilter> dp) {
        this.entity = entity;
        this.entityUpdated = this.entity;
        this.hasId = this.entity.getId() != null ? true : false;
        this.fraudConfigurationImplementation = fraudConfigurationImplementation;
        this.detailsDrawer = detailsDrawer;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        this.fieldInfoComboBox.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.fieldID"));
        this.fieldInfoComboBox.setRequiredIndicatorVisible(true);
        this.fieldInfoComboBox.setDataProvider(getFieldInfoList());
        this.fieldInfoComboBox.setClearButtonVisible(true);

        List<EnumCaptions.OperatorConditions> operatorConditions = EnumCaptions.OperatorConditions.listOfValues();
        operatorConditions.remove(EnumCaptions.OperatorConditions.DEFAULT);
        operatorConditions.remove(EnumCaptions.OperatorConditions.RANGE);
        this.conditionsComboBox.setItems(operatorConditions);
        this.conditionsComboBox.setItemLabelGenerator(item -> getTranslation(item.getName()));
        this.conditionsComboBox.setClearButtonVisible(true);
        this.conditionsComboBox.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.condition"));

        this.value.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.value"));
        this.value.setRequiredIndicatorVisible(true);

        this.frmResponseComboBox.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.response"));
        this.frmResponseComboBox.setRequiredIndicatorVisible(true);
        this.frmResponseComboBox.setDataProvider(getFRMResponseList());
        this.frmResponseComboBox.setItemLabelGenerator(FRMResponse::getDescription);
        this.frmResponseComboBox.setClearButtonVisible(true);

        this.priority.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.priority"));
        this.priority.setRequiredIndicatorVisible(true);
    }

    private void initiateBinder(){
        this.binder.forField(fieldInfoComboBox)
                .withValidator(fieldInfo ->  fieldInfo != null ,"Kindly provide data element")
                .bind(TxnBlockRule::getFieldInfo, TxnBlockRule::setFieldInfo);

        this.binder.forField(conditionsComboBox)
                .withValidator(operatorCondition  -> operatorCondition != null && operatorCondition.getKey() != null && !operatorCondition.getKey().equals("") , "Kindly select condition")
                .bind(entity1 ->    EnumCaptions.OperatorConditions.valueOfKey(entity1.getCondition())
                        , (entity1, operatorConditions) -> entity1.setCondition(operatorConditions != null ? operatorConditions.getKey() : "")
                );

        this.binder.forField(value)
                .withValidator(value -> value != null ,"Kindly provide value")
                .bind(TxnBlockRule::getValue, TxnBlockRule::setValue);

        this.binder.forField(frmResponseComboBox)
                .withValidator(switchRespCodes ->  switchRespCodes != null ,"Kindly provide response")
                .bind(TxnBlockRule::getFrmResponse, TxnBlockRule::setFrmResponse);

        this.binder.forField(priority)
                .withValidator(priority -> priority != null ,"Kindly provide priority")
                .bind(TxnBlockRule::getPriority, TxnBlockRule::setPriority);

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

        this.addFormItem(fieldInfoComboBox, getTranslation("FRM.TransactionFieldRule.Key.fieldID"));
        this.addFormItem(conditionsComboBox, getTranslation("FRM.TransactionFieldRule.Key.condition"));
        this.addFormItem(value, getTranslation("FRM.TransactionFieldRule.Key.value"));
        this.addFormItem(frmResponseComboBox, getTranslation("FRM.TransactionFieldRule.Key.response"));
        this.addFormItem(priority, getTranslation("FRM.TransactionFieldRule.Key.priority"));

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

                    Logger.info("Save/Update Successful for "+ getClass().getSimpleName() +" with id: " + this.entityUpdated.getId());
                    presentSuccessfulNotification();
                    detailsDrawer.hide();
                }
                else {
                    BinderValidationStatus<TxnBlockRule> validate = this.binder.validate();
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
        cancel.addClickListener(e -> {
            this.binder.readBean(this.entity);
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.add(actions,1);
    }


    private void updateObject(TxnBlockRule entity){
        this.fraudConfigurationImplementation.save(entity);
        secLog(UserAction.UPDATE, entity);
        this.dp.refreshAll();
    }

    private void insertObject(TxnBlockRule entity){
        entity.setEnabled(EnumCaptions.EnableDisableEnum.ENABLED.getKey());
        this.fraudConfigurationImplementation.save(entity);
        secLog(UserAction.CREATE, entity);
       // this.dp.refreshAll();
    }

    private DataProvider getFRMResponseList(){
        return (new FRMResponseDataProvider(this.fraudConfigurationImplementation.getFrmResponseImplementation())).getDataProvider();
    }

    private DataProvider getFieldInfoList(){
        return (new FieldInfoDataProvider(this.fraudConfigurationImplementation.getFieldInfoImplementation())).getDataProvider();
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
