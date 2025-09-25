package com.gmail.moeez.spring.ui.views.MWCustomer;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.CustomerActivityLogging;
import com.gmail.moeez.spring.Backend.Models.MWCustConfig;
import com.gmail.moeez.spring.Backend.Models.MWCustConfigCategory;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerActivityLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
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
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.stream.Collectors;

public class CustomerStatusForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(CustomerStatusForm.class);
    private ConfigurableFilterDataProvider<MWCustomer, Void, MWCustomerFilter> dp = null;

    private Notification notification;
    private MWCustomerImplementation mwCustomerImplementation;
    private CMSCustomerActivityLoggingImplementation cmsCustomerActivityLoggingImplementation;

    private Binder<MWCustomer> binder = new Binder<>(MWCustomer.class);
    private DetailsDrawer detailsDrawer;
    private MWCustomer mwCustomer;

    private Button save;
    private Button cancel;

    private TextField customer = new TextField();
    private TextArea reason = new TextArea();

    private ComboBox<EnumCaptions.CMSCustomerStatus> mwCustomerStatusEnumComboBox = new ComboBox<>();

    private MWCustConfig mwCustConfig;

    public CustomerStatusForm(MWCustomerSearchEntity mwCustomer, MWCustomerImplementation mwCustomerImplementation, ConfigurableFilterDataProvider<MWCustomer, Void, MWCustomerFilter> dp,
                              DetailsDrawer detailsDrawer,CMSCustomerActivityLoggingImplementation cmsCustomerActivityLoggingImplementation
                            ) {
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.mwCustomer = this.mwCustomerImplementation.findMWCustomerByMobileNumber(mwCustomer.getMobileNumber());


        try {
            this.mwCustConfig = this.mwCustomerImplementation.findByCategoryAndCustomertype(MWCustConfigCategory.MAX_LOGIN_ATTEMPTS, EnumCaptions.CustomerTypeEnum.Customer.getKey());
        }catch(Exception ex){
            Logger.error("Error while fetching customer conifg : "+ ExceptionUtils.getStackTrace(ex));
        }

        this.dp = dp;

        this.detailsDrawer = detailsDrawer;
        this.cmsCustomerActivityLoggingImplementation=cmsCustomerActivityLoggingImplementation;
//        this.hasId = this.linkedAccount.getId() != null ? true : false;
        this.notification = new Notification();

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields() {

        reason.setPlaceholder(getTranslation("character.lenght"));
        this.reason.setSizeFull();
        this.reason.setClearButtonVisible(true);
        this.reason.setMaxLength(200);



        this.mwCustomerStatusEnumComboBox.setItems(EnumCaptions.CMSCustomerStatus.listOfValues());
        this.mwCustomerStatusEnumComboBox.setItemLabelGenerator(identificationTypeEnum -> getTranslation(identificationTypeEnum.getName()));
        this.mwCustomerStatusEnumComboBox.setClearButtonVisible(true);
        this.mwCustomerStatusEnumComboBox.setPlaceholder(getTranslation("MWCustomer.status"));

        this.customer.setPlaceholder(getTranslation("MWCustomer.mobileNumber"));
        this.customer.setReadOnly(true);


    }

    private void initiateBinder() {

        this.binder.forField(mwCustomerStatusEnumComboBox)
                .withValidator(field -> field != null && field.getKey() != null && !field.getKey().equals(""), "Kindly provide customer status ")
                .bind(entity -> EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getStatus())
                        , (entity, field) -> entity.setStatus(field != null ? field.getKey() : ""));

        this.binder.forField(customer)
                .withValidator(field -> field != null && !field.equals(""),"kindly provide mobile number")
                .bind(MWCustomer::getMobileNumber,MWCustomer::setMobileNumber);


        this.binder.forField(reason)
                .withValidator(field -> field != null && !field.equals(""),"Please enter reason")
                .bind(MWCustomer::getReason,MWCustomer::setReason);


        this.binder.readBean(this.mwCustomer);
    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 2,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4,
                        ResponsiveStep.LabelsPosition.TOP));

        this.addFormItem(customer,getTranslation("MWCustomer.mobileNumber"));
        this.addFormItem(mwCustomerStatusEnumComboBox, getTranslation("MWCustomer.status"));
        this.addFormItem(reason, getTranslation("MWCustomer.Reason"));


        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createContrastPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        save.setDisableOnClick(true);
        // Added by hiba for disabling multiple clicks
//        cancel.setEnabled(false);
        save.setDisableOnClick(true);
