package com.gmail.moeez.spring.ui.views.DeviceBind.GlobalDeviceBindChecker;

import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.GlobalDeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.DeviceBindRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GlobalDeviceBindRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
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
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import javax.ws.rs.core.Form;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class GlobalDeviceBindSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(this.getClass());
    private ConfigurableFilterDataProvider<GlobalDeviceBindMakerCheckerHistory, Void, DeviceBindFilter> dp;
//    private ConfigurableFilterDataProvider<MWCustomer, Void, MWCustomerFilter> dp;

    private DeviceBindFilter cmsCustomerFilter = new DeviceBindFilter();
    private MZGrid mzGrid;


    private MWCustomerImplementation mwCustomerImplementation;
    private GlobalDeviceBindRepositoryImplementation globalDeviceBindRepositoryImplementation;

    //Form Elements

    private TextField mobileNumber = new TextField();

    ProgressBar spinner = new ProgressBar();



    private Button save;
    private Button cancel;
    public boolean Configured;

    public GlobalDeviceBindSearchForm(GlobalDeviceBindRepositoryImplementation globalDeviceBindRepositoryImplementation) {
//        this.mwCustomerImplementation = mwCustomerImplementation;
        this.globalDeviceBindRepositoryImplementation =globalDeviceBindRepositoryImplementation;

        spinner.setVisible(false);

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {

//        mobileNumber.setPlaceholder(getTranslation("MWCustomer.mobileNumber"));
//        mobileNumber.setRequiredIndicatorVisible(true);
//        mobileNumber.setValueChangeMode(ValueChangeMode.EAGER);
//        mobileNumber.addValueChangeListener(event -> {
//            this.cmsCustomerFilter.setMobileNumberFilter(event.getValue());
//            cancel.setEnabled(true);
//
//        });


    }


    private void initiateBinder() {

//        this.cmsCustomerFilter.binder.forField(mobileNumber)
//                .bind(DeviceBindFilter::getMobileNumberFilter, DeviceBindFilter::setMobileNumberFilter);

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

//        this.add(customerId, 1);
//        this.add(mobileNumber, 1);

        this.addClassName("custom-form");
        this.addClassName("full-width");

        save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        save.addClassName("custom-primary-button");
//        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
//        cancel.addClassName("custom-secondary-button");
//
//
//        // Added by hiba for disabling multiple clicks
//        cancel.setEnabled(false);
//        save.setDisableOnClick(true);
        save.setWidthFull();
//        save.getElement().executeJs(
//                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);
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
//                cancel.getElement().executeJs("this.disabled = false");
//                cancel.setEnabled(true);

            }
            ////

        });


//
//        cancel.addClickListener(e -> {
////////      Added by Hiba 10 Nov 2022 for logs
//            this.cmsCustomerFilter.binder.readBean(null);
//
//            if (this.mzGrid != null) {
//                Logger.info("The reset button is pressed \n");
//                this.mzGrid.getMZGridWithHeader().setVisible(false);
//                cancel.setEnabled(false);
//                this.mzGrid.getNoRecordsBox().setVisible(false);
//            }
//        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions, 4);
    }
    private ConfigurableFilterDataProvider<GlobalDeviceBindMakerCheckerHistory, Void, DeviceBindFilter> getGridDataProvider() {
        DataProvider<GlobalDeviceBindMakerCheckerHistory, DeviceBindFilter> dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<DeviceBindFilter> filter = query.getFilter();
                            //                    List<GridSortFields> sortFields = query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList());
                            List<GlobalDeviceBindMakerCheckerHistory> list =
                                    this.globalDeviceBindRepositoryImplementation.findGlobalDeviceBindMCH(

                                            ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername()



//                                            filter.map(f -> f.getMobileNumberFilter()).orElse(null)
                                    );
                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },
                        query -> {
                            Optional<DeviceBindFilter> filter = query.getFilter();

//                         Integer temp = this.mwCustomerImplementation.countFindWalletLedgerByFilterCriteria(
                            return this.globalDeviceBindRepositoryImplementation.countGlobalDeviceBindMCH(
                                    ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername()
//                                    filter.map(f -> f.getMobileNumberFilter()).orElse(null)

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
