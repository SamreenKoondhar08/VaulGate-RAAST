package com.gmail.moeez.spring.ui.views.MWCustomer;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MWCustomerSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(this.getClass());
    private ConfigurableFilterDataProvider<MWCustomerSearchEntity, Void, MWCustomerFilter> dp;
    private MWCustomerFilter cmsCustomerFilter = new MWCustomerFilter();
    private MZGrid mzGrid;
    private MWCustomerImplementation mwCustomerImplementation;

    //Form Elements
//    private TextField customerId = new TextField();
    private TextField firstName = new TextField();
    private TextField lastName = new TextField();
    private TextField cnic = new TextField();
    private TextField mobileNumber = new TextField();
    private ComboBox<EnumCaptions.CMSCustomerStatus> customerStatus = new ComboBox();
    private ComboBox<EnumCaptions.YesNoEnum> isMigrateActive = new ComboBox();
    private ComboBox<EnumCaptions.YesNoEnum> isMigrated = new ComboBox();
    private ComboBox<EnumCaptions.YesNoEnum> firstLogin = new ComboBox();

    private ComboBox<EnumCaptions.YesNoEnum> hasWallet = new ComboBox();
    private ComboBox<EnumCaptions.YesNoEnum> migrateBalanceEnabled = new ComboBox();
    private ComboBox<EnumCaptions.CustomerType> customerType = new ComboBox();


    private Button save;
    private Button cancel;

    public MWCustomerSearchForm(MWCustomerImplementation mwCustomerImplementation) {
        this.mwCustomerImplementation = mwCustomerImplementation;
//        this.mzGrid = new MZGrid();

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
//        customerId.setPlaceholder(getTranslation("MWCustomer.customerId"));
//        customerId.addValueChangeListener(event -> {
//            this.cmsCustomerFilter.setCustomerIdFilter(event.getValue());
//        });

        firstName.setPlaceholder(getTranslation("MWCustomer.Firstname"));
        firstName.setRequiredIndicatorVisible(true);
        firstName.setValueChangeMode(ValueChangeMode.EAGER);
        firstName.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setFirstNameFilter(event.getValue());
            cancel.setEnabled(true);

        });

        lastName.setPlaceholder(getTranslation("MWCustomer.lastname"));
        lastName.setRequiredIndicatorVisible(true);
        lastName.setValueChangeMode(ValueChangeMode.EAGER);
        lastName.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setLastNameFilter(event.getValue());
            cancel.setEnabled(true);

        });

        cnic.setPlaceholder(getTranslation("MWCustomer.cnic"));
        cnic.setRequiredIndicatorVisible(true);
        cnic.setValueChangeMode(ValueChangeMode.EAGER);
        cnic.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setCnicFilter(event.getValue());
            cancel.setEnabled(true);

        });

        mobileNumber.setPlaceholder(getTranslation("MWCustomer.mobileNumber"));
        mobileNumber.setRequiredIndicatorVisible(true);
        mobileNumber.setValueChangeMode(ValueChangeMode.EAGER);
        mobileNumber.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setMobileNumberFilter(event.getValue());
            cancel.setEnabled(true);

        });


        customerStatus.setPlaceholder(getTranslation("MWCustomer.status"));
        customerStatus.setItems(getCustomerStatusList());
        customerStatus.setItemLabelGenerator(cmsCustomerStatus -> getTranslation(cmsCustomerStatus.getName()));
        customerStatus.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setCmsCustomerStatusFilter(event.getValue());
            cancel.setEnabled(true);


        });

        isMigrateActive.setPlaceholder(getTranslation("MWCustomer.isMigrateActive"));
        isMigrateActive.setItems(EnumCaptions.YesNoEnum.listOfValues());
        isMigrateActive.setItemLabelGenerator(yesNoEnum -> getTranslation(yesNoEnum.getName()));
        isMigrateActive.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setIsMigrateActive(event.getValue());
            cancel.setEnabled(true);


        });

        isMigrated.setPlaceholder(getTranslation("MWCustomer.isMigrated"));
        isMigrated.setItems(EnumCaptions.YesNoEnum.listOfValues());
        isMigrated.setItemLabelGenerator(yesNoEnum -> getTranslation(yesNoEnum.getName()));
        isMigrated.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setIsMigrated(event.getValue());
            cancel.setEnabled(true);



        });

        firstLogin.setPlaceholder(getTranslation("MWCustomer.firstLogin"));
        firstLogin.setItems(EnumCaptions.YesNoEnum.listOfValues());
        firstLogin.setItemLabelGenerator(yesNoEnum -> getTranslation(yesNoEnum.getName()));
        firstLogin.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setFirstLogin(event.getValue());
            cancel.setEnabled(true);



        });


        hasWallet.setPlaceholder(getTranslation("MWCustomer.hasWallet"));
        hasWallet.setItems(EnumCaptions.YesNoEnum.listOfValues());
        hasWallet.setItemLabelGenerator(yesNoEnum -> getTranslation(yesNoEnum.getName()));
        hasWallet.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setHasWallet(event.getValue());
            cancel.setEnabled(true);


        });

        migrateBalanceEnabled.setPlaceholder(getTranslation("MWCustomer.migrateBalanceEnabled"));
        migrateBalanceEnabled.setItems(EnumCaptions.YesNoEnum.listOfValues());
        migrateBalanceEnabled.setItemLabelGenerator(yesNoEnum -> getTranslation(yesNoEnum.getName()));
        migrateBalanceEnabled.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setMigrateBalanceEnabled(event.getValue());
            cancel.setEnabled(true);


        });

        customerType.setPlaceholder(getTranslation("MWCustomer.customerType"));
        customerType.setClearButtonVisible(true);
        customerType.setItems(EnumCaptions.CustomerType.listOfValues());
        customerType.setItemLabelGenerator(yesNoEnum -> getTranslation(yesNoEnum.getName()));
        customerType.addValueChangeListener(event -> {
            this.cmsCustomerFilter.setCustomerType(event.getValue());
            setFiltersFromCustomerType(event.getValue());
            cancel.setEnabled(true);


        });

    }

    private void setFiltersFromCustomerType(EnumCaptions.CustomerType customerType){
        if(customerType != null){
            isMigrated.setEnabled(false);
            isMigrateActive.setEnabled(false);
            hasWallet.setEnabled(false);
            migrateBalanceEnabled.setEnabled(false);

            isMigrated.clear();
            isMigrateActive.clear();
            hasWallet.clear();
            migrateBalanceEnabled.clear();

            if(customerType.equals(EnumCaptions.CustomerType.bankClientLoggedIn)){
                this.cmsCustomerFilter.setIsMigrated(EnumCaptions.YesNoEnum.YES);
                this.cmsCustomerFilter.setIsMigrateActive(EnumCaptions.YesNoEnum.NO);
                this.cmsCustomerFilter.setHasWallet(EnumCaptions.YesNoEnum.YES);
                this.cmsCustomerFilter.setMigrateBalanceEnabled(EnumCaptions.YesNoEnum.NO);
            }
            else if(customerType.equals(EnumCaptions.CustomerType.bankClientNotLoggedIn)){
                this.cmsCustomerFilter.setIsMigrated(EnumCaptions.YesNoEnum.YES);
                this.cmsCustomerFilter.setIsMigrateActive(EnumCaptions.YesNoEnum.YES);
                this.cmsCustomerFilter.setHasWallet(EnumCaptions.YesNoEnum.NO);
                this.cmsCustomerFilter.setMigrateBalanceEnabled(EnumCaptions.YesNoEnum.NO);
            }
            else if(customerType.equals(EnumCaptions.CustomerType.nonBankClientLoggedIn)){
                this.cmsCustomerFilter.setIsMigrated(EnumCaptions.YesNoEnum.YES);
                this.cmsCustomerFilter.setIsMigrateActive(EnumCaptions.YesNoEnum.NO);
                this.cmsCustomerFilter.setHasWallet(EnumCaptions.YesNoEnum.YES);
                this.cmsCustomerFilter.setMigrateBalanceEnabled(EnumCaptions.YesNoEnum.YES);
            }
            else if(customerType.equals(EnumCaptions.CustomerType.nonBankClientNotLoggedIn)){
                this.cmsCustomerFilter.setIsMigrated(EnumCaptions.YesNoEnum.YES);
                this.cmsCustomerFilter.setIsMigrateActive(EnumCaptions.YesNoEnum.YES);
                this.cmsCustomerFilter.setHasWallet(EnumCaptions.YesNoEnum.NO);
                this.cmsCustomerFilter.setMigrateBalanceEnabled(EnumCaptions.YesNoEnum.YES);
            }
            else if(customerType.equals(EnumCaptions.CustomerType.signUpCustomer)){
                this.cmsCustomerFilter.setIsMigrated(EnumCaptions.YesNoEnum.NO);
                this.cmsCustomerFilter.setHasWallet(EnumCaptions.YesNoEnum.YES);
//                this.cmsCustomerFilter.setIsMigrateActive(EnumCaptions.YesNoEnum.NO);
//                this.cmsCustomerFilter.setMigrateBalanceEnabled(EnumCaptions.YesNoEnum.NO);
            }
        }else{
            isMigrated.setEnabled(true);
            isMigrateActive.setEnabled(true);
            hasWallet.setEnabled(true);
            migrateBalanceEnabled.setEnabled(true);

            this.customerType.clear();
            this.cmsCustomerFilter.setIsMigrated(null);
            this.cmsCustomerFilter.setIsMigrateActive(null);
            this.cmsCustomerFilter.setHasWallet(null);
            this.cmsCustomerFilter.setMigrateBalanceEnabled(null);
        }
    }

    private List<EnumCaptions.CMSCustomerStatus> getCustomerStatusList() {
        List<EnumCaptions.CMSCustomerStatus> cmsCustomerStatuses = new ArrayList<>(EnumCaptions.CMSCustomerStatus.listOfValues());
        cmsCustomerStatuses.remove(EnumCaptions.CMSCustomerStatus.DEFAULT);
//        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_CUSTOMER_STATUS_ENUMS_BLACKLIST)){
//            cmsCustomerStatuses.remove(EnumCaptions.CMSCustomerStatus.BLACK_LIST);
//            }
        return cmsCustomerStatuses;
    }


    private void initiateBinder() {
//        this.cmsCustomerFilter.binder.forField(customerId)
//                .bind(MWCustomerFilter::getCustomerIdFilter, MWCustomerFilter::setCustomerIdFilter);

        this.cmsCustomerFilter.binder.forField(firstName)
//                .withValidator(new StringLengthValidator(
//                        "Enter appropriate Report ID (min:6, max:6)", 6, 6));
                .bind(MWCustomerFilter::getFirstNameFilter, MWCustomerFilter::setFirstNameFilter);

        this.cmsCustomerFilter.binder.forField(lastName)
                .bind(MWCustomerFilter::getLastNameFilter, MWCustomerFilter::setLastNameFilter);

        this.cmsCustomerFilter.binder.forField(cnic)
                .bind(MWCustomerFilter::getCnicFilter, MWCustomerFilter::setCnicFilter);

        this.cmsCustomerFilter.binder.forField(mobileNumber)
                .bind(MWCustomerFilter::getMobileNumberFilter, MWCustomerFilter::setMobileNumberFilter);

        this.cmsCustomerFilter.binder.forField(customerStatus)
                .bind(MWCustomerFilter::getCmsCustomerStatusFilter, MWCustomerFilter::setCmsCustomerStatusFilter);

        this.cmsCustomerFilter.binder.forField(isMigrateActive)
                .bind(MWCustomerFilter::getIsMigrateActive, MWCustomerFilter::setIsMigrateActive);

        this.cmsCustomerFilter.binder.forField(isMigrated)
                .bind(MWCustomerFilter::getIsMigrated, MWCustomerFilter::setIsMigrated);

        this.cmsCustomerFilter.binder.forField(firstLogin)
                .bind(MWCustomerFilter::getFirstLogin, MWCustomerFilter::setFirstLogin);

        this.cmsCustomerFilter.binder.forField(customerType)
                .bind(MWCustomerFilter::getCustomerType, MWCustomerFilter::setCustomerType);

        this.cmsCustomerFilter.binder.forField(migrateBalanceEnabled)
                .bind(MWCustomerFilter::getMigrateBalanceEnabled, MWCustomerFilter::setMigrateBalanceEnabled);

        this.cmsCustomerFilter.binder.forField(hasWallet)
                .bind(MWCustomerFilter::getHasWallet, MWCustomerFilter::setHasWallet);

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

//        this.add(customerId, 1);
        this.add(mobileNumber, 1);
        this.add(customerType, 1);

        this.add(firstName, 1);
        this.add(lastName, 1);
        this.add(cnic, 1);
        this.add(customerStatus, 1);
        this.add(isMigrateActive, 1);
        this.add(isMigrated, 1);
        this.add(firstLogin, 1);

        this.add(hasWallet, 1);
        this.add(migrateBalanceEnabled, 1);
        this.addClassName("custom-form");

        save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");

        // Added by hiba for disabling multiple clicks
        cancel.setEnabled(false);
        save.setDisableOnClick(true);
        save.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);
        ////

        save.addClickListener(e -> {
            try {
//////      Added by Hiba 10 Nov 2022 for logs
                if(mobileNumber.isEmpty() && customerType.isEmpty() && firstName.isEmpty() && lastName.isEmpty() && cnic.isEmpty() && customerStatus.isEmpty() && isMigrateActive.isEmpty() && isMigrated.isEmpty() && firstLogin.isEmpty() && hasWallet.isEmpty() && migrateBalanceEnabled.isEmpty())
                {
                    Logger.info("The CustomerSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The CustomerSearchForm page started and search via  : Firstname: "  +textGenerator(firstName.getValue())+ " Lastname : "+textGenerator(lastName.getValue())+
                 " CNIC: "+ textGenerator(cnic.getValue())+" Mobile number: "+textGenerator(mobileNumber.getValue())+" CustomerStatus: "+customerStatus.getValue()+" isMigrateActive: "+isMigrateActive.getValue()+" isMigrated: "
                   +isMigrated.getValue()+" FirstLogin: "+firstLogin.getValue()+" haswallet: "+hasWallet.getValue()+" CustomerType:  "+customerType.getValue()+ " Migrated Balance Enable: "+migrateBalanceEnabled.getValue() + "\n");

                }
//////
                if (this.cmsCustomerFilter.binder.isValid()) {
                    if(this.dp != null){
                        this.dp.setFilter(this.cmsCustomerFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }


//                    if(this.dp != null){
//                        this.dp.setFilter(this.cmsCustomerFilter);
//                        this.mzGrid.getGrid().getDataProvider().refreshAll();
//                    }
//                    else {
//                        this.dp = getGridDataProvider();
//                        this.mzGrid.setDataProviderAndUpdateGrid(this.dp);
//                        this.mzGrid.getGrid().addSortListener(event -> {
//                            this.dp.refreshAll();
//                        });
//                    }
                    secLog(UserAction.SEARCH, this.cmsCustomerFilter);
                } else {
                    BinderValidationStatus<MWCustomerFilter> validate = this.cmsCustomerFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }


                Thread.sleep(3000);


            }
            catch (Exception ex) {
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            }

            // Added by hiba for disabling multiple clicks
            finally{
                save.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);

            }
            ////






        });