//        save.getElement().executeJs(
//                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);
        ////


        save.addClickListener(e ->
        {
            try {
//                Logger.info("The save button is pressed");
                if (this.binder.isValid()) {
                    this.binder.writeBean(this.mwCustomer);
                    if(this.mwCustomer.getId() != null) {
                        updateObject(this.mwCustomer);
                    }
//                    Logger.info("Customer status update Successful with customer: " + this.mwCustomer.getMobileNumber());
//                    if(this.dp != null){
//                        this.dp.refreshAll();
//                    }
//                    presentSuccessfulNotification("Customer status update Successful with customer: " + mwCustomer.getMobileNumber());
//                    this.detailsDrawer.hide();

                } else {
                    BinderValidationStatus<MWCustomer> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
//
            } catch (Exception ex) {
                this.binder.readBean(this.mwCustomer);
                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
                presentUnsucessfulNotification(ex);
//                ex.printStackTrace();
            }


//            finally{
                   save.setEnabled(true);
//                    cancel.getElement().executeJs("this.disabled = false");
//                    cancel.setEnabled(true);
//
//                }
//                ////




        });
        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");
            this.binder.readBean(this.mwCustomer);
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.add(actions, 1);
    }

    private void updateObject(MWCustomer mwCustomer){
//        mrmMerchant.setLastUpdateUser(((User) SpringVaadinSession.getCurrent().getAttribute("User")));
//        mrmMerchant.setLastUpdateDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddhhmmss")));

        if(mwCustomerStatusEnumComboBox.getValue() != null && mwCustomerStatusEnumComboBox.getValue().getKey() != null
                && mwCustomerStatusEnumComboBox.getValue().getKey().equals(EnumCaptions.CMSCustomerStatus.ACTIVE.getKey())){
            mwCustomer.setRemainingLoginAttempts(mwCustConfig != null && mwCustConfig.getFailloginattempts() != null ? mwCustConfig.getFailloginattempts() : "3");
        }

//        this.mwCustomerImplementation.save(mwCustomer);
//        secLog(UserAction.UPDATE, mwCustomer);



        ////////////////////////// Babar Added on 10/10/2022 //////////////////////////////


        MWCustomer mwCustomer1 = this.mwCustomerImplementation.findThroughIdValue(mwCustomer.getId());


        if(mwCustomer1.getStatus().equals(mwCustomer.getStatus())){

            presentSuccessfulNotification("Cannot change status , the status is : " + getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(mwCustomer1.getStatus()).getName()));
            Logger.info("Cannot change status , the status is : " + getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(mwCustomer1.getStatus()).getName()) + " \n");

        }

        else {

            CustomerActivityLogging customerActivityLogging = new CustomerActivityLogging();
            customerActivityLogging.setNewStatus(mwCustomer.getStatus());
            customerActivityLogging.setOldStatus(mwCustomer1.getStatus());
            customerActivityLogging.setUpdate_user((User) SpringVaadinSession.getCurrent().getAttribute("User"));
            customerActivityLogging.setUpdated_Date(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));
            customerActivityLogging.setReason(mwCustomer.getReason());
            customerActivityLogging.setMw_username(mwCustomer.getUsername());
            customerActivityLogging.setMw_mobile_number(mwCustomer.getMobileNumber());

            this.mwCustomerImplementation.save(mwCustomer);
            this.cmsCustomerActivityLoggingImplementation.save(customerActivityLogging);

            Logger.info("Customer status updated as "+ mwCustomerStatusEnumComboBox.getValue() + "\n");
            secLog(UserAction.UPDATE, mwCustomer);

            if(this.dp != null){
                this.dp.refreshAll();
            }
            presentSuccessfulNotification("Customer status updated Successful as: " + mwCustomerStatusEnumComboBox.getValue() + "\n");
            this.detailsDrawer.hide();

        }

        ////////////////////////// Babar Added on 10/10/2022 //////////////////////////////




    }

    private void presentSuccessfulNotification(String message) {
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_START);
        notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        notification.setDuration(10000);
        notification.setText(message);
        notification.setOpened(true);
    }

    private void presentUnsucessfulNotification(Exception message) {
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_END);
        notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        notification.setDuration(10000);
        notification.setText("Error: " + message.getCause().getMessage());
        notification.setOpened(true);
    }

    public DetailsDrawer getDetailsDrawer() {
        return detailsDrawer;
    }

    public void setDetailsDrawer(DetailsDrawer detailsDrawer) {
        this.detailsDrawer = detailsDrawer;
    }

    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}
