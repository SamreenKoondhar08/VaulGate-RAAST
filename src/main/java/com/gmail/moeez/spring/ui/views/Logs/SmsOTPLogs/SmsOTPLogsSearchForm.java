package com.gmail.moeez.spring.ui.views.Logs.SmsOTPLogs;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsOTPLogsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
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
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by Dawood on 3/31/2020.
 */
public class SmsOTPLogsSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(SmsOTPLogsSearchForm.class);

    private SmsOTPFilter smsOTPFilter = new SmsOTPFilter();
    private ConfigurableFilterDataProvider<SMSOTPLogs, Void, SmsOTPFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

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


    public SmsOTPLogsSearchForm(SmsOTPLogsImplementation smsOTPLogsImplementation) {
        this.mzGrid = new MZGrid();
        this.smsOTPLogsImplementation = smsOTPLogsImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        mobileNumber.setPlaceholder(getTranslation("SmsOTPLogs.MobileNumber"));
        mobileNumber.setValueChangeMode(ValueChangeMode.EAGER);

        mobileNumber.addValueChangeListener(event -> {
            this.smsOTPFilter.setMobileNumberFilter(event.getValue());
            cancel.setEnabled(true);
        });

        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("SmsOTPLogs.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.smsOTPFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentDateFrom.setPlaceholder(getTranslation("SmsOTPLogs.FromDate"));
        sentDateFrom.setClearButtonVisible(true);
        sentDateFrom.setRequired(true);
        sentDateFrom.setRequiredIndicatorVisible(true);
        sentDateFrom.addValueChangeListener(event ->{
            this.smsOTPFilter.setSentDateFromFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentTimeFrom.setPlaceholder(getTranslation("SmsOTPLogs.FromTime"));
        sentTimeFrom.setClearButtonVisible(true);
        sentTimeFrom.addValueChangeListener(event ->{
            this.smsOTPFilter.setSentTimeFromFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentDateTo.setClearButtonVisible(true);
        sentDateTo.setRequired(true);
        sentDateTo.setRequiredIndicatorVisible(true);
        sentDateTo.setPlaceholder(getTranslation("SmsOTPLogs.ToDate"));
        sentDateTo.addValueChangeListener(event ->{
            this.smsOTPFilter.setSentDateToFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentTimeTo.setClearButtonVisible(true);
        sentTimeTo.setPlaceholder(getTranslation("SmsOTPLogs.ToTime"));
        sentTimeTo.addValueChangeListener(event ->{
            this.smsOTPFilter.setSentTimeToFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
        this.smsOTPFilter.getBinder().forField(mobileNumber)
                .bind(SmsOTPFilter::getMobileNumberFilter, SmsOTPFilter::setMobileNumberFilter);

        this.smsOTPFilter.getBinder().forField(customerTypeEnumComboBox)
                .bind(SmsOTPFilter::getCustomerTypeEnumFilter, SmsOTPFilter::setCustomerTypeEnumFilter);

        this.smsOTPFilter.binder.forField(sentDateFrom).withValidator(
                SentDateFrom ->(SentDateFrom == null && sentDateTo.getValue() == null)
                        ? true
                        : SentDateFrom !=null && sentDateTo.getValue() !=null && !SentDateFrom.isAfter(sentDateTo.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(SmsOTPFilter::getSentDateFromFilter, SmsOTPFilter::setSentDateFromFilter);

        this.smsOTPFilter.binder.forField(sentDateTo).withValidator(
                SentDateTo ->(SentDateTo == null && sentDateFrom.getValue() == null)
                        ? true
                        : SentDateTo !=null && sentDateFrom.getValue() !=null && !SentDateTo.isBefore(sentDateFrom.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(SmsOTPFilter::getSentDateToFilter, SmsOTPFilter::setSentDateToFilter);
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

        this.add(sentDateFrom,1);
        this.add(sentTimeFrom ,1);
        this.add(sentDateTo,1);
        this.add(sentTimeTo ,1);
        this.add(mobileNumber, 1);
        this.add(customerTypeEnumComboBox, 1);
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
             /////   Added by Hiba 10 Nov 2022 for logs
                if(sentDateFrom.isEmpty() && sentTimeFrom.isEmpty() && sentDateTo.isEmpty() && sentTimeTo.isEmpty() && mobileNumber.isEmpty() && customerTypeEnumComboBox.isEmpty())
                {
                    Logger.info("The SmsOTPLogsSearchForm page started and search via wild  \n");
                }

                else
                {
                    Logger.info("The SmsOTPLogsSearchForm page started and search via: sentdatefrom: "  +sentDateFrom.getValue()+ " sentTimeFrom: "+sentTimeFrom.getValue()+
                            " sentDateTo: "+sentDateTo.getValue() + " sentTimeTo: " +sentTimeTo.getValue() + " mobilenumber: " + textGenerator(mobileNumber.getValue())+ " CustomerType: " + customerTypeEnumComboBox.getValue() + "\n");

                }

//////
                this.smsOTPFilter.setSentFromDateTime();
                this.smsOTPFilter.setSentToDateTime();
                if (this.smsOTPFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.smsOTPFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,smsOTPFilter);
                } else {
                    BinderValidationStatus<SmsOTPFilter> validate = this.smsOTPFilter.binder.validate();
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
            //////      Added by Hiba 10 Nov 2022 for logs
            Logger.info("The reset button is pressed \n");
            //////
            this.smsOTPFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<SMSOTPLogs, Void, SmsOTPFilter> getGridDataProvider() {
        DataProvider<SMSOTPLogs, SmsOTPFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<SmsOTPFilter> filter = query.getFilter();
                            List<SMSOTPLogs> smsLogsList =
                                    this.smsOTPLogsImplementation.findAllSmsOTPLogs(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                            filter.map(f -> f.getSentFromDateTime()).orElse(null),
                                            filter.map(f -> f.getSentToDateTime()).orElse(null)
                                    );
                            this.mzGrid.updateGrid(smsLogsList);
                            return smsLogsList.stream();
                        },

                        query -> {
                            Optional<SmsOTPFilter> filter = query.getFilter();
                            return this.smsOTPLogsImplementation.countAll(
                                    filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                    filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                    filter.map(f -> f.getSentFromDateTime()).orElse(null),
                                    filter.map(f -> f.getSentToDateTime()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.smsOTPFilter);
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

