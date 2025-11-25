package com.gmail.moeez.spring.ui.views.SwitchResponseCodes;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.SwitchRespCodesDataProvider;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchRespCodesImplementation;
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

import java.awt.*;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SwitchResponseCodesSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(SwitchResponseCodesSearchForm.class);

    private SwitchResponseCodesFilters switchResponseCodesFilters = new SwitchResponseCodesFilters();
    private ConfigurableFilterDataProvider<SwitchRespCodes, Void, SwitchResponseCodesFilters> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private SwitchRespCodesImplementation switchRespCodesImplementation;


    //Form Elements
    private ComboBox<SwitchRespCodes> switchRespCodesComboBox = new ComboBox<>();
    private TextField displayName = new TextField();
    private TextField englishDescription = new TextField();
    // private TextField frenchDescription = new TextField(); // REMOVED

    private Button search;
    private Button cancel;


    public SwitchResponseCodesSearchForm(SwitchRespCodesImplementation switchRespCodesImplementation,
                                         ConfigurableFilterDataProvider<SwitchRespCodes, Void, SwitchResponseCodesFilters> dp) {
        this.mzGrid = new MZGrid();
        this.switchRespCodesImplementation = switchRespCodesImplementation;
        this.dp = dp;
        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        switchRespCodesComboBox.setDataProvider(getResponseCodes());
        switchRespCodesComboBox.setItemLabelGenerator(switchRespCodes -> switchRespCodes.toString());
        switchRespCodesComboBox.setClearButtonVisible(true);
        switchRespCodesComboBox.setPlaceholder(getTranslation("SwitchResponseCodes.Code"));
        switchRespCodesComboBox.addValueChangeListener(event ->{
            this.switchResponseCodesFilters.setSwitchRespCodesFilter(event.getValue());
            cancel.setEnabled(true);
        });

        displayName.setPlaceholder(getTranslation("SwitchResponseCodes.DisplayName"));
        displayName.setClearButtonVisible(true);
        displayName.setValueChangeMode(ValueChangeMode.EAGER);

        displayName.addValueChangeListener(event ->{
            this.switchResponseCodesFilters.setDisplayNameFilter(event.getValue());
            cancel.setEnabled(true);
        });

        englishDescription.setPlaceholder(getTranslation("SwitchResponseCodes.Description"));
        englishDescription.setValueChangeMode(ValueChangeMode.EAGER);

        englishDescription.addValueChangeListener(event -> {
            this.switchResponseCodesFilters.setEnglishDescriptionFilter(event.getValue());
            cancel.setEnabled(true);
        });

        // frenchDescription.setPlaceholder(getTranslation("SwitchResponseCodes.FrenchDescription")); // REMOVED
        // frenchDescription.setValueChangeMode(ValueChangeMode.EAGER); // REMOVED

        // frenchDescription.addValueChangeListener(event -> { // REMOVED
        //     this.switchResponseCodesFilters.setFrenchDescriptionFilter(event.getValue()); // REMOVED
        //     cancel.setEnabled(true); // REMOVED
        // }); // REMOVED

    }

    private void initiateBinder() {

        this.switchResponseCodesFilters.getBinder().forField(switchRespCodesComboBox)
                .bind(SwitchResponseCodesFilters::getSwitchRespCodesFilter, SwitchResponseCodesFilters::setSwitchRespCodesFilter);

        this.switchResponseCodesFilters.getBinder().forField(displayName)
                .bind(SwitchResponseCodesFilters::getDisplayNameFilter, SwitchResponseCodesFilters::setDisplayNameFilter);

        // this.switchResponseCodesFilters.getBinder().forField(frenchDescription) // REMOVED
        //         .bind(SwitchResponseCodesFilters::getFrenchDescriptionFilter, SwitchResponseCodesFilters::setFrenchDescriptionFilter); // REMOVED

        this.switchResponseCodesFilters.getBinder().forField(englishDescription)
                .bind(SwitchResponseCodesFilters::getEnglishDescriptionFilter, SwitchResponseCodesFilters::setEnglishDescriptionFilter);
    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("600px", 3, // Changed from 4 to 3
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("1024px", 3, // Changed from 4 to 3
                        FormLayout.ResponsiveStep.LabelsPosition.TOP));

        this.add(displayName, 1);
        this.add(switchRespCodesComboBox, 1);
        this.add(englishDescription,1);
        // this.add(frenchDescription,1); // REMOVED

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
                ///////                  Added by Hiba 11 Nov 2022 for logs
                if(displayName.isEmpty() && switchRespCodesComboBox.isEmpty() &&
                        englishDescription.isEmpty() /*&& frenchDescription.isEmpty()*/) // frenchDescription check removed
                {
                    Logger.info("The ResponseCodeDefinitionSearchForm page started and search via wild search \n");
                }

                else
                {
                    // Logging updated to remove frenchDescription
                    Logger.info("The ResponseCodeDefinitionsSearchForm page started and search via  Display name: "
                            +textGenerator(displayName.getValue())+ " Code: "+switchRespCodesComboBox.getValue()+ " English Description: "
                            +textGenerator(englishDescription.getValue()) + "\n");
                    // Removed: " French Description: "+textGenerator(frenchDescription.getValue())

                }
///////

                if(this.switchResponseCodesFilters.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.switchResponseCodesFilters);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,switchResponseCodesFilters);
                } else {
                    BinderValidationStatus<SwitchResponseCodesFilters> validate = this.switchResponseCodesFilters.binder.validate();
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
            ///////        Added by Hiba 11 Nov 2022 for logs
            Logger.info("The reset button is pressed \n");
            //////

            this.switchResponseCodesFilters.binder.readBean(null);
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
        this.add(actions, 3); // Changed from 4 to 3

    }

    private ConfigurableFilterDataProvider<SwitchRespCodes, Void, SwitchResponseCodesFilters> getGridDataProvider() {
        DataProvider<SwitchRespCodes, SwitchResponseCodesFilters> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<SwitchResponseCodesFilters> filter = query.getFilter();
                            List<SwitchRespCodes> switchRespCodesList =
                                    this.switchRespCodesImplementation.findAllSwitchRespCodes(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getDisplayNameFilter()).orElse(null),
                                            filter.map(f -> f.getSwitchRespCodesFilter() != null ? f.getSwitchRespCodesFilter().getCode() : null ).orElse(null),
                                            filter.map(f -> f.getEnglishDescriptionFilter()).orElse(null)
                                            // filter.map(f -> f.getFrenchDescriptionFilter()).orElse(null) // REMOVED
                                    );
                            this.mzGrid.updateGrid(switchRespCodesList);
                            return switchRespCodesList.stream();
                        },

                        query -> {
                            Optional<SwitchResponseCodesFilters> filter = query.getFilter();
                            return this.switchRespCodesImplementation.countAll(
                                    filter.map(f -> f.getDisplayNameFilter()).orElse(null),
                                    filter.map(f -> f.getSwitchRespCodesFilter() != null ? f.getSwitchRespCodesFilter().getCode() : null ).orElse(null),
                                    filter.map(f -> f.getEnglishDescriptionFilter()).orElse(null)
                                    // filter.map(f -> f.getFrenchDescriptionFilter()).orElse(null) // REMOVED
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.switchResponseCodesFilters);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<SwitchRespCodes, Void,SwitchResponseCodesFilters> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<SwitchRespCodes, Void, SwitchResponseCodesFilters> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private DataProvider getResponseCodes() {
        return (new SwitchRespCodesDataProvider(this.switchRespCodesImplementation)).getDataProvider();
    }


    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }




        public String getDisplayNameValue() {
            return this.switchResponseCodesFilters.getDisplayNameFilter();
        }

        public String getCodeValue() {
            SwitchRespCodes selectedCode = this.switchResponseCodesFilters.getSwitchRespCodesFilter();
            return selectedCode != null ? selectedCode.getCode() : null;
        }

        public String getEnglishDescriptionValue() {
            return this.switchResponseCodesFilters.getEnglishDescriptionFilter();
        }

}