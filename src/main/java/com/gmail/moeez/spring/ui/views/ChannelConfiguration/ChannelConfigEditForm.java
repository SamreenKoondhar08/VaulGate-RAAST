package com.gmail.moeez.spring.ui.views.ChannelConfiguration;


import com.gmail.moeez.spring.Backend.Models.Channel.ChannelLogging;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Channel.ChannelLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by Dawood on 3/2/2020.
 */
public class ChannelConfigEditForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(ChannelConfigEditForm.class);
    private Notification notification;
    private ChannelUIImplementation channelUIImplementation;


    ///////////////////////////////////////

    private ChannelLoggingImplementation channelLoggingImplementation;

    ///////////////////////////////////////

    private ConfigurableFilterDataProvider<ChannelUI,Void,ChannelConfigurationFilter> dp;

    private Binder<ChannelUI> binder = new Binder<>(ChannelUI.class);
    private ChannelUI channelUI;
    private Integer PageSize = 10;


    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    private Button save;
    private Button cancel;



    private TextField  ip = new TextField();
    private TextField  port = new TextField();

    String PATTERN = "^((0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)\\.){3}(0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)$";


    public ChannelConfigEditForm(ChannelUI channelUI, ChannelUIImplementation channelUIImplementation, ChannelLoggingImplementation channelLoggingImplementation) {
        this.channelUIImplementation = channelUIImplementation;
        this.channelUI = channelUI;
        this.hasId = this.channelUI.getId() != null ? true : false;
        this.notification = new Notification();
        this.channelLoggingImplementation=channelLoggingImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        ip.setRequired(true);
        ip.setClearButtonVisible(true);
        ip.setPlaceholder(getTranslation("ChannelConfiguration.Ip"));
//        ip.setValueChangeMode(ValueChangeMode.EAGER);
//        ip.addValueChangeListener(event ->{
//            cancel.setEnabled(true);
//        });


        port.setRequired(true);
        port.setRequired(true);
        port.setClearButtonVisible(true);
        port.setPlaceholder(getTranslation("ChannelConfiguration.Port"));
    //    port.setValueChangeMode(ValueChangeMode.EAGER);
//        port.addValueChangeListener(event ->{
//            cancel.setEnabled(true);
//        });


    }

    private void initiateBinder(){


        ////////////////// Babar Added om 26/9/2022 ////////////////////

        this.binder.forField(ip)
                .withValidator(channelIp -> channelIp != null && !channelIp.equals("") ,"Kindly provide channel ip ")
                .withValidator(channelIp -> channelIp.matches(PATTERN),"Invalid ip pattern")
                .bind(ChannelUI::getIp, ChannelUI::setIp);


        this.binder.forField(port)
                .withValidator(channelPort -> channelPort != null && !channelPort.equals(""),"Kindly provide channel port ")
                .bind(ChannelUI::getPort, ChannelUI::setPort);

        ////////////////// Babar Added om 26/9/2022 ////////////////////



        this.binder.readBean(this.channelUI);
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

          this.addFormItem(ip, getTranslation("ChannelConfiguration.Ip"));
          this.addFormItem(port, getTranslation("ChannelConfiguration.Port"));


        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");

        // Added by hiba for disabling multiple clicks

        save.setDisableOnClick(true);
        save.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);
        ////

        save.addClickListener(e ->
        {

            try {
                Logger.info("The save button is pressed \n");
                if (this.binder.isValid()) {
                    this.binder.writeBean(this.channelUI);


                    if(hasId) {
                        updateObject(this.channelUI);
                    }

                    Logger.info("Save/Update Successful with channel IP: " + ip.getValue()+" channel port: " + port.getValue() + "\n");
                    presentSuccessfulNotification("The Record has been saved successfully");
                    detailsDrawer.hide();
                    this.dp.refreshAll();
                }
                else {
                    BinderValidationStatus<ChannelUI> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
                Thread.sleep(3000);

            }catch(Exception ex){
                this.binder.readBean(this.channelUI);
                presentUnsucessfulNotification(ex);
                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));

            }

            finally{
                save.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
               // cancel.setEnabled(true);

            }

        });
        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");
            this.binder.readBean(this.channelUI);

        });

        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        this.addFormItem(actions,"");
    }

    private void onBeforeSave() {
        this.channelUI.setConnectionStatus("0");
        this.channelUI.setProcessingStatus("0");
        this.channelUI.setProtocolName(this.channelUI.getProtocolName() + "Protocol");
        this.channelUI.setEncodingConverter(this.channelUI.getEncodingConverter());

        if (this.channelUI.getHeaderLength() == null) {
            this.channelUI.setHeaderLength(0);
        }
        if (this.channelUI.getTimeOut() == null) {
            this.channelUI.setTimeOut("0");
        }
    }

    private void updateObject(ChannelUI channelUI){

        ChannelUI channelUI1 = this.channelUIImplementation.findById(channelUI.getId());

        ChannelLogging channelLogging = new ChannelLogging();
        channelLogging.setOldIp(channelUI1.getIp());
        channelLogging.setOldPort(channelUI1.getPort());
        channelLogging.setNewIp(channelUI.getIp());
        channelLogging.setNewPort(channelUI.getPort());
        channelLogging.setChannelId(channelUI.getChannelId());
        channelLogging.setUpdate_user((User) SpringVaadinSession.getCurrent().getAttribute("User"));
        channelLogging.setUpdateDateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));

        this.channelUIImplementation.save(channelUI);

        this.channelLoggingImplementation.save(channelLogging);

        secLog(UserAction.EDIT,channelUI);

    }

//    private void insertObject(ChannelUI channelUI){
//        this.channelUIImplementation.save(channelUI);
//        secLog(UserAction.CREATE,channelUI);
//    }

//    private DataProvider getTransactionCodes(){
//        return (new TransactionCodeDataProvider(this.transactionCodeImplementation)).getDataProvider();
//    }
//
//    private DataProvider getChannelIp(){
//        return (new ChannelParamsDataProvider(this.channelParamsImplementation)).getDataProvider();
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

//    private void setIpAssigned(ChannelParams channelParams){
//        channelParams.setIsAssigned("1");
//        this.channelParamsImplementation.save(channelParams);
//    }

    public ConfigurableFilterDataProvider<ChannelUI, Void, ChannelConfigurationFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<ChannelUI, Void, ChannelConfigurationFilter> dp) {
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
