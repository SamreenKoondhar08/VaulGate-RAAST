package com.gmail.moeez.spring.ui.views.RaastAccessToken;

import com.gmail.moeez.spring.Backend.Models.RaastAccessToken.RaastAccessToken;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastAccessTokenImplementation.RaastAccessTokenImplementation;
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
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;

// --- BULK EXPORT/DOWNLOAD Zaroori Imports Added by Samreen koondhar on 05/11/2025 ---
import com.vaadin.flow.component.button.ButtonVariant;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.function.Supplier;
// end ------------------------------------------------------------------

/**
 * Created by Samreen Koondhar on 06/10/2025.
 */

@Route(value="raastaccesstoken", layout = MainLayout.class)
public class RaastAccessTokenListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(RaastAccessTokenListView.class);
    private final Notification notification = new Notification();

    private RaastAccessTokenSearchForm raastAccessTokenSearchForm;
    private ConfigurableFilterDataProvider<RaastAccessToken, Void, RaastAccessTokenFilter> dp;

    @Autowired
    private final RaastAccessTokenImplementation raastAccessTokenImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<RaastAccessToken> grid;
    private FlexBoxLayout flexBoxLayout;
    private final Integer PageSize = 10;

    private final SimpleDateFormat fullDateFormat = new SimpleDateFormat("HH:mm:ss");


    public RaastAccessTokenListView(RaastAccessTokenImplementation raastAccessTokenImplementation){
        this.raastAccessTokenImplementation = raastAccessTokenImplementation;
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
        Logger.info("Raast Access Token Search Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("RaastAccessToken"));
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
            Logger.error("Error in detaching view(" + RaastAccessTokenListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
    }

    private Component createContent(){

        this.raastAccessTokenSearchForm = new RaastAccessTokenSearchForm(this.raastAccessTokenImplementation, this.dp);

        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.raastAccessTokenSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        FlexBoxLayout content = new FlexBoxLayout(this.raastAccessTokenSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.setExcelFileName(getTranslation("Raast_Access_Token"));


        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File for Download (Current Page) \n");
            // Call the fixed method here
            makeExcelFile();
            this.mzGrid.getDownloadExcelFileButton().setEnabled(true);
        });

        // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 05/11/2025----START ---
        Button downloadAllButton = new Button(getTranslation("main.DownloadAll"), VaadinIcon.DOWNLOAD.create());
        downloadAllButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        downloadAllButton.addClassName("custom-download-button");

        downloadAllButton.addClickListener(event -> {
            this.handleRaastTokenBulkDownload();
        });

        Component header = this.mzGrid.getTableHeader();

        if (header instanceof FlexBoxLayout) {
            ((FlexBoxLayout) header).add(downloadAllButton);
        }
        // ----END ---

        return this.mzGrid;
    }


    private PaginatedGrid<RaastAccessToken> createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.NONE);

        // 1. ENTITY
        addColumn(RaastAccessToken::getEntity, getTranslation("AccessToken.Entity"), "entity", 1, ColumnTextAlign.START, true);

        // 2. TOKEN (Clickable/View Detail)
        addClickableTextViewDetailColumn(RaastAccessToken::getToken, getTranslation("AccessToken.Token"), "token", 3, ColumnTextAlign.START, false);

        // 3. CREATED_DATE
        addDateColumn(RaastAccessToken::getCreatedDate, getTranslation("AccessToken.CreatedDate"), "createdDate", 1);
        addTimeColumn(RaastAccessToken::getCreatedTime, getTranslation("AccessToken.CreatedTime"), "createdTime", 1);


        addColumn(RaastAccessToken::getExpiryInSec, getTranslation("AccessToken.ExpiryInSec"), "expiryInSec", 1, ColumnTextAlign.END, true);

        addClickableTextViewDetailColumn(RaastAccessToken::getRefreshToken, getTranslation("AccessToken.RefreshToken"), "refreshToken", 3, ColumnTextAlign.START, false);
        Grid.Column<RaastAccessToken> isExpiredColumn = grid.addColumn(new TextRenderer<>(
                        token -> token.getIsExpired() != null && token.getIsExpired() == 1 ? getTranslation("status.Yes") : getTranslation("status.No")))
                .setAutoWidth(true)
                .setHeader(createHeader(getTranslation("AccessToken.IsExpired")))
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.CENTER);
        isExpiredColumn.setKey("isExpired");


        isExpiredColumn.setComparator(

                (token1, token2) -> {
                    Integer val1 = token1.getIsExpired() != null ? token1.getIsExpired() : 0;
                    Integer val2 = token2.getIsExpired() != null ? token2.getIsExpired() : 0;
                    return val1.compareTo(val2);
                }
        ).setSortable(true).setResizable(true);
        addColumn(RaastAccessToken::getRefreshTokenExpiry, getTranslation("AccessToken.RefreshTokenExpiry"), "refreshTokenExpiry", 1, ColumnTextAlign.END, true);

        addColumn(RaastAccessToken::getUserType, getTranslation("AccessToken.UserType"), "userType", 1, ColumnTextAlign.START, true);

        return grid;
    }

    private String formatLongDateTime(Long dateLong, Long timeLong) {
        if (dateLong == null && timeLong == null) return "";

        try {
            if (timeLong != null) {
                String timeStr = String.format("%06d", timeLong);

                SimpleDateFormat parser = new SimpleDateFormat("HHmmss");
                Date date = parser.parse(timeStr);

                return fullDateFormat.format(date);
            }
            return "";
        } catch (Exception e) {
            Logger.error("Error formatting time: " + ExceptionUtils.getStackTrace(e));
            return timeLong != null ? String.format("%06d", timeLong) : "";
        }
    }

    private Header createHeader(String text) {
        Header header = new Header();
        header.addClassName("form-header");
        header.setText(text);
        return header;
    }

    private <T> void addColumn(ValueProvider<RaastAccessToken, T> valueProvider, String headerText, String key, int flexGrow, ColumnTextAlign textAlign, boolean sortable) {
        Grid.Column<RaastAccessToken> column = grid.addColumn(valueProvider)
                .setAutoWidth(true)
                .setHeader(createHeader(headerText))
                .setFlexGrow(flexGrow)
                .setTextAlign(textAlign);
        column.setKey(key);
        column.setSortProperty(key).setSortable(sortable).setResizable(true);
    }

    private void addDateColumn(ValueProvider<RaastAccessToken, Long> valueProvider, String headerText, String key, int flexGrow) {
        Grid.Column<RaastAccessToken> column = grid.addColumn(new TextRenderer<>(
                        token -> {
                            Long dateLong = valueProvider.apply(token);
                            if (dateLong == null) return "";
                            try {

                                return new SimpleDateFormat("M/d/yyyy").format(new SimpleDateFormat("yyyyMMdd").parse(String.valueOf(dateLong)));
                            } catch (Exception e) {
                                return String.valueOf(dateLong);
                            }
                        }))
                .setAutoWidth(true)
                .setHeader(createHeader(headerText))
                .setFlexGrow(flexGrow)
                .setTextAlign(ColumnTextAlign.START);
        column.setKey(key);
        column.setSortProperty(key).setSortable(true).setResizable(true);
    }


    private void addTimeColumn(ValueProvider<RaastAccessToken, Long> valueProvider, String headerText, String key, int flexGrow) {
        Grid.Column<RaastAccessToken> column = grid.addColumn(new TextRenderer<>(
                        token -> formatLongDateTime(null, valueProvider.apply(token))))
                .setAutoWidth(true)
                .setHeader(createHeader(headerText))
                .setFlexGrow(flexGrow)
                .setTextAlign(ColumnTextAlign.START);

        column.setKey(key);


        column.setComparator(
                (token1, token2) -> {
                    Long val1 = valueProvider.apply(token1);
                    Long val2 = valueProvider.apply(token2);

                    val1 = val1 != null ? val1 : 0L;
                    val2 = val2 != null ? val2 : 0L;

                    return val1.compareTo(val2);
                }
        ).setSortable(true).setResizable(true);
        // --------------------------------------------------------
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(RaastAccessTokenListView) \n");

            List<RaastAccessToken> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Tokens");

            String[] columns = {
                    getTranslation("AccessToken.Entity"), // 1. entity
                    getTranslation("AccessToken.Token"), // 2. token (View Detail button)
                    getTranslation("AccessToken.CreatedDate"), // 3. createdDate
                    getTranslation("AccessToken.CreatedTime"), // 4. createdDateTime
                    getTranslation("AccessToken.ExpiryInSec"), // 5. expiryInSec
                    getTranslation("AccessToken.RefreshToken"), // 6. refreshToken (View Detail button)
                    getTranslation("AccessToken.IsExpired"), // 7. isExpired
                    getTranslation("AccessToken.RefreshTokenExpiry"), // 8. refreshTokenExpiry
                    getTranslation("AccessToken.UserType") // 9. userType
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

            for (RaastAccessToken token : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);


                // 1. AccessToken.Entity
                row.createCell(index++).setCellValue(token.getEntity() != null ? token.getEntity() : "NA");

                row.createCell(index++).setCellValue(token.getToken() != null ? token.getToken() : "NA");

                // 3. AccessToken.CreatedDate
                String createdDateString;
                try {
                    // Date format M/d/yyyy
                    createdDateString = token.getCreatedDate() != null ? new SimpleDateFormat("M/d/yyyy").format(new SimpleDateFormat("yyyyMMdd").parse(String.valueOf(token.getCreatedDate()))) : "NA";
                } catch (Exception e) {
                    createdDateString = token.getCreatedDate() != null ? String.valueOf(token.getCreatedDate()) : "NA";
                }
                row.createCell(index++).setCellValue(createdDateString);

                // 4. AccessToken.CreatedTime (The issue you reported is here, ensuring String formatting is correct)
                String createdTimeString = formatLongDateTime(null, token.getCreatedTime());
                row.createCell(index++).setCellValue(createdTimeString);

                // 5. AccessToken.ExpiryInSec (Ensured String.valueOf is used)
                row.createCell(index++).setCellValue(token.getExpiryInSec() != null ? String.valueOf(token.getExpiryInSec()) : "NA");

                // 6. AccessToken.RefreshToken (This is a button in Grid, but full value in Excel)
                row.createCell(index++).setCellValue(token.getRefreshToken() != null ? token.getRefreshToken() : "NA");

                // 7. AccessToken.IsExpired
                String isExpiredString = token.getIsExpired() != null && token.getIsExpired() == 1 ? getTranslation("status.Yes") : getTranslation("status.No");
                row.createCell(index++).setCellValue(isExpiredString);

                // 8. AccessToken.RefreshTokenExpiry (Ensured String.valueOf is used)
                row.createCell(index++).setCellValue(token.getRefreshTokenExpiry() != null ? String.valueOf(token.getRefreshTokenExpiry()) : "NA");

                // 9. AccessToken.UserType
                row.createCell(index++).setCellValue(token.getUserType() != null ? token.getUserType() : "NA");

            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("Raast_Access_Token.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(RaastAccessTokenListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(RaastAccessTokenListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(RaastAccessTokenListView): \n" + ExceptionUtils.getStackTrace(e));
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

    // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 05/11/2025----START ---

    private static final java.util.Map<String, String> EXCEL_COLUMNS_MAP = Collections.unmodifiableMap(
            new LinkedHashMap<String, String>() {{

                put("entity", "Entity");
                put("token", "Token");
                put("createdDate", "Created Date");
                put("createdTime", "Created Time");
                put("expiryInSec", "Expiry (Sec)");
                put("refreshToken", "Refresh Token");
                put("isExpired", "Is Expired");
                put("refreshTokenExpiry", "Refresh Token Expiry");
                put("userType", "User Type");

            }}
    );

    private static final List<String> EXCEL_COLUMNS_ORDER = Collections.unmodifiableList(
            new java.util.ArrayList<>(EXCEL_COLUMNS_MAP.keySet())
    );

    private void handleRaastTokenBulkDownload() {
        Logger.info("Making Excel File for ALL Data Download (RaastAccessToken) \n");

        try {
            RaastAccessTokenFilter filter = this.raastAccessTokenSearchForm.getCurrentFilter();

            List<RaastAccessToken> allData = this.raastAccessTokenImplementation.findAllRaastRecordsForDownload(
                    filter.getCreatedDateStart(),
                    filter.getCreatedDateEnd(),
                    filter.getCreatedTimeStart(),
                    filter.getCreatedTimeEnd(),
                    filter.getIsExpired()
            );

            if (allData.isEmpty()) {
                Notification.show(getTranslation("main.NoRecordFoundForDownload"), 3000, Notification.Position.BOTTOM_END);
                return;
            }

            Supplier<InputStream> excelGenerator = () -> {
                try {
                    ByteArrayOutputStream excelStream = new ByteArrayOutputStream();
                    Workbook workbook = new XSSFWorkbook();
                    Sheet sheet = workbook.createSheet("Raast_Access_Token");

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
                    for (RaastAccessToken item : allData) {
                        Row row = sheet.createRow(rowNum++);
                        int dataColIndex = 0;

                        for (String fieldName : orderedFields) {

                            Field field = findField(clazz, fieldName);
                            field.setAccessible(true);
                            Object value = field.get(item);

                            String cellValue;
                            if (fieldName.equals("createdDate")) {
                                try {
                                    cellValue = value != null ? new SimpleDateFormat("M/d/yyyy").format(new SimpleDateFormat("yyyyMMdd").parse(String.valueOf(value))) : "NA";
                                } catch (Exception e) {
                                    cellValue = value != null ? String.valueOf(value) : "NA";
                                }
                            } else if (fieldName.equals("createdTime")) {
                                cellValue = formatLongDateTime(null, (Long) value);
                            } else if (fieldName.equals("isExpired")) {
                                cellValue = (value != null && (Integer) value == 1) ? getTranslation("status.Yes") : getTranslation("status.No");
                            }
                            else if (value != null) {
                                cellValue = value.toString();
                            } else {
                                cellValue = "NA";
                            }

                            row.createCell(dataColIndex++).setCellValue(cellValue);
                        }
                    }

                    for (int initializer = 0; initializer < orderedFields.size(); initializer++) {
                        sheet.autoSizeColumn(initializer);
                    }

                    workbook.write(excelStream);
                    workbook.close();
                    return new ByteArrayInputStream(excelStream.toByteArray());

                } catch (Exception e) {
                    Logger.error("Error during Dynamic Excel Generation for RaastAccessToken: " + ExceptionUtils.getStackTrace(e));
                    Notification.show(getTranslation("main.DownloadError"), 3000, Notification.Position.BOTTOM_END);
                    return new ByteArrayInputStream(new byte[0]);
                }
            };

            this.mzGrid.downloadAllAsExcel(this.mzGrid.getExcelFileName(), excelGenerator::get);


        } catch (Exception e) {
            Logger.error("Download All button click error (RaastAccessToken): " + ExceptionUtils.getStackTrace(e));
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



    private void addClickableTextViewDetailColumn(ValueProvider<RaastAccessToken, String> valueProvider,
                                                  String headerText,
                                                  String key,
                                                  int flexGrow,
                                                  ColumnTextAlign textAlign,
                                                  boolean sortable) {

        Grid.Column<RaastAccessToken> column = grid.addComponentColumn(token -> {
                    String fullText = valueProvider.apply(token);
                    if (fullText == null || fullText.isEmpty()) return new Span("NA");


                    Button viewDetailButton = new Button(getTranslation("main.Viewdetail"), new Icon(VaadinIcon.FILE_TEXT_O));


                    viewDetailButton.addClassName("document-view-button");


                    boolean hasContent = (fullText != null && !fullText.isEmpty() && !fullText.trim().equalsIgnoreCase("NA"));


                    viewDetailButton.setEnabled(hasContent);

                    viewDetailButton.getStyle().set("cursor", "pointer");

                    viewDetailButton.addClickListener(event -> {
                        if(hasContent) {
                            createTokenPopup(headerText, fullText, token.getId()).open();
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
    private Dialog createTokenPopup(String title, String content, Long id) {
        Dialog dialog = new Dialog();
        dialog.setCloseOnEsc(true);
        dialog.setCloseOnOutsideClick(true);
        dialog.setWidth("100%");
        dialog.setHeight("80%");
        dialog.getElement().getThemeList().add("no-padding");

        TextArea textArea = new TextArea();
        textArea.setValue(content != null ? content : "Token data is not available.");
        textArea.setReadOnly(true);
        textArea.setWidthFull();
        textArea.setHeightFull();

        textArea.getElement().getStyle().set("font-family", "monospace");
        textArea.getElement().getStyle().set("white-space", "pre-wrap");

        Span header = new Span(title + " (ID: " + id + ")");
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