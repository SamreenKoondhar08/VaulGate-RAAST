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

    private final MyLogger Logger = MyLogger.getLogger(RaastRejectCodeSearchForm.class);

    private ConfigurableFilterDataProvider<RaastRejectCode, Void, RaastRejectCodeFilter> dp;
    private final RaastRejectCodeFilter raastRejectCodeFilter = new RaastRejectCodeFilter();

    private MZGrid mzGrid;
    private final Integer PageSize = 10;

    private final RaastRejectCodeImplementation raastRejectCodeImplementation;

    private final TextField systemRespCodeField = new TextField();
    private final TextField codeField = new TextField();
    private final TextField descriptionField = new TextField();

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
        this.systemRespCodeField.setPlaceholder(getTranslation("RaastRejectCode.SystemRespCode"));
        this.systemRespCodeField.setValueChangeMode(ValueChangeMode.EAGER);
        this.systemRespCodeField.addValueChangeListener(event ->{
            this.raastRejectCodeFilter.setSystemRespCodeFilter(event.getValue());
            cancel.setEnabled(true);
        });

        this.codeField.setPlaceholder(getTranslation("RaastRejectCode.Code"));
        this.codeField.setValueChangeMode(ValueChangeMode.EAGER);
        this.codeField.addValueChangeListener(event ->{
            this.raastRejectCodeFilter.setCodeFilter(event.getValue());
            cancel.setEnabled(true);
        });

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


        // RaastFtOutSafSearchForm ki tarah fields ko directly FormLayout mein add kiya.
        this.add(systemRespCodeField, codeField, descriptionField);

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
                // RaastFtOutSafSearchForm ki tarah writeBeanIfValid ka use.
                this.raastRejectCodeFilter.getBinder().writeBeanIfValid(this.raastRejectCodeFilter);

                Logger.info("RaastRejectCodeSearchForm search button pressed. Filter: " + raastRejectCodeFilter.toString() + "\n");

                if (this.raastRejectCodeFilter.getBinder().isValid()) {
                    if(this.dp != null){
                        this.dp.setFilter(this.raastRejectCodeFilter);
                        // Grid ko visible karein jab search successful ho
                        this.mzGrid.getMZGridWithHeader().setVisible(true);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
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
                    // Error notification yahan add ki ja sakti hai agar zaroori ho.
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

            // RaastFtOutSafSearchForm ki tarah fields ko null set karke readBean kiya.
            this.raastRejectCodeFilter.setSystemRespCodeFilter(null);
            this.raastRejectCodeFilter.setCodeFilter(null);
            this.raastRejectCodeFilter.setDescriptionFilter(null);

            // Binder ko filter object se refresh kar diya.
            this.raastRejectCodeFilter.getBinder().readBean(this.raastRejectCodeFilter);

            // Input fields ko bhi manually clear karna RaastFtOutSafSearchForm mein zaroori nahi tha, lekin ismein rakha hai
            // taake visual consistency rahe (agar readBean se clear na ho).
            Stream.of(systemRespCodeField, codeField, descriptionField).forEach(TextField::clear);


            if(this.dp != null) {
                this.dp.setFilter(this.raastRejectCodeFilter); // Filter update
            }

            if(this.mzGrid != null) {
                // Grid ko hide karein jab reset ho
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
                if (this.dp != null) { // Agar data provider set hai toh grid ko refresh kar dein.
                    this.mzGrid.getGrid().getDataProvider().refreshAll();
                }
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
        // Page load par Grid show na ho isliye search.click() hata diya gaya hai.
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
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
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

    // --- Getters and Setters ---

    public Button getSearchButton() {
        return search;
    }

    public Button getCancelButton() {
        return cancel;
    }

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
        // Binder se values ko current filter object mein write karna zaroori hai bulk download se pehle.
        this.raastRejectCodeFilter.getBinder().writeBeanIfValid(this.raastRejectCodeFilter);
        return this.raastRejectCodeFilter;
    }
}