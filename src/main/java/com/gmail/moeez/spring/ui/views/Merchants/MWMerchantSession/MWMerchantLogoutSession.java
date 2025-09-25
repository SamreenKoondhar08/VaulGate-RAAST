package com.gmail.moeez.spring.ui.views.Merchants.MWMerchantSession;



import com.gmail.moeez.spring.Backend.Models.Merchants.MWMerchantSessionLog;
import com.gmail.moeez.spring.Backend.Models.Merchants.MerchantActivityLogout;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants.MWMerchantImplementations;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants.MerchantActivityLogoutImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.stream.Collectors;

public class MWMerchantLogoutSession extends Dialog {
    private MyLogger Logger = MyLogger.getLogger(MWMerchantLogoutSession.class);
    private Binder<MWMerchantSessionLog> binder = new Binder<>(MWMerchantSessionLog.class);
    private MWMerchantSessionLog mwMerchantSessionLog;

    private TextArea textArea = new TextArea();
    private FormLayout formLayout = new FormLayout();
    private Button save;
    private Button cancel;

    private MWMerchantImplementations mwMerchantImplementations;

    private MerchantActivityLogoutImplementation merchantActivityLogoutImplementation;


    private ConfigurableFilterDataProvider<MWMerchantSessionLog, Void, MWMerchantsSessionFilters> dp;

    private DetailsDrawer detailsDrawer;

    public MWMerchantLogoutSession(MWMerchantSessionLog mwMerchantSessionLog, MWMerchantImplementations merchantImplementations, MerchantActivityLogoutImplementation merchantActivityLogoutImplementation) {

        Logger.info("Logout user: " + mwMerchantSessionLog.getId() + "\n");

        this.mwMerchantSessionLog = mwMerchantSessionLog;
        this.mwMerchantImplementations = merchantImplementations;
        this.merchantActivityLogoutImplementation = merchantActivityLogoutImplementation;

        this.add(makeHeader());
        this.add(createContent());

        this.setHeight("300px");
        this.setWidth("400px");
        this.setCloseOnEsc(true);
        this.setCloseOnOutsideClick(false);
    }

    private Component makeHeader(){
        Button closeDialog = UIUtils.createTertiaryInlineButton(VaadinIcon.CLOSE);
        UIUtils.setTextColor("rgb(192, 38, 33)", closeDialog);
        UIUtils.setBorderRadius(BorderRadius.M, closeDialog);
        closeDialog.setHeight("2px");
        closeDialog.setWidth("2px");
        closeDialog.addClickListener(event -> {
            setOpened(false);
        });

        FlexBoxLayout boxLayout = new FlexBoxLayout(
                closeDialog,
                new H4(getTranslation("Logout.Message"))
        );
        boxLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        boxLayout.setAlignItems(FlexComponent.Alignment.CENTER);
        boxLayout.setFlexDirection(FlexDirection.COLUMN);
        boxLayout.setAlignSelf(FlexComponent.Alignment.START, closeDialog);
        boxLayout.setPadding(Vertical.S);

        return boxLayout;
    }

    private Component createContent(){
        initiateFormFields();
        initiateBinder();
        initiateForm();
        return this.formLayout;
    }

    private void initiateFormFields() {

        textArea.setPlaceholder(getTranslation("character.lenght"));
        textArea.setClearButtonVisible(true);
        textArea.setSizeFull();
        textArea.setMaxLength(200);
        textArea.setValueChangeMode(ValueChangeMode.EAGER);
        textArea.addValueChangeListener(event ->{
            cancel.setEnabled(true);

        });

    }

    private void initiateBinder(){

        this.binder.forField(textArea)
                .withValidator(text ->  text !=null && !text.equals(""), "Please enter reason")
                .bind(MWMerchantSessionLog::getReason, MWMerchantSessionLog::setReason);

        this.binder.readBean(this.mwMerchantSessionLog);
    }

    private void initiateForm(){
        this.formLayout.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
        this.formLayout.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("600px", 3,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("1024px", 3,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP));

        this.formLayout.addFormItem(textArea, getTranslation("MWCustomer.Reason"));


        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");

        // Added by hiba for disabling multiple clicks
        cancel.setEnabled(false);
        save.setDisableOnClick(true);
        save.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);
        ////

        save.addClickListener(e -> {
            try {
                Logger.info("The save button is pressed \n");
                if (this.binder.isValid()) {
                    this.binder.writeBean(this.mwMerchantSessionLog);
                    updateObjectUser(this.mwMerchantSessionLog);
                    this.setOpened(false);
                }
                else {
                    BinderValidationStatus<MWMerchantSessionLog> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }

            }catch(Exception ex){
                this.binder.readBean(this.mwMerchantSessionLog);
                presentUnsucessfulNotification(ex);
                this.Logger.error("Error save/Update in loggout: \n" + ExceptionUtils.getStackTrace(ex));
            }

            finally{
                save.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);

            }

        });
        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");
            this.binder.readBean(this.mwMerchantSessionLog);
            cancel.setEnabled(false);

        });


        //// Button bar

        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.formLayout.add(actions,3);
        UIUtils.setBackgroundColor("white", this);
    }

    private void updateObjectUser(MWMerchantSessionLog merchantSessionLog){

        try {

            merchantSessionLog.setExpired(true);

            MerchantActivityLogout merchantActivityLogout = new MerchantActivityLogout();
            merchantActivityLogout.setReason(merchantSessionLog.getReason());
            merchantActivityLogout.setMw_id(merchantSessionLog.getMerchant().getId());
            merchantActivityLogout.setMw_username(merchantSessionLog.getMerchant().getUsername());
            merchantActivityLogout.setMw_mobilenumber(merchantSessionLog.getMerchant().getMobilenumber());
            merchantActivityLogout.setUpdate_user((User) SpringVaadinSession.getCurrent().getAttribute("User"));
            merchantActivityLogout.setUpdated_Date(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));

            this.mwMerchantImplementations.save(merchantSessionLog);
            this.merchantActivityLogoutImplementation.save(merchantActivityLogout);

            Logger.info("Update Successful with id: " + merchantSessionLog.getId() + "\n");
            presentSuccessfulNotification();
            Logger.info("Customer Logout Activity Successfully Inserted : " + merchantActivityLogout.getId() + "\n");
            secLog(UserAction.UPDATE, merchantSessionLog );

            this.detailsDrawer.hide();
            this.dp.refreshAll();

        }catch(Exception e){
            this.Logger.error("Error Update: \n" + ExceptionUtils.getStackTrace(e));
            presentUnsucessfulNotification(e);
        }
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
        notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
        notification.setDuration(10000);
        notification.setText("Error: " + message.getCause());
        notification.setOpened(true);
    }

    public ConfigurableFilterDataProvider<MWMerchantSessionLog, Void, MWMerchantsSessionFilters> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<MWMerchantSessionLog, Void, MWMerchantsSessionFilters> dp) {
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

