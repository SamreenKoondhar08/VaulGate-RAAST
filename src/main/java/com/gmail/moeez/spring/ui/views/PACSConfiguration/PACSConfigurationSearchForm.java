package com.gmail.moeez.spring.ui.views.PACSConfiguration;

import com.gmail.moeez.spring.Backend.Models.PACSConfiguration.PACSConfiguration;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.PACSConfigurationImplementation.PACSConfigurationImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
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
import java.util.stream.Stream;

/**
 * Created by Samreen Koondhar on 2025/09/29.
 */
public class PACSConfigurationSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(PACSConfigurationSearchForm.class);

    private PACSConfigurationFilter pacsConfigurationFilter = new PACSConfigurationFilter();
    private ConfigurableFilterDataProvider<PACSConfiguration, Void, PACSConfigurationFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private PACSConfigurationImplementation pacsConfigurationImplementation;


    //Form Elements (Filtering fields from the image)
    private TextField reqType = new TextField();
    private TextField origMsgType = new TextField();
    private TextField tranStatus = new TextField();
    private TextField reasonCode = new TextField();
    private ComboBox<String> isEnabled = new ComboBox<>(); // 1=Enable, 0=Disable, null=All
    private ComboBox<String> actionRevert = new ComboBox<>(); // 1=Yes, 0=No, null=All

    private Button search;
    private Button cancel;


    public PACSConfigurationSearchForm(PACSConfigurationImplementation pacsConfigurationImplementation, ConfigurableFilterDataProvider<PACSConfiguration, Void, PACSConfigurationFilter> dp) {
        this.mzGrid = new MZGrid();
        this.pacsConfigurationImplementation = pacsConfigurationImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        // REQTYPE
        reqType.setPlaceholder(getTranslation("PACSConfig.ReqType"));
        reqType.setValueChangeMode(ValueChangeMode.EAGER);
        reqType.addValueChangeListener(event -> {
            this.pacsConfigurationFilter.setReqTypeFilter(event.getValue());
            cancel.setEnabled(true);
        });

        // ORIGMSGTYPE
        origMsgType.setPlaceholder(getTranslation("PACSConfig.OrigMsgType"));
        origMsgType.setValueChangeMode(ValueChangeMode.EAGER);
        origMsgType.addValueChangeListener(event -> {
            this.pacsConfigurationFilter.setOrigMsgTypeFilter(event.getValue());
            cancel.setEnabled(true);
        });

        // TRANSTATUS
        tranStatus.setPlaceholder(getTranslation("PACSConfig.TranStatus"));
        tranStatus.setValueChangeMode(ValueChangeMode.EAGER);
        tranStatus.addValueChangeListener(event -> {
            this.pacsConfigurationFilter.setTranStatusFilter(event.getValue());
            cancel.setEnabled(true);
        });

        // REASONCODE
        reasonCode.setPlaceholder(getTranslation("PACSConfig.ReasonCode"));
        reasonCode.setValueChangeMode(ValueChangeMode.EAGER);
        reasonCode.addValueChangeListener(event -> {
            this.pacsConfigurationFilter.setReasonCodeFilter(event.getValue());
            cancel.setEnabled(true);
        });

        // ISENABLED (Using ComboBox for integer/boolean)
        isEnabled.setItems(Stream.of("Enable", "Disable"));
        isEnabled.setClearButtonVisible(true);
        isEnabled.setPlaceholder(getTranslation("PACSConfig.IsEnabled"));
        isEnabled.addValueChangeListener(event -> {
            this.pacsConfigurationFilter.setIsEnabledFilter(
                    event.getValue() != null ? (event.getValue().equals("Enable") ? 1 : 0) : null);
            cancel.setEnabled(true);
        });

        // ACTIONREVERT (Using ComboBox for integer/boolean)
        actionRevert.setItems(Stream.of("Yes", "No"));
        actionRevert.setClearButtonVisible(true);
        actionRevert.setPlaceholder(getTranslation("PACSConfig.ActionRevert"));
        actionRevert.addValueChangeListener(event -> {
            this.pacsConfigurationFilter.setActionRevertFilter(
                    event.getValue() != null ? (event.getValue().equals("Yes") ? 1 : 0) : null);
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
        this.pacsConfigurationFilter.getBinder().forField(reqType)
                .bind(PACSConfigurationFilter::getReqTypeFilter, PACSConfigurationFilter::setReqTypeFilter);

        this.pacsConfigurationFilter.getBinder().forField(origMsgType)
                .bind(PACSConfigurationFilter::getOrigMsgTypeFilter, PACSConfigurationFilter::setOrigMsgTypeFilter);

        this.pacsConfigurationFilter.getBinder().forField(tranStatus)
                .bind(PACSConfigurationFilter::getTranStatusFilter, PACSConfigurationFilter::setTranStatusFilter);

        this.pacsConfigurationFilter.getBinder().forField(reasonCode)
                .bind(PACSConfigurationFilter::getReasonCodeFilter, PACSConfigurationFilter::setReasonCodeFilter);

        // Binding for ComboBoxes (requires custom converter if entity field is Integer/Boolean)
        // Since we are setting the filter value directly in ValueChangeListener, we don't need a complex binding here
        // or a separate binder field for the String ComboBox value. We just need to ensure the entity filter can hold the Integer/null value.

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

        this.add(reqType, 1);
        this.add(origMsgType, 1);
        this.add(tranStatus, 1);
        this.add(reasonCode, 1);
        this.add(isEnabled, 1);
        this.add(actionRevert, 1);

        this.addClassName("custom-form");

        search = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        search.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        cancel.setEnabled(false);
        search.setDisableOnClick(true);
        search.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);


        search.addClickListener(e -> {
            try {
                if(reqType.isEmpty() && origMsgType.isEmpty() &&
                        tranStatus.isEmpty() && reasonCode.isEmpty() &&
                        isEnabled.isEmpty() && actionRevert.isEmpty())
                {
                    Logger.info("The PACSConfigurationSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The PACSConfigurationSearchForm page started and search via  REQTYPE: "  +textGenerator(reqType.getValue())+ " ORIGMSGTYPE: "+textGenerator(origMsgType.getValue())+ " TRANSTATUS: "+textGenerator(tranStatus.getValue())+ " REASONCODE: "+textGenerator(reasonCode.getValue())+
                            " ISENABLED: " + textGenerator(isEnabled.getValue())+ " ACTIONREVERT: " + textGenerator(actionRevert.getValue()) + "\n");


                }

                if(this.pacsConfigurationFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.pacsConfigurationFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,pacsConfigurationFilter);
                } else {
                    BinderValidationStatus<PACSConfigurationFilter> validate = this.pacsConfigurationFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
                Thread.sleep(3000);


            } catch (Exception ex) {
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            }
            finally{
                search.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);


            }


        });

        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");

            this.pacsConfigurationFilter.binder.readBean(null);

            // Manual reset for ComboBoxes (since we didn't use binder)
            isEnabled.clear();
            actionRevert.clear();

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

    private ConfigurableFilterDataProvider<PACSConfiguration, Void, PACSConfigurationFilter> getGridDataProvider() {
        DataProvider<PACSConfiguration, PACSConfigurationFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<PACSConfigurationFilter> filter = query.getFilter();
                            List<PACSConfiguration> pacsConfigList =
                                    this.pacsConfigurationImplementation.findAllPACSConfig(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f-> f.getReqTypeFilter()).orElse(null),
                                            filter.map(f-> f.getOrigMsgTypeFilter()).orElse(null),
                                            filter.map(f-> f.getTranStatusFilter()).orElse(null),
                                            filter.map(f-> f.getReasonCodeFilter()).orElse(null),
                                            filter.map(f-> f.getIsEnabledFilter()).orElse(null),
                                            filter.map(f-> f.getActionRevertFilter()).orElse(null)
                                    );
                            this.mzGrid.updateGrid(pacsConfigList);
                            return pacsConfigList.stream();
                        },

                        query -> {
                            Optional<PACSConfigurationFilter> filter = query.getFilter();
                            return this.pacsConfigurationImplementation.countAll(
                                    filter.map(f-> f.getReqTypeFilter()).orElse(null),
                                    filter.map(f-> f.getOrigMsgTypeFilter()).orElse(null),
                                    filter.map(f-> f.getTranStatusFilter()).orElse(null),
                                    filter.map(f-> f.getReasonCodeFilter()).orElse(null),
                                    filter.map(f-> f.getIsEnabledFilter()).orElse(null),
                                    filter.map(f-> f.getActionRevertFilter()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.pacsConfigurationFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<PACSConfiguration, Void,PACSConfigurationFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<PACSConfiguration, Void, PACSConfigurationFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }

}
