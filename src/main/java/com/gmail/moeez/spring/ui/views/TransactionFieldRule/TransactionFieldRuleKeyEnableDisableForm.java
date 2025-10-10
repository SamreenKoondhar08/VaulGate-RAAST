package com.gmail.moeez.spring.ui.views.TransactionFieldRule;

import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.FraudRepositoryImplementation.FraudConfigurationImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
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
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionFieldRuleKeyEnableDisableForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(TransactionFieldRuleKeyEnableDisableForm.class);


    private TxnBlockKey entity;
    private TxnBlockKey entityUpdated;
    private FraudConfigurationImplementation fraudConfigurationImplementation;
    private Binder<TxnBlockKey> binder = new Binder<>(TxnBlockKey.class);

    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    //Form Elements
    private TextField ruleName = new TextField();
    private ComboBox<EnumCaptions.EnableDisableEnum> enableDisableEnumComboBox = new ComboBox();

    private Button save;
    private Button cancel;
    private PaginatedGrid<TxnBlockKey> grid;

    public TransactionFieldRuleKeyEnableDisableForm(FraudConfigurationImplementation fraudConfigurationImplementation, TxnBlockKey entity, DetailsDrawer detailsDrawer, PaginatedGrid<TxnBlockKey> grid) {
        this.entity = entity;
        this.entityUpdated = this.entity;
        this.hasId = this.entity.getId() != null ? true : false;
        this.fraudConfigurationImplementation = fraudConfigurationImplementation;
        this.detailsDrawer = detailsDrawer;
        this.grid = grid;


        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields(){
        ruleName.setPlaceholder(getTranslation("FRM.TransactionType.Key.ruleName"));
        ruleName.setRequiredIndicatorVisible(true);
        ruleName.setReadOnly(this.entity.getId() != null);

        this.enableDisableEnumComboBox.setRequiredIndicatorVisible(true);
        List<EnumCaptions.EnableDisableEnum> list = new ArrayList<>(EnumCaptions.EnableDisableEnum.listOfValues());
        list.remove(EnumCaptions.EnableDisableEnum.DEFAULT);
        this.enableDisableEnumComboBox.setItems(list);
        this.enableDisableEnumComboBox.setItemLabelGenerator(item -> getTranslation(item.getName()));
        enableDisableEnumComboBox.setClearButtonVisible(true);
    }

    private void initiateBinder(){

        this.binder.forField(ruleName)
                .withValidator(ruleName -> ruleName != null ,"Kindly provide rule name")
                .withValidator(ruleName -> !configNameExists(ruleName), "Rule Name Already Present")
                .bind(TxnBlockKey::getRuleName, TxnBlockKey::setRuleName);

        this.binder.forField(enableDisableEnumComboBox)
                .withValidator(enableDisableEnum ->  enableDisableEnum != null && enableDisableEnum.getKey() != null && !enableDisableEnum.getKey().equals("") , "Kindly select option")
                .bind(entity1 ->    EnumCaptions.EnableDisableEnum.valueOfKey(entity1.getEnabled())
                        , ((entity1, enableDisableEnum) -> entity1.setEnabled(enableDisableEnum != null ? enableDisableEnum.getKey() : ""))
                );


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
        this.addFormItem(enableDisableEnumComboBox, getTranslation("FRM.TransactionType.Key.enableDisable"));

        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        cancel = UIUtils.createContrastPrimaryButton(getTranslation("main.Reset"));


        save.addClickListener(e -> {
            try {
                if (this.binder.isValid()) {
                    this.binder.writeBean(this.entityUpdated);

                    updateObject(this.entityUpdated);
                    Logger.info("Enable/Disable Successful for " + getClass().getSimpleName() + " with id: " + this.entityUpdated.getId());
                    presentSuccessfulNotification();

                    this.grid.getDataProvider().refreshAll();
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
        entity.setCreatorUser((User)SpringVaadinSession.getCurrent().getAttribute("User"));
        this.fraudConfigurationImplementation.save(entity);
        secLog(UserAction.ENABLE_DISABLE, entity);
    }

    private Boolean configNameExists(String ruleName){
        if(!hasId && this.fraudConfigurationImplementation.countDistinctByRuleName(ruleName) > 0){
            return true;
        }
        return false;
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

    public PaginatedGrid<TxnBlockKey> getGrid() {
        return grid;
    }

    public void setGrid(PaginatedGrid<TxnBlockKey> grid) {
        this.grid = grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}
