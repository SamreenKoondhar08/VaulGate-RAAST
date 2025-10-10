package com.gmail.moeez.spring.ui.views.TransactionFieldRule.TransactionFieldRuleDetail;

import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockRule;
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
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionFieldRuleDetailEnableDisableForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(TransactionFieldRuleDetailEnableDisableForm.class);

    private TxnBlockRule entity;
    private TxnBlockRule entityUpdated;
    private FraudConfigurationImplementation fraudConfigurationImplementation;
    private Binder<TxnBlockRule> binder = new Binder<>(TxnBlockRule.class);

    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    //Form Elements
    private ComboBox<EnumCaptions.EnableDisableEnum> enableDisableEnumComboBox = new ComboBox();
    private Button save;
    private Button cancel;
    private PaginatedGrid<TxnBlockRule> grid;

    public TransactionFieldRuleDetailEnableDisableForm(FraudConfigurationImplementation fraudConfigurationImplementation, TxnBlockRule entity, DetailsDrawer detailsDrawer, PaginatedGrid<TxnBlockRule> grid) {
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
        this.enableDisableEnumComboBox.setRequiredIndicatorVisible(true);
        List<EnumCaptions.EnableDisableEnum> list = new ArrayList<>(EnumCaptions.EnableDisableEnum.listOfValues());
        list.remove(EnumCaptions.EnableDisableEnum.DEFAULT);
        this.enableDisableEnumComboBox.setItems(list);
        this.enableDisableEnumComboBox.setItemLabelGenerator(item -> getTranslation(item.getName()));
        enableDisableEnumComboBox.setClearButtonVisible(true);
    }

    private void initiateBinder(){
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
                    BinderValidationStatus<TxnBlockRule> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText);
                }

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

    public PaginatedGrid<TxnBlockRule> getGrid() {
        return grid;
    }

    public void setGrid(PaginatedGrid<TxnBlockRule> grid) {
        this.grid = grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}
