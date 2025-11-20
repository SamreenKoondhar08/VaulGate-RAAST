package com.gmail.moeez.spring.ui.views.UserManagement.SecurityLogging;

import com.beust.jcommander.internal.Lists;
import com.gmail.moeez.spring.Backend.Models.User.SecurityLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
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
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.timepicker.TimePicker;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.SortDirection;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.*;
import java.util.stream.Collectors;

public class SecurityLoggingSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(SecurityLoggingSearchForm.class);

    private ConfigurableFilterDataProvider<SecurityLog,Void, SecurityLoggingFilters> dp;
    private SecurityLoggingFilters securityLoggingFilters = new SecurityLoggingFilters();
    private MZGrid mzGrid;
    private Integer PageSize = 10;


    private SecurityLogImplementation securityLogImplementation;

    //Form Elements
    private TextField username = new TextField();
    private ComboBox<UserAction> action = new ComboBox<>();
    private DatePicker tranDateFrom = new DatePicker();
    private TimePicker tranTimeFrom = new TimePicker();
    private DatePicker tranDateTo = new DatePicker();
    private TimePicker tranTimeTo = new TimePicker();

    private Button save;
    private Button cancel;

    public SecurityLoggingSearchForm(SecurityLogImplementation securityLogImplementation) {
        this.mzGrid = new MZGrid();
        this.securityLogImplementation = securityLogImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }


    private void initiateFormFields(){

        username.setPlaceholder(getTranslation("SecurityLog.username"));
        username.setRequiredIndicatorVisible(true);
        username.setValueChangeMode(ValueChangeMode.EAGER);
        username.addValueChangeListener(event ->{
            this.securityLoggingFilters.setUsername(event.getValue());
            cancel.setEnabled(true);

        });

        action.setItems(UserAction.getUserActionsList());
        action.setItemLabelGenerator(item -> item.toString());
        action.setPlaceholder(getTranslation("SecurityLog.action"));
        action.setRequiredIndicatorVisible(true);
        action.setClearButtonVisible(true);
        action.addValueChangeListener(event ->{
            this.securityLoggingFilters.setAction(event.getValue());
            cancel.setEnabled(true);
        });

        tranDateFrom.setPlaceholder(getTranslation("SecurityLog.FromDate"));
        tranDateFrom.setClearButtonVisible(true);
        // FIX 1: Required properties hata di gayin
        // tranDateFrom.setRequired(true);
        // tranDateFrom.setRequiredIndicatorVisible(true);
        tranDateFrom.addValueChangeListener(event ->{
            this.securityLoggingFilters.setTranDateFromFilter(event.getValue());
            cancel.setEnabled(true);
        });

        tranTimeFrom.setPlaceholder(getTranslation("SecurityLog.FromTime"));
        tranTimeFrom.setClearButtonVisible(true);
        tranTimeFrom.addValueChangeListener(event ->{
            this.securityLoggingFilters.setTranTimeFromFilter(event.getValue());
            cancel.setEnabled(true);
        });


        tranDateTo.setClearButtonVisible(true);
        // FIX 1: Required properties hata di gayin
        // tranDateTo.setRequired(true);
        // tranDateTo.setRequiredIndicatorVisible(true);
        tranDateTo.setPlaceholder(getTranslation("SecurityLog.ToDate"));
        tranDateTo.addValueChangeListener(event ->{
            this.securityLoggingFilters.setTranDateToFilter(event.getValue());
            cancel.setEnabled(true);
        });

        tranTimeTo.setPlaceholder(getTranslation("SecurityLog.ToTime"));
        tranTimeTo.setClearButtonVisible(true);
        tranTimeTo.addValueChangeListener(event ->{
            this.securityLoggingFilters.setTranTimeToFilter(event.getValue());
            cancel.setEnabled(true);
        });

    }

    // SecurityLoggingSearchForm.java

    private void initiateBinder(){
        this.securityLoggingFilters.binder.forField(username)
                .bind(SecurityLoggingFilters::getUsername, SecurityLoggingFilters::setUsername);

        this.securityLoggingFilters.binder.forField(action)
                .bind(SecurityLoggingFilters::getAction, SecurityLoggingFilters::setAction);

        // --- Date Range Validation (Yeh sahi hai, isko nahi chherenge) ---
        this.securityLoggingFilters.binder.forField(tranDateFrom).withValidator(
                TranDateFrom -> {
                    if (tranDateTo.getValue() == null) {
                        return true;
                    }
                    return TranDateFrom != null && !TranDateFrom.isAfter(tranDateTo.getValue());
                },
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(SecurityLoggingFilters::getTranDateFromFilter, SecurityLoggingFilters::setTranDateFromFilter);

        this.securityLoggingFilters.binder.forField(tranDateTo).withValidator(
                TranDateTo -> {
                    if (tranDateFrom.getValue() == null) {
                        return true;
                    }
                    return TranDateTo != null && !TranDateTo.isBefore(tranDateFrom.getValue());
                },
                getTranslation("main.KindlyProvideAppropriateDateLength")
        ).bind(SecurityLoggingFilters::getTranDateToFilter, SecurityLoggingFilters::setTranDateToFilter);


        // --- FIX: Conditional Time Validation ko hata dena hai ---

        // Validation for tranTimeFrom: Agar Date From bhari hai, toh Time From bhi zaroori hai (REMOVE/COMMENT OUT)
        this.securityLoggingFilters.binder.forField(tranTimeFrom)
                /*.withValidator( // <-- Yeh line comment out kar di
                        TranTimeFrom -> {
                            // Agar tranDateFrom khali hai, toh time optional hai (valid)
                            if (tranDateFrom.getValue() == null) {
                                return true;
                            }
                            // Agar tranDateFrom bhara hai, toh time zaroori hai
                            return TranTimeFrom != null;
                        },
                        getTranslation("main.TimeRequiredWithDateFrom") // Naya translation key use karein ya hardcode
                )*/
                .bind(SecurityLoggingFilters::getTranTimeFromFilter, SecurityLoggingFilters::setTranTimeFromFilter);

        // Validation for tranTimeTo: Agar Date To bhari hai, toh Time To bhi zaroori hai (REMOVE/COMMENT OUT)
        this.securityLoggingFilters.binder.forField(tranTimeTo)
                /*.withValidator( // <-- Yeh line comment out kar di
                        TranTimeTo -> {
                            // Agar tranDateTo khali hai, toh time optional hai (valid)
                            if (tranDateTo.getValue() == null) {
                                return true;
                            }
                            // Agar tranDateTo bhara hai, toh time zaroori hai
                            return TranTimeTo != null;
                        },
                        getTranslation("main.TimeRequiredWithDateTo")
                )*/
                .bind(SecurityLoggingFilters::getTranTimeToFilter, SecurityLoggingFilters::setTranTimeToFilter);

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


        this.add(username, 1);
        this.add(action ,1);
        this.add(tranDateFrom,1);
        this.add(tranTimeFrom ,1);
        this.add(tranDateTo,1);
        this.add(tranTimeTo ,1);
        this.addClassName("custom-form");

        save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        // Added by hiba for disabling multiple clicks
        cancel.setEnabled(false);
        save.setDisableOnClick(true);
        save.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true;})", cancel);
        ////


        save.addClickListener(e -> {
            try {
//////      Added by Hiba 10 Nov 2022 for logs
                if(username.isEmpty() && action.isEmpty() && tranDateFrom.isEmpty() && tranTimeFrom.isEmpty() && tranDateTo.isEmpty() && tranTimeTo.isEmpty() )
                {
                    Logger.info("The SecurityLoginSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The SecurityLoginSearchForm page started and search via  : username: "  +textGenerator(username.getValue())+ " action: "+action.getValue()+
                            " trandatefrom: "+ tranDateFrom.getValue()+" trantimefrom: "+tranTimeFrom.getValue()+" trandateto: "+tranDateTo.getValue()+" trantimeto: "+tranTimeTo.getValue() + "\n");

                }
//////

                this.securityLoggingFilters.setTransactionFromDateTime();
                this.securityLoggingFilters.setTransactionToDateTime();

                if (this.securityLoggingFilters.binder.isValid()) {

                    if(this.dp != null){
                        this.dp.setFilter(this.securityLoggingFilters);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,this.securityLoggingFilters);
                }
                else {
                    BinderValidationStatus<SecurityLoggingFilters> validate = this.securityLoggingFilters.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
                Thread.sleep(3000);


//
            }catch(Exception ex){
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            }

            // Added by hiba for disabling multiple clicks
            finally{
                save.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);
            }
            ////


        });
