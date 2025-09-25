package com.gmail.moeez.spring.ui.views.Settings;

import com.gmail.moeez.spring.Backend.Models.Emails.EmailsConfig;
import com.gmail.moeez.spring.Backend.Models.SettingModels.EmailsSetting;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SettingRepos.EmailsSettingImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.EmailsConfig.EmailsConfigFilter;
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

public class EmailsSettingSearchForm extends FormLayout {

    private MyLogger Logger = MyLogger.getLogger(EmailsSettingSearchForm.class);

    private EmailsSettingFilter emailsSettingFilter = new EmailsSettingFilter();
    private ConfigurableFilterDataProvider<EmailsSetting, Void, EmailsSettingFilter> dp;

    private MZGrid mzGrid;
    private Integer pageSize = 10;

    private EmailsSettingImplementation emailsSettingImplementaion;

    //Form Elements
    //private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>(); // Added by Affan on 18-September-23

    ComboBox<EnumCaptions.CustomerTypeEnum>  customerType = new ComboBox();

    private Button search;
    private Button cancel;

    public EmailsSettingSearchForm(ConfigurableFilterDataProvider<EmailsSetting, Void, EmailsSettingFilter> dp,
                                   EmailsSettingImplementation emailsSettingImplementaion) {
        this.mzGrid = new MZGrid();
        this.dp = dp;
        this.emailsSettingImplementaion = emailsSettingImplementaion;
        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields()
    {
//        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
//        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
//        customerTypeEnumComboBox.setClearButtonVisible(true);
//        customerTypeEnumComboBox.setPlaceholder(getTranslation("EmailsConfig.CustomerType"));
//        customerTypeEnumComboBox.addValueChangeListener(event -> {
//            this.emailsConfigFilter.setCustomerTypeEnumFilter(event.getValue());
//            cancel.setEnabled(true);
//        });

        customerType.setPlaceholder("Select Customer Type");
        customerType.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerType.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerType.addValueChangeListener( event -> {
            this.emailsSettingFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
//        this.emailsConfigFilter.getBinder().forField(customerTypeEnumComboBox)
//                .bind(EmailsConfigFilter::getCustomerTypeEnumFilter, EmailsConfigFilter::setCustomerTypeEnumFilter);

        this.emailsSettingFilter.getBinder().forField(customerType)
                .bind(EmailsSettingFilter::getCustomerTypeEnumFilter, EmailsSettingFilter::setCustomerTypeEnumFilter);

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

        this.add(customerType, 1);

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
                if (customerType.isEmpty()) {
                    Logger.info("The EmailsConfigSearchForm page started and search via wild search \n");
                } else {
                    Logger.info("The EmailsConfigSearchForm page started and search via  Customer Type: " + customerType.getValue().getName());
///////
                }

                    if (this.emailsSettingFilter.binder.isValid()) {
                        if (this.dp != null) {
                            this.dp.setFilter(this.emailsSettingFilter);
                            this.mzGrid.getGrid().getDataProvider().refreshAll();
                        } else {
                            this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                            this.mzGrid.getGrid().addSortListener(event -> {
                                this.dp.refreshAll();
                            });
                        }
                        secLog(UserAction.SEARCH, emailsSettingFilter);

                    } else {
                        BinderValidationStatus<EmailsSettingFilter> validate = this.emailsSettingFilter.binder.validate();
                        String errorText = validate.getFieldValidationStatuses()
                                .stream().filter(BindingValidationStatus::isError)
                                .map(BindingValidationStatus::getMessage)
                                .map(Optional::get).distinct()
                                .collect(Collectors.joining(", "));
                    }


                    Thread.sleep(3000);

                } catch(Exception ex){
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
            this.emailsSettingFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<EmailsSetting, Void, EmailsSettingFilter> getGridDataProvider() { // umer
        DataProvider<EmailsSetting, EmailsSettingFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<EmailsSettingFilter> filter = query.getFilter();
                            List<EmailsSetting> emailsConfigs =
                                    this.emailsSettingImplementaion.findAllEmailsSettings(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f-> f.getCustomerTypeEnumFilter().getDesc()).orElse(null)
                                    );
                            this.mzGrid.updateGrid(emailsConfigs);
                            return emailsConfigs.stream();
                        },

                        query -> {
                            Optional<EmailsSettingFilter> filter = query.getFilter();
                            return this.emailsSettingImplementaion.countAll(
                                    filter.map(f-> f.getCustomerTypeEnumFilter().getName()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.emailsSettingFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<EmailsSetting, Void, EmailsSettingFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<EmailsSetting, Void, EmailsSettingFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }



}
