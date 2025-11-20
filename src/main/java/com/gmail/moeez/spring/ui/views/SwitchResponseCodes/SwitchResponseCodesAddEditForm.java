package com.gmail.moeez.spring.ui.views.SwitchResponseCodes;

import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchRespCodesImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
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

public class SwitchResponseCodesAddEditForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(SwitchResponseCodesAddEditForm.class);
    private ConfigurableFilterDataProvider<SwitchRespCodes,Void, SwitchResponseCodesFilters> dp;

    private Notification notification;
    private SwitchRespCodes switchRespCodes;
    private SwitchRespCodesImplementation switchRespCodesImplementation;

    private Binder<SwitchRespCodes> binder = new Binder<>(SwitchRespCodes.class);
    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    private Button save;
    private Button cancel;

    TextField displayName = new TextField();
    TextField title = new TextField();
    // TextField frenchTitle = new TextField(); // <-- REMOVED
    TextArea description = new TextArea();
    // TextArea FrenchDescription = new TextArea(); // <-- REMOVED


    public SwitchResponseCodesAddEditForm(SwitchRespCodes switchRespCodes, SwitchRespCodesImplementation switchRespCodesImplementation) {
        this.switchRespCodesImplementation = switchRespCodesImplementation;
        this.switchRespCodes = switchRespCodes;
        this.hasId = this.switchRespCodes.getId() != null ? true : false;
        this.notification = new Notification();

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){

        displayName.setReadOnly(true);

        title.setPlaceholder(getTranslation("SwitchResponseCodes.Title"));
        title.setClearButtonVisible(true);
        title.setRequiredIndicatorVisible(true);
        title.setRequired(true);

        // frenchTitle related code removed
        /*
        frenchTitle.setPlaceholder(getTranslation("SwitchResponseCodes.FrenchTitle"));
        frenchTitle.setClearButtonVisible(true);
        title.setRequiredIndicatorVisible(true);
        frenchTitle.setRequired(true);
        */

        description.getStyle().set("minHeight", "120px");
        description.setRequired(true);
        description.setWidthFull();

        // FrenchDescription related code removed
        /*
        FrenchDescription.getStyle().set("minHeight", "120px");
        FrenchDescription.setRequired(true);
        FrenchDescription.setWidthFull();
        */
    }

    private void initiateBinder(){

        this.binder.forField(displayName)
                .bind(SwitchRespCodes::getDisplayName, SwitchRespCodes::setDisplayName);

        this.binder.forField(title)
                .withValidator(title -> title != null && !title.isEmpty(),"Kindly provide title ")
                .bind(SwitchRespCodes::getTitle, SwitchRespCodes::setTitle);

        // frenchTitle binder removed
        /*
        this.binder.forField(frenchTitle)
                .withValidator(field -> field != null && !field.isEmpty(),"Kindly provide french title ")
                .bind(SwitchRespCodes::getFraTitle, SwitchRespCodes::setFraTitle);
        */

        this.binder.forField(description)
                .withValidator(description -> description != null && !description.equals("") ,"Kindly provide description ")
                .bind(SwitchRespCodes::getDescription, SwitchRespCodes::setDescription);

        // FrenchDescription binder removed
        /*
        this.binder.forField(FrenchDescription)
                .withValidator(field -> field != null && !field.equals("") ,"Kindly provide french description ")
                .bind(SwitchRespCodes::getFraDescription, SwitchRespCodes::setFraDescription);
        */

        this.binder.readBean(this.switchRespCodes);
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

        this.addFormItem(displayName, getTranslation("SwitchResponseCodes.DisplayName"));
        this.addFormItem(title, getTranslation("SwitchResponseCodes.Title"));
        // frenchTitle addFormItem removed
        // this.addFormItem(frenchTitle, getTranslation("SwitchResponseCodes.FrenchTitle"));
        this.addFormItem(description, getTranslation("SwitchResponseCodes.Description"));
        // FrenchDescription addFormItem removed
        // this.addFormItem(FrenchDescription, getTranslation("SwitchResponseCodes.FrenchDescription"));

        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        save.setDisableOnClick(true);

        save.addClickListener(e ->
        {
            try {
                Logger.info("The save button is presed \n");
                if (this.binder.isValid()) {
                    this.binder.writeBean(this.switchRespCodes);
                    if(hasId) {
                        updateObject(this.switchRespCodes);
                    }
                    //   Logger.info("Save/Update Successful with id: " + this.switchRespCodes.getId() + "\n");
                    Logger.info("The Record has been saved successfully \n");
                    presentSuccessfulNotification("The Record has been saved successfully");
                    detailsDrawer.hide();
                    this.dp.refreshAll();
                }
                else {
                    BinderValidationStatus<SwitchRespCodes> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
//
            }catch(Exception ex){
                this.binder.readBean(this.switchRespCodes);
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
            this.binder.readBean(this.switchRespCodes);
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);

        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.add(actions,1);
    }

    private void updateObject(SwitchRespCodes switchRespCodes){
        this.switchRespCodesImplementation.save(switchRespCodes);
        secLog(UserAction.EDIT,switchRespCodes);
    }

//    private void insertObject(NotificationsConfig notificationsConfig){
//        this.notificationsConfigImplementation.save(notificationsConfig);
//        secLog(UserAction.CREATE,notificationsConfig);
//    }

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

    public ConfigurableFilterDataProvider<SwitchRespCodes, Void,SwitchResponseCodesFilters> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<SwitchRespCodes, Void, SwitchResponseCodesFilters> dp) {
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