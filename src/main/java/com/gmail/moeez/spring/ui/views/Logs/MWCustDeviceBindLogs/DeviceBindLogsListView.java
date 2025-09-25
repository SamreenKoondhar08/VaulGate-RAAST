package com.gmail.moeez.spring.ui.views.Logs.MWCustDeviceBindLogs;

import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.MWCustomerRepository;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.DeviceBindLogImplementation;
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
import com.gmail.moeez.spring.ui.util.UIUtils;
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
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by Fatima on 17/6/2025.
 */
@Route(value="devicebindlogs", layout = MainLayout.class)
public class DeviceBindLogsListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(DeviceBindLogsListView.class);
    private Notification notification = new Notification();
    private DeviceBindLogsSearchForm deviceBindLogsSearchForm;

    @Autowired
    private DeviceBindLogImplementation deviceBindLogImplementation;
    @Autowired
    private MWCustomerImplementation mwCustomerImplementation;
    @Autowired
    private MWCustomerRepository mwCustomerRepository; // Add this autowired field

    private MZGrid mzGrid;
    private PaginatedGrid<MWCustDeviceBindLog> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab details;
    private MWCustDeviceBindLog selectedDeviceBindLog;

    public DeviceBindLogsListView(DeviceBindLogImplementation deviceBindLogImplementation,
                                  MWCustomerImplementation mwCustomerImplementation,
                                  MWCustomerRepository mwCustomerRepository) { // Add repository parameter
        this.deviceBindLogImplementation = deviceBindLogImplementation;
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.mwCustomerRepository = mwCustomerRepository; // Initialize the repository
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUST_DEVICE_BIND_LOG)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Device Bind Logs Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("DeviceBindLogs"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
            Logger.error("Error in attaching view(" + DeviceBindLogsListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + DeviceBindLogsListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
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
                detailsDrawer.setContent(new DeviceBindLogsSliderDetails(this.selectedDeviceBindLog));
            }
        });

        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("DeviceBindLogs"), this.tabs);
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
        this.deviceBindLogsSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        // Fix: Pass all three required parameters to the constructor
        this.deviceBindLogsSearchForm = new DeviceBindLogsSearchForm(
                this.deviceBindLogImplementation,
                this.mwCustomerImplementation,
                this.mwCustomerRepository  // Add the missing repository parameter
        );
        FlexBoxLayout content = new FlexBoxLayout(this.deviceBindLogsSearchForm);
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

    private void showDetails(MWCustDeviceBindLog deviceBindLog) {
        detailsDrawer.setContent(new DeviceBindLogsSliderDetails(deviceBindLog));
        log(deviceBindLog);
        detailsDrawer.show();
        secLog(UserAction.VIEW, deviceBindLog);
    }

    public void log(MWCustDeviceBindLog entity){
        Logger.info("The Device Bind Log Grid selected, ID: " + entity.getId() +
                ", Status: " + entity.getStatus() + "\n");
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedDeviceBindLog = e.getItem();
            if(UserSessionUtility.checkUserHasPermission(Access.VDN_NOTIFICATION_LOG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());
            }
        });


        // Customer Column
        Header customerMobileNumberHeader = new Header();
        customerMobileNumberHeader.addClassName("form-header");
        customerMobileNumberHeader.setText(getTranslation("DeviceBindLogs.CustomerMobileNumber"));
        Grid.Column customerMobileNumber = grid.addColumn(deviceBindLog ->
                        deviceBindLog.getCustomerId() != null ?
                                (deviceBindLog.getCustomerId().getMobileNumber()) : "NA")
                .setAutoWidth(true)
                .setHeader(customerMobileNumberHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customerMobileNumber.setKey("customerMobileNumber");
        customerMobileNumber.setSortProperty("customerId.MobileNumber");
        customerMobileNumber.setSortable(true).setResizable(true);


        // Customer Column
        Header customerHeader = new Header();
        customerHeader.addClassName("form-header");
        customerHeader.setText(getTranslation("DeviceBindLogs.CustomerName"));
        Grid.Column customer = grid.addColumn(deviceBindLog ->
                        deviceBindLog.getCustomerId() != null ?
                                (deviceBindLog.getCustomerId().getFirstname() + " " +
                                        (deviceBindLog.getCustomerId().getLastname() != null ? deviceBindLog.getCustomerId().getLastname() : "")) : "NA")
                .setAutoWidth(true)
                .setHeader(customerHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customer.setKey("customer");
        customer.setSortProperty("customerId.firstname");
        customer.setSortable(true).setResizable(true);

        // Status Column
        Header statusHeader = new Header();
        statusHeader.addClassName("form-header");
        statusHeader.setText(getTranslation("DeviceBindLogs.Status"));
        Grid.Column status = grid.addColumn(deviceBindLog ->
                        "00".equals(deviceBindLog.getStatus()) ? "Active" : "Inactive")
                .setAutoWidth(true)
                .setHeader(statusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);

        status.setKey("status");
        status.setSortProperty("status");
        status.setSortable(true).setResizable(true);




        // Device Column
        Header deviceHeader = new Header();
        deviceHeader.addClassName("form-header");
        deviceHeader.setText(getTranslation("DeviceLogs.DeviceModel"));
        Grid.Column device = grid.addColumn(deviceBindLog ->
                        deviceBindLog.getDeviceId() != null ?
                                deviceBindLog.getDeviceId().getDeviceModel() : "NA")
                .setAutoWidth(true)
                .setHeader(deviceHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        device.setKey("deviceModel");
        device.setSortProperty("deviceModel");
        device.setSortable(true).setResizable(true);

        // Device Id Column
        Header deviceIdHeader = new Header();
        deviceIdHeader.addClassName("form-header");
        deviceIdHeader.setText(getTranslation("DeviceLogs.DeviceId"));
        Grid.Column deviceId = grid.addColumn(deviceBindLog ->
                        deviceBindLog.getDeviceId() != null ?
                                deviceBindLog.getDeviceId().getDeviceId() : "NA")
                .setAutoWidth(true)
                .setHeader(deviceIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        deviceId.setKey("deviceId");
        deviceId.setSortProperty("deviceId");
        deviceId.setSortable(true).setResizable(true);

        // Reason Column
        Header reasonHeader = new Header();
        reasonHeader.addClassName("form-header");
        reasonHeader.setText(getTranslation("DeviceBindLogs.Reason"));
        Grid.Column reason = grid.addColumn(deviceBindLog ->
                        deviceBindLog.getReason() != null ? deviceBindLog.getReason() : "NA")
                .setAutoWidth(true)
                .setHeader(reasonHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        reason.setKey("reason");
        reason.setSortProperty("reason");
        reason.setSortable(true).setResizable(true);

        // Create Date Column
        Header createDateHeader = new Header();
        createDateHeader.addClassName("form-header");
        createDateHeader.setText(getTranslation("DeviceBindLogs.CreateDate"));
        Grid.Column createDate = grid.addColumn(deviceBindLog ->
                        deviceBindLog.getCreateDate() != null ? deviceBindLog.getCreateDate() : "NA")
                .setAutoWidth(true)
                .setHeader(createDateHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        createDate.setKey("createDate");
        createDate.setSortProperty("createDate");
        createDate.setSortable(true).setResizable(true);

        // Update Date Column
        Header updateDateHeader = new Header();
        updateDateHeader.addClassName("form-header");
        updateDateHeader.setText(getTranslation("DeviceBindLogs.UpdateDate"));
        Grid.Column updateDate = grid.addColumn(deviceBindLog ->
                        deviceBindLog.getUpdateDate() != null ? deviceBindLog.getUpdateDate() : "NA")
                .setAutoWidth(true)
                .setHeader(updateDateHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        updateDate.setKey("updateDate");
        updateDate.setSortProperty("updateDate");
        updateDate.setSortable(true).setResizable(true);

        return grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation"))
                .secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(DeviceBindLogsListView) \n");

            List<MWCustDeviceBindLog> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("DeviceBindLogs");

            String[] columns = {
                    getTranslation("DeviceBindLogs.CustomerName"),
                    getTranslation("DeviceBindLogs.CustomerMobileNumber"),
                    getTranslation("DeviceLogs.DeviceModel"),
                    getTranslation("DeviceLogs.DeviceId"),
                    getTranslation("DeviceBindLogs.Status"),
                    getTranslation("DeviceBindLogs.Reason"),
                    getTranslation("DeviceBindLogs.CreateDate"),
                    getTranslation("DeviceBindLogs.UpdateDate")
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
            for (MWCustDeviceBindLog deviceBindLog : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(deviceBindLog.getCustomerId() != null ?
                        (deviceBindLog.getCustomerId().getFirstname() + " " +
                                (deviceBindLog.getCustomerId().getLastname() != null ? deviceBindLog.getCustomerId().getLastname() : "")) : "NA");
                row.createCell(index++).setCellValue(deviceBindLog.getCustomerId() != null ?
                        (deviceBindLog.getCustomerId().getMobileNumber()) : "NA");
                row.createCell(index++).setCellValue(deviceBindLog.getDeviceId() != null ?
                        deviceBindLog.getDeviceId().getDeviceModel() : "NA");
                row.createCell(index++).setCellValue(deviceBindLog.getDeviceId() != null ?
                        deviceBindLog.getDeviceId().getDeviceId() : "NA");
                row.createCell(index++).setCellValue(deviceBindLog.getStatus() != null ? deviceBindLog.getStatus() : "NA");
                row.createCell(index++).setCellValue(deviceBindLog.getReason() != null ? deviceBindLog.getReason() : "NA");
                row.createCell(index++).setCellValue(deviceBindLog.getCreateDate() != null ? deviceBindLog.getCreateDate().toString() : "NA");
                row.createCell(index++).setCellValue(deviceBindLog.getUpdateDate() != null ? deviceBindLog.getUpdateDate().toString() : "NA");
            }

            // Auto-size columns
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("DeviceBindLogs.xlsx", new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        } catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(DeviceBindLogsListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(DeviceBindLogsListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(DeviceBindLogsListView): \n" + ExceptionUtils.getStackTrace(e));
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