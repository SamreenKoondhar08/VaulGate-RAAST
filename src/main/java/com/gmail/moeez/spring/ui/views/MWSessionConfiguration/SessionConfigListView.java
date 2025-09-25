package com.gmail.moeez.spring.ui.views.MWSessionConfiguration;

import com.gmail.moeez.spring.Backend.Models.MWSessionConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SessionConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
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
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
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

/**
 * Created by Fatima on 17/6/2025.
 */
@Route(value="sessionconfig", layout = MainLayout.class)
public class SessionConfigListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(SessionConfigListView.class);
    private Notification notification = new Notification();
    private SessionConfigSearchForm sessionConfigSearchForm;

    @Autowired
    private SessionConfigImplementation sessionConfigImplementation;

    @Autowired
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    private ConfigurableFilterDataProvider<MWSessionConfig, Void, SessionConfigFilter> dp;
    private MZGrid mzGrid;
    private PaginatedGrid<MWSessionConfig> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab AddRecord;
    private Tab edit;
    private Tab details;
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;
    private MWSessionConfig selectedSessionConfig;

    public SessionConfigListView(SessionConfigImplementation sessionConfigImplementation){
        this.sessionConfigImplementation = sessionConfigImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_SESSION_CONFIG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Session Config Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("SessionConfig"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
            Logger.error("Error in attaching view(" + SessionConfigListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + SessionConfigListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();
        return appBar;
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.sessionConfigSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.sessionConfigSearchForm = new SessionConfigSearchForm(this.sessionConfigImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.sessionConfigSearchForm);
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

    public void log(MWSessionConfig entity){
        Logger.info("The Session Configuration Grid selected, ID: " + entity.getId() +
                ", Customer Type: " + entity.getCustomerType() + "\n");
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);


        // Customer Type Column
        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("SessionConfig.CustomerType"));
        Grid.Column customerType = grid.addColumn(sessionConfig ->
                        sessionConfig.getCustomerType() != null ?
                                EnumCaptions.CustomerTypeEnum.valueOfKey(sessionConfig.getCustomerType()) : "NA")
                .setAutoWidth(true)
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customerType.setKey("customerType");
        customerType.setSortProperty("customerType");
        customerType.setSortable(true).setResizable(true);

        // Session Time Min Column
        Header sessionTimeMinHeader = new Header();
        sessionTimeMinHeader.addClassName("form-header");
        sessionTimeMinHeader.setText(getTranslation("SessionConfig.SessionTimeMin"));
        Grid.Column sessionTimeMin = grid.addColumn(sessionConfig ->
                        sessionConfig.getSessionTimeMin() != null ? sessionConfig.getSessionTimeMin() : "NA")
                .setAutoWidth(true)
                .setHeader(sessionTimeMinHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        sessionTimeMin.setKey("sessionTimeMin");
        sessionTimeMin.setSortProperty("sessionTimeMin");
        sessionTimeMin.setSortable(true).setResizable(true);

        // Idle Time Min Column
        Header idleTimeMinHeader = new Header();
        idleTimeMinHeader.addClassName("form-header");
        idleTimeMinHeader.setText(getTranslation("SessionConfig.IdleTimeMin"));
        Grid.Column idleTimeMin = grid.addColumn(sessionConfig ->
                        sessionConfig.getIdleTimeMin() != null ? sessionConfig.getIdleTimeMin() : "NA")
                .setAutoWidth(true)
                .setHeader(idleTimeMinHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        idleTimeMin.setKey("idleTimeMin");
        idleTimeMin.setSortProperty("idleTimeMin");
        idleTimeMin.setSortable(true).setResizable(true);

        // Device Binding Column
        Header deviceBindingHeader = new Header();
        deviceBindingHeader.addClassName("form-header");
        deviceBindingHeader.setText(getTranslation("SessionConfig.DeviceBinding"));
        Grid.Column deviceBinding = grid.addColumn(sessionConfig ->
                sessionConfig.getDeviceBinding() == null ? "NA" :
                        sessionConfig.getDeviceBinding().equals("1") ? "Active" :
                                sessionConfig.getDeviceBinding().equals("0") ? "Inactive" : "Unknown")
                .setAutoWidth(true)
                .setHeader(deviceBindingHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        deviceBinding.setKey("deviceBinding");
        deviceBinding.setSortProperty("deviceBinding");
        deviceBinding.setSortable(true).setResizable(true);

        return grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation"))
                .secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(SessionConfigListView) \n");

            List<MWSessionConfig> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("SessionConfig");

            String[] columns = {
                    getTranslation("SessionConfig.CustomerType"),
                    getTranslation("SessionConfig.SessionTimeMin"),
                    getTranslation("SessionConfig.IdleTimeMin"),
                    getTranslation("SessionConfig.DeviceBinding")
            };

            int rowNum = 0;
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerFont);

            // Create header row
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerCellStyle);
            }

            // Create data rows
            for (MWSessionConfig sessionConfig : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(
                        sessionConfig.getCustomerType() != null ?
                                getTranslation(EnumCaptions.CustomerTypeEnum.valueOfKey(sessionConfig.getCustomerType()).getName()) : "NA");
                row.createCell(index++).setCellValue(
                        sessionConfig.getSessionTimeMin() != null ? sessionConfig.getSessionTimeMin() : "NA");
                row.createCell(index++).setCellValue(
                        sessionConfig.getIdleTimeMin() != null ? sessionConfig.getIdleTimeMin() : "NA");
                row.createCell(index++).setCellValue(
                        sessionConfig.getDeviceBinding() != null ? sessionConfig.getDeviceBinding() : "NA");
            }

            // Auto-size columns
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("SessionConfig.xlsx", new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        } catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(SessionConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(SessionConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(SessionConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private byte[] convertToByteArray(XSSFWorkbook workbook) throws Exception{
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            workbook.write(bos);
        } finally {
            bos.close();
        }
        return bos.toByteArray();
    }
}