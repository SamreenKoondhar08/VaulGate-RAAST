package com.gmail.moeez.spring.ui.views.Logs.MWCustDeviceBindLogs;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.MWCustomerDataProvider;
import com.gmail.moeez.spring.Backend.GeneralDataProviders.MWDeviceDataProvider;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.MWCustomerRepository;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.DeviceBindLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
//import com.gmail.moeez.spring.ui.views.Logs.EmailsLogs.EmailsLogsFilter;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.SortDirection;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by Fatima on 17/6/2025.
 */
public class DeviceBindLogsSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(DeviceBindLogsSearchForm.class);

    private DeviceBindLogsFilter deviceBindLogsFilter = new DeviceBindLogsFilter();
    private ConfigurableFilterDataProvider<MWCustDeviceBindLog, Void, DeviceBindLogsFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private DeviceBindLogImplementation deviceBindLogImplementation;
    private MWCustomerImplementation mwCustomerImplementation;
    private MWCustomerRepository customerRepository;

    // Form Elements
    private ComboBox<EnumCaptions.DeviceStatus> statusField = new ComboBox<>();
    private TextField customerMobileNumber = new TextField();

    DatePicker createDateFrom = new DatePicker();
    DatePicker createDateTo = new DatePicker();

    private Button search;
    private Button cancel;

    public DeviceBindLogsSearchForm(DeviceBindLogImplementation deviceBindLogImplementation,
                                    MWCustomerImplementation mwCustomerImplementation,
                                    MWCustomerRepository customerRepository) {
        this.mzGrid = new MZGrid();
        this.deviceBindLogImplementation = deviceBindLogImplementation;
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.customerRepository = customerRepository;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields() {
        statusField.setItems(EnumCaptions.DeviceStatus.values());
        statusField.setItemLabelGenerator(EnumCaptions.DeviceStatus::getLabel);
        statusField.setPlaceholder(getTranslation("DeviceBindLogs.Status"));
        statusField.addValueChangeListener(event -> {
            EnumCaptions.DeviceStatus selected = event.getValue();
            this.deviceBindLogsFilter.setStatusFilter(selected != null ? selected.getCode() : null);
            cancel.setEnabled(true);
        });


        customerMobileNumber.setPlaceholder(getTranslation("DeviceBindLogs.CustomerMobileNumber"));
        customerMobileNumber.setValueChangeMode(ValueChangeMode.EAGER);
        customerMobileNumber.addValueChangeListener(event -> {
            String mobileNumber = event.getValue();
            this.deviceBindLogsFilter.setCustomerNumberFilter(mobileNumber);

            // Clear previous customer ID when mobile number changes
            this.deviceBindLogsFilter.setCustomerIdFilter(null);

            cancel.setEnabled(true);
        });

        // Create Date Fields
        createDateFrom.setPlaceholder(getTranslation("DeviceBindLogs.CreateDate"));
        createDateFrom.setClearButtonVisible(true);
        createDateFrom.addValueChangeListener(event -> {
            this.deviceBindLogsFilter.setCreateDateFromFilter(event.getValue());
            cancel.setEnabled(true);
        });

        createDateTo.setPlaceholder(getTranslation("DeviceBindLogs.CreateDateTo"));
        createDateTo.setClearButtonVisible(true);
        createDateTo.addValueChangeListener(event -> {
            this.deviceBindLogsFilter.setCreateDateToFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
        this.deviceBindLogsFilter.getBinder().forField(statusField)
                .bind(
                        filter -> EnumCaptions.DeviceStatus.fromCode(filter.getStatusFilter()),
                        (filter, status) -> filter.setStatusFilter(status != null ? status.getCode() : null)
                );

        this.deviceBindLogsFilter.getBinder().forField(customerMobileNumber)
                .bind(DeviceBindLogsFilter::getCustomerNumberFilter, DeviceBindLogsFilter::setCustomerNumberFilter);

        // Create Date validation
        this.deviceBindLogsFilter.binder.forField(createDateFrom).withValidator(
                createDateFromValue -> (createDateFromValue == null && createDateTo.getValue() == null)
                        ? true
                        : createDateFromValue != null && createDateTo.getValue() != null && !createDateFromValue.isAfter(createDateTo.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(DeviceBindLogsFilter::getCreateDateFromFilter, DeviceBindLogsFilter::setCreateDateFromFilter);

        this.deviceBindLogsFilter.binder.forField(createDateTo).withValidator(
                createDateToValue -> (createDateToValue == null && createDateFrom.getValue() == null)
                        ? true
                        : createDateToValue != null && createDateFrom.getValue() != null && !createDateToValue.isBefore(createDateFrom.getValue()),
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(DeviceBindLogsFilter::getCreateDateToFilter, DeviceBindLogsFilter::setCreateDateToFilter);
    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4, ResponsiveStep.LabelsPosition.TOP));

        this.add(customerMobileNumber, 1);
        this.add(statusField, 1);
        this.add(createDateFrom, 1);
        this.add(createDateTo, 1);

        this.addClassName("custom-form");

        search = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        search.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        cancel.setEnabled(false);
        search.setDisableOnClick(true);
        search.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);

        // Fix the search button click handler in DeviceBindLogsSearchForm.java

        search.addClickListener(e -> {
            try {
                // Set basic filters
                deviceBindLogsFilter.setStatusFilter(statusField.getValue() != null ? statusField.getValue().getCode() : null);
                deviceBindLogsFilter.setCustomerNumberFilter(customerMobileNumber.getValue());

                // Fix: Set both the binding fields AND the actual filtering fields for dates
                LocalDate fromDate = createDateFrom.getValue();
                LocalDate toDate = createDateTo.getValue();

                deviceBindLogsFilter.setCreateDateFromFilter(fromDate);
                deviceBindLogsFilter.setCreateDateToFilter(toDate);

                // IMPORTANT: Also set the actual filtering fields that are used in the data provider
                deviceBindLogsFilter.setCreateFromDateTime(fromDate);
                deviceBindLogsFilter.setCreateToDateTime(toDate);

                // Handle mobile number search and customer ID extraction
                if (customerMobileNumber.getValue() != null && !customerMobileNumber.getValue().trim().isEmpty()) {
                    String mobileNumber = customerMobileNumber.getValue().trim();

                    try {
                        // Search for customer by mobile number
                        MWCustomerSearchEntity customer = customerRepository.findByMobile(mobileNumber);

                        if (customer != null) {
                            // Customer found - extract and set customer ID
                            deviceBindLogsFilter.setCustomerIdFilter(String.valueOf(customer.getId()));
                            Logger.info("Customer found with ID: " + customer.getId() + " for mobile: " + mobileNumber);
                        } else {
                            // Customer not found - show error and return
                            showErrorNotification("Customer not found for mobile number: " + mobileNumber);
                            return;
                        }
                    } catch (Exception ex) {
                        Logger.error("Error searching customer by mobile number: " + mobileNumber + "\n" + ExceptionUtils.getStackTrace(ex));
                        showErrorNotification("Error occurred while searching for customer. Please try again.");
                        return;
                    }
                } else {
                    // No mobile number provided - clear customer ID filter
                    deviceBindLogsFilter.setCustomerIdFilter(null);
                }

                // Validate form
                if (deviceBindLogsFilter.binder.isValid()) {
                    // Apply filters and refresh grid
                    if (dp != null) {
                        dp.setFilter(deviceBindLogsFilter);
                        mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        mzGrid.getGrid().addSortListener(event -> dp.refreshAll());
                    }

                    // Log the search action
                    secLog(UserAction.SEARCH, deviceBindLogsFilter);

                    // Show success message
                    String searchInfo = "Search completed";
                    if (fromDate != null || toDate != null) {
                        searchInfo += " with date filter: " +
                                (fromDate != null ? "from " + fromDate : "") +
                                (toDate != null ? " to " + toDate : "");
                    }
                    if (customerMobileNumber.getValue() != null && !customerMobileNumber.getValue().trim().isEmpty()) {
                        searchInfo += " for mobile: " + customerMobileNumber.getValue();
                    }
                    showSuccessNotification(searchInfo);

                } else {
                    // Show validation errors
                    BinderValidationStatus<DeviceBindLogsFilter> validate = deviceBindLogsFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    showErrorNotification("Validation Error: " + errorText);
                }

                Thread.sleep(1000);

            } catch (Exception ex) {
                Logger.error("Error during search: \n" + ExceptionUtils.getStackTrace(ex));
                showErrorNotification("An unexpected error occurred during search. Please try again.");
            } finally {
                search.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);
            }
        });


        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed");
            deviceBindLogsFilter.binder.readBean(null);
            statusField.clear();
            customerMobileNumber.clear();
            createDateFrom.clear();
            createDateTo.clear();

            // Clear all filters
            deviceBindLogsFilter.setStatusFilter(null);
            deviceBindLogsFilter.setCustomerNumberFilter(null);
            deviceBindLogsFilter.setCustomerIdFilter(null);
            deviceBindLogsFilter.setCreateDateFromFilter(null);
            deviceBindLogsFilter.setCreateDateToFilter(null);

            if (mzGrid != null) {
                mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                mzGrid.getNoRecordsBox().setVisible(false);
            }
        });

        HorizontalLayout actions = new HorizontalLayout();
        actions.add(search, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions, 4);
    }

    /**
     * Show error notification to user
     */
    private void showErrorNotification(String message) {
        Notification notification = Notification.show(message, 5000, Notification.Position.TOP_CENTER);
        notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
    }

    /**
     * Show success notification to user
     */
    private void showSuccessNotification(String message) {
        Notification notification = Notification.show(message, 3000, Notification.Position.TOP_CENTER);
        notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
    }

    private ConfigurableFilterDataProvider<MWCustDeviceBindLog, Void, DeviceBindLogsFilter> getGridDataProvider() {
        DataProvider<MWCustDeviceBindLog, DeviceBindLogsFilter> dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<DeviceBindLogsFilter> filter = query.getFilter();
                            List<MWCustDeviceBindLog> deviceBindLogsList =
                                    this.deviceBindLogImplementation.findAllCustDeviceBindLog(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder ->
                                                            new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING)))
                                                    .collect(Collectors.toList()),
                                            filter.map(f -> f.getCreateFromDateTime()).orElse(null),
                                            filter.map(f -> f.getCreateToDateTime()).orElse(null),
                                            filter.map(f -> f.getStatusFilter()).orElse(null),
                                            filter.map(f -> f.getCustomerIdFilter()).orElse(null)
                                    );
                            this.mzGrid.updateGrid(deviceBindLogsList);
                            return deviceBindLogsList.stream();
                        },

                        query -> {
                            Optional<DeviceBindLogsFilter> filter = query.getFilter();
                            return this.deviceBindLogImplementation.countAll(
                                    filter.map(f -> f.getCreateFromDateTime()).orElse(null),
                                    filter.map(f -> f.getCreateToDateTime()).orElse(null),
                                    filter.map(f -> f.getStatusFilter()).orElse(null),
                                    filter.map(f -> f.getCustomerIdFilter()).orElse(null)
                            );
                        });

        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.deviceBindLogsFilter);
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
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation"))
                .secLog(action, object, getClass().getSimpleName());
    }
}