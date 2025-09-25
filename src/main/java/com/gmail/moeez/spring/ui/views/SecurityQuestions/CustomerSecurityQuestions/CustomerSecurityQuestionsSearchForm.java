package com.gmail.moeez.spring.ui.views.SecurityQuestions.CustomerSecurityQuestions;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.MWCustomerDataProvider;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.CustomerSecurityQuestions;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityQuestions.CustomerSecurityQuestionsImplementation;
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


public class CustomerSecurityQuestionsSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(CustomerSecurityQuestionsSearchForm.class);

    private CustomerSecurityQuestionsFilter customerSecurityQuestionsFilter = new CustomerSecurityQuestionsFilter();
    private ConfigurableFilterDataProvider<CustomerSecurityQuestions, Void, CustomerSecurityQuestionsFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private CustomerSecurityQuestionsImplementation customerSecurityQuestionsImplementation;
    private MWCustomerImplementation mwCustomerImplementation;

    //Form Elements
    private ComboBox<MWCustomer> mwCustomerComboBox = new ComboBox<>();
    private Button search;
    private Button cancel;


    public CustomerSecurityQuestionsSearchForm(CustomerSecurityQuestionsImplementation customerSecurityQuestionsImplementation, MWCustomerImplementation mwCustomerImplementation, ConfigurableFilterDataProvider<CustomerSecurityQuestions, Void, CustomerSecurityQuestionsFilter> dp) {
        this.mzGrid = new MZGrid();
        this.customerSecurityQuestionsImplementation = customerSecurityQuestionsImplementation;
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        mwCustomerComboBox.setDataProvider(getMWCustomers());
        mwCustomerComboBox.setItemLabelGenerator(item ->  item.getUsername() + " : " + item.getMobileNumber());
        mwCustomerComboBox.setClearButtonVisible(true);
        mwCustomerComboBox.setPlaceholder(getTranslation("CustomerSecurityQuestions.mwCustomer"));
        mwCustomerComboBox.addValueChangeListener(event -> {
            this.customerSecurityQuestionsFilter.setMWCustomer(event.getValue());
            cancel.setEnabled(true);

        });
    }

    private void initiateBinder() {
        this.customerSecurityQuestionsFilter.getBinder().forField(mwCustomerComboBox)
                .bind(CustomerSecurityQuestionsFilter::getMWCustomer, CustomerSecurityQuestionsFilter::setMWCustomer);
    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4,
                        ResponsiveStep.LabelsPosition.TOP));

        this.add(mwCustomerComboBox, 2);

        this.addClassName("custom-form");

        search = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        search.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        // Added by hiba for disabling multiple clicks
        cancel.setEnabled(false);
        search.setDisableOnClick(true);
        search.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);
        ////

////
        search.addClickListener(e -> {
            try {
                //////      Added by Hiba 10 Nov 2022 for logs
                if(mwCustomerComboBox.isEmpty())
                {
                    Logger.info("The CustomerSecurityQuestionsSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The CustomerSecurityQuestionsSearchForm page started and search via : Customer: " +mwCustomerComboBox.getValue() + "\n" );

                }
/////
                if(this.customerSecurityQuestionsFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.customerSecurityQuestionsFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,customerSecurityQuestionsFilter);
                } else {
                    BinderValidationStatus<CustomerSecurityQuestionsFilter> validate = this.customerSecurityQuestionsFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
                Thread.sleep(3000);

//
            } catch (Exception ex) {
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            }
            // Added by hiba for disabling multiple clicks
            finally{
                search.setEnabled(true);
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
            this.customerSecurityQuestionsFilter.binder.readBean(null);
            if (this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);

                this.mzGrid.getNoRecordsBox().setVisible(false);
            }
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(search, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions, 4);
    }

    private DataProvider getMWCustomers(){
        return (new MWCustomerDataProvider(this.mwCustomerImplementation)).getDataProvider();
    }


    private ConfigurableFilterDataProvider<CustomerSecurityQuestions, Void, CustomerSecurityQuestionsFilter> getGridDataProvider() {
        DataProvider<CustomerSecurityQuestions, CustomerSecurityQuestionsFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<CustomerSecurityQuestionsFilter> filter = query.getFilter();
                            List<CustomerSecurityQuestions> smsConfigList =
                                    this.customerSecurityQuestionsImplementation.findByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getMWCustomer() != null ? f.getMWCustomer() : null).orElse(null)
                                    );
                            this.mzGrid.updateGrid(smsConfigList);
                            return smsConfigList.stream();
                        },

                        query -> {
                            Optional<CustomerSecurityQuestionsFilter> filter = query.getFilter();
                            return this.customerSecurityQuestionsImplementation.countAll(
                                    filter.map(f -> f.getMWCustomer() != null ? f.getMWCustomer() : null).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.customerSecurityQuestionsFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<CustomerSecurityQuestions, Void,CustomerSecurityQuestionsFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<CustomerSecurityQuestions, Void, CustomerSecurityQuestionsFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}
