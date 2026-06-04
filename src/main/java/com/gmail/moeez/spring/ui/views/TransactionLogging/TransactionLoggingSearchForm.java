package com.gmail.moeez.spring.ui.views.TransactionLogging;


import com.gmail.moeez.spring.Backend.GeneralDataProviders.*;
import com.gmail.moeez.spring.Backend.Models.Biller.BillerConfiguration;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.*;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Biller.BillerConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog.TransactionLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.timepicker.TimePicker;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.SortDirection;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionLoggingSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(TransactionLoggingSearchForm.class);

    private ConfigurableFilterDataProvider<TransactionLog,Void,TransactionLogFilter> dp;
    private TransactionLogFilter transactionLogFilter = new TransactionLogFilter();
    private MZGrid mzGrid;
    private Integer PageSize = 10;


    private TransactionLogImplementation transactionLogImplementation;
    private SwitchRespCodesImplementation switchRespCodesImplementation;
    private TransactionCodeImplementation transactionCodeImplementation;
    private IllicoReqTransactionCodeImplementation illicoReqTransactionCodeImplementation;
    private ChannelUIImplementation channelUIImplementation;
    private BillerConfigImplementation billerConfigImplementation;

    //Form Elements
    private TextField rrn = new TextField();;
    private TextField origDataElement = new TextField();;
    private ComboBox<SwitchRespCodes> respCode = new ComboBox();
    private TextField stan = new TextField();
    private TextField cnic = new TextField();
    private TextField cardNumber = new TextField();
    private TextField accountNumber = new TextField();
    private TextField mobileNumber = new TextField();

    private ComboBox<TransactionCode> transactionTypeComboBox = new ComboBox();
//    private ComboBox<IllicoRequestTransactionCodes> illicoRequestTransactionCodesComboBox = new ComboBox();
    private ComboBox<EnumCaptions.YesNoBooleanEnum> isFinancialComboBox = new ComboBox<>();
    private ComboBox<EnumCaptions.CurrencyEnum> currencyEnumComboBox = new ComboBox<>();
    private ComboBox<ChannelUI> channelUIComboBox = new ComboBox<>();
    private ComboBox<BillerConfiguration> billerConfigurationComboBox = new ComboBox();

//    private TextField serviceName = new TextField();
//    private TextField apiName = new TextField();
    private TextField destinationMobile = new TextField();
    private TextField consumerNumber = new TextField();

    private DatePicker tranDateFrom = new DatePicker();
//    private TimePicker tranTimeFrom = new TimePicker();
    private TimePicker tranTimeFrom = new TimePicker();
    private DatePicker tranDateTo = new DatePicker();
//    private TimePicker tranTimeTo = new TimePicker();
    private TimePicker tranTimeTo = new TimePicker();
