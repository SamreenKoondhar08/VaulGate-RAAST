package com.gmail.moeez.spring.ui.views.ComplianceLog;


import com.gmail.moeez.spring.Backend.GeneralDataProviders.*;
import com.gmail.moeez.spring.Backend.Models.Biller.BillerConfiguration;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.ComplianceLog;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.*;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Biller.BillerConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog.ComplianceLogImplementation;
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

public class ComplianceLogSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(ComplianceLogSearchForm.class);

    private ConfigurableFilterDataProvider<ComplianceLog,Void,ComplianceLogFilter> dp;
    private ComplianceLogFilter complianceLogFilter = new ComplianceLogFilter();
    private MZGrid mzGrid;
    private Integer PageSize = 10;


    private ComplianceLogImplementation complianceLogImplementation;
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
   // private ComboBox<IllicoRequestTransactionCodes> illicoRequestTransactionCodesComboBox = new ComboBox();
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

    public ComplianceLogSearchForm(ComplianceLogImplementation complianceLogImplementation, SwitchRespCodesImplementation switchRespCodesImplementation,
                                   TransactionCodeImplementation transactionCodeImplementation,IllicoReqTransactionCodeImplementation illicoReqTransactionCodeImplementation,
                                   ChannelUIImplementation channelUIImplementation,BillerConfigImplementation billerConfigImplementation) {
        this.mzGrid = new MZGrid();
        this.complianceLogImplementation = complianceLogImplementation;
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

        this.rrn.setPlaceholder(getTranslation("ComplianceLog.rrn"));
//        rrn.setRequiredIndicatorVisible(true); // Hata diya
        this.rrn.setValueChangeMode(ValueChangeMode.EAGER);

        this.rrn.addValueChangeListener(event ->{
            this.complianceLogFilter.setRrnFilter(event.getValue());
            this.cancel.setEnabled(true);
        });

        this.origDataElement.setPlaceholder(getTranslation("ComplianceLog.origDataElement"));
//        origDataElement.setRequiredIndicatorVisible(true); // Hata diya
        this.origDataElement.setValueChangeMode(ValueChangeMode.EAGER);

        this.origDataElement.addValueChangeListener(event ->{
            this.complianceLogFilter.setOrigDataElement(event.getValue());
            this.cancel.setEnabled(true);
        });

//        this.apiName.setPlaceholder(getTranslation("ComplianceLog.apiName"));
//        this.apiName.setRequiredIndicatorVisible(true);
//        this.apiName.setValueChangeMode(ValueChangeMode.EAGER);
//
//        this.apiName.addValueChangeListener(event ->{
//            this.complianceLogFilter.setApiNameFilter(event.getValue());
//            this.cancel.setEnabled(true);
//        });

//        this.serviceName.setPlaceholder(getTranslation("ComplianceLog.serviceName"));
//        this.serviceName.setRequiredIndicatorVisible(true);
//        this.serviceName.addValueChangeListener(event ->{
//            this.complianceLogFilter.setServiceNameFilter(event.getValue());
//        });

        this.destinationMobile.setPlaceholder(getTranslation("ComplianceLog.destMobileNumber"));
//        destinationMobile.setRequiredIndicatorVisible(true); // Hata diya
        this.destinationMobile.setValueChangeMode(ValueChangeMode.EAGER);

        this.destinationMobile.addValueChangeListener(event ->{
            this.complianceLogFilter.setDestinationMobileFilter(event.getValue());
            this.cancel.setEnabled(true);
        });


        ////////Service Name////start
        this.transactionTypeComboBox.setPageSize(this.PageSize);
        this.transactionTypeComboBox.setDataProvider(getTransactionTypeDataProvider());
        this.transactionTypeComboBox.setItemLabelGenerator(transactionCode -> transactionCode.getServiceName());
        this.transactionTypeComboBox.setClearButtonVisible(true);
        this.transactionTypeComboBox.setPlaceholder(getTranslation("ComplianceLog.serviceName"));

        this.transactionTypeComboBox.addValueChangeListener(event -> {
            if (event.getValue() != null) {
                this.complianceLogFilter.setServiceNameFilter(event.getValue().getServiceName());
            } else {
                this.complianceLogFilter.setServiceNameFilter(null);
            }
            this.cancel.setEnabled(true);
        });
/// ////////////////End


        this.channelUIComboBox.setPageSize(this.PageSize);
        this.channelUIComboBox.setDataProvider(getChannelDataProvider());
        this.channelUIComboBox.setItemLabelGenerator(channelUI -> channelUI.getChannelName());
        this.channelUIComboBox.setClearButtonVisible(true);
        this.channelUIComboBox.setPlaceholder(getTranslation("ComplianceLog.channel"));
        this.channelUIComboBox.addValueChangeListener(event ->{
            this.complianceLogFilter.setChannelUIFilter(event.getValue());
            this.cancel.setEnabled(true);
        });


        this.isFinancialComboBox.setDataProvider(DataProvider.ofCollection(EnumCaptions.YesNoBooleanEnum.listOfValues()));
        this.isFinancialComboBox.setItemLabelGenerator(isFinancial -> getTranslation(isFinancial.getName()));
        this.isFinancialComboBox.setClearButtonVisible(true);
        this.isFinancialComboBox.setPlaceholder(getTranslation("ComplianceLog.isFinancial"));
        this.isFinancialComboBox.addValueChangeListener(event -> {
            this.complianceLogFilter.setIsFinancialFilter(event.getValue());
            this.cancel.setEnabled(true);
        });

        this.currencyEnumComboBox.setDataProvider(DataProvider.ofCollection(EnumCaptions.CurrencyEnum.listOfValues()));
        this.currencyEnumComboBox.setItemLabelGenerator(currencyEnum -> getTranslation(currencyEnum.getName()));
        this.currencyEnumComboBox.setClearButtonVisible(true);
        this.currencyEnumComboBox.setPlaceholder(getTranslation("ComplianceLog.TranCurrency"));
        this.currencyEnumComboBox.addValueChangeListener(event -> {
            this.complianceLogFilter.setTranCurrencyFilter(event.getValue());
            this.cancel.setEnabled(true);
        });

        // ; (Yeh extra semicolon tha, hata diya)
//        respCode.setItems(getSwitchRespCodes());
        this.respCode.setPageSize(this.PageSize);
        this.respCode.setDataProvider(getSwitchRespCodesDataProvider());
        this.respCode.setItemLabelGenerator(SwitchRespCodes::toString);
        this.respCode.setClearButtonVisible(true);
        this.respCode.setPlaceholder(getTranslation("ComplianceLog.respCode"));
        this.respCode.addValueChangeListener(event ->{
            this.complianceLogFilter.setRespCodeFilter(event.getValue());
            this.cancel.setEnabled(true);
        });

        this.billerConfigurationComboBox.setPageSize(this.PageSize);
        this.billerConfigurationComboBox.setDataProvider(getBillerConfigurationDataProvider());
        this.billerConfigurationComboBox.setItemLabelGenerator(BillerConfiguration::getBillerName);
        this.billerConfigurationComboBox.setClearButtonVisible(true);
        this.billerConfigurationComboBox.setPlaceholder(getTranslation("ComplianceLog.biller"));
        this.billerConfigurationComboBox.addValueChangeListener(event ->{
            this.complianceLogFilter.setBillerConfigurationFilter(event.getValue());
            this.cancel.setEnabled(true);
        });


        this.stan.setPlaceholder(getTranslation("ComplianceLog.stan"));
//        stan.setRequiredIndicatorVisible(true); // Hata diya
//        stan.setRequired(true); // Hata diya
        this.stan.setValueChangeMode(ValueChangeMode.EAGER);

        this.stan.addValueChangeListener(event ->{
            this.complianceLogFilter.setStanFilter(event.getValue());
            this.cancel.setEnabled(true);
        });


        this.cnic.setPlaceholder(getTranslation("ComplianceLog.cnic"));
//        cnic.setRequiredIndicatorVisible(true); // Hata diya
//        cnic.setRequired(true); // Hata diya
        this.cnic.setValueChangeMode(ValueChangeMode.EAGER);

        this.cnic.addValueChangeListener(event ->{
            this.complianceLogFilter.setCnicFilter(event.getValue());
            this.cancel.setEnabled(true);
        });


        this.cardNumber.setPlaceholder(getTranslation("ComplianceLog.cardNumber"));
//        cardNumber.setRequiredIndicatorVisible(true); // Hata diya
//        cardNumber.setRequired(true); // Hata diya
        this.cardNumber.setValueChangeMode(ValueChangeMode.EAGER);

        this.cardNumber.addValueChangeListener(event ->{
            this.complianceLogFilter.setCardNumberFilter(event.getValue());
            this.cancel.setEnabled(true);
        });

        this.consumerNumber.setPlaceholder(getTranslation("ComplianceLog.consumerNumber"));
//        consumerNumber.setRequiredIndicatorVisible(true); // Hata diya
        this.consumerNumber.setValueChangeMode(ValueChangeMode.EAGER);

        this.consumerNumber.addValueChangeListener(event ->{
            this.complianceLogFilter.setConsumerNumberFilter(event.getValue());
            this.cancel.setEnabled(true);
        });

//        fileRefNumber.setPlaceholder(getTranslation("ComplianceLog.fileRefNumber"));
//        fileRefNumber.setRequiredIndicatorVisible(true);
//        fileRefNumber.setRequired(true);
//        fileRefNumber.addValueChangeListener(event ->{
//            this.complianceLogFilter.setFileRefNumberFilter(event.getValue());
//        });


        this.accountNumber.setPlaceholder(getTranslation("ComplianceLog.accountNumber"));
//        accountNumber.setRequiredIndicatorVisible(true); // Hata diya
//        accountNumber.setRequired(true); // Hata diya
        this.accountNumber.setValueChangeMode(ValueChangeMode.EAGER);

        this.accountNumber.addValueChangeListener(event ->{
            this.complianceLogFilter.setAccountNumberFilter(event.getValue());
            this.cancel.setEnabled(true);
        });


        this.mobileNumber.setPlaceholder(getTranslation("ComplianceLog.mobileNumber"));
//        mobileNumber.setRequiredIndicatorVisible(true); // Hata diya
//        mobileNumber.setRequired(true); // Hata diya
        this.mobileNumber.setValueChangeMode(ValueChangeMode.EAGER);

        this.mobileNumber.addValueChangeListener(event ->{
            this.complianceLogFilter.setMobileNumberFilter(event.getValue());
            this.cancel.setEnabled(true);
        });


        this.tranDateFrom.setPlaceholder(getTranslation("ComplianceLog.FromDate"));
        this.tranDateFrom.setClearButtonVisible(true);
        this.tranDateFrom.setRequired(true); // Mandatory
        this.tranDateFrom.setRequiredIndicatorVisible(true); // Mandatory
        this.tranDateFrom.addValueChangeListener(event ->{
            this.complianceLogFilter.setTranDateFromFilter(event.getValue());
            this.cancel.setEnabled(true);
        });

        this.tranTimeFrom.setPlaceholder(getTranslation("ComplianceLog.FromTime"));
        this.tranTimeFrom.setClearButtonVisible(true);
//        tranTimeFrom.setValue("00:00:00");
//        tranTimeFrom.setPattern("([0-9]|0[0-9]|1[0-9]|2[0-3]):([0-9]|[0-5][0-9]):([0-9]|[0-5][0-9])$");
//        tranTimeFrom.setPreventInvalidInput(true);
        this.tranTimeFrom.addValueChangeListener(event ->{
            this.complianceLogFilter.setTranTimeFromFilter(event.getValue());
            this.cancel.setEnabled(true);
        });


        this.tranDateTo.setClearButtonVisible(true);
        this.tranDateTo.setRequired(true); // Mandatory
        this.tranDateTo.setRequiredIndicatorVisible(true); // Mandatory
        this.tranDateTo.setPlaceholder(getTranslation("ComplianceLog.ToDate"));
        this.tranDateTo.addValueChangeListener(event ->{
            this.complianceLogFilter.setTranDateToFilter(event.getValue());
            this.cancel.setEnabled(true);
        });

//        tranTimeTo.setClearButtonVisible(true);
        this.tranTimeTo.setPlaceholder(getTranslation("ComplianceLog.ToTime"));
        this.tranTimeTo.setClearButtonVisible(true);
//        tranTimeTo.setValue("00:00:00");
//        tranTimeTo.setPattern("([0-9]|0[0-9]|1[0-9]|2[0-3]):([0-9]|[0-5][0-9]):([0-9]|[0-5][0-9])$");
//        tranTimeTo.setPreventInvalidInput(true);
        this.tranTimeTo.addValueChangeListener(event ->{
//            this.complianceLogFilter.setTranTimeToFilter(event.getValue());
            this.complianceLogFilter.setTranTimeToFilter(event.getValue());
            this.cancel.setEnabled(true);
        });

    }
    private void initiateBinder(){
        this.complianceLogFilter.binder.forField(rrn)
                .bind(ComplianceLogFilter::getRrnFilter, ComplianceLogFilter::setRrnFilter);


        ////////Service Name////start
        this.complianceLogFilter.binder.forField(transactionTypeComboBox)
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
        /// //end

        this.complianceLogFilter.binder.forField(origDataElement)
                .bind(ComplianceLogFilter::getOrigDataElement, ComplianceLogFilter::setOrigDataElement);


        this.complianceLogFilter.binder.forField(respCode)
                .bind(ComplianceLogFilter::getRespCodeFilter, ComplianceLogFilter::setRespCodeFilter);


        this.complianceLogFilter.binder.forField(channelUIComboBox)
                .bind(ComplianceLogFilter::getChannelUIFilter, ComplianceLogFilter::setChannelUIFilter);

        this.complianceLogFilter.binder.forField(billerConfigurationComboBox)
                .bind(ComplianceLogFilter::getBillerConfigurationFilter, ComplianceLogFilter::setBillerConfigurationFilter);

        this.complianceLogFilter.binder.forField(stan)
                .bind(ComplianceLogFilter::getStanFilter, ComplianceLogFilter::setStanFilter);

        this.complianceLogFilter.binder.forField(isFinancialComboBox)
                .bind(ComplianceLogFilter::getIsFinancialFilter, ComplianceLogFilter::setIsFinancialFilter);

        this.complianceLogFilter.binder.forField(currencyEnumComboBox)
                .bind(ComplianceLogFilter::getTranCurrencyFilter, ComplianceLogFilter::setTranCurrencyFilter);

        this.complianceLogFilter.binder.forField(cnic)
                .bind(ComplianceLogFilter::getCnicFilter, ComplianceLogFilter::setCnicFilter);

        this.complianceLogFilter.binder.forField(cardNumber)
                .bind(ComplianceLogFilter::getCardNumberFilter, ComplianceLogFilter::setCardNumberFilter);

//        this.complianceLogFilter.binder.forField(fileRefNumber)
//                .bind(ComplianceLogFilter::getFileRefNumberFilter, ComplianceLogFilter::setFileRefNumberFilter);

        this.complianceLogFilter.binder.forField(accountNumber)
                .bind(ComplianceLogFilter::getAccountNumberFilter, ComplianceLogFilter::setAccountNumberFilter);

        this.complianceLogFilter.binder.forField(mobileNumber)
                .bind(ComplianceLogFilter::getMobileNumberFilter, ComplianceLogFilter::setMobileNumberFilter);

//        this.complianceLogFilter.binder.forField(apiName)
//                .bind(ComplianceLogFilter::getApiNameFilter, ComplianceLogFilter::setApiNameFilter);

//        this.complianceLogFilter.binder.forField(serviceName)
//                .bind(ComplianceLogFilter::getServiceNameFilter, ComplianceLogFilter::setServiceNameFilter);

        this.complianceLogFilter.binder.forField(destinationMobile)
                .bind(ComplianceLogFilter::getDestinationMobileFilter, ComplianceLogFilter::setDestinationMobileFilter);

        this.complianceLogFilter.binder.forField(consumerNumber)
                .bind(ComplianceLogFilter::getConsumerNumberFilter, ComplianceLogFilter::setConsumerNumberFilter);

//        this.complianceLogFilter.binder.forField(illicoRequestTransactionCodesComboBox)
//                .bind(ComplianceLogFilter::getIllicoRequestTransactionCodes, ComplianceLogFilter::setIllicoRequestTransactionCodes);

        // TranDateFrom Validator
        this.complianceLogFilter.binder.forField(tranDateFrom)
                .asRequired(getTranslation("main.KindlyProvideAppropriateDateLength")) // Khali hone par error
                .withValidator(
                        TranDateFrom -> (TranDateFrom == null || tranDateTo.getValue() == null)
                                ? true
                                : !TranDateFrom.isAfter(tranDateTo.getValue()),
                        getTranslation("main.KindlyProvideAppropriateDateLength") // Date order galat hone par error
                ).bind(ComplianceLogFilter::getTranDateFromFilter, ComplianceLogFilter::setTranDateFromFilter);

// TranDateTo Validator
        this.complianceLogFilter.binder.forField(tranDateTo)
                .asRequired(getTranslation("main.KindlyProvideAppropriateDateLength")) // Khali hone par error
                .withValidator(
                        TranDateTo -> (TranDateTo == null || tranDateFrom.getValue() == null)
                                ? true
                                : !TranDateTo.isBefore(tranDateFrom.getValue()),
                        getTranslation("main.KindlyProvideAppropriateDateLength") // Date order galat hone par error
                ).bind(ComplianceLogFilter::getTranDateToFilter, ComplianceLogFilter::setTranDateToFilter);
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
        if(UserSessionUtility.checkUserHasPermission(Access.VDN_COMPLIANCE_LOG_TRANSACTIONCODE_DROPDOWN)) {
            this.add(transactionTypeComboBox, 1);
        }
        this.add(cardNumber, 1);
        this.add(accountNumber, 1);
        this.add(mobileNumber, 1);
//        this.add(fileRefNumber, 1);
//        this.add(apiName, 1);
//        this.add(serviceName, 1);
        this.add(destinationMobile, 1);
        this.add(consumerNumber,1);
  //      this.add(illicoRequestTransactionCodesComboBox,1);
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
                       // illicoRequestTransactionCodesComboBox.isEmpty() &&
                        isFinancialComboBox.isEmpty() && currencyEnumComboBox.isEmpty() &&
                        channelUIComboBox.isEmpty() && billerConfigurationComboBox.isEmpty())
                {
                    Logger.info("The ComplianceLogSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The ComplianceLogSearchForm page started and search via  FromDate: "  +tranDateFrom.getValue()+ " FromTime: "+tranTimeFrom.getValue()+ " ToDate: "+tranDateTo.getValue()+ " ToTime: "+tranTimeTo.getValue()+
                            " Reference Number: " + textGenerator(rrn.getValue())+ " Original Txn Ref: " + textGenerator(origDataElement.getValue())+ " Response Code: " +respCode.getValue()+ " STAN: " +textGenerator(stan.getValue())+
                            " CNIC: "+textGenerator(cnic.getValue())+ " TransactionType: " +transactionTypeComboBox.getValue()+ " Card Number: "+textGenerator(cardNumber.getValue())+ " Account Number: " + textGenerator(accountNumber.getValue())+
                            " Mobile Number: " + textGenerator(mobileNumber.getValue())+
//                            " Transaction Type: " +textGenerator(apiName.getValue())+
                            " Destination Mobile Number: " + textGenerator(destinationMobile.getValue())+
                            " Consumer Number: "+textGenerator(consumerNumber.getValue())+
                           // " illico Transaction Type: " + illicoRequestTransactionCodesComboBox.getValue()+
                            " Is Financial: " +isFinancialComboBox.getValue()+ " Transaction Currency: " + currencyEnumComboBox.getValue()+ " Channel: " + channelUIComboBox.getValue()+
                            " Biller: "+ billerConfigurationComboBox.getValue() + "\n");


                }
