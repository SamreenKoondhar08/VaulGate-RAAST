package com.gmail.moeez.spring.ui.views.SystemConfiguration;

import com.gmail.moeez.spring.Backend.Models.SystemConfig.SystemConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SystemConfigImplementation.SystemConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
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

public class SystemConfigurationSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(SystemConfigurationSearchForm.class);

    private ConfigurableFilterDataProvider<SystemConfig,Void, SystemConfigurationFilter> dp;
    private SystemConfigurationFilter systemConfigurationFilter = new SystemConfigurationFilter();

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private SystemConfigImplementation systemConfigImplementation;

    private TextField identifier = new TextField();

    private Button save;
    private Button cancel;
    private TextField identifierField;

    public SystemConfigurationSearchForm(SystemConfigImplementation systemConfigImplementation,
                                         ConfigurableFilterDataProvider<SystemConfig,Void, SystemConfigurationFilter> dp) {
        this.mzGrid = new MZGrid();
        this.systemConfigImplementation = systemConfigImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        this.identifier.setPlaceholder(getTranslation("SystemConfig.Identifier"));
        this.identifier.setValueChangeMode(ValueChangeMode.EAGER);

        this.identifier.addValueChangeListener(event ->{
            this.systemConfigurationFilter.setIdentifierFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder(){
        this.systemConfigurationFilter.binder.forField(identifier)
                .bind(SystemConfigurationFilter::getIdentifierFilter, SystemConfigurationFilter::setIdentifierFilter);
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

        this.add(identifier,2);
        this.addClassName("custom-form");

        save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        cancel.setEnabled(false);
        save.setDisableOnClick(true);
        save.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);


        save.addClickListener(e -> {
            try {
                if(identifier.isEmpty())
                {
                    Logger.info("The SystemConfigurationSearchForm page started and search via wild search \n");
                }
                else
                {
                    Logger.info("The SystemConfigurationSearchForm  page started and search via  identifier: "  +textGenerator(identifier.getValue())+ "\n");
                }

                if (this.systemConfigurationFilter.binder.isValid()) {
                    if(this.dp != null){
                        this.dp.setFilter(this.systemConfigurationFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,systemConfigurationFilter);
                }
                else {
                    BinderValidationStatus<SystemConfigurationFilter> validate = this.systemConfigurationFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
                Thread.sleep(3000);

            }catch(Exception ex){
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            }
            finally{
                save.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);
            }
        });

        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");

            // Identifier field ko reset karta hai
            this.systemConfigurationFilter.binder.readBean(null);

            // FIX: Data Provider ka filter clear karein aur grid ko refresh karein
            if(this.dp != null){
                this.dp.setFilter(null); // Filter ko null set kiya
                this.mzGrid.getGrid().getDataProvider().refreshAll(); // Grid aur 'No. of Records' ko update kiya
            }

            if(this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }
        });

        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions,4);
    }

    private ConfigurableFilterDataProvider<SystemConfig,Void, SystemConfigurationFilter> getGridDataProvider(){
        DataProvider<SystemConfig, SystemConfigurationFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<SystemConfigurationFilter> filter = query.getFilter();

                            List<SystemConfig> systemConfigList =
                                    this.systemConfigImplementation.findSystemConfigsForSearch(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getIdentifierFilter()).orElse(null)
                                    );

                            this.mzGrid.updateGrid(systemConfigList);
                            return systemConfigList.stream();
                        },

                        query -> {
                            Optional<SystemConfigurationFilter> filter = query.getFilter();
                            return this.systemConfigImplementation.countSystemConfigsForSearch(
                                    filter.map(f -> f.getIdentifierFilter()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.systemConfigurationFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }


    public ConfigurableFilterDataProvider<SystemConfig, Void, SystemConfigurationFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<SystemConfig, Void, SystemConfigurationFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }


    public String getIdentifierValue() {

        // Farz karein 'identifierField' woh TextField hai jo search ke liye use ho raha hai
        if (identifierField != null) {

            // 1. Value nikal kar trim karein
            String value = identifierField.getValue();

            if (value != null) {
                value = value.trim();
            }

            // 2. Check karein agar trim karne ke baad bhi khaali hai
            if (value == null || value.isEmpty()) {
                return null; // Null return karein taake backend "no filter" samjhe
            }

            return value; // Sahi filter value return karein
        }

        // Agar field hi initialize nahi hua
        return null;
    }
}