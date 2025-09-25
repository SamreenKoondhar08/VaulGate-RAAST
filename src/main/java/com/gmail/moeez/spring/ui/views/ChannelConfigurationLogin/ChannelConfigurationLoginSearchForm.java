package com.gmail.moeez.spring.ui.views.ChannelConfigurationLogin;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelLogging;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Channel.ChannelLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.ChannelConfigurationLogin.ChannelConfigurationLoginFilter;
import com.gmail.moeez.spring.ui.views.ChannelConfigurationLogin.ChannelConfigurationLoginSearchForm;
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



public class ChannelConfigurationLoginSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(ChannelConfigurationLoginSearchForm.class);

    private ConfigurableFilterDataProvider<ChannelLogging, Void, ChannelConfigurationLoginFilter> dp;
    private ChannelConfigurationLoginFilter channelConfigurationLoginFilter = new ChannelConfigurationLoginFilter();

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private ChannelLoggingImplementation channelLoggingImplementation;

    //private ChannelUIImplementation channelUIImplementation;

    //// Form Elements /////

//    private TextField channelName = new TextField();

    private TextField channelIp = new TextField();
    private TextField port = new TextField();;

    private Button save;
    private Button cancel;

    public ChannelConfigurationLoginSearchForm(ChannelLoggingImplementation channelLoggingImplementation,
                                               ConfigurableFilterDataProvider<ChannelLogging, Void, ChannelConfigurationLoginFilter> dp) {
        this.mzGrid = new MZGrid();
        this.channelLoggingImplementation = channelLoggingImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields(){

//        this.channelName.setPlaceholder(getTranslation("ChannelConfiguration.ChannelName"));
//        this.channelName.addValueChangeListener(event ->{
//            this.channelConfigurationLoginFilter.setChannelNameFilter(event.getValue());
//        });

        this.channelIp.setPlaceholder(getTranslation("ChannelConfiguration.Ip"));
        this.channelIp.setValueChangeMode(ValueChangeMode.EAGER);

        this.channelIp.addValueChangeListener(event ->{
            this.channelConfigurationLoginFilter.setChannelIpFilter(event.getValue());
            cancel.setEnabled(true);
        });

        this.port.setPlaceholder(getTranslation("ChannelConfiguration.Port"));
        this.port.setValueChangeMode(ValueChangeMode.EAGER);

        this.port.addValueChangeListener(event ->{
            this.channelConfigurationLoginFilter.setChannelportFilter(event.getValue());
            cancel.setEnabled(true);
        });

    }

    private void initiateBinder(){

        this.channelConfigurationLoginFilter.binder.forField(channelIp)
                .bind(ChannelConfigurationLoginFilter::getChannelIpFilter, ChannelConfigurationLoginFilter::setChannelIpFilter);

        this.channelConfigurationLoginFilter.binder.forField(port)
                .bind(ChannelConfigurationLoginFilter::getChannelportFilter, ChannelConfigurationLoginFilter::setChannelportFilter);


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
                    Logger.info("The ChannelConfigurationLoginSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The ChannelConfigurationLoginSearchForm  page started and search via  channelIP: "  +textGenerator(channelIp.getValue())+ " port: "+textGenerator(port.getValue())+ "\n");

                }
///////
                if (this.channelConfigurationLoginFilter.binder.isValid()) {
                    if(this.dp != null){
                        this.dp.setFilter(this.channelConfigurationLoginFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }
                    else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,channelConfigurationLoginFilter);
                }
                else {
                    BinderValidationStatus<ChannelConfigurationLoginFilter> validate = this.channelConfigurationLoginFilter.binder.validate();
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

            this.channelConfigurationLoginFilter.binder.readBean(null);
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

    private ConfigurableFilterDataProvider<ChannelLogging,Void, ChannelConfigurationLoginFilter> getGridDataProvider(){
        DataProvider<ChannelLogging,ChannelConfigurationLoginFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<ChannelConfigurationLoginFilter> filter = query.getFilter();

                            List<ChannelLogging> channelDataList =
                                    this.channelLoggingImplementation.findAllChannelConfigurationLogging(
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
                            Optional<ChannelConfigurationLoginFilter> filter = query.getFilter();
                            return this.channelLoggingImplementation.countAllChannelConfigurationLogging(
                                    filter.map(f -> f.getChannelIpFilter()).orElse(null),
                                    filter.map(f -> f.getChannelportFilter()).orElse(null)

                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.channelConfigurationLoginFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }


    public ConfigurableFilterDataProvider<ChannelLogging, Void, ChannelConfigurationLoginFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<ChannelLogging, Void, ChannelConfigurationLoginFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }
}
