package com.gmail.moeez.spring.ui.views.Logs.SmsOTPAuditLogging;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogsAuditLogging;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsOTPAuditLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsOTPLogsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.Logs.SmsOTPLogs.SmsOTPFilter;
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
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by Huzaifa on 10/6/2022.
 */
public class SmsOTPAuditLoggingSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(SmsOTPAuditLoggingSearchForm.class);

    private SmsOTPAuditLoggingFilter smsOTPAuditLoggingFilter = new SmsOTPAuditLoggingFilter();
    private ConfigurableFilterDataProvider<SMSOTPLogsAuditLogging, Void, SmsOTPAuditLoggingFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private SmsOTPAuditLoggingImplementation smsOTPAuditLoggingImplementation;
    private SmsOTPLogsImplementation smsOTPLogsImplementation;

    //Form Elements
    DatePicker sentDateFrom = new DatePicker();
    TimePicker sentTimeFrom = new TimePicker();
    DatePicker sentDateTo = new DatePicker();
    TimePicker sentTimeTo = new TimePicker();
    private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>();
    TextField mobileNumber = new TextField();

    private Button search;
    private Button cancel;


    public SmsOTPAuditLoggingSearchForm(SmsOTPAuditLoggingImplementation smsOTPAuditLoggingImplementation) {
        this.mzGrid = new MZGrid();
        this.smsOTPAuditLoggingImplementation = smsOTPAuditLoggingImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        mobileNumber.setPlaceholder(getTranslation("SmsOTPLogs.MobileNumber"));
        mobileNumber.setValueChangeMode(ValueChangeMode.EAGER);

        mobileNumber.addValueChangeListener(event -> {
            this.smsOTPAuditLoggingFilter.setMobileNumberFilter(event.getValue());
            cancel.setEnabled(true);
        });

        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("SmsOTPLogs.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.smsOTPAuditLoggingFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });


//        sentDateFrom.setPlaceholder(getTranslation("SmsOTPLogs.FromDate"));
//        sentDateFrom.setClearButtonVisible(true);
//        sentDateFrom.setRequired(true);
//        sentDateFrom.setRequiredIndicatorVisible(true);
//        sentDateFrom.addValueChangeListener(event ->{
//            this.smsOTPAuditLoggingFilter.setSentDateFromFilter(event.getValue());
//        });
//
//
//        sentTimeFrom.setPlaceholder(getTranslation("SmsOTPLogs.FromTime"));
//        sentTimeFrom.setClearButtonVisible(true);
//        sentTimeFrom.addValueChangeListener(event ->{
//            this.smsOTPAuditLoggingFilter.setSentTimeFromFilter(event.getValue());
//        });
//
//
//        sentDateTo.setClearButtonVisible(true);
//        sentDateTo.setRequired(true);
//        sentDateTo.setRequiredIndicatorVisible(true);
//        sentDateTo.setPlaceholder(getTranslation("SmsOTPLogs.ToDate"));
//        sentDateTo.addValueChangeListener(event ->{
//            this.smsOTPAuditLoggingFilter.setSentDateToFilter(event.getValue());
//        });
//
//
//        sentTimeTo.setClearButtonVisible(true);
//        sentTimeTo.setPlaceholder(getTranslation("SmsOTPLogs.ToTime"));
//        sentTimeTo.addValueChangeListener(event ->{
//            this.smsOTPAuditLoggingFilter.setSentTimeToFilter(event.getValue());
//        });
    }

    private void initiateBinder() {
        this.smsOTPAuditLoggingFilter.getBinder().forField(mobileNumber)
                .bind(SmsOTPAuditLoggingFilter::getMobileNumberFilter, SmsOTPAuditLoggingFilter::setMobileNumberFilter);

        this.smsOTPAuditLoggingFilter.getBinder().forField(customerTypeEnumComboBox)
                .bind(SmsOTPAuditLoggingFilter::getCustomerTypeEnumFilter, SmsOTPAuditLoggingFilter::setCustomerTypeEnumFilter);

//        this.smsOTPAuditLoggingFilter.binder.forField(sentDateFrom).withValidator(
//                SentDateFrom ->(SentDateFrom == null && sentDateTo.getValue() == null)
//                        ? true
//                        : SentDateFrom !=null && sentDateTo.getValue() !=null && !SentDateFrom.isAfter(sentDateTo.getValue()),
//                getTranslation("main.KindlyProvideAppropriateDateLength")
//        ).bind(SmsOTPAuditLoggingFilter::getSentDateFromFilter, SmsOTPAuditLoggingFilter::setSentDateFromFilter);
//
//        this.smsOTPAuditLoggingFilter.binder.forField(sentDateTo).withValidator(
//                SentDateTo ->(SentDateTo == null && sentDateFrom.getValue() == null)
//                        ? true
//                        : SentDateTo !=null && sentDateFrom.getValue() !=null && !SentDateTo.isBefore(sentDateFrom.getValue()),
//                getTranslation("main.KindlyProvideAppropriateDateLength")
//        ).bind(SmsOTPAuditLoggingFilter::getSentDateToFilter, SmsOTPAuditLoggingFilter::setSentDateToFilter);
    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4,
                        ResponsiveStep.LabelsPosition.TOP));
