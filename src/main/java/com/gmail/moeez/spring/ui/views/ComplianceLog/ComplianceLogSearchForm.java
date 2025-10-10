package com.gmail.moeez.spring.ui.views.ComplianceLog;


import com.gmail.moeez.spring.Backend.GeneralDataProviders.*;
import com.gmail.moeez.spring.Backend.Models.Biller.BillerConfiguration;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.ComplianceLog;
import com.gmail.moeez.spring.Backend.Models.IllicoRequestTransactionCodes;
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
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;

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
    private ComboBox<IllicoRequestTransactionCodes> illicoRequestTransactionCodesComboBox = new ComboBox();
    private ComboBox<EnumCaptions.YesNoBooleanEnum> isFinancialComboBox = new ComboBox<>();
    private ComboBox<EnumCaptions.CurrencyEnum> currencyEnumComboBox = new ComboBox<>();
    private ComboBox<ChannelUI> channelUIComboBox = new ComboBox<>();
    private ComboBox<BillerConfiguration> billerConfigurationComboBox = new ComboBox();

    //    private TextField serviceName = new TextField();
    private TextField apiName = new TextField();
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

        rrn.setPlaceholder(getTranslation("ComplianceLog.rrn"));
        rrn.setRequiredIndicatorVisible(true);
        rrn.setValueChangeMode(ValueChangeMode.EAGER);

        rrn.addValueChangeListener(event ->{
            this.complianceLogFilter.setRrnFilter(event.getValue());
            cancel.setEnabled(true);
        });

        origDataElement.setPlaceholder(getTranslation("ComplianceLog.origDataElement"));
        origDataElement.setRequiredIndicatorVisible(true);
        origDataElement.setValueChangeMode(ValueChangeMode.EAGER);

        origDataElement.addValueChangeListener(event ->{
            this.complianceLogFilter.setOrigDataElement(event.getValue());
            cancel.setEnabled(true);
        });

        apiName.setPlaceholder(getTranslation("ComplianceLog.apiName"));
        apiName.setRequiredIndicatorVisible(true);
        apiName.setValueChangeMode(ValueChangeMode.EAGER);

        apiName.addValueChangeListener(event ->{
            this.complianceLogFilter.setApiNameFilter(event.getValue());
            cancel.setEnabled(true);
        });

