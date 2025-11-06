package com.gmail.moeez.spring.ui.views.PACSConfiguration;

import com.gmail.moeez.spring.Backend.Models.PACSConfiguration.PACSConfiguration;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.PACSConfigurationImplementation.PACSConfigurationImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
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
import com.vaadin.flow.component.button.ButtonVariant;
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
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;
import java.util.function.Supplier;


/**
 * Created by Samreen Koondhar on 2025/09/29.
 */
@Route(value="pacsconfig", layout = MainLayout.class)
public class PACSConfigurationListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(PACSConfigurationListView.class);
    private Notification notification = new Notification();
    private PACSConfigurationSearchForm pacsConfigSearchForm;

    @Autowired
    private PACSConfigurationImplementation pacsConfigurationImplementation;

    private ConfigurableFilterDataProvider<PACSConfiguration, Void, PACSConfigurationFilter> dp;
    private MZGrid mzGrid;
    private PaginatedGrid<PACSConfiguration> grid;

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
    private PACSConfiguration selectedPACSConfig;



    public PACSConfigurationListView(PACSConfigurationImplementation pacsConfigurationImplementation){
        this.pacsConfigurationImplementation = pacsConfigurationImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_PACS_CONFIG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("PACS Config Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("PACSConfig"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
            Logger.error("Error in attaching view(" + PACSConfigurationListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + PACSConfigurationListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();

        Button AddRecord = UIUtils.createSmallButton("Add PACS Config");
        AddRecord.setWidth("250");
        AddRecord.addClassName("custom-primary-button");

        AddRecord.addClassName("list-item");
        AddRecord.setDisableOnClick(true);
        AddRecord.addClickListener(e -> {
            Logger.info("The PACSConfigurationAddEditForm started \n");
            showAddRecord();
            AddRecord.setEnabled(true);

        });

        AddRecordBox = new FlexBoxLayout(AddRecord);
        AddRecordBox.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        AddRecordBox.setAlignItems(FlexComponent.Alignment.BASELINE);
        AddRecordBox.setPadding(Horizontal.RESPONSIVE_L, Bottom.XS);
        AddRecord.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_CREATE));

        appBar.addComponentAtIndex(1, AddRecordBox);
        return appBar;
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.edit = new Tab(getTranslation("main.Edit"));
        this.edit.addClassNames("tab-bar__heading");
        this.edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_EDIT));

        this.tabs = new Tabs(this.details, this.edit);

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                detailsDrawer.setContent(new PACSConfigurationSliderDetails(this.selectedPACSConfig));
            } else if (selectedTab.equals(edit)) {
                PACSConfigurationAddEditForm pacsConfigAddEditForm = new PACSConfigurationAddEditForm(
                        this.selectedPACSConfig,this.pacsConfigurationImplementation);
                pacsConfigAddEditForm.setDp(this.pacsConfigSearchForm.getDp());
                pacsConfigAddEditForm.setDetailsDrawer(this.detailsDrawer);
                detailsDrawer.setContent(pacsConfigAddEditForm);
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.PACSConfig"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };


    private Component createContent(){
        this.pacsConfigSearchForm = new PACSConfigurationSearchForm(this.pacsConfigurationImplementation,this.dp);
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.pacsConfigSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        FlexBoxLayout content = new FlexBoxLayout(this.pacsConfigSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);


        String originalFileName = getTranslation("PACS_Configuration");
        String cleanedFileName = originalFileName.replaceAll("[^a-zA-Z0-9\\s]", "_");
        cleanedFileName = cleanedFileName.replaceAll("_{2,}", "_")
                .replaceAll("^_|_$", "");

        if (cleanedFileName.isEmpty()) {
            cleanedFileName = "PACS_Configuration";
        }
        this.mzGrid.setExcelFileName(cleanedFileName);

        // --- FIX: Grid Export Button ko Dobaara Enable kar diya gaya hai ---
        this.mzGrid.getDownloadExcelFileButton().setVisible(true);
        this.mzGrid.getDownloadExcelFileButton().setEnabled(true);

        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            makeExcelFile();
            this.mzGrid.getDownloadExcelFileButton().setEnabled(true);
        });
        // -------------------------------------------------------------------


        Button downloadAllButton = new Button(getTranslation("main.DownloadAll"), VaadinIcon.DOWNLOAD.create());
        downloadAllButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        downloadAllButton.addClassName("custom-download-button");

        downloadAllButton.addClickListener(event -> {
            this.handlePACSConfigBulkDownload(); // Bulk download call
        });

        Component header = this.mzGrid.getTableHeader();

        if (header instanceof FlexBoxLayout) {
            // FIX: DownloadAll button ko Grid export button ke baad add karein.
            ((FlexBoxLayout) header).add(downloadAllButton);
        }
        // ----END ---

        return this.mzGrid;
    }

    private void showDetails(PACSConfiguration pacsConfig) {
        detailsDrawer.setContent(new PACSConfigurationSliderDetails(pacsConfig));
        log(pacsConfig);
        detailsDrawer.show();
        secLog(UserAction.VIEW,pacsConfig);
    }

    public void log(PACSConfiguration entity){
        Logger.info("The PACS Configuration Grid selected , REQTYPE: "+entity.getReqType() + "\n");
    }


    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedPACSConfig = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());
            }
        });

        // 1. Request Type Column
        Header reqTypeHeader = new Header();
        reqTypeHeader.addClassName("form-header");
        reqTypeHeader.setText(getTranslation("PACSConfig.ReqType"));
        Grid.Column reqType = grid.addColumn(PACSConfiguration::getReqType)
                .setAutoWidth(true)
                .setHeader(reqTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        reqType.setKey("reqType");
        reqType.setSortProperty("reqType");
        reqType.setSortable(true).setResizable(true);

        // 2. Original Message Type Column
        Header origMsgTypeHeader = new Header();
        origMsgTypeHeader.addClassName("form-header");
        origMsgTypeHeader.setText(getTranslation("PACSConfig.OrigMsgType"));
        Grid.Column origMsgType = grid.addColumn(PACSConfiguration::getOrigMsgType)
                .setAutoWidth(true)
                .setHeader(origMsgTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        origMsgType.setKey("origMsgType");
        origMsgType.setSortProperty("origMsgType");
        origMsgType.setSortable(true).setResizable(true);

        // 3. Transaction Status Column
        Header tranStatusHeader = new Header();
        tranStatusHeader.addClassName("form-header");
        tranStatusHeader.setText(getTranslation("PACSConfig.TranStatus"));
        Grid.Column tranStatus = grid.addColumn(PACSConfiguration::getTranStatus)
                .setAutoWidth(true)
                .setHeader(tranStatusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        tranStatus.setKey("tranStatus");
        tranStatus.setSortProperty("tranStatus");
        tranStatus.setSortable(true).setResizable(true);

        // 4. Reason Code Column
        Header reasonCodeHeader = new Header();
        reasonCodeHeader.addClassName("form-header");
        reasonCodeHeader.setText(getTranslation("PACSConfig.ReasonCode"));
        Grid.Column reasonCode = grid.addColumn(PACSConfiguration::getReasonCode)
                .setAutoWidth(true)
                .setHeader(reasonCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        reasonCode.setKey("reasonCode");
        reasonCode.setSortProperty("reasonCode");
        reasonCode.setSortable(true).setResizable(true);

        // 5. REASON DESCRIPTION Column (NEWLY ADDED)
        Header reasonDescHeader = new Header();
        reasonDescHeader.addClassName("form-header");
        reasonDescHeader.setText(getTranslation("PACSConfig.ReasonDesc"));
        Grid.Column reasonDesc = grid.addColumn(PACSConfiguration::getReasonDesc)
                .setAutoWidth(true)
                .setHeader(reasonDescHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        reasonDesc.setKey("reasonDesc");
        reasonDesc.setSortProperty("reasonDesc");
        reasonDesc.setSortable(true).setResizable(true);


        // 6. Is Enabled Column
        Header isEnabledHeader = new Header();
        isEnabledHeader.addClassName("form-header");
        isEnabledHeader.setText(getTranslation("PACSConfig.IsEnabled"));
        Grid.Column isEnabled = grid.addColumn(pacsConfig -> pacsConfig.getIsEnabled() != null && pacsConfig.getIsEnabled() == 1 ? "Enable" : "Disable")
                .setAutoWidth(true)
                .setHeader(isEnabledHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isEnabled.setKey("isEnabled");
        isEnabled.setSortProperty("isEnabled");
        isEnabled.setSortable(true).setResizable(true);

        // 7. Action Revert Column
        Header actionRevertHeader = new Header();
        actionRevertHeader.addClassName("form-header");
        actionRevertHeader.setText(getTranslation("PACSConfig.ActionRevert"));
        Grid.Column actionRevert = grid.addColumn(pacsConfig -> pacsConfig.getActionRevert() != null && pacsConfig.getActionRevert() == 1 ? "Yes" : "No")
                .setAutoWidth(true)
                .setHeader(actionRevertHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        actionRevert.setKey("actionRevert");
        actionRevert.setSortProperty("actionRevert");
        actionRevert.setSortable(true).setResizable(true);

        return grid;
    }


    private void showAddRecord(){
        PACSConfigurationAddEditForm pacsConfigAddEditForm = new PACSConfigurationAddEditForm(
                new PACSConfiguration(), this.pacsConfigurationImplementation);
        pacsConfigAddEditForm.setDp(this.pacsConfigSearchForm.getDp());
        pacsConfigAddEditForm.setDetailsDrawer(this.detailsDrawer);

        this.details.setVisible(false);
        this.edit.setLabel(getTranslation("PACSConfig"));
        detailsDrawer.setContent(pacsConfigAddEditForm);
        detailsDrawer.show();
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }


    // --- FIX: Original makeExcelFile() method Grid Export ke liye dobaara add kiya gaya hai ---
    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(PACSConfigurationListView) \n");

            List<PACSConfiguration> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("PACSConfig.ReqType"),
                    getTranslation("PACSConfig.OrigMsgType"),
                    getTranslation("PACSConfig.TranStatus"),
                    getTranslation("PACSConfig.ReasonCode"),
                    getTranslation("PACSConfig.IsEnabled"),
                    getTranslation("PACSConfig.ActionRevert"),
                    getTranslation("PACSConfig.ReasonDesc"),
            };


            int rowNum = 0;
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerFont);
            Row headerRow = sheet.createRow(0);

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
                Cell cell = headerRow.createCell(initializer);
                cell.setCellValue(columns[initializer]);
                cell.setCellStyle(headerCellStyle);
            }

            for (PACSConfiguration pacsConfig : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(pacsConfig.getReqType() != null ? pacsConfig.getReqType() : "NA");
                row.createCell(index++).setCellValue(pacsConfig.getOrigMsgType() != null ? pacsConfig.getOrigMsgType() : "NA");
                row.createCell(index++).setCellValue(pacsConfig.getTranStatus() != null ? pacsConfig.getTranStatus() : "NA");
                row.createCell(index++).setCellValue(pacsConfig.getReasonCode() != null ? pacsConfig.getReasonCode() : "NA");
                row.createCell(index++).setCellValue(pacsConfig.getIsEnabled() != null && pacsConfig.getIsEnabled() == 1 ? "Enable" : "Disable");
                row.createCell(index++).setCellValue(pacsConfig.getActionRevert() != null && pacsConfig.getActionRevert() == 1 ? "Yes" : "No");
                row.createCell(index++).setCellValue(pacsConfig.getReasonDesc() != null ? pacsConfig.getReasonDesc() : "");
            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource(this.mzGrid.getExcelFileName() + "_grid.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(PACSConfigurationListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(PACSConfigurationListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(PACSConfigurationListView): \n" + ExceptionUtils.getStackTrace(e));
        }
    }
    // -----------------------------------------------------------------------------------------------------------


    private byte[] convertToByteArray(XSSFWorkbook workbook) throws Exception{
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            workbook.write(bos);
        }
        finally {
            bos.close();
        }
        return bos.toByteArray();
    }

    private Field findField(Class<?> clazz, String fieldName) throws NoSuchFieldException {
        Class<?> currentClass = clazz;
        while (currentClass != null) {
            try {
                return currentClass.getDeclaredField(fieldName);
            } catch (NoSuchFieldException e) {
                currentClass = currentClass.getSuperclass();
            }
        }
        throw new NoSuchFieldException("Field " + fieldName + " not found in class " + clazz.getName() + " or its superclasses");
    }



    // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 05/11/2025----START ---
    private static final java.util.Map<String, String> EXCEL_COLUMNS_MAP = Collections.unmodifiableMap(
            new LinkedHashMap<String, String>() {{
                put("reqType", "Request Type");
                put("origMsgType", "Original Message Type");
                put("tranStatus", "Transaction Status");
                put("reasonCode", "Reason Code");
                put("reasonDesc", "Reason Description");
                put("isEnabled", "Is Enabled");
                put("actionRevert", "Action Revert");
            }}
    );

    private static final List<String> EXCEL_COLUMNS_ORDER = Collections.unmodifiableList(
            new java.util.ArrayList<>(EXCEL_COLUMNS_MAP.keySet())
    );

    // --- BULK EXPORT/DOWNLOAD (No changes needed here) ---
    private void handlePACSConfigBulkDownload() {
        Logger.info("Making Excel File for ALL Data Download (PACSConfiguration) \n");

        try {
            PACSConfigurationFilter filter = this.pacsConfigSearchForm.getCurrentFilter();

            List<PACSConfiguration> allData = this.pacsConfigurationImplementation.findAllPACSConfigForDownload(
                    filter.getReqTypeFilter(),
                    filter.getOrigMsgTypeFilter(),
                    filter.getTranStatusFilter(),
                    filter.getReasonCodeFilter(),
                    filter.getIsEnabledFilter(),
                    filter.getActionRevertFilter()
            );



            if (allData.isEmpty()) {
                Notification.show(getTranslation("main.NoRecordFoundForDownload"), 3000, Notification.Position.BOTTOM_END);
                return;
            }

            Supplier<InputStream> excelGenerator = () -> {
                try {
                    ByteArrayOutputStream excelStream = new ByteArrayOutputStream();
                    Workbook workbook = new XSSFWorkbook();
                    Sheet sheet = workbook.createSheet("PACS_Configurations");

                    // --- BOLD STYLE CREATION ---
                    Font headerFont = workbook.createFont();
                    headerFont.setBold(true);

                    org.apache.poi.ss.usermodel.CellStyle headerCellStyle = workbook.createCellStyle();
                    headerCellStyle.setFont(headerFont);
                    // ---------------------------

                    Class<?> clazz = allData.get(0).getClass();

                    List<String> orderedFields = EXCEL_COLUMNS_ORDER;

                    Row headerRow = sheet.createRow(0);
                    int headerColIndex = 0;
                    for (String fieldName : orderedFields) {
                        String userFriendlyName = EXCEL_COLUMNS_MAP.getOrDefault(fieldName, fieldName);

                        org.apache.poi.ss.usermodel.Cell cell = headerRow.createCell(headerColIndex++);
                        cell.setCellValue(userFriendlyName);
                        cell.setCellStyle(headerCellStyle);
                    }

                    int rowNum = 1;
                    for (PACSConfiguration item : allData) {
                        Row row = sheet.createRow(rowNum++);
                        int dataColIndex = 0;

                        for (String fieldName : orderedFields) {

                            Field field = findField(clazz, fieldName);
                            field.setAccessible(true);
                            Object value = field.get(item);

                            String cellValue = "";
                            if (fieldName.equals("isEnabled") || fieldName.equals("actionRevert")) {
                                // Special handling for Integer fields that represent Yes/No
                                if (value instanceof Integer) {
                                    cellValue = (Integer) value == 1 ? "Enable" : "Disable";
                                    if(fieldName.equals("actionRevert")) {
                                        cellValue = (Integer) value == 1 ? "Yes" : "No";
                                    }
                                }
                            } else if (value != null) {
                                cellValue = value.toString();
                            }
                            row.createCell(dataColIndex++).setCellValue(cellValue);
                        }
                    }

                    // Auto size columns
                    for (int i = 0; i < orderedFields.size(); i++) {
                        sheet.autoSizeColumn(i);
                    }

                    workbook.write(excelStream);
                    workbook.close();
                    return new ByteArrayInputStream(excelStream.toByteArray());

                } catch (Exception e) {
                    Logger.error("Error during Dynamic Excel Generation for PACSConfiguration: " + ExceptionUtils.getStackTrace(e));
                    e.printStackTrace();
                    return new ByteArrayInputStream(new byte[0]);
                }
            };

            // Download trigger
            this.mzGrid.downloadAllAsExcel(this.mzGrid.getExcelFileName() + "_Bulk_Report", excelGenerator::get);

            Logger.info("Bulk Download completed successfully (PACSConfiguration) \n");


        } catch (Exception e) {
            Logger.error("Download All button click error (PACSConfiguration): " + ExceptionUtils.getStackTrace(e));
            Notification.show(getTranslation("main.DownloadError"), 3000, Notification.Position.BOTTOM_END);
        }
    }
    // end ------------------------------------------------------------------
}