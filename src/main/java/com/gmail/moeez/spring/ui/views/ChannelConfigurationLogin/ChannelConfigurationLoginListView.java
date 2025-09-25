package com.gmail.moeez.spring.ui.views.ChannelConfigurationLogin;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelLogging;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Channel.ChannelLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.InputStreamFactory;
import com.vaadin.flow.server.StreamRegistration;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.*;
import java.util.List;
import java.util.stream.Collectors;


@Route(value="channelconfigurationlogin", layout = MainLayout.class)
public class ChannelConfigurationLoginListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(ChannelConfigurationLoginListView.class);
    private Notification notification = new Notification();
    private ChannelConfigurationLoginSearchForm channelConfigurationLoginSearchForm;
    private ConfigurableFilterDataProvider<ChannelLogging, Void, ChannelConfigurationLoginFilter> dp;

//    @Autowired
//    private ChannelUIImplementation channelUIImplementation;

    @Autowired
    private ChannelLoggingImplementation channelLoggingImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<ChannelLogging> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab edit;
    private Tab details;

    public ChannelConfigurationLoginListView(ChannelLoggingImplementation channelLoggingImplementation){
        this.channelLoggingImplementation = channelLoggingImplementation;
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
        Logger.info("Channel Configuration Login Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("ChannelConfigurationLogin"));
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
            Logger.error("Error in detaching view(" + ChannelConfigurationLoginListView.class + "): \n" + e.getLocalizedMessage());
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

        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("ChannelConfigurationLogin"));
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
        this.channelConfigurationLoginSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.channelConfigurationLoginSearchForm = new ChannelConfigurationLoginSearchForm(this.channelLoggingImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.channelConfigurationLoginSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            makeExcelFile();

            this.mzGrid.DownloadExcelFileButton.setEnabled(true);
        });
        return this.mzGrid;
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        ////

//        Header channelNameHeader = new Header();
//        channelNameHeader.addClassName("form-header");
//        channelNameHeader.setText(getTranslation("ChannelConfiguration.ChannelName"));
//        Grid.Column channelName = this.grid.addColumn(ChannelLogging::getChannelName)
//                .setAutoWidth(true)
//                .setHeader(channelNameHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.START);
//        channelName.setKey("channelName");
//        channelName.setSortProperty("channelName").setSortable(true).setResizable(true);


        ///

        Header channelNewIpHeader = new Header();
        channelNewIpHeader.addClassName("form-header");
        channelNewIpHeader.setText(getTranslation("ChannelConfiguration.NewIp"));
        Grid.Column channelNewIp = grid.addColumn(ChannelLogging::getNewIp)
                .setAutoWidth(true)
                .setHeader(channelNewIpHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelNewIp.setKey("newIp");
        channelNewIp.setSortProperty("newIp");
        channelNewIp.setSortable(true).setResizable(true);

        ///

        Header channelNewPortHeader = new Header();
        channelNewPortHeader.addClassName("form-header");
        channelNewPortHeader.setText(getTranslation("ChannelConfigurationLogin.NewPort"));
        Grid.Column channelNewPort = grid.addColumn(ChannelLogging::getNewPort)
                .setAutoWidth(true)
                .setHeader(channelNewPortHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelNewPort.setKey("newPort");
        channelNewPort.setSortProperty("newPort");
        channelNewPort.setSortable(true).setResizable(true);

        ///

        Header channelOldIpHeader = new Header();
        channelOldIpHeader.addClassName("form-header");
        channelOldIpHeader.setText(getTranslation("ChannelConfiguration.OldIp"));
        Grid.Column channelOldIp = grid.addColumn(ChannelLogging::getOldIp)
                .setAutoWidth(true)
                .setHeader(channelOldIpHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelOldIp.setKey("oldIp");
        channelOldIp.setSortProperty("oldIp");
        channelOldIp.setSortable(true).setResizable(true);

        ///

        Header channelOldPortHeader = new Header();
        channelOldPortHeader.addClassName("form-header");
        channelOldPortHeader.setText(getTranslation("ChannelConfigurationLogin.OldPort"));
        Grid.Column channelOldPort = grid.addColumn(ChannelLogging::getOldPort)
                .setAutoWidth(true)
                .setHeader(channelOldPortHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelOldPort.setKey("oldPort");
        channelOldPort.setSortProperty("oldPort");
        channelOldPort.setSortable(true).setResizable(true);

        ///

        Header channelUserNameHeader = new Header();
        channelUserNameHeader.addClassName("form-header");
        channelUserNameHeader.setText(getTranslation("ChannelConfigurationLogin.UserName"));
        Grid.Column channelUserName = grid.addColumn(channelLogging -> channelLogging.getUpdateByUser() != null ? channelLogging.getUpdateByUser().getUsername() : "NA")
                //Grid.Column channelUserName = grid.addColumn(ChannelLogging::getUserName)
                .setAutoWidth(true)
                .setHeader(channelUserNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelUserName.setKey("update_user");
        channelUserName.setSortProperty("update_user");
        channelUserName.setSortable(true).setResizable(true);

        ///

        Header channelUpdateDateTimeHeader = new Header();
        channelUpdateDateTimeHeader.addClassName("form-header");
        channelUpdateDateTimeHeader.setText(getTranslation("ChannelConfiguration.UpdateDateTime"));
        Grid.Column channelUpdateDateTime = grid.addColumn(ChannelLogging::getUpdateDateTime)
                .setAutoWidth(true)
                .setHeader(channelUpdateDateTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelUpdateDateTime.setKey("updateDateTime");
        channelUpdateDateTime.setSortProperty("updateDateTime");
        channelUpdateDateTime.setSortable(true).setResizable(true);

        ///
        Header channelIdHeader = new Header();
        channelIdHeader.addClassName("form-header");
        channelIdHeader.setText(getTranslation("ChannelConfiguration.ChannelID"));
        Grid.Column channelId = grid.addColumn(ChannelLogging::getChannelId)
                .setAutoWidth(true)
                .setHeader(channelIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelId.setKey("channelId");
        channelId.setSortProperty("channelId");
        channelId.setSortable(true).setResizable(true);
        ///

//        Header channelNetworkTypeHeader = new Header();
//        channelNetworkTypeHeader.addClassName("form-header");
//        channelNetworkTypeHeader.setText(getTranslation("ChannelConfiguration.NetworkType"));
//        Grid.Column channelNetworkType= grid.addColumn(ChannelLogging::getNetworkType)
//                .setAutoWidth(true)
//                .setHeader(channelNetworkTypeHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.START);
//        channelNetworkType.setKey("networkType");
//        channelNetworkType.setSortProperty("networkType");
//        channelNetworkType.setSortable(true).setResizable(true);

        ////

//        Header protocolNameHeader = new Header();
//        protocolNameHeader.addClassName("form-header");
//        protocolNameHeader.setText(getTranslation("ChannelConfiguration.ProtocolName"));
//        Grid.Column protocolName= grid.addColumn(ChannelLogging::getProtocolName)
//                .setAutoWidth(true)
//                .setHeader(protocolNameHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.START);
//        protocolName.setKey("protocolName");
//        protocolName.setSortProperty("protocolName");
//        protocolName.setSortable(true).setResizable(true);
//
//        Header viewHeader = new Header();
//        viewHeader.addClassName("form-header");
//        viewHeader.setText(getTranslation("ChannelConfiguration.View"));
//        Grid.Column view = this.grid.addColumn(new ComponentRenderer<>(this::makeViewIcon))
//                .setAutoWidth(true)
//                .setHeader(viewHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        view.setWidth("100px");
//        view.setKey("view").setResizable(true);
//        view.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_CHANNELS_CONFIGURATION_EDIT));
//
//        Header editHeader = new Header();
//        editHeader.addClassName("form-header");
//        editHeader.setText(getTranslation("main.Modify"));
//        Grid.Column edit = this.grid.addColumn(new ComponentRenderer<>(this::makeEditIcon))
//                .setAutoWidth(true)
//                .setHeader(editHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        edit.setWidth("100px");
//        edit.setKey("edit").setResizable(true);
//        edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_CHANNELS_CONFIGURATION_EDIT));



        return grid;
    }



    //////////
    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(ChannelConfigurationLoginListView) \n");

            List<ChannelLogging> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("ChannelConfiguration.NewIp"),
                    getTranslation("ChannelConfigurationLogin.NewPort"),
                    getTranslation("ChannelConfiguration.OldIp"),
                    getTranslation("ChannelConfigurationLogin.OldPort"),
                    getTranslation("ChannelConfigurationLogin.UserName"),
                    getTranslation("ChannelConfiguration.UpdateDateTime"),
                    getTranslation("ChannelConfiguration.ChannelID"),
            };


            int rowNum = 0;
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerFont);

            // Create a Row

            Row headerRow = sheet.createRow(0);

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
                Cell cell = headerRow.createCell(initializer);
                cell.setCellValue(columns[initializer]);
                cell.setCellStyle(headerCellStyle);
            }

            for (ChannelLogging entity : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(entity.getNewIp() != null ? entity.getNewIp() : "NA");
                row.createCell(index++).setCellValue(entity.getNewPort() != null ? entity.getNewPort() : "NA");
                row.createCell(index++).setCellValue(entity.getOldIp() != null ? entity.getOldIp() : "NA");
                row.createCell(index++).setCellValue(entity.getOldPort() != null ? entity.getOldPort() : "NA");
                row.createCell(index++).setCellValue(entity.getUpdateByUser()!= null ?   entity.getUpdateByUser().getUsername(): "NA");
                row.createCell(index++).setCellValue(entity.getUpdateDateTime()!= null ?   entity.getUpdateDateTime(): "NA");
                row.createCell(index++).setCellValue(entity.getChannelId()!= null ?   entity.getChannelId(): "NA");

            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("grid.xlsx", new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        } catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(ChannelConfigurationLoginListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(ChannelConfigurationLoginListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(ChannelConfigurationLoginListView): \n" + ExceptionUtils.getStackTrace(e));
        }
    }


    private byte[] convertToByteArray(XSSFWorkbook workbook) throws Exception {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            workbook.write(bos);
        }
        //Very important , never remove or never not use
        finally {
            bos.close();
        }
        return bos.toByteArray();
    }

    /////////


//    private Component makeViewIcon(ChannelLogging entity) {
//        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.SEARCH);
//        UIUtils.setTextColor("var(--default-primary-color)", button);
//        button.addClickListener(event -> {
//            showViewRecord(entity);
//        });
//
//        ListItem item = new ListItem("", button);
//        item.setPadding(Vertical.XS);
//        item.setSpacing(Right.M);
//        return item;
//    }

//    private void showViewRecord(ChannelLogging entity) {
//
//        secLog(UserAction.EDIT, entity);
//
//        this.details.setVisible(false);
//        this.edit.setVisible(true);
//
////        ChannelConfigurationLoginSliderDetails channelConfigurationLoginSliderDetails = new ChannelConfigurationLoginSliderDetails(
////                entity, this.channelUIImplementation,this.channelLoggingImplementation);
////
////        detailsDrawer.setContent(channelConfigurationLoginSliderDetails);
//        detailsDrawer.show();
//    }

//    private Component makeEditIcon(ChannelLogging entity) {
//        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.EDIT);
//        UIUtils.setTextColor("var(--default-primary-color)", button);
//        button.addClickListener(event -> {
//            showEditRecord(entity);
//        });
//
//        ListItem item = new ListItem("", button);
//        item.setPadding(Vertical.XS);
//        item.setSpacing(Right.M);
//        return item;
//    }

//    private void showEditRecord(ChannelLogging entity) {
//
//        secLog(UserAction.EDIT, entity);
//
//        this.edit.setVisible(false);
//        this.details.setVisible(true);
//
////        ChannelConfigEditForm channelConfigEditForm = new ChannelConfigEditForm(
////                entity, this.channelUIImplementation,this.channelLoggingImplementation);
////
////        channelConfigEditForm.setDp(this.channelConfigurationLoginSearchForm.getDp());
////        channelConfigEditForm.setDetailsDrawer(this.detailsDrawer);
////        detailsDrawer.setContent(channelConfigEditForm);
//        detailsDrawer.show();
//    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}
