package com.gmail.moeez.spring.ui.views.RaastMessageLog;

import com.gmail.moeez.spring.Backend.Models.RaastMessageLog.RaastMessageLog;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastMessageLogImplementation.RaastMessageLogImplementation;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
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
import com.vaadin.flow.data.binder.Validator;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


/**
 * Created By Samreen Koondhar on 2025/10/28.
 */
public class RaastMessageLogSearchForm extends FormLayout {
    private final MyLogger Logger = MyLogger.getLogger(RaastMessageLogSearchForm.class);

    private ConfigurableFilterDataProvider<RaastMessageLog, Void, RaastMessageLogFilter> dp;
    private final RaastMessageLogFilter raastMessageLogFilter = new RaastMessageLogFilter();

    private MZGrid mzGrid;

    private final RaastMessageLogImplementation raastMessageLogImplementation;

    private final TextField traceRefNum = new TextField();
    private final TextField msgType = new TextField();
    private final DatePicker logDateStart = new DatePicker();
    private final DatePicker logDateEnd = new DatePicker();


    private Button save;
    private Button cancel;

    public RaastMessageLogSearchForm(RaastMessageLogImplementation raastMessageLogImplementation,
                                     ConfigurableFilterDataProvider<RaastMessageLog, Void, RaastMessageLogFilter> dp) {
        this.mzGrid = new MZGrid();
        this.raastMessageLogImplementation = raastMessageLogImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        this.traceRefNum.setPlaceholder(getTranslation("MessageLog.TraceRefNum"));
        this.traceRefNum.setClearButtonVisible(true);
        this.traceRefNum.addValueChangeListener(event -> cancel.setEnabled(true));

        this.msgType.setPlaceholder(getTranslation("MessageLog.MsgType"));
        this.msgType.setClearButtonVisible(true);
        this.msgType.addValueChangeListener(event -> cancel.setEnabled(true));

        this.logDateStart.setPlaceholder(getTranslation("MessageLog.LogDateStart"));
        this.logDateStart.setClearButtonVisible(true);
        this.logDateStart.addValueChangeListener(event -> {
            cancel.setEnabled(true);
            raastMessageLogFilter.binder.validate();
        });

        this.logDateEnd.setPlaceholder(getTranslation("MessageLog.LogDateEnd"));
        this.logDateEnd.setClearButtonVisible(true);
        this.logDateEnd.addValueChangeListener(event -> {
            cancel.setEnabled(true);
            raastMessageLogFilter.binder.validate();
        });

        this.logDateStart.setLocale(SpringVaadinSession.getCurrent().getLocale());
        this.logDateEnd.setLocale(SpringVaadinSession.getCurrent().getLocale());
    }

