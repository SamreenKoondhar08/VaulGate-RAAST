//package com.gmail.moeez.spring.ui.views.ChannelConfiguration;
//
//import com.gmail.moeez.spring.Backend.GeneralDataProviders.ChannelParamsDataProvider;
//import com.gmail.moeez.spring.Backend.GeneralDataProviders.TransactionCodeDataProvider;
//import com.gmail.moeez.spring.Backend.Models.Channel.ChannelParams;
//import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
//import com.gmail.moeez.spring.Backend.Models.User.UserAction;
//import com.gmail.moeez.spring.Backend.RepositoryImplementations.Channel.ChannelParamsImplementation;
//import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
//import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
//import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionCodeImplementation;
//import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
//import com.gmail.moeez.spring.services.EnumCaptions;
//import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
//import com.gmail.moeez.spring.ui.util.LumoStyles;
//import com.gmail.moeez.spring.ui.util.UIUtils;
//import com.vaadin.flow.component.button.Button;
//import com.vaadin.flow.component.combobox.ComboBox;
//import com.vaadin.flow.component.formlayout.FormLayout;
//import com.vaadin.flow.component.notification.Notification;
//import com.vaadin.flow.component.notification.NotificationVariant;
//import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
//import com.vaadin.flow.component.textfield.TextField;
//import com.vaadin.flow.data.binder.Binder;
//import com.vaadin.flow.data.binder.BinderValidationStatus;
//import com.vaadin.flow.data.binder.BindingValidationStatus;
//import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
//import com.vaadin.flow.data.provider.DataProvider;
//import com.vaadin.flow.spring.SpringVaadinSession;
//import org.apache.commons.lang3.exception.ExceptionUtils;
//
//import java.util.Optional;
//import java.util.stream.Collectors;
//
///**
// * Created by Dawood on 3/2/2020.
// */
//public class ChannelConfigurationAddEditForm_Old extends FormLayout {
//
//    private MyLogger Logger = MyLogger.getLogger(ChannelConfigurationAddEditForm_Old.class);
//    private Notification notification;
//    private ChannelUIImplementation channelUIImplementation;
//    private ConfigurableFilterDataProvider<ChannelUI,Void, ChannelConfigurationFilter> dp;
//
//    private TransactionCodeImplementation transactionCodeImplementation;
//    private ChannelParamsImplementation channelParamsImplementation;
//
//    private Binder<ChannelUI> binder = new Binder<>(ChannelUI.class);
//    private ChannelUI channelUI;
//    private Integer PageSize = 10;
//
//
//    private DetailsDrawer detailsDrawer;
//    private Boolean hasId;
//
//    private Button save;
//    private Button cancel;
//
//    TextField institutionId = new TextField();
//    TextField channelName = new TextField();
//    TextField channelID = new TextField();
//
//    private TextField timeout = new TextField();
//
//    private TextField protocolclass = new TextField();
//    private TextField ioFilter = new TextField();
//
//    private TextField keepAlive = new TextField();
//    private TextField tpduHeaderLength = new TextField();
//    private TextField messageHeaderLength = new TextField();
//    private TextField bin = new TextField();
//
//
//
//    ///// Channel Type //////
//
//    private ComboBox<EnumCaptions.ChannelTypeEnum> channelTypes = new ComboBox();
//
//    ///// ip, bind from db ////
//
//    private ComboBox<ChannelParams> ip = new ComboBox();
//    private ComboBox<EnumCaptions.ChannelNetworkTypeEnum> networkType = new ComboBox();
//    private ComboBox<EnumCaptions.ChannelProtocolEnum> protocols = new ComboBox();
//    private ComboBox<EnumCaptions.ChannelMethodEnum> method = new ComboBox();
//    private ComboBox<EnumCaptions.EndPointEnum> endpoint = new ComboBox();
//    private ComboBox<EnumCaptions.YesNoEnum> macEnable = new ComboBox();
//    private ComboBox<EnumCaptions.YesNoEnum> pinEnable = new ComboBox();
//
//
//    private ComboBox<EnumCaptions.HsmTypeEnum> hsmType = new ComboBox();
//    private ComboBox<EnumCaptions.OriginatorChannelIDEnum> originatorChannelId = new ComboBox();
//
//    private ComboBox<EnumCaptions.MessageInterfaceTypeEnum> messageType = new ComboBox<>();
//
//    public ChannelConfigurationAddEditForm_Old(ChannelUI channelUI, ChannelUIImplementation channelUIImplementation, ChannelParamsImplementation channelParamsImplementation) {
//        this.channelUIImplementation = channelUIImplementation;
//        this.channelParamsImplementation = channelParamsImplementation;
//        this.channelUI = channelUI;
//        this.hasId = this.channelUI.getId() != null ? true : false;
//        this.notification = new Notification();
//
//        initiateFormFields();
//        initiateBinder();
//        initiateForm();
//    }
//
//    private void initiateFormFields(){
//        channelID.setRequired(true);
//        channelName.setRequired(true);
//        channelTypes.setRequired(true);
//        ip.setRequired(true);
//        networkType.setRequired(true);
//        method.setRequired(true);
//
//        this.protocols.setDataProvider(DataProvider.ofCollection(EnumCaptions.ChannelProtocolEnum.listOfValues()));
//        this.protocols.setItemLabelGenerator(channelProtocolEnum -> getTranslation(channelProtocolEnum.getName()));
//        this.protocols.setClearButtonVisible(true);
//        this.protocols.setPlaceholder(getTranslation("ChannelConfiguration.Protocols"));
//
//        this.macEnable.setDataProvider(DataProvider.ofCollection(EnumCaptions.YesNoEnum.listOfValues()));
//        this.macEnable.setItemLabelGenerator(macEnableEnum -> getTranslation(macEnableEnum.getName()));
//        this.macEnable.setClearButtonVisible(true);
//        this.macEnable.setPlaceholder(getTranslation("ChannelConfiguration.macEnable"));
//
//
//        this.pinEnable.setDataProvider(DataProvider.ofCollection(EnumCaptions.YesNoEnum.listOfValues()));
//        this.pinEnable.setItemLabelGenerator(pinEnableEnum -> getTranslation(pinEnableEnum.getName()));
//        this.pinEnable.setClearButtonVisible(true);
//        this.pinEnable.setPlaceholder(getTranslation("ChannelConfiguration.pinEnable"));
//
//        this.channelTypes.setDataProvider(DataProvider.ofCollection(EnumCaptions.ChannelTypeEnum.listOfValues()));
//        this.channelTypes.setItemLabelGenerator(channelProtocolEnum -> getTranslation(channelProtocolEnum.getName()));
//        this.channelTypes.setClearButtonVisible(true);
//        this.channelTypes.setPlaceholder(getTranslation("ChannelConfiguration.ChannelType"));
//
//        this.networkType.setDataProvider(DataProvider.ofCollection(EnumCaptions.ChannelNetworkTypeEnum.listOfValues()));
//        this.networkType.setItemLabelGenerator(channelNetworkTypeEnum -> getTranslation(channelNetworkTypeEnum.getName()));
//        this.networkType.setClearButtonVisible(true);
//        this.networkType.setPlaceholder(getTranslation("ChannelConfiguration.NetworkType"));
//
//
//        this.method.setDataProvider(DataProvider.ofCollection(EnumCaptions.ChannelMethodEnum.listOfValues()));
//        this.method.setItemLabelGenerator(channelMethodEnum -> getTranslation(channelMethodEnum.getName()));
//        this.method.setClearButtonVisible(true);
//        this.method.setPlaceholder(getTranslation("ChannelConfiguration.Method"));
//
//        this.hsmType.setDataProvider(DataProvider.ofCollection(EnumCaptions.HsmTypeEnum.listOfValues()));
//        this.hsmType.setItemLabelGenerator(hsmTypeEnum -> getTranslation(hsmTypeEnum.getName()));
//        this.hsmType.setClearButtonVisible(true);
//        this.hsmType.setPlaceholder(getTranslation("ChannelConfiguration.HsmType"));
//
//
//        this.endpoint.setDataProvider(DataProvider.ofCollection(EnumCaptions.EndPointEnum.listOfValues()));
//        this.endpoint.setItemLabelGenerator(endPointEnum -> getTranslation(endPointEnum.getName()));
//        this.endpoint.setClearButtonVisible(true);
//        this.endpoint.setPlaceholder(getTranslation("ChannelConfiguration.endPoint"));
//
//        this.originatorChannelId.setDataProvider(DataProvider.ofCollection(EnumCaptions.OriginatorChannelIDEnum.listOfValues()));
//        this.originatorChannelId.setItemLabelGenerator(originatorChannelId -> getTranslation(originatorChannelId.getName()));
//        this.originatorChannelId.setClearButtonVisible(true);
//        this.originatorChannelId.setPlaceholder(getTranslation("ChannelConfiguration.OriginatorChannelId"));
//
//        this.messageType.setDataProvider(DataProvider.ofCollection(EnumCaptions.MessageInterfaceTypeEnum.listOfValues()));
//        this.messageType.setItemLabelGenerator(messageType -> getTranslation(messageType.getName()));
//        this.messageType.setClearButtonVisible(true);
//        this.messageType.setPlaceholder(getTranslation("ChannelConfiguration.MessageType"));
//
////        transactions.setPageSize(this.PageSize);
////        transactions.setWidth("100%");
////        transactions.setDataProvider(getTransactionCodes());
////        transactions.setItemLabelGenerator(transactionCode ->  transactionCode.getTransactionCode() + " - " + transactionCode.getTransactionName());
////        transactions.setClearButtonVisible(true);
////        transactions.setPlaceholder(getTranslation("ChannelConfiguration.Transactions"));
//
//        ip.setPageSize(this.PageSize);
//        ip.setDataProvider(getChannelIp());
//        ip.setItemLabelGenerator(channelParams ->  channelParams.getIp());
//        ip.setClearButtonVisible(true);
//        ip.setPlaceholder(getTranslation("ChannelConfiguration.Ip"));
//
//    }
//
//    private void initiateBinder(){
//
//        this.binder.forField(institutionId)
//                .withValidator(institutionId -> institutionId.matches("^\\d{1,10}$"),"Invalid institution id")
//                .withValidator(institutionId -> institutionId != null && !institutionId.equals("") ,"Kindly provide institution ID ")
//                .bind(ChannelUI::getInstitutionId, ChannelUI::setInstitutionId);
////
//        this.binder.forField(channelID)
//                .withValidator(channelID -> channelID != null && !channelID.equals("") ,"Kindly provide channel ID ")
//                .bind(ChannelUI::getChannelId, ChannelUI::setChannelId);
////
//        this.binder.forField(channelName)
//                .withValidator(channelName -> channelName != null && !channelName.equals("") ,"Kindly provide channel Name ")
//                .bind(ChannelUI::getChannelName, ChannelUI::setChannelName);
//
//
//        this.binder.forField(channelTypes)
//                .withValidator(channeltypesEnum -> channeltypesEnum != null && channeltypesEnum.getKey() != null && !channeltypesEnum.getKey().equals("")  ,"Kindly provide channel Type ")
//                .bind(channeltype -> EnumCaptions.ChannelTypeEnum.valueOfKey(channeltype.getChannelType())
//                        ,(channeltype,channeltypesEnum) -> channeltype.setChannelType(channeltypesEnum != null ? channeltypesEnum.getKey() : ""));
//
//        this.binder.forField(ip)
//                .bind(ChannelUI::getParams, ChannelUI::setParams);
//
//        this.binder.forField(timeout)
//                .bind(ChannelUI::getTimeOut, ChannelUI::setTimeOut);
//
//        this.binder.forField(networkType)
//                .withValidator(networkTypeEnum -> networkTypeEnum != null ,"Kindly provide network Type ")
//                .bind(networktype -> EnumCaptions.ChannelNetworkTypeEnum.valueOfKey(networktype.getNetworkType())
//                        ,(networktype,networkTypeEnum) -> networktype.setNetworkType(networkTypeEnum != null ? networkTypeEnum.getKey() : ""));
//
//
//        this.binder.forField(protocols)
//                .withValidator(protocolEnum -> protocolEnum != null ,"Kindly provide protocol ")
//                .bind(protocol -> EnumCaptions.ChannelProtocolEnum.valueOfKey(protocol.getProtocolName())
//                        ,(protocol,protocolEnum) -> protocol.setProtocolName(protocolEnum != null ? protocolEnum.getKey() : ""));
//
//        this.binder.forField(protocolclass)
//                .bind(ChannelUI::getProtocolClass, ChannelUI::setProtocolClass);
////
//        this.binder.forField(ioFilter)
//                .bind(ChannelUI::getIoFilter, ChannelUI::setIoFilter);
//
//        this.binder.forField(method)
//                .withValidator(channelMethodEnum -> channelMethodEnum != null ,"Kindly provide method ")
//                .bind(methods -> EnumCaptions.ChannelMethodEnum.valueOfKey(methods.getMethod())
//                        ,(methods,channelMethodEnum) -> methods.setMethod(channelMethodEnum != null ? channelMethodEnum.getKey() : ""));
//
//
//        this.binder.forField(endpoint)
//                .bind(endpoints -> EnumCaptions.EndPointEnum.valueOfKey(endpoints.getEndPoint())
//                        ,(endpoints,endPointEnum) -> endpoints.setEndPoint(endPointEnum != null ? endPointEnum.getKey() : ""));
//
//        this.binder.forField(macEnable)
//                .bind(macenable -> EnumCaptions.YesNoEnumBoolean.valueOfKey(macenable.getMacEnable())
//                        ,(macenable,macEnableEnum) -> macenable.setMacEnable(macEnableEnum != null ? macEnableEnum.getKey() : false));
//
//        this.binder.forField(pinEnable)
//                .bind(pinenable -> EnumCaptions.YesNoEnumBoolean.valueOfKey(pinenable.getPinEnable())
//                        ,(pinenable,pinEnableEnum) -> pinenable.setPinEnable(pinEnableEnum != null ? pinEnableEnum.getKey() : false));
//
//        this.binder.forField(hsmType)
//                .bind(hsmtypes -> EnumCaptions.HsmTypeEnum.valueOfKey(hsmtypes.getHSMType())
//                        ,(hsmtypes,hsmTypesEnum) -> hsmtypes.setHSMType(hsmTypesEnum != null ? hsmTypesEnum.getKey() : ""));
//
//        this.binder.forField(originatorChannelId)
//                .bind(origchannelid -> EnumCaptions.OriginatorChannelIDEnum.valueOfKey(origchannelid.getOriginatorChannelID())
//                        ,(origchannelid,originatorChannelEnum) -> origchannelid.setOriginatorChannelID(originatorChannelEnum != null ? originatorChannelEnum.getKey() : ""));
//
//        this.binder.forField(keepAlive)
//                    .bind(kp -> kp.getKeepAlive() != null ? kp.getKeepAlive().toString() : "" ,
//                (kp, keepAlive) -> kp.setKeepAlive(keepAlive != null && !keepAlive.equals("") ? Integer.parseInt(keepAlive) : null ));
//
//        this.binder.forField(tpduHeaderLength)
//                .bind(entity -> entity.getSrcTPDULength() != null ? entity.getSrcTPDULength().toString() :  "" ,
//                        (entity, tpduHeaderLength) -> entity.setSrcTPDULength(tpduHeaderLength != null && !tpduHeaderLength.equals("") ? Integer.parseInt(tpduHeaderLength) : null ));
//
//        this.binder.forField(messageHeaderLength)
//                .bind(entity -> entity.getHeaderLength() != null ? entity.getHeaderLength().toString() : "" ,
//                        (entity, messageHeaderLength) -> entity.setHeaderLength(messageHeaderLength != null && !messageHeaderLength.equals("") ? Integer.parseInt(messageHeaderLength) : null));
//
//        this.binder.forField(messageType)
//                .bind(messageType -> messageType.getMessageType() != null ? EnumCaptions.MessageInterfaceTypeEnum.valueOfKey(messageType.getMessageType()) : null
//                        ,(entity,messageType) -> entity.setMessageType(messageType != null ? messageType.getKey() : ""));
//
//        this.binder.forField(bin)
//                .bind(ChannelUI::getBin, ChannelUI::setBin);
//
//
//        this.binder.readBean(this.channelUI);
//    }
//
//    private void initiateForm(){
//        this.addClassNames(LumoStyles.Padding.Bottom.L,
//                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
//        this.setResponsiveSteps(
//                new ResponsiveStep("0", 1,
//                        ResponsiveStep.LabelsPosition.TOP),
//                new ResponsiveStep("600px", 2,
//                        ResponsiveStep.LabelsPosition.TOP),
//                new ResponsiveStep("1024px", 4,
//                        ResponsiveStep.LabelsPosition.TOP));
//
//        this.addFormItem(institutionId, getTranslation("ChannelConfiguration.InstitutionId"));
//        this.addFormItem(channelName, getTranslation("ChannelConfiguration.ChannelName"));
//        this.addFormItem(channelID, getTranslation("ChannelConfiguration.ChannelID"));
//        this.addFormItem(channelTypes, getTranslation("ChannelConfiguration.ChannelType"));
//        this.addFormItem(ip, getTranslation("ChannelConfiguration.Ip"));
//        this.addFormItem(timeout, getTranslation("ChannelConfiguration.TimeOut"));
//        this.addFormItem(networkType, getTranslation("ChannelConfiguration.NetworkType"));
//        this.addFormItem(protocols, getTranslation("ChannelConfiguration.ProtocolName"));
//        this.addFormItem(protocolclass, getTranslation("ChannelConfiguration.protocolClass"));
//        this.addFormItem(ioFilter, getTranslation("ChannelConfiguration.ioFilter"));
//        this.addFormItem(method, getTranslation("ChannelConfiguration.Method"));
//        this.addFormItem(endpoint, getTranslation("ChannelConfiguration.endPoint"));
//        this.addFormItem(macEnable, getTranslation("ChannelConfiguration.macEnable"));
//        this.addFormItem(pinEnable, getTranslation("ChannelConfiguration.pinEnable"));
//        this.addFormItem(keepAlive, getTranslation("ChannelConfiguration.KeepAlive"));
//        this.addFormItem(tpduHeaderLength, getTranslation("ChannelConfiguration.TPDUHeaderLength"));
//        this.addFormItem(messageHeaderLength, getTranslation("ChannelConfiguration.MessageHeaderLength"));
//        this.addFormItem(bin, getTranslation("ChannelConfiguration.Bin"));
//
//        this.addFormItem(hsmType, getTranslation("ChannelConfiguration.HsmType"));
//        this.addFormItem(originatorChannelId, getTranslation("ChannelConfiguration.OriginatorChannelId"));
//        this.addFormItem(messageType, getTranslation("ChannelConfiguration.MessageType"));
//
//
//        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
//        save.addClassName("custom-primary-button");
//        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
//        cancel.addClassName("custom-secondary-button");
//
//        if(hasId)
//        {
////            ip.setEnabled(false);
//            channelTypes.setEnabled(false);
//            networkType.setEnabled(false);
//            protocols.setEnabled(false);
//            endpoint.setEnabled(false);
//            macEnable.setEnabled(false);
//            pinEnable.setEnabled(false);
//        }
//
//        save.addClickListener(e ->
//        {
//            try {
//                if (this.binder.isValid()) {
//                    this.binder.writeBean(this.channelUI);
//                    onBeforeSave();
//                    if(hasId) {
//                        updateObject(this.channelUI);
//                    }else{
//                        this.channelUI.setIp(this.channelUI.getParams().getIp());
//                        this.channelUI.setPort(this.channelUI.getParams().getPort());
//                        insertObject(this.channelUI);
//                        setIpAssigned(this.channelUI.getParams());
//                    }
//                    Logger.info("Save/Update Successful with id: " + this.channelUI.getId());
//                    presentSuccessfulNotification("The Record has been saved successfully");
//                    detailsDrawer.hide();
//                    this.detailsDrawer.setVisible(false);
//                    this.dp.refreshAll();
//                }
//                else {
//                    BinderValidationStatus<ChannelUI> validate = this.binder.validate();
//                    String errorText = validate.getFieldValidationStatuses()
//                            .stream().filter(BindingValidationStatus::isError)
//                            .map(BindingValidationStatus::getMessage)
//                            .map(Optional::get).distinct()
//                            .collect(Collectors.joining(", "));
//
//                    Logger.info("Validation Error: " + errorText);
//                }
////
//            }catch(Exception ex){
//                this.binder.readBean(this.channelUI);
//                presentUnsucessfulNotification(ex);
//                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
////
//            }
//        });
//        cancel.addClickListener(e -> {
//            this.binder.readBean(this.channelUI);
//        });
//
//        HorizontalLayout actions = new HorizontalLayout();
//        actions.add(save, cancel);
//        this.addFormItem(actions,"");
//    }
//
//    private void onBeforeSave() {
//        this.channelUI.setConnectionStatus("0");
//        this.channelUI.setProcessingStatus("0");
//        this.channelUI.setProtocolName(this.channelUI.getProtocolName() + "Protocol");
//        this.channelUI.setEncodingConverter(this.channelUI.getEncodingConverter());
//
//        if (this.channelUI.getHeaderLength() == null) {
//            this.channelUI.setHeaderLength(0);
//        }
//        if (this.channelUI.getTimeOut() == null) {
//            this.channelUI.setTimeOut("0");
//        }
//    }
//
//    private void updateObject(ChannelUI channelUI){
//        this.channelUIImplementation.save(channelUI);
//        secLog(UserAction.EDIT,channelUI);
//    }
//
//    private void insertObject(ChannelUI channelUI){
//          this.channelUIImplementation.save(channelUI);
//            secLog(UserAction.CREATE,channelUI);
//    }
//
//    private DataProvider getTransactionCodes(){
//        return (new TransactionCodeDataProvider(this.transactionCodeImplementation)).getDataProvider();
//    }
//
//    private DataProvider getChannelIp(){
//        return (new ChannelParamsDataProvider(this.channelParamsImplementation)).getDataProvider();
//    }
//
//    private void presentSuccessfulNotification(String message){
//        this.notification.removeAll();
//        this.notification.setPosition(Notification.Position.BOTTOM_START);
//        this.notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
//        this.notification.setDuration(10000);
//        this.notification.setText(message);
//        this.notification.setOpened(true);
//    }
//
//    private void presentUnsucessfulNotification(Exception message){
//        this.notification.removeAll();
//        this.notification.setPosition(Notification.Position.BOTTOM_END);
//        this.notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
//        this.notification.setDuration(10000);
//        this.notification.setText("Error: " + message.getCause().getMessage());
//        this.notification.setOpened(true);
//    }
//
//    private void setIpAssigned(ChannelParams channelParams){
//        channelParams.setIsAssigned("1");
//        this.channelParamsImplementation.save(channelParams);
//    }
//
//    public ConfigurableFilterDataProvider<ChannelUI, Void, ChannelConfigurationFilter> getDp() {
//        return dp;
//    }
//
//    public void setDp(ConfigurableFilterDataProvider<ChannelUI, Void, ChannelConfigurationFilter> dp) {
//        this.dp = dp;
//    }
//
//    public DetailsDrawer getDetailsDrawer() {
//        return detailsDrawer;
//    }
//
//    public void setDetailsDrawer(DetailsDrawer detailsDrawer) {
//        this.detailsDrawer = detailsDrawer;
//    }
//
//    private void secLog(UserAction action, Object object){
//        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
//    }
//
//}
