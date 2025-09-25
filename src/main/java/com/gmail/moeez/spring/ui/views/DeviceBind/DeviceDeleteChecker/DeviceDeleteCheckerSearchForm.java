package com.gmail.moeez.spring.ui.views.DeviceBind.DeviceDeleteChecker;

import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceDeleteMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.DeviceDeleteRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceDeleteChecker.DeviceDeleteCheckerFilter;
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
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DeviceDeleteCheckerSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(this.getClass());
    private ConfigurableFilterDataProvider<DeviceDeleteMakerCheckerHistory, Void, DeviceDeleteCheckerFilter> dp;
//    private ConfigurableFilterDataProvider<MWCustomer, Void, MWCustomerFilter> dp;

    private DeviceDeleteCheckerFilter cmsCustomerFilter = new DeviceDeleteCheckerFilter();
    private MZGrid mzGrid;


    private MWCustomerImplementation mwCustomerImplementation;
    private DeviceDeleteRepositoryImplementation deviceDeleteRepositoryImplementation;

    //Form Elements

    private TextField customerId = new TextField();

    ProgressBar spinner = new ProgressBar();



    private Button save;
    private Button cancel;
    public boolean Configured;

    public DeviceDeleteCheckerSearchForm(DeviceDeleteRepositoryImplementation deviceDeleteRepositoryImplementation) {
//        this.mwCustomerImplementation = mwCustomerImplementation;
        this.deviceDeleteRepositoryImplementation =deviceDeleteRepositoryImplementation;
//        this.mwCustomer = this.mwCustomerImplementation.findMWCustomerByMobileNumber(mwCustomer.getMobileNumber());
//        this.mzGrid = new MZGrid();


        spinner.setVisible(false);

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {

        customerId.setPlaceholder(getTranslation("MWCustomer.mobileNumber"));
        customerId.setRequiredIndicatorVisible(true);
        customerId.setValueChangeMode(ValueChangeMode.EAGER);
        customerId.addValueChangeListener(event -> {
                this.cmsCustomerFilter.setcustomerIdFilter(event.getValue());
            cancel.setEnabled(true);

        });


    }



    private void initiateBinder() {

        this.cmsCustomerFilter.binder.forField(customerId)
                .bind(DeviceDeleteCheckerFilter::getcustomerIdFilter, DeviceDeleteCheckerFilter::setcustomerIdFilter);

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
        this.add(customerId, 1);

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

                    Logger.info("The CustomerSearchForm page started and search via  : Firstname: "  + " Mobile number: "+textGenerator(customerId.getValue())+ "\n");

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
                    BinderValidationStatus<DeviceDeleteCheckerFilter> validate = this.cmsCustomerFilter.binder.validate();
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
    private ConfigurableFilterDataProvider<DeviceDeleteMakerCheckerHistory, Void, DeviceDeleteCheckerFilter> getGridDataProvider() {
        DataProvider<DeviceDeleteMakerCheckerHistory, DeviceDeleteCheckerFilter> dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<DeviceDeleteCheckerFilter> filter = query.getFilter();
                            //                    List<GridSortFields> sortFields = query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList());
                            List<DeviceDeleteMakerCheckerHistory> list =
                                    this.deviceDeleteRepositoryImplementation.findByNumberCheckerFilter(


                                            filter.map(f -> f.getcustomerIdFilter()).orElse(null)
                                    );
                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },
                        query -> {
                            Optional<DeviceDeleteCheckerFilter> filter = query.getFilter();

//                         Integer temp = this.mwCustomerImplementation.countFindWalletLedgerByFilterCriteria(
                            return this.deviceDeleteRepositoryImplementation.countFindNumberCheckerFilter(

                                    filter.map(f -> f.getcustomerIdFilter()).orElse(null)

                            );
                        }

                        );
        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.cmsCustomerFilter);
        return this.dp;
    }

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
