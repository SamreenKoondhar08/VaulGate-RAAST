package com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFTOutTracker;
import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFTOutTracker;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastFtOutSafImplementation.RaastFTOutTrackerImplementation;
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
import com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFTInTracker.RaastFTInTrackerFilter;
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
import java.text.SimpleDateFormat;
import java.util.Date;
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
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.function.Supplier;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import java.util.Collections;
import java.util.LinkedHashMap;



@Route(value="raastftouttracker", layout = MainLayout.class)
public class RaastFTOutTrackerListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(RaastFTOutTrackerListView.class);
    private Notification notification = new Notification();

    private RaastFTOutTrackerSearchForm raastFTOutTrackerSearchForm;
    private ConfigurableFilterDataProvider<RaastFTOutTracker, Void, RaastFTOutTrackerFilter> dp;

    @Autowired
    private RaastFTOutTrackerImplementation raastFTOutTrackerImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<RaastFTOutTracker> grid;
    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;

    private final SimpleDateFormat GRID_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    private final SimpleDateFormat EXCEL_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public RaastFTOutTrackerListView(RaastFTOutTrackerImplementation raastFTOutTrackerImplementation){
        this.raastFTOutTrackerImplementation = raastFTOutTrackerImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_RAAST_FT_IN_VIEW)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Raast FT Out Tracker Search Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("RaastFTOutTracker"));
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
            Logger.error("Error in detaching view(" + RaastFTOutTrackerListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.raastFTOutTrackerSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.raastFTOutTrackerSearchForm = new RaastFTOutTrackerSearchForm(this.raastFTOutTrackerImplementation, this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.raastFTOutTrackerSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.setExcelFileName("Raast_Outbound_Tracker");

        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File for CURRENT PAGE Download \n");
            this.handleExcelDownloadClick();
        });

        // --- BULK EXPORT/DOWNLOAD  Added by Samreen Koondhar on 05/11/2025----START ---
        Button downloadAllButton = new Button(getTranslation("main.DownloadAll"), VaadinIcon.DOWNLOAD.create());
        downloadAllButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        downloadAllButton.addClassName("custom-download-button");

        downloadAllButton.addClickListener(event -> {
            this.handleBulkDownloadClick();
        });
        // --- BULK EXPORT/DOWNLOAD END ---

        Component header = this.mzGrid.getTableHeader();
        if (header instanceof FlexBoxLayout) {
            ((FlexBoxLayout) header).add(downloadAllButton);
        }
        return this.mzGrid;
    }


    private void handleExcelDownloadClick() {

        this.makeExcelFile();
        if (this.mzGrid != null) {

            this.mzGrid.getDownloadExcelFileButton().getUI().ifPresent(ui -> {
                ui.access(() -> {

                    this.mzGrid.getDownloadExcelFileButton().setEnabled(true);
                });
            });
        }
    }


    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.NONE);


        ///////// Service Name
        Header serviceNameHeader = new Header();
        serviceNameHeader.addClassName("form-header");
        serviceNameHeader.setText(getTranslation("Tracker.ServiceName"));
        Grid.Column serviceNameColumn = this.grid.addColumn(RaastFTOutTracker::getServiceName)
                .setAutoWidth(true)
                .setHeader(serviceNameHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        serviceNameColumn.setKey("serviceName");
        serviceNameColumn.setSortProperty("serviceName").setSortable(true).setResizable(true);

        ///////// OrigDataElement

        Header origDataElementHeader = new Header();
        origDataElementHeader.addClassName("form-header");
        origDataElementHeader.setText(getTranslation("Tracker.OrigDataElement"));
        Grid.Column origDataElementColumn = this.grid.addColumn(RaastFTOutTracker::getOrigDataElement)
                .setAutoWidth(true)
                .setHeader(origDataElementHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        origDataElementColumn.setKey("origDataElement");
        origDataElementColumn.setSortProperty("origDataElement").setSortable(true).setResizable(true);


///////// LogDate
        Header logDateHeader = new Header();
        logDateHeader.addClassName("form-header");
        logDateHeader.setText(getTranslation("Tracker.LogDate"));

        Grid.Column logDateColumn = grid.addColumn(
                        item -> item.getLogDate() != null ? GRID_DATE_FORMAT.format(item.getLogDate()) : "N/A"
                )
                .setAutoWidth(true)
                .setHeader(logDateHeader)
                .setFlexGrow(2)
                .setTextAlign(ColumnTextAlign.START);

        logDateColumn.setKey("logDate");
        logDateColumn.setSortProperty("logDate");
        logDateColumn.setSortable(true).setResizable(true);


        return grid;
    }



    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(RaastFTOutTrackerListView) \n");

            List<RaastFTOutTracker> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("Tracker.ServiceName"),
                    getTranslation("Tracker.OrigDataElement"),
                    getTranslation("Tracker.LogDate"),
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

            for (RaastFTOutTracker raastTracker : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(raastTracker.getServiceName() != null ? raastTracker.getServiceName() : "NA");
                row.createCell(index++).setCellValue(raastTracker.getOrigDataElement() != null ? raastTracker.getOrigDataElement() : "NA");
                // New code in makeExcelFile()
                row.createCell(index++).setCellValue(raastTracker.getLogDate() != null ? GRID_DATE_FORMAT.format(raastTracker.getLogDate()) : "NA");
            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("Raast_Outbound_Tracker.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(RaastFTOutTrackerListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(RaastFTOutTrackerListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(RaastFTOutTrackerListView): \n" + ExceptionUtils.getStackTrace(e));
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

    private static final java.util.Map<String, String> EXCEL_COLUMNS_MAP = Collections.unmodifiableMap(
            new LinkedHashMap<String, String>() {{
                put("serviceName", "Service Name");
                put("origDataElement", "Original Data Element");
                put("logDate", "Log Date");
            }}
    );

    private static final List<String> EXCEL_COLUMNS_ORDER = Collections.unmodifiableList(
            new java.util.ArrayList<>(EXCEL_COLUMNS_MAP.keySet())
    );
// -------------------------------------------------------------------------


    private void handleBulkDownloadClick() {
        Logger.info("Making Excel File for ALL Data Download (RaastFTOutTracker) - ServiceName Filter Applied\n");

        try {
            RaastFTOutTrackerFilter filter = this.raastFTOutTrackerSearchForm.getCurrentFilter();

            Date logDateStart = filter.getLogDateStart();
            Date logDateEnd = logDateStart != null ? new Date() : null;


            List<RaastFTOutTracker> allData = this.raastFTOutTrackerImplementation.findAllRaastOutRecordsForDownload(
                    logDateStart,
                    logDateEnd,
                    filter.getServiceName(),
                    filter.getOrigDataElement()
            );

            if (allData.isEmpty()) {
                Notification.show(getTranslation("main.NoRecordFoundForDownload"), 3000, Notification.Position.BOTTOM_END);
                return;
            }

            Supplier<InputStream> excelGenerator = () -> {
                try {
                    ByteArrayOutputStream excelStream = new ByteArrayOutputStream();
                    Workbook workbook = new XSSFWorkbook();
                    Sheet sheet = workbook.createSheet("Raast_Outbound_Tracker");



                    Font headerFont = workbook.createFont();
                    headerFont.setBold(true);
                    org.apache.poi.ss.usermodel.CellStyle headerCellStyle = workbook.createCellStyle();
                    headerCellStyle.setFont(headerFont);
                    // -------------------------------------------------------------------------------------------------

                    Class<?> clazz = RaastFTOutTracker.class;


                    List<String> orderedFields = EXCEL_COLUMNS_ORDER;

                    int colNum = 0; // Column index
                    Row headerRow = sheet.createRow(0);

                    for (String fieldName : orderedFields) {
                        String userFriendlyName = EXCEL_COLUMNS_MAP.getOrDefault(fieldName, fieldName);

                        org.apache.poi.ss.usermodel.Cell cell = headerRow.createCell(colNum++);
                        cell.setCellValue(userFriendlyName);
                        cell.setCellStyle(headerCellStyle);
                    }
                    // -----------------------------------------------------------


                    int rowNum = 1;
                    for (RaastFTOutTracker item : allData) {
                        Row row = sheet.createRow(rowNum++);
                        colNum = 0;

                        for (String fieldName : orderedFields) {
                            try {
                                String cellValue = "NA"; // Default value

                                if (fieldName.equals("logDate")) {
                                    if (item.getLogDate() != null) {
                                        cellValue = EXCEL_DATE_FORMAT.format(item.getLogDate());
                                    }
                                } else {
                                    Field field = findField(clazz, fieldName);
                                    field.setAccessible(true);
                                    Object value = field.get(item);

                                    if (value != null) {
                                        cellValue = value.toString();
                                    }
                                }

                                row.createCell(colNum++).setCellValue(cellValue);
                            } catch (NoSuchFieldException e) {
                                row.createCell(colNum++).setCellValue("N/A");
                            } catch (Exception e) {
                                Logger.error("Error accessing field " + fieldName + ": " + e.getLocalizedMessage());
                                row.createCell(colNum++).setCellValue("ERROR");
                            }
                        }
                        // ------------------------------------------------------------------
                    }

                    // Auto size columns
                    for (int i = 0; i < orderedFields.size(); i++) {
                        sheet.autoSizeColumn(i);
                    }

                    workbook.write(excelStream);
                    workbook.close();
                    return new ByteArrayInputStream(excelStream.toByteArray());

                } catch (Exception e) {
                    Logger.error("Error during Dynamic Excel Generation for RaastFTOutTracker: " + ExceptionUtils.getStackTrace(e)); // FIX: ExceptionUtils use karna behtar hai
                    e.printStackTrace();
                    return new ByteArrayInputStream(new byte[0]);
                }
            };

            this.mzGrid.downloadAllAsExcel(this.mzGrid.getExcelFileName() , excelGenerator::get);
        } catch (Exception e) {
            Logger.error("Download All button click error (RaastFTOutTracker): " + ExceptionUtils.getStackTrace(e)); // FIX: ExceptionUtils use karna behtar hai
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
    // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 05/11/2025----END ---

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}