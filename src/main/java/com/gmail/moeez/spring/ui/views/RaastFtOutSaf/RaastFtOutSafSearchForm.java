package com.gmail.moeez.spring.ui.views.RaastFtOutSaf;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFtOutSaf;
import com.gmail.moeez.spring.ui.views.RaastAccessToken.RaastAccessTokenFilter;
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
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.converter.Converter;
import com.vaadin.flow.data.binder.Result;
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

public class RaastFtOutSafSearchForm extends FormLayout {
    private final MyLogger Logger = MyLogger.getLogger(RaastFtOutSafSearchForm.class);

    private ConfigurableFilterDataProvider<RaastFtOutSaf, Void, RaastFtOutSafFilter> dp;
    private final RaastFtOutSafFilter raastFtOutSafFilter = new RaastFtOutSafFilter();

    private MZGrid mzGrid;
    private final Integer PageSize = 10;

    private final RaastFtOutSafImplementation raastFtOutSafImplementation;

    private final DatePicker logDateStart = new DatePicker();
    private final DatePicker logDateEnd = new DatePicker();
    private final TextField txnRefNum = new TextField();
    private final TextField serviceName = new TextField();
    private final TextField respcode = new TextField();
    private final Select<String> isDeleted = new Select<>();
    private final Select<String> retransmitSignal = new Select<>();
    private final Select<String> isFirstAttempt = new Select<>();
    private final Select<String> isOnlyReversal = new Select<>();
    private final Checkbox isRetransmitCandidate = new Checkbox("Show Failed Inquiries");

    private Button save;
    private Button cancel;

    private Converter<String, String> createYesNoTo10Converter() {
        return new Converter<String, String>() {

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

    private final Converter<String, String> isDeletedConverter = createYesNoTo10Converter();
    private final Converter<String, String> retransmitSignalConverter = createYesNoTo10Converter();
    private final Converter<String, String> isFirstAttemptConverter = createYesNoTo10Converter();
    private final Converter<String, String> isOnlyReversalConverter = createYesNoTo10Converter();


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

        this.logDateStart.setPlaceholder(getTranslation("RaastFtOutSaf.LogDateStart"));
        this.logDateEnd.setPlaceholder(getTranslation("RaastFtOutSaf.LogDateEnd"));
        this.txnRefNum.setPlaceholder(getTranslation("RaastFtOutSaf.TxnRefNum"));
        this.serviceName.setPlaceholder(getTranslation("RaastFtOutSaf.ServiceName"));
        this.respcode.setPlaceholder(getTranslation("RaastFtOutSaf.RespCode"));


        this.isDeleted.setPlaceholder(getTranslation("RaastFtOutSaf.IsDeleted"));
        this.isDeleted.setItems("Yes", "No");
        this.retransmitSignal.setPlaceholder(getTranslation("RaastFtOutSaf.RetransmitSignal"));
        this.retransmitSignal.setItems("Yes", "No");
        this.isFirstAttempt.setPlaceholder(getTranslation("RaastFtOutSaf.IsFirstAttempt"));
        this.isFirstAttempt.setItems("Yes", "No");
        this.isOnlyReversal.setPlaceholder(getTranslation("RaastFtOutSaf.IsOnlyReversal"));
        this.isOnlyReversal.setItems("Yes", "No");


        this.isRetransmitCandidate.setValue(false);
        isRetransmitCandidate.addValueChangeListener(event -> cancel.setEnabled(true));


        logDateStart.addValueChangeListener(event -> cancel.setEnabled(true));
        logDateEnd.addValueChangeListener(event -> cancel.setEnabled(true));
        txnRefNum.addValueChangeListener(event -> cancel.setEnabled(true));
        serviceName.addValueChangeListener(event -> cancel.setEnabled(true));
        respcode.addValueChangeListener(event -> cancel.setEnabled(true));
        isDeleted.addValueChangeListener(event -> cancel.setEnabled(true));
        retransmitSignal.addValueChangeListener(event -> cancel.setEnabled(true));
        isFirstAttempt.addValueChangeListener(event -> cancel.setEnabled(true));
        isOnlyReversal.addValueChangeListener(event -> cancel.setEnabled(true));

        this.txnRefNum.setValueChangeMode(ValueChangeMode.EAGER);
        this.serviceName.setValueChangeMode(ValueChangeMode.EAGER);
        this.respcode.setValueChangeMode(ValueChangeMode.EAGER);
    }

    private void initiateBinder(){

        this.raastFtOutSafFilter.binder.forField(logDateStart)
                .withConverter(
                        localDate -> localDate != null ? Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant()) : null,
                        date -> date != null ? date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate() : null)
                .bind(RaastFtOutSafFilter::getLogDateStart, RaastFtOutSafFilter::setLogDateStart);


        this.raastFtOutSafFilter.binder.forField(logDateEnd)
                .withConverter(
                        localDate -> localDate != null ? Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant()) : null,
                        date -> date != null ? date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate() : null)
                .bind(RaastFtOutSafFilter::getLogDateEnd, RaastFtOutSafFilter::setLogDateEnd);


        this.raastFtOutSafFilter.binder.forField(txnRefNum)
                .bind(RaastFtOutSafFilter::getTxnRefNum, RaastFtOutSafFilter::setTxnRefNum);

        this.raastFtOutSafFilter.binder.forField(serviceName)
                .bind(RaastFtOutSafFilter::getServiceName, RaastFtOutSafFilter::setServiceName);

        this.raastFtOutSafFilter.binder.forField(respcode)
                .bind(RaastFtOutSafFilter::getRespcode, RaastFtOutSafFilter::setRespcode);

