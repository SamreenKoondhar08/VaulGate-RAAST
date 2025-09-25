package com.gmail.moeez.spring.ui.views.MWCustomer;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.UserDataProvider;
import com.gmail.moeez.spring.Backend.Models.CMS.CustomerSendSecurityQuestionsHistory;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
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

public class CustomerSendSecurityQuestionsHistorySearchForm  extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(CustomerSendSecurityQuestionsHistorySearchForm.class);

    private ConfigurableFilterDataProvider<CustomerSendSecurityQuestionsHistory,Void, CustomerSendSecretQuestionsFilter> dp;
    private CustomerSendSecretQuestionsFilter customerSendSecretQuestionsFilter = new CustomerSendSecretQuestionsFilter();
    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private MWCustomerImplementation mwCustomerImplementation;
    private UserRepositoryImplementation userRepositoryImplementation;
    private MWCustomerSearchEntity entity;

    //Form Elements
//    private TextField walletAccountNumber = new TextField();;
    private ComboBox<User> userComboBox = new ComboBox();
    private DatePicker sendDateFrom = new DatePicker();
    private TimePicker sendTimeFrom = new TimePicker();
    private DatePicker sendDateTo = new DatePicker();
    private TimePicker sendTimeTo = new TimePicker();

    private Button save;
    private Button cancel;



    public CustomerSendSecurityQuestionsHistorySearchForm(MWCustomerSearchEntity entity, MWCustomerImplementation mwCustomerImplementation, UserRepositoryImplementation userRepositoryImplementation) {

        this.mzGrid = new MZGrid();
        this.entity = entity;
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.userRepositoryImplementation = userRepositoryImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();


    }

    private void initiateFormFields(){

        userComboBox.setPageSize(this.PageSize);
        userComboBox.setDataProvider(getUsers());
        userComboBox.setItemLabelGenerator(item -> item.getUsername());
        userComboBox.setClearButtonVisible(true);
        userComboBox.setPlaceholder(getTranslation("CustomerSendSecurityQuestionsHistory.user"));
        userComboBox.addValueChangeListener(event ->{
            this.customerSendSecretQuestionsFilter.setUser(event.getValue());
        });

        sendDateFrom.setPlaceholder(getTranslation("CustomerSendSecurityQuestionsHistory.sendDateFrom"));
        sendDateFrom.setClearButtonVisible(true);
        sendDateFrom.setRequired(true);
        sendDateFrom.setRequiredIndicatorVisible(true);
        sendDateFrom.addValueChangeListener(event ->{
            this.customerSendSecretQuestionsFilter.setStatusFromDateFilter(event.getValue());
        });


        sendTimeFrom.setPlaceholder(getTranslation("CustomerSendSecurityQuestionsHistory.sendTimeFrom"));
        sendTimeFrom.setClearButtonVisible(true);
        sendTimeFrom.addValueChangeListener(event ->{
            this.customerSendSecretQuestionsFilter.setStatusFromTimeFilter(event.getValue());
        });


        sendDateTo.setClearButtonVisible(true);
        sendDateTo.setRequired(true);
        sendDateTo.setRequiredIndicatorVisible(true);
        sendDateTo.setPlaceholder(getTranslation("CustomerSendSecurityQuestionsHistory.sendDateTo"));
        sendDateTo.addValueChangeListener(event ->{
            this.customerSendSecretQuestionsFilter.setStatusToDateFilter(event.getValue());
        });


        sendTimeTo.setClearButtonVisible(true);
        sendTimeTo.setPlaceholder(getTranslation("CustomerSendSecurityQuestionsHistory.sendTimeTo"));
        sendTimeTo.addValueChangeListener(event ->{
            this.customerSendSecretQuestionsFilter.setStatusToTimeFilter(event.getValue());
        });

    }
    private void initiateBinder(){

        this.customerSendSecretQuestionsFilter.binder.forField(userComboBox)
                .bind(CustomerSendSecretQuestionsFilter::getUser, CustomerSendSecretQuestionsFilter::setUser);

        this.customerSendSecretQuestionsFilter.binder.forField(sendDateFrom).withValidator(
                TranDateFrom ->(TranDateFrom == null && sendDateTo.getValue() == null)
                        ? true
                        : TranDateFrom !=null && sendDateTo.getValue() !=null && !TranDateFrom.isAfter(sendDateTo.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(CustomerSendSecretQuestionsFilter::getStatusFromDateFilter, CustomerSendSecretQuestionsFilter::setStatusFromDateFilter);

        this.customerSendSecretQuestionsFilter.binder.forField(sendDateTo).withValidator(
                TranDateTo ->(TranDateTo == null && sendDateFrom.getValue() == null)
                        ? true
                        : TranDateTo !=null && sendDateFrom.getValue() !=null && !TranDateTo.isBefore(sendDateFrom.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(CustomerSendSecretQuestionsFilter::getStatusToDateFilter, CustomerSendSecretQuestionsFilter::setStatusToDateFilter);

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

        this.add(sendDateFrom,1);
        this.add(sendTimeFrom,1);
        this.add(sendDateTo,1);
        this.add(sendTimeTo,1);
//        this.add(walletAccountNumber, 1);
        this.add(userComboBox,1);
        this.addClassName("custom-form");

        Button save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        save.addClassName("custom-primary-button");
        Button cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");



        save.addClickListener(e -> {
            try {
                this.customerSendSecretQuestionsFilter.setStatusFromDateTime();
                this.customerSendSecretQuestionsFilter.setStatusToDateTime();

                if (this.customerSendSecretQuestionsFilter.binder.isValid()) {

                    if(this.dp != null){
                        this.dp.setFilter(this.customerSendSecretQuestionsFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH, this.customerSendSecretQuestionsFilter);
                }
                else {
                    BinderValidationStatus<CustomerSendSecretQuestionsFilter> validate = this.customerSendSecretQuestionsFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
//
            }catch(Exception ex){
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            }
        });
//
        cancel.addClickListener(e -> {
            this.customerSendSecretQuestionsFilter.binder.readBean(null);
            sendDateFrom.clear();
            sendDateTo.clear();
            sendTimeFrom.clear();
            sendTimeTo.clear();
            this.customerSendSecretQuestionsFilter.setStatusFromDateTime(null);
            this.customerSendSecretQuestionsFilter.setStatusToDateTime(null);

            if(this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }

        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions,4);
    }

    private DataProvider getUsers(){
        return (new UserDataProvider(this.userRepositoryImplementation)).getDataProvider();
    }

    private ConfigurableFilterDataProvider<CustomerSendSecurityQuestionsHistory,Void, CustomerSendSecretQuestionsFilter> getGridDataProvider(){
        DataProvider<CustomerSendSecurityQuestionsHistory, CustomerSendSecretQuestionsFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<CustomerSendSecretQuestionsFilter> filter = query.getFilter();
                            List<CustomerSendSecurityQuestionsHistory> list =
                                    this.mwCustomerImplementation.findCustomerWalletHistoryByFilter(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getUser()).orElse(null),
                                            filter.map(f -> f.getStatusFromDateTime()).orElse(null),
                                            filter.map(f -> f.getStatusToDateTime()).orElse(null),
                                            this.entity
                                    );

                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },

                        query -> {
                            Optional<CustomerSendSecretQuestionsFilter> filter = query.getFilter();
                            return this.mwCustomerImplementation.countFindCustomerSendSecurityQuestionsHistoryByFilter(
                                    filter.map(f -> f.getUser()).orElse(null),
                                    filter.map(f -> f.getStatusFromDateTime()).orElse(null),
                                    filter.map(f -> f.getStatusToDateTime()).orElse(null),
                                    this.entity
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.customerSendSecretQuestionsFilter);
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







}
