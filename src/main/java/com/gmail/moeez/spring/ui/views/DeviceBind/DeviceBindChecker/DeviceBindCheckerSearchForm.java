package com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindChecker;

import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.DeviceBindRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.MWCustomer.MWCustomerFilter;
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindFilter;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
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

public class DeviceBindCheckerSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(this.getClass());
    private ConfigurableFilterDataProvider<DeviceBindMakerCheckerHistory, Void, DeviceBindFilter> dp;
//    private ConfigurableFilterDataProvider<MWCustomer, Void, MWCustomerFilter> dp;

    private DeviceBindFilter cmsCustomerFilter = new DeviceBindFilter();
    private MZGrid mzGrid;


    private MWCustomerImplementation mwCustomerImplementation;
    private DeviceBindRepositoryImplementation deviceBindRepositoryImplementation;

    //Form Elements

    private TextField mobileNumber = new TextField();

    ProgressBar spinner = new ProgressBar();



    private Button save;
    private Button cancel;
    public boolean Configured;

    public DeviceBindCheckerSearchForm(DeviceBindRepositoryImplementation deviceBindRepositoryImplementation) {
//        this.mwCustomerImplementation = mwCustomerImplementation;
        this.deviceBindRepositoryImplementation =deviceBindRepositoryImplementation;
//        this.mwCustomer = this.mwCustomerImplementation.findMWCustomerByMobileNumber(mwCustomer.getMobileNumber());
//        this.mzGrid = new MZGrid();


        spinner.setVisible(false);

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {

        mobileNumber.setPlaceholder(getTranslation("MWCustomer.mobileNumber"));
        mobileNumber.setRequiredIndicatorVisible(true);
        mobileNumber.setValueChangeMode(ValueChangeMode.EAGER);
        mobileNumber.addValueChangeListener(event -> {
                this.cmsCustomerFilter.setMobileNumberFilter(event.getValue());
            cancel.setEnabled(true);

        });


    }

//    private void setFiltersFromCustomerType(EnumCaptions.CustomerType customerType){
//        if(customerType != null){
//            isMigrated.setEnabled(false);
//            isMigrateActive.setEnabled(false);
//            hasWallet.setEnabled(false);
//            migrateBalanceEnabled.setEnabled(false);
//
//            isMigrated.clear();
//            isMigrateActive.clear();
//            hasWallet.clear();
//            migrateBalanceEnabled.clear();
//
//            if(customerType.equals(EnumCaptions.CustomerType.bankClientLoggedIn)){
//                this.cmsCustomerFilter.setIsMigrated(EnumCaptions.YesNoEnum.YES);
//                this.cmsCustomerFilter.setIsMigrateActive(EnumCaptions.YesNoEnum.NO);
//                this.cmsCustomerFilter.setHasWallet(EnumCaptions.YesNoEnum.YES);
//                this.cmsCustomerFilter.setMigrateBalanceEnabled(EnumCaptions.YesNoEnum.NO);
//            }
//            else if(customerType.equals(EnumCaptions.CustomerType.bankClientNotLoggedIn)){
//                this.cmsCustomerFilter.setIsMigrated(EnumCaptions.YesNoEnum.YES);
//                this.cmsCustomerFilter.setIsMigrateActive(EnumCaptions.YesNoEnum.YES);
//                this.cmsCustomerFilter.setHasWallet(EnumCaptions.YesNoEnum.NO);
//                this.cmsCustomerFilter.setMigrateBalanceEnabled(EnumCaptions.YesNoEnum.NO);
//            }
//            else if(customerType.equals(EnumCaptions.CustomerType.nonBankClientLoggedIn)){
//                this.cmsCustomerFilter.setIsMigrated(EnumCaptions.YesNoEnum.YES);
//                this.cmsCustomerFilter.setIsMigrateActive(EnumCaptions.YesNoEnum.NO);
//                this.cmsCustomerFilter.setHasWallet(EnumCaptions.YesNoEnum.YES);
//                this.cmsCustomerFilter.setMigrateBalanceEnabled(EnumCaptions.YesNoEnum.YES);
//            }
//            else if(customerType.equals(EnumCaptions.CustomerType.nonBankClientNotLoggedIn)){
//                this.cmsCustomerFilter.setIsMigrated(EnumCaptions.YesNoEnum.YES);
//                this.cmsCustomerFilter.setIsMigrateActive(EnumCaptions.YesNoEnum.YES);
//                this.cmsCustomerFilter.setHasWallet(EnumCaptions.YesNoEnum.NO);
//                this.cmsCustomerFilter.setMigrateBalanceEnabled(EnumCaptions.YesNoEnum.YES);
//            }
//            else if(customerType.equals(EnumCaptions.CustomerType.signUpCustomer)){
//                this.cmsCustomerFilter.setIsMigrated(EnumCaptions.YesNoEnum.NO);
//                this.cmsCustomerFilter.setHasWallet(EnumCaptions.YesNoEnum.YES);
////                this.cmsCustomerFilter.setIsMigrateActive(EnumCaptions.YesNoEnum.NO);
////                this.cmsCustomerFilter.setMigrateBalanceEnabled(EnumCaptions.YesNoEnum.NO);
//            }
//        }else{
//            isMigrated.setEnabled(true);
//            isMigrateActive.setEnabled(true);
//            hasWallet.setEnabled(true);
//            migrateBalanceEnabled.setEnabled(true);
//
//            this.customerType.clear();
//            this.cmsCustomerFilter.setIsMigrated(null);
//            this.cmsCustomerFilter.setIsMigrateActive(null);
//            this.cmsCustomerFilter.setHasWallet(null);
//            this.cmsCustomerFilter.setMigrateBalanceEnabled(null);
//        }
//    }



    private void initiateBinder() {

        this.cmsCustomerFilter.binder.forField(mobileNumber)
                .bind(DeviceBindFilter::getMobileNumberFilter, DeviceBindFilter::setMobileNumberFilter);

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

                    Logger.info("The CustomerSearchForm page started and search via  : Firstname: "  + " Mobile number: "+textGenerator(mobileNumber.getValue())+ "\n");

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

                    secLog(UserAction.SEARCH, this.cmsCustomerFilter);

                } else {
                    BinderValidationStatus<DeviceBindFilter> validate = this.cmsCustomerFilter.binder.validate();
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
    private ConfigurableFilterDataProvider<DeviceBindMakerCheckerHistory, Void, DeviceBindFilter> getGridDataProvider() {
        DataProvider<DeviceBindMakerCheckerHistory, DeviceBindFilter> dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<DeviceBindFilter> filter = query.getFilter();
                            //                    List<GridSortFields> sortFields = query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList());
                            List<DeviceBindMakerCheckerHistory> list =
                                    this.deviceBindRepositoryImplementation.findByNumberCheckerFilter(


                                            filter.map(f -> f.getMobileNumberFilter()).orElse(null)
                                    );
                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },
                        query -> {
                            Optional<DeviceBindFilter> filter = query.getFilter();

//                         Integer temp = this.mwCustomerImplementation.countFindWalletLedgerByFilterCriteria(
                            return this.deviceBindRepositoryImplementation.countFindNumberCheckerFilter(

                                    filter.map(f -> f.getMobileNumberFilter()).orElse(null)

                            );
                        }

                        );
        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.cmsCustomerFilter);
        return this.dp;
    }

