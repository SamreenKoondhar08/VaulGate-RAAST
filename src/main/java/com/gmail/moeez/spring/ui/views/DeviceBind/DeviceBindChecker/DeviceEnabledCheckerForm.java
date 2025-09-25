package com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindChecker;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.MWCustConfig;
import com.gmail.moeez.spring.Backend.Models.MWCustConfigCategory;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerActivityLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.DeviceBindRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.MWCustomer.MWCustomerFilter;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.LocalDateTime;

public class DeviceEnabledCheckerForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(DeviceEnabledCheckerForm.class);
    private ConfigurableFilterDataProvider<DeviceBindMakerCheckerHistory, Void, DeviceBindCheckerFilter> dp = null;

    private Notification notification;
    private MWCustomerImplementation mwCustomerImplementation;
    private DeviceBindRepositoryImplementation deviceBindRepositoryImplementation;
    private CMSCustomerActivityLoggingImplementation cmsCustomerActivityLoggingImplementation;

    private Binder<DeviceBindMakerCheckerHistory> binder = new Binder<>(DeviceBindMakerCheckerHistory.class);
    private DetailsDrawer detailsDrawer;
    private MWCustomer mwCustomer;
    private DeviceBindMakerCheckerHistory deviceBindMakerCheckerHistory;

    private Button save;
    private Button cancel;

    private TextField customer = new TextField();
    private TextArea reason = new TextArea();
    private TextArea comment = new TextArea();
    private Checkbox enabled = new Checkbox();

//    private ComboBox<EnumCaptions.CMSCustomerStatus> deviceBindEnabledEnumComboBox = new ComboBox<>();

    private MWCustConfig mwCustConfig;

    public DeviceEnabledCheckerForm(DeviceBindMakerCheckerHistory deviceBindMakerCheckerHistory, DeviceBindRepositoryImplementation deviceBindRepositoryImplementation,MWCustomerImplementation mwCustomerImplementation, ConfigurableFilterDataProvider<DeviceBindMakerCheckerHistory, Void, DeviceBindCheckerFilter> dp,
                                    DetailsDrawer detailsDrawer, CMSCustomerActivityLoggingImplementation customerActivityLoggingImplementation
                            ) {
        this.deviceBindRepositoryImplementation = deviceBindRepositoryImplementation;
        this.mwCustomerImplementation =mwCustomerImplementation;
        this.deviceBindMakerCheckerHistory = this.deviceBindRepositoryImplementation.findByNumberChecker(deviceBindMakerCheckerHistory.getMobileNo());
//        this.mwCustomer = this.mwCustomerImplementation.findMWCustomerByMobileNumber(mwCustomer.getMobileNumber());
        this.cmsCustomerActivityLoggingImplementation=customerActivityLoggingImplementation;
        this.mwCustomer = this.mwCustomerImplementation.findMWCustomerByMobileNumber(deviceBindMakerCheckerHistory.getMobileNo());

//        try {
//            this.mwCustConfig = this.mwCustomerImplementation.findByCategoryAndCustomertype(MWCustConfigCategory.MAX_LOGIN_ATTEMPTS, EnumCaptions.CustomerTypeEnum.Customer.getKey());
//        }catch(Exception ex){
//            Logger.error("Error while fetching customer conifg : "+ ExceptionUtils.getStackTrace(ex));
//        }

        this.dp = dp;

        this.detailsDrawer = detailsDrawer;
        this.notification = new Notification();

        initiateFormFields();
//        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields() {

//        this.deviceBindEnabledEnumComboBox.setItems(EnumCaptions.CMSCustomerStatus.listOfValues());
//        this.deviceBindEnabledEnumComboBox.setItemLabelGenerator(identificationTypeEnum -> getTranslation(identificationTypeEnum.getName()));
//        this.deviceBindEnabledEnumComboBox.setClearButtonVisible(true);
//        this.deviceBindEnabledEnumComboBox.setPlaceholder(getTranslation("MWCustomer.status"));
//        this.mwCustomer.getDeviceBindEnabled();

        this.enabled.setLabel(getTranslation("DeviceBind.Enabled"));
        this.enabled.setReadOnly(true);
        this.enabled.setValue(deviceBindMakerCheckerHistory.getDeviceBindCheck()); // Set initial state to checked

//        this.deviceBindEnabledEnumComboBox.addValueChangeListener(event->{
//            cancel.setEnabled(true);
//        });

        this.customer.setPlaceholder(getTranslation("MWCustomer.mobileNumber"));
        this.customer.setReadOnly(true);
        this.customer.setValue(deviceBindMakerCheckerHistory.getMobileNo());

        this.reason.setLabel(getTranslation("SmsOTPLogs.Reason"));
        reason.setPlaceholder(getTranslation("character.lenght"));
        this.reason.setSizeFull();
        this.reason.setClearButtonVisible(true);
        this.reason.setMaxLength(200);
        this.reason.setReadOnly(true);
        String reason = deviceBindMakerCheckerHistory.getReason();
        this.reason.setValue(reason != null && !reason.isEmpty() ? reason : "N/A");

//        this.reason.setValue(deviceBindMakerCheckerHistory.getReason() ? deviceBindMakerCheckerHistory.getReason() : "N/A");

        comment.setPlaceholder(getTranslation("KYCMonitoring.UpdateComments"));
        this.comment.setSizeFull();
        this.comment.setClearButtonVisible(true);
        this.comment.setMaxLength(200);



//        this.reason.setValueChangeMode(ValueChangeMode.EAGER);
//        this.reason.addValueChangeListener(event ->{
//
//            cancel.setEnabled(true);
//        });


    }

