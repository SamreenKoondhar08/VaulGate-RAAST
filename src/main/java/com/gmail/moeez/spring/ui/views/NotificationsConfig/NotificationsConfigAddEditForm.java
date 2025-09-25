package com.gmail.moeez.spring.ui.views.NotificationsConfig;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.CountryDataProvider;
import com.gmail.moeez.spring.Backend.Models.ForexRates.ForexRates;
import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Models.contact.Country;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CountryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ForexRatesImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.NotificationsConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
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
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by Dawood on 4/1/2020.
 */
public class NotificationsConfigAddEditForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(NotificationsConfigAddEditForm.class);
    private ConfigurableFilterDataProvider<NotificationsConfig,Void,NotificationsConfigFilter> dp;

    private Notification notification;
    private NotificationsConfigImplementation notificationsConfigImplementation;
    private NotificationsConfig notificationsConfig;

    private Binder<NotificationsConfig> binder = new Binder<>(NotificationsConfig.class);
    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    private Button save;
    private Button cancel;

    ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox();
    TextField notificationsCount = new TextField();
    TextField category = new TextField();
    TextField patterntoreplace = new TextField();
    TextField patternreplaceby = new TextField();


    public NotificationsConfigAddEditForm(NotificationsConfig notificationsConfig, NotificationsConfigImplementation notificationsConfigImplementation) {
        this.notificationsConfigImplementation = notificationsConfigImplementation;
        this.notificationsConfig = notificationsConfig;
        this.hasId = this.notificationsConfig.getId() != null ? true : false;
        this.notification = new Notification();

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("NotificationsConfig.CustomerType"));

    }

    private void initiateBinder(){

        this.binder.forField(notificationsCount)
//                .withValidator(notificationsCount -> notificationsCount != null && !notificationsCount.equals("") ,"Kindly provide notifications count ")
                .bind(NotificationsConfig::getNotificationCount, NotificationsConfig::setNotificationCount);

        this.binder.forField(category)
//                .withValidator(category -> category != null && !category.equals("") ,"Kindly provide category ")
                .bind(NotificationsConfig::getCategory, NotificationsConfig::setCategory);

        this.binder.forField(patterntoreplace)
//                .withValidator(patterntoreplace -> patterntoreplace != null && !patterntoreplace.equals("") ,"Kindly provide pattern to replace ")
                .bind(NotificationsConfig::getPatternToReplace, NotificationsConfig::setPatternToReplace);

        this.binder.forField(patternreplaceby)
//                .withValidator(patternreplaceby -> patternreplaceby != null && !patternreplaceby.equals("") ,"Kindly provide pattern replace by ")
                .bind(NotificationsConfig::getPatternReplacedBy, NotificationsConfig::setPatternReplacedBy);


        this.binder.forField(customerTypeEnumComboBox)
                .withValidator(customerTypeEnumComboBox -> customerTypeEnumComboBox != null && customerTypeEnumComboBox.getKey() != null && !customerTypeEnumComboBox.getKey().equals("")  ,"Kindly provide customer type ")
                .bind(customerEnum -> EnumCaptions.CustomerTypeEnum.valueOfKey(customerEnum.getCustomerType())
                        ,(customer,customerType) -> customer.setCustomerType(customerType != null ? customerType.getKey() : ""));

        this.binder.readBean(this.notificationsConfig);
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

        this.addFormItem(customerTypeEnumComboBox, getTranslation("NotificationsConfig.CustomerType"));
        this.addFormItem(notificationsCount, getTranslation("NotificationsConfig.NotificationsCount"));
        this.addFormItem(category, getTranslation("NotificationsConfig.Category"));
        this.addFormItem(patterntoreplace, getTranslation("NotificationsConfig.PatternToReplace"));
        this.addFormItem(patternreplaceby, getTranslation("NotificationsConfig.PatternReplacedBy"));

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
                    this.binder.writeBean(this.notificationsConfig);
                    if(hasId) {
                        updateObject(this.notificationsConfig);
                    }else{
                        insertObject(this.notificationsConfig);
                    }

                  //  Logger.info("Save/Update Successful with id: " + this.notificationsConfig.getId() + "\n");
                    Logger.info("The Record has been saved successfully");
                    presentSuccessfulNotification("The Record has been saved successfully");
                    detailsDrawer.hide();
                    this.dp.refreshAll();
                }
                else {
                    BinderValidationStatus<NotificationsConfig> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
//
            }catch(Exception ex){
                this.binder.readBean(this.notificationsConfig);
                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
                presentUnsucessfulNotification(ex);
//                ex.printStackTrace();
            }

            finally {
                save.setEnabled(true);

            }

        });
        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");

            this.binder.readBean(this.notificationsConfig);
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);

        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.add(actions,1);
    }

    private void updateObject(NotificationsConfig notificationsConfig){
        this.notificationsConfigImplementation.save(notificationsConfig);
        secLog(UserAction.EDIT,notificationsConfig);
    }

    private void insertObject(NotificationsConfig notificationsConfig){
        this.notificationsConfigImplementation.save(notificationsConfig);
        secLog(UserAction.CREATE,notificationsConfig);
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

    public ConfigurableFilterDataProvider<NotificationsConfig, Void,NotificationsConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<NotificationsConfig, Void, NotificationsConfigFilter> dp) {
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
