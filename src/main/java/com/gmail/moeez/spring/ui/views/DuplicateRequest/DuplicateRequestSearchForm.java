package com.gmail.moeez.spring.ui.views.DuplicateRequest;

import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog.TransactionLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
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

/**
 * // Samreen Koondhar: Created Search Form for Duplicate Request 30-12-2025
 */
public class DuplicateRequestSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(DuplicateRequestSearchForm.class);

    private ConfigurableFilterDataProvider<TransactionLog, Void, DuplicateRequestFilter> dp;
    private DuplicateRequestFilter duplicateRequestFilter = new DuplicateRequestFilter();

    private MZGrid mzGrid;
    private TransactionLogImplementation transactionLogImplementation;

    // Filter Fields
    // Samreen Koondhar: Moved rrn to top for first display 01-01-2026
    private TextField rrn = new TextField();
    private TextField serviceName = new TextField();
    private TextField transactionType = new TextField();
    private TextField raastMsgId = new TextField();
    private TextField txnRefNum = new TextField();

    private Button save;
    private Button cancel;

    public DuplicateRequestSearchForm(TransactionLogImplementation transactionLogImplementation,
                                      ConfigurableFilterDataProvider<TransactionLog, Void, DuplicateRequestFilter> dp) {
        this.mzGrid = new MZGrid();
        this.transactionLogImplementation = transactionLogImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields() {
        // Samreen Koondhar: Initializing rrn placeholder first 01-01-2026
        this.rrn.setPlaceholder(getTranslation("TransactionLog.rrn"));
        this.serviceName.setPlaceholder(getTranslation("DuplicateRequest.ServiceName"));
        this.transactionType.setPlaceholder(getTranslation("DuplicateRequest.TransactionType"));
        this.raastMsgId.setPlaceholder(getTranslation("DuplicateRequest.RaastMsgId"));
        this.txnRefNum.setPlaceholder(getTranslation("DuplicateRequest.TxnRefNum"));

        // Samreen Koondhar: Arranged fields in array starting with rrn 01-01-2026
        TextField[] fields = {rrn, serviceName, transactionType, raastMsgId, txnRefNum};
        for (TextField field : fields) {
            field.setValueChangeMode(ValueChangeMode.EAGER);
            field.addValueChangeListener(event -> cancel.setEnabled(true));
        }
    }

    private void initiateBinder() {
        // Samreen Koondhar: Binding rrn field first 01-01-2026
        this.duplicateRequestFilter.binder.forField(rrn).bind(DuplicateRequestFilter::getRrn, DuplicateRequestFilter::setRrn);
        this.duplicateRequestFilter.binder.forField(serviceName).bind(DuplicateRequestFilter::getServiceName, DuplicateRequestFilter::setServiceName);
        this.duplicateRequestFilter.binder.forField(transactionType).bind(DuplicateRequestFilter::getTransactionType, DuplicateRequestFilter::setTransactionType);
        this.duplicateRequestFilter.binder.forField(raastMsgId).bind(DuplicateRequestFilter::getRaastMsgId, DuplicateRequestFilter::setRaastMsgId);
        this.duplicateRequestFilter.binder.forField(txnRefNum).bind(DuplicateRequestFilter::getTxnRefNum, DuplicateRequestFilter::setTxnRefNum);
    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS, LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 3, ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 5, ResponsiveStep.LabelsPosition.TOP));

        // Samreen Koondhar: Added rrn as the first field in form layout 01-01-2026
        this.add(rrn, serviceName, transactionType, raastMsgId, txnRefNum);
        this.addClassName("custom-form");

        save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        cancel.setEnabled(false);
        save.setDisableOnClick(true);

        save.addClickListener(e -> {
            try {
                if (this.duplicateRequestFilter.binder.writeBeanIfValid(this.duplicateRequestFilter)) {
                    Logger.info("Duplicate Request Search started via filter: " + duplicateRequestFilter.toString() + "\n");

                    if (this.dp != null) {
                        this.dp.setFilter(this.duplicateRequestFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                    }
                    secLog(UserAction.SEARCH, duplicateRequestFilter);

                    if (this.mzGrid != null && this.mzGrid.getMZGridWithHeader() != null && !this.mzGrid.getNoRecordsBox().isVisible()) {
                        this.mzGrid.getMZGridWithHeader().setVisible(true);
                    }
                } else {
                    this.duplicateRequestFilter.binder.validate();
                }
            } catch (Exception ex) {
                this.Logger.error("Search Error: \n" + ExceptionUtils.getStackTrace(ex));
            } finally {
                save.setEnabled(true);
                cancel.setEnabled(true);
            }
        });

        cancel.addClickListener(e -> {
            this.duplicateRequestFilter.binder.readBean(null);
            if (this.dp != null) {
                this.dp.setFilter(null);
                this.mzGrid.getGrid().getDataProvider().refreshAll();
            }
            if (this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
            }
        });

        HorizontalLayout actions = new HorizontalLayout(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions, 5);
    }

    private ConfigurableFilterDataProvider<TransactionLog, Void, DuplicateRequestFilter> getGridDataProvider() {
        DataProvider<TransactionLog, DuplicateRequestFilter> dataProvider = DataProvider.fromFilteringCallbacks(
                query -> {
                    Optional<DuplicateRequestFilter> filter = query.getFilter();
                    // Samreen Koondhar: Updated parameters to match implementation 01-01-2026
                    List<TransactionLog> list = this.transactionLogImplementation.findDuplicateRequests(
                            query.getOffset(),
                            query.getLimit(),
                            query.getSortOrders().stream().map(so -> new GridSortFields(so.getSorted(), so.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                            filter.map(DuplicateRequestFilter::getServiceName).orElse(null),
                            filter.map(DuplicateRequestFilter::getTransactionType).orElse(null),
                            filter.map(DuplicateRequestFilter::getRaastMsgId).orElse(null),
                            filter.map(DuplicateRequestFilter::getTxnRefNum).orElse(null),
                            filter.map(DuplicateRequestFilter::getRrn).orElse(null)
                    );
                    this.mzGrid.updateGrid(list);
                    return list.stream();
                },
                query -> {
                    Optional<DuplicateRequestFilter> filter = query.getFilter();
                    // Samreen Koondhar: Updated parameters to match implementation 01-01-2026
                    return this.transactionLogImplementation.countDuplicateRequests(
                            filter.map(DuplicateRequestFilter::getServiceName).orElse(null),
                            filter.map(DuplicateRequestFilter::getTransactionType).orElse(null),
                            filter.map(DuplicateRequestFilter::getRaastMsgId).orElse(null),
                            filter.map(DuplicateRequestFilter::getTxnRefNum).orElse(null),
                            filter.map(DuplicateRequestFilter::getRrn).orElse(null)
                    );
                });

        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.duplicateRequestFilter);
        return this.dp;
    }

    public void setMzGrid(MZGrid mzGrid) { this.mzGrid = mzGrid; }

    public DuplicateRequestFilter getCurrentFilter() { return this.duplicateRequestFilter; }

    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}