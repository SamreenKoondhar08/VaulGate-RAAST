package com.gmail.moeez.spring.ui.views.RaastRejectCode;

import com.gmail.moeez.spring.Backend.Models.RaastRejectCode.RaastRejectCode;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastRejectCodeImplementation.RaastRejectCodeImplementation;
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
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.server.InputStreamFactory;
import com.vaadin.flow.server.StreamRegistration;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.VaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;
import java.util.List;
import java.util.stream.Collectors;
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.icon.VaadinIcon;

// --- BULK EXPORT/DOWNLOAD Zaroori Imports Added by Samreen koondhar on 05/11/2025 ---
import com.vaadin.flow.component.button.ButtonVariant;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.function.Supplier;
// end ------------------------------------------------------------------

@Route(value="raastrejectcode", layout = MainLayout.class)
public class RaastRejectCodeListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(RaastRejectCodeListView.class);
    private final Notification notification = new Notification();

    private RaastRejectCodeSearchForm raastRejectCodeSearchForm;
    private ConfigurableFilterDataProvider<RaastRejectCode, Void, RaastRejectCodeFilter> dp;

    @Autowired
    private final RaastRejectCodeImplementation raastRejectCodeImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<RaastRejectCode> grid;
    private FlexBoxLayout flexBoxLayout;
    private final Integer PageSize = 10;
    private RaastRejectCode selectedRaastRejectCode; // Ye variable ab sirf Grid selection ke liye use ho sakta hai, click event ke liye nahi

    public RaastRejectCodeListView(RaastRejectCodeImplementation raastRejectCodeImplementation){
        this.raastRejectCodeImplementation = raastRejectCodeImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_RAAST_REJECT_CODE_VIEW)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Raast Reject Code Search Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("RaastRejectCodes"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");
        }catch(Exception e){
            Logger.error("Error in onAttach: \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + RaastRejectCodeListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        // Details Drawer logic has been removed
    }

    private Component createContent(){
        this.raastRejectCodeSearchForm = new RaastRejectCodeSearchForm(this.raastRejectCodeImplementation, this.dp);

        Button searchButton = this.raastRejectCodeSearchForm.getSearchButton();
        Button resetButton = this.raastRejectCodeSearchForm.getResetButton();

        Component mzGridComponent = createMZGrid();

        if (searchButton != null) {
            searchButton.addClickListener(e -> {
                this.mzGrid.getMZGridWithHeader().setVisible(true);
                this.mzGrid.getGrid().getDataProvider().refreshAll();
            });
        }

        if (resetButton != null) {
            resetButton.addClickListener(e -> {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
            });
        }

        this.raastRejectCodeSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), mzGridComponent);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        FlexBoxLayout content = new FlexBoxLayout(this.raastRejectCodeSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.setExcelFileName(getTranslation("RaastRejectCodes"));


        String originalFileName = getTranslation("raastrejectcode");

        String cleanedFileName = originalFileName.replaceAll("[^a-zA-Z0-9\\s]", "_");
        cleanedFileName = cleanedFileName.replaceAll("_{2,}", "_")
                .replaceAll("^_|_$", "");

        if (cleanedFileName.isEmpty()) {
            cleanedFileName = "raastrejectcode";
        }

        this.mzGrid.setExcelFileName(cleanedFileName);


        // Download Current Page Button Logic
        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File for Download (Current Page) \n");
            makeExcelFile();
            this.mzGrid.getDownloadExcelFileButton().setEnabled(true);
        });

        // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 05/11/2025----START ---
        Button downloadAllButton = new Button(getTranslation("main.DownloadAll"), VaadinIcon.DOWNLOAD.create());
        downloadAllButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        downloadAllButton.addClassName("custom-download-button");

        downloadAllButton.addClickListener(event -> {
            this.handleRaastRejectCodeBulkDownload();
        });

        Component header = this.mzGrid.getTableHeader();

        if (header instanceof FlexBoxLayout) {
            ((FlexBoxLayout) header).add(downloadAllButton);
        }
        // ----END ---

        return this.mzGrid;
    }

    private PaginatedGrid<RaastRejectCode> createGrid() {
        this.grid = new PaginatedGrid<>();
        // Single selection mode rakha gaya hai
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        // Row Click Listener ko poora hata diya gaya hai.
        // Ab row click par koi action nahi hoga (no notification, no detail view).
        // Selection phir bhi kaam karegi agar aapko selected item ki zaroorat ho.
        // this.grid.addItemClickListener(event -> { ... }) removed.


        // 1. SystemRespCode
        addColumn(
                rejectCode -> rejectCode.getSystemRespCode() != null ? rejectCode.getSystemRespCode() : "NA",
                getTranslation("RaastRejectCode.SystemRespCode"),
                "systemRespCode",
                1,
                ColumnTextAlign.START,
                true
        );

        // 2. Code
        addColumn(
                rejectCode -> rejectCode.getCode() != null ? rejectCode.getCode() : "NA",
                getTranslation("RaastRejectCode.Code"),
                "code",
                1,
                ColumnTextAlign.START,
                true
        );

        // 3. Description
        addColumn(
                rejectCode -> rejectCode.getDescription() != null ? rejectCode.getDescription() : "NA",
                getTranslation("RaastRejectCode.Description"),
                "description",
                2,
                ColumnTextAlign.START,
                true
        );


        return grid;
    }

    private Header createHeader(String translationKey) {
        Header header = new Header();
        header.addClassName("form-header");
        header.setText(translationKey);
        return header;
    }

    private <T> void addColumn(ValueProvider<RaastRejectCode, T> valueProvider, String headerTextKey, String property, int flexGrow, ColumnTextAlign align, boolean sortable) {
        Grid.Column<RaastRejectCode> column = grid.addColumn(valueProvider)
                .setAutoWidth(true)
                .setHeader(createHeader(headerTextKey))
                .setFlexGrow(flexGrow)
                .setTextAlign(align);
        column.setKey(property);
        if (sortable) {
            column.setSortProperty(property).setSortable(true).setResizable(true);
        }
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    // makeExcelFile method (Current Page Download)
    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(RaastRejectCodeListView) \n");

            List<RaastRejectCode> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();
            String originalName = getTranslation("RaastRejectCodes");
            String worksheetAndFileName = originalName.isEmpty() ? "RaastRejectCodes" : originalName;
            XSSFSheet sheet = workbook.createSheet(worksheetAndFileName);
            String downloadFileName = worksheetAndFileName + ".xlsx";

            // --- HEADER CREATION ---
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);

            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerFont);

            List<String> orderedFields = EXCEL_COLUMNS_ORDER;

            Row headerRow = sheet.createRow(0);
            int headerColIndex = 0;
            for (String fieldName : orderedFields) {
                String userFriendlyName = EXCEL_COLUMNS_MAP.getOrDefault(fieldName, fieldName);

                Cell cell = headerRow.createCell(headerColIndex++);
                cell.setCellValue(userFriendlyName);
                cell.setCellStyle(headerCellStyle);
            }
            // --- DATA FILLING ---
            int rowNum = 1;
            for (RaastRejectCode item : list) {
                Row row = sheet.createRow(rowNum++);
                int dataColIndex = 0;

                Class<?> clazz = item.getClass();

                for (String fieldName : orderedFields) {

                    Field field = findField(clazz, fieldName);
                    field.setAccessible(true);
                    Object value = field.get(item);

                    if (value != null) {
                        row.createCell(dataColIndex++).setCellValue(value.toString());
                    } else {
                        row.createCell(dataColIndex++).setCellValue("NA");
                    }
                }
            }
            // Auto size columns
            for (int i = 0; i < orderedFields.size(); i++) {
                sheet.autoSizeColumn(i);
            }


            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource(downloadFileName,  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );

            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(RaastRejectCodeListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(RaastRejectCodeListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(RaastRejectCodeListView): \n" + ExceptionUtils.getStackTrace(e));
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

    // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 05/11/2025----START ---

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


    private static final java.util.Map<String, String> EXCEL_COLUMNS_MAP = Collections.unmodifiableMap(
            new LinkedHashMap<String, String>() {{
                put("systemRespCode", "System Response Code");
                put("code", "Code");
                put("description", "Description");
            }}
    );

    private static final List<String> EXCEL_COLUMNS_ORDER = Collections.unmodifiableList(
            new java.util.ArrayList<>(EXCEL_COLUMNS_MAP.keySet())
    );

    // handleRaastRejectCodeBulkDownload method (Download All)
    private void handleRaastRejectCodeBulkDownload() {
        Logger.info("Making Excel File for ALL Data Download (RaastRejectCodes) \n");

        try {

            RaastRejectCodeFilter filter = this.raastRejectCodeSearchForm.getCurrentFilter();

            List<RaastRejectCode> allData = this.raastRejectCodeImplementation.findAllRaastRejectCodeForDownload(
                    filter.getSystemRespCodeFilter(),
                    filter.getCodeFilter(),
                    filter.getDescriptionFilter()
            );


            if (allData.isEmpty()) {
                Notification.show(getTranslation("main.NoRecordFoundForDownload"), 3000, Notification.Position.BOTTOM_END);
                return;
            }

            Supplier<InputStream> excelGenerator = () -> {
                try {
                    ByteArrayOutputStream excelStream = new ByteArrayOutputStream();
                    Workbook workbook = new XSSFWorkbook();
                    Sheet sheet = workbook.createSheet("RaastRejectCodes");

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
                    for (RaastRejectCode item : allData) {
                        Row row = sheet.createRow(rowNum++);
                        int dataColIndex = 0;

                        for (String fieldName : orderedFields) {

                            Field field = findField(clazz, fieldName);
                            field.setAccessible(true);
                            Object value = field.get(item);

                            if (value != null) {
                                row.createCell(dataColIndex++).setCellValue(value.toString());
                            } else {
                                row.createCell(dataColIndex++).setCellValue("NA");
                            }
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
                    Logger.error("Error during Dynamic Excel Generation for RaastRejectCode: " + ExceptionUtils.getStackTrace(e));
                    e.printStackTrace();
                    return new ByteArrayInputStream(new byte[0]);
                }
            };

            // Download trigger
            this.mzGrid.downloadAllAsExcel(this.mzGrid.getExcelFileName() , excelGenerator::get);

            Logger.info("Bulk Download completed successfully (RaastRejectCode) \n");


        } catch (Exception e) {
            Logger.error("Download All button click error (RaastRejectCode): " + ExceptionUtils.getStackTrace(e));
            Notification.show(getTranslation("main.DownloadError"), 3000, Notification.Position.BOTTOM_END);
        }
    }
    // end ------------------------------------------------------------------
}