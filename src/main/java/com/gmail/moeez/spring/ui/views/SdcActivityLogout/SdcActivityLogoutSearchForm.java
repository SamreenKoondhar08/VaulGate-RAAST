package com.gmail.moeez.spring.ui.views.SdcActivityLogout;

import com.gmail.moeez.spring.Backend.Models.SDC.SdcActivityLogout;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SDC.SdcActivityLogoutImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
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

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SdcActivityLogoutSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(this.getClass());
    private ConfigurableFilterDataProvider<SdcActivityLogout, Void, SdcActivityLogoutFilters> dp;
    private SdcActivityLogoutFilters mwCustomerActivityLoggingFilters = new SdcActivityLogoutFilters();
    private MZGrid mzGrid;
    private SdcActivityLogoutImplementation sdcActivityLogoutImplementation;


    /////// Form Elements /////

   // private TextField username = new TextField();
   // private TextField customerId = new TextField();

    private TextField mobilenumber = new TextField();

    private Button save;
    private Button cancel;

    public SdcActivityLogoutSearchForm(SdcActivityLogoutImplementation sdcActivityLogoutImplementation) {
        this.sdcActivityLogoutImplementation = sdcActivityLogoutImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {

//        username.setPlaceholder(getTranslation("MWCustomer.username"));
//        username.addValueChangeListener(event -> {
//            this.mwCustomerActivityLoggingFilters.setUsernameFilter(event.getValue());
//        });

//        businessname.setPlaceholder(getTranslation("MWMerchant.businessname"));
//        businessname.addValueChangeListener(event -> {
//            this.mwMerchantsFilters.setBusinessnameFilter(event.getValue());
//        });

//        emailaddress.setPlaceholder(getTranslation("MWMerchant.emailaddress"));
//        emailaddress.addValueChangeListener(event -> {
//            this.mwMerchantsFilters.setEmailaddressFilter(event.getValue());
//        });

//        customerId.setPlaceholder(getTranslation("MWCustomer.customerId"));
//        customerId.addValueChangeListener(event -> {
//            this.mwMerchantsFilters.setCustomeridFilter(event.getValue());
//        });

        mobilenumber.setPlaceholder(getTranslation("MWCustomer.mobileNumber"));
        mobilenumber.setValueChangeMode(ValueChangeMode.EAGER);

        mobilenumber.addValueChangeListener(event -> {
            this.mwCustomerActivityLoggingFilters.setMobilenumberFilter(event.getValue());
           cancel.setEnabled(true);

        });

//        merchantid.setPlaceholder(getTranslation("MWMerchant.merchantid"));
//        merchantid.addValueChangeListener(event -> {
//            this.mwMerchantsFilters.setMerchantidFilter(event.getValue());
//        });
//
//        merchantcode.setPlaceholder(getTranslation("MWMerchant.merchantcode"));
//        merchantcode.addValueChangeListener(event -> {
//            this.mwMerchantsFilters.setMerchantcodeFilter(event.getValue());
//        });
//
//        token.setPlaceholder(getTranslation("MWMerchant.token"));
//        token.addValueChangeListener(event -> {
//            this.mwMerchantsFilters.setToken(event.getValue());
//        });


//        User user = ((User) SpringVaadinSession.getCurrent().getAttribute("User"));
//        mwCustomerActivityLoggingFilters.setActivityUser(user.getId().toString());


    }

    private void initiateBinder() {
//        this.cmsCustomerFilter.binder.forField(customerId)
//                .bind(MWCustomerFilter::getCustomerIdFilter, MWCustomerFilter::setCustomerIdFilter);

//        this.mwCustomerActivityLoggingFilters.binder.forField(username)
//                .bind(MWCustomerActivityLoggingFilters::getActivityUser, MWCustomerActivityLoggingFilters::setActivityUser);

//        this.mwMerchantsFilters.binder.forField(customerId)
//                .bind(MWCustomerActivityLoggingFilters::getCustomeridFilter, MWCustomerActivityLoggingFilters::setCustomeridFilter);

        this.mwCustomerActivityLoggingFilters.binder.forField(mobilenumber)
                .bind(SdcActivityLogoutFilters::getMobilenumberFilter, SdcActivityLogoutFilters::setMobilenumberFilter);

//        this.mwMerchantsFilters.binder.forField(emailaddress)
//                .bind(MWMerchantsSessionFilters::getEmailaddressFilter, MWMerchantsSessionFilters::setEmailaddressFilter);

//        this.mwMerchantsFilters.binder.forField(merchantid)
//                .bind(MWCustomerSessionFilters::getMerchantidFilter, MWCustomerSessionFilters::setMerchantidFilter);
//
//        this.mwMerchantsFilters.binder.forField(merchantcode)
//                .bind(MWCustomerSessionFilters::getMerchantcodeFilter, MWCustomerSessionFilters::setMerchantcodeFilter);
//
//        this.mwMerchantsFilters.binder.forField(businessname)
//                .bind(MWCustomerSessionFilters::getBusinessnameFilter, MWCustomerSessionFilters::setBusinessnameFilter);
//
//        this.mwMerchantsFilters.binder.forField(token)
//                .bind(MWCustomerSessionFilters::getToken, MWCustomerSessionFilters::setToken);
    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 3,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4,
                        ResponsiveStep.LabelsPosition.TOP));

       // this.add(username, 1);
      //  this.add(customerId, 1);
        this.add(mobilenumber, 1);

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
                if(mobilenumber.isEmpty())
                {
                    Logger.info("The SDCActivityLogoutSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The SDCActivityLogoutSearchForm page started and search via : mobilenumber: " +textGenerator(mobilenumber.getValue()) + "\n");

                }
////
                if (this.mwCustomerActivityLoggingFilters.binder.isValid()) {
                    if(this.dp != null){
                        this.dp.setFilter(this.mwCustomerActivityLoggingFilters);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH, this.mwCustomerActivityLoggingFilters);
                } else {
                    BinderValidationStatus<SdcActivityLogoutFilters> validate = this.mwCustomerActivityLoggingFilters.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
                Thread.sleep(3000);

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

        cancel.addClickListener(e -> {
            //////      Added by Hiba 10 Nov 2022  for logs
            Logger.info("The reset button is pressed \n");
            ////
            this.mwCustomerActivityLoggingFilters.binder.readBean(null);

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

    private ConfigurableFilterDataProvider<SdcActivityLogout, Void, SdcActivityLogoutFilters> getGridDataProvider() {
        DataProvider<SdcActivityLogout, SdcActivityLogoutFilters> dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<SdcActivityLogoutFilters> filter = query.getFilter();
                            List<SdcActivityLogout> list =
                                    this.sdcActivityLogoutImplementation.findMWCLAByFilterCriteria(
                                             query.getOffset(),
                                             query.getLimit(),
                                             query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                             filter.map(f -> f.getMobilenumberFilter()).orElse(null)
                                    );

                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },

                        query -> {
                            Optional<SdcActivityLogoutFilters> filter = query.getFilter();

                            return this.sdcActivityLogoutImplementation.countCLAByFilterCriteria(
                                    filter.map(f -> f.getMobilenumberFilter()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.mwCustomerActivityLoggingFilters);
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
