package com.gmail.moeez.spring.ui.views.RequestForCancellation;

import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog.TransactionLogImplementation;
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
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.SortDirection;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//MFahad: Created Search Form for Request for Cancellation
public class RequestForCancellationSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(RequestForCancellationSearchForm.class);

    private ConfigurableFilterDataProvider<TransactionLog, Void, RequestForCancellationFilter> dp;
    private RequestForCancellationFilter requestForCancellationFilter = new RequestForCancellationFilter();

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

    public RequestForCancellationSearchForm(TransactionLogImplementation transactionLogImplementation,
                                            ConfigurableFilterDataProvider<TransactionLog, Void, RequestForCancellationFilter> dp) {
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
        this.requestForCancellationFilter.binder.forField(rrn).bind(RequestForCancellationFilter::getRrn, RequestForCancellationFilter::setRrn);
        this.requestForCancellationFilter.binder.forField(serviceName).bind(RequestForCancellationFilter::getServiceName, RequestForCancellationFilter::setServiceName);
        this.requestForCancellationFilter.binder.forField(transactionType).bind(RequestForCancellationFilter::getTransactionType, RequestForCancellationFilter::setTransactionType);
        this.requestForCancellationFilter.binder.forField(raastMsgId).bind(RequestForCancellationFilter::getRaastMsgId, RequestForCancellationFilter::setRaastMsgId);
        this.requestForCancellationFilter.binder.forField(txnRefNum).bind(RequestForCancellationFilter::getTxnRefNum, RequestForCancellationFilter::setTxnRefNum);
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
                if (this.requestForCancellationFilter.binder.writeBeanIfValid(this.requestForCancellationFilter)) {
                    Logger.info("Requests For Cancellation Search started via filter: " + requestForCancellationFilter.toString() + "\n");

                    if (this.dp != null) {
                        this.dp.setFilter(this.requestForCancellationFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                    }
                    secLog(UserAction.SEARCH, requestForCancellationFilter);

                    if (this.mzGrid != null && this.mzGrid.getMZGridWithHeader() != null && !this.mzGrid.getNoRecordsBox().isVisible()) {
                        this.mzGrid.getMZGridWithHeader().setVisible(true);
                    }
                } else {
                    this.requestForCancellationFilter.binder.validate();
                }
            } catch (Exception ex) {
                this.Logger.error("Search Error: \n" + ExceptionUtils.getStackTrace(ex));
            } finally {
                save.setEnabled(true);
                cancel.setEnabled(true);
            }
        });

        cancel.addClickListener(e -> {
            this.requestForCancellationFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<TransactionLog, Void, RequestForCancellationFilter> getGridDataProvider() {
        DataProvider<TransactionLog, RequestForCancellationFilter> dataProvider = DataProvider.fromFilteringCallbacks(
                query -> {
                    Optional<RequestForCancellationFilter> filter = query.getFilter();
                    // Samreen Koondhar: Updated parameters to match implementation 01-01-2026
                    List<TransactionLog> list = this.transactionLogImplementation.findRequestsForCancellation(
                            query.getOffset(),
                            query.getLimit(),
                            query.getSortOrders().stream().map(so -> new GridSortFields(so.getSorted(), so.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                            filter.map(RequestForCancellationFilter::getServiceName).orElse(null),
                            filter.map(RequestForCancellationFilter::getTransactionType).orElse(null),
                            filter.map(RequestForCancellationFilter::getRaastMsgId).orElse(null),
                            filter.map(RequestForCancellationFilter::getTxnRefNum).orElse(null),
                            filter.map(RequestForCancellationFilter::getRrn).orElse(null)
                    );
                    this.mzGrid.updateGrid(list);
                    return list.stream();
                },
                query -> {
                    Optional<RequestForCancellationFilter> filter = query.getFilter();
                    // Samreen Koondhar: Updated parameters to match implementation 01-01-2026
                    return this.transactionLogImplementation.countRequestsForCancellation(
                            filter.map(RequestForCancellationFilter::getServiceName).orElse(null),
                            filter.map(RequestForCancellationFilter::getTransactionType).orElse(null),
                            filter.map(RequestForCancellationFilter::getRaastMsgId).orElse(null),
                            filter.map(RequestForCancellationFilter::getTxnRefNum).orElse(null),
                            filter.map(RequestForCancellationFilter::getRrn).orElse(null)
                    );
                });

        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.requestForCancellationFilter);
        return this.dp;
    }

    public void setMzGrid(MZGrid mzGrid) { this.mzGrid = mzGrid; }

    public RequestForCancellationFilter getCurrentFilter() { return this.requestForCancellationFilter; }

    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}