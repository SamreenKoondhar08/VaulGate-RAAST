package com.gmail.moeez.spring.ui.views.Logs.MWCustDeviceLogs;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.MWCustomerRepository;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustDeviceLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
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

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DeviceLogsSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(DeviceLogsSearchForm.class);

    private DeviceLogsFilter deviceLogsFilter = new DeviceLogsFilter();
    private ConfigurableFilterDataProvider<MWCustDeviceLog, Void, DeviceLogsFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private MWCustDeviceLogImplementation mwCustDeviceLogImplementation;
    private MWCustomerImplementation mwCustomerImplementation;
    private MWCustomerRepository customerRepository;

    // Form Elements
    private TextField customerMobileNumber = new TextField();
    private TextField deviceIdField = new TextField();

    private Button search;
    private Button cancel;

    public DeviceLogsSearchForm(MWCustDeviceLogImplementation mwCustDeviceLogImplementation,
                                MWCustomerImplementation mwCustomerImplementation,
                                MWCustomerRepository customerRepository) {
        this.mzGrid = new MZGrid();
        this.mwCustDeviceLogImplementation = mwCustDeviceLogImplementation;
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.customerRepository = customerRepository;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields() {
        customerMobileNumber.setPlaceholder(getTranslation("DeviceLogs.CustomerMobileNumber"));
        customerMobileNumber.setValueChangeMode(ValueChangeMode.EAGER);
        customerMobileNumber.addValueChangeListener(event -> {
            String mobileNumber = event.getValue();
            this.deviceLogsFilter.setCustomerMobileNumber(mobileNumber);
            this.deviceLogsFilter.setCustomerId(null);
            cancel.setEnabled(true);
        });

        deviceIdField.setPlaceholder(getTranslation("DeviceLogs.DeviceId"));
        deviceIdField.setValueChangeMode(ValueChangeMode.EAGER);
        deviceIdField.addValueChangeListener(event -> {
            String deviceId = event.getValue();
            this.deviceLogsFilter.setDeviceId(deviceId);
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
        this.deviceLogsFilter.getBinder().forField(customerMobileNumber)
                .bind(DeviceLogsFilter::getCustomerMobileNumber, DeviceLogsFilter::setCustomerMobileNumber);

        this.deviceLogsFilter.getBinder().forField(deviceIdField)
                .bind(DeviceLogsFilter::getDeviceId, DeviceLogsFilter::setDeviceId);
    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4, ResponsiveStep.LabelsPosition.TOP));

        this.add(customerMobileNumber, 2);
        this.add(deviceIdField, 2);

        this.addClassName("custom-form");

        search = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        search.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        cancel.setEnabled(false);
        search.setDisableOnClick(true);

        search.addClickListener(e -> {
            try {
                // Handle mobile number search and customer ID extraction
                if (customerMobileNumber.getValue() != null && !customerMobileNumber.getValue().trim().isEmpty()) {
                    String mobileNumber = customerMobileNumber.getValue().trim();

                    try {
                        // Search for customer by mobile number
                        MWCustomerSearchEntity customer = customerRepository.findByMobile(mobileNumber);

                        if (customer != null) {
                            // Customer found - extract and set customer ID
                            deviceLogsFilter.setCustomerId(customer.getId());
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
                    deviceLogsFilter.setCustomerId(null);
                }

                // Validate form
                if (deviceLogsFilter.binder.isValid()) {
                    // Apply filters and refresh grid
                    if (dp != null) {
                        dp.setFilter(deviceLogsFilter);
                        mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        mzGrid.getGrid().addSortListener(event -> dp.refreshAll());
                    }

                    // Log the search action
                    secLog(UserAction.SEARCH, deviceLogsFilter);

                    // Show success message
                    String searchInfo = "Search completed";
                    if (customerMobileNumber.getValue() != null && !customerMobileNumber.getValue().trim().isEmpty()) {
                        searchInfo += " for mobile: " + customerMobileNumber.getValue();
                    }
                    if (deviceIdField.getValue() != null && !deviceIdField.getValue().trim().isEmpty()) {
                        searchInfo += " for device: " + deviceIdField.getValue();
                    }
                    showSuccessNotification(searchInfo);

                } else {
                    // Show validation errors
                    BinderValidationStatus<DeviceLogsFilter> validate = deviceLogsFilter.binder.validate();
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
                cancel.setEnabled(true);
            }
        });

        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed");
            deviceLogsFilter.binder.readBean(null);
            customerMobileNumber.clear();
            deviceIdField.clear();

            // Clear all filters
            deviceLogsFilter.setCustomerMobileNumber(null);
            deviceLogsFilter.setDeviceId(null);
            deviceLogsFilter.setCustomerId(null);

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

    private void showErrorNotification(String message) {
        Notification notification = Notification.show(message, 5000, Notification.Position.TOP_CENTER);
        notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
    }

    private void showSuccessNotification(String message) {
        Notification notification = Notification.show(message, 3000, Notification.Position.TOP_CENTER);
        notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
    }

    private ConfigurableFilterDataProvider<MWCustDeviceLog, Void, DeviceLogsFilter> getGridDataProvider() {
        DataProvider<MWCustDeviceLog, DeviceLogsFilter> dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<DeviceLogsFilter> filter = query.getFilter();
                            List<MWCustDeviceLog> deviceLogsList =
                                    this.mwCustDeviceLogImplementation.getDeviceLogs(
                                            filter.map(f -> f.getDeviceId()).orElse(null),
                                            filter.map(f -> f.getCustomerId()).orElse(null),
                                            query.getOffset() / query.getLimit(),
                                            query.getLimit()
                                    );
                            this.mzGrid.updateGrid(deviceLogsList);
                            return deviceLogsList.stream();
                        },

                        query -> {
                            Optional<DeviceLogsFilter> filter = query.getFilter();
                            return this.mwCustDeviceLogImplementation.countDeviceLogs(
                                    filter.map(f -> f.getDeviceId()).orElse(null),
                                    filter.map(f -> f.getCustomerId()).orElse(null)
                            );
                        });

        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.deviceLogsFilter);
        return this.dp;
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