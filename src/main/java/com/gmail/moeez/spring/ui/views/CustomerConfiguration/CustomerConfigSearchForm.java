package com.gmail.moeez.spring.ui.views.CustomerConfiguration;

import com.gmail.moeez.spring.Backend.Models.Customer.CustomerConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Customer.CustomerConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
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
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by Dawood on 4/2/2020.
 */
public class CustomerConfigSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(CustomerConfigSearchForm.class);

    private CustomerConfigFilter customerConfigFilter = new CustomerConfigFilter();
    private ConfigurableFilterDataProvider<CustomerConfig, Void, CustomerConfigFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private CustomerConfigImplementation customerConfigImplementation;


    //Form Elements
    private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>();
    private TextField MobileNumber = new TextField();
    private TextField category = new TextField();

    private Button search;
    private Button cancel;


    public CustomerConfigSearchForm(CustomerConfigImplementation customerConfigImplementation, ConfigurableFilterDataProvider<CustomerConfig, Void, CustomerConfigFilter> dp) {
        this.mzGrid = new MZGrid();
        this.customerConfigImplementation = customerConfigImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        List<EnumCaptions.CustomerTypeEnum> filteredValues = EnumCaptions.CustomerTypeEnum.listOfValues()
                .stream()
                .filter(enumValue -> !enumValue.getKey().equals("*"))
                .collect(Collectors.toList());

        customerTypeEnumComboBox.setItems(filteredValues);
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("CustomerConfig.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.customerConfigFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });


        MobileNumber.setPlaceholder(getTranslation("CustomerConfig.MobileNumber"));
        MobileNumber.setValueChangeMode(ValueChangeMode.EAGER);

        MobileNumber.addValueChangeListener(event -> {
            this.customerConfigFilter.setMobileNumberFilter(event.getValue());
            cancel.setEnabled(true);
        });

        category.setPlaceholder(getTranslation("CustomerConfig.Category"));
        category.setValueChangeMode(ValueChangeMode.EAGER);

        category.addValueChangeListener(event -> {
            this.customerConfigFilter.setCategoryFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
        this.customerConfigFilter.getBinder().forField(customerTypeEnumComboBox)
                .bind(CustomerConfigFilter::getCustomerTypeEnumFilter, CustomerConfigFilter::setCustomerTypeEnumFilter);

        this.customerConfigFilter.getBinder().forField(MobileNumber)
                .bind(CustomerConfigFilter::getMobileNumberFilter, CustomerConfigFilter::setMobileNumberFilter);

        this.customerConfigFilter.getBinder().forField(category)
                .bind(CustomerConfigFilter::getCategoryFilter, CustomerConfigFilter::setCategoryFilter);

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

        this.add(customerTypeEnumComboBox, 1);
        this.add(category,1);
        this.add(MobileNumber, 1);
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
                ///////                  Added by Hiba 11 Nov 2022 for logs
                if(MobileNumber.isEmpty() &&
                        customerTypeEnumComboBox.isEmpty() && category.isEmpty())
                {
                    Logger.info("The CustomerConfigSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The CustomerConfigSearchForm page started and search via  Mobile Number: "  +textGenerator(MobileNumber.getValue())+ " Customer ID: "+textGenerator(" Customer Type: " + customerTypeEnumComboBox.getValue()+ " Category: " + textGenerator(category.getValue()) + "\n"));


                }
///////

                if(this.customerConfigFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.customerConfigFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,customerConfigFilter);
                } else {
                    BinderValidationStatus<CustomerConfigFilter> validate = this.customerConfigFilter.binder.validate();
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
            ///////        Added by Hiba 11 Nov 2022 for logs
            Logger.info("The reset button is pressed \n");
            //////

            this.customerConfigFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<CustomerConfig, Void, CustomerConfigFilter> getGridDataProvider() {
        DataProvider<CustomerConfig, CustomerConfigFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<CustomerConfigFilter> filter = query.getFilter();
                            List<CustomerConfig> customerConfigList =
                                    this.customerConfigImplementation.findAllCustomerConfig(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                            filter.map(f-> f.getMobileNumberFilter()).orElse(null),
                                            filter.map(f-> f.getCategoryFilter()).orElse(null)
                                    );
                            this.mzGrid.updateGrid(customerConfigList);
                            return customerConfigList.stream();
                        },

                        query -> {
                            Optional<CustomerConfigFilter> filter = query.getFilter();
                            return this.customerConfigImplementation.countAll(
                                    filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                    filter.map(f-> f.getMobileNumberFilter()).orElse(null),
                                    filter.map(f-> f.getCategoryFilter()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.customerConfigFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<CustomerConfig, Void, CustomerConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<CustomerConfig, Void, CustomerConfigFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }


}