//
        cancel.addClickListener(e -> {
//////      Added by Hiba 10 Nov 2022 for logs
         
//////
            this.cmsCustomerFilter.binder.readBean(null);

            if (this.mzGrid != null) {
                Logger.info("The reset button is pressed \n");
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions, 4);
    }

    private ConfigurableFilterDataProvider<MWCustomerSearchEntity, Void, MWCustomerFilter> getGridDataProvider() {
        DataProvider<MWCustomerSearchEntity, MWCustomerFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<MWCustomerFilter> filter = query.getFilter();
                            //                    List<GridSortFields> sortFields = query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList());

                            List<MWCustomerSearchEntity> list =
                                    this.mwCustomerImplementation.findMWCustomerSearchEntityByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getFirstNameFilter()).orElse(null),
                                            filter.map(f -> f.getLastNameFilter()).orElse(null),
                                            filter.map(f -> f.getCnicFilter()).orElse(null),
                                            filter.map(f -> f.getCmsCustomerStatusFilter() != null ? f.getCmsCustomerStatusFilter().getKey() : null).orElse(null),
                                            filter.map(f -> f.getIsMigrateActive() != null ? (f.getIsMigrateActive().getKey()) : null).orElse(null),
                                            filter.map(f -> f.getIsMigrated() != null ? (f.getIsMigrated().getKey()) : null).orElse(null),
                                            filter.map(f -> f.getFirstLogin() != null ? (f.getFirstLogin().getKey()) : null).orElse(null),
                                            filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                            filter.map(f -> f.getHasWallet() != null ? (f.getHasWallet().getKey())  : null).orElse(null),
                                            filter.map(f -> f.getMigrateBalanceEnabled() != null ? (f.getMigrateBalanceEnabled().getKey()) : null).orElse(null)
                                    );

                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },

                        query -> {
                            Optional<MWCustomerFilter> filter = query.getFilter();

//                            Integer temp = this.mwCustomerImplementation.countFindWalletLedgerByFilterCriteria(
                            return this.mwCustomerImplementation.countFindMWCustomerSearchEntityByFilterCriteria(
                                    filter.map(f -> f.getFirstNameFilter()).orElse(null),
                                    filter.map(f -> f.getLastNameFilter()).orElse(null),
                                    filter.map(f -> f.getCnicFilter()).orElse(null),
                                    filter.map(f -> f.getCmsCustomerStatusFilter() != null ? f.getCmsCustomerStatusFilter().getKey() : null).orElse(null),
                                    filter.map(f -> f.getIsMigrateActive() != null ? (f.getIsMigrateActive().getKey()) : null).orElse(null),
                                    filter.map(f -> f.getIsMigrated() != null ? (f.getIsMigrated().getKey()) : null).orElse(null),
                                    filter.map(f -> f.getFirstLogin() != null ? (f.getFirstLogin().getKey()) : null).orElse(null),
                                    filter.map(f -> f.getMobileNumberFilter()).orElse(null),
                                    filter.map(f -> f.getHasWallet() != null ? (f.getHasWallet().getKey())  : null).orElse(null),
                                    filter.map(f -> f.getMigrateBalanceEnabled() != null ? (f.getMigrateBalanceEnabled().getKey()) : null).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.cmsCustomerFilter);
        return this.dp;

    }

