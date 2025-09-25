package com.gmail.moeez.spring.ui.views.AdvertisementConfig;

import com.gmail.moeez.spring.Backend.Models.AdvertisementConfiguration.AdvertisementConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.AdvertisementConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.SMSConfiguration.SMSConfigFilter;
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

/**
 * Created by Dawood on 4/3/2020.
 */
public class AdvertisementConfigSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(AdvertisementConfigSearchForm.class);

    private AdvertisementConfigFilter advertisementConfigFilter = new AdvertisementConfigFilter();
    private ConfigurableFilterDataProvider<AdvertisementConfig, Void, AdvertisementConfigFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private AdvertisementConfigImplementation advertisementConfigImplementation;


    //Form Elements
    private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>();

    private Button search;
    private Button cancel;


    public AdvertisementConfigSearchForm(AdvertisementConfigImplementation advertisementConfigImplementation,
                                         ConfigurableFilterDataProvider<AdvertisementConfig,Void, AdvertisementConfigFilter> dp) {
        this.mzGrid = new MZGrid();
        this.advertisementConfigImplementation =advertisementConfigImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("AdvertisementConfig.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.advertisementConfigFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
        this.advertisementConfigFilter.getBinder().forField(customerTypeEnumComboBox)
                .bind(AdvertisementConfigFilter::getCustomerTypeEnumFilter, AdvertisementConfigFilter::setCustomerTypeEnumFilter);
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

        this.add(customerTypeEnumComboBox, 1);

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
                if(customerTypeEnumComboBox.isEmpty())
                {
                    Logger.info("The AdvertisementConfigSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The  AdvertisementConfigSearchForm page started and search via Customer Type: " + customerTypeEnumComboBox.getValue() + "\n");


                }
///////
                if(this.advertisementConfigFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.advertisementConfigFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,advertisementConfigFilter);
                } else {
                    BinderValidationStatus<AdvertisementConfigFilter> validate = this.advertisementConfigFilter.binder.validate();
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

            this.advertisementConfigFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<AdvertisementConfig, Void, AdvertisementConfigFilter> getGridDataProvider() {
        DataProvider<AdvertisementConfig, AdvertisementConfigFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<AdvertisementConfigFilter> filter = query.getFilter();
                            List<AdvertisementConfig> advertisementConfigList =
                                    this.advertisementConfigImplementation.findAllAdvertisementConfig(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null)
                                    );
                            this.mzGrid.updateGrid(advertisementConfigList);
                            return advertisementConfigList.stream();
                        },

                        query -> {
                            Optional<AdvertisementConfigFilter> filter = query.getFilter();
                            return this.advertisementConfigImplementation.countAll(
                                    filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.advertisementConfigFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<AdvertisementConfig, Void, AdvertisementConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<AdvertisementConfig, Void, AdvertisementConfigFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}
