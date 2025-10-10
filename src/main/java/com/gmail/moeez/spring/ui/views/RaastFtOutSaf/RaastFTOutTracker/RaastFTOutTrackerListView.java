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
        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            makeExcelFile();
            this.mzGrid.getDownloadExcelFileButton().setEnabled(true);
        });
        return this.mzGrid;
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

        Grid.Column origDataElementColumn = grid.addColumn(new TextRenderer<RaastFTOutTracker>(
                        RaastFTOutTracker::getOrigDataElement))
                .setAutoWidth(true)
                .setHeader(origDataElementHeader)
                .setFlexGrow(2)
                .setTextAlign(ColumnTextAlign.START);

        origDataElementColumn.setKey("origDataElement");
        origDataElementColumn.setSortable(false).setResizable(true);

///////// LogDate
        Header logDateHeader = new Header();
        logDateHeader.addClassName("form-header");
        logDateHeader.setText(getTranslation("Tracker.LogDate"));
        Grid.Column logDateColumn = grid.addColumn(RaastFTOutTracker::getFormattedLogDate)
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
                row.createCell(index++).setCellValue(raastTracker.getFormattedLogDate());
            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("RaastOutTracker.xlsx",  new InputStreamFactory() {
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

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}