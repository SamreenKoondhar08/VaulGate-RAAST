package com.gmail.moeez.spring.ui.views.CustomerNotificationsConfig;

import com.gmail.moeez.spring.Backend.Models.ForexRates.ForexRates;
import com.gmail.moeez.spring.Backend.Models.Notifications.CustomerNotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.CustomerNotificationsConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsConfigImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.SMSConfiguration.SMSConfigFilter;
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
public class CustomerNotificationsConfigSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(CustomerNotificationsConfigSearchForm.class);

    private CustomerNotificationsConfigFilter customerNotificationsConfigFilter = new CustomerNotificationsConfigFilter();
    private ConfigurableFilterDataProvider<CustomerNotificationsConfig, Void, CustomerNotificationsConfigFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private CustomerNotificationsConfigImplementation customerNotificationsConfigImplementation;


    //Form Elements
    private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>();
    private TextField englishTitle = new TextField();
    private TextField frenchTitle = new TextField();
    private TextField destinationEnglishTitle = new TextField();
    private TextField destinationFrenchTitle = new TextField();
    private TextField category = new TextField();

    private Button search;
    private Button cancel;


    public CustomerNotificationsConfigSearchForm(CustomerNotificationsConfigImplementation customerNotificationsConfigImplementation,
                                                 ConfigurableFilterDataProvider<CustomerNotificationsConfig,Void,CustomerNotificationsConfigFilter> dp) {
        this.mzGrid = new MZGrid();
        this.customerNotificationsConfigImplementation = customerNotificationsConfigImplementation;
        this.dp = dp;
        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("CustomerNotificationsConfig.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.customerNotificationsConfigFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });

        englishTitle.setPlaceholder(getTranslation("CustomerNotificationsConfig.EnglishTitle"));
        englishTitle.setValueChangeMode(ValueChangeMode.EAGER);

        englishTitle.addValueChangeListener(event -> {
            this.customerNotificationsConfigFilter.setEnglishTitleFilter(event.getValue());
            cancel.setEnabled(true);
        });

        frenchTitle.setPlaceholder(getTranslation("CustomerNotificationsConfig.FrenchTitle"));
        frenchTitle.setValueChangeMode(ValueChangeMode.EAGER);

        frenchTitle.addValueChangeListener(event -> {
            this.customerNotificationsConfigFilter.setFrenchTitleFilter(event.getValue());
            cancel.setEnabled(true);
        });

        destinationEnglishTitle.setPlaceholder(getTranslation("CustomerNotificationsConfig.DestEnglishTitle"));
        destinationEnglishTitle.setValueChangeMode(ValueChangeMode.EAGER);

        destinationEnglishTitle.addValueChangeListener(event -> {
            this.customerNotificationsConfigFilter.setDestinationEnglishFilter(event.getValue());
            cancel.setEnabled(true);
        });

        destinationFrenchTitle.setPlaceholder(getTranslation("CustomerNotificationsConfig.DestFrenchTitle"));
        destinationFrenchTitle.setValueChangeMode(ValueChangeMode.EAGER);

        destinationFrenchTitle.addValueChangeListener(event -> {
            this.customerNotificationsConfigFilter.setDestinationFrenchFilter(event.getValue());
            cancel.setEnabled(true);
        });

        category.setPlaceholder(getTranslation("CustomerNotificationsConfig.Category"));
        category.setValueChangeMode(ValueChangeMode.EAGER);

        category.addValueChangeListener(event -> {
            this.customerNotificationsConfigFilter.setCategoryFilter(event.getValue());
            cancel.setEnabled(true);
        });

    }

    private void initiateBinder() {
        this.customerNotificationsConfigFilter.getBinder().forField(customerTypeEnumComboBox)
                .bind(CustomerNotificationsConfigFilter::getCustomerTypeEnumFilter, CustomerNotificationsConfigFilter::setCustomerTypeEnumFilter);

        this.customerNotificationsConfigFilter.getBinder().forField(englishTitle)
                .bind(CustomerNotificationsConfigFilter::getEnglishTitleFilter, CustomerNotificationsConfigFilter::setEnglishTitleFilter);

        this.customerNotificationsConfigFilter.getBinder().forField(frenchTitle)
                .bind(CustomerNotificationsConfigFilter::getFrenchTitleFilter, CustomerNotificationsConfigFilter::setFrenchTitleFilter);

        this.customerNotificationsConfigFilter.getBinder().forField(destinationEnglishTitle)
                .bind(CustomerNotificationsConfigFilter::getDestinationEnglishFilter, CustomerNotificationsConfigFilter::setDestinationEnglishFilter);

        this.customerNotificationsConfigFilter.getBinder().forField(destinationFrenchTitle)
                .bind(CustomerNotificationsConfigFilter::getDestinationFrenchFilter, CustomerNotificationsConfigFilter::setDestinationFrenchFilter);

        this.customerNotificationsConfigFilter.getBinder().forField(category)
                .bind(CustomerNotificationsConfigFilter::getCategoryFilter, CustomerNotificationsConfigFilter::setCategoryFilter);

    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("600px", 4,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("1024px", 4,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP));

        this.add(englishTitle,1);
        this.add(frenchTitle,1);
        this.add(destinationEnglishTitle,1);
        this.add(destinationFrenchTitle,1);
        this.add(customerTypeEnumComboBox, 1);
        this.add(category,1);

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
                if(englishTitle.isEmpty() && frenchTitle.isEmpty() &&
                        destinationEnglishTitle.isEmpty() && destinationFrenchTitle.isEmpty() &&
                        customerTypeEnumComboBox.isEmpty() && category.isEmpty())
                {
                    Logger.info("The NotificationsConfigSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The NotificationsConfigSearchForm page started and search via  English Title: "  +textGenerator(englishTitle.getValue())+ " French Title: "+textGenerator(frenchTitle.getValue())+ " Destination English Title: "+textGenerator(destinationEnglishTitle.getValue())+ " Destination French Title: "+textGenerator(destinationFrenchTitle.getValue())+
                            " Customer Type: " + customerTypeEnumComboBox.getValue()+ " Category: " + textGenerator(category.getValue())+ "\n");


                }
///////
                if(this.customerNotificationsConfigFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.customerNotificationsConfigFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,customerNotificationsConfigFilter);

                } else {
                    BinderValidationStatus<CustomerNotificationsConfigFilter> validate = this.customerNotificationsConfigFilter.binder.validate();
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
            this.customerNotificationsConfigFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<CustomerNotificationsConfig, Void,CustomerNotificationsConfigFilter> getGridDataProvider() {
        DataProvider<CustomerNotificationsConfig, CustomerNotificationsConfigFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<CustomerNotificationsConfigFilter> filter = query.getFilter();
                            List<CustomerNotificationsConfig> customerNotificationsConfigs =
                                    this.customerNotificationsConfigImplementation.findAllCustomerNotificationsConfig(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                            filter.map(f-> f.getEnglishTitleFilter()).orElse(null),
                                            filter.map(f-> f.getFrenchTitleFilter()).orElse(null),
                                            filter.map(f-> f.getDestinationEnglishFilter()).orElse(null),
                                            filter.map(f-> f.getDestinationFrenchFilter()).orElse(null),
                                            filter.map(f-> f.getCategoryFilter()).orElse(null)

                                    );
                            this.mzGrid.updateGrid(customerNotificationsConfigs);
                            return customerNotificationsConfigs.stream();
                        },

                        query -> {
                            Optional<CustomerNotificationsConfigFilter> filter = query.getFilter();
                            return this.customerNotificationsConfigImplementation.countAll(
                                    filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                    filter.map(f-> f.getEnglishTitleFilter()).orElse(null),
                                    filter.map(f-> f.getFrenchTitleFilter()).orElse(null),
                                    filter.map(f-> f.getDestinationEnglishFilter()).orElse(null),
                                    filter.map(f-> f.getDestinationFrenchFilter()).orElse(null),
                                    filter.map(f-> f.getCategoryFilter()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.customerNotificationsConfigFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<CustomerNotificationsConfig, Void,CustomerNotificationsConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<CustomerNotificationsConfig, Void, CustomerNotificationsConfigFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }


}

