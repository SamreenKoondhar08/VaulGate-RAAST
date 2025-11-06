package com.gmail.moeez.spring.ui.views.RaastRejectCode;

import com.gmail.moeez.spring.Backend.Models.RaastRejectCode.RaastRejectCode;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastRejectCodeImplementation.RaastRejectCodeImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.AttachEvent;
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
import java.util.stream.Stream;

public class RaastRejectCodeSearchForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(RaastRejectCodeSearchForm.class);

    private ConfigurableFilterDataProvider<RaastRejectCode, Void, RaastRejectCodeFilter> dp;
    private RaastRejectCodeFilter raastRejectCodeFilter = new RaastRejectCodeFilter();

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private RaastRejectCodeImplementation raastRejectCodeImplementation;

    private TextField systemRespCodeField;
    private TextField codeField;
    private TextField descriptionField;

    private Button search;
    private Button cancel;


    public RaastRejectCodeSearchForm(RaastRejectCodeImplementation raastRejectCodeImplementation,
                                     ConfigurableFilterDataProvider<RaastRejectCode, Void, RaastRejectCodeFilter> dp) {

        this.raastRejectCodeImplementation = raastRejectCodeImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){
        this.systemRespCodeField = new TextField();
        this.systemRespCodeField.setPlaceholder(getTranslation("RaastRejectCode.SystemRespCode"));
        this.systemRespCodeField.setValueChangeMode(ValueChangeMode.EAGER);
        this.systemRespCodeField.addValueChangeListener(event ->{
            this.raastRejectCodeFilter.setSystemRespCodeFilter(event.getValue());
            cancel.setEnabled(true);
        });

        this.codeField = new TextField();
        this.codeField.setPlaceholder(getTranslation("RaastRejectCode.Code"));
        this.codeField.setValueChangeMode(ValueChangeMode.EAGER);
        this.codeField.addValueChangeListener(event ->{
            this.raastRejectCodeFilter.setCodeFilter(event.getValue());
            cancel.setEnabled(true);
        });

        this.descriptionField = new TextField();
        this.descriptionField.setPlaceholder(getTranslation("RaastRejectCode.Description"));
        this.descriptionField.setValueChangeMode(ValueChangeMode.EAGER);
        this.descriptionField.addValueChangeListener(event ->{
            this.raastRejectCodeFilter.setDescriptionFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder(){
        this.raastRejectCodeFilter.getBinder().forField(systemRespCodeField)
                .bind(RaastRejectCodeFilter::getSystemRespCodeFilter, RaastRejectCodeFilter::setSystemRespCodeFilter);

        this.raastRejectCodeFilter.getBinder().forField(codeField)
                .bind(RaastRejectCodeFilter::getCodeFilter, RaastRejectCodeFilter::setCodeFilter);

        this.raastRejectCodeFilter.getBinder().forField(descriptionField)
                .bind(RaastRejectCodeFilter::getDescriptionFilter, RaastRejectCodeFilter::setDescriptionFilter);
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


        HorizontalLayout fieldsLayout = new HorizontalLayout(systemRespCodeField, codeField, descriptionField);
        fieldsLayout.setWidthFull();
        fieldsLayout.setSpacing(true);


        this.add(fieldsLayout, 3);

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
                if(systemRespCodeField.isEmpty() && codeField.isEmpty() && descriptionField.isEmpty())
                {
                    Logger.info("The RaastRejectCodeSearchForm page started and search via wild search \n");
                }
                else
                {
                    Logger.info("The RaastRejectCodeSearchForm page started and search: systemRespCode=" + textGenerator(systemRespCodeField.getValue())
                            + ", code=" + textGenerator(codeField.getValue())
                            + ", description=" + textGenerator(descriptionField.getValue()) + "\n");
                }

                if (this.raastRejectCodeFilter.getBinder().isValid()) {
                    if(this.dp != null){
                        this.dp.setFilter(this.raastRejectCodeFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                        // Grid ko visible karein jab search successful ho
                        this.mzGrid.getMZGridWithHeader().setVisible(true);
                    }
                    else {
                        this.dp = getGridDataProvider();
                        this.mzGrid.setDataProviderAndUpdateGrid(this.dp);
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                        // Grid ko visible karein
                        this.mzGrid.getMZGridWithHeader().setVisible(true);
                    }
                    secLog(UserAction.SEARCH, raastRejectCodeFilter);
                }
                else {
                    BinderValidationStatus<RaastRejectCodeFilter> validate = this.raastRejectCodeFilter.getBinder().validate();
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
                search.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);
            }
        });

        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");

            this.raastRejectCodeFilter.getBinder().readBean(null);

            Stream.of(systemRespCodeField, codeField, descriptionField).forEach(TextField::clear);

            this.raastRejectCodeFilter.setSystemRespCodeFilter(null);
            this.raastRejectCodeFilter.setCodeFilter(null);
            this.raastRejectCodeFilter.setDescriptionFilter(null);

            if(this.dp != null) {
                this.dp.refreshAll();
            }

            if(this.mzGrid != null) {
                // Grid ko hide karein jab reset ho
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

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);

        if(this.dp == null) {
            // Agar aap Grid ko shuru mein hide karna chahte hain, toh yahan click() nahi karna chahiye.
            // Lekin, agar aap wild search se data load karna chahte hain (jaisa ke RaastMessageLog mein nahi tha,
            // lekin RaastRejectCodeListView mein aap ne pehle is tarah ka behavior chaha tha) toh yeh line rakhiye.
            // Behtar hai isay remove kar dein agar aap Grid ko sirf Search par dikhana chahte hain.
            // search.click(); // COMMENTED OUT: Taake page load par Grid show na ho.
        }
    }


    private ConfigurableFilterDataProvider<RaastRejectCode,Void, RaastRejectCodeFilter> getGridDataProvider(){
        DataProvider<RaastRejectCode, RaastRejectCodeFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<RaastRejectCodeFilter> filter = query.getFilter();

                            List<RaastRejectCode> raastRejectCodeList =
                                    this.raastRejectCodeImplementation.findRaastRejectCodesForSearch(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()), // SortDirection.DESCENDING kiya gaya jaisa ki PACSConfig mein tha.
                                            filter.map(RaastRejectCodeFilter::getSystemRespCodeFilter).orElse(null),
                                            filter.map(RaastRejectCodeFilter::getCodeFilter).orElse(null),
                                            filter.map(RaastRejectCodeFilter::getDescriptionFilter).orElse(null)
                                    );

                            this.mzGrid.updateGrid(raastRejectCodeList);
                            return raastRejectCodeList.stream();
                        },

                        query -> {
                            Optional<RaastRejectCodeFilter> filter = query.getFilter();
                            return this.raastRejectCodeImplementation.countRaastRejectCodesForSearch(
                                    filter.map(RaastRejectCodeFilter::getSystemRespCodeFilter).orElse(null),
                                    filter.map(RaastRejectCodeFilter::getCodeFilter).orElse(null),
                                    filter.map(RaastRejectCodeFilter::getDescriptionFilter).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.raastRejectCodeFilter);
        return this.dp;
    }

    // ➡️ FIX: Getters for buttons (ListView ko access dene ke liye)
    public Button getSearchButton() {
        return search;
    }

    public Button getCancelButton() {
        return cancel;
    }

    // Agar aap ListView mein getResetButton() use kar rahe hain toh yeh method bhi rakhein:
    public Button getResetButton() {
        return cancel;
    }


    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }


    public ConfigurableFilterDataProvider<RaastRejectCode, Void, RaastRejectCodeFilter> getDP() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<RaastRejectCode, Void, RaastRejectCodeFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }


    /// //BulkExport added by Samreen Koondhar
    public RaastRejectCodeFilter getCurrentFilter() {
        return this.raastRejectCodeFilter;
    }
}