        this.raastFtOutSafFilter.binder.forField(isDeleted)
                .withConverter(isDeletedConverter)
                .bind(RaastFtOutSafFilter::getIsDeleted, RaastFtOutSafFilter::setIsDeleted);

        this.raastFtOutSafFilter.binder.forField(retransmitSignal)
                .withConverter(retransmitSignalConverter)
                .bind(RaastFtOutSafFilter::getRetransmitSignal, RaastFtOutSafFilter::setRetransmitSignal);

        this.raastFtOutSafFilter.binder.forField(isFirstAttempt)
                .withConverter(isFirstAttemptConverter)
                .bind(RaastFtOutSafFilter::getIsFirstAttempt, RaastFtOutSafFilter::setIsFirstAttempt);

        this.raastFtOutSafFilter.binder.forField(isOnlyReversal)
                .withConverter(isOnlyReversalConverter)
                .bind(RaastFtOutSafFilter::getIsOnlyReversal, RaastFtOutSafFilter::setIsOnlyReversal);

        this.raastFtOutSafFilter.binder.forField(isRetransmitCandidate)
                .bind(RaastFtOutSafFilter::getIsRetransmitCandidate, RaastFtOutSafFilter::setIsRetransmitCandidate);
    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 6, ResponsiveStep.LabelsPosition.TOP));



        this.add(logDateStart, logDateEnd, txnRefNum, serviceName, respcode, isDeleted, retransmitSignal, isFirstAttempt, isOnlyReversal, isRetransmitCandidate);
        this.addClassName("custom-form");
        setColspan(isRetransmitCandidate, 2);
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
                this.raastFtOutSafFilter.binder.writeBeanIfValid(this.raastFtOutSafFilter);

                Logger.info("RaastFtOutSafSearchForm search button pressed. Filter: " + raastFtOutSafFilter.toString() + "\n");

                if (this.raastFtOutSafFilter.binder.isValid()) {

                    if(this.dp != null){
                        this.dp.setFilter(this.raastFtOutSafFilter);

                        this.mzGrid.getMZGridWithHeader().setVisible(true);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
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

            this.raastFtOutSafFilter.setLogDateStart(null);
            this.raastFtOutSafFilter.setLogDateEnd(null);
            this.raastFtOutSafFilter.setTxnRefNum(null);
            this.raastFtOutSafFilter.setServiceName(null);
            this.raastFtOutSafFilter.setRespcode(null);
            this.raastFtOutSafFilter.setIsDeleted(null);
            this.raastFtOutSafFilter.setRetransmitSignal(null);
            this.raastFtOutSafFilter.setIsFirstAttempt(null);
            this.raastFtOutSafFilter.setIsOnlyReversal(null);

            this.raastFtOutSafFilter.setIsRetransmitCandidate(false);

            this.raastFtOutSafFilter.binder.readBean(this.raastFtOutSafFilter);

            isDeleted.setValue(null);
            retransmitSignal.setValue(null);
            isFirstAttempt.setValue(null);
            isOnlyReversal.setValue(null);
            isRetransmitCandidate.setValue(false);

            if(this.dp != null){
                this.dp.setFilter(this.raastFtOutSafFilter);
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

    private ConfigurableFilterDataProvider<RaastFtOutSaf, Void, RaastFtOutSafFilter> getGridDataProvider(){
        DataProvider<RaastFtOutSaf, RaastFtOutSafFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<RaastFtOutSafFilter> filter = query.getFilter();

                            // NOTE: 🛑 The actual fix for the date criteria issue must be applied inside
                            // the 'findRaastRecordsForSearch' method in RaastFtOutSafImplementation.java.
                            // The date filter (logDateStart/logDateEnd) must be combined with the
                            // 'isRetransmitCandidate' (Show Failed Inquiries) filter using a logical AND operator.

                            List<RaastFtOutSaf> raastFtOutSafList =
                                    this.raastFtOutSafImplementation.findRaastRecordsForSearch(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(RaastFtOutSafFilter::getLogDateStart).orElse(null), // Start Date (Bheja ja raha hai)
                                            filter.map(RaastFtOutSafFilter::getLogDateEnd).orElse(null),   // End Date (Bheja ja raha hai)
                                            filter.map(RaastFtOutSafFilter::getIsDeleted).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getRespcode).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getRetransmitSignal).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getIsFirstAttempt).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getTxnRefNum).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getServiceName).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getIsOnlyReversal).orElse(null),
                                            filter.map(RaastFtOutSafFilter::getIsRetransmitCandidate).orElse(false) // Failed Inquiries flag (Bheja ja raha hai)
                                    );

                            this.mzGrid.updateGrid(raastFtOutSafList);
                            return raastFtOutSafList.stream();
                        },

                        query -> {
                            Optional<RaastFtOutSafFilter> filter = query.getFilter();
                            return this.raastFtOutSafImplementation.countRaastRecordsForSearch(
                                    filter.map(RaastFtOutSafFilter::getLogDateStart).orElse(null), // Start Date (Bheja ja raha hai)
                                    filter.map(RaastFtOutSafFilter::getLogDateEnd).orElse(null),   // End Date (Bheja ja raha hai)
                                    filter.map(RaastFtOutSafFilter::getIsDeleted).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getRespcode).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getRetransmitSignal).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getIsFirstAttempt).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getTxnRefNum).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getServiceName).orElse(null),
                                    filter.map(RaastFtOutSafFilter::getIsOnlyReversal).orElse(null),

                                    filter.map(RaastFtOutSafFilter::getIsRetransmitCandidate).orElse(false) // Failed Inquiries flag (Bheja ja raha hai)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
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


    //added by  samreen
    public String gettxnRefNumValue() {

        return txnRefNum.getValue();
    }

    public RaastFtOutSafFilter getCurrentFilter() {
        return this.raastFtOutSafFilter;
    }

}