package com.gmail.moeez.spring.ui.views.TransactionFieldRule;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.ChannelUIDataProvider;
import com.gmail.moeez.spring.Backend.GeneralDataProviders.TransactionCodeDataProvider;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.FraudRepositoryImplementation.FraudConfigurationImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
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
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionFieldRuleKeySearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(TransactionFieldRuleKeySearchForm.class);
    private FraudConfigurationImplementation fraudConfigurationImplementation;

    private ConfigurableFilterDataProvider<TxnBlockKey,Void, TransactionFieldRuleKeyFilter> dp;
    private TransactionFieldRuleKeyFilter filter = new TransactionFieldRuleKeyFilter();
    private MZGrid mzGrid;

    //Form Elements
    private TextField ruleName = new TextField();
    private ComboBox<TransactionCode> transactionCodeComboBox = new ComboBox();
    private ComboBox<ChannelUI> channelUIComboBox = new ComboBox();

    private Button save;
    private Button cancel;

    public TransactionFieldRuleKeySearchForm( FraudConfigurationImplementation fraudConfigurationImplementation) {
        this.mzGrid = new MZGrid();
        this.fraudConfigurationImplementation = fraudConfigurationImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields(){
        ruleName.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.ruleName"));
        ruleName.setRequiredIndicatorVisible(true);
        ruleName.addValueChangeListener(event ->{
            this.filter.setRuleName(event.getValue());
        });

        channelUIComboBox.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.channel"));
        channelUIComboBox.setRequiredIndicatorVisible(true);
        channelUIComboBox.setDataProvider(getChannelUIList());
        channelUIComboBox.setItemLabelGenerator(ChannelUI::getChannelName);
        channelUIComboBox.addValueChangeListener(event ->{
            this.filter.setChannelUI(event.getValue());
        });

        transactionCodeComboBox.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.txnCodeName"));
        transactionCodeComboBox.setRequiredIndicatorVisible(true);
        transactionCodeComboBox.setDataProvider(getTransactionCodeList());
        transactionCodeComboBox.setItemLabelGenerator(TransactionCode::getTransactionName);
        transactionCodeComboBox.addValueChangeListener(event ->{
            this.filter.setTransactionCode(event.getValue());
        });
    }

    private void initiateBinder(){
        this.filter.binder.forField(ruleName)
        .bind(TransactionFieldRuleKeyFilter::getRuleName, TransactionFieldRuleKeyFilter::setRuleName);

        this.filter.binder.forField(channelUIComboBox)
                .bind(TransactionFieldRuleKeyFilter::getChannelUI, TransactionFieldRuleKeyFilter::setChannelUI);

        this.filter.binder.forField(transactionCodeComboBox)
                .bind(TransactionFieldRuleKeyFilter::getTransactionCode, TransactionFieldRuleKeyFilter::setTransactionCode);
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

        this.add(ruleName, 2);
        this.add(channelUIComboBox, 2);
        this.add(transactionCodeComboBox, 2);
        this.addClassName("custom-form");

        save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        cancel = UIUtils.createContrastPrimaryButton(getTranslation("main.Reset"));


        save.addClickListener(e -> {
            try {

                if (this.filter.binder.isValid()) {

                    if(this.dp != null){
                        this.dp.setFilter(this.filter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }

                    secLog(UserAction.SEARCH, this.filter);
                }
                else {
                    BinderValidationStatus<TransactionFieldRuleKeyFilter> validate = this.filter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
//
            }catch(Exception ex){
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            }
        });
//
        cancel.addClickListener(e -> {
            this.filter.binder.readBean(null);

            if(this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions,4);
    }

    private DataProvider getTransactionCodeList(){
        return (new TransactionCodeDataProvider(this.fraudConfigurationImplementation.getTransactionCodeImplementation())).getDataProvider();
    }

    private DataProvider getChannelUIList(){
        return (new ChannelUIDataProvider(this.fraudConfigurationImplementation.getChannelUIImplementation())).getDataProvider();
    }


    private ConfigurableFilterDataProvider<TxnBlockKey,Void, TransactionFieldRuleKeyFilter> getGridDataProvider(){
        DataProvider<TxnBlockKey, TransactionFieldRuleKeyFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<TransactionFieldRuleKeyFilter> filter = query.getFilter();

                            List<TxnBlockKey> list =
                                    this.fraudConfigurationImplementation.findFRMTransactionFieldRuleKeyByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getRuleName()).orElse(null),
                                            filter.map(f -> f.getChannelUI()).orElse(null),
                                            filter.map(f -> f.getTransactionCode()).orElse(null)
                                    );

                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },

                        query -> {
                            Optional<TransactionFieldRuleKeyFilter> filter = query.getFilter();
                            return this.fraudConfigurationImplementation.countFRMTransactionFieldRuleKeyByFilterCriteria(
                                    filter.map(f -> f.getRuleName()).orElse(null),
                                    filter.map(f -> f.getChannelUI()).orElse(null),
                                    filter.map(f -> f.getTransactionCode()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.filter);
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
}