//    private TextField fileRefNumber = new TextField();

    private Button save;
    private Button cancel;

    public TransactionLoggingSearchForm(TransactionLogImplementation transactionLogImplementation, SwitchRespCodesImplementation switchRespCodesImplementation,
                                        TransactionCodeImplementation transactionCodeImplementation,IllicoReqTransactionCodeImplementation illicoReqTransactionCodeImplementation,
                                        ChannelUIImplementation channelUIImplementation,BillerConfigImplementation billerConfigImplementation) {
        this.mzGrid = new MZGrid();
        this.transactionLogImplementation = transactionLogImplementation;
        this.switchRespCodesImplementation = switchRespCodesImplementation;
        this.transactionCodeImplementation = transactionCodeImplementation;
        this.illicoReqTransactionCodeImplementation = illicoReqTransactionCodeImplementation;
        this.channelUIImplementation = channelUIImplementation;
        this.billerConfigImplementation = billerConfigImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }


    private void initiateFormFields(){

//        rrn.setPlaceholder(getTranslation("TransactionLog.rrn"));
//        rrn.setRequiredIndicatorVisible(true);
//        rrn.setValueChangeMode(ValueChangeMode.EAGER);
//
//        rrn.addValueChangeListener(event ->{
//            this.transactionLogFilter.setRrnFilter(event.getValue());
//            cancel.setEnabled(true);
//        });

        this.rrn.setPlaceholder(getTranslation("TransactionLog.rrn"));
        this.rrn.setValueChangeMode(ValueChangeMode.EAGER);
        this.rrn.addValueChangeListener(event ->{
            this.transactionLogFilter.setRrnFilter(event.getValue());
            cancel.setEnabled(true);
        });

        this.origDataElement.setPlaceholder(getTranslation("TransactionLog.origDataElement"));
//        origDataElement.setRequiredIndicatorVisible(true);
        this.origDataElement.setValueChangeMode(ValueChangeMode.EAGER);

        this.origDataElement.addValueChangeListener(event ->{
            this.transactionLogFilter.setOrigDataElement(event.getValue());
            cancel.setEnabled(true);
        });

//        apiName.setPlaceholder(getTranslation("TransactionLog.apiName"));
//        apiName.setRequiredIndicatorVisible(true);
//        apiName.setValueChangeMode(ValueChangeMode.EAGER);
//
//        apiName.addValueChangeListener(event ->{
//            this.transactionLogFilter.setApiNameFilter(event.getValue());
//            cancel.setEnabled(true);
//        });

//        serviceName.setPlaceholder(getTranslation("TransactionLog.serviceName"));
//        serviceName.setRequiredIndicatorVisible(true);
//        serviceName.addValueChangeListener(event ->{
//            this.transactionLogFilter.setServiceNameFilter(event.getValue());
//        });

        this.destinationMobile.setPlaceholder(getTranslation("TransactionLog.destMobileNumber"));
//        destinationMobile.setRequiredIndicatorVisible(true);
        this.destinationMobile.setValueChangeMode(ValueChangeMode.EAGER);

        this.destinationMobile.addValueChangeListener(event ->{
            this.transactionLogFilter.setDestinationMobileFilter(event.getValue());
            cancel.setEnabled(true);
        });

        /// //////////////////Service name

        this.transactionTypeComboBox.setPageSize(this.PageSize);
        this.transactionTypeComboBox.setDataProvider(getTransactionTypeDataProvider());
        this.transactionTypeComboBox.setItemLabelGenerator(transactionCode -> transactionCode.getServiceName());
        this.transactionTypeComboBox.setClearButtonVisible(true);
        this.transactionTypeComboBox.setPlaceholder(getTranslation("TransactionLog.serviceName"));

        this.transactionTypeComboBox.addValueChangeListener(event -> {
            if (event.getValue() != null) {
                this.transactionLogFilter.setServiceNameFilter(event.getValue().getServiceName());
            } else {
                this.transactionLogFilter.setServiceNameFilter(null);
            }
            cancel.setEnabled(true);
        });

        /// /////////////end

        this.channelUIComboBox.setPageSize(this.PageSize);
        this.channelUIComboBox.setDataProvider(getChannelDataProvider());
        this.channelUIComboBox.setItemLabelGenerator(channelUI -> channelUI.getChannelName());
        this.channelUIComboBox.setClearButtonVisible(true);
        this.channelUIComboBox.setPlaceholder(getTranslation("TransactionLog.channel"));
        this.channelUIComboBox.addValueChangeListener(event ->{
            this.transactionLogFilter.setChannelUIFilter(event.getValue());
          cancel.setEnabled(true);
        });

//        illicoRequestTransactionCodesComboBox.setPageSize(this.PageSize);
//        illicoRequestTransactionCodesComboBox.setDataProvider(getIllicoRequestTransactionTypeDataProvider());
//        illicoRequestTransactionCodesComboBox.setItemLabelGenerator(illicoRequestTransactionCodes -> illicoRequestTransactionCodes.getTranCode() != null ? illicoRequestTransactionCodes.getTranCode().getApiName() : illicoRequestTransactionCodes.getDescription());
//        illicoRequestTransactionCodesComboBox.setClearButtonVisible(true);
//        illicoRequestTransactionCodesComboBox.setPlaceholder(getTranslation("TransactionLog.illicoTransactionType"));
//        illicoRequestTransactionCodesComboBox.addValueChangeListener(event ->{
//            this.transactionLogFilter.setIllicoRequestTransactionCodes(event.getValue());
//           cancel.setEnabled(true);
//        });

        this.isFinancialComboBox.setDataProvider(DataProvider.ofCollection(EnumCaptions.YesNoBooleanEnum.listOfValues()));
        this.isFinancialComboBox.setItemLabelGenerator(isFinancial -> getTranslation(isFinancial.getName()));
        this.isFinancialComboBox.setClearButtonVisible(true);
        this.isFinancialComboBox.setPlaceholder(getTranslation("TransactionLog.isFinancial"));
        this.isFinancialComboBox.addValueChangeListener(event -> {
            this.transactionLogFilter.setIsFinancialFilter(event.getValue());
          cancel.setEnabled(true);
        });

        this.currencyEnumComboBox.setDataProvider(DataProvider.ofCollection(EnumCaptions.CurrencyEnum.listOfValues()));
        this.currencyEnumComboBox.setItemLabelGenerator(currencyEnum -> getTranslation(currencyEnum.getName()));
        this.currencyEnumComboBox.setClearButtonVisible(true);
        this.currencyEnumComboBox.setPlaceholder(getTranslation("TransactionLog.TranCurrency"));
        this.currencyEnumComboBox.addValueChangeListener(event -> {
            this.transactionLogFilter.setTranCurrencyFilter(event.getValue());
            cancel.setEnabled(true);
        });

        ;
//        respCode.setItems(getSwitchRespCodes());
        this.respCode.setPageSize(this.PageSize);
        this.respCode.setDataProvider(getSwitchRespCodesDataProvider());
        this.respCode.setItemLabelGenerator(SwitchRespCodes::toString);
        this.respCode.setClearButtonVisible(true);
        this.respCode.setPlaceholder(getTranslation("TransactionLog.respCode"));
       this.respCode.addValueChangeListener(event ->{
            this.transactionLogFilter.setRespCodeFilter(event.getValue());
            cancel.setEnabled(true);
        });

        this.billerConfigurationComboBox.setPageSize(this.PageSize);
        this.billerConfigurationComboBox.setDataProvider(getBillerConfigurationDataProvider());
        this.billerConfigurationComboBox.setItemLabelGenerator(BillerConfiguration::getBillerName);
        this.billerConfigurationComboBox.setClearButtonVisible(true);
        this.billerConfigurationComboBox.setPlaceholder(getTranslation("TransactionLog.biller"));
        this.billerConfigurationComboBox.addValueChangeListener(event ->{
            this.transactionLogFilter.setBillerConfigurationFilter(event.getValue());
           cancel.setEnabled(true);
        });


        this.stan.setPlaceholder(getTranslation("TransactionLog.stan"));
//        stan.setRequiredIndicatorVisible(true);
//        this.stan.setRequired(true);
        this.stan.setValueChangeMode(ValueChangeMode.EAGER);

        this.stan.addValueChangeListener(event ->{
            this.transactionLogFilter.setStanFilter(event.getValue());
           cancel.setEnabled(true);
        });


        this.cnic.setPlaceholder(getTranslation("TransactionLog.cnic"));
//        cnic.setRequiredIndicatorVisible(true);
//        this.cnic.setRequired(true);
        this.cnic.setValueChangeMode(ValueChangeMode.EAGER);

        this.cnic.addValueChangeListener(event ->{
            this.transactionLogFilter.setCnicFilter(event.getValue());
           cancel.setEnabled(true);
        });


        this.cardNumber.setPlaceholder(getTranslation("TransactionLog.cardNumber"));
//        cardNumber.setRequiredIndicatorVisible(true);
//        this.cardNumber.setRequired(true);
        this.cardNumber.setValueChangeMode(ValueChangeMode.EAGER);

        this.cardNumber.addValueChangeListener(event ->{
            this.transactionLogFilter.setCardNumberFilter(event.getValue());
            cancel.setEnabled(true);
        });

        this.consumerNumber.setPlaceholder(getTranslation("TransactionLog.consumerNumber"));
//        consumerNumber.setRequiredIndicatorVisible(true);
        this.consumerNumber.setValueChangeMode(ValueChangeMode.EAGER);

        this.consumerNumber.addValueChangeListener(event ->{
            this.transactionLogFilter.setConsumerNumberFilter(event.getValue());
           cancel.setEnabled(true);
        });

//        fileRefNumber.setPlaceholder(getTranslation("TransactionLog.fileRefNumber"));
//        fileRefNumber.setRequiredIndicatorVisible(true);
//        fileRefNumber.setRequired(true);
//        fileRefNumber.addValueChangeListener(event ->{
//            this.transactionLogFilter.setFileRefNumberFilter(event.getValue());
//        });


        this.accountNumber.setPlaceholder(getTranslation("TransactionLog.accountNumber"));
//        accountNumber.setRequiredIndicatorVisible(true);
//        this.accountNumber.setRequired(true);
        this.accountNumber.setValueChangeMode(ValueChangeMode.EAGER);

        this.accountNumber.addValueChangeListener(event ->{
            this.transactionLogFilter.setAccountNumberFilter(event.getValue());
          cancel.setEnabled(true);
        });


        this.mobileNumber.setPlaceholder(getTranslation("TransactionLog.mobileNumber"));
//        mobileNumber.setRequiredIndicatorVisible(true);
//        this.mobileNumber.setRequired(true);
        this.mobileNumber.setValueChangeMode(ValueChangeMode.EAGER);

        this.mobileNumber.addValueChangeListener(event ->{
            this.transactionLogFilter.setMobileNumberFilter(event.getValue());
           cancel.setEnabled(true);
        });


        tranDateFrom.setPlaceholder(getTranslation("TransactionLog.FromDate"));
        tranDateFrom.setClearButtonVisible(true);
        tranDateFrom.setRequired(true);
        tranDateFrom.setRequiredIndicatorVisible(true);
        tranDateFrom.addValueChangeListener(event ->{
            this.transactionLogFilter.setTranDateFromFilter(event.getValue());
           cancel.setEnabled(true);
        });

        tranTimeFrom.setPlaceholder(getTranslation("TransactionLog.FromTime"));
        tranTimeFrom.setClearButtonVisible(true);
//        tranTimeFrom.setValue("00:00:00");
//        tranTimeFrom.setPattern("([0-9]|0[0-9]|1[0-9]|2[0-3]):([0-9]|[0-5][0-9]):([0-9]|[0-5][0-9])$");
//        tranTimeFrom.setPreventInvalidInput(true);
        tranTimeFrom.addValueChangeListener(event ->{
                this.transactionLogFilter.setTranTimeFromFilter(event.getValue());
               cancel.setEnabled(true);
        });


        tranDateTo.setClearButtonVisible(true);
        tranDateTo.setRequired(true);
        tranDateTo.setRequiredIndicatorVisible(true);
        tranDateTo.setPlaceholder(getTranslation("TransactionLog.ToDate"));
        tranDateTo.addValueChangeListener(event ->{
            this.transactionLogFilter.setTranDateToFilter(event.getValue());
           cancel.setEnabled(true);
        });

//        tranTimeTo.setClearButtonVisible(true);
        tranTimeTo.setPlaceholder(getTranslation("TransactionLog.ToTime"));
        tranTimeTo.setClearButtonVisible(true);
//        tranTimeTo.setValue("00:00:00");
//        tranTimeTo.setPattern("([0-9]|0[0-9]|1[0-9]|2[0-3]):([0-9]|[0-5][0-9]):([0-9]|[0-5][0-9])$");
//        tranTimeTo.setPreventInvalidInput(true);
        tranTimeTo.addValueChangeListener(event ->{
//            this.transactionLogFilter.setTranTimeToFilter(event.getValue());
                this.transactionLogFilter.setTranTimeToFilter(event.getValue());
               cancel.setEnabled(true);
        });

    }

    private void initiateBinder(){
        this.transactionLogFilter.binder.forField(rrn)
                .bind(TransactionLogFilter::getRrnFilter, TransactionLogFilter::setRrnFilter);

        /// ////////service Name
        this.transactionLogFilter.binder.forField(transactionTypeComboBox)
                .bind(
                        filter -> null,
                        (filter, value) -> {
                            if (value != null) {
                                filter.setServiceNameFilter(value.getServiceName());
                            } else {
                                filter.setServiceNameFilter(null);
                            }
                        }
                );
       ///  ///////////////////End
        this.transactionLogFilter.binder.forField(origDataElement)
                .bind(TransactionLogFilter::getOrigDataElement, TransactionLogFilter::setOrigDataElement);


        this.transactionLogFilter.binder.forField(respCode)
                .bind(TransactionLogFilter::getRespCodeFilter, TransactionLogFilter::setRespCodeFilter);


        this.transactionLogFilter.binder.forField(channelUIComboBox)
                .bind(TransactionLogFilter::getChannelUIFilter, TransactionLogFilter::setChannelUIFilter);

        this.transactionLogFilter.binder.forField(billerConfigurationComboBox)
                .bind(TransactionLogFilter::getBillerConfigurationFilter, TransactionLogFilter::setBillerConfigurationFilter);

        this.transactionLogFilter.binder.forField(stan)
                .bind(TransactionLogFilter::getStanFilter, TransactionLogFilter::setStanFilter);

        this.transactionLogFilter.binder.forField(isFinancialComboBox)
                .bind(TransactionLogFilter::getIsFinancialFilter, TransactionLogFilter::setIsFinancialFilter);

        this.transactionLogFilter.binder.forField(currencyEnumComboBox)
                .bind(TransactionLogFilter::getTranCurrencyFilter, TransactionLogFilter::setTranCurrencyFilter);

        this.transactionLogFilter.binder.forField(cnic)
                .bind(TransactionLogFilter::getCnicFilter, TransactionLogFilter::setCnicFilter);

        this.transactionLogFilter.binder.forField(cardNumber)
                .bind(TransactionLogFilter::getCardNumberFilter, TransactionLogFilter::setCardNumberFilter);

//        this.transactionLogFilter.binder.forField(fileRefNumber)
//                .bind(TransactionLogFilter::getFileRefNumberFilter, TransactionLogFilter::setFileRefNumberFilter);

        this.transactionLogFilter.binder.forField(accountNumber)
                .bind(TransactionLogFilter::getAccountNumberFilter, TransactionLogFilter::setAccountNumberFilter);

        this.transactionLogFilter.binder.forField(mobileNumber)
                .bind(TransactionLogFilter::getMobileNumberFilter, TransactionLogFilter::setMobileNumberFilter);

//        this.transactionLogFilter.binder.forField(apiName)
//                .bind(TransactionLogFilter::getApiNameFilter, TransactionLogFilter::setApiNameFilter);

//        this.transactionLogFilter.binder.forField(serviceName)
//                .bind(TransactionLogFilter::getServiceNameFilter, TransactionLogFilter::setServiceNameFilter);

        this.transactionLogFilter.binder.forField(destinationMobile)
                .bind(TransactionLogFilter::getDestinationMobileFilter, TransactionLogFilter::setDestinationMobileFilter);

        this.transactionLogFilter.binder.forField(consumerNumber)
                .bind(TransactionLogFilter::getConsumerNumberFilter, TransactionLogFilter::setConsumerNumberFilter);

//        this.transactionLogFilter.binder.forField(illicoRequestTransactionCodesComboBox)
//                .bind(TransactionLogFilter::getIllicoRequestTransactionCodes, TransactionLogFilter::setIllicoRequestTransactionCodes);

        // TranDateFrom Validator
        this.transactionLogFilter.binder.forField(tranDateFrom)
                .asRequired(getTranslation("main.KindlyProvideAppropriateDateLength"))
                .withValidator(
                        TranDateFrom -> (TranDateFrom == null || tranDateTo.getValue() == null)
                                ? true
                                : !TranDateFrom.isAfter(tranDateTo.getValue()),
                        getTranslation("main.KindlyProvideAppropriateDateLength")
                ).bind(TransactionLogFilter::getTranDateFromFilter, TransactionLogFilter::setTranDateFromFilter);

        // TranDateTo Validator
        this.transactionLogFilter.binder.forField(tranDateTo)
                .asRequired(getTranslation("main.KindlyProvideAppropriateDateLength"))
                .withValidator(
                        TranDateTo -> (TranDateTo == null || tranDateFrom.getValue() == null)
                                ? true
                                : !TranDateTo.isBefore(tranDateFrom.getValue()),
                        getTranslation("main.KindlyProvideAppropriateDateLength")
                ).bind(TransactionLogFilter::getTranDateToFilter, TransactionLogFilter::setTranDateToFilter);
    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("600px", 4,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("1024px", 4,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP));

        this.add(tranDateFrom,1);
        this.add(tranTimeFrom ,1);
        this.add(tranDateTo,1);
        this.add(tranTimeTo ,1);
        this.add(rrn, 1);
        this.add(origDataElement, 1);
        this.add(respCode ,1);
        this.add(stan ,1);
        this.add(cnic, 1);
        if(UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_LOG_TRANSACTIONCODE_DROPDOWN)) {
            this.add(transactionTypeComboBox, 1);
        }
        this.add(cardNumber, 1);
        this.add(accountNumber, 1);
        this.add(mobileNumber, 1);