//
        cancel.addClickListener(e -> {
            //////      Added by Hiba 10 Nov 2022 for logs
            Logger.info("The reset button is pressed \n");
            //////
            this.securityLoggingFilters.binder.readBean(null);
            tranDateFrom.clear();
            tranDateTo.clear();
            tranTimeFrom.clear();
            tranTimeTo.clear();

            if(this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }

        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions,4);
    }

    private ConfigurableFilterDataProvider<SecurityLog,Void,SecurityLoggingFilters> getGridDataProvider(){
        DataProvider<SecurityLog, SecurityLoggingFilters> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<SecurityLoggingFilters> filter = query.getFilter();
                            List<SecurityLog> list =
                                    this.securityLogImplementation.findTransactionLogByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getUsername()).orElse(null),
                                            filter.map(f -> f.getAction()).orElse(null),
                                            filter.map(f -> f.getTransactionFromDateTime()).orElse(null),
                                            filter.map(f -> f.getTransactionToDateTime()).orElse(null)
                                    );

                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },

                        query -> {
                            Optional<SecurityLoggingFilters> filter = query.getFilter();
                            return this.securityLogImplementation.countFindTransactionLogByFilterCriteria(
                                    filter.map(f -> f.getUsername()).orElse(null),
                                    filter.map(f -> f.getAction()).orElse(null),
                                    filter.map(f -> f.getTransactionFromDateTime()).orElse(null),
                                    filter.map(f -> f.getTransactionToDateTime()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.securityLoggingFilters);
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

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }



    // --- BULK EXPORT GETTER METHODS ---
    // Yeh methods filters ki values ko SecurityLoggingListView tak pahunchate hain.

    public String getUsernameValue() {
        return this.securityLoggingFilters.getUsername();
    }

    public UserAction getActionValue() {
        return this.securityLoggingFilters.getAction();
    }

    public java.time.LocalDateTime getDateFromValue() {
        return this.securityLoggingFilters.getTransactionFromDateTime();
    }

    public java.time.LocalDateTime getDateToValue() {
        return this.securityLoggingFilters.getTransactionToDateTime();
    }
    // --- BULK EXPORT GETTER METHODS END ---
}



