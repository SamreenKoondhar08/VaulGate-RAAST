package com.gmail.moeez.spring.ui.views.EmailsConfig;

import com.gmail.moeez.spring.Backend.Models.Emails.EmailsConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Emails.EmailsConfigImplementaion;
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
 * Created by Hritik on 13/06/2023.
 */
public class EmailsConfigSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(EmailsConfigSearchForm.class);

    private EmailsConfigFilter emailsConfigFilter = new EmailsConfigFilter();
    private ConfigurableFilterDataProvider<EmailsConfig, Void, EmailsConfigFilter> dp;

    private MZGrid mzGrid;
    private Integer pageSize = 10;

    private EmailsConfigImplementaion emailsConfigImplementaion;

    //Form Elements
    //private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>(); // Added by Affan on 18-September-23
    private TextField englishSubject = new TextField();
    private TextField frenchSubject = new TextField();
    private TextField destinationEnglishSubject = new TextField();
    private TextField destinationFrenchSubject = new TextField();
    private TextField category = new TextField();

    private Button search;
    private Button cancel;

    public EmailsConfigSearchForm(ConfigurableFilterDataProvider<EmailsConfig, Void, EmailsConfigFilter> dp,
                                  EmailsConfigImplementaion emailsConfigImplementaion) {
        this.mzGrid = new MZGrid();
        this.dp = dp;
        this.emailsConfigImplementaion = emailsConfigImplementaion;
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

        englishSubject.setPlaceholder(getTranslation("EmailsConfig.EnglishSubject"));
        englishSubject.setValueChangeMode(ValueChangeMode.EAGER);

        englishSubject.addValueChangeListener(event -> {
            this.emailsConfigFilter.setEnglishSubjectFilter(event.getValue());
            cancel.setEnabled(true);
        });

        frenchSubject.setPlaceholder(getTranslation("EmailsConfig.FrenchSubject"));
        frenchSubject.setValueChangeMode(ValueChangeMode.EAGER);

        frenchSubject.addValueChangeListener(event -> {
            this.emailsConfigFilter.setFrenchSubjectFilter(event.getValue());
            cancel.setEnabled(true);
        });

        destinationEnglishSubject.setPlaceholder(getTranslation("EmailsConfig.DestEnglishSubject"));
        destinationEnglishSubject.setValueChangeMode(ValueChangeMode.EAGER);

        destinationEnglishSubject.addValueChangeListener(event -> {
            this.emailsConfigFilter.setDestinationEnglishFilter(event.getValue());
            cancel.setEnabled(true);
        });

        destinationFrenchSubject.setPlaceholder(getTranslation("EmailsConfig.DestFrenchSubject"));
        destinationFrenchSubject.setValueChangeMode(ValueChangeMode.EAGER);

        destinationFrenchSubject.addValueChangeListener(event -> {
            this.emailsConfigFilter.setDestinationFrenchFilter(event.getValue());
            cancel.setEnabled(true);
        });

        category.setPlaceholder(getTranslation("EmailsConfig.Category"));
        category.setValueChangeMode(ValueChangeMode.EAGER);

        category.addValueChangeListener(event -> {
            this.emailsConfigFilter.setCategoryFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
//        this.emailsConfigFilter.getBinder().forField(customerTypeEnumComboBox)
//                .bind(EmailsConfigFilter::getCustomerTypeEnumFilter, EmailsConfigFilter::setCustomerTypeEnumFilter);

        this.emailsConfigFilter.getBinder().forField(englishSubject)
                .bind(EmailsConfigFilter::getEnglishSubjectFilter, EmailsConfigFilter::setEnglishSubjectFilter);

        this.emailsConfigFilter.getBinder().forField(frenchSubject)
                .bind(EmailsConfigFilter::getFrenchSubjectFilter, EmailsConfigFilter::setFrenchSubjectFilter);

        this.emailsConfigFilter.getBinder().forField(destinationEnglishSubject)
                .bind(EmailsConfigFilter::getDestinationEnglishFilter, EmailsConfigFilter::setDestinationEnglishFilter);

        this.emailsConfigFilter.getBinder().forField(destinationFrenchSubject)
                .bind(EmailsConfigFilter::getDestinationFrenchFilter, EmailsConfigFilter::setDestinationFrenchFilter);

        this.emailsConfigFilter.getBinder().forField(category)
                .bind(EmailsConfigFilter::getCategoryFilter, EmailsConfigFilter::setCategoryFilter);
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

        this.add(englishSubject,1);
        this.add(frenchSubject,1);
        this.add(destinationEnglishSubject,1);
        this.add(destinationFrenchSubject,1);
        //this.add(customerTypeEnumComboBox, 1);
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
                if(englishSubject.isEmpty() && frenchSubject.isEmpty() &&
                        destinationEnglishSubject.isEmpty() && destinationFrenchSubject.isEmpty() &&
                        category.isEmpty())
                {
                    Logger.info("The EmailsConfigSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The EmailsConfigSearchForm page started and search via  English Subject: "  +textGenerator(englishSubject.getValue())+ " French Subject: "+textGenerator(frenchSubject.getValue())+ " Destination English Subject: "+textGenerator(destinationEnglishSubject.getValue())+ " Destination French Subject: "+textGenerator(destinationFrenchSubject.getValue()) + " Category: " + textGenerator(category.getValue())+ "\n");
                }
///////
                if(this.emailsConfigFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.emailsConfigFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,emailsConfigFilter);

                } else {
                    BinderValidationStatus<EmailsConfigFilter> validate = this.emailsConfigFilter.binder.validate();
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
            this.emailsConfigFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<EmailsConfig, Void, EmailsConfigFilter> getGridDataProvider() {
        DataProvider<EmailsConfig, EmailsConfigFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<EmailsConfigFilter> filter = query.getFilter();
                            List<EmailsConfig> emailsConfigs =
                                    this.emailsConfigImplementaion.findAllEmailsConfig(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            //filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                            filter.map(f-> f.getEnglishSubjectFilter()).orElse(null),
                                            filter.map(f-> f.getFrenchSubjectFilter()).orElse(null),
                                            filter.map(f-> f.getDestinationEnglishFilter()).orElse(null),
                                            filter.map(f-> f.getDestinationFrenchFilter()).orElse(null),
                                            filter.map(f-> f.getCategoryFilter()).orElse(null)

                                    );
                            this.mzGrid.updateGrid(emailsConfigs);
                            return emailsConfigs.stream();
                        },

                        query -> {
                            Optional<EmailsConfigFilter> filter = query.getFilter();
                            return this.emailsConfigImplementaion.countAll(
                                    //filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null),
                                    filter.map(f-> f.getEnglishSubjectFilter()).orElse(null),
                                    filter.map(f-> f.getFrenchSubjectFilter()).orElse(null),
                                    filter.map(f-> f.getDestinationEnglishFilter()).orElse(null),
                                    filter.map(f-> f.getDestinationFrenchFilter()).orElse(null),
                                    filter.map(f-> f.getCategoryFilter()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.emailsConfigFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<EmailsConfig, Void, EmailsConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<EmailsConfig, Void, EmailsConfigFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }




}
