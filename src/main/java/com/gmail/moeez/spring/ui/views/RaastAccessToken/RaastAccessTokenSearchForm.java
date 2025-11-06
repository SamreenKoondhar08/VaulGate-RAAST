package com.gmail.moeez.spring.ui.views.RaastAccessToken;

import com.gmail.moeez.spring.Backend.Models.RaastAccessToken.RaastAccessToken;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastAccessTokenImplementation.RaastAccessTokenImplementation;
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
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.SortDirection;
import com.vaadin.flow.data.binder.Validator;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import com.gmail.moeez.spring.ui.util.LocalDateToLongConverter;

import java.time.LocalDate;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class RaastAccessTokenSearchForm extends FormLayout {
    private final MyLogger Logger = MyLogger.getLogger(RaastAccessTokenSearchForm.class);

    private ConfigurableFilterDataProvider<RaastAccessToken, Void, RaastAccessTokenFilter> dp;
    // Yeh object form fields se bind hota hai aur current filters rakhta hai.
    private final RaastAccessTokenFilter raastAccessTokenFilter = new RaastAccessTokenFilter();

    private MZGrid mzGrid;

    private final RaastAccessTokenImplementation raastAccessTokenImplementation;

    private final DatePicker createdDateStart = new DatePicker();
    private final DatePicker createdDateEnd = new DatePicker();
    private final ComboBox<Map.Entry<Integer, String>> isExpired = new ComboBox<>();


    private Button save;
    private Button cancel;

    public RaastAccessTokenSearchForm(RaastAccessTokenImplementation raastAccessTokenImplementation,
                                      ConfigurableFilterDataProvider<RaastAccessToken, Void, RaastAccessTokenFilter> dp) {
        this.mzGrid = new MZGrid();
        this.raastAccessTokenImplementation = raastAccessTokenImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        this.createdDateStart.setPlaceholder(getTranslation("AccessToken.CreatedDateStart"));
        this.createdDateStart.setClearButtonVisible(true);
        this.createdDateStart.addValueChangeListener(event -> {
            cancel.setEnabled(true);
            raastAccessTokenFilter.binder.validate();
        });

        this.createdDateEnd.setPlaceholder(getTranslation("AccessToken.CreatedDateEnd"));
        this.createdDateEnd.setClearButtonVisible(true);
        this.createdDateEnd.addValueChangeListener(event -> {
            cancel.setEnabled(true);
            raastAccessTokenFilter.binder.validate();
        });

        this.isExpired.setPlaceholder(getTranslation("AccessToken.IsExpired"));
        this.isExpired.setItems(
                new SimpleImmutableEntry<>(1, getTranslation("status.Yes")),
                new SimpleImmutableEntry<>(0, getTranslation("status.No"))
        );
        this.isExpired.setItemLabelGenerator(Map.Entry::getValue);
        this.isExpired.setClearButtonVisible(true);
        this.isExpired.addValueChangeListener(event -> cancel.setEnabled(true));


        this.createdDateStart.setLocale(SpringVaadinSession.getCurrent().getLocale());
        this.createdDateEnd.setLocale(SpringVaadinSession.getCurrent().getLocale());

    }

    private void initiateBinder(){
        // Existing Date Range Validator (checks Start is before End)
        Validator<LocalDate> dateRangeValidator = (date, context) -> {
            LocalDate startDate = createdDateStart.getValue();
            LocalDate endDate = createdDateEnd.getValue();

            // Only check for range if both are present.
            if (startDate != null && endDate != null && startDate.isAfter(endDate)) {
                return ValidationResult.error(getTranslation("main.KindlyProvideAppropriateDateRange"));
            }

            return ValidationResult.ok();
        };

        // FIX: Naya Start Date Pair Validator
        Validator<LocalDate> startDatePairValidator = (date, context) -> {
            LocalDate startDate = createdDateStart.getValue();
            LocalDate endDate = createdDateEnd.getValue();

            // Check if End Date is present, but Start Date is missing
            if (endDate != null && startDate == null) {

                return ValidationResult.error(getTranslation("AccessToken.CreatedDateStart") + " " + getTranslation("main.IsRequired"));
            }

            return ValidationResult.ok();
        };


        Validator<LocalDate> endDatePairValidator = (date, context) -> {
            LocalDate startDate = createdDateStart.getValue();
            LocalDate endDate = createdDateEnd.getValue();

            // Check if Start Date is present, but End Date is missing
            if (startDate != null && endDate == null) {
                return ValidationResult.error(getTranslation("AccessToken.CreatedDateEnd") + " " + getTranslation("main.IsRequired"));
            }

            return ValidationResult.ok();
        };

        this.raastAccessTokenFilter.binder.forField(createdDateStart)
                .withValidator(startDatePairValidator)
                .withValidator(dateRangeValidator) // Existing validation
                .withConverter(new LocalDateToLongConverter(getTranslation("error.invalidDate")))
                .bind(RaastAccessTokenFilter::getCreatedDateStart, RaastAccessTokenFilter::setCreatedDateStart);

        this.raastAccessTokenFilter.binder.forField(createdDateEnd)
                .withValidator(endDatePairValidator) // FIX: Naya validation added
                .withValidator(dateRangeValidator) // Existing validation
                .withConverter(new LocalDateToLongConverter(getTranslation("error.invalidDate")))
                .bind(RaastAccessTokenFilter::getCreatedDateEnd, RaastAccessTokenFilter::setCreatedDateEnd);


        this.raastAccessTokenFilter.binder.forField(isExpired)
                .bind(
                        filter -> {
                            Integer filterValue = filter.getIsExpired();
                            if (filterValue == null) return null;

                            return isExpired.getDataProvider().fetch(new com.vaadin.flow.data.provider.Query<>())
                                    .filter(entry -> entry.getKey().equals(filterValue))
                                    .findFirst().orElse(null);
                        },
                        (filter, value) -> filter.setIsExpired(value != null ? value.getKey() : null)
                );

    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4, ResponsiveStep.LabelsPosition.TOP));

        this.add(createdDateStart, 2);
        this.add(createdDateEnd, 2);
        this.add(isExpired, 2);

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
                // Log Removed: --- [SEARCH START] --- Save button clicked. Starting validation check.
                boolean isFormValid = this.raastAccessTokenFilter.binder.writeBeanIfValid(this.raastAccessTokenFilter);

                // Log Removed: Binder validation result (isFormValid)
                // Log Restored to original intent, but with correct description
                Logger.info("The RaastAccessTokenSearchForm executed with filters: " + this.raastAccessTokenFilter.toString() + "\n");

                if (isFormValid) {
                    // Log Removed: SUCCESS: Filters after bind

                    this.raastAccessTokenFilter.setCreatedTimeStart(null);
                    this.raastAccessTokenFilter.setCreatedTimeEnd(null);

                    if(this.dp != null){
                        this.dp.setFilter(this.raastAccessTokenFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH, raastAccessTokenFilter);
                }
                else {
                    BinderValidationStatus<RaastAccessTokenFilter> validate = this.raastAccessTokenFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                    // Log Restored to ERROR level
                    this.Logger.error("Search form validation error: " + errorText);
                }


            }catch(Exception ex){
                // Log Restored to ERROR level
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            }
            finally{
                save.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);
                // Log Removed: --- [SEARCH END] --- Search process finished.
            }
        });

        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");

            this.raastAccessTokenFilter.setCreatedDateStart(null);
            this.raastAccessTokenFilter.setCreatedDateEnd(null);
            this.raastAccessTokenFilter.setCreatedTimeStart(null);
            this.raastAccessTokenFilter.setCreatedTimeEnd(null);
            this.raastAccessTokenFilter.setIsExpired(null);


            this.raastAccessTokenFilter.binder.readBean(this.raastAccessTokenFilter);

            if(this.dp != null){
                this.dp.setFilter(this.raastAccessTokenFilter);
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

    private ConfigurableFilterDataProvider<RaastAccessToken, Void, RaastAccessTokenFilter> getGridDataProvider(){
        DataProvider<RaastAccessToken, RaastAccessTokenFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<RaastAccessTokenFilter> filter = query.getFilter();

                            List<RaastAccessToken> raastAccessTokenList =
                                    this.raastAccessTokenImplementation.findRaastAccessTokensForSearch(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),

                                            filter.map(RaastAccessTokenFilter::getCreatedDateStart).orElse(null),
                                            filter.map(RaastAccessTokenFilter::getCreatedDateEnd).orElse(null),
                                            (Long) null,
                                            (Long) null,
                                            filter.map(RaastAccessTokenFilter::getIsExpired).orElse(null)
                                    );

                            this.mzGrid.updateGrid(raastAccessTokenList);
                            return raastAccessTokenList.stream();
                        },

                        query -> {
                            Optional<RaastAccessTokenFilter> filter = query.getFilter();
                            return this.raastAccessTokenImplementation.countRaastAccessTokensForSearch(
                                    filter.map(RaastAccessTokenFilter::getCreatedDateStart).orElse(null),
                                    filter.map(RaastAccessTokenFilter::getCreatedDateEnd).orElse(null),
                                    (Long) null,
                                    (Long) null,
                                    filter.map(RaastAccessTokenFilter::getIsExpired).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.raastAccessTokenFilter);
        return this.dp;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public ConfigurableFilterDataProvider<RaastAccessToken, Void, RaastAccessTokenFilter> getDp() {
        return dp;
    }

    // --- BULK DOWNLOAD METHOD Added by Samreen koondhar on 05/11/2025 ---
    /**
     * Bulk download feature ke liye current filter object provide karta hai.
     * Binding ki wajah se, raastAccessTokenFilter object mein hamesha latest valid values hongi.
     * @return RaastAccessTokenFilter object containing current search criteria.
     */
    public RaastAccessTokenFilter getCurrentFilter() {
        // Validation check zaruri nahi, kyunki button click se pehle humein waapis write-back nahi karna
        // aur reset button bhi filter ko reset kar deta hai.
        return this.raastAccessTokenFilter;
    }
    // end ------------------------------------------------------------------

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}