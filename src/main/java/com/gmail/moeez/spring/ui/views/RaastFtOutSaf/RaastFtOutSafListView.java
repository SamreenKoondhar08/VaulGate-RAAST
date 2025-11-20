package com.gmail.moeez.spring.ui.views.RaastFtOutSaf;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFtOutSaf;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastFtOutSafImplementation.RaastFtOutSafImplementation;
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
import com.gmail.moeez.spring.ui.views.RaastAccessToken.RaastAccessTokenFilter;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.UI;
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
import com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFtOutSafFilter;
import com.vaadin.flow.data.renderer.TextRenderer;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.function.Supplier;
import java.util.Date;
import java.lang.reflect.Field;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.util.List;
import org.apache.poi.ss.usermodel.Font;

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
import java.util.Comparator;
/**
 * Created by Samreen Koondhar on 30/09/2025.
 */
@Route(value="raastoutboundlog", layout = MainLayout.class)
public class RaastFtOutSafListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(RaastFtOutSafListView.class);
    private final Notification notification = new Notification();
    private RaastFtOutSafSearchForm raastFtOutSafSearchForm;
    private ConfigurableFilterDataProvider<RaastFtOutSaf, Void, RaastFtOutSafFilter> dp;
    @Autowired
    private final RaastFtOutSafImplementation raastFtOutSafImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<RaastFtOutSaf> grid;
    private FlexBoxLayout flexBoxLayout;
    private final Integer PageSize = 10;
    private String naValue;

    public RaastFtOutSafListView(RaastFtOutSafImplementation raastFtOutSafImplementation){
        this.raastFtOutSafImplementation = raastFtOutSafImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_RAAST_SAF_OUT_VIEW)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Raast Outbound Log Search Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("Raast Fund Transfer Outbound SAF Records"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            this.naValue = getTranslation("main.NA");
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
            Logger.error("Error in detaching view(" + RaastFtOutSafListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.raastFtOutSafSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.raastFtOutSafSearchForm = new RaastFtOutSafSearchForm(this.raastFtOutSafImplementation, this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.raastFtOutSafSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.setExcelFileName("Raast_Fund_Transfer_Outbound_SAF_Records");

        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File for CURRENT PAGE Download \n");
            this.makeExcelFile();
        });

        // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 04/11/2025----START ---
        Button downloadAllButton = new Button(getTranslation("main.DownloadAll"), VaadinIcon.DOWNLOAD.create());
        downloadAllButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        downloadAllButton.addClassName("custom-download-button");

        downloadAllButton.addClickListener(event -> {
            this.handleRaastFtOutSafBulkDownload();
        });
        // ----END ---

        Component header = this.mzGrid.getTableHeader();

        if (header instanceof FlexBoxLayout) {
            ((FlexBoxLayout) header).add(downloadAllButton);
        }

        return this.mzGrid;
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.NONE);

        // --- Txn Ref Num Column ---
        Header txnRefNumHeader = new Header();
        txnRefNumHeader.addClassName("form-header");
        txnRefNumHeader.setText(getTranslation("RaastFtOutSaf.TxnRefNum"));
        Grid.Column txnRefNumColumn = this.grid.addColumn(RaastFtOutSaf::getTxnRefNum)
                .setAutoWidth(true)
                .setHeader(txnRefNumHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        txnRefNumColumn.setKey("txnRefNum").setSortProperty("txnRefNum").setSortable(true).setResizable(true);

        // --- Service Name Column ---
        Header serviceNameHeader = new Header();
        serviceNameHeader.addClassName("form-header");
        serviceNameHeader.setText(getTranslation("RaastFtOutSaf.ServiceName"));
        Grid.Column serviceNameColumn = this.grid.addColumn(RaastFtOutSaf::getServiceName)
                .setAutoWidth(true)
                .setHeader(serviceNameHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        serviceNameColumn.setKey("serviceName").setSortProperty("serviceName").setSortable(true).setResizable(true);


//        Header txnHeader = new Header();
//        txnHeader.addClassName("form-header");
//        txnHeader.setText(getTranslation("RaastFtOutSaf.Transaction"));
//        Grid.Column txnColumn = this.grid.addColumn(raast -> {
//
//                    Object value = raast.getTransaction();
//
//                    if (value == null) {
//                        return naValue;
//                    }
//                    return value.toString();
//                })
//                .setAutoWidth(true)
//                .setHeader(txnHeader)
//                .setTextAlign(ColumnTextAlign.END);
//        txnColumn.setKey("transaction").setSortProperty("transaction").setSortable(true).setResizable(true);


        // --- Counter Column ---
        Header counterHeader = new Header();
        counterHeader.addClassName("form-header");
        counterHeader.setText(getTranslation("RaastFtOutSaf.Counter"));
        Grid.Column counterColumn = this.grid.addColumn(RaastFtOutSaf::getCounter)
                .setAutoWidth(true)
                .setHeader(counterHeader)
                .setTextAlign(ColumnTextAlign.END);
        counterColumn.setKey("counter").setSortProperty("counter").setSortable(true).setResizable(true);

        // --- Log Date Column ---
        Header logDateHeader = new Header();
        logDateHeader.addClassName("form-header");
        logDateHeader.setText(getTranslation("RaastFtOutSaf.LogDate"));
        Grid.Column logDateColumn = this.grid.addColumn(RaastFtOutSaf::getLogDate)
                .setAutoWidth(true)
                .setHeader(logDateHeader)
                .setTextAlign(ColumnTextAlign.START);
        logDateColumn.setKey("logDate").setSortProperty("logDate").setSortable(true).setResizable(true);

        // --- DOCUMENT Column (Button Renderer) ---
        Header documentHeader = new Header();
        documentHeader.addClassName("form-header");
        documentHeader.setText(getTranslation("RaastFtOutSaf.Document"));
        Grid.Column documentColumn = this.grid.addComponentColumn(raast -> {
                    Button viewButton = new Button(getTranslation("main.ViewDocument"), VaadinIcon.FILE_TEXT.create());
                    viewButton.addClickListener(event -> createDocumentPopup(raast.getDocument(), raast.getId()).open());
                    viewButton.setEnabled(raast.getDocument() != null && !raast.getDocument().trim().isEmpty());
                    return viewButton;
                })
                .setAutoWidth(true)
                .setHeader(documentHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.CENTER);
        documentColumn.setKey("document").setSortable(false).setResizable(false);

        // --- INQUIRY_DOCUMENT Column (Button Renderer) ---
        Header inquiryDocumentHeader = new Header();
        inquiryDocumentHeader.addClassName("form-header");
        inquiryDocumentHeader.setText(getTranslation("RaastFtOutSaf.InquiryDocument"));
        Grid.Column inquiryDocumentColumn = this.grid.addComponentColumn(raast -> {
                    Button viewButton = new Button(getTranslation("main.ViewInquiry"), VaadinIcon.FILE_TEXT.create());
                    viewButton.addClickListener(event -> createInquiryDocumentPopup(raast.getInquiryDocument(), raast.getId()).open());
                    viewButton.setEnabled(raast.getInquiryDocument() != null && !raast.getInquiryDocument().trim().isEmpty());
                    return viewButton;
                })
                .setAutoWidth(true)
                .setHeader(inquiryDocumentHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.CENTER);
        inquiryDocumentColumn.setKey("inquiryDocument").setSortable(false).setResizable(false);


        // --- NEW: RETRANSMIT ACTION COLUMN ---
        Header retransmitHeader = new Header();
        retransmitHeader.addClassName("form-header");
        retransmitHeader.setText(getTranslation("main.Action")); // Use a generic header

        Grid.Column retransmitActionColumn = this.grid.addComponentColumn(raastRecord -> {

                    // 1. CRITERIA CHECK: (is_only_reversal is null or is_only_reversal= '0') AND counter <= 0 AND (respcode is null or respcode != '200')
                    boolean isReadyForRetransmit =
                            (raastRecord.getIsOnlyReversal() == null || raastRecord.getIsOnlyReversal().equals("0"))
                                    && (raastRecord.getCounter() != null && raastRecord.getCounter() <= 0)
                                    && (raastRecord.getRespcode() == null || !raastRecord.getRespcode().equals("200"));

                    if (isReadyForRetransmit) {
                        // If the criteria matches, display the Retransmit Button
                        Button retransmitButton = new Button(getTranslation("main.Retransmit"));
                        retransmitButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_SMALL);
                        retransmitButton.setIcon(VaadinIcon.REFRESH.create());

                        retransmitButton.addClickListener(event -> {

                            // Call the service on button click
                            try {
                                // 2. BACKEND SERVICE CALL
                                raastFtOutSafImplementation.updateForRetransmit(raastRecord.getId());

                                Notification.show(getTranslation("main.RetransmitSignalSet") + " (ID: " + raastRecord.getId() + ")", 3000, Notification.Position.BOTTOM_END);

                                // 3. GRID ROW REFRESH
                                // Force the Grid to re-render this row, so the button disappears
                                this.grid.getDataProvider().refreshItem(raastRecord);

                                secLog(UserAction.UPDATE, "Retransmit signal set for RAAST_FT_OUT_SAF ID: " + raastRecord.getId());

                            } catch (Exception e) {
                                Logger.error("Error setting retransmit signal for ID: " + raastRecord.getId() + "\n" + e.getLocalizedMessage());
                                Notification.show(getTranslation("main.RetransmitFailed"), 5000, Notification.Position.BOTTOM_END);
                            }
                        });

                        return retransmitButton;
                    } else {
                        // If the criteria does not match, do not display the button
                        return new Span("-");
                    }
                })
                .setWidth("150px") //
                .setHeader(retransmitHeader)
                // .setFlexGrow(0) // Remove kiya gaya
                .setTextAlign(ColumnTextAlign.CENTER);

        retransmitActionColumn.setKey("retransmitAction").setSortable(false).setResizable(false);
// --- END: RETRANSMIT ACTION COLUMN ---

        // --- Is Deleted Column (TextRenderer Logic Applied for 'Yes'/'No') ---
        Header isDeletedHeader = new Header();
        isDeletedHeader.addClassName("form-header");
        isDeletedHeader.setText(getTranslation("RaastFtOutSaf.IsDeleted"));
        Grid.Column isDeletedColumn = this.grid.addColumn(raast -> {
                    String deleted = raast.getIsDeleted();
                    if ("1".equals(deleted) || "Y".equalsIgnoreCase(deleted)) return getTranslation("main.Yes");
                    if ("0".equals(deleted) || "N".equalsIgnoreCase(deleted)) return getTranslation("main.No");
                    return deleted;
                })
                .setAutoWidth(true)
                .setHeader(isDeletedHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isDeletedColumn.setKey("isDeleted").setSortProperty("isDeleted").setSortable(true).setResizable(true);

        // --- Resp Code Column ---
        Header respCodeHeader = new Header();
        respCodeHeader.addClassName("form-header");
        respCodeHeader.setText(getTranslation("RaastFtOutSaf.RespCode"));
        Grid.Column respCodeColumn = this.grid.addColumn(RaastFtOutSaf::getRespcode)
                .setAutoWidth(true)
                .setHeader(respCodeHeader)
                .setTextAlign(ColumnTextAlign.START);
        respCodeColumn.setKey("respcode").setSortProperty("respcode").setSortable(true).setResizable(true);



        // --- Re-Txn Signal Column ---


        Header reTxnSignalHeader = new Header();
        reTxnSignalHeader.addClassName("form-header");
        reTxnSignalHeader.setText(getTranslation("RaastFtOutSaf.RetransmitSignal"));

        Grid.Column<RaastFtOutSaf> reTxnSignalColumn = this.grid.addColumn(new TextRenderer<>(
                        raastRecord -> {
                            String signal = raastRecord.getRetransmitSignal();

                            if (signal != null) {
                                if (signal.equals("1")) {
                                    return "Yes";
                                }
                                else if (signal.equals("0")) {
                                    return "No";
                                }
                            }

                            return signal;
                        }))
                .setAutoWidth(true)
                .setHeader(reTxnSignalHeader)
                .setTextAlign(ColumnTextAlign.START);

        reTxnSignalColumn
                .setKey("retransmitSignal")
                .setSortable(true)
                .setResizable(true)
                .setComparator(Comparator.comparing(
                        RaastFtOutSaf::getRetransmitSignal,
                        Comparator.nullsLast(Comparator.naturalOrder())
                ));

////////////////

        Header isFirstAttemptHeader = new Header();
        isFirstAttemptHeader.addClassName("form-header");
        isFirstAttemptHeader.setText(getTranslation("RaastFtOutSaf.IsFirstAttempt"));
        Grid.Column isFirstAttemptColumn = this.grid.addColumn(raast -> {
                    String firstAttempt = raast.getIsFirstAttempt();
                    if ("1".equals(firstAttempt) || "Y".equalsIgnoreCase(firstAttempt)) return getTranslation("main.Yes");
                    if ("0".equals(firstAttempt) || "N".equalsIgnoreCase(firstAttempt)) return getTranslation("main.No");
                    return firstAttempt;
                })
                .setAutoWidth(true)
                .setHeader(isFirstAttemptHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isFirstAttemptColumn.setKey("isFirstAttempt").setSortProperty("isFirstAttempt").setSortable(true).setResizable(true);
        Header isOnlyReversalHeader = new Header();
        isOnlyReversalHeader.addClassName("form-header");
        isOnlyReversalHeader.setText(getTranslation("RaastFtOutSaf.IsOnlyReversal"));
        Grid.Column isOnlyReversalColumn = this.grid.addColumn(raast -> {
                    String reversal = raast.getIsOnlyReversal();
                    if ("1".equals(reversal)) return getTranslation("main.Yes");
                    if ("0".equals(reversal)) return getTranslation("main.No");
                    return reversal;
                })
                .setAutoWidth(true)
                .setHeader(isOnlyReversalHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isOnlyReversalColumn.setKey("isOnlyReversal").setSortProperty("isOnlyReversal").setSortable(true).setResizable(true);



        return grid;
    }


    private Dialog createDocumentPopup(String documentContent, Long id) {
        Dialog dialog = new Dialog();
        dialog.setCloseOnEsc(true);
        dialog.setCloseOnOutsideClick(true);
        dialog.setWidth("500px");
        dialog.setHeight("80%");
        dialog.getElement().getThemeList().add("no-padding");
        String plainData = extractPlainDataFromXml(documentContent);

        TextArea textArea = new TextArea();
        textArea.setValue(plainData);
        textArea.setReadOnly(true);
        textArea.setWidthFull();
        textArea.setHeightFull();
        textArea.getElement().getStyle().set("font-family", "monospace");
        textArea.getElement().getStyle().set("white-space", "pre-wrap");

        Span header = new Span(getTranslation("DocumentContentID") + id + ")");
        header.getStyle().set("font-weight", "bold");

        VerticalLayout dialogLayout = new VerticalLayout(header, textArea);
        dialogLayout.setSpacing(true);
        dialogLayout.setPadding(false);
        dialogLayout.setHeightFull();
        dialogLayout.setWidthFull();

        Button closeButton = new Button(getTranslation("main.Close"), event -> dialog.close());
        closeButton.addClickShortcut(Key.ESCAPE);

        dialog.add(dialogLayout, closeButton);
        return dialog;
    }

    // ---
    private Dialog createInquiryDocumentPopup(String inquiryDocumentContent, Long id) {
        Dialog dialog = new Dialog();
        dialog.setCloseOnEsc(true);
        dialog.setCloseOnOutsideClick(true);
        dialog.setWidth("500px");
        dialog.setHeight("80%");


        dialog.getElement().getThemeList().add("no-padding");

        String plainData = extractPlainDataFromXml(inquiryDocumentContent);
        TextArea textArea = new TextArea();
        textArea.setValue(plainData);
        textArea.setReadOnly(true);
        textArea.setWidthFull();
        textArea.setHeightFull();

        textArea.getElement().getStyle().set("font-family", "monospace");
        textArea.getElement().getStyle().set("white-space", "pre-wrap");

        Span header = new Span(getTranslation("InquiryDocumentContentID") + id + ")");
        header.getStyle().set("font-weight", "bold");

        VerticalLayout dialogLayout = new VerticalLayout(header, textArea);
        dialogLayout.setSpacing(true);
        dialogLayout.setPadding(false);
        dialogLayout.setHeightFull();

        Button closeButton = new Button(getTranslation("main.Close"), event -> dialog.close());
        closeButton.addClickShortcut(Key.ESCAPE);

        dialog.add(dialogLayout, closeButton);
        return dialog;
    }
    private String extractPlainDataFromXml(String xmlContent) {
        if (xmlContent == null || xmlContent.trim().isEmpty()) {
            return naValue;
        }

        java.util.function.Function<String, String> mapKey = (key) -> {
            switch (key) {
                case "MmbId":
                    return "Member ID (MmbId)";
                case "BizMsgIdr":
                    return "Business Message ID";
                case "MsgDefIdr":
                    return "Message Definition ID";
                case "BizSvc":
                    return "Business Service";
                case "CreDt":
                case "CreDtTm":
                    return "Creation Date/Time";
                case "MsgId":
                    return "Message ID";
                case "NbOfTxs":
                    return "Number of Transactions";
                case "SttlmMtd":
                    return "Settlement Method";
                case "InstrId":
                    return "Instruction ID";
                case "EndToEndId":
                    return "End-to-End ID";
                case "TxId":
                    return "Transaction ID";
                case "ClrChanl":
                    return "Clearing Channel";
                case "Prtry":
                    return "Proprietary Code/Data";
                case "IntrBkSttlmDt":
                    return "Interbank Settlement Date";
                case "ChrgBr":
                    return "Charges Bearer";
                case "Nm":
                    return "Name";
                case "MobNb":
                    return "Mobile Number";
                case "EmailAdr":
                    return "Email Address";
                case "ChanlTp":
                    return "Channel Type";
                case "Id":
                    return "Identifier";
                case "IBAN":
                    return "IBAN Account Number";
                case "SubDept":
                    return "Sub Department";
                case "TwnNm":
                    return "Town Name";
                case "CtryOfRes":
                    return "Country of Residence";
                case "InstrInf":
                    return "Instruction Information";
                case "Ustrd":
                    return "Unstructured Information";
                case "RltdDt":
                    return "Related Date";
                case "BtchBookg":
                    return "Batch Booking";
                case "OrgnlMsgId":
                    return "Original Message ID";
                case "OrgnlMsgNmId":
                    return "Original Message Name ID";
                case "OrgnlCreDtTm":
                    return "Original Creation Date/Time";
                case "OrgnlInstrId":
                    return "Original Instruction ID";
                case "OrgnlEndToEndId":
                    return "Original End-to-End ID";
                default:

                    if (!key.isEmpty()) {
                        return key.substring(0, 1).toUpperCase() + key.substring(1);
                    }
                    return key;
            }
        };


        try {
            String cleanXml = xmlContent.replaceAll("[\t\n\r]", "").trim();

            String indentedXml = cleanXml.replaceAll("(?<=>)\\s*<([^/]+)>", "\n<$1>");
            StringBuilder plainText = new StringBuilder();

            java.util.regex.Pattern pattern1 = java.util.regex.Pattern.compile("<(\\w+)>([^<]*)</\\1>");
            java.util.regex.Matcher matcher1 = pattern1.matcher(indentedXml);

            while (matcher1.find()) {
                String shortKey = matcher1.group(1);
                String value = matcher1.group(2).trim();

                String fullKey = mapKey.apply(shortKey);

                if (!value.isEmpty()) {
                    plainText.append(fullKey).append(": ").append(value).append("\n");
                }
            }

            if (plainText.length() == 0) {

                return xmlContent;
            }

            return plainText.toString().trim();

        } catch (Exception e) {
            Logger.error("Error extracting plain data from XML: " + e.getMessage());
            return xmlContent;
        }
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid (RaastFtOutSaf - Current Page) \n");

            List<RaastFtOutSaf> list = this.grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            if (list.isEmpty()) {
                Notification.show(getTranslation("main.NoRecordFoundForDownload"), 3000, Notification.Position.BOTTOM_END);
                return;
            }

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("grid");

            // --- Styles Setup ---
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerFont);

            // ✅ Date Cell Style (Log Date Fix)
            CellStyle dateCellStyle = workbook.createCellStyle();
            dateCellStyle.setDataFormat(workbook.createDataFormat().getFormat("yyyy-MM-dd HH:mm:ss"));
            dateCellStyle.setFont(headerFont);

            // **1. Columns array UPDATED:** Document aur Inquiry Document ko add kiya gaya hai
            String[] columns = {
                    getTranslation("RaastFtOutSaf.TxnRefNum"),
                    getTranslation("RaastFtOutSaf.ServiceName"),
                    getTranslation("RaastFtOutSaf.Counter"),
                    getTranslation("RaastFtOutSaf.LogDate"),
                    // ✅ Naye Columns ADDED
                    getTranslation("RaastFtOutSaf.Document"),
                    getTranslation("RaastFtOutSaf.InquiryDocument"),
                    getTranslation("RaastFtOutSaf.IsDeleted"),
                    getTranslation("RaastFtOutSaf.RespCode"),
                    getTranslation("RaastFtOutSaf.RetransmitSignal"),
                    getTranslation("RaastFtOutSaf.IsFirstAttempt"),
                    getTranslation("RaastFtOutSaf.IsOnlyReversal"),

            };

            // 2. Header Row (Ismein koi change nahi, bas naye columns bhi include ho jayenge)
            int rowNum = 0;
            Row headerRow = sheet.createRow(0);

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
                Cell cell = headerRow.createCell(initializer);
                cell.setCellValue(columns[initializer]);
                cell.setCellStyle(headerCellStyle);
            }

            // 3. Data Rows
            for (RaastFtOutSaf raastRecord : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);

                // 1. TxnRefNum
                row.createCell(index++).setCellValue(raastRecord.getTxnRefNum() != null ? raastRecord.getTxnRefNum() : "NA");

                // 2. ServiceName
                row.createCell(index++).setCellValue(raastRecord.getServiceName() != null ? raastRecord.getServiceName() : "NA");

                // 3. Counter
                row.createCell(index++).setCellValue(raastRecord.getCounter() != null ? raastRecord.getCounter().toString() : "NA");

                // 4. LogDate (Applying Date Fix)
                Cell dateCell = row.createCell(index++);
                if (raastRecord.getLogDate() != null) {
                    dateCell.setCellValue(raastRecord.getLogDate());
                    dateCell.setCellStyle(dateCellStyle);
                } else {
                    dateCell.setCellValue("NA");
                }

                // ✅ 10. Document (Naya Column Data)
                row.createCell(index++).setCellValue(raastRecord.getDocument() != null ? raastRecord.getDocument() : "NA");

                // ✅ 11. InquiryDocument (Naya Column Data)
                row.createCell(index++).setCellValue(raastRecord.getInquiryDocument() != null ? raastRecord.getInquiryDocument() : "NA");

                // 5. IsDeleted (Logic applied)
                String deleted = raastRecord.getIsDeleted();
                String isDeletedValue = ("1".equals(deleted) || "Y".equalsIgnoreCase(deleted)) ? getTranslation("main.Yes") :
                        (("0".equals(deleted) || "N".equalsIgnoreCase(deleted)) ? getTranslation("main.No") : (deleted != null ? deleted : "NA"));
                row.createCell(index++).setCellValue(isDeletedValue);

                // 6. RespCode
                row.createCell(index++).setCellValue(raastRecord.getRespcode() != null ? raastRecord.getRespcode() : "NA");

                // 7. RetransmitSignal (Logic applied)
                String signal = raastRecord.getRetransmitSignal();
                String signalValue = (signal != null && signal.equals("1")) ? "Yes" :
                        ((signal != null && signal.equals("0")) ? "No" : (signal != null ? signal : "NA"));
                row.createCell(index++).setCellValue(signalValue);

                // 8. IsFirstAttempt (Logic applied)
                String firstAttempt = raastRecord.getIsFirstAttempt();
                String firstAttemptValue = ("1".equals(firstAttempt) || "Y".equalsIgnoreCase(firstAttempt)) ? getTranslation("main.Yes") :
                        (("0".equals(firstAttempt) || "N".equalsIgnoreCase(firstAttempt)) ? getTranslation("main.No") : (firstAttempt != null ? firstAttempt : "NA"));
                row.createCell(index++).setCellValue(firstAttemptValue);

                // 9. IsOnlyReversal (Logic applied)
                String reversal = raastRecord.getIsOnlyReversal();
                String reversalValue = ("1".equals(reversal)) ? getTranslation("main.Yes") :
                        (("0".equals(reversal)) ? getTranslation("main.No") : (reversal != null ? reversal : "NA"));
                row.createCell(index++).setCellValue(reversalValue);


            }

            // Auto size columns (Yeh step automatically naye columns ko bhi adjust kar dega)
            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            // 4. Download Trigger
            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("Raast_Fund_Transfer_Outbound_SAF.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(RaastFtOutSaf - makeExcelFile): \n" + ExceptionUtils.getStackTrace(e));
        }
    }
    // convertToByteArray method wahi rahega, usmein koi change nahi hai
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

    // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 04/11/2025----START ---
    private static final java.util.Map<String, String> EXCEL_COLUMNS_MAP = java.util.Collections.unmodifiableMap(
            new java.util.LinkedHashMap<String, String>() {{
                put("txnRefNum", "Transaction Reference Number");
                put("serviceName", "Service Name");
                put("counter", "Counter");
                put("logDate", "Log Date");
                put("document", "Document");
                put("inquiryDocument", "Inquiry Document");
                put("retransmitSignal", "Retransmit Signal");
                put("isDeleted", "Is Deleted");
                put("respcode", "Response Code");
                put("isFirstAttempt", "Is First Attempt");
                put("isOnlyReversal", "Is Only Reversal");
            }}
    );

    private static final List<String> EXCEL_COLUMNS_ORDER = java.util.Collections.unmodifiableList(
            new java.util.ArrayList<>(EXCEL_COLUMNS_MAP.keySet())
    );

    private void handleRaastFtOutSafBulkDownload() {
        Logger.info("Making Excel File for ALL Data Download (RaastFtOutSaf) \n");

        try {
            RaastFtOutSafFilter filter = this.raastFtOutSafSearchForm.getCurrentFilter();

            List<RaastFtOutSaf> allData = this.raastFtOutSafImplementation.findAllRaastRecordsForDownload(
                    filter.getLogDateStart(),
                    filter.getLogDateEnd(),
                    filter.getIsDeleted(),
                    filter.getRespcode(),
                    filter.getRetransmitSignal(),
                    filter.getIsFirstAttempt(),
                    filter.getTxnRefNum(),
                    filter.getServiceName(),
                    filter.getIsOnlyReversal()
            );

            if (allData.isEmpty()) {
                Notification.show(getTranslation("main.NoRecordFoundForDownload"), 3000, Notification.Position.BOTTOM_END);
                return;
            }

            Supplier<InputStream> excelGenerator = () -> {
                try {
                    ByteArrayOutputStream excelStream = new ByteArrayOutputStream();
                    Workbook workbook = new XSSFWorkbook();
                    Sheet sheet = workbook.createSheet("Raast_Fund_Transfer_Outbound_SAF_Records");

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
                        if (fieldName.equals("retransmitAction") || fieldName.equalsIgnoreCase("id")) {
                            continue;
                        }

                        String userFriendlyName = EXCEL_COLUMNS_MAP.getOrDefault(fieldName, fieldName);

                        org.apache.poi.ss.usermodel.Cell cell = headerRow.createCell(headerColIndex++);
                        cell.setCellValue(userFriendlyName);
                        cell.setCellStyle(headerCellStyle);
                    }

                    int rowNum = 1;
                    for (RaastFtOutSaf item : allData) {
                        Row row = sheet.createRow(rowNum++);
                        int dataColIndex = 0;

                        for (String fieldName : orderedFields) {
                            if (fieldName.equals("retransmitAction") || fieldName.equalsIgnoreCase("id")) {
                                continue;
                            }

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
                    Logger.error("Error during Dynamic Excel Generation for RaastFtOutSaf: " + e.getLocalizedMessage());
                    e.printStackTrace();
                    return new ByteArrayInputStream(new byte[0]);
                }
            };

            this.mzGrid.downloadAllAsExcel(this.mzGrid.getExcelFileName(), excelGenerator::get);

        } catch (Exception e) {
            Logger.error("Download All button click error (RaastFtOutSaf): " + e.getLocalizedMessage());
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
    /// /////end///////

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}