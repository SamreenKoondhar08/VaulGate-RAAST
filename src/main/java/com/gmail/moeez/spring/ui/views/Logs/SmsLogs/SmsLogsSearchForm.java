package com.gmail.moeez.spring.ui.views.Logs.SmsLogs;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsLogsImplementation;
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
 * Created by Dawood on 3/30/2020.
 */
public class SmsLogsSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(SmsLogsSearchForm.class);

    private SmslogsFilter smslogsFilter = new SmslogsFilter();
    private ConfigurableFilterDataProvider<SMSLogs,Void, SmslogsFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private SmsLogsImplementation smsLogsImplementation;

    //Form Elements
    DatePicker sentDateFrom = new DatePicker();
    TimePicker sentTimeFrom = new TimePicker();
    DatePicker sentDateTo = new DatePicker();
    TimePicker sentTimeTo = new TimePicker();
    TextField mobileNumber = new TextField();
    private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>();



    private Button search;
    private Button cancel;



    public SmsLogsSearchForm(SmsLogsImplementation smsLogsImplementation) {
        this.mzGrid = new MZGrid();
        this.smsLogsImplementation = smsLogsImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields(){
        mobileNumber.setPlaceholder(getTranslation("SmsLogs.MobileNumber"));
        mobileNumber.setValueChangeMode(ValueChangeMode.EAGER);

        mobileNumber.addValueChangeListener(event -> {
            this.smslogsFilter.setMobileNumberFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentDateFrom.setPlaceholder(getTranslation("SmsLogs.FromDate"));
        sentDateFrom.setClearButtonVisible(true);
        sentDateFrom.setRequired(true);
        sentDateFrom.setRequiredIndicatorVisible(true);
        sentDateFrom.addValueChangeListener(event ->{
            this.smslogsFilter.setSentDateFromFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentTimeFrom.setPlaceholder(getTranslation("SmsLogs.FromTime"));
        sentTimeFrom.setClearButtonVisible(true);
        sentTimeFrom.addValueChangeListener(event ->{
            this.smslogsFilter.setSentTimeFromFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentDateTo.setClearButtonVisible(true);
        sentDateTo.setRequired(true);
        sentDateTo.setRequiredIndicatorVisible(true);
        sentDateTo.setPlaceholder(getTranslation("SmsLogs.ToDate"));
        sentDateTo.addValueChangeListener(event ->{
            this.smslogsFilter.setSentDateToFilter(event.getValue());
            cancel.setEnabled(true);
        });

        sentTimeTo.setClearButtonVisible(true);
        sentTimeTo.setPlaceholder(getTranslation("SmsLogs.ToTime"));
        sentTimeTo.addValueChangeListener(event ->{
            this.smslogsFilter.setSentTimeToFilter(event.getValue());
            cancel.setEnabled(true);
        });
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
      //  customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("SmsLogs.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.smslogsFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });


    }

    private void initiateBinder(){
        this.smslogsFilter.getBinder().forField(mobileNumber)
                .bind(SmslogsFilter::getMobileNumberFilter, SmslogsFilter::setMobileNumberFilter);

        this.smslogsFilter.binder.forField(sentDateFrom).withValidator(
                SentDateFrom ->(SentDateFrom == null && sentDateTo.getValue() == null)
                        ? true
                        : SentDateFrom !=null && sentDateTo.getValue() !=null && !SentDateFrom.isAfter(sentDateTo.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(SmslogsFilter::getSentDateFromFilter, SmslogsFilter::setSentDateFromFilter);

        this.smslogsFilter.binder.forField(sentDateTo).withValidator(
                SentDateTo ->(SentDateTo == null && sentDateFrom.getValue() == null)
                        ? true
                        : SentDateTo !=null && sentDateFrom.getValue() !=null && !SentDateTo.isBefore(sentDateFrom.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(SmslogsFilter::getSentDateToFilter, SmslogsFilter::setSentDateToFilter);
    }

    private void initiateForm(){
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

        search.addClickListener(e -> {
            try {
                //////      Added by Hiba 10 Nov 2022  for logs
                if(sentDateFrom.isEmpty() && sentTimeFrom.isEmpty() && sentDateTo.isEmpty() && sentTimeTo.isEmpty() && mobileNumber.isEmpty() && customerTypeEnumComboBox.isEmpty())
                {
                    Logger.info("The SmsLogsSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The SmsLogsSearchForm page started and search via: sentdatefrom: "  +sentDateFrom.getValue()+ " sentTimeFrom: "+sentTimeFrom.getValue()+
                            " sentDateTo: "+sentDateTo.getValue() + " sentTimeTo: " +sentTimeTo.getValue() + " mobilenumber: " + textGenerator(mobileNumber.getValue()) + " CustomerType: " + customerTypeEnumComboBox.getValue() + "\n");

                }

/////
                this.smslogsFilter.setSentFromDateTime();
                this.smslogsFilter.setSentToDateTime();
                if (this.smslogsFilter.binder.isValid())
                {
                    if (this.dp != null) {
                        this.dp.setFilter(this.smslogsFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,smslogsFilter);
                }
                else{
                    BinderValidationStatus<SmslogsFilter> validate = this.smslogsFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
                Thread.sleep(3000);

//
            }catch(Exception ex){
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
            //////
            this.smslogsFilter.binder.readBean(null);
            customerTypeEnumComboBox.clear();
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
        this.add(actions,4);
    }

    private ConfigurableFilterDataProvider<SMSLogs,Void,SmslogsFilter> getGridDataProvider(){
        DataProvider<SMSLogs, SmslogsFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<SmslogsFilter> filter = query.getFilter();
                            List<SMSLogs> smsLogsList =
                                    this.smsLogsImplementation.findAllSmsLogs(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                            filter.map(f -> f.getSentFromDateTime()).orElse(null),
                                            filter.map(f -> f.getSentToDateTime()).orElse(null)

                                    );
                            this.mzGrid.updateGrid(smsLogsList);
                            return smsLogsList.stream();
                        },

                        query -> {
                            Optional<SmslogsFilter> filter = query.getFilter();
                            return this.smsLogsImplementation.countAll(
                                    filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                    filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                    filter.map(f -> f.getSentFromDateTime()).orElse(null),
                                    filter.map(f -> f.getSentToDateTime()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.smslogsFilter);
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