//        this.add(fileRefNumber, 1);
   //     this.add(apiName, 1);
//        this.add(serviceName, 1);
        this.add(destinationMobile, 1);
        this.add(consumerNumber,1);
       // this.add(illicoRequestTransactionCodesComboBox,1);
        this.add(isFinancialComboBox,1);
        this.add(currencyEnumComboBox,1);
        this.add(channelUIComboBox,1);
        this.add(billerConfigurationComboBox,1);

        this.addClassName("custom-form");

        save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        // Added by hiba for disabling multiple clicks
        cancel.setEnabled(false);
        save.setDisableOnClick(true);
        save.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true;})", cancel);
        ////



        save.addClickListener(e -> {
            try {
///////                  Added by Hiba 11 Nov 2022 for logs
                if(tranDateFrom.isEmpty() && tranTimeFrom.isEmpty() &&
                        tranDateTo.isEmpty() && tranTimeTo.isEmpty() &&
                        rrn.isEmpty() && origDataElement.isEmpty() &&
                        respCode.isEmpty() && stan.isEmpty() &&
                        cnic.isEmpty() && transactionTypeComboBox.isEmpty() && cardNumber.isEmpty() &&
                        accountNumber.isEmpty() && mobileNumber.isEmpty() &&
//                        apiName.isEmpty() &&
                        destinationMobile.isEmpty() &&
                        consumerNumber.isEmpty() &&
//                        TransactionCodesComboBox.iillicoRequestsEmpty() &&
                        isFinancialComboBox.isEmpty() && currencyEnumComboBox.isEmpty() &&
                        channelUIComboBox.isEmpty() && billerConfigurationComboBox.isEmpty())
                {
                    Logger.info("The TransactionLoggingSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The TransactionLoggingSearchForm page started and search via  FromDate: "  +tranDateFrom.getValue()+ " FromTime: "+tranTimeFrom.getValue()+ " ToDate: "+tranDateTo.getValue()+ " ToTime: "+tranTimeTo.getValue()+
                            " Reference Number: " + textGenerator(rrn.getValue())+ " Original Txn Ref: " + textGenerator(origDataElement.getValue())+ " Response Code: " +respCode.getValue()+ " STAN: " +textGenerator(stan.getValue())+
                      " CNIC: "+textGenerator(cnic.getValue())+ " TransactionType: " +transactionTypeComboBox.getValue()+ " Card Number: "+textGenerator(cardNumber.getValue())+ " Account Number: " + textGenerator(accountNumber.getValue())+
                            " Mobile Number: " + textGenerator(mobileNumber.getValue())+
//                            " Transaction Type: " +textGenerator(apiName.getValue())+
                            " Destination Mobile Number: " + textGenerator(destinationMobile.getValue())+
                   " Consumer Number: "+textGenerator(consumerNumber.getValue())+
                            //" illico Transaction Type: " + illicoRequestTransactionCodesComboBox.getValue()+
                            " Is Financial: " +isFinancialComboBox.getValue()+ " Transaction Currency: " + currencyEnumComboBox.getValue()+ " Channel: " + channelUIComboBox.getValue()+
                            " Biller: "+ billerConfigurationComboBox.getValue() + "\n");


                }
///////
                this.transactionLogFilter.setTransactionFromDateTime();
                this.transactionLogFilter.setTransactionToDateTime();

                if (this.transactionLogFilter.binder.isValid()) {

                    if(this.dp != null){
                        this.dp.setFilter(this.transactionLogFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }

                    /**
                     * Executing DB Logging
                     */
//                    this.securityLogImplementation.secLog(UserAction.SEARCH, this.transactionLogFilter, TransactionLoggingSearchForm.class.getSimpleName());
                    secLog(UserAction.SEARCH, this.transactionLogFilter);
                }
                else {
                    BinderValidationStatus<TransactionLogFilter> validate = this.transactionLogFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }

                Thread.sleep(3000);
//
            }catch(Exception ex){
//                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            }
            // Added by hiba for disabling multiple clicks
            finally{
                save.setEnabled(true);
               cancel.getElement().executeJs("this.disabled = false");
               cancel.setEnabled(true);


            }
            ////

        });
//
        cancel.addClickListener(e -> {
            ///////        Added by Hiba 11 Nov 2022 for logs
            Logger.info("The reset button is pressed \n");
            //////

            this.transactionLogFilter.binder.readBean(null);
            tranDateFrom.clear();
            tranDateTo.clear();
            tranTimeFrom.clear();
            tranTimeTo.clear();
            transactionTypeComboBox.clear();

            if(this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
               cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }

        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions,4);
    }


    private DataProvider getSwitchRespCodesDataProvider(){
        return (new SwitchRespCodesDataProvider(this.switchRespCodesImplementation)).getDataProvider();
    }

    private ConfigurableFilterDataProvider<TransactionLog,Void,TransactionLogFilter> getGridDataProvider(){
        DataProvider<TransactionLog, TransactionLogFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<TransactionLogFilter> filter = query.getFilter();
                            List<TransactionLog> transactionLogList =
                                    this.transactionLogImplementation.findTransactionLogByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getRrnFilter()).orElse(null),
                                            filter.map(f -> f.getOrigDataElement()).orElse(null),
                                            filter.map(f -> (f.getRespCodeFilter() != null ? f.getRespCodeFilter() : null)).orElse(null),
                                            filter.map(f -> f.getStanFilter()).orElse(null),
                                            filter.map(f -> f.getCnicFilter()).orElse(null),
                                            filter.map(f -> (f.getTransactionCode() != null ? f.getTransactionCode().getTransactionName() : null)).orElse(null),
                                            filter.map(f -> f.getCardNumberFilter()).orElse(null),
                                            filter.map(f -> f.getAccountNumberFilter()).orElse(null),
                                            filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                            filter.map(f -> f.getFileRefNumberFilter()).orElse(null),
                                            filter.map(f -> f.getApiNameFilter()).orElse(null),
                                            filter.map(f -> f.getServiceNameFilter()).orElse(null),
                                            filter.map(f -> f.getDestinationMobileFilter()).orElse(null),
                                            filter.map(f -> (f.getIllicoRequestTransactionCodes() != null ? f.getIllicoRequestTransactionCodes().getTranCode().getApiName() : null)).orElse(null),
                                            filter.map(f -> (f.getIsFinancialFilter() != null ? f.getIsFinancialFilter().getKey() : null )).orElse(null),
                                            filter.map(f -> (f.getTranCurrencyFilter() != null ? f.getTranCurrencyFilter().getKey() : null )).orElse(null),
                                            filter.map(f -> (f.getChannelUIFilter() != null ? f.getChannelUIFilter() : null )).orElse(null),
                                            filter.map(f -> (f.getBillerConfigurationFilter() != null ? f.getBillerConfigurationFilter().getBillerName() : null)).orElse(null),
                                            filter.map(f -> f.getConsumerNumberFilter()).orElse(null),
                                            filter.map(f -> f.getTransactionFromDateTime()).orElse(null),
                                            filter.map(f -> f.getTransactionToDateTime()).orElse(null)

                                    );

                            this.mzGrid.updateGrid(transactionLogList);
                            return transactionLogList.stream();
                        },

                        query -> {
                            Optional<TransactionLogFilter> filter = query.getFilter();
                            return this.transactionLogImplementation.countFindTransactionLogByFilterCriteria(
                                    filter.map(f -> f.getRrnFilter()).orElse(null),
                                    filter.map(f -> f.getOrigDataElement()).orElse(null),
                                    filter.map(f -> (f.getRespCodeFilter() != null ? f.getRespCodeFilter() : null)).orElse(null),
                                    filter.map(f -> f.getStanFilter()).orElse(null),
                                    filter.map(f -> f.getCnicFilter()).orElse(null),
                                    filter.map(f -> (f.getTransactionCode() != null ? f.getTransactionCode().getTransactionName() : null)).orElse(null),
                                    filter.map(f -> f.getCardNumberFilter()).orElse(null),
                                    filter.map(f -> f.getAccountNumberFilter()).orElse(null),
                                    filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                    filter.map(f -> f.getFileRefNumberFilter()).orElse(null),
                                    filter.map(f -> f.getApiNameFilter()).orElse(null),
                                    filter.map(f -> f.getServiceNameFilter()).orElse(null),
                                    filter.map(f -> f.getDestinationMobileFilter()).orElse(null),
                                    filter.map(f -> (f.getIllicoRequestTransactionCodes() != null ? f.getIllicoRequestTransactionCodes().getTranCode().getApiName() : null)).orElse(null),
                                    filter.map(f -> (f.getIsFinancialFilter() != null ? f.getIsFinancialFilter().getKey() : null )).orElse(null),
                                    filter.map(f -> (f.getTranCurrencyFilter() != null ? f.getTranCurrencyFilter().getKey() : null )).orElse(null),
                                    filter.map(f -> (f.getChannelUIFilter() != null ? f.getChannelUIFilter() : null )).orElse(null),
                                    filter.map(f -> (f.getBillerConfigurationFilter() != null ? f.getBillerConfigurationFilter().getBillerName() : null)).orElse(null),
                                    filter.map(f -> f.getConsumerNumberFilter()).orElse(null),
                                    filter.map(f -> f.getTransactionFromDateTime()).orElse(null),
                                    filter.map(f -> f.getTransactionToDateTime()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.transactionLogFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    private DataProvider getBillerConfigurationDataProvider(){
        return (new BillerConfigDataProvider(this.billerConfigImplementation)).getDataProvider();
    }

    private DataProvider getTransactionTypeDataProvider(){
        return (new TransactionTypeDataProvider(this.transactionCodeImplementation)).getDataProvider();
    }

    private DataProvider getChannelDataProvider(){
        return (new ChannelUIDataProvider(this.channelUIImplementation)).getDataProvider();
    }

    private DataProvider getIllicoRequestTransactionTypeDataProvider(){
        return (new IllicoReqTransactionCodesDataProvider(this.illicoReqTransactionCodeImplementation)).getDataProvider();
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }
/// /Added by Samreen Koondhar on 04/11/2025
    public String getRrnValue() {
        return rrn.getValue();

    }
/// end//


public TransactionLogFilter getCurrentFilter() {
    return this.transactionLogFilter;
}
}
