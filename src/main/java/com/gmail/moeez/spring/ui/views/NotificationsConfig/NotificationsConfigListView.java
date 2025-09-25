package com.gmail.moeez.spring.ui.views.NotificationsConfig;

import com.gmail.moeez.spring.Backend.Models.Currency;
import com.gmail.moeez.spring.Backend.Models.ForexRates.ForexRates;
import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsLogs;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CountryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ForexRatesImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.NotificationsConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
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
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.TabsVariant;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.data.renderer.ComponentRenderer;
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

/**
 * Created by Dawood on 4/1/2020.
 */
@Route(value="notificationsconfig", layout = MainLayout.class)
public class NotificationsConfigListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(NotificationsConfigListView.class);
    private Notification notification = new Notification();

    private NotificationsConfigSearchForm notificationsConfigSearchForm;

    @Autowired
    private NotificationsConfigImplementation notificationsConfigImplementation;
    private ConfigurableFilterDataProvider<NotificationsConfig, Void, NotificationsConfigFilter> dp;
    private MZGrid mzGrid;
    private PaginatedGrid<NotificationsConfig> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab AddRecord;
    private Tab edit;
    private Tab details;
    private Tab delete;
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;
    private NotificationsConfig selectedNotificationsConfig;

    public NotificationsConfigListView(NotificationsConfigImplementation notificationsConfigImplementation){
        this.notificationsConfigImplementation = notificationsConfigImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_NOTIFICATION_CONFIG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Notifications settings Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("NotificationsConfig"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
//            e.printStackTrace();
            Logger.error("Error in attaching view(" + NotificationsConfigListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + NotificationsConfigListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();

        Button AddRecord = UIUtils.createSmallButton("Add Notification");
        AddRecord.setWidth("250");
        AddRecord.addClassName("custom-primary-button");
        AddRecord.addClassName("list-item");
        AddRecord.addClickListener(e -> {
            Logger.info("The ADDNotification Form Started \n");
            showAddRecord();
        });

        AddRecordBox = new FlexBoxLayout(AddRecord);
        AddRecordBox.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        AddRecordBox.setAlignItems(FlexComponent.Alignment.BASELINE);
        AddRecordBox.setPadding(Horizontal.RESPONSIVE_L, Bottom.XS);
        AddRecord.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_NOTIFICATION_CONFIG_CREATE));


        appBar.addComponentAtIndex(1, AddRecordBox);
        return appBar;
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.delete = new Tab(getTranslation("main.Delete"));
        this.delete.addClassNames("tab-bar__heading");
        this.delete.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_NOTIFICATION_CONFIG_DELETE));

        this.edit = new Tab(getTranslation("main.Edit"));
        this.edit.addClassNames("tab-bar__heading");
        this.edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_NOTIFICATION_CONFIG_EDIT));

        this.tabs = new Tabs(this.details, this.edit,this.delete);

//		this.tabs.addClassName("tab-bar__heading");

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                detailsDrawer.setContent(new NotificationsConfigSliderDetails(this.selectedNotificationsConfig));
            } else if (selectedTab.equals(edit)) {
                NotificationsConfigAddEditForm notificationsConfigAddEditForm = new NotificationsConfigAddEditForm(
                        this.selectedNotificationsConfig,this.notificationsConfigImplementation);
                notificationsConfigAddEditForm.setDp(this.notificationsConfigSearchForm.getDp());
                notificationsConfigAddEditForm.setDetailsDrawer(this.detailsDrawer);
                detailsDrawer.setContent(notificationsConfigAddEditForm);
            } else if (selectedTab.equals(delete)){
                NotificationsConfigDeleteForm notificationsConfigDeleteForm = new NotificationsConfigDeleteForm(
                        this.notificationsConfigImplementation,this.selectedNotificationsConfig,this.notificationsConfigSearchForm.getDp(),this.detailsDrawer);
                notificationsConfigDeleteForm.setDetailsDrawer(this.detailsDrawer);
                detailsDrawer.setContent(notificationsConfigDeleteForm);
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("NotificationsConfig"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };


//    private Component showEditRecord(NotificationsConfig notificationsConfig) {
//        this.details.setVisible(true);
//        this.AddRecord.setVisible(true);
//        this.AddRecord.setLabel(getTranslation("main.Edit"));
//        detailsDrawer.show();
////        //Make detail drawer object
//        return new NotificationsConfigAddEditForm(
//                notificationsConfig
//                , this.notificationsConfigImplementation
//                , this.detailsDrawer
//        );
//    }
//
//    private void showAddRecord() {
////        Make detail drawer object
//        detailsDrawer.setContent(new NotificationsConfigAddEditForm(new NotificationsConfig(), this.notificationsConfigImplementation
//                ,this.detailsDrawer));
//        this.details.setVisible(false);
//        this.AddRecord.setVisible(true);
//        this.AddRecord.setLabel(getTranslation("NotificationsConfig"));
//        detailsDrawer.show();
//    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.notificationsConfigSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.notificationsConfigSearchForm = new NotificationsConfigSearchForm(this.notificationsConfigImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.notificationsConfigSearchForm);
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

    private void showDetails(NotificationsConfig notificationsConfig) {
        detailsDrawer.setContent(new NotificationsConfigSliderDetails(notificationsConfig));
        /// Added by Hiba 17 Nov for logs
        log(notificationsConfig);
        ///

        detailsDrawer.show();
        secLog(UserAction.VIEW,notificationsConfig);
    }
    ////// Added by Hiba 17 Nov for logs
    public void log(NotificationsConfig  entity){

        Logger.info("The NotificationSettings Grid selected , Category: "+entity.getCategory()+ "\n");
    }
    /////

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedNotificationsConfig = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_NOTIFICATION_CONFIG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());

            }
        });


        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("NotificationsConfig.CustomerType"));
        Grid.Column customertype = grid.addColumn(NotificationsConfig::getCustomerType)
                .setAutoWidth(true)
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customertype.setKey("customerType");
        customertype.setSortProperty("customerType");
        customertype.setSortable(true).setResizable(true);

        Header notificationsCountHeader = new Header();
        notificationsCountHeader.addClassName("form-header");
        notificationsCountHeader.setText(getTranslation("NotificationsConfig.NotificationsCount"));
        Grid.Column notificationsCount = grid.addColumn(NotificationsConfig::getNotificationCount)
                .setAutoWidth(true)
                .setHeader(notificationsCountHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        notificationsCount.setKey("notificationCount");
        notificationsCount.setSortProperty("notificationCount");
        notificationsCount.setSortable(true).setResizable(true);





        Header CategoryHeader = new Header();
        CategoryHeader.addClassName("form-header");
        CategoryHeader.setText(getTranslation("NotificationsConfig.Category"));
        Grid.Column category = grid.addColumn(NotificationsConfig::getCategory)
                .setAutoWidth(true)
                .setHeader(CategoryHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        category.setKey("category");
        category.setSortProperty("category");
        category.setSortable(true).setResizable(true);

        Header PatternToReplaceHeader = new Header();
        PatternToReplaceHeader.addClassName("form-header");
        PatternToReplaceHeader.setText(getTranslation("NotificationsConfig.PatternToReplace"));
        Grid.Column PatternToReplace = grid.addColumn(NotificationsConfig::getPatternToReplace)
                .setAutoWidth(true)
                .setHeader(PatternToReplaceHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        PatternToReplace.setKey("patternToReplace");
        PatternToReplace.setSortProperty("patternToReplace");
        PatternToReplace.setSortable(true).setResizable(true);

        Header PatternReplacedByHeader = new Header();
        PatternReplacedByHeader.addClassName("form-header");
        PatternReplacedByHeader.setText(getTranslation("NotificationsConfig.PatternReplacedBy"));
        Grid.Column PatternReplacedBy = grid.addColumn(NotificationsConfig::getPatternReplacedBy)
                .setAutoWidth(true)
                .setHeader(PatternReplacedByHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        PatternReplacedBy.setKey("patternReplacedBy");
        PatternReplacedBy.setSortProperty("patternReplacedBy");
        PatternReplacedBy.setSortable(true).setResizable(true);


        return grid;
    }

    private void showAddRecord(){
        NotificationsConfigAddEditForm notificationsConfigAddEditForm = new NotificationsConfigAddEditForm(
                new NotificationsConfig(), this.notificationsConfigImplementation);
        notificationsConfigAddEditForm.setDp(this.notificationsConfigSearchForm.getDp());
        notificationsConfigAddEditForm.setDetailsDrawer(this.detailsDrawer);

        this.details.setVisible(false);
        this.edit.setLabel(getTranslation("NotificationsConfig"));
        detailsDrawer.setContent(notificationsConfigAddEditForm);
        detailsDrawer.show();
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(NotificationsConfigListView) \n");

            List<NotificationsConfig> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("NotificationsConfig.CustomerType"),
                    getTranslation("NotificationsConfig.NotificationsCount"),
                    getTranslation("NotificationsConfig.Category"),
                    getTranslation("NotificationsConfig.PatternToReplace"),
                    getTranslation("NotificationsConfig.PatternReplacedBy"),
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

            for (NotificationsConfig notificationsConfig : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(notificationsConfig.getCustomerType() != null  ? notificationsConfig.getCustomerType() : "");
                row.createCell(index++).setCellValue(notificationsConfig.getNotificationCount() != null  ? notificationsConfig.getNotificationCount() : "");
                row.createCell(index++).setCellValue(notificationsConfig.getCategory() != null  ? notificationsConfig.getCategory() : "");
                row.createCell(index++).setCellValue(notificationsConfig.getPatternToReplace() != null  ? notificationsConfig.getPatternToReplace() : "");
                row.createCell(index++).setCellValue(notificationsConfig.getPatternReplacedBy() != null  ? notificationsConfig.getPatternReplacedBy() : "");
            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("grid.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(NotificationsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(NotificationsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(NotificationsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private byte[] convertToByteArray(XSSFWorkbook workbook) throws Exception{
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

}