///////
                this.complianceLogFilter.setTransactionFromDateTime();
                this.complianceLogFilter.setTransactionToDateTime();

                if (this.complianceLogFilter.binder.isValid()) {

                    if(this.dp != null){
                        this.dp.setFilter(this.complianceLogFilter);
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
//                    this.securityLogImplementation.secLog(UserAction.SEARCH, this.complianceLogFilter, ComplianceLogSearchForm.class.getSimpleName());
                    secLog(UserAction.SEARCH, this.complianceLogFilter);
                }
                else {
                    BinderValidationStatus<ComplianceLogFilter> validate = this.complianceLogFilter.binder.validate();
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

            this.complianceLogFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<ComplianceLog,Void,ComplianceLogFilter> getGridDataProvider(){
        DataProvider<ComplianceLog, ComplianceLogFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<ComplianceLogFilter> filter = query.getFilter();
                            List<ComplianceLog> complianceLogList =
                                    this.complianceLogImplementation.findComplianceLogByFilterCriteria(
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

                            this.mzGrid.getNoRecordsBox().setVisible(complianceLogList.size() == 0 ? true : false);
                            this.mzGrid.getMZGridWithHeader().setVisible(complianceLogList.size() > 0 ? true : false);

                            return complianceLogList.stream();
                        },
                        query -> {
                            Optional<ComplianceLogFilter> filter = query.getFilter();
                            return this.complianceLogImplementation.countFindComplianceLogByFilterCriteria(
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
                        }
                );

        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.complianceLogFilter);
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
    public ComplianceLogFilter getCurrentFilter() {
        return this.complianceLogFilter;
    }
/// end//

}
