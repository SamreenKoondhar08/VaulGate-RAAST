package com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFTInTracker;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFTInTracker;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastFtOutSafImplementation.RaastFTInTrackerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datepicker.DatePicker;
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
import com.vaadin.flow.data.converter.LocalDateToDateConverter;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
/**
 * Created by Samreen Koondhar on 2025/10/1.
 */
public class RaastFTInTrackerSearchForm extends FormLayout {
    private final MyLogger Logger = MyLogger.getLogger(RaastFTInTrackerSearchForm.class);

    private ConfigurableFilterDataProvider<RaastFTInTracker, Void, RaastFTInTrackerFilter> dp;
    private final RaastFTInTrackerFilter raastFTInTrackerFilter = new RaastFTInTrackerFilter();

    private MZGrid mzGrid;

    private final RaastFTInTrackerImplementation raastFTInTrackerImplementation;

    private final DatePicker logDateStart = new DatePicker();
    private final TextField serviceName = new TextField();
    private final TextField origDataElement = new TextField();

    private Button save;
    private Button cancel;

    public RaastFTInTrackerSearchForm(RaastFTInTrackerImplementation raastFTInTrackerImplementation,
                                      ConfigurableFilterDataProvider<RaastFTInTracker, Void, RaastFTInTrackerFilter> dp) {
        this.mzGrid = new MZGrid();
        this.raastFTInTrackerImplementation = raastFTInTrackerImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        this.logDateStart.setPlaceholder(getTranslation("Tracker.LogDateStart"));
        this.logDateStart.setClearButtonVisible(true);
        this.logDateStart.addValueChangeListener(event -> cancel.setEnabled(true));

        this.serviceName.setPlaceholder(getTranslation("Tracker.ServiceName"));
        this.serviceName.setValueChangeMode(ValueChangeMode.EAGER);
        this.serviceName.addValueChangeListener(event -> cancel.setEnabled(true));

        this.origDataElement.setPlaceholder(getTranslation("Tracker.OrigDataElement"));
        this.origDataElement.setValueChangeMode(ValueChangeMode.EAGER);
        this.origDataElement.addValueChangeListener(event -> cancel.setEnabled(true));
    }

    private void initiateBinder(){
        this.raastFTInTrackerFilter.binder.forField(logDateStart)
                .withConverter(new LocalDateToDateConverter())
                .bind(RaastFTInTrackerFilter::getLogDateStart, RaastFTInTrackerFilter::setLogDateStart);

        this.raastFTInTrackerFilter.binder.forField(serviceName)
                .bind(RaastFTInTrackerFilter::getServiceName, RaastFTInTrackerFilter::setServiceName);

        this.raastFTInTrackerFilter.binder.forField(origDataElement)
                .bind(RaastFTInTrackerFilter::getOrigDataElement, RaastFTInTrackerFilter::setOrigDataElement);
    }
    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4, ResponsiveStep.LabelsPosition.TOP));

        this.add(logDateStart, 2);
        this.add(serviceName, 2);
        this.add(origDataElement, 2);
        this.addClassName("custom-form");

        save = UIUtils.createPrimaryButton(getTranslation("main.search"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        cancel.setEnabled(false);
        save.setDisableOnClick(true);
        save.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);


        save.addClickListener(e -> {
            try {
                // *** FIX: writeBeanIfValid() call added to push field values to the filter object ***
                boolean isFormValid = this.raastFTInTrackerFilter.binder.writeBeanIfValid(this.raastFTInTrackerFilter);
                // ***********************************************************************************

                Logger.info("The RaastFTInTrackerSearchForm page started with filters: " + this.raastFTInTrackerFilter.toString() + "\n");

                if (isFormValid) {
                    if(this.dp != null){
                        this.dp.setFilter(this.raastFTInTrackerFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH, raastFTInTrackerFilter);
                }
                else {
                    BinderValidationStatus<RaastFTInTrackerFilter> validate = this.raastFTInTrackerFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                    this.Logger.error("Search form validation error: " + errorText);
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
            this.raastFTInTrackerFilter.setLogDateStart(null);
            this.raastFTInTrackerFilter.setServiceName(null);
            this.raastFTInTrackerFilter.setOrigDataElement(null);
            this.raastFTInTrackerFilter.binder.readBean(this.raastFTInTrackerFilter);

            if(this.dp != null){
                this.dp.setFilter(this.raastFTInTrackerFilter);
            }

            if(this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
                if (this.dp != null) {
                    this.mzGrid.getGrid().getDataProvider().refreshAll();
                }
            }
        });


        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions, 1);
    }

    private ConfigurableFilterDataProvider<RaastFTInTracker, Void, RaastFTInTrackerFilter> getGridDataProvider(){
        DataProvider<RaastFTInTracker, RaastFTInTrackerFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<RaastFTInTrackerFilter> filter = query.getFilter();

                            List<RaastFTInTracker> raastFTInTrackerList =
                                    this.raastFTInTrackerImplementation.findRaastRecordsForSearch(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getLogDateStart()).orElse(null),
                                            filter.map(f -> f.getServiceName()).orElse(null),
                                            filter.map(f -> f.getOrigDataElement()).orElse(null)
                                    );

                            this.mzGrid.updateGrid(raastFTInTrackerList);
                            return raastFTInTrackerList.stream();
                        },

                        query -> {
                            Optional<RaastFTInTrackerFilter> filter = query.getFilter();
                            return this.raastFTInTrackerImplementation.countRaastRecordsForSearch(
                                    filter.map(f -> f.getLogDateStart()).orElse(null),
                                    filter.map(f -> f.getServiceName()).orElse(null),
                                    filter.map(f -> f.getOrigDataElement()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.raastFTInTrackerFilter);
        return this.dp;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public ConfigurableFilterDataProvider<RaastFTInTracker, Void, RaastFTInTrackerFilter> getDp() {
        return dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String getServiceNameValue() {
        if (this.serviceName != null && this.serviceName.getValue() != null) {
            return this.serviceName.getValue();
        }
        return null;
    }
}