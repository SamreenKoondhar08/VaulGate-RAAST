package com.gmail.moeez.spring.ui.views.MWCustDeviceBindConfiguration;

import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.MWCustDeviceBindConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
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
@Route(value="devicebindconfig", layout = MainLayout.class)
public class MWCustDeviceBindConfigListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(MWCustDeviceBindConfigListView.class);
    private Notification notification = new Notification();
    private MWCustDeviceBindConfigSearchForm mwCustDeviceBindConfigSearchForm;

    @Autowired
    private MWCustDeviceBindConfigImplementation mwCustDeviceBindConfigImplementation;

    @Autowired
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    private ConfigurableFilterDataProvider<MWCustDeviceBindConfig, Void, MWCustDeviceBindConfigFilter> dp;
    private MZGrid mzGrid;
    private PaginatedGrid<MWCustDeviceBindConfig> grid;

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
    private MWCustDeviceBindConfig selectedDeviceBindConfig;

    public MWCustDeviceBindConfigListView(MWCustDeviceBindConfigImplementation mwCustDeviceBindConfigImplementation){
        this.mwCustDeviceBindConfigImplementation = mwCustDeviceBindConfigImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUST_DEVICE_BIND_CONFIG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Device Bind Config Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("DeviceBindConfig"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
            Logger.error("Error in attaching view(" + MWCustDeviceBindConfigListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + MWCustDeviceBindConfigListView.class + "): \n" + e.getLocalizedMessage());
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
        this.mwCustDeviceBindConfigSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.mwCustDeviceBindConfigSearchForm = new MWCustDeviceBindConfigSearchForm(this.mwCustDeviceBindConfigImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.mwCustDeviceBindConfigSearchForm);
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

    public void log(MWCustDeviceBindConfig entity){
        Logger.info("The Device Bind Configuration Grid selected, ID: " + entity.getId() +
                ", Customer Type: " + entity.getCustomerType() +
                ", Max Allowed Devices: " + entity.getMaxAllowedDevices() + "\n");
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        // Customer Type Column
        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("DeviceBindConfig.CustomerType"));
        Grid.Column customerType = grid.addColumn(deviceBindConfig ->
                        deviceBindConfig.getCustomerType() != null ?
                                EnumCaptions.CustomerTypeEnum.valueOfKey(deviceBindConfig.getCustomerType()) : "NA")
                .setAutoWidth(true)
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customerType.setKey("customerType");
        customerType.setSortProperty("customerType");
        customerType.setSortable(true).setResizable(true);

        // Max Allowed Devices Column
        Header maxAllowedDevicesHeader = new Header();
        maxAllowedDevicesHeader.addClassName("form-header");
        maxAllowedDevicesHeader.setText(getTranslation("DeviceBindConfig.MaxAllowedDevices"));
        Grid.Column maxAllowedDevices = grid.addColumn(deviceBindConfig ->
                        deviceBindConfig.getMaxAllowedDevices() != null ? deviceBindConfig.getMaxAllowedDevices() : "NA")
                .setAutoWidth(true)
                .setHeader(maxAllowedDevicesHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        maxAllowedDevices.setKey("maxAllowedDevices");
        maxAllowedDevices.setSortProperty("maxAllowedDevices");
        maxAllowedDevices.setSortable(true).setResizable(true);

        // Add selection listener
        grid.addSelectionListener(event -> {
            event.getFirstSelectedItem().ifPresent(deviceBindConfig -> {
                this.selectedDeviceBindConfig = deviceBindConfig;
                log(deviceBindConfig);
            });
        });

        return grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation"))
                .secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(DeviceBindConfigListView) \n");

            List<MWCustDeviceBindConfig> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("DeviceBindConfig");

            String[] columns = {
                    getTranslation("DeviceBindConfig.CustomerType"),
                    getTranslation("DeviceBindConfig.MaxAllowedDevices")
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
            for (MWCustDeviceBindConfig deviceBindConfig : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(
                        deviceBindConfig.getCustomerType() != null ?
                                getTranslation(EnumCaptions.CustomerTypeEnum.valueOfKey(deviceBindConfig.getCustomerType()).getName()) : "NA");
                row.createCell(index++).setCellValue(
                        deviceBindConfig.getMaxAllowedDevices() != null ? deviceBindConfig.getMaxAllowedDevices() : "NA");
            }

            // Auto-size columns
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("DeviceBindConfig.xlsx", new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        } catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(DeviceBindConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(DeviceBindConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(DeviceBindConfigListView): \n" + ExceptionUtils.getStackTrace(e));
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