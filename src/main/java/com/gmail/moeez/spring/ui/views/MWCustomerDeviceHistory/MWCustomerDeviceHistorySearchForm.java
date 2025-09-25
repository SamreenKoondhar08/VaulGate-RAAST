package com.gmail.moeez.spring.ui.views.MWCustomerDeviceHistory;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSessionLog;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
//import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.TransactionLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog.TransactionLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
//import com.gmail.moeez.spring.ui.views.MWCustomerSession.TransactionLogFilter;
import com.gmail.moeez.spring.ui.views.TransactionLogging.TransactionLogFilter;
import com.vaadin.flow.component.button.Button;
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
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MWCustomerDeviceHistorySearchForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(this.getClass());
    private ConfigurableFilterDataProvider<TransactionLog, Void, TransactionLogFilter> dp;
    //    private TransactionLogFilter transactionLogFilter = new TransactionLogFilter();
    private TransactionLogFilter transactionLogFilter = new TransactionLogFilter();
    private MZGrid mzGrid;
    private TransactionLogImplementation transactionLogImplementation;

    // Form Elements

    private TextField rrn = new TextField();
    private TextField customerId = new TextField();
    private TextField mobilenumber = new TextField();
    private TextField deviceId = new TextField();


    private DatePicker tranDateFrom = new DatePicker();
    //    private TimePicker tranTimeFrom = new TimePicker();
    private TimePicker tranTimeFrom = new TimePicker();
    private DatePicker tranDateTo = new DatePicker();
    //    private TimePicker tranTimeTo = new TimePicker();
    private TimePicker tranTimeTo = new TimePicker();

    private Button save;
    private Button cancel;

    public MWCustomerDeviceHistorySearchForm(TransactionLogImplementation transactionLogImplementation) {
        this.transactionLogImplementation = transactionLogImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

//    customer_id
//    mobile_number
//    device_id
//    rrn

    private void initiateFormFields() {
        rrn.setPlaceholder(getTranslation("CMSWalletBalanceLog.rrn"));
        rrn.setValueChangeMode(ValueChangeMode.EAGER);
        rrn.addValueChangeListener(event -> {
            this.transactionLogFilter.setRrnFilter(event.getValue());
            cancel.setEnabled(true);
        });

//        businessname.setPlaceholder(getTranslation("MWMerchant.businessname"));
//        businessname.addValueChangeListener(event -> {
//            this.transactionLogFilter.setBusinessnameFilter(event.getValue());
//        });

//        emailaddress.setPlaceholder(getTranslation("MWMerchant.emailaddress"));
//        emailaddress.addValueChangeListener(event -> {
//            this.transactionLogFilter.setEmailaddressFilter(event.getValue());
//        });

//        customerId.setPlaceholder(getTranslation("MWCustomer.customerId"));
//        customerId.setValueChangeMode(ValueChangeMode.EAGER);
//
//        customerId.addValueChangeListener(event -> {
//            this.transactionLogFilter.setCustomeridFilter(event.getValue());
//            cancel.setEnabled(true);
//        });

        mobilenumber.setPlaceholder(getTranslation("MWCustomer.mobileNumber"));
        mobilenumber.setValueChangeMode(ValueChangeMode.EAGER);

        mobilenumber.addValueChangeListener(event -> {
            this.transactionLogFilter.setMobileNumberFilter(event.getValue());
            cancel.setEnabled(true);
        });

        deviceId.setPlaceholder(getTranslation("WebServiceSecurityParameters.deviceId"));
        deviceId.setValueChangeMode(ValueChangeMode.EAGER);

        deviceId.addValueChangeListener(event -> {
            this.transactionLogFilter.setCnicFilter(event.getValue());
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
            Logger.info(String.valueOf(this.transactionLogFilter.getTranDateToFilter()));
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
            Logger.info(String.valueOf(this.transactionLogFilter.getTranDateFromFilter()));
            this.transactionLogFilter.setTranTimeToFilter(event.getValue());
            cancel.setEnabled(true);
        });




//        merchantid.setPlaceholder(getTranslation("MWMerchant.merchantid"));
//        merchantid.addValueChangeListener(event -> {
//            this.mwMerchantsFilters.setMerchantidFilter(event.getValue());
//        });
//
//        merchantcode.setPlaceholder(getTranslation("MWMerchant.merchantcode"));
//        merchantcode.addValueChangeListener(event -> {
//            this.mwMerchantsFilters.setMerchantcodeFilter(event.getValue());
//        });
//
//        token.setPlaceholder(getTranslation("MWMerchant.token"));
//        token.addValueChangeListener(event -> {
//            this.mwMerchantsFilters.setToken(event.getValue());
//        });


    }

    private void initiateBinder() {
//        this.cmsCustomerFilter.binder.forField(customerId)
//                .bind(MWCustomerFilter::getCustomerIdFilter, MWCustomerFilter::setCustomerIdFilter);

        this.transactionLogFilter.binder.forField(rrn)
                .bind(TransactionLogFilter::getRrnFilter, TransactionLogFilter::setRrnFilter);

//        this.transactionLogFilter.binder.forField(customerId)
//                .bind(TransactionLogFilter::getCustomeridFilter, TransactionLogFilter::setCustomeridFilter);

        this.transactionLogFilter.binder.forField(mobilenumber)
                .bind(TransactionLogFilter::getMobileNumberFilter, TransactionLogFilter::setMobileNumberFilter);

        this.transactionLogFilter.binder.forField(deviceId)
                .bind(TransactionLogFilter::getCnicFilter, TransactionLogFilter::setCnicFilter);

        this.transactionLogFilter.binder.forField(tranDateFrom).withValidator(
                TranDateFrom ->(TranDateFrom == null && tranDateTo.getValue() == null)
                        ? true
                        : TranDateFrom !=null && tranDateTo.getValue() !=null && !TranDateFrom.isAfter(tranDateTo.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(TransactionLogFilter::getTranDateFromFilter, TransactionLogFilter::setTranDateFromFilter);

        this.transactionLogFilter.binder.forField(tranDateTo).withValidator(
                TranDateTo ->(TranDateTo == null && tranDateFrom.getValue() == null)
                        ? true
                        : TranDateTo !=null && tranDateFrom.getValue() !=null && !TranDateTo.isBefore(tranDateFrom.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(TransactionLogFilter::getTranDateToFilter, TransactionLogFilter::setTranDateToFilter);

//        this.transactionLogFilter.binder.forField(emailaddress)
//                .bind(MWMerchantsSessionFilters::getEmailaddressFilter, MWMerchantsSessionFilters::setEmailaddressFilter);

//        this.mwMerchantsFilters.binder.forField(merchantid)
//                .bind(MWCustomerSessionFilters::getMerchantidFilter, MWCustomerSessionFilters::setMerchantidFilter);
//
//        this.mwMerchantsFilters.binder.forField(merchantcode)
//                .bind(MWCustomerSessionFilters::getMerchantcodeFilter, MWCustomerSessionFilters::setMerchantcodeFilter);
//
//        this.mwMerchantsFilters.binder.forField(businessname)
//                .bind(MWCustomerSessionFilters::getBusinessnameFilter, MWCustomerSessionFilters::setBusinessnameFilter);
//
//        this.mwMerchantsFilters.binder.forField(token)
//                .bind(MWCustomerSessionFilters::getToken, MWCustomerSessionFilters::setToken);
    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 3,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4,
                        ResponsiveStep.LabelsPosition.TOP));

        this.add(tranDateFrom,1);
        this.add(tranTimeFrom ,1);
        this.add(tranDateTo,1);
        this.add(tranTimeTo ,1);
        this.add(rrn, 1);
//        this.add(customerId, 1);
        this.add(mobilenumber, 1);
        this.add(deviceId, 4);


        this.addClassName("custom-form");

        save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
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
//////      Added by Hiba 10 Nov 2022 for logs
                if(rrn.isEmpty() && customerId.isEmpty() && mobilenumber.isEmpty() )
                {
                    Logger.info("The CustomerSessionSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The CustomerSessionSearchForm page started and search via: username: "  +textGenerator(mobilenumber.getValue())+ " customerID: "+textGenerator(customerId.getValue())+
                            " mobilenumber: "+textGenerator(mobilenumber.getValue())+ "\n");

                }

                this.transactionLogFilter.setTransactionFromDateTime();
                this.transactionLogFilter.setTransactionToDateTime();

//////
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
                    secLog(UserAction.SEARCH, this.transactionLogFilter);
                } else {
                    BinderValidationStatus<TransactionLogFilter> validate = this.transactionLogFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
                Thread.sleep(3000);

//
            } catch (Exception ex) {
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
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
//////      Added by Hiba 10 Nov 2022 for logs
            Logger.info("The reset button is pressed \n");
///
            this.transactionLogFilter.binder.readBean(null);

            if (this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions, 4);
    }

    private ConfigurableFilterDataProvider<TransactionLog, Void, TransactionLogFilter> getGridDataProvider() {
        DataProvider<TransactionLog, TransactionLogFilter> dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {

                            long startTime = System.nanoTime(); // Start timer

                            Optional<TransactionLogFilter> filter = query.getFilter();
                            List<TransactionLog> list =
                                    this.transactionLogImplementation.findLogInAndLogOutEntries(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getRrnFilter()).orElse(null),
//                                            filter.map(f -> f.getCustomeridFilter()).orElse(null),
                                            filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                            filter.map(f -> f.getCnicFilter()).orElse(null),
                                            filter.map(f -> f.getTransactionFromDateTime()).orElse(null),
                                            filter.map(f -> f.getTransactionToDateTime()).orElse(null)
                                    );


                            long endTime = System.nanoTime(); // End timer
                            long timeTakenMs = (endTime - startTime) / 1_000_000;
                            Logger.info("Time taken to fetch results from DB: " + timeTakenMs + " ms");

                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },

                        query -> {
                            Optional<TransactionLogFilter> filter = query.getFilter();

                            return this.transactionLogImplementation.countLogInAndLogOutEntries(
                                    filter.map(f -> f.getRrnFilter()).orElse(null),
//                                            filter.map(f -> f.getCustomeridFilter()).orElse(null),
                                    filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                    filter.map(f -> f.getCnicFilter()).orElse(null),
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

    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }
}