//    private ConfigurableFilterDataProvider<MWCustomerSearchEntity, Void, MWCustomerFilter> getGridDataProvider() {
//        DataProvider<MWCustomerSearchEntity, MWCustomerFilter> dataProvider =
//
//                DataProvider.fromFilteringCallbacks(
//                        query -> {
//                            Optional<MWCustomerFilter> filter = query.getFilter();
//
//                            MWCustomer customer = this.mwCustomerImplementation.findMWCustomerByMobileNumber(
//                                    filter.map(MWCustomerFilter::getMobileNumberFilter).orElse(null)
//                            );
//                            // Convert MWCustomer to MWCustomerSearchEntity
//                            MWCustomerSearchEntity searchEntity = customer != null ? convertToSearchEntity(customer) : null;
//                            // Update the grid with a list containing the single customer if found
//                            this.mzGrid.updateGrid(customer != null ? Collections.singletonList(customer) : Collections.emptyList());
//
//                            // Return a stream with a single element if the customer is found, otherwise an empty stream
//                            return customer != null ? Stream.of(customer) : Stream.empty();
//                        });
//
//
//
//        this.dp = dataProvider.withConfigurableFilter();
//        this.dp.setFilter(this.cmsCustomerFilter);
//        return this.dp;
//
//    }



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
