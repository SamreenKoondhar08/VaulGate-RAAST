package com.gmail.moeez.spring.ui.views.MWCustDeviceBindConfiguration;

import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.MWCustDeviceBindConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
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
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MWCustDeviceBindConfigSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(MWCustDeviceBindConfigSearchForm.class);

    private MWCustDeviceBindConfigFilter mwCustDeviceBindConfigFilter = new MWCustDeviceBindConfigFilter();
    private ConfigurableFilterDataProvider<MWCustDeviceBindConfig, Void, MWCustDeviceBindConfigFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private MWCustDeviceBindConfigImplementation mwCustDeviceBindConfigImplementation;

    private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>();

    private Button search;
    private Button cancel;

    public MWCustDeviceBindConfigSearchForm(MWCustDeviceBindConfigImplementation mwCustDeviceBindConfigImplementation, ConfigurableFilterDataProvider<MWCustDeviceBindConfig, Void, MWCustDeviceBindConfigFilter> dp) {
        this.mzGrid = new MZGrid();
        this.mwCustDeviceBindConfigImplementation = mwCustDeviceBindConfigImplementation;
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
        customerTypeEnumComboBox.setPlaceholder(getTranslation("DeviceBindConfig.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.mwCustDeviceBindConfigFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });

    }

    private void initiateBinder() {
        this.mwCustDeviceBindConfigFilter.getBinder().forField(customerTypeEnumComboBox)
                .bind(MWCustDeviceBindConfigFilter::getCustomerTypeEnumFilter, MWCustDeviceBindConfigFilter::setCustomerTypeEnumFilter);

    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS, LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4, ResponsiveStep.LabelsPosition.TOP)
        );

        this.add(customerTypeEnumComboBox, 2);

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
                if (customerTypeEnumComboBox.isEmpty()) {
                    Logger.info("DeviceBindConfigSearchForm: wild search");
                } else {
                    Logger.info("DeviceBindConfigSearchForm: filtered search - CustomerType: " + customerTypeEnumComboBox.getValue()
                            );
                }

                if (this.mwCustDeviceBindConfigFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.mwCustDeviceBindConfigFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> this.dp.refreshAll());
                    }
                    secLog(UserAction.SEARCH, mwCustDeviceBindConfigFilter);
                } else {
                    BinderValidationStatus<MWCustDeviceBindConfigFilter> validate = this.mwCustDeviceBindConfigFilter.binder.validate();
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
            Logger.info("DeviceBindConfigSearchForm: reset pressed");
            this.mwCustDeviceBindConfigFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<MWCustDeviceBindConfig, Void, MWCustDeviceBindConfigFilter> getGridDataProvider() {
        DataProvider<MWCustDeviceBindConfig, MWCustDeviceBindConfigFilter> dataProvider = DataProvider.fromFilteringCallbacks(
                query -> {
                    Optional<MWCustDeviceBindConfigFilter> filter = query.getFilter();
                    List<MWCustDeviceBindConfig> deviceBindConfigList = this.mwCustDeviceBindConfigImplementation.findAllCustDeviceBindConfig(
                            query.getOffset(),
                            query.getLimit(),
                            query.getSortOrders().stream()
                                    .map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING)))
                                    .collect(Collectors.toList()),
                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null)
                    );
                    this.mzGrid.updateGrid(deviceBindConfigList);
                    return deviceBindConfigList.stream();
                },
                query -> {
                    Optional<MWCustDeviceBindConfigFilter> filter = query.getFilter();
                    return this.mwCustDeviceBindConfigImplementation.countAll(
                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null)
                    );
                });

        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.mwCustDeviceBindConfigFilter);
        return this.dp;
    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<MWCustDeviceBindConfig, Void, MWCustDeviceBindConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<MWCustDeviceBindConfig, Void, MWCustDeviceBindConfigFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text) {
        return (text != null && !text.equals("")) ? text : "null";
    }
}