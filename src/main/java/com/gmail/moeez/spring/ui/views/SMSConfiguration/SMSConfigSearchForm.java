package com.gmail.moeez.spring.ui.views.SMSConfiguration;

import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.NotificationsConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsConfigImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.Logs.SmsLogs.SmslogsFilter;
import com.gmail.moeez.spring.ui.views.NotificationsConfig.NotificationsConfigFilter;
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
public class SMSConfigSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(SMSConfigSearchForm.class);

    private SMSConfigFilter smsConfigFilter = new SMSConfigFilter();
    private ConfigurableFilterDataProvider<SMSConfig, Void, SMSConfigFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private SmsConfigImplementation smsConfigImplementation;


    //Form Elements
    private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>();
    private TextField englishMessage = new TextField();
    private TextField frenchMessage = new TextField();
    private TextField destinationEnglishMessage = new TextField();
    private TextField destinationFrenchMessage = new TextField();
    private TextField category = new TextField();

    private Button search;
    private Button cancel;


    public SMSConfigSearchForm(SmsConfigImplementation smsConfigImplementation, ConfigurableFilterDataProvider<SMSConfig, Void, SMSConfigFilter> dp) {
        this.mzGrid = new MZGrid();
        this.smsConfigImplementation = smsConfigImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("SmsConfig.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.smsConfigFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });


        englishMessage.setPlaceholder(getTranslation("SmsConfig.EnglishMessage"));
        englishMessage.setValueChangeMode(ValueChangeMode.EAGER);

        englishMessage.addValueChangeListener(event -> {
            this.smsConfigFilter.setEnglishMessageFilter(event.getValue());
            cancel.setEnabled(true);
        });


        frenchMessage.setPlaceholder(getTranslation("SmsConfig.FrenchMessage"));
        frenchMessage.setValueChangeMode(ValueChangeMode.EAGER);

        frenchMessage.addValueChangeListener(event -> {
            this.smsConfigFilter.setFrenchMessageFilter(event.getValue());
            cancel.setEnabled(true);
        });


        destinationEnglishMessage.setPlaceholder(getTranslation("SmsConfig.DestinationEnglishMessage"));
        destinationEnglishMessage.setValueChangeMode(ValueChangeMode.EAGER);

        destinationEnglishMessage.addValueChangeListener(event -> {
            this.smsConfigFilter.setDestinationEnglishMessageFilter(event.getValue());
            cancel.setEnabled(true);
        });


        destinationFrenchMessage.setPlaceholder(getTranslation("SmsConfig.DestinationFrenchMessage"));
        destinationFrenchMessage.setValueChangeMode(ValueChangeMode.EAGER);

        destinationFrenchMessage.addValueChangeListener(event -> {
            this.smsConfigFilter.setDestinationFrenchMessageFilter(event.getValue());
            cancel.setEnabled(true);
        });

        category.setPlaceholder(getTranslation("SmsConfig.Category"));
        category.setValueChangeMode(ValueChangeMode.EAGER);

        category.addValueChangeListener(event -> {
            this.smsConfigFilter.setCategoryFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
        this.smsConfigFilter.getBinder().forField(customerTypeEnumComboBox)
                .bind(SMSConfigFilter::getCustomerTypeEnumFilter, SMSConfigFilter::setCustomerTypeEnumFilter);

        this.smsConfigFilter.getBinder().forField(englishMessage)
                .bind(SMSConfigFilter::getEnglishMessageFilter, SMSConfigFilter::setEnglishMessageFilter);

        this.smsConfigFilter.getBinder().forField(frenchMessage)
                .bind(SMSConfigFilter::getFrenchMessageFilter, SMSConfigFilter::setFrenchMessageFilter);

        this.smsConfigFilter.getBinder().forField(destinationEnglishMessage)
                .bind(SMSConfigFilter::getDestinationEnglishMessageFilter, SMSConfigFilter::setDestinationEnglishMessageFilter);

        this.smsConfigFilter.getBinder().forField(destinationFrenchMessage)
                .bind(SMSConfigFilter::getDestinationFrenchMessageFilter, SMSConfigFilter::setDestinationFrenchMessageFilter);

        this.smsConfigFilter.getBinder().forField(category)
                .bind(SMSConfigFilter::getCategoryFilter, SMSConfigFilter::setCategoryFilter);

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

        this.add(englishMessage, 1);
        this.add(frenchMessage, 1);
        this.add(destinationEnglishMessage, 1);
        this.add(destinationFrenchMessage, 1);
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
                if(englishMessage.isEmpty() && frenchMessage.isEmpty() &&
                        destinationEnglishMessage.isEmpty() && destinationFrenchMessage.isEmpty() &&
                        customerTypeEnumComboBox.isEmpty() && category.isEmpty())
                {
                    Logger.info("The SMSConfigSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The SMSConfigSearchForm page started and search via  English Message: "  +textGenerator(englishMessage.getValue())+ " French Message: "+textGenerator(frenchMessage.getValue())+ " Destination English Message: "+textGenerator(destinationEnglishMessage.getValue())+ " Destination French Message: "+textGenerator(destinationFrenchMessage.getValue())+
                            " Customer Type: " + customerTypeEnumComboBox.getValue()+ " Category: " + textGenerator(category.getValue()) + "\n");


                }
///////

                if(this.smsConfigFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.smsConfigFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,smsConfigFilter);
                } else {
                    BinderValidationStatus<SMSConfigFilter> validate = this.smsConfigFilter.binder.validate();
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

            this.smsConfigFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<SMSConfig, Void, SMSConfigFilter> getGridDataProvider() {
        DataProvider<SMSConfig, SMSConfigFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<SMSConfigFilter> filter = query.getFilter();
                            List<SMSConfig> smsConfigList =
                                    this.smsConfigImplementation.findAllSmsConfig(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                            filter.map(f-> f.getEnglishMessageFilter()).orElse(null),
                                            filter.map(f-> f.getFrenchMessageFilter()).orElse(null),
                                            filter.map(f-> f.getDestinationEnglishMessageFilter()).orElse(null),
                                            filter.map(f-> f.getDestinationFrenchMessageFilter()).orElse(null),
                                            filter.map(f-> f.getCategoryFilter()).orElse(null)
                                    );
                            this.mzGrid.updateGrid(smsConfigList);
                            return smsConfigList.stream();
                        },

                        query -> {
                            Optional<SMSConfigFilter> filter = query.getFilter();
                            return this.smsConfigImplementation.countAll(
                                    filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                    filter.map(f-> f.getEnglishMessageFilter()).orElse(null),
                                    filter.map(f-> f.getFrenchMessageFilter()).orElse(null),
                                    filter.map(f-> f.getDestinationEnglishMessageFilter()).orElse(null),
                                    filter.map(f-> f.getDestinationFrenchMessageFilter()).orElse(null),
                                    filter.map(f-> f.getCategoryFilter()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.smsConfigFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<SMSConfig, Void,SMSConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<SMSConfig, Void, SMSConfigFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }

}
