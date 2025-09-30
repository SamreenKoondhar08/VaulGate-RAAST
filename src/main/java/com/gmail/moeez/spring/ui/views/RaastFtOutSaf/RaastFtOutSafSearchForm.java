package com.gmail.moeez.spring.ui.views.RaastFtOutSaf;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFtOutSaf;
import com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFtOutSafFilter;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastFtOutSafImplementation.RaastFtOutSafImplementation;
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
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.converter.Converter;
import com.vaadin.flow.data.binder.Result; // Result class ka import
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.SortDirection;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by Samreen Koondhar on 30/09/2025.
 */
public class RaastFtOutSafSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(RaastFtOutSafSearchForm.class);

    private ConfigurableFilterDataProvider<RaastFtOutSaf, Void, RaastFtOutSafFilter> dp;
    private RaastFtOutSafFilter raastFtOutSafFilter = new RaastFtOutSafFilter(); // Original filter object

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private RaastFtOutSafImplementation raastFtOutSafImplementation;

    // --- Search Fields ---
    private DatePicker logDateStart = new DatePicker();
    private TextField txnRefNum = new TextField();
    private TextField serviceName = new TextField();
    private TextField respcode = new TextField();
    private Select<String> isDeleted = new Select<>();
    private Select<String> retransmitSignal = new Select<>();
    private Select<String> isFirstAttempt = new Select<>();
    private Select<String> isOnlyReversal = new Select<>();

    private Button save;
    private Button cancel;

    // --- Common Converter Logic (Ek utility function bana liya gaya hai) ---
    private Converter<String, String> createYesNoTo10Converter() {
        return new Converter<String, String>() {

            // Presentation (UI) to Model (Filter Object)
            @Override
            public Result<String> convertToModel(String presentationValue, com.vaadin.flow.data.binder.ValueContext context) {
                if (presentationValue == null) {
                    return Result.ok(null);
                }
                String modelValue;
                if ("Yes".equals(presentationValue)) {
                    modelValue = "1";
                } else if ("No".equals(presentationValue)) {
                    modelValue = "0";
                } else {
                    return Result.error("Invalid selection for filter field.");
                }
                return Result.ok(modelValue);
            }

            // Model (Filter Object) to Presentation (UI)
            @Override
            public String convertToPresentation(String modelValue, com.vaadin.flow.data.binder.ValueContext context) {
                if ("1".equals(modelValue)) {
                    return "Yes";
                } else if ("0".equals(modelValue)) {
                    return "No";
                }
                return null;
            }
        };
    }

    // Har field ke liye alag Converter instances
    private final Converter<String, String> isDeletedConverter = createYesNoTo10Converter();
    private final Converter<String, String> retransmitSignalConverter = createYesNoTo10Converter();
    private final Converter<String, String> isFirstAttemptConverter = createYesNoTo10Converter();
    private final Converter<String, String> isOnlyReversalConverter = createYesNoTo10Converter();
    // ----------------------------------------------------------------


    public RaastFtOutSafSearchForm(RaastFtOutSafImplementation raastFtOutSafImplementation,
                                   ConfigurableFilterDataProvider<RaastFtOutSaf, Void, RaastFtOutSafFilter> dp) {
        this.mzGrid = new MZGrid();
        this.raastFtOutSafImplementation = raastFtOutSafImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){

        // LogDateStart ko ab sirf 'LogDate' ke liye use karein.
        this.logDateStart.setPlaceholder(getTranslation("RaastFtOutSaf.LogDate"));
        this.txnRefNum.setPlaceholder(getTranslation("RaastFtOutSaf.TxnRefNum"));
        this.serviceName.setPlaceholder(getTranslation("RaastFtOutSaf.ServiceName"));
        this.respcode.setPlaceholder(getTranslation("RaastFtOutSaf.RespCode"));


        // UI mein ab "Yes" aur "No" dikhega
        this.isDeleted.setPlaceholder(getTranslation("RaastFtOutSaf.IsDeleted"));
        this.isDeleted.setItems("Yes", "No");
        this.retransmitSignal.setPlaceholder(getTranslation("RaastFtOutSaf.RetransmitSignal"));
        this.retransmitSignal.setItems("Yes", "No");
        this.isFirstAttempt.setPlaceholder(getTranslation("RaastFtOutSaf.IsFirstAttempt"));
        this.isFirstAttempt.setItems("Yes", "No");
        this.isOnlyReversal.setPlaceholder(getTranslation("RaastFtOutSaf.IsOnlyReversal"));
        this.isOnlyReversal.setItems("Yes", "No");

        // Value Change Listeners to enable Reset button
        logDateStart.addValueChangeListener(event -> cancel.setEnabled(true));
        txnRefNum.addValueChangeListener(event -> cancel.setEnabled(true));
        serviceName.addValueChangeListener(event -> cancel.setEnabled(true));
        respcode.addValueChangeListener(event -> cancel.setEnabled(true));
        isDeleted.addValueChangeListener(event -> cancel.setEnabled(true));
        retransmitSignal.addValueChangeListener(event -> cancel.setEnabled(true));
        isFirstAttempt.addValueChangeListener(event -> cancel.setEnabled(true));
        isOnlyReversal.addValueChangeListener(event -> cancel.setEnabled(true));

        // Eager mode for TextFields
        this.txnRefNum.setValueChangeMode(ValueChangeMode.EAGER);
        this.serviceName.setValueChangeMode(ValueChangeMode.EAGER);
        this.respcode.setValueChangeMode(ValueChangeMode.EAGER);
    }

    private void initiateBinder(){
        // DatePicker binding (LocalDate to Date conversion)
        this.raastFtOutSafFilter.binder.forField(logDateStart)
                .withConverter(
                        // Ab yeh logDate Start/End ki bajaye, sirf LOG_DATE filter ke liye istemal hoga
                        localDate -> localDate != null ? Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant()) : null,
                        date -> date != null ? date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate() : null)
                .bind(RaastFtOutSafFilter::getLogDateStart, RaastFtOutSafFilter::setLogDateStart);

        // String Fields binding
        this.raastFtOutSafFilter.binder.forField(txnRefNum)
                .bind(RaastFtOutSafFilter::getTxnRefNum, RaastFtOutSafFilter::setTxnRefNum);

        this.raastFtOutSafFilter.binder.forField(serviceName)
                .bind(RaastFtOutSafFilter::getServiceName, RaastFtOutSafFilter::setServiceName);

        this.raastFtOutSafFilter.binder.forField(respcode)
                .bind(RaastFtOutSafFilter::getRespcode, RaastFtOutSafFilter::setRespcode);

        // --- Select Fields binding: Har field ke liye alag converter object use ho raha hai ---
        this.raastFtOutSafFilter.binder.forField(isDeleted)
                .withConverter(isDeletedConverter) // Dedicated Converter
                .bind(RaastFtOutSafFilter::getIsDeleted, RaastFtOutSafFilter::setIsDeleted);

        this.raastFtOutSafFilter.binder.forField(retransmitSignal)
                .withConverter(retransmitSignalConverter) // Dedicated Converter
                .bind(RaastFtOutSafFilter::getRetransmitSignal, RaastFtOutSafFilter::setRetransmitSignal);

        this.raastFtOutSafFilter.binder.forField(isFirstAttempt)
                .withConverter(isFirstAttemptConverter) // Dedicated Converter
                .bind(RaastFtOutSafFilter::getIsFirstAttempt, RaastFtOutSafFilter::setIsFirstAttempt);

        this.raastFtOutSafFilter.binder.forField(isOnlyReversal)
                .withConverter(isOnlyReversalConverter) // Dedicated Converter
                .bind(RaastFtOutSafFilter::getIsOnlyReversal, RaastFtOutSafFilter::setIsOnlyReversal);
        // -----------------------------------------------------------------
    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 6, ResponsiveStep.LabelsPosition.TOP)); // 6 columns for better spacing

        // Add all fields to the form
        this.add(logDateStart, txnRefNum, serviceName, respcode, isDeleted, retransmitSignal, isFirstAttempt, isOnlyReversal);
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
                // IMPORTANT: Binder ko force karein taake latest values filter object mein likhi ja saken
                this.raastFtOutSafFilter.binder.writeBeanIfValid(this.raastFtOutSafFilter);

                Logger.info("RaastFtOutSafSearchForm search button pressed. Filter: " + raastFtOutSafFilter.toString() + "\n");

                if (this.raastFtOutSafFilter.binder.isValid()) {
                    // Binder se values RaastFtOutSafFilter object mein chali jaati hain

                    if(this.dp != null){
                        // DP already set hai, sirf filter aur grid ko refresh karein

                        // Yahan filter object ko naye search parameters se update kiya jata hai
                        this.dp.setFilter(this.raastFtOutSafFilter);

                        this.mzGrid.getMZGridWithHeader().setVisible(true);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        // DP null hai, naya DP bana kar set karein
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                        this.mzGrid.getMZGridWithHeader().setVisible(true);
                    }
                    secLog(UserAction.SEARCH, raastFtOutSafFilter);
                }
                else {
                    BinderValidationStatus<RaastFtOutSafFilter> validate = this.raastFtOutSafFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                    // Yahan validation error dikhane ka code aayega.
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

            // 1. Filter object ki fields ko manually clear karein taake binding barqarar rahe.
            this.raastFtOutSafFilter.setLogDateStart(null);
            this.raastFtOutSafFilter.setTxnRefNum(null);
            this.raastFtOutSafFilter.setServiceName(null);
            this.raastFtOutSafFilter.setRespcode(null);
            this.raastFtOutSafFilter.setIsDeleted(null);
            this.raastFtOutSafFilter.setRetransmitSignal(null);
            this.raastFtOutSafFilter.setIsFirstAttempt(null);
            this.raastFtOutSafFilter.setIsOnlyReversal(null);

            // 2. Binder ko updated/cleared object ke saath read karein taake UI fields reset ho jayen.
            this.raastFtOutSafFilter.binder.readBean(this.raastFtOutSafFilter);

            // 3. UI Select Fields ko manually null set karna (Double check ke liye)
            isDeleted.setValue(null);
            retransmitSignal.setValue(null);
            isFirstAttempt.setValue(null);
            isOnlyReversal.setValue(null);

            // 4. Data Provider ko empty filter se update karein
            if(this.dp != null){
                this.dp.setFilter(this.raastFtOutSafFilter);
            }

            if(this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
                // Grid Data Provider ko refresh karein
                if (this.dp != null) {
                    this.mzGrid.getGrid().getDataProvider().refreshAll();
                }
            }
        });

        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        // Isko 6 columns mein spread karne ke liye, 6 mein se 4 columns ka space denge.
        this.add(actions, 4);
    }

    private ConfigurableFilterDataProvider<RaastFtOutSaf, Void, RaastFtOutSafFilter> getGridDataProvider(){
        DataProvider<RaastFtOutSaf, RaastFtOutSafFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<RaastFtOutSafFilter> filter = query.getFilter();

                            List<RaastFtOutSaf> raastFtOutSafList =
                                    this.raastFtOutSafImplementation.findRaastRecordsForSearch(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(RaastFtOutSafFilter::getLogDateStart).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getIsDeleted).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getRespcode).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getRetransmitSignal).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getIsFirstAttempt).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getTxnRefNum).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getServiceName).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getIsOnlyReversal).orElse(null)
                                    );

                            this.mzGrid.updateGrid(raastFtOutSafList);
                            return raastFtOutSafList.stream();
                        },

                        query -> {
                            Optional<RaastFtOutSafFilter> filter = query.getFilter();
                            return this.raastFtOutSafImplementation.countRaastRecordsForSearch(
                                    filter.map(RaastFtOutSafFilter::getLogDateStart).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getIsDeleted).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getRespcode).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getRetransmitSignal).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getIsFirstAttempt).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getTxnRefNum).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getServiceName).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getIsOnlyReversal).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        // Naya DP bante hi, current filter set ho jata hai.
        this.dp.setFilter(this.raastFtOutSafFilter);
        return this.dp;
    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<RaastFtOutSaf, Void, RaastFtOutSafFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<RaastFtOutSaf, Void, RaastFtOutSafFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }

}