//        this.add(sentDateFrom,1);
//        this.add(sentTimeFrom ,1);
//        this.add(sentDateTo,1);
//        this.add(sentTimeTo ,1);
        this.add(mobileNumber, 2);
        this.add(customerTypeEnumComboBox, 2);
        this.addClassName("custom-form");

        search = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        search.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        // Added by hiba for disabling multiple clicks
        cancel.setEnabled(false);
        search.setDisableOnClick(true);
        search.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);
        ////

////
        search.addClickListener(e -> {
            try {
//////      Added by Hiba 10 Nov 2022  for logs
                if(mobileNumber.isEmpty() && customerTypeEnumComboBox.isEmpty())
                {
                    Logger.info("The SmsOTPAuditLoggingSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The SmsOTPAuditLoggingSearchForm page started and search via  : mobilenumber: "  +textGenerator(mobileNumber.getValue())+ " CustomerType: "+ customerTypeEnumComboBox.getValue() + "\n");

                }
//////
                this.smsOTPAuditLoggingFilter.setSentFromDateTime();
                this.smsOTPAuditLoggingFilter.setSentToDateTime();
                if (this.smsOTPAuditLoggingFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.smsOTPAuditLoggingFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,smsOTPAuditLoggingFilter);
                } else {
                    BinderValidationStatus<SmsOTPAuditLoggingFilter> validate = this.smsOTPAuditLoggingFilter.binder.validate();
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
                search.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);


            }
            ////


        });
//
        cancel.addClickListener(e -> {
            //////      Added by Hiba 10 Nov 2022  for logs
            Logger.info("The reset button is pressed \n");
/////
            this.smsOTPAuditLoggingFilter.binder.readBean(null);
            sentDateFrom.clear();
            sentDateTo.clear();
            sentTimeFrom.clear();
            sentTimeTo.clear();
            if (this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(search, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions, 4);
    }

    private ConfigurableFilterDataProvider<SMSOTPLogsAuditLogging, Void, SmsOTPAuditLoggingFilter> getGridDataProvider() {
        DataProvider<SMSOTPLogsAuditLogging, SmsOTPAuditLoggingFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<SmsOTPAuditLoggingFilter> filter = query.getFilter();
                            List<SMSOTPLogsAuditLogging> smsLogsList =
                                    this.smsOTPAuditLoggingImplementation.findAllSmsOTPLogs(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null)
                                    );
                            this.mzGrid.updateGrid(smsLogsList);
                            return smsLogsList.stream();
                        },

                        query -> {
                            Optional<SmsOTPAuditLoggingFilter> filter = query.getFilter();
                            return this.smsOTPAuditLoggingImplementation.countAll(
                                    filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                    filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null)

                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.smsOTPAuditLoggingFilter);
        return this.dp;

    }


    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }


    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }


}