//    private void initiateBinder() {
//
//        this.binder.forField(deviceBindEnabledEnumComboBox)
//                .withValidator(field -> field != null && field.getKey() != null && !field.getKey().equals(""), "Kindly provide customer status ")
//                .bind(entity -> EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getDeviceBindEnabled())
//                        , (entity, field) -> entity.setStatus(field != null ? field.getKey() : ""));
//
//        this.binder.forField(customer)
//                .withValidator(field -> field != null && !field.equals(""),"kindly provide mobile number")
//                .bind(MWCustomer::getMobileNumber,MWCustomer::setMobileNumber);
//
//
//        this.binder.forField(reason)
//                .withValidator(field -> field != null && !field.equals(""),"Please enter reason")
//                .bind(MWCustomer::getReason,MWCustomer::setReason);
//
//
//        this.binder.readBean(this.mwCustomer);
//    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 2, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4, ResponsiveStep.LabelsPosition.TOP));

        this.addFormItem(customer, getTranslation("MWCustomer.mobileNumber"));
        this.addFormItem(enabled, getTranslation("MWCustomer.enabled"));
        this.addFormItem(reason, getTranslation("MWCustomer.Reason"));
        this.addFormItem(comment, getTranslation("KYCMonitoring.UpdateComments"));

        save = UIUtils.createPrimaryButton(getTranslation("DeviceBind.Approve"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createContrastPrimaryButton(getTranslation("DeviceBind.Reject"));
        cancel.addClassName("custom-secondary-button");
        save.setDisableOnClick(true);

        save.addClickListener(e -> {
            try {
                this.deviceBindMakerCheckerHistory.setDeviceBindCheck(this.enabled.getValue());
                //Muhammad Hamza added: SetCheckStatus = 2 for Approve
                //
                this.deviceBindMakerCheckerHistory.setCheckerstatus("2");
                this.deviceBindMakerCheckerHistory.setCheckerusername(((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());
                this.deviceBindMakerCheckerHistory.setCheck_time(LocalDateTime.now());
                this.deviceBindMakerCheckerHistory.setComment(this.comment.getValue());
                this.mwCustomer.setDeviceBindEnabled(false);
                // Additional logic to handle successful save if needed
                this.deviceBindRepositoryImplementation.save(this.deviceBindMakerCheckerHistory);
                System.out.println("this.mwCustomer" + this.mwCustomer);
                this.mwCustomerImplementation.save(this.mwCustomer);
                presentSuccessfulNotification("Device Unbind request approved successfully "  + "\n");
                this.detailsDrawer.hide();
                this.dp.refreshAll();

            } catch (Exception ex) {
                Logger.error("Error while saving deviceBindMakerCheckerHistory", ex);
                ex.printStackTrace();


                // Handle the error, maybe re-enable the button or show a notification
            } finally {
//               this.deviceBindRepositoryImplementation.save(deviceBindMakerCheckerHistory);
                Logger.info("Device Unbind request finally added ..");
              save.setEnabled(true);
            }
        });

        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed");
            this.deviceBindMakerCheckerHistory.setDeviceBindCheck(this.enabled.getValue());
            this.deviceBindMakerCheckerHistory.setCheckerstatus("1");
            this.deviceBindMakerCheckerHistory.setCheckerusername(((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());
            this.deviceBindMakerCheckerHistory.setCheck_time(LocalDateTime.now());
            this.deviceBindMakerCheckerHistory.setComment(this.comment.getValue());
            this.deviceBindRepositoryImplementation.save(this.deviceBindMakerCheckerHistory);
            presentSuccessfulNotification("Request Rejected"  + "\n");
            this.detailsDrawer.hide();
            this.dp.refreshAll();

            // Add reset logic here if needed
            // this.binder.readBean(this.mwCustomer);
            // cancel.setEnabled(false);
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.add(actions, 1);
    }
//    private void updateObject(MWCustomer mwCustomer){
//
//
////        mrmMerchant.setLastUpdateUser(((User) SpringVaadinSession.getCurrent().getAttribute("User")));
////        mrmMerchant.setLastUpdateDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddhhmmss")));
//
//
//        if(deviceBindEnabledEnumComboBox.getValue() != null && deviceBindEnabledEnumComboBox.getValue().getKey() != null
//                && deviceBindEnabledEnumComboBox.getValue().getKey().equals(EnumCaptions.CMSCustomerStatus.ACTIVE.getKey())){
//            mwCustomer.setRemainingLoginAttempts(mwCustConfig != null && mwCustConfig.getFailloginattempts() != null ? mwCustConfig.getFailloginattempts() : "3");
//        }
//
//
//
//        ////////////////////////// Babar Added on 14/9/2022 //////////////////////////////
//
//
//        MWCustomer mwCustomer1 = this.mwCustomerImplementation.findThroughIdValue(mwCustomer.getId());
//
//
//        if(mwCustomer1.getStatus().equals(mwCustomer.getStatus())){
//
//            presentSuccessfulNotification("Cannot change status , the status is : " + getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(mwCustomer1.getStatus()).getName()));
//            Logger.info("Cannot change status , the status is : " + getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(mwCustomer1.getStatus()).getName()) + " \n");
//
//        }
//
//        else {
//
//
//            CustomerActivityLogging customerActivityLogging = new CustomerActivityLogging();
//            customerActivityLogging.setNewStatus(mwCustomer.getStatus());
//            customerActivityLogging.setOldStatus(mwCustomer1.getStatus());
//            customerActivityLogging.setUpdate_user((User) SpringVaadinSession.getCurrent().getAttribute("User"));
//            customerActivityLogging.setUpdated_Date(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));
//            customerActivityLogging.setReason(mwCustomer.getReason());
//            customerActivityLogging.setMw_username(mwCustomer.getUsername());
//            customerActivityLogging.setMw_mobile_number(mwCustomer.getMobileNumber());
//
//            this.mwCustomerImplementation.save(mwCustomer);
//            this.cmsCustomerActivityLoggingImplementation.save(customerActivityLogging);
//
//            Logger.info("Customer status updated as "+ deviceBindEnabledEnumComboBox.getValue() + "\n");
//            secLog(UserAction.UPDATE, mwCustomer);
//
//            if(this.dp != null){
//                this.dp.refreshAll();
//            }
//            presentSuccessfulNotification("Customer status updated Successful as: " + deviceBindEnabledEnumComboBox.getValue() + "\n");
//            this.detailsDrawer.hide();
//
//        }
//
//        ////////////////////////// Babar Added on 14/9/2022 //////////////////////////////
//
//    }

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