    private void initiateBinder(){
        // Trace Ref Num binding
        this.raastMessageLogFilter.binder.forField(traceRefNum)
                .bind(RaastMessageLogFilter::getTraceRefNum, RaastMessageLogFilter::setTraceRefNum);

        // Message Type binding
        this.raastMessageLogFilter.binder.forField(msgType)
                .bind(RaastMessageLogFilter::getMsgType, RaastMessageLogFilter::setMsgType);


        // Existing Date Range Validator (checks Start is before End)
        Validator<LocalDate> dateRangeValidator = (date, context) -> {
            LocalDate startDate = logDateStart.getValue();
            LocalDate endDate = logDateEnd.getValue();

            // Only check for range if both are present.
            if (startDate != null && endDate != null && startDate.isAfter(endDate)) {
                return ValidationResult.error(getTranslation("main.KindlyProvideAppropriateDateRange"));
            }

            return ValidationResult.ok();
        };

        // Date Pair Validator (Start Date)
        Validator<LocalDate> startDatePairValidator = (date, context) -> {
            LocalDate startDate = logDateStart.getValue();
            LocalDate endDate = logDateEnd.getValue();

            // Check if End Date is present, but Start Date is missing
            if (endDate != null && startDate == null) {
                return ValidationResult.error(getTranslation("MessageLog.LogDateStart") + " " + getTranslation("main.IsRequired"));
            }

            return ValidationResult.ok();
        };

        // Date Pair Validator (End Date)
        Validator<LocalDate> endDatePairValidator = (date, context) -> {
            LocalDate startDate = logDateStart.getValue();
            LocalDate endDate = logDateEnd.getValue();

            // Check if Start Date is present, but End Date is missing
            if (startDate != null && endDate == null) {
                return ValidationResult.error(getTranslation("MessageLog.LogDateEnd") + " " + getTranslation("main.IsRequired"));
            }

            return ValidationResult.ok();
        };

        // LogDateStart Binding
        this.raastMessageLogFilter.binder.forField(logDateStart)
                .withValidator(startDatePairValidator)
                .withValidator(dateRangeValidator)

                .bind(RaastMessageLogFilter::getLogDateStart, RaastMessageLogFilter::setLogDateStart);

        // LogDateEnd Binding
        this.raastMessageLogFilter.binder.forField(logDateEnd)
                .withValidator(endDatePairValidator)
                .withValidator(dateRangeValidator)
                .bind(RaastMessageLogFilter::getLogDateEnd, RaastMessageLogFilter::setLogDateEnd);

    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4, ResponsiveStep.LabelsPosition.TOP));

        this.add(traceRefNum, 1);
        this.add(msgType, 1);
        this.add(logDateStart, 1);
        this.add(logDateEnd, 1);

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
                boolean isFormValid = this.raastMessageLogFilter.binder.writeBeanIfValid(this.raastMessageLogFilter);

                Logger.info("The RaastMessageLogSearchForm executed with filters: " + this.raastMessageLogFilter.toString() + "\n");

                if (isFormValid) {

                    if(this.dp != null){
                        this.dp.setFilter(this.raastMessageLogFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH, raastMessageLogFilter);
                }
                else {
                    BinderValidationStatus<RaastMessageLogFilter> validate = this.raastMessageLogFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                    this.Logger.error("Search form validation error: " + errorText);
                }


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

            this.raastMessageLogFilter.setTraceRefNum(null);
            this.raastMessageLogFilter.setMsgType(null);
            this.raastMessageLogFilter.setLogDateStart(null);
            this.raastMessageLogFilter.setLogDateEnd(null);


            this.raastMessageLogFilter.binder.readBean(this.raastMessageLogFilter);

            if(this.dp != null){
                this.dp.setFilter(this.raastMessageLogFilter);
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
        this.add(actions, 4);
    }

    private ConfigurableFilterDataProvider<RaastMessageLog, Void, RaastMessageLogFilter> getGridDataProvider(){
        DataProvider<RaastMessageLog, RaastMessageLogFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<RaastMessageLogFilter> filter = query.getFilter();

                            List<RaastMessageLog> raastMessageLogList =
                                    this.raastMessageLogImplementation.findRaastMessageLogsForSearch(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),

                                            filter.map(RaastMessageLogFilter::getTraceRefNum).orElse(null),
                                            filter.map(RaastMessageLogFilter::getMsgType).orElse(null),
                                            filter.map(RaastMessageLogFilter::getLogDateStart).orElse(null),
                                            filter.map(RaastMessageLogFilter::getLogDateEnd).orElse(null)
                                    );

                            this.mzGrid.updateGrid(raastMessageLogList);
                            return raastMessageLogList.stream();
                        },

                        query -> {
                            Optional<RaastMessageLogFilter> filter = query.getFilter();
                            return this.raastMessageLogImplementation.countRaastMessageLogsForSearch(
                                    filter.map(RaastMessageLogFilter::getTraceRefNum).orElse(null),
                                    filter.map(RaastMessageLogFilter::getMsgType).orElse(null),
                                    filter.map(RaastMessageLogFilter::getLogDateStart).orElse(null),
                                    filter.map(RaastMessageLogFilter::getLogDateEnd).orElse(null)
                            ).intValue();
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.raastMessageLogFilter);
        return this.dp;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public ConfigurableFilterDataProvider<RaastMessageLog, Void, RaastMessageLogFilter> getDp() {
        return dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    // RaastMessageLogSearchForm.java file mein add karein

    public RaastMessageLogFilter getCurrentFilter() {

        return this.raastMessageLogFilter;
    }
}