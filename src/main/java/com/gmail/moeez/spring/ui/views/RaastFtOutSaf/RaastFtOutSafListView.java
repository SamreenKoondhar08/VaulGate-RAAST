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
import com.vaadin.flow.component.button.Button;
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


/**
 * Created by Samreen Koondhar on 30/09/2025.
 */
@Route(value="raastoutboundlog", layout = MainLayout.class)
public class RaastFtOutSafListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(RaastFtOutSafListView.class);
    private Notification notification = new Notification();
    // RaastFtOutSafSearchForm ab ek alag class hai
    private RaastFtOutSafSearchForm raastFtOutSafSearchForm;
    // RaastFtOutSafFilter ab ek alag class hai
    private ConfigurableFilterDataProvider<RaastFtOutSaf, Void, RaastFtOutSafFilter> dp;
    @Autowired
    private RaastFtOutSafImplementation raastFtOutSafImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<RaastFtOutSaf> grid;
    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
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
        // SearchForm se Grid ko connect kiya gaya hai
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
        // Is line ko false kiya gaya hai jaisa aapke reference code mein tha
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File for Download \n");
            this.mzGrid.getDownloadExcelFileButton().setEnabled(true);
        });
        return this.mzGrid;
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.NONE);

//        // --- ID Column ---
//        Header idHeader = new Header();
//        idHeader.addClassName("form-header");
//        idHeader.setText(getTranslation("RaastFtOutSaf.ID"));
//        Grid.Column idColumn = this.grid.addColumn(RaastFtOutSaf::getId)
//                .setAutoWidth(true)
//                .setHeader(idHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        idColumn.setKey("id").setSortProperty("id").setSortable(true).setResizable(true);

        // --- Transaction Column ---
        // --- Transaction Column ---
        Header txnHeader = new Header();
        txnHeader.addClassName("form-header");
        txnHeader.setText(getTranslation("RaastFtOutSaf.Transaction"));

        // Modification: Null check aur N/A display, Number(Long/BigInteger) type ko handle karna
        Grid.Column txnColumn = this.grid.addColumn(raast -> {
                    // Assuming RaastFtOutSaf::getTransaction() returns a Long/Number
                    Object value = raast.getTransaction();

                    // Agar value null ho, to N/A return karein
                    if (value == null) {
                        return naValue;
                    }

                    // Agar value Number type ka hai aur null nahi hai, to usko String mein convert karein.
                    return value.toString();
                })
                .setAutoWidth(true)
                .setHeader(txnHeader)
                .setTextAlign(ColumnTextAlign.END);
        txnColumn.setKey("transaction").setSortProperty("transaction").setSortable(true).setResizable(true);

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

        Grid.Column reTxnSignalColumn = this.grid.addColumn(new TextRenderer<>(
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
                            // Agar value null ho ya 0 aur 1 ke ilawa ho, to wohi dikhayen
                            return signal;
                        }))
                .setAutoWidth(true)
                .setHeader(reTxnSignalHeader)
                .setTextAlign(ColumnTextAlign.START);

        reTxnSignalColumn.setKey("retransmitSignal").setSortProperty("retransmitSignal").setSortable(true).setResizable(true);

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

        // --- Is First Attempt Column (TextRenderer Logic Applied for 'Yes'/'No') ---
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

        // --- Is Only Reversal Column (TextRenderer Logic Applied for 'Yes'/'No') ---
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

    // --- POPUP METHODS (Fixed for Full Width) ---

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

        Span header = new Span(getTranslation("Document Content (ID: ") + id + ")");
        header.getStyle().set("font-weight", "bold");

        VerticalLayout dialogLayout = new VerticalLayout(header, textArea);
        dialogLayout.setSpacing(true);
        // setPadding(false) se inner padding bhi remove ho jayegi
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

        Span header = new Span(getTranslation("Inquiry Document Content (ID: ") + id + ")");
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

        // --- Enhanced Key Mapping ---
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
                    return "Name"; // Full Form: Name
                case "MobNb":
                    return "Mobile Number";
                case "EmailAdr":
                    return "Email Address"; // Aapki Requirement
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
                    // Default: Agar koi mapping na ho, to key ko hi thoda format kar dein.
                    if (!key.isEmpty()) {
                        return key.substring(0, 1).toUpperCase() + key.substring(1);
                    }
                    return key;
            }
        };
        // --- End of Key Mapping ---

        try {
            String cleanXml = xmlContent.replaceAll("[\t\n\r]", "").trim();
            // Simple line break logic to separate tags
            String indentedXml = cleanXml.replaceAll("(?<=>)\\s*<([^/]+)>", "\n<$1>");
            StringBuilder plainText = new StringBuilder();

            java.util.regex.Pattern pattern1 = java.util.regex.Pattern.compile("<(\\w+)>([^<]*)</\\1>");
            java.util.regex.Matcher matcher1 = pattern1.matcher(indentedXml);

            while (matcher1.find()) {
                String shortKey = matcher1.group(1);
                String value = matcher1.group(2).trim();

                String fullKey = mapKey.apply(shortKey); // Mapping applied here

                if (!value.isEmpty()) {
                    plainText.append(fullKey).append(": ").append(value).append("\n");
                }
            }

            if (plainText.length() == 0) {
                // Agar koi data extract na ho to original XML wapas kar dein
                return xmlContent;
            }

            return plainText.toString().trim();

        } catch (Exception e) {
            Logger.error("Error extracting plain data from XML: " + e.getMessage());
            return xmlContent;
        }
    }


    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}