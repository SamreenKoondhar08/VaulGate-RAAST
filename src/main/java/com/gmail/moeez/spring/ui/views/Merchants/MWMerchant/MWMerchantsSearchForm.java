package com.gmail.moeez.spring.ui.views.Merchants.MWMerchant;

import com.gmail.moeez.spring.Backend.Models.Merchants.MWMerchant;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants.MWMerchantImplementations;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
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

public class MWMerchantsSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(this.getClass());
    private ConfigurableFilterDataProvider<MWMerchant, Void, MWMerchantsFilters> dp;
    private MWMerchantsFilters mwMerchantsFilters = new MWMerchantsFilters();
    private MZGrid mzGrid;
    private MWMerchantImplementations mwMerchantImplementations;

    //Form Elements
    private TextField username = new TextField();
    private TextField mobilenumber = new TextField();
    private TextField emailaddress = new TextField();
    private TextField merchantid = new TextField();
    private TextField merchantcode = new TextField();
    private TextField businessname = new TextField();

    private Button save;
    private Button cancel;

    public MWMerchantsSearchForm(MWMerchantImplementations mwMerchantImplementations) {
        this.mwMerchantImplementations = mwMerchantImplementations;
//        this.mzGrid = new MZGrid();

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        username.setPlaceholder(getTranslation("MWMerchant.username"));
        username.setValueChangeMode(ValueChangeMode.EAGER);

        username.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setUsernameFilter(event.getValue());
            cancel.setEnabled(true);
        });

        businessname.setPlaceholder(getTranslation("MWMerchant.businessname"));
        businessname.setValueChangeMode(ValueChangeMode.EAGER);

        businessname.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setBusinessnameFilter(event.getValue());
            cancel.setEnabled(true);
        });

        emailaddress.setPlaceholder(getTranslation("MWMerchant.emailaddress"));
        emailaddress.setValueChangeMode(ValueChangeMode.EAGER);

        emailaddress.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setEmailaddressFilter(event.getValue());
            cancel.setEnabled(true);
        });

        mobilenumber.setPlaceholder(getTranslation("MWMerchant.mobilenumber"));
        mobilenumber.setValueChangeMode(ValueChangeMode.EAGER);

        mobilenumber.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setMobilenumberFilter(event.getValue());
            cancel.setEnabled(true);
        });

        merchantid.setPlaceholder(getTranslation("MWMerchant.merchantid"));
        merchantid.setValueChangeMode(ValueChangeMode.EAGER);

        merchantid.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setMerchantidFilter(event.getValue());
            cancel.setEnabled(true);
        });

        merchantcode.setPlaceholder(getTranslation("MWMerchant.merchantcode"));
        merchantcode.setValueChangeMode(ValueChangeMode.EAGER);

        merchantcode.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setMerchantcodeFilter(event.getValue());
            cancel.setEnabled(true);
        });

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

        this.mwMerchantsFilters.binder.forField(username)
                .bind(MWMerchantsFilters::getUsernameFilter, MWMerchantsFilters::setUsernameFilter);

        this.mwMerchantsFilters.binder.forField(mobilenumber)
                .bind(MWMerchantsFilters::getMobilenumberFilter, MWMerchantsFilters::setMobilenumberFilter);

        this.mwMerchantsFilters.binder.forField(emailaddress)
                .bind(MWMerchantsFilters::getEmailaddressFilter, MWMerchantsFilters::setEmailaddressFilter);

        this.mwMerchantsFilters.binder.forField(merchantid)
                .bind(MWMerchantsFilters::getMerchantidFilter, MWMerchantsFilters::setMerchantidFilter);

        this.mwMerchantsFilters.binder.forField(merchantcode)
                .bind(MWMerchantsFilters::getMerchantcodeFilter, MWMerchantsFilters::setMerchantcodeFilter);

        this.mwMerchantsFilters.binder.forField(businessname)
                .bind(MWMerchantsFilters::getBusinessnameFilter, MWMerchantsFilters::setBusinessnameFilter);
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

        this.add(username, 1);
        this.add(businessname, 1);
        this.add(emailaddress, 1);
        this.add(mobilenumber, 1);
        this.add(merchantid, 1);
        this.add(merchantcode, 1);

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
                //////      Added by Hiba 10 Nov 2022  for logs
                if(username.isEmpty() && businessname.isEmpty() && emailaddress.isEmpty() && mobilenumber.isEmpty() && merchantid.isEmpty() && merchantcode.isEmpty())
                {
                    Logger.info("The MerchantSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The MerchantSearchForm page started and search via : username: "  +textGenerator(username.getValue())+ " businessname: "+textGenerator(businessname.getValue())+
                            " emailaddress: "+textGenerator(emailaddress.getValue())+ " mobilenumber: "+textGenerator(mobilenumber.getValue())+ " merchantID: "+textGenerator(merchantid.getValue())+ " merchantcode: "+textGenerator(merchantid.getValue()) + "\n");

                }

/////
                if (this.mwMerchantsFilters.binder.isValid()) {
                    if(this.dp != null){
                        this.dp.setFilter(this.mwMerchantsFilters);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH, this.mwMerchantsFilters);
                } else {
                    BinderValidationStatus<MWMerchantsFilters> validate = this.mwMerchantsFilters.binder.validate();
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
                save.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);


            }
            ////



        });
//
        cancel.addClickListener(e -> {
            //////      Added by Hiba 10 Nov 2022  for logs
            Logger.info("The reset button is pressed \n");
            ///////
            this.mwMerchantsFilters.binder.readBean(null);

            if (this.mzGrid != null) {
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

    private ConfigurableFilterDataProvider<MWMerchant, Void, MWMerchantsFilters> getGridDataProvider() {
        DataProvider<MWMerchant, MWMerchantsFilters> dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<MWMerchantsFilters> filter = query.getFilter();
                            List<MWMerchant> list =
                                    this.mwMerchantImplementations.findMWMerchantsByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getUsernameFilter()).orElse(null),
                                            filter.map(f -> f.getBusinessnameFilter()).orElse(null),
                                            filter.map(f -> f.getEmailaddressFilter()).orElse(null),
                                            filter.map(f -> f.getMobilenumberFilter()).orElse(null),
                                            filter.map(f -> f.getMerchantidFilter()).orElse(null),
                                            filter.map(f -> f.getMerchantcodeFilter()).orElse(null)
                                    );

                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },

                        query -> {
                            Optional<MWMerchantsFilters> filter = query.getFilter();

//                            Integer temp = this.mwCustomerImplementation.countFindWalletLedgerByFilterCriteria(
                            return this.mwMerchantImplementations.countMWMerchantsByFilterCriteria(
                                    filter.map(f -> f.getUsernameFilter()).orElse(null),
                                    filter.map(f -> f.getBusinessnameFilter()).orElse(null),
                                    filter.map(f -> f.getEmailaddressFilter()).orElse(null),
                                    filter.map(f -> f.getMobilenumberFilter()).orElse(null),
                                    filter.map(f -> f.getMerchantidFilter()).orElse(null),
                                    filter.map(f -> f.getMerchantcodeFilter()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.mwMerchantsFilters);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }


    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }
}
