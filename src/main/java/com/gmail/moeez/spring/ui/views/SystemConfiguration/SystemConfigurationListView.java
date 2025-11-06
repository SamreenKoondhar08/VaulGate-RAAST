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
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import com.vaadin.flow.data.renderer.TextRenderer;

// --- BULK EXPORT/DOWNLOAD  Added by Samreen koondhar on 05/11/2025 ---
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.icon.VaadinIcon;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Supplier;
// end ------------------------------------------------------------------


@Route(value="systemconfiguration", layout = MainLayout.class)
public class SystemConfigurationListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(SystemConfigurationListView.class);
    private Notification notification = new Notification();
    // SystemConfigSearchForm ko is class mein define karna hoga, ya phir isko Service Implementation se alag class mein move karna hoga
    private SystemConfigurationSearchForm systemConfigurationSearchForm;
    private ConfigurableFilterDataProvider<SystemConfig, Void, SystemConfigurationFilter> dp;
    @Autowired
    private SystemConfigImplementation systemConfigImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<SystemConfig> grid;
    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;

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
        // SystemConfigurationSearchForm mein 'getIdentifierValue()' method ke liye
        // humein is class ki zarurat padegi. Maine isko assume kiya hai.
        this.systemConfigurationSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        // Assuming SystemConfigurationSearchForm ka constructor is tarah hai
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


    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.NONE);

        Header identifierHeader = new Header();
        identifierHeader.addClassName("form-header");
        identifierHeader.setText(getTranslation("SystemConfig.Identifier"));
        Grid.Column identifierColumn = this.grid.addColumn(SystemConfig::getIdentifier)
                .setAutoWidth(true)
                .setHeader(identifierHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        identifierColumn.setKey("identifier");
        identifierColumn.setSortProperty("identifier").setSortable(true).setResizable(true);

        Header valueHeader = new Header();
        valueHeader.addClassName("form-header");
        valueHeader.setText(getTranslation("SystemConfig.Value"));

        Grid.Column valueColumn = grid.addColumn(new TextRenderer<>(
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
        valueColumn.setSortProperty("value");
        valueColumn.setSortable(true).setResizable(true);
        return grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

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

            String identifier = this.systemConfigurationSearchForm.getIdentifierValue();

            List<SystemConfig> allData = this.systemConfigImplementation.findAllSystemRecordsForDownload(
                    identifier
            );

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
                            Object value = field.get(item);

                            if (value != null) {
                                row.createCell(dataColIndex++).setCellValue(value.toString());
                            } else {
                                row.createCell(dataColIndex++).setCellValue("");
                            }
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