//        serviceName.setPlaceholder(getTranslation("ComplianceLog.serviceName"));
//        serviceName.setRequiredIndicatorVisible(true);
//        serviceName.addValueChangeListener(event ->{
//            this.complianceLogFilter.setServiceNameFilter(event.getValue());
//        });

        destinationMobile.setPlaceholder(getTranslation("ComplianceLog.destMobileNumber"));
        destinationMobile.setRequiredIndicatorVisible(true);
        destinationMobile.setValueChangeMode(ValueChangeMode.EAGER);

        destinationMobile.addValueChangeListener(event ->{
            this.complianceLogFilter.setDestinationMobileFilter(event.getValue());
            cancel.setEnabled(true);
        });

        transactionTypeComboBox.setPageSize(this.PageSize);
        transactionTypeComboBox.setDataProvider(getTransactionTypeDataProvider());
        transactionTypeComboBox.setItemLabelGenerator(transactionCode -> transactionCode.getServiceName());
        transactionTypeComboBox.setClearButtonVisible(true);
        transactionTypeComboBox.setPlaceholder(getTranslation("ComplianceLog.transactionType"));
        transactionTypeComboBox.addValueChangeListener(event ->{
            this.complianceLogFilter.setTransactionCode(event.getValue());
            cancel.setEnabled(true);
        });

        channelUIComboBox.setPageSize(this.PageSize);
        channelUIComboBox.setDataProvider(getChannelDataProvider());
        channelUIComboBox.setItemLabelGenerator(channelUI -> channelUI.getChannelName());
        channelUIComboBox.setClearButtonVisible(true);
        channelUIComboBox.setPlaceholder(getTranslation("ComplianceLog.channel"));
        channelUIComboBox.addValueChangeListener(event ->{
            this.complianceLogFilter.setChannelUIFilter(event.getValue());
            cancel.setEnabled(true);
        });

        illicoRequestTransactionCodesComboBox.setPageSize(this.PageSize);
        illicoRequestTransactionCodesComboBox.setDataProvider(getIllicoRequestTransactionTypeDataProvider());
        illicoRequestTransactionCodesComboBox.setItemLabelGenerator(illicoRequestTransactionCodes -> illicoRequestTransactionCodes.getTranCode() != null ? illicoRequestTransactionCodes.getTranCode().getApiName() : illicoRequestTransactionCodes.getDescription());
        illicoRequestTransactionCodesComboBox.setClearButtonVisible(true);
        illicoRequestTransactionCodesComboBox.setPlaceholder(getTranslation("ComplianceLog.illicoTransactionType"));
        illicoRequestTransactionCodesComboBox.addValueChangeListener(event ->{
            this.complianceLogFilter.setIllicoRequestTransactionCodes(event.getValue());
            cancel.setEnabled(true);
        });

        this.isFinancialComboBox.setDataProvider(DataProvider.ofCollection(EnumCaptions.YesNoBooleanEnum.listOfValues()));
        this.isFinancialComboBox.setItemLabelGenerator(isFinancial -> getTranslation(isFinancial.getName()));
        this.isFinancialComboBox.setClearButtonVisible(true);
        this.isFinancialComboBox.setPlaceholder(getTranslation("ComplianceLog.isFinancial"));
        this.isFinancialComboBox.addValueChangeListener(event -> {
            this.complianceLogFilter.setIsFinancialFilter(event.getValue());
            cancel.setEnabled(true);
        });

        this.currencyEnumComboBox.setDataProvider(DataProvider.ofCollection(EnumCaptions.CurrencyEnum.listOfValues()));
        this.currencyEnumComboBox.setItemLabelGenerator(currencyEnum -> getTranslation(currencyEnum.getName()));
        this.currencyEnumComboBox.setClearButtonVisible(true);
        this.currencyEnumComboBox.setPlaceholder(getTranslation("ComplianceLog.TranCurrency"));
        this.currencyEnumComboBox.addValueChangeListener(event -> {
            this.complianceLogFilter.setTranCurrencyFilter(event.getValue());
            cancel.setEnabled(true);
        });

        ;
//        respCode.setItems(getSwitchRespCodes());
        respCode.setPageSize(this.PageSize);
        respCode.setDataProvider(getSwitchRespCodesDataProvider());
        respCode.setItemLabelGenerator(SwitchRespCodes::toString);
        respCode.setClearButtonVisible(true);
        respCode.setPlaceholder(getTranslation("ComplianceLog.respCode"));
        respCode.addValueChangeListener(event ->{
            this.complianceLogFilter.setRespCodeFilter(event.getValue());
            cancel.setEnabled(true);
        });

        billerConfigurationComboBox.setPageSize(this.PageSize);
        billerConfigurationComboBox.setDataProvider(getBillerConfigurationDataProvider());
        billerConfigurationComboBox.setItemLabelGenerator(BillerConfiguration::getBillerName);
        billerConfigurationComboBox.setClearButtonVisible(true);
        billerConfigurationComboBox.setPlaceholder(getTranslation("ComplianceLog.biller"));
        billerConfigurationComboBox.addValueChangeListener(event ->{
            this.complianceLogFilter.setBillerConfigurationFilter(event.getValue());
            cancel.setEnabled(true);
        });


        stan.setPlaceholder(getTranslation("ComplianceLog.stan"));
        stan.setRequiredIndicatorVisible(true);
        stan.setRequired(true);
        stan.setValueChangeMode(ValueChangeMode.EAGER);

        stan.addValueChangeListener(event ->{
            this.complianceLogFilter.setStanFilter(event.getValue());
            cancel.setEnabled(true);
        });


        cnic.setPlaceholder(getTranslation("ComplianceLog.cnic"));
        cnic.setRequiredIndicatorVisible(true);
        cnic.setRequired(true);
        cnic.setValueChangeMode(ValueChangeMode.EAGER);

        cnic.addValueChangeListener(event ->{
            this.complianceLogFilter.setCnicFilter(event.getValue());
            cancel.setEnabled(true);
        });


        cardNumber.setPlaceholder(getTranslation("ComplianceLog.cardNumber"));
        cardNumber.setRequiredIndicatorVisible(true);
        cardNumber.setRequired(true);
        cardNumber.setValueChangeMode(ValueChangeMode.EAGER);

        cardNumber.addValueChangeListener(event ->{
            this.complianceLogFilter.setCardNumberFilter(event.getValue());
            cancel.setEnabled(true);
        });

        consumerNumber.setPlaceholder(getTranslation("ComplianceLog.consumerNumber"));
        consumerNumber.setRequiredIndicatorVisible(true);
        consumerNumber.setValueChangeMode(ValueChangeMode.EAGER);

        consumerNumber.addValueChangeListener(event ->{
            this.complianceLogFilter.setConsumerNumberFilter(event.getValue());
            cancel.setEnabled(true);
        });

//        fileRefNumber.setPlaceholder(getTranslation("ComplianceLog.fileRefNumber"));
//        fileRefNumber.setRequiredIndicatorVisible(true);
//        fileRefNumber.setRequired(true);
//        fileRefNumber.addValueChangeListener(event ->{
//            this.complianceLogFilter.setFileRefNumberFilter(event.getValue());
//        });


        accountNumber.setPlaceholder(getTranslation("ComplianceLog.accountNumber"));
        accountNumber.setRequiredIndicatorVisible(true);
        accountNumber.setRequired(true);
        accountNumber.setValueChangeMode(ValueChangeMode.EAGER);

        accountNumber.addValueChangeListener(event ->{
            this.complianceLogFilter.setAccountNumberFilter(event.getValue());
            cancel.setEnabled(true);
        });


        mobileNumber.setPlaceholder(getTranslation("ComplianceLog.mobileNumber"));
        mobileNumber.setRequiredIndicatorVisible(true);
        mobileNumber.setRequired(true);
        mobileNumber.setValueChangeMode(ValueChangeMode.EAGER);

        mobileNumber.addValueChangeListener(event ->{
            this.complianceLogFilter.setMobileNumberFilter(event.getValue());
            cancel.setEnabled(true);
        });


        tranDateFrom.setPlaceholder(getTranslation("ComplianceLog.FromDate"));
        tranDateFrom.setClearButtonVisible(true);
        tranDateFrom.setRequired(true);
        tranDateFrom.setRequiredIndicatorVisible(true);
        tranDateFrom.addValueChangeListener(event ->{
            this.complianceLogFilter.setTranDateFromFilter(event.getValue());
            cancel.setEnabled(true);
        });

        tranTimeFrom.setPlaceholder(getTranslation("ComplianceLog.FromTime"));
        tranTimeFrom.setClearButtonVisible(true);
//        tranTimeFrom.setValue("00:00:00");
//        tranTimeFrom.setPattern("([0-9]|0[0-9]|1[0-9]|2[0-3]):([0-9]|[0-5][0-9]):([0-9]|[0-5][0-9])$");
//        tranTimeFrom.setPreventInvalidInput(true);
        tranTimeFrom.addValueChangeListener(event ->{
            this.complianceLogFilter.setTranTimeFromFilter(event.getValue());
            cancel.setEnabled(true);
        });


        tranDateTo.setClearButtonVisible(true);
        tranDateTo.setRequired(true);
        tranDateTo.setRequiredIndicatorVisible(true);
        tranDateTo.setPlaceholder(getTranslation("ComplianceLog.ToDate"));
        tranDateTo.addValueChangeListener(event ->{
            this.complianceLogFilter.setTranDateToFilter(event.getValue());
            cancel.setEnabled(true);
        });

//        tranTimeTo.setClearButtonVisible(true);
        tranTimeTo.setPlaceholder(getTranslation("ComplianceLog.ToTime"));
        tranTimeTo.setClearButtonVisible(true);
//        tranTimeTo.setValue("00:00:00");
//        tranTimeTo.setPattern("([0-9]|0[0-9]|1[0-9]|2[0-3]):([0-9]|[0-5][0-9]):([0-9]|[0-5][0-9])$");
//        tranTimeTo.setPreventInvalidInput(true);
        tranTimeTo.addValueChangeListener(event ->{
//            this.complianceLogFilter.setTranTimeToFilter(event.getValue());
            this.complianceLogFilter.setTranTimeToFilter(event.getValue());
            cancel.setEnabled(true);
        });

    }

    private void initiateBinder(){
        this.complianceLogFilter.binder.forField(rrn)
                .bind(ComplianceLogFilter::getRrnFilter, ComplianceLogFilter::setRrnFilter);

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

        this.complianceLogFilter.binder.forField(apiName)
                .bind(ComplianceLogFilter::getApiNameFilter, ComplianceLogFilter::setApiNameFilter);

//        this.complianceLogFilter.binder.forField(serviceName)
//                .bind(ComplianceLogFilter::getServiceNameFilter, ComplianceLogFilter::setServiceNameFilter);

        this.complianceLogFilter.binder.forField(destinationMobile)
                .bind(ComplianceLogFilter::getDestinationMobileFilter, ComplianceLogFilter::setDestinationMobileFilter);

        this.complianceLogFilter.binder.forField(consumerNumber)
                .bind(ComplianceLogFilter::getConsumerNumberFilter, ComplianceLogFilter::setConsumerNumberFilter);

        this.complianceLogFilter.binder.forField(illicoRequestTransactionCodesComboBox)
                .bind(ComplianceLogFilter::getIllicoRequestTransactionCodes, ComplianceLogFilter::setIllicoRequestTransactionCodes);

        this.complianceLogFilter.binder.forField(tranDateFrom).withValidator(
                TranDateFrom ->(TranDateFrom == null && tranDateTo.getValue() == null)
                        ? true
                        : TranDateFrom !=null && tranDateTo.getValue() !=null && !TranDateFrom.isAfter(tranDateTo.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(ComplianceLogFilter::getTranDateFromFilter, ComplianceLogFilter::setTranDateFromFilter);

        this.complianceLogFilter.binder.forField(tranDateTo).withValidator(
                TranDateTo ->(TranDateTo == null && tranDateFrom.getValue() == null)
                        ? true
                        : TranDateTo !=null && tranDateFrom.getValue() !=null && !TranDateTo.isBefore(tranDateFrom.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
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
        this.add(apiName, 1);
//        this.add(serviceName, 1);
        this.add(destinationMobile, 1);
        this.add(consumerNumber,1);
        this.add(illicoRequestTransactionCodesComboBox,1);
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
                        apiName.isEmpty() && destinationMobile.isEmpty() &&
                        consumerNumber.isEmpty() && illicoRequestTransactionCodesComboBox.isEmpty() &&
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
                            " Mobile Number: " + textGenerator(mobileNumber.getValue())+ " Transaction Type: " +textGenerator(apiName.getValue())+ " Destination Mobile Number: " + textGenerator(destinationMobile.getValue())+
                            " Consumer Number: "+textGenerator(consumerNumber.getValue())+ " illico Transaction Type: " + illicoRequestTransactionCodesComboBox.getValue()+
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



}
