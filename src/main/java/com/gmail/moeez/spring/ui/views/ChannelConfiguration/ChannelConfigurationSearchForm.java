package com.gmail.moeez.spring.ui.views.ChannelConfiguration;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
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

/**
 * Created by Dawood on 3/2/2020.
 */
public class ChannelConfigurationSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(ChannelConfigurationSearchForm.class);

    private ConfigurableFilterDataProvider<ChannelUI,Void, ChannelConfigurationFilter> dp;
    private ChannelConfigurationFilter channelConfigurationFilter = new ChannelConfigurationFilter();

    private MZGrid mzGrid;
    private Integer PageSize = 10;


    private ChannelUIImplementation channelUIImplementation;

    //// Form Elements /////

//    private TextField channelName = new TextField();

    private TextField channelIp = new TextField();
    private TextField port = new TextField();;

    private Button save;
    private Button cancel;

    public ChannelConfigurationSearchForm(ChannelUIImplementation channelUIImplementation,
                                          ConfigurableFilterDataProvider<ChannelUI,Void, ChannelConfigurationFilter> dp) {
        this.mzGrid = new MZGrid();
        this.channelUIImplementation = channelUIImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields(){

//        this.channelName.setPlaceholder(getTranslation("ChannelConfiguration.ChannelName"));
//        this.channelName.addValueChangeListener(event ->{
//            this.channelConfigurationFilter.setChannelNameFilter(event.getValue());
//        });

        this.channelIp.setPlaceholder(getTranslation("ChannelConfiguration.Ip"));
        this.channelIp.setValueChangeMode(ValueChangeMode.EAGER);


        this.channelIp.addValueChangeListener(event ->{
            this.channelConfigurationFilter.setChannelIpFilter(event.getValue());
            cancel.setEnabled(true);


        });

        this.port.setPlaceholder(getTranslation("ChannelConfiguration.Port"));
        this.port.setValueChangeMode(ValueChangeMode.EAGER);

        this.port.addValueChangeListener(event ->{
            this.channelConfigurationFilter.setChannelportFilter(event.getValue());
            cancel.setEnabled(true);
        });

    }

    private void initiateBinder(){

        this.channelConfigurationFilter.binder.forField(channelIp)
                .bind(ChannelConfigurationFilter::getChannelIpFilter, ChannelConfigurationFilter::setChannelIpFilter);

        this.channelConfigurationFilter.binder.forField(port)
                .bind(ChannelConfigurationFilter::getChannelportFilter, ChannelConfigurationFilter::setChannelportFilter);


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

        this.add(channelIp,2);
        this.add(port,2);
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
///////                  Added by Hiba 11 Nov 2022 for logs
                if(channelIp.isEmpty() && port.isEmpty())
                {
                    Logger.info("The ChannelConfigurationSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The ChannelConfigurationSearchForm  page started and search via  channelIP: "  +textGenerator(channelIp.getValue())+ " port: "+textGenerator(port.getValue())+ "\n");

                }
///////



                if (this.channelConfigurationFilter.binder.isValid()) {
                    if(this.dp != null){
                        this.dp.setFilter(this.channelConfigurationFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,channelConfigurationFilter);
                }
                else {
                    BinderValidationStatus<ChannelConfigurationFilter> validate = this.channelConfigurationFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
                Thread.sleep(3000);

            }catch(Exception ex){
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
            ///////        Added by Hiba 11 Nov 2022 for logs
            Logger.info("The reset button is pressed \n");
            //////

            this.channelConfigurationFilter.binder.readBean(null);
            if(this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }

        });

        ///// Button bar  //////

        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions,4);
    }

    private ConfigurableFilterDataProvider<ChannelUI,Void, ChannelConfigurationFilter> getGridDataProvider(){
        DataProvider<ChannelUI, ChannelConfigurationFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<ChannelConfigurationFilter> filter = query.getFilter();

                            List<ChannelUI> channelDataList =
                                    this.channelUIImplementation.findAllChannelConfigurationUI(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getChannelIpFilter()).orElse(null),
                                            filter.map(f -> f.getChannelportFilter()).orElse(null)
                                            );

                            this.mzGrid.updateGrid(channelDataList);
                            return channelDataList.stream();
                        },

                        query -> {
                            Optional<ChannelConfigurationFilter> filter = query.getFilter();
                            return this.channelUIImplementation.countAllChannelConfigurationUI(
                                    filter.map(f -> f.getChannelIpFilter()).orElse(null),
                                    filter.map(f -> f.getChannelportFilter()).orElse(null)

                                    );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.channelConfigurationFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }


    public ConfigurableFilterDataProvider<ChannelUI, Void, ChannelConfigurationFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<ChannelUI, Void, ChannelConfigurationFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }

}
