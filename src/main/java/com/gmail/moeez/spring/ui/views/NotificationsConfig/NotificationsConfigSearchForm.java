package com.gmail.moeez.spring.ui.views.NotificationsConfig;

import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.NotificationsConfigImplementation;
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
 * Created by Dawood on 4/1/2020.
 */
public class NotificationsConfigSearchForm  extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(NotificationsConfigSearchForm.class);

    private NotificationsConfigFilter notificationsConfigFilter = new NotificationsConfigFilter();
    private ConfigurableFilterDataProvider<NotificationsConfig, Void, NotificationsConfigFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private NotificationsConfigImplementation notificationsConfigImplementation;


    //Form Elements
    private ComboBox<EnumCaptions.CustomerTypeEnum> customerTypeEnumComboBox = new ComboBox<>();

    private Button search;
    private Button cancel;




    public NotificationsConfigSearchForm(NotificationsConfigImplementation notificationsConfigImplementation,
                                         ConfigurableFilterDataProvider<NotificationsConfig, Void, NotificationsConfigFilter> dp) {
        this.mzGrid = new MZGrid();
        this.notificationsConfigImplementation = notificationsConfigImplementation;
        this.dp = dp;
        initiateFormFields();
        initiateBinder();
        initiateForm();


    }

    private void initiateFormFields() {
        customerTypeEnumComboBox.setItems(EnumCaptions.CustomerTypeEnum.listOfValues());
        customerTypeEnumComboBox.setItemLabelGenerator(customerTypeEnum -> getTranslation(customerTypeEnum.getName()));
        customerTypeEnumComboBox.setClearButtonVisible(true);
        customerTypeEnumComboBox.setPlaceholder(getTranslation("NotificationsConfig.CustomerType"));
        customerTypeEnumComboBox.addValueChangeListener(event -> {
            this.notificationsConfigFilter.setCustomerTypeEnumFilter(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder() {
        this.notificationsConfigFilter.getBinder().forField(customerTypeEnumComboBox)
                .bind(NotificationsConfigFilter::getCustomerTypeEnumFilter, NotificationsConfigFilter::setCustomerTypeEnumFilter);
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
//        search.addClassName("custom-primary-button");
        cancel = UIUtils.createContrastPrimaryButton(getTranslation("main.Reset"));
//        cancel.addClassName("custom-secondary-button");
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
                    Logger.info("The NotificationsSettingsSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The  NotificationsSettingsSearchForm page started and search via Customer Type: " + customerTypeEnumComboBox.getValue() + "\n");


                }
///////
                if(this.notificationsConfigFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.notificationsConfigFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,notificationsConfigFilter);
                } else {
                    BinderValidationStatus<NotificationsConfigFilter> validate = this.notificationsConfigFilter.binder.validate();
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
            this.notificationsConfigFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<NotificationsConfig, Void, NotificationsConfigFilter> getGridDataProvider() {
        DataProvider<NotificationsConfig, NotificationsConfigFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<NotificationsConfigFilter> filter = query.getFilter();
                            List<NotificationsConfig> notificationsConfigList =
                                    this.notificationsConfigImplementation.findAllNotificationConfigs(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null)
                                    );
                            this.mzGrid.updateGrid(notificationsConfigList);
                            return notificationsConfigList.stream();
                        },

                        query -> {
                            Optional<NotificationsConfigFilter> filter = query.getFilter();
                            return this.notificationsConfigImplementation.countAll(
                                    filter.map(f -> f.getCustomerTypeEnumFilter() != null ? f.getCustomerTypeEnumFilter().getKey().toString() : null).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.notificationsConfigFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<NotificationsConfig, Void,NotificationsConfigFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<NotificationsConfig, Void, NotificationsConfigFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}
