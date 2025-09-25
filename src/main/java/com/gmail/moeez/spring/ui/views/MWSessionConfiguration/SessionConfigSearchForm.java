package com.gmail.moeez.spring.ui.views.MWSessionConfiguration;

import com.gmail.moeez.spring.Backend.Models.MWSessionConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SessionConfigImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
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

public class SessionConfigSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(SessionConfigSearchForm.class);

    private SessionConfigFilter sessionConfigFilter = new SessionConfigFilter();
    private ConfigurableFilterDataProvider<MWSessionConfig, Void, SessionConfigFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private SessionConfigImplementation sessionConfigImplementation;

    private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>();
    private ComboBox<EnumCaptions.DeviceBindStatus> deviceBinding = new ComboBox<>();

    private Button search;
    private Button cancel;

    public SessionConfigSearchForm(SessionConfigImplementation sessionConfigImplementation, ConfigurableFilterDataProvider<MWSessionConfig, Void, SessionConfigFilter> dp) {
        this.mzGrid = new MZGrid();
        this.sessionConfigImplementation = sessionConfigImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields() {
        List<EnumCaptions.CustomerTypeEnum> filteredValues = EnumCaptions.CustomerTypeEnum.listOfValues()
                .stream()
                .filter(enumValue -> !enumValue.getKey().equals("*"))
                .collect(Collectors.toList());

        customerTypeEnumComboBox.setItems(filteredValues);
//        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("SessionConfig.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.sessionConfigFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });

        deviceBinding.setItems(EnumCaptions.DeviceBindStatus.values());
        deviceBinding.setItemLabelGenerator(EnumCaptions.DeviceBindStatus::getLabel);
        deviceBinding.setPlaceholder(getTranslation("SessionConfig.DeviceBinding"));
        deviceBinding.addValueChangeListener(event -> {
            EnumCaptions.DeviceBindStatus selected = event.getValue();
            this.sessionConfigFilter.setDeviceBindingFilter(selected != null ? selected.getCode() : null);
            cancel.setEnabled(true);
        });


    }

    private void initiateBinder() {
        this.sessionConfigFilter.getBinder().forField(customerTypeEnumComboBox)
                .bind(SessionConfigFilter::getCustomerTypeEnumFilter, SessionConfigFilter::setCustomerTypeEnumFilter);

        this.sessionConfigFilter.getBinder().forField(deviceBinding)
                .bind(
                        filter -> EnumCaptions.DeviceBindStatus.fromCode(filter.getDeviceBindingFilter()),
                        (filter, status) -> filter.setDeviceBindingFilter(status != null ? status.getCode() : null)
                );

    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS, LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4, ResponsiveStep.LabelsPosition.TOP)
        );

        this.add(customerTypeEnumComboBox, 2);
        this.add(deviceBinding, 2);

        this.addClassName("custom-form");

        search = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        search.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        cancel.setEnabled(false);
        search.setDisableOnClick(true);
        search.getElement().executeJs("this.addEventListener('click', function() {$0.disabled = true; })", cancel);

        search.addClickListener(e -> {
            try {
                if (deviceBinding.isEmpty() && customerTypeEnumComboBox.isEmpty()) {
                    Logger.info("SessionConfigSearchForm: wild search");
                } else {
                    Logger.info("SessionConfigSearchForm: filtered search - SessionTimeMin: " +
                            ", DeviceBinding: " + textGenerator(deviceBinding.getLabel()) +
                            ", CustomerType: " + customerTypeEnumComboBox.getValue());
                }

                if (this.sessionConfigFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.sessionConfigFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> this.dp.refreshAll());
                    }
                    secLog(UserAction.SEARCH, sessionConfigFilter);
                } else {
                    BinderValidationStatus<SessionConfigFilter> validate = this.sessionConfigFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses().stream()
                            .filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct().collect(Collectors.joining(", "));
                }

                Thread.sleep(3000);
            } catch (Exception ex) {
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            } finally {
                search.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);
            }
        });

        cancel.addClickListener(e -> {
            Logger.info("SessionConfigSearchForm: reset pressed");
            this.sessionConfigFilter.binder.readBean(null);
            if (this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }
        });

        HorizontalLayout actions = new HorizontalLayout();
        actions.add(search, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions, 4);
    }

    private ConfigurableFilterDataProvider<MWSessionConfig, Void, SessionConfigFilter> getGridDataProvider() {
        DataProvider<MWSessionConfig, SessionConfigFilter> dataProvider = DataProvider.fromFilteringCallbacks(
                query -> {
                    Optional<SessionConfigFilter> filter = query.getFilter();
                    List<MWSessionConfig> sessionConfigList = this.sessionConfigImplementation.findAllSessionConfig(
                            query.getOffset(),
                            query.getLimit(),
                            query.getSortOrders().stream()
                                    .map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING)))
                                    .collect(Collectors.toList()),
                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                            filter.map(SessionConfigFilter::getDeviceBindingFilter).orElse(null)
                    );
                    this.mzGrid.updateGrid(sessionConfigList);
                    return sessionConfigList.stream();
                },
                query -> {
                    Optional<SessionConfigFilter> filter = query.getFilter();
                    return this.sessionConfigImplementation.countAll(
                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                            filter.map(SessionConfigFilter::getDeviceBindingFilter).orElse(null)
                    );
                });

        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.sessionConfigFilter);
        return this.dp;
    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<MWSessionConfig, Void, SessionConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<MWSessionConfig, Void, SessionConfigFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text) {
        return (text != null && !text.equals("")) ? text : "null";
    }
}
