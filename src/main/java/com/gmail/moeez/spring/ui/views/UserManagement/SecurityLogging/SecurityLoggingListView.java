package com.gmail.moeez.spring.ui.views.UserManagement.SecurityLogging;

import com.gmail.moeez.spring.Backend.Models.User.SecurityLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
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
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.KeyNotifier;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.data.renderer.ComponentRenderer;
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

@Route(value="security-logging", layout = MainLayout.class)
public class SecurityLoggingListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(SecurityLoggingListView.class);
    private Notification notification = new Notification();
    private SecurityLoggingSearchForm securityLoggingSearchForm;

    @Autowired
    private SecurityLogImplementation securityLogImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<SecurityLog> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_SECURITY_LOGGING_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }

        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    public SecurityLoggingListView(SecurityLogImplementation securityLogImplementation) {
        this.securityLogImplementation = securityLogImplementation;
    }


    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Security Logging Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("main.SecurityLogging"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();

            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
            Logger.error("Error in attaching view(Security Logging): \n" + ExceptionUtils.getStackTrace(e));

        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.securityLoggingSearchForm.setMzGrid(this.mzGrid);

        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);
        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.Details"));
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        } );

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

    private void showDetails(SecurityLog entity) {
        detailsDrawer.setContent(new SecurityLoggingSliderDetails(entity));

        /// Added by Hiba 17 Nov for logs
        log(entity);
        ///
        detailsDrawer.show();
//        secLog(UserAction.VIEW, entity);
    }


    ////// Added by Hiba 17 Nov for logs
    public void log(SecurityLog entity){

        Logger.info("The SecurityLogging Grid selected , Access Name: "+entity.getAccessName() + "\n");

    }
    /////


    private Component createSearchForm() {
        this.securityLoggingSearchForm = new SecurityLoggingSearchForm(this.securityLogImplementation);
        FlexBoxLayout content = new FlexBoxLayout(this.securityLoggingSearchForm);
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

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();

        this.grid.addItemClickListener(e -> {
            if(UserSessionUtility.checkUserHasPermission(Access.VDN_SECURITY_LOGGING_VIEW)) {
                showDetails(e.getItem());
            }
        });

        Header usernameHeader = new Header();
        usernameHeader.addClassName("form-header");
        usernameHeader.setText(getTranslation("SecurityLog.username"));
        Grid.Column username = this.grid.addColumn(SecurityLog:: getUsername)
                .setAutoWidth(true)
                .setHeader(usernameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        username.setKey("username");
        username.setSortProperty("username").setSortable(true).setResizable(true);

        Header actionHeader = new Header();
        actionHeader.addClassName("form-header");
        actionHeader.setText(getTranslation("SecurityLog.action"));
        Grid.Column action = grid.addColumn(SecurityLog::getAction)
                .setAutoWidth(true)
                .setHeader(actionHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        action.setKey("action");
        action.setSortProperty("action");
        action.setSortable(true).setResizable(true);

        Header accessNameHeader = new Header();
        accessNameHeader.addClassName("form-header");
        accessNameHeader.setText(getTranslation("SecurityLog.accessName"));
        Grid.Column accessName = this.grid.addColumn(SecurityLog:: getAccessName)
                .setAutoWidth(true)
                .setHeader(accessNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        accessName.setKey("accessName");
        accessName.setSortProperty("accessName").setSortable(true).setResizable(true);

        Header requestIpHeader = new Header();
        requestIpHeader.addClassName("form-header");
        requestIpHeader.setText(getTranslation("SecurityLog.requestIp"));
        Grid.Column requestIp = this.grid.addColumn(SecurityLog:: getRequestIp)
                .setAutoWidth(true)
                .setHeader(requestIpHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        requestIp.setKey("requestIp");
        requestIp.setSortProperty("requestIp").setSortable(true).setResizable(true);

        Header logLevelHeader = new Header();
        logLevelHeader.addClassName("form-header");
        logLevelHeader.setText(getTranslation("SecurityLog.logLevel"));
        Grid.Column logLevel = this.grid.addColumn(SecurityLog:: getLogLevel)
                .setAutoWidth(true)
                .setHeader(logLevelHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        logLevel.setKey("logLevel");
        logLevel.setSortProperty("logLevel").setSortable(true).setResizable(true);

        Header logTimeHeader = new Header();
        logTimeHeader.addClassName("form-header");
        logTimeHeader.setText(getTranslation("SecurityLog.logTime"));
        Grid.Column logTime = grid.addColumn(securityLog ->  securityLog.getActivityTime() != null ?
                UIUtils.getLocalDateTime(securityLog.getActivityTime()) : "NA")
                .setAutoWidth(true)
                .setHeader(logTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        logTime.setKey("logTime");
        logTime.setSortProperty("logTime");
        logTime.setSortable(true).setResizable(true);

        return grid;
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(SecurityLoggingListView) \n");

            List<SecurityLog> securityLogs = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {getTranslation("SecurityLog.username"),
                    getTranslation("SecurityLog.action"),
                    getTranslation("SecurityLog.accessName"),
                    getTranslation("SecurityLog.requestIp"),
                    getTranslation("SecurityLog.logLevel"),
                    getTranslation("SecurityLog.logTime")
            };
            int rowNum = 0;
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerFont);
            // Create a Row
            Row headerRow = sheet.createRow(0);

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
                Cell cell = headerRow.createCell(initializer);
                cell.setCellValue(columns[initializer]);
                cell.setCellStyle(headerCellStyle);
            }

            for (SecurityLog data : securityLogs) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(data.getUsername() != null ? data.getUsername() : "NA");
                row.createCell(index++).setCellValue(data.getAction() != null ? data.getAction().toString() : "NA");
                row.createCell(index++).setCellValue(data.getAccessName() != null ? data.getAccessName() : "NA");
                row.createCell(index++).setCellValue(data.getRequestIp() != null ? data.getRequestIp() : "NA");
                row.createCell(index++).setCellValue(data.getLogLevel() != null ? data.getLogLevel().name() : "NA");
                row.createCell(index++).setCellValue(data.getActivityTime() != null ? UIUtils.getLocalDateTime(data.getActivityTime()) : "NA");
            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("grid.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(SecurityLoggingListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(SecurityLoggingListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(SecurityLoggingListView): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private byte[] convertToByteArray(XSSFWorkbook workbook) throws Exception{
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            workbook.write(bos);
        }
        //Very important , never remove or never not use
        finally {
            bos.close();
        }
        return bos.toByteArray();
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}