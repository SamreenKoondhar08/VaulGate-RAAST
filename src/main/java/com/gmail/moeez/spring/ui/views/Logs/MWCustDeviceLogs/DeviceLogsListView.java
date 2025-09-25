package com.gmail.moeez.spring.ui.views.Logs.MWCustDeviceLogs;

import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.MWCustomerRepository;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustDeviceLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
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
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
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
import com.vaadin.flow.component.tabs.TabsVariant;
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

@Route(value="devicelogs", layout = MainLayout.class)
public class DeviceLogsListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(DeviceLogsListView.class);
    private Notification notification = new Notification();
    private DeviceLogsSearchForm deviceLogsSearchForm;

    @Autowired
    private MWCustDeviceLogImplementation mwCustDeviceLogImplementation;
    @Autowired
    private MWCustomerImplementation mwCustomerImplementation;
    @Autowired
    private MWCustomerRepository mwCustomerRepository;

    private MZGrid mzGrid;
    private PaginatedGrid<MWCustDeviceLog> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab details;
    private MWCustDeviceLog selectedDeviceLog;

    public DeviceLogsListView(MWCustDeviceLogImplementation mwCustDeviceLogImplementation,
                              MWCustomerImplementation mwCustomerImplementation,
                              MWCustomerRepository mwCustomerRepository) {
        this.mwCustDeviceLogImplementation = mwCustDeviceLogImplementation;
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.mwCustomerRepository = mwCustomerRepository;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUST_DEVICE_LOG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Device Logs Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("DeviceLogs"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
            Logger.error("Error in attaching view(" + DeviceLogsListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + DeviceLogsListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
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

        this.tabs = new Tabs(this.details);

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                detailsDrawer.setContent(new DeviceLogsSliderDetails(this.selectedDeviceLog));
            }
        });

        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("DeviceLogs"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.deviceLogsSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.deviceLogsSearchForm = new DeviceLogsSearchForm(
                this.mwCustDeviceLogImplementation,
                this.mwCustomerImplementation,
                this.mwCustomerRepository
        );
        FlexBoxLayout content = new FlexBoxLayout(this.deviceLogsSearchForm);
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

    private void showDetails(MWCustDeviceLog deviceLog) {
        detailsDrawer.setContent(new DeviceLogsSliderDetails(deviceLog));
        log(deviceLog);
        detailsDrawer.show();
        secLog(UserAction.VIEW, deviceLog);
    }

    public void log(MWCustDeviceLog entity){
        Logger.info("The Device Log Grid selected, ID: " + entity.getId() +
                ", Device Model: " + entity.getDeviceModel() + "\n");
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedDeviceLog = e.getItem();
            if(UserSessionUtility.checkUserHasPermission(Access.VDN_NOTIFICATION_LOG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());
            }
        });

        // Customer Mobile Number Column
        Header customerMobileNumberHeader = new Header();
        customerMobileNumberHeader.addClassName("form-header");
        customerMobileNumberHeader.setText(getTranslation("DeviceLogs.CustomerMobileNumber"));
        Grid.Column customerMobileNumber = grid.addColumn(deviceLog ->
                        deviceLog.getCustomerId() != null ?
                                (deviceLog.getCustomerId().getMobileNumber()) : "NA")
                .setAutoWidth(true)
                .setHeader(customerMobileNumberHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customerMobileNumber.setKey("customerMobileNumber");
        customerMobileNumber.setSortProperty("customerMobileNumber");
        customerMobileNumber.setSortable(true).setResizable(true);

        // Customer Name Column
        Header customerHeader = new Header();
        customerHeader.addClassName("form-header");
        customerHeader.setText(getTranslation("DeviceLogs.CustomerName"));
        Grid.Column customer = grid.addColumn(deviceLog ->
                        deviceLog.getCustomerId() != null ?
                                (deviceLog.getCustomerId().getFirstname() + " " +
                                        (deviceLog.getCustomerId().getLastname() != null ? deviceLog.getCustomerId().getLastname() : "")) : "NA")
                .setAutoWidth(true)
                .setHeader(customerHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customer.setKey("customer");
        customer.setSortProperty("customerId");
        customer.setSortable(true).setResizable(true);

        // Device Model Column
        Header deviceModelHeader = new Header();
        deviceModelHeader.addClassName("form-header");
        deviceModelHeader.setText(getTranslation("DeviceLogs.DeviceModel"));
        Grid.Column deviceModel = grid.addColumn(deviceLog ->
                        deviceLog.getDeviceModel() != null ? deviceLog.getDeviceModel() : "NA")
                .setAutoWidth(true)
                .setHeader(deviceModelHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        deviceModel.setKey("deviceModel");
        deviceModel.setSortProperty("deviceModel");
        deviceModel.setSortable(true).setResizable(true);

        // Device ID Column
        Header deviceIdHeader = new Header();
        deviceIdHeader.addClassName("form-header");
        deviceIdHeader.setText(getTranslation("DeviceLogs.DeviceId"));
        Grid.Column deviceId = grid.addColumn(deviceLog ->
                        deviceLog.getDeviceId() != null ? deviceLog.getDeviceId() : "NA")
                .setAutoWidth(true)
                .setHeader(deviceIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        deviceId.setKey("deviceId");
        deviceId.setSortProperty("deviceId");
        deviceId.setSortable(true).setResizable(true);

        // Operating System Column
        Header osHeader = new Header();
        osHeader.addClassName("form-header");
        osHeader.setText(getTranslation("DeviceLogs.OperatingSystem"));
        Grid.Column os = grid.addColumn(deviceLog ->
                        deviceLog.getOperatingSystem() != null ? deviceLog.getOperatingSystem() : "NA")
                .setAutoWidth(true)
                .setHeader(osHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        os.setKey("operatingSystem");
        os.setSortProperty("operatingSystem");
        os.setSortable(true).setResizable(true);

        // Security Status Column (based on rooted status)
        Header securityHeader = new Header();
        securityHeader.addClassName("form-header");
        securityHeader.setText(getTranslation("DeviceLogs.SecurityStatus"));
        Grid.Column security = grid.addColumn(deviceLog -> {
                    if (deviceLog.getIsRooted() != null) {
                        return "true".equals(deviceLog.getIsRooted()) ? "Risk Detected" : "Secure";
                    }
                    return "Unknown";
                })
                .setAutoWidth(true)
                .setHeader(securityHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        security.setKey("securityStatus");
        security.setSortProperty("isRooted");
        security.setSortable(true).setResizable(true);

        return grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation"))
                .secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(DeviceLogsListView) \n");

            List<MWCustDeviceLog> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("DeviceLogs");

            String[] columns = {
                    getTranslation("DeviceLogs.CustomerMobileNumber"),
                    getTranslation("DeviceLogs.CustomerName"),
                    getTranslation("DeviceLogs.DeviceModel"),
                    getTranslation("DeviceLogs.DeviceId"),
                    getTranslation("DeviceLogs.OperatingSystem"),
                    getTranslation("DeviceLogs.SecurityStatus")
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
            for (MWCustDeviceLog deviceLog : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);

                row.createCell(index++).setCellValue(deviceLog.getCustomerId() != null ?
                        deviceLog.getCustomerId().getMobileNumber() : "NA");
                row.createCell(index++).setCellValue(deviceLog.getCustomerId() != null ?
                        (deviceLog.getCustomerId().getFirstname() + " " +
                                (deviceLog.getCustomerId().getLastname() != null ? deviceLog.getCustomerId().getLastname() : "")) : "NA");
                row.createCell(index++).setCellValue(deviceLog.getDeviceModel() != null ? deviceLog.getDeviceModel() : "NA");
                row.createCell(index++).setCellValue(deviceLog.getDeviceId() != null ? deviceLog.getDeviceId() : "NA");
                row.createCell(index++).setCellValue(deviceLog.getOperatingSystem() != null ? deviceLog.getOperatingSystem() : "NA");
                row.createCell(index++).setCellValue(deviceLog.getIsRooted() != null ?
                        ("true".equals(deviceLog.getIsRooted()) ? "Risk Detected" : "Secure") : "Unknown");
            }

            // Auto-size columns
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("DeviceLogs.xlsx", new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        } catch (Exception e) {
            Logger.error("Error in Downloading File(DeviceLogsListView): \n" + ExceptionUtils.getStackTrace(e));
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