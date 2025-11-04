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
        this.mzGrid.setExcelFileName(getTranslation("RaastAccessToken"));

        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File for Download \n");
            // Call the fixed method here
            makeExcelFile();
            this.mzGrid.getDownloadExcelFileButton().setEnabled(true);
        });
        return this.mzGrid;
    }

    private PaginatedGrid<RaastAccessToken> createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.NONE);


        addColumn(RaastAccessToken::getEntity, getTranslation("AccessToken.Entity"), "entity", 1, ColumnTextAlign.START, true);


        addClickableTextViewDetailColumn(RaastAccessToken::getToken, getTranslation("AccessToken.Token"), "token", 3, ColumnTextAlign.START, false);


        addDateColumn(RaastAccessToken::getCreatedDate, getTranslation("AccessToken.CreatedDate"), "createdDate", 1);

        Grid.Column<RaastAccessToken> createdDateTimeColumn = grid.addColumn(new TextRenderer<>(
                        token -> formatLongDateTime(token.getCreatedDate(), token.getCreatedTime())))
                .setAutoWidth(true)
                .setHeader(createHeader(getTranslation("AccessToken.CreatedTime")))
                .setFlexGrow(2)
                .setTextAlign(ColumnTextAlign.START);
        createdDateTimeColumn.setKey("createdDateTime");
        createdDateTimeColumn.setSortProperty("createdDate").setSortable(true).setResizable(true);

        addColumn(RaastAccessToken::getExpiryInSec, getTranslation("AccessToken.ExpiryInSec"), "expiryInSec", 1, ColumnTextAlign.END, true);


        addClickableTextViewDetailColumn(RaastAccessToken::getRefreshToken, getTranslation("AccessToken.RefreshToken"), "refreshToken", 3, ColumnTextAlign.START, false);

        Grid.Column<RaastAccessToken> isExpiredColumn = grid.addColumn(new TextRenderer<>(
                        token -> token.getIsExpired() != null && token.getIsExpired() == 1 ? getTranslation("status.Yes") : getTranslation("status.No")))
                .setAutoWidth(true)
                .setHeader(createHeader(getTranslation("AccessToken.IsExpired")))
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.CENTER);
        isExpiredColumn.setKey("isExpired");
        isExpiredColumn.setSortProperty("isExpired").setSortable(true).setResizable(true);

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

    /**
     * Fix: Ensured columns match Grid, especially CreatedTime, ExpiryInSec, and RefreshTokenExpiry are correctly formatted as Strings.
     */
    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(RaastAccessTokenListView) \n");

            List<RaastAccessToken> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Tokens");

            // Columns list ko Grid definition se match kiya gaya hai aur ID ko hata diya gaya hai.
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

                // Grid columns ke order mein data fill kiya gaya hai.

                // 1. AccessToken.Entity
                row.createCell(index++).setCellValue(token.getEntity() != null ? token.getEntity() : "NA");

                // 2. AccessToken.Token (This is a button in Grid, but full value in Excel)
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
                    new StreamResource("RaastAccessToken.xlsx",  new InputStreamFactory() {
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