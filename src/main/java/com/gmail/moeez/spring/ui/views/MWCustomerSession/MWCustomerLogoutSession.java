package com.gmail.moeez.spring.ui.views.MWCustomerSession;



import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSessionLog;
import com.gmail.moeez.spring.Backend.Models.CustomerActivityLogout;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerActivityLogoutImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerSessionImplementation;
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

public class MWCustomerLogoutSession extends Dialog {
    private MyLogger Logger = MyLogger.getLogger(MWCustomerLogoutSession.class);
    private Binder<MWCustomerSessionLog> binder = new Binder<>(MWCustomerSessionLog.class);
    private MWCustomerSessionLog mwCustomerSessionLog;

    private TextArea textArea = new TextArea();
    private FormLayout formLayout = new FormLayout();
    private Button save;
    private Button cancel;

    private CMSCustomerSessionImplementation cmsCustomerSessionImplementation;
    private CMSCustomerActivityLogoutImplementation cmsCustomerActivityLogoutImplementation;

    private ConfigurableFilterDataProvider<MWCustomerLogoutSession,Void, MWCustomerSessionFilters> dp;
    private DetailsDrawer detailsDrawer;

    public MWCustomerLogoutSession(MWCustomerSessionLog mwCustomerSessionLog, CMSCustomerSessionImplementation cmsCustomerSessionImplementation, CMSCustomerActivityLogoutImplementation cmsCustomerActivityLogoutImplementation) {
        Logger.info("Logout user: " + mwCustomerSessionLog.getId() + "\n");

        this.mwCustomerSessionLog = mwCustomerSessionLog;
        this.cmsCustomerSessionImplementation = cmsCustomerSessionImplementation;
        this.cmsCustomerActivityLogoutImplementation = cmsCustomerActivityLogoutImplementation;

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
                .bind(MWCustomerSessionLog::getReason, MWCustomerSessionLog::setReason);

        this.binder.readBean(this.mwCustomerSessionLog);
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
                    this.binder.writeBean(this.mwCustomerSessionLog);
                    updateObjectUser(this.mwCustomerSessionLog);
                    this.setOpened(false);
                }
                else {
                    BinderValidationStatus<MWCustomerSessionLog> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
                Thread.sleep(3000);

            }catch(Exception ex){
                this.binder.readBean(this.mwCustomerSessionLog);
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
            this.binder.readBean(this.mwCustomerSessionLog);
            cancel.setEnabled(false);
        });


        //// Button bar

        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.formLayout.add(actions,3);
        UIUtils.setBackgroundColor("white", this);
    }

    private void updateObjectUser(MWCustomerSessionLog mwCustomerSessionLog){

        try {

            mwCustomerSessionLog.setExpired(true);

            CustomerActivityLogout customerActivityLogout = new CustomerActivityLogout();
            customerActivityLogout.setReason(mwCustomerSessionLog.getReason());
            customerActivityLogout.setMw_id(mwCustomerSessionLog.getMwCustomerSearchEntity().getId());
            customerActivityLogout.setMw_username(mwCustomerSessionLog.getMwCustomerSearchEntity().getUsername());
            customerActivityLogout.setMw_mobilenumber(mwCustomerSessionLog.getMwCustomerSearchEntity().getMobileNumber());
            customerActivityLogout.setUpdate_user((User) SpringVaadinSession.getCurrent().getAttribute("User"));
            customerActivityLogout.setUpdated_Date(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));

            this.cmsCustomerSessionImplementation.save(mwCustomerSessionLog);
            this.cmsCustomerActivityLogoutImplementation.save(customerActivityLogout);

            Logger.info("Update Successful with id: " + this.mwCustomerSessionLog.getId()+ "\n");
            presentSuccessfulNotification();
            Logger.info("Customer Logout Activity Successfully Inserted : " + customerActivityLogout.getId() + "\n");
            secLog(UserAction.UPDATE, mwCustomerSessionLog );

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

    public ConfigurableFilterDataProvider<MWCustomerLogoutSession, Void, MWCustomerSessionFilters> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<MWCustomerLogoutSession, Void, MWCustomerSessionFilters> dp) {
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

