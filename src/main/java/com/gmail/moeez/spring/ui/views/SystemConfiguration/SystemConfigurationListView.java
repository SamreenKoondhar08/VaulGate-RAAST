package com.gmail.moeez.spring.ui.views.SystemConfiguration;


import com.gmail.moeez.spring.Backend.Models.SystemConfig.SystemConfig;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SystemConfigImplementation.SystemConfigImplementation;
import com.gmail.moeez.spring.Backend.Repositories.SystemConfigRepo.SystemConfigRepo;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFtOutSafFilter;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.notification.Notification;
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
import org.springframework.beans.factory.annotation.Autowired;
import com.vaadin.flow.data.renderer.TextRenderer;
import org.apache.commons.lang3.exception.ExceptionUtils;

// --- BULK EXPORT/DOWNLOAD Added by Samreen koondhar on 05/11/2025 ---
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.icon.VaadinIcon;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat; // Assuming SimpleDateFormat is used for date formats
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;
// end ------------------------------------------------------------------


@Route(value="systemconfiguration", layout = MainLayout.class)
public class SystemConfigurationListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(SystemConfigurationListView.class);
    private Notification notification = new Notification();
    private SystemConfigurationSearchForm systemConfigurationSearchForm;
    private ConfigurableFilterDataProvider<SystemConfig, Void, SystemConfigurationFilter> dp;
    @Autowired
    private SystemConfigImplementation systemConfigImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<SystemConfig> grid;
    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;

    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public SystemConfigurationListView(SystemConfigImplementation systemConfigImplementation){
        this.systemConfigImplementation = systemConfigImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_SYSTEM_CONFIG_VIEW)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("System Configuration Search Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("SystemConfiguration"));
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
            Logger.error("Error in detaching view(" + SystemConfigurationListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.systemConfigurationSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.systemConfigurationSearchForm = new SystemConfigurationSearchForm(this.systemConfigImplementation, this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.systemConfigurationSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);

        String originalFileName = getTranslation("main.SystemConfiguration");

        String cleanedFileName = originalFileName.replaceAll("[^a-zA-Z0-9\\.]", "_");

        cleanedFileName = cleanedFileName.replaceAll("_{2,}", "_")
                .replaceAll("^_|_$", "");

        if (cleanedFileName.isEmpty()) {
            cleanedFileName = "SystemConfiguration";
        }

        this.mzGrid.setExcelFileName(cleanedFileName);

        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File for Download \n");
            this.makeExcelFile();
            this.mzGrid.getDownloadExcelFileButton().setEnabled(true);
        });

        // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 04/11/2025----START ---
        Button downloadAllButton = new Button(getTranslation("main.DownloadAll"), VaadinIcon.DOWNLOAD.create());
        downloadAllButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        downloadAllButton.addClassName("custom-download-button");

        downloadAllButton.addClickListener(event -> {
            this.handleSystemConfigBulkDownload();
        });

        Component header = this.mzGrid.getTableHeader();

        if (header instanceof FlexBoxLayout) {
            ((FlexBoxLayout) header).add(downloadAllButton);
        }
        // ----END ---

        return this.mzGrid;
    }


    private PaginatedGrid<SystemConfig> createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.NONE);

        // Identifier Column (No change)
        Header identifierHeader = new Header();
        identifierHeader.addClassName("form-header");
        identifierHeader.setText(getTranslation("SystemConfig.Identifier"));
        Grid.Column<SystemConfig> identifierColumn = this.grid.addColumn(SystemConfig::getIdentifier)
                .setAutoWidth(true)
                .setHeader(identifierHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        identifierColumn.setKey("identifier");
        identifierColumn.setSortProperty("identifier").setSortable(true).setResizable(true);

        // Value Column (Updated with custom Comparator)
        Header valueHeader = new Header();
        valueHeader.addClassName("form-header");
        valueHeader.setText(getTranslation("SystemConfig.Value"));

        Grid.Column<SystemConfig> valueColumn = grid.addColumn(new TextRenderer<>(
                        systemConfig -> {
                            String value = systemConfig.getValue();

                            if (value != null && (value.equals("1") || value.equalsIgnoreCase("true"))) {
                                return getTranslation("main.Enabled");
                            }
                            else if (value != null && (value.equals("0") || value.equalsIgnoreCase("false"))) {
                                return getTranslation("main.Disabled");
                            }
                            return value;
                        }))
                .setAutoWidth(true)
                .setHeader(valueHeader)
                .setFlexGrow(2)
                .setTextAlign(ColumnTextAlign.START);

        valueColumn.setKey("value");

        valueColumn.setComparator(
                (config1, config2) -> {
                    String val1 = config1.getValue();
                    String val2 = config2.getValue();

                    int sortVal1 = (val1 != null && (val1.equals("1") || val1.equalsIgnoreCase("true"))) ? 1 : 0;
                    int sortVal2 = (val2 != null && (val2.equals("1") || val2.equalsIgnoreCase("true"))) ? 1 : 0;

                    if (sortVal1 != sortVal2) {
                        return Integer.compare(sortVal1, sortVal2);
                    }

                    if (val1 != null && val2 != null) {
                        return val1.compareTo(val2);
                    } else if (val1 != null) {
                        return 1;
                    } else if (val2 != null) {
                        return -1;
                    }
                    return 0;
                }
        );
        valueColumn.setSortable(true).setResizable(true);

        return grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    // --- NEW/FIXED makeExcelFile() METHOD FOR CURRENT PAGE DOWNLOAD ---
    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(SystemConfigurationListView) \n");
            List<SystemConfig> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("System_Config_Page");

            String[] columns = {
                    getTranslation("SystemConfig.Identifier"),
                    getTranslation("SystemConfig.Value"),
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

            for (SystemConfig config : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);

                // Identifier Column
                row.createCell(index++).setCellValue(config.getIdentifier() != null ? config.getIdentifier() : "NA");

                // Value Column (Enabled/Disabled Conversion)
                String rawValue = config.getValue();
                String displayValue;

                if (rawValue != null) {
                    if (rawValue.equals("1") || rawValue.equalsIgnoreCase("true")) {
                        displayValue = getTranslation("main.Enabled");
                    } else if (rawValue.equals("0") || rawValue.equalsIgnoreCase("false")) {
                        displayValue = getTranslation("main.Disabled");
                    } else {
                        displayValue = rawValue;
                    }
                } else {
                    displayValue = "NA";
                }
                row.createCell(index++).setCellValue(displayValue);

            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource(this.mzGrid.getExcelFileName() + ".xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(SystemConfigurationListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(SystemConfigurationListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(SystemConfigurationListView): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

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
    // --- END makeExcelFile() METHOD ---


    // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 05/11/2025----START ---
    private static final java.util.Map<String, String> EXCEL_COLUMNS_MAP = Collections.unmodifiableMap(
            new LinkedHashMap<String, String>() {{
                put("identifier", "Identifier");
                put("value", "Value");

            }}
    );

    private static final List<String> EXCEL_COLUMNS_ORDER = Collections.unmodifiableList(
            new java.util.ArrayList<>(EXCEL_COLUMNS_MAP.keySet())
    );

    private void handleSystemConfigBulkDownload() {
        Logger.info("Making Excel File for ALL Data Download (SystemConfig) \n");

        try {

            SystemConfigurationFilter filter = this.systemConfigurationSearchForm.getCurrentFilter();

            List<SystemConfig> allData = this.systemConfigImplementation.findAllSystemRecordsForDownload(
                    filter.getIdentifierFilter());


            if (allData.isEmpty()) {
                Notification.show(getTranslation("main.NoRecordFoundForDownload"), 3000, Notification.Position.BOTTOM_END);
                return;
            }

            Supplier<InputStream> excelGenerator = () -> {
                try {
                    ByteArrayOutputStream excelStream = new ByteArrayOutputStream();
                    Workbook workbook = new XSSFWorkbook();
                    Sheet sheet = workbook.createSheet("System_Configuration");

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
                    for (SystemConfig item : allData) {
                        Row row = sheet.createRow(rowNum++);
                        int dataColIndex = 0;

                        for (String fieldName : orderedFields) {

                            Field field = findField(clazz, fieldName);
                            field.setAccessible(true);
                            Object rawValue = field.get(item);

                            String displayValue = "";

                            if (rawValue != null) {

                                // --- FIXED LOGIC: 'Value' field ki 1/0 conversion ---
                                if (fieldName.equals("value")) {
                                    String strValue = rawValue.toString();

                                    if (strValue.equals("1") || strValue.equalsIgnoreCase("true")) {
                                        displayValue = getTranslation("main.Enabled");
                                    } else if (strValue.equals("0") || strValue.equalsIgnoreCase("false")) {
                                        displayValue = getTranslation("main.Disabled");
                                    } else {
                                        displayValue = strValue;
                                    }
                                } else {
                                    displayValue = rawValue.toString();
                                }
                                // ----------------------------------------------------
                            }

                            row.createCell(dataColIndex++).setCellValue(displayValue);
                        }
                    }

                    workbook.write(excelStream);
                    workbook.close();
                    return new ByteArrayInputStream(excelStream.toByteArray());

                } catch (Exception e) {
                    Logger.error("Error during Dynamic Excel Generation for SystemConfig: " + e.getLocalizedMessage());
                    e.printStackTrace();
                    return new ByteArrayInputStream(new byte[0]);
                }
            };

            this.mzGrid.downloadAllAsExcel(this.mzGrid.getExcelFileName(), excelGenerator::get);

        } catch (Exception e) {
            Logger.error("Download All button click error (SystemConfig): " + e.getLocalizedMessage());
            Notification.show(getTranslation("main.DownloadError"), 3000, Notification.Position.BOTTOM_END);
        }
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
    // end ------------------------------------------------------------------

}