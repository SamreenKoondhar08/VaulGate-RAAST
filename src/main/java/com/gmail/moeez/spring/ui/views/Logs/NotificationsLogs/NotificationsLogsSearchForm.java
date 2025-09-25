package com.gmail.moeez.spring.ui.views.Logs.NotificationsLogs;


import com.gmail.moeez.spring.Backend.GeneralDataProviders.CMSCustomerDataProvider;
import com.gmail.moeez.spring.Backend.GeneralDataProviders.MWCustomerDataProvider;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsLogs;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.NotificationsLogsImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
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
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


/**
 * Created by Dawood on 3/31/2020.
 */
public class NotificationsLogsSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(NotificationsLogsSearchForm.class);

    private NotificationsLogsFilter notificationsLogsFilter = new NotificationsLogsFilter();
    private ConfigurableFilterDataProvider<NotificationsLogs, Void, NotificationsLogsFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private NotificationsLogsImplementation notificationsLogsImplementation;
    private MWCustomerImplementation mwCustomerImplementation;

    //Form Elements
    DatePicker sentDateFrom = new DatePicker();
    TimePicker sentTimeFrom = new TimePicker();
    DatePicker sentDateTo = new DatePicker();
    TimePicker sentTimeTo = new TimePicker();
    private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>();
    ComboBox<MWCustomer> customerComboBox = new ComboBox<>();

    private Button search;
    private Button cancel;


    public NotificationsLogsSearchForm(NotificationsLogsImplementation notificationsLogsImplementation, MWCustomerImplementation mwCustomerImplementation) {
        this.mzGrid = new MZGrid();
        this.notificationsLogsImplementation = notificationsLogsImplementation;
        this.mwCustomerImplementation = mwCustomerImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("NotificationsLogs.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.notificationsLogsFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });

        customerComboBox.setDataProvider(getMWCustomer());
        customerComboBox.setItemLabelGenerator(customer ->  (customer.getFirstname() + " " + (customer.getLastname() != null ? customer.getLastname() : "")));
        customerComboBox.setClearButtonVisible(true);
        customerComboBox.setPlaceholder(getTranslation("NotificationsLogs.Customer"));
        customerComboBox.addValueChangeListener(event ->{
            this.notificationsLogsFilter.setCustomerNameFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentDateFrom.setPlaceholder(getTranslation("NotificationsLogs.FromDate"));
        sentDateFrom.setClearButtonVisible(true);
        sentDateFrom.setRequired(true);
        sentDateFrom.setRequiredIndicatorVisible(true);
        sentDateFrom.addValueChangeListener(event ->{
            this.notificationsLogsFilter.setSentDateFromFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentTimeFrom.setPlaceholder(getTranslation("NotificationsLogs.FromTime"));
        sentTimeFrom.setClearButtonVisible(true);
        sentTimeFrom.addValueChangeListener(event ->{
            this.notificationsLogsFilter.setSentTimeFromFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentDateTo.setClearButtonVisible(true);
        sentDateTo.setRequired(true);
        sentDateTo.setRequiredIndicatorVisible(true);
        sentDateTo.setPlaceholder(getTranslation("NotificationsLogs.ToDate"));
        sentDateTo.addValueChangeListener(event ->{
            this.notificationsLogsFilter.setSentDateToFilter(event.getValue());
            cancel.setEnabled(true);
        });


        sentTimeTo.setClearButtonVisible(true);
        sentTimeTo.setPlaceholder(getTranslation("NotificationsLogs.ToTime"));
        sentTimeTo.addValueChangeListener(event ->{
            this.notificationsLogsFilter.setSentTimeToFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
        this.notificationsLogsFilter.getBinder().forField(customerTypeEnumComboBox)
                .bind(NotificationsLogsFilter::getCustomerTypeEnumFilter, NotificationsLogsFilter::setCustomerTypeEnumFilter);

        this.notificationsLogsFilter.getBinder().forField(customerComboBox)
                .bind(NotificationsLogsFilter::getCustomerNameFilter, NotificationsLogsFilter::setCustomerNameFilter);

        this.notificationsLogsFilter.binder.forField(sentDateFrom).withValidator(
                SentDateFrom ->(SentDateFrom == null && sentDateTo.getValue() == null)
                        ? true
                        : SentDateFrom !=null && sentDateTo.getValue() !=null && !SentDateFrom.isAfter(sentDateTo.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(NotificationsLogsFilter::getSentDateFromFilter, NotificationsLogsFilter::setSentDateFromFilter);

        this.notificationsLogsFilter.binder.forField(sentDateTo).withValidator(
                SentDateTo ->(SentDateTo == null && sentDateFrom.getValue() == null)
                        ? true
                        : SentDateTo !=null && sentDateFrom.getValue() !=null && !SentDateTo.isBefore(sentDateFrom.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(NotificationsLogsFilter::getSentDateToFilter, NotificationsLogsFilter::setSentDateToFilter);

    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("600px", 4,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("1024px", 4,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP));


        this.add(sentDateFrom,1);
        this.add(sentTimeFrom ,1);
        this.add(sentDateTo,1);
        this.add(sentTimeTo ,1);
        this.add(customerComboBox ,1);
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
//////      Added by Hiba 10 Nov 2022  for logs
                if(sentDateFrom.isEmpty() && sentTimeFrom.isEmpty() && sentDateTo.isEmpty() && sentTimeTo.isEmpty() && customerComboBox.isEmpty() && customerTypeEnumComboBox.isEmpty())
                {
                    Logger.info("The NotificationsLogsSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The NotificationsLogsSearchForm page started and search via: sentdatefrom: "  +sentDateFrom.getValue()+ " sentTimeFrom: "+sentTimeFrom.getValue()+
                            " sentDateTo: "+sentDateTo.getValue() + " sentTimeTo: " +sentTimeTo.getValue() + " customer: " + customerComboBox.getValue() + " CustomerType: " + customerTypeEnumComboBox.getValue() + "\n");

                }
///////
                this.notificationsLogsFilter.setSentFromDateTime();
                this.notificationsLogsFilter.setSentToDateTime();
                if (this.notificationsLogsFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.notificationsLogsFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,notificationsLogsFilter);
                } else {
                    BinderValidationStatus<NotificationsLogsFilter> validate = this.notificationsLogsFilter.binder.validate();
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
            ///////
            this.notificationsLogsFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<NotificationsLogs, Void, NotificationsLogsFilter> getGridDataProvider() {
        DataProvider<NotificationsLogs, NotificationsLogsFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<NotificationsLogsFilter> filter = query.getFilter();
                            List<NotificationsLogs> smsLogsList =
                                    this.notificationsLogsImplementation.findAllNotificationLogs(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getCustomerNameFilter() != null ? f.getCustomerNameFilter().getFirstname() : null ).orElse(null),
                                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                            filter.map(f -> f.getSentFromDateTime()).orElse(null),
                                            filter.map(f -> f.getSentToDateTime()).orElse(null)
                                    );
                            this.mzGrid.updateGrid(smsLogsList);
                            return smsLogsList.stream();
                        },

                        query -> {
                            Optional<NotificationsLogsFilter> filter = query.getFilter();
                            return this.notificationsLogsImplementation.countAll(
                                    filter.map(f -> f.getCustomerNameFilter() != null ? f.getCustomerNameFilter().getFirstname() : null ).orElse(null),
                                    filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                    filter.map(f -> f.getSentFromDateTime()).orElse(null),
                                    filter.map(f -> f.getSentToDateTime()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.notificationsLogsFilter);
        return this.dp;

    }

    private DataProvider getMWCustomer() {
        return (new MWCustomerDataProvider(this.mwCustomerImplementation)).getDataProvider();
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

}
