package com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFTOutTracker;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFTOutTracker;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastFtOutSafImplementation.RaastFTOutTrackerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFTInTracker.RaastFTInTrackerFilter;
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

public class RaastFTOutTrackerSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(RaastFTOutTrackerSearchForm.class);

    private ConfigurableFilterDataProvider<RaastFTOutTracker, Void, RaastFTOutTrackerFilter> dp;
    private RaastFTOutTrackerFilter raastFTOutTrackerFilter = new RaastFTOutTrackerFilter();

    private MZGrid mzGrid;

    private RaastFTOutTrackerImplementation raastFTOutTrackerImplementation;

    private DatePicker logDateStart = new DatePicker();
    private TextField serviceName = new TextField();
    private TextField origDataElement = new TextField();

    private Button save;
    private Button cancel;

    public RaastFTOutTrackerSearchForm(RaastFTOutTrackerImplementation raastFTOutTrackerImplementation,
                                       ConfigurableFilterDataProvider<RaastFTOutTracker, Void, RaastFTOutTrackerFilter> dp) {
        this.mzGrid = new MZGrid();
        this.raastFTOutTrackerImplementation = raastFTOutTrackerImplementation;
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
        this.raastFTOutTrackerFilter.binder.forField(logDateStart)
                .withConverter(new LocalDateToDateConverter())
                .bind(RaastFTOutTrackerFilter::getLogDateStart, RaastFTOutTrackerFilter::setLogDateStart);

        this.raastFTOutTrackerFilter.binder.forField(serviceName)
                .bind(RaastFTOutTrackerFilter::getServiceName, RaastFTOutTrackerFilter::setServiceName);

        this.raastFTOutTrackerFilter.binder.forField(origDataElement)
                .bind(RaastFTOutTrackerFilter::getOrigDataElement, RaastFTOutTrackerFilter::setOrigDataElement);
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
                this.raastFTOutTrackerFilter.binder.writeBeanIfValid(this.raastFTOutTrackerFilter);

                Logger.info("The RaastFTOutTrackerSearchForm page started with filters: " + this.raastFTOutTrackerFilter.toString() + "\n");

                if (this.raastFTOutTrackerFilter.binder.isValid()) {
                    if(this.dp != null){
                        this.dp.setFilter(this.raastFTOutTrackerFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH, raastFTOutTrackerFilter);
                }
                else {
                    BinderValidationStatus<RaastFTOutTrackerFilter> validate = this.raastFTOutTrackerFilter.binder.validate();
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


            this.raastFTOutTrackerFilter.setLogDateStart(null);
            this.raastFTOutTrackerFilter.setServiceName(null);
            this.raastFTOutTrackerFilter.setOrigDataElement(null);


            this.raastFTOutTrackerFilter.binder.readBean(this.raastFTOutTrackerFilter);

            if (this.dp != null) {
                this.dp.setFilter(this.raastFTOutTrackerFilter);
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

    private ConfigurableFilterDataProvider<RaastFTOutTracker, Void, RaastFTOutTrackerFilter> getGridDataProvider(){
        DataProvider<RaastFTOutTracker, RaastFTOutTrackerFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<RaastFTOutTrackerFilter> filter = query.getFilter();

                            List<RaastFTOutTracker> raastFTOutTrackerList =
                                    this.raastFTOutTrackerImplementation.findRaastRecordsForSearch(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getLogDateStart()).orElse(null),
                                            filter.map(f -> f.getServiceName()).orElse(null),
                                            filter.map(f -> f.getOrigDataElement()).orElse(null)
                                    );

                            this.mzGrid.updateGrid(raastFTOutTrackerList);
                            return raastFTOutTrackerList.stream();
                        },

                        query -> {
                            Optional<RaastFTOutTrackerFilter> filter = query.getFilter();
                            return this.raastFTOutTrackerImplementation.countRaastRecordsForSearch(
                                    filter.map(f -> f.getLogDateStart()).orElse(null),
                                    filter.map(f -> f.getServiceName()).orElse(null),
                                    filter.map(f -> f.getOrigDataElement()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.raastFTOutTrackerFilter);
        return this.dp;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public ConfigurableFilterDataProvider<RaastFTOutTracker, Void, RaastFTOutTrackerFilter> getDp() {
        return dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
    /// //////

    public RaastFTOutTrackerFilter getCurrentFilter() {
        return this.raastFTOutTrackerFilter;
    }
}