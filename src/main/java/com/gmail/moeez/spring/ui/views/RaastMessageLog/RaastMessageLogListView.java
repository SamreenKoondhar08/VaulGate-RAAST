package com.gmail.moeez.spring.ui.views.RaastMessageLog;

import com.gmail.moeez.spring.Backend.Models.RaastMessageLog.RaastMessageLog;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastMessageLogImplementation.RaastMessageLogImplementation;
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

import java.time.format.DateTimeFormatter;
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
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;


/**
 * Created by Samreen Koondhar on 2025/10/28.
 */

@Route(value="raastmessagelog", layout = MainLayout.class)
public class RaastMessageLogListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(RaastMessageLogListView.class);
    private final Notification notification = new Notification();

    private RaastMessageLogSearchForm raastMessageLogSearchForm;
    private ConfigurableFilterDataProvider<RaastMessageLog, Void, RaastMessageLogFilter> dp;

    @Autowired
    private final RaastMessageLogImplementation raastMessageLogImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<RaastMessageLog> grid;
    private FlexBoxLayout flexBoxLayout;
    private final Integer PageSize = 10;
    private final DateTimeFormatter localDateFormatter = DateTimeFormatter.ofPattern("M/d/yyyy");

    public RaastMessageLogListView(RaastMessageLogImplementation raastMessageLogImplementation){
        this.raastMessageLogImplementation = raastMessageLogImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {

        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_RAAST_ACCESS_TOKEN_VIEW)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Raast Message Log Search Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("RaastMessageLog"));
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
            Logger.error("Error in detaching view(" + RaastMessageLogListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
    }

    private Component createContent(){
        this.raastMessageLogSearchForm = new RaastMessageLogSearchForm(this.raastMessageLogImplementation, this.dp);

        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.raastMessageLogSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        FlexBoxLayout content = new FlexBoxLayout(this.raastMessageLogSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.setExcelFileName(getTranslation("RaastMessageLog"));

        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File for Download \n");
            makeExcelFile();
            this.mzGrid.getDownloadExcelFileButton().setEnabled(true);
        });
        return this.mzGrid;
    }

    private PaginatedGrid<RaastMessageLog> createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.NONE);

        // 1. TRACE_REF_NUM
        addColumn(RaastMessageLog::getTraceRefNum, getTranslation("MessageLog.TraceRefNum"), "traceRefNum", 1, ColumnTextAlign.START, true);

        // 2. MSG_TYPE
        addColumn(RaastMessageLog::getMsgType, getTranslation("MessageLog.MsgType"), "msgType", 1, ColumnTextAlign.START, true);

        // 3. MESSAGE_CONTENT (Clickable/View Detail)
        addClickableTextViewDetailColumn(RaastMessageLog::getMessageContent, getTranslation("MessageLog.MessageContent"), "messageContent", 3, ColumnTextAlign.START, false);

        // 4. DIRECTION
        addColumn(RaastMessageLog::getDirection, getTranslation("MessageLog.Direction"), "direction", 1, ColumnTextAlign.CENTER, true);

        // 5. LOG_DATE (LocalDate)
        addLocalDateColumn(RaastMessageLog::getLogDate, getTranslation("MessageLog.LogDate"), "logDate", 1);


        return grid;
    }

    private Header createHeader(String text) {
        Header header = new Header();
        header.addClassName("form-header");
        header.setText(text);
        return header;
    }

    private <T> void addColumn(ValueProvider<RaastMessageLog, T> valueProvider, String headerText, String key, int flexGrow, ColumnTextAlign textAlign, boolean sortable) {
        Grid.Column<RaastMessageLog> column = grid.addColumn(valueProvider)
                .setAutoWidth(true)
                .setHeader(createHeader(headerText))
                .setFlexGrow(flexGrow)
                .setTextAlign(textAlign);
        column.setKey(key);
        column.setSortProperty(key).setSortable(sortable).setResizable(true);
    }

    private void addLocalDateColumn(ValueProvider<RaastMessageLog, java.time.LocalDate> valueProvider, String headerText, String key, int flexGrow) {
        Grid.Column<RaastMessageLog> column = grid.addColumn(new TextRenderer<>(
                        log -> {
                            java.time.LocalDate date = valueProvider.apply(log);
                            return date != null ? date.format(localDateFormatter) : "";
                        }))
                .setAutoWidth(true)
                .setHeader(createHeader(headerText))
                .setFlexGrow(flexGrow)
                .setTextAlign(ColumnTextAlign.START);
        column.setKey(key);
        column.setSortProperty(key).setSortable(true).setResizable(true);
    }

    /**
     * Data ko Excel file mein generate karna.
     */
    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(RaastMessageLogListView) \n");

            List<RaastMessageLog> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet(getTranslation("RaastMessageLog"));


            String[] columns = {
                    getTranslation("MessageLog.TraceRefNum"),
                    getTranslation("MessageLog.MsgType"),
                    getTranslation("MessageLog.MessageContent"),
                    getTranslation("MessageLog.Direction"),
                    getTranslation("MessageLog.LogDate")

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

            for (RaastMessageLog log : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);

                // 1. TRACE_REF_NUM
                row.createCell(index++).setCellValue(log.getTraceRefNum() != null ? log.getTraceRefNum() : "NA");

                // 2. MSG_TYPE
                row.createCell(index++).setCellValue(log.getMsgType() != null ? log.getMsgType() : "NA");

                // 3. MESSAGE_CONTENT

                row.createCell(index++).setCellValue(log.getMessageContent() != null ? log.getMessageContent() : "NA");

                // 4. DIRECTION
                row.createCell(index++).setCellValue(log.getDirection() != null ? log.getDirection() : "NA");

                // 5. LOG_DATE (LocalDate)
                String logDateString = log.getLogDate() != null ? log.getLogDate().format(localDateFormatter) : "NA";
                row.createCell(index++).setCellValue(logDateString);
            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("RaastMessageLog.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(RaastMessageLogListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(RaastMessageLogListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(RaastMessageLogListView): \n" + ExceptionUtils.getStackTrace(e));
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

    private void addClickableTextViewDetailColumn(ValueProvider<RaastMessageLog, String> valueProvider,
                                                  String headerText,
                                                  String key,
                                                  int flexGrow,
                                                  ColumnTextAlign textAlign,
                                                  boolean sortable) {

        Grid.Column<RaastMessageLog> column = grid.addComponentColumn(log -> {
                    String fullText = valueProvider.apply(log);
                    if (fullText == null || fullText.isEmpty()) return new Span("NA");


                    Button viewDetailButton = new Button(getTranslation("main.Viewdetail"), new Icon(VaadinIcon.FILE_TEXT_O));


                    viewDetailButton.addClassName("document-view-button");


                    boolean hasContent = (fullText != null && !fullText.isEmpty() && !fullText.trim().equalsIgnoreCase("NA"));


                    viewDetailButton.setEnabled(hasContent);

                    viewDetailButton.getStyle().set("cursor", "pointer");

                    viewDetailButton.addClickListener(event -> {
                        if(hasContent) {
                            createLogPopup(headerText, fullText, log.getTraceRefNum()).open();
                        }
                    });

                    if (!hasContent) {
                        return new Span(getTranslation("main.NA"));
                    }

                    return viewDetailButton;

                }).setAutoWidth(true)
                .setHeader(createHeader(headerText))
                .setFlexGrow(flexGrow)
                .setTextAlign(textAlign);

        column.setKey(key);
        column.setSortProperty(key).setSortable(false).setResizable(true);
    }

    private Dialog createLogPopup(String title, String content, String traceRefNum) {
        Dialog dialog = new Dialog();
        dialog.setCloseOnEsc(true);
        dialog.setCloseOnOutsideClick(true);
        dialog.setWidth("100%");
        dialog.setHeight("80%");
        dialog.getElement().getThemeList().add("no-padding");

        TextArea textArea = new TextArea();
        textArea.setValue(content != null ? content : "Message content is not available.");
        textArea.setReadOnly(true);
        textArea.setWidthFull();
        textArea.setHeightFull();

        textArea.getElement().getStyle().set("font-family", "monospace");
        textArea.getElement().getStyle().set("white-space", "pre-wrap");

        Span header = new Span(title + " (" + getTranslation("MessageLog.TraceRefNum") + ": " + traceRefNum + ")");
        header.getStyle().set("font-weight", "bold");
        header.getStyle().set("padding", "var(--lumo-space-s)");

        VerticalLayout dialogLayout = new VerticalLayout(header, textArea);
        dialogLayout.setSpacing(false);
        dialogLayout.setPadding(false);
        dialogLayout.setHeightFull();
        dialogLayout.setWidthFull();

        textArea.getElement().getStyle().set("padding", "var(--lumo-space-s)");


        Button closeButton = new Button(getTranslation("main.Close"), event -> dialog.close());
        closeButton.addClickShortcut(Key.ESCAPE);

        VerticalLayout mainLayout = new VerticalLayout(dialogLayout, closeButton);
        mainLayout.setSpacing(true);
        mainLayout.setPadding(true);
        mainLayout.setAlignItems(Alignment.END);

        dialog.add(mainLayout);
        return dialog;
    }
}