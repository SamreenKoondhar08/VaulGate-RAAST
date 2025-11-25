package com.gmail.moeez.spring.ui.views.ChannelConfiguration;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Channel.ChannelLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Right;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.beans.factory.annotation.Autowired;


/**
 * Created by Dawood on 3/2/2020.
 **/


@Route(value="channelconfiguration", layout = MainLayout.class)
public class ChannelConfigurationListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(ChannelConfigurationListView.class);
    private Notification notification = new Notification();
    private ChannelConfigurationSearchForm channelConfigurationSearchForm;
    private ConfigurableFilterDataProvider<ChannelUI,Void, ChannelConfigurationFilter> dp;

    @Autowired
    private ChannelUIImplementation channelUIImplementation;

    @Autowired
    private ChannelLoggingImplementation channelLoggingImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<ChannelUI> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private ChannelUI selectedEntity;

    private Tabs tabs;
    private Tab edit;
    private Tab details;

    public ChannelConfigurationListView(ChannelUIImplementation channelUIImplementation){
        this.channelUIImplementation = channelUIImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_CHANNELS_CONFIGURATION_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Channel Configuration Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("ChannelConfiguration"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + ChannelConfigurationListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }


    private DetailsDrawer createDetailsDrawer() {

        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.edit = new Tab(getTranslation("main.Edit"));
        this.edit.addClassNames("tab-bar__heading");

        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("ChannelConfiguration"));
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.channelConfigurationSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.channelConfigurationSearchForm = new ChannelConfigurationSearchForm(this.channelUIImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.channelConfigurationSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);


        this.mzGrid.setExcelFileName(getTranslation("channelConfiguration"));
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File for Download \n");
            this.mzGrid.DownloadExcelFileButton.setEnabled(true);
        });

        return this.mzGrid;
    }


//    //// Added by Hiba 17 Nov for logs
//    private void log(ChannelUI entity) {
//
//
//        Logger.info("The SecurityQuestions Grid selected , Description: "+entity.getChannelName());
//
//    }
//////
    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);
//        /// Added by Hiba 17 Nov for logs
//        this.grid.addItemClickListener(e -> {
//            this.selectedEntity = e.getItem();
//
//            if(UserSessionUtility.checkUserHasPermission(Access.VDN_SECURITY_QUESTIONS_VIEW)) {
//                setViewDetails(createDetailsDrawer());
//                log(e.getItem());
//
//            }
//        });
//        ////

        Header channelNameHeader = new Header();
        channelNameHeader.addClassName("form-header");
        channelNameHeader.setText(getTranslation("ChannelConfiguration.ChannelName"));
        Grid.Column channelName = this.grid.addColumn(ChannelUI::getChannelName)
                .setAutoWidth(true)
                .setHeader(channelNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelName.setKey("channelName");
        channelName.setSortProperty("channelName").setSortable(true).setResizable(true);

        Header channelIpHeader = new Header();
        channelIpHeader.addClassName("form-header");
        channelIpHeader.setText(getTranslation("ChannelConfiguration.Ip"));
        Grid.Column channelIp = grid.addColumn(ChannelUI::getIp)
                .setAutoWidth(true)
                .setHeader(channelIpHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelIp.setKey("ip");
        channelIp.setSortProperty("ip");
        channelIp.setSortable(true).setResizable(true);

        Header channelPortHeader = new Header();
        channelPortHeader.addClassName("form-header");
        channelPortHeader.setText(getTranslation("ChannelConfiguration.Port"));
        Grid.Column channelPort = grid.addColumn(ChannelUI::getPort)
                .setAutoWidth(true)
                .setHeader(channelPortHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelPort.setKey("port");
        channelPort.setSortProperty("port");
        channelPort.setSortable(true).setResizable(true);

        Header channelNetworkTypeHeader = new Header();
        channelNetworkTypeHeader.addClassName("form-header");
        channelNetworkTypeHeader.setText(getTranslation("ChannelConfiguration.NetworkType"));
        Grid.Column channelNetworkType= grid.addColumn(ChannelUI::getNetworkType)
                .setAutoWidth(true)
                .setHeader(channelNetworkTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelNetworkType.setKey("networkType");
        channelNetworkType.setSortProperty("networkType");
        channelNetworkType.setSortable(true).setResizable(true);

        Header protocolNameHeader = new Header();
        protocolNameHeader.addClassName("form-header");
        protocolNameHeader.setText(getTranslation("ChannelConfiguration.ProtocolName"));
        Grid.Column protocolName= grid.addColumn(ChannelUI::getProtocolName)
                .setAutoWidth(true)
                .setHeader(protocolNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        protocolName.setKey("protocolName");
        protocolName.setSortProperty("protocolName");
        protocolName.setSortable(true).setResizable(true);

        Header viewHeader = new Header();
        viewHeader.addClassName("form-header");
        viewHeader.setText(getTranslation("ChannelConfiguration.View"));
        Grid.Column view = this.grid.addColumn(new ComponentRenderer<>(this::makeViewIcon))
                .setAutoWidth(true)
                .setHeader(viewHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        view.setWidth("100px");
        view.setKey("view").setResizable(true);
        view.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_CHANNELS_CONFIGURATION_EDIT));


        Header editHeader = new Header();
        editHeader.addClassName("form-header");
        editHeader.setText(getTranslation("main.Modify"));
        Grid.Column edit = this.grid.addColumn(new ComponentRenderer<>(this::makeEditIcon))
                .setAutoWidth(true)
                .setHeader(editHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        edit.setWidth("100px");
        edit.setKey("edit").setResizable(true);
        edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_CHANNELS_CONFIGURATION_EDIT));



        return grid;
    }

    private Component makeViewIcon(ChannelUI entity) {
        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.SEARCH);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            Logger.info("The Channel Configuration Details Slider Started \n");
            showViewRecord(entity);
        });

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    private void showViewRecord(ChannelUI entity) {

        secLog(UserAction.EDIT, entity);

        this.details.setVisible(false);
        this.edit.setVisible(true);

        ChannelConfigurationSliderDetails channelConfigurationSliderDetails = new ChannelConfigurationSliderDetails(
                entity, this.channelUIImplementation,this.channelLoggingImplementation);

        detailsDrawer.setContent(channelConfigurationSliderDetails);

        detailsDrawer.show();
    }





    private Component makeEditIcon(ChannelUI entity) {
        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.EDIT);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            Logger.info("The EditForm Started \n");
            showEditRecord(entity);
        });

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    private void showEditRecord(ChannelUI entity) {

        secLog(UserAction.EDIT, entity);

        this.edit.setVisible(false);
        this.details.setVisible(true);

        ChannelConfigEditForm channelConfigEditForm = new ChannelConfigEditForm(
                entity, this.channelUIImplementation,this.channelLoggingImplementation);

        channelConfigEditForm.setDp(this.channelConfigurationSearchForm.getDp());
        channelConfigEditForm.setDetailsDrawer(this.detailsDrawer);
        detailsDrawer.setContent(channelConfigEditForm);
        detailsDrawer.show();
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}
