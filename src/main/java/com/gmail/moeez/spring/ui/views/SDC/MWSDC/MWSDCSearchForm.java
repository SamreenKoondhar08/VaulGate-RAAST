package com.gmail.moeez.spring.ui.views.SDC.MWSDC;

import com.gmail.moeez.spring.Backend.Models.SDC.MWSDC;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SDC.MWSDCRepositoryImplementations;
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

public class MWSDCSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(this.getClass());
    private ConfigurableFilterDataProvider<MWSDC, Void, MWSDCFilters> dp;
    private MWSDCFilters mwMerchantsFilters = new MWSDCFilters();
    private MZGrid mzGrid;
    private MWSDCRepositoryImplementations mwsdcRepositoryImplementations;

    //Form Elements
    private TextField username = new TextField();
    private TextField mobilenumber = new TextField();
    private TextField emailaddress = new TextField();
    private TextField sdcid = new TextField();
    private TextField sdccode = new TextField();
    private TextField businessname = new TextField();

    private Button save;
    private Button cancel;

    public MWSDCSearchForm(MWSDCRepositoryImplementations mwsdcRepositoryImplementations) {
        this.mwsdcRepositoryImplementations = mwsdcRepositoryImplementations;
//        this.mzGrid = new MZGrid();

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        username.setPlaceholder(getTranslation("MWSDC.username"));
        username.setValueChangeMode(ValueChangeMode.EAGER);

        username.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setUsernameFilter(event.getValue());
            cancel.setEnabled(true);
        });

        businessname.setPlaceholder(getTranslation("MWSDC.businessname"));
        businessname.setValueChangeMode(ValueChangeMode.EAGER);

        businessname.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setBusinessnameFilter(event.getValue());
            cancel.setEnabled(true);
        });

        emailaddress.setPlaceholder(getTranslation("MWSDC.emailaddress"));
        emailaddress.setValueChangeMode(ValueChangeMode.EAGER);

        emailaddress.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setEmailaddressFilter(event.getValue());
            cancel.setEnabled(true);
        });

        mobilenumber.setPlaceholder(getTranslation("MWSDC.mobilenumber"));
        mobilenumber.setValueChangeMode(ValueChangeMode.EAGER);

        mobilenumber.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setMobilenumberFilter(event.getValue());
            cancel.setEnabled(true);
        });

        sdcid.setPlaceholder(getTranslation("MWSDC.sdcid"));
        sdcid.setValueChangeMode(ValueChangeMode.EAGER);

        sdcid.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setSdcidFilter(event.getValue());
            cancel.setEnabled(true);
        });

        sdccode.setPlaceholder(getTranslation("MWSDC.sdccode"));
        sdccode.setValueChangeMode(ValueChangeMode.EAGER);

        sdccode.addValueChangeListener(event -> {
            this.mwMerchantsFilters.setSdccodeFilter(event.getValue());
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
                .bind(MWSDCFilters::getUsernameFilter, MWSDCFilters::setUsernameFilter);

        this.mwMerchantsFilters.binder.forField(mobilenumber)
                .bind(MWSDCFilters::getMobilenumberFilter, MWSDCFilters::setMobilenumberFilter);

        this.mwMerchantsFilters.binder.forField(emailaddress)
                .bind(MWSDCFilters::getEmailaddressFilter, MWSDCFilters::setEmailaddressFilter);

        this.mwMerchantsFilters.binder.forField(sdcid)
                .bind(MWSDCFilters::getSdcidFilter, MWSDCFilters::setSdcidFilter);

        this.mwMerchantsFilters.binder.forField(sdccode)
                .bind(MWSDCFilters::getSdccodeFilter, MWSDCFilters::setSdccodeFilter);

        this.mwMerchantsFilters.binder.forField(businessname)
                .bind(MWSDCFilters::getBusinessnameFilter, MWSDCFilters::setBusinessnameFilter);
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
        this.add(sdcid, 1);
        this.add(sdccode, 1);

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
                if(username.isEmpty() && businessname.isEmpty() && emailaddress.isEmpty() && mobilenumber.isEmpty() && sdcid.isEmpty() && sdccode.isEmpty())
                {
                    Logger.info("The SDCSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The SDCSearchForm page started and search via  username: "  +textGenerator(username.getValue())+ " businessname: "+textGenerator(businessname.getValue())+
                            " emailaddress: "+textGenerator(emailaddress.getValue())+ " mobilenumber: " +textGenerator(mobilenumber.getValue() )+ " sdcid: " + textGenerator(sdcid.getValue()) + " sdccode: " +textGenerator(sdccode.getValue()) + "\n");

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
                    BinderValidationStatus<MWSDCFilters> validate = this.mwMerchantsFilters.binder.validate();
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
            //////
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

    private ConfigurableFilterDataProvider<MWSDC, Void, MWSDCFilters> getGridDataProvider() {
        DataProvider<MWSDC, MWSDCFilters> dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<MWSDCFilters> filter = query.getFilter();
                            List<MWSDC> list =
                                    this.mwsdcRepositoryImplementations.findMWSDCByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getUsernameFilter()).orElse(null),
                                            filter.map(f -> f.getBusinessnameFilter()).orElse(null),
                                            filter.map(f -> f.getEmailaddressFilter()).orElse(null),
                                            filter.map(f -> f.getMobilenumberFilter()).orElse(null),
                                            filter.map(f -> f.getSdcidFilter()).orElse(null),
                                            filter.map(f -> f.getSdccodeFilter()).orElse(null)
                                    );

                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },

                        query -> {
                            Optional<MWSDCFilters> filter = query.getFilter();

//                            Integer temp = this.mwCustomerImplementation.countFindWalletLedgerByFilterCriteria(
                            return this.mwsdcRepositoryImplementations.countMWSDCByFilterCriteria(
                                    filter.map(f -> f.getUsernameFilter()).orElse(null),
                                    filter.map(f -> f.getBusinessnameFilter()).orElse(null),
                                    filter.map(f -> f.getEmailaddressFilter()).orElse(null),
                                    filter.map(f -> f.getMobilenumberFilter()).orElse(null),
                                    filter.map(f -> f.getSdcidFilter()).orElse(null),
                                    filter.map(f -> f.getSdccodeFilter()).orElse(null)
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