//    private ConfigurableFilterDataProvider<MWCustomerSearchEntity, Void, MWCustomerFilter> getGridDataProviderNew2() {
//        DataProvider<MWCustomerSearchEntity, MWCustomerFilter> dataProvider =
//
//                DataProvider.fromFilteringCallbacks(
//                        query -> {
//                            Optional<MWCustomerFilter> filter = query.getFilter();
//                            //                    List<GridSortFields> sortFields = query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList());
//
////                            List<MWCustomerSearchEntity> list =
//                                    return this.mwCustomerImplementation.findMWCustomerSearchEntityByFilterCriteria(
//                                            query.getOffset(),
//                                            query.getLimit(),
//                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
//                                            filter.map(f -> f.getFirstNameFilter()).orElse(null),
//                                            filter.map(f -> f.getLastNameFilter()).orElse(null),
//                                            filter.map(f -> f.getCnicFilter()).orElse(null),
//                                            filter.map(f -> f.getCmsCustomerStatusFilter() != null ? f.getCmsCustomerStatusFilter().getKey() : null).orElse(null),
//                                            filter.map(f -> f.getIsMigrateActive() != null ? f.getIsMigrateActive().getKey() : null).orElse(null),
//                                            filter.map(f -> f.getIsMigrated() != null ? f.getIsMigrated().getKey() : null).orElse(null),
//                                            filter.map(f -> f.getFirstLogin() != null ? f.getFirstLogin().getKey() : null).orElse(null),
//                                            filter.map(f -> f.getMobileNumberFilter()).orElse(null)
//                                    ).stream();
//
////                            this.mzGrid.updateGrid(list);
////                            return list.stream();
//                        },
//
//                        query -> {
//                            Optional<MWCustomerFilter> filter = query.getFilter();
//
//
////                            Integer temp = this.mwCustomerImplementation.countFindWalletLedgerByFilterCriteria(
//                            return this.mwCustomerImplementation.countFindMWCustomerSearchEntityByFilterCriteria(
//                                    filter.map(f -> f.getFirstNameFilter()).orElse(null),
//                                    filter.map(f -> f.getLastNameFilter()).orElse(null),
//                                    filter.map(f -> f.getCnicFilter()).orElse(null),
//                                    filter.map(f -> f.getCmsCustomerStatusFilter() != null ? f.getCmsCustomerStatusFilter().getKey() : null).orElse(null),
//                                    filter.map(f -> f.getIsMigrateActive() != null ? f.getIsMigrateActive().getKey() : null).orElse(null),
//                                    filter.map(f -> f.getIsMigrated() != null ? f.getIsMigrated().getKey() : null).orElse(null),
//                                    filter.map(f -> f.getFirstLogin() != null ? f.getFirstLogin().getKey() : null).orElse(null),
//                                    filter.map(f -> f.getMobileNumberFilter()).orElse(null)
//                            );
//                        });
//
//
//        this.dp = dataProvider.withConfigurableFilter();
//        this.dp.setFilter(this.cmsCustomerFilter);
//        return this.dp;
//
//    }
//
//    private DataProvider<MWCustomerSearchEntity, Void> getGridDataProviderNew() {
//        DataProvider<MWCustomerSearchEntity, Void> dataProvider =
//                DataProvider.fromCallbacks(query -> {
////                            List<PersonSort> sortOrders = new ArrayList<>();
////                            for(SortOrder<String> queryOrder :
////                                    query.getSortOrders()) {
////                                PersonSort sort = getPersonService()
////                                        .createSort(
////                                                // The name of the sorted property
////                                                queryOrder.getSorted(),
////                                                // The sort direction for this property
////                                                queryOrder.getDirection() ==
////                                                        SortDirection.DESCENDING);
////                                sortOrders.add(sort);
////                            }
//
////                            return getPersonService().fetchPersons(
////                                    query.getOffset(),
////                                    query.getLimit(),
////                                    sortOrders
////                            ).stream();
////                        },
//
////                            Optional<MWCustomerFilter> filter = query.getFilter();
//
////                            Stream stream =
//                                    return this.mwCustomerImplementation.findMWCustomerSearchEntityByFilterCriteria(
//                                            query.getOffset(),
//                                            query.getLimit(),
//                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
//                                            cmsCustomerFilter.getFirstNameFilter() != null ? cmsCustomerFilter.getFirstNameFilter() : null,
//                                            cmsCustomerFilter.getLastNameFilter() != null ? cmsCustomerFilter.getLastNameFilter() : null,
//                                            cmsCustomerFilter.getCnicFilter() != null ? cmsCustomerFilter.getCnicFilter() : null,
//                                            cmsCustomerFilter.getCmsCustomerStatusFilter() != null ? cmsCustomerFilter.getCmsCustomerStatusFilter().getKey() : null,
//                                            cmsCustomerFilter.getIsMigrateActive() != null ? cmsCustomerFilter.getIsMigrateActive().getKey() : null,
//                                            cmsCustomerFilter.getIsMigrated() != null ? cmsCustomerFilter.getIsMigrated().getKey() : null,
//                                            cmsCustomerFilter.getFirstLogin() != null ? cmsCustomerFilter.getFirstLogin().getKey() : null,
//                                            cmsCustomerFilter.getMobileNumberFilter() != null ? cmsCustomerFilter.getMobileNumberFilter() : null
//
//
////                                    filter.map(f -> f.getFirstNameFilter()).orElse(null),
////                                    filter.map(f -> f.getLastNameFilter()).orElse(null),
////                                    filter.map(f -> f.getCnicFilter()).orElse(null),
////                                    filter.map(f -> f.getCmsCustomerStatusFilter() != null ? f.getCmsCustomerStatusFilter().getKey() : null).orElse(null),
////                                    filter.map(f -> f.getIsMigrateActive() != null ? f.getIsMigrateActive().getKey() : null).orElse(null),
////                                    filter.map(f -> f.getIsMigrated() != null ? f.getIsMigrated().getKey() : null).orElse(null),
////                                    filter.map(f -> f.getFirstLogin() != null ? f.getFirstLogin().getKey() : null).orElse(null),
////                                    filter.map(f -> f.getMobileNumberFilter()).orElse(null)
//                                    ).stream();
//
////                            this.mzGrid.updateGrid(stream);
////                            if(stream.count()>0) {
////                                this.mzGrid.getMZGridWithHeader().setVisible(true);
////                                this.mzGrid.getNoRecordsBox().setVisible(false);
////                            }else{
////                                this.mzGrid.getMZGridWithHeader().setVisible(false);
////                                this.mzGrid.getNoRecordsBox().setVisible(true);
////                            }
//
////                            return stream;
//                        },
//
//
//                        // The number of persons is the same
//                        // regardless of ordering
//                        query -> this.mwCustomerImplementation.countFindMWCustomerSearchEntityByFilterCriteria(
//                                cmsCustomerFilter.getFirstNameFilter() != null ? cmsCustomerFilter.getFirstNameFilter() : null,
//                                cmsCustomerFilter.getLastNameFilter() != null ? cmsCustomerFilter.getLastNameFilter() : null,
//                                cmsCustomerFilter.getCnicFilter() != null ? cmsCustomerFilter.getCnicFilter() : null,
//                                cmsCustomerFilter.getCmsCustomerStatusFilter() != null ? cmsCustomerFilter.getCmsCustomerStatusFilter().getKey() : null,
//                                cmsCustomerFilter.getIsMigrateActive() != null ? cmsCustomerFilter.getIsMigrateActive().getKey() : null,
//                                cmsCustomerFilter.getIsMigrated() != null ? cmsCustomerFilter.getIsMigrated().getKey() : null,
//                                cmsCustomerFilter.getFirstLogin() != null ? cmsCustomerFilter.getFirstLogin().getKey() : null,
//                                cmsCustomerFilter.getMobileNumberFilter() != null ? cmsCustomerFilter.getMobileNumberFilter() : null
//                        )
//                );
//
//        return dataProvider;
//    }


    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

//    public void setMzGridDataProvider(){
//        this.mzGrid.getNoRecordsBox().setVisible(false);
//        this.mzGrid.getMZGridWithHeader().setVisible(true);
////        this.mzGrid.getGrid().setDataProvider(getGridDataProviderNew());
//    }

    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }

}
