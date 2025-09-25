package com.gmail.moeez.spring.ui.views.GooglemapsCustomers;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.CMSKYCStatusDataProvider;
import com.gmail.moeez.spring.Backend.GeneralDataProviders.MWCustomerDataProvider;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSKycStatus;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSKycStatusImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsLogsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.Logs.SmsLogs.SmsLogsSearchForm;
import com.gmail.moeez.spring.ui.views.Logs.SmsLogs.SmslogsFilter;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.timepicker.TimePicker;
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

public class GoogleMapsCustomersSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(GoogleMapsCustomersSearchForm.class);

    public GoogleMapsCustomersFilters googleMapsCustomersFilters = new GoogleMapsCustomersFilters();

    //Form Elements
    TextField mobileNumber = new TextField();
    private ComboBox<MWCustomer> customerComboBox = new ComboBox<>();
    private ComboBox<EnumCaptions.YesNoBooleanEnum> isOnlineComboBox = new ComboBox<>();
    private ComboBox<EnumCaptions.YesNoBooleanEnum> checkFirstTimeLoginLocationComboBox = new ComboBox<>();
    private ComboBox<CMSKycStatus> kycFieldsEnumComboBox = new ComboBox<>();



    public Button search;
    public Button cancel;


    private MWCustomerImplementation mwCustomerImplementation;
    private CMSKycStatusImplementation cmsKycStatusImplementation;

    public GoogleMapsCustomersSearchForm(MWCustomerImplementation mwCustomerImplementation,CMSKycStatusImplementation cmsKycStatusImplementation) {
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.cmsKycStatusImplementation = cmsKycStatusImplementation;
        initiateFormFields();
        initiateBinder();
        initiateForm();
    }

    private void initiateFormFields(){

        mobileNumber.setPlaceholder(getTranslation("GoogleMaps.MobileNumber"));
        mobileNumber.addValueChangeListener(event -> {
            this.googleMapsCustomersFilters.setMobilenumberFilter(event.getValue());
        });

        isOnlineComboBox.setItems(EnumCaptions.YesNoBooleanEnum.listOfValues());
        isOnlineComboBox.setItemLabelGenerator(trueFalseEnum -> getTranslation(trueFalseEnum.getName()));
        isOnlineComboBox.setClearButtonVisible(true);
        isOnlineComboBox.setPlaceholder(getTranslation("GoogleMaps.IsOnline"));
        isOnlineComboBox.addValueChangeListener(event -> {
            this.googleMapsCustomersFilters.setIsOnlineFilter(event.getValue());
        });

        checkFirstTimeLoginLocationComboBox.setItems(EnumCaptions.YesNoBooleanEnum.listOfValues());
        checkFirstTimeLoginLocationComboBox.setItemLabelGenerator(trueFalseEnum -> getTranslation(trueFalseEnum.getName()));
        checkFirstTimeLoginLocationComboBox.setClearButtonVisible(true);
        checkFirstTimeLoginLocationComboBox.setPlaceholder(getTranslation("GoogleMaps.CheckFirstLogin"));
        checkFirstTimeLoginLocationComboBox.addValueChangeListener(event -> {
            this.googleMapsCustomersFilters.setCheckFirstTimeLoginLocationFilter(event.getValue());
        });

//        kycFieldsEnumComboBox.setItems(EnumCaptions.KYCStatusEnum.listOfValues());
//        kycFieldsEnumComboBox.setItemLabelGenerator(trueFalseEnum -> getTranslation(trueFalseEnum.getName()));
//        kycFieldsEnumComboBox.setClearButtonVisible(true);
//        kycFieldsEnumComboBox.setPlaceholder(getTranslation("GoogleMaps.KycStatus"));
//        kycFieldsEnumComboBox.addValueChangeListener(event -> {
//            this.googleMapsCustomersFilters.setKycStatusFilter(event.getValue());
//        });


        kycFieldsEnumComboBox.setDataProvider(getKycStatusList());
        kycFieldsEnumComboBox.setClearButtonVisible(true);
        kycFieldsEnumComboBox.setItemLabelGenerator(kycStatus -> kycStatus.getName());
        kycFieldsEnumComboBox.setPlaceholder(getTranslation("GoogleMaps.KycStatus"));
        kycFieldsEnumComboBox.addValueChangeListener(event -> {
            this.googleMapsCustomersFilters.setKycStatusFilter(event.getValue());
        });

        customerComboBox.setDataProvider(getMWCustomers());
        customerComboBox.setItemLabelGenerator(item ->  item.getUsername() + " : " + item.getMobileNumber());
        customerComboBox.setClearButtonVisible(true);
        customerComboBox.setPlaceholder(getTranslation("GoogleMaps.Customer"));
        customerComboBox.addValueChangeListener(event -> {
            this.googleMapsCustomersFilters.setMwCustomerFilter(event.getValue());
        });

    }

    private void initiateBinder() {
        this.googleMapsCustomersFilters.getBinder().forField(mobileNumber)
                .withValidator(mobileNumber -> checkFirstTimeLoginLocationComboBox.getValue() == null ? true : mobileNumber != null && !mobileNumber.equals(""), " Kindly provide mobile number")
                .bind(GoogleMapsCustomersFilters::getMobilenumberFilter, GoogleMapsCustomersFilters::setMobilenumberFilter);

        this.googleMapsCustomersFilters.getBinder().forField(customerComboBox)
                .bind(GoogleMapsCustomersFilters::getMwCustomerFilter, GoogleMapsCustomersFilters::setMwCustomerFilter);

        this.googleMapsCustomersFilters.getBinder().forField(isOnlineComboBox)
                .bind(GoogleMapsCustomersFilters::getIsOnlineFilter, GoogleMapsCustomersFilters::setIsOnlineFilter);

        this.googleMapsCustomersFilters.getBinder().forField(checkFirstTimeLoginLocationComboBox)
                .bind(GoogleMapsCustomersFilters::getCheckFirstTimeLoginLocationFilter, GoogleMapsCustomersFilters::setCheckFirstTimeLoginLocationFilter);

        this.googleMapsCustomersFilters.getBinder().forField(kycFieldsEnumComboBox)
                .bind(GoogleMapsCustomersFilters::getKycStatusFilter, GoogleMapsCustomersFilters::setKycStatusFilter);

//        this.googleMapsCustomersFilters.getBinder().forField(kycFieldsEnumComboBox)
//                .bind(GoogleMapsCustomersFilters::getKycStatusFilter, GoogleMapsCustomersFilters::setKycStatusFilter);
    }
    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4,
                        ResponsiveStep.LabelsPosition.TOP));

        this.add(customerComboBox,2);
        this.add(isOnlineComboBox ,1);
        this.add(mobileNumber,1);
        this.add(checkFirstTimeLoginLocationComboBox ,1);
        this.add(kycFieldsEnumComboBox, 1);
        this.addClassName("custom-form");

        search = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        search.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");

//        search.addClickListener(e -> {
//            try {
//                this.smslogsFilter.setSentFromDateTime();
//                this.smslogsFilter.setSentToDateTime();
//                if (this.smslogsFilter.binder.isValid())
//                {
//                    if (this.dp != null) {
//                        this.dp.setFilter(this.smslogsFilter);
//                        this.mzGrid.getGrid().getDataProvider().refreshAll();
//                    } else {
//                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
//                        this.mzGrid.getGrid().addSortListener(event -> {
//                            this.dp.refreshAll();
//                        });
//                    }
//                    secLog(UserAction.SEARCH,smslogsFilter);
//                }
//                else{
//                    BinderValidationStatus<SmslogsFilter> validate = this.smslogsFilter.binder.validate();
//                    String errorText = validate.getFieldValidationStatuses()
//                            .stream().filter(BindingValidationStatus::isError)
//                            .map(BindingValidationStatus::getMessage)
//                            .map(Optional::get).distinct()
//                            .collect(Collectors.joining(", "));
//                }
////
//            }catch(Exception ex){
//                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
//            }
//        });
////
//        cancel.addClickListener(e -> {
//            this.googleMapsCustomersFilters.binder.readBean(null);
//        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(search, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions,4);
    }

    private DataProvider getMWCustomers(){
        return (new MWCustomerDataProvider(this.mwCustomerImplementation)).getDataProvider();
    }

    private DataProvider getKycStatusList(){
        return (new CMSKYCStatusDataProvider(this.cmsKycStatusImplementation)).getDataProvider();
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}
