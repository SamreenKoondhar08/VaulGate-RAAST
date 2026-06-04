package com.gmail.moeez.spring.ui.views.ComplianceLog;


import com.gmail.moeez.spring.Backend.Models.ComplianceLog;
import com.gmail.moeez.spring.Backend.Models.Currency;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.*;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Biller.BillerConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog.ComplianceLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Right;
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
import com.gmail.moeez.spring.ui.views.TransactionLogging.TransactionLogFilter;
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
import com.vaadin.flow.data.renderer.LocalDateTimeRenderer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.InputStreamFactory;
import com.vaadin.flow.server.StreamRegistration;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;


import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

//import org.vaadin.klaudeta.PaginatedGrid;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.icon.VaadinIcon;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.function.Supplier;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.text.SimpleDateFormat;

@Route(value="compliancelog", layout = MainLayout.class)
public class ComplianceLogListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(ComplianceLogListView.class);
    private Notification notification = new Notification();
    private ComplianceLogSearchForm complianceLogSearchForm;

    @Autowired
    private ComplianceLogImplementation complianceLogImplementation;

    @Autowired
    private SwitchRespCodesImplementation switchRespCodesImplementation;

    @Autowired
    private TransactionCodeImplementation transactionCodeImplementation;

    @Autowired
    private IllicoReqTransactionCodeImplementation illicoReqTransactionCodeImplementation;

    @Autowired
    private ChannelUIImplementation channelUIImplementation;

    @Autowired
    private BillerConfigImplementation billerConfigImplementation;
    private MZGrid mzGrid;
    private PaginatedGrid<ComplianceLog> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if (!UserSessionUtility.checkUserHasPermission(Access.VDN_COMPLIANCE_LOG_LIST)) {
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000, Notification.Position.BOTTOM_END);
        }

        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    public ComplianceLogListView(ComplianceLogImplementation complianceLogImplementation, SwitchRespCodesImplementation switchRespCodesImplementation, TransactionCodeImplementation transactionCodeImplementation
            , ChannelUIImplementation channelUIImplementation, BillerConfigImplementation billerConfigImplementation) {
        this.complianceLogImplementation = complianceLogImplementation;
        this.switchRespCodesImplementation = switchRespCodesImplementation;
        this.transactionCodeImplementation = transactionCodeImplementation;
        this.channelUIImplementation = channelUIImplementation;
        this.billerConfigImplementation = billerConfigImplementation;
    }


    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Compliance Log Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("main.ComplianceLog"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();

            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");
        } catch (Exception e) {
            Logger.error("Error in attaching view: \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private void createMainInstructions() {
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private Component createContent() {
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.complianceLogSearchForm.setMzGrid(this.mzGrid);

        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);
        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("ComplianceLog.Details"));
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    }

    ;

    private void showDetails(ComplianceLog complianceLog) {
        detailsDrawer.setContent(new ComplianceLogSliderDetails(complianceLog));
        /// Added by Hiba 17 Nov for logs
        log(complianceLog);
        ///
        detailsDrawer.show();
        secLog(UserAction.VIEW, complianceLog);
    }

    /// /// Added by Hiba 17 Nov for logs
    public void log(ComplianceLog entity) {

        Logger.info("The ComplianceLog Grid selected , Mobile Number: " + entity.getMobileNumber() + "\n");
    }

    private Component createSearchForm() {
        this.complianceLogSearchForm = new ComplianceLogSearchForm(this.complianceLogImplementation, this.switchRespCodesImplementation
                , this.transactionCodeImplementation
                , this.illicoReqTransactionCodeImplementation
                , this.channelUIImplementation, this.billerConfigImplementation);
        FlexBoxLayout content = new FlexBoxLayout(this.complianceLogSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }


    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.setExcelFileName("Compliancelog");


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

    ///////////////////new function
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
    //////////////////////////////////

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();

        this.grid.addItemClickListener(e -> {
            if (UserSessionUtility.checkUserHasPermission(Access.VDN_COMPLIANCE_LOG_VIEW)) {
                showDetails(e.getItem());
            }
        });

        Header rrnHeader = new Header();
        rrnHeader.addClassName("form-header");
        rrnHeader.setText(getTranslation("ComplianceLog.rrn"));
        Grid.Column rrn = this.grid.addColumn(ComplianceLog::getRrn)
                .setAutoWidth(true)
                .setFrozen(true)
                .setHeader(rrnHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        rrn.setWidth("100px");
        rrn.setKey("rrn");
        rrn.setSortProperty("rrn").setSortable(true).setResizable(true);


        Header serviceNameHeader = new Header();
        serviceNameHeader.addClassName("form-header");
        serviceNameHeader.setText(getTranslation("ComplianceLog.serviceName"));
        Grid.Column serviceName = grid.addColumn(ComplianceLog::getServiceName)
                .setAutoWidth(true)
                .setHeader(serviceNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        serviceName.setKey("serviceName").setResizable(true);
        serviceName.setSortProperty("serviceName");


        Header origDataElementHeader = new Header();
        origDataElementHeader.addClassName("form-header");
        origDataElementHeader.setText(getTranslation("ComplianceLog.origDataElement"));
        Grid.Column origDataElement = grid.addColumn(complianceLog -> complianceLog.getOrigDataElement() != null ? complianceLog.getOrigDataElement() : "NA")
//                .setAutoWidth(true)
                .setWidth("250px")
                .setHeader(origDataElementHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        origDataElement.setKey("origDataElement");
        origDataElement.setSortProperty("origDataElement");
        origDataElement.setSortable(true).setResizable(true);


        Header mobileNumberHeader = new Header();
        mobileNumberHeader.addClassName("form-header");
        mobileNumberHeader.setText(getTranslation("ComplianceLog.mobileNumber"));
        Grid.Column mobileNumber = grid.addColumn(ComplianceLog::getMobileNumber)
                .setAutoWidth(true)
                .setHeader(mobileNumberHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        mobileNumber.setKey("mobileNumber");
        mobileNumber.setSortProperty("mobileNumber");
        mobileNumber.setSortable(true).setResizable(true);

        Header channelHeader = new Header();
        channelHeader.addClassName("form-header");
        channelHeader.setText(getTranslation("WalletGeneralLedger.channel"));
        Grid.Column channel = this.grid.addColumn(new ComponentRenderer<>(this::createChannel))
                .setAutoWidth(true)
                .setHeader(channelHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        channel.setWidth("100px");
        channel.setKey("channel");
        channel.setSortProperty("channel").setSortable(true).setResizable(true);

        Header apiNameHeader = new Header();
        apiNameHeader.addClassName("form-header");
        apiNameHeader.setText(getTranslation("ComplianceLog.apiName"));
        Grid.Column apiName = grid.addColumn(ComplianceLog::getApiName)
                .setAutoWidth(true)
                .setHeader(apiNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        apiName.setKey("apiName").setResizable(true);
        apiName.setSortProperty("apiName");

        Header billerHeader = new Header();
        billerHeader.addClassName("form-header");
        billerHeader.setText(getTranslation("ComplianceLog.biller"));
        Grid.Column biller = grid.addColumn(complianceLog -> complianceLog.getBillerName() != null ? complianceLog.getBillerName() : "NA")
                .setAutoWidth(true)
                .setHeader(billerHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        biller.setKey("billerName").setResizable(true);
        biller.setSortProperty("billerName");


        Header CurrencyHeader = new Header();
        CurrencyHeader.addClassName("form-header");
        CurrencyHeader.setText(getTranslation("ComplianceLog.TranCurrency"));
        Grid.Column Currency = grid.addColumn(complianceLog -> complianceLog.getTranCurrency() != null ? checkIfUSDOrCDF(complianceLog.getTranCurrency()) : "NA")
                .setAutoWidth(true)
                .setHeader(CurrencyHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        Currency.setKey("tranCurrency");
        Currency.setSortProperty("tranCurrency").setSortable(true).setResizable(true);

        Header amountHeader = new Header();
        amountHeader.addClassName("form-header");
        amountHeader.setText(getTranslation("ComplianceLog.amountTran"));
        Grid.Column amount = grid.addColumn(complianceLog -> complianceLog.getAmountTran() != null ? UIUtils.formatAmount(complianceLog.getAmountTran()) : "NA")
                .setAutoWidth(true)
                .setHeader(amountHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        amount.setKey("amountTran").setResizable(true);
        amount.setSortProperty("amountTran");

        Header srcAmountChargeHeader = new Header();
        srcAmountChargeHeader.addClassName("form-header");
        srcAmountChargeHeader.setText(getTranslation("ComplianceLog.srcAmountCharge"));
        Grid.Column srcAmountCharge = grid.addColumn(complianceLog -> complianceLog.getSrcAmountCharge() != null ? UIUtils.formatAmount(complianceLog.getSrcAmountCharge()) : "NA")
                .setAutoWidth(true)
                .setHeader(srcAmountChargeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcAmountCharge.setKey("srcAmountCharge").setResizable(true);
        srcAmountCharge.setSortProperty("srcAmountCharge");

        Header destAmountChargeHeader = new Header();
        destAmountChargeHeader.addClassName("form-header");
        destAmountChargeHeader.setText(getTranslation("ComplianceLog.destAmountCharge"));
        Grid.Column destAmountCharge = grid.addColumn(complianceLog -> complianceLog.getDestAmountCharge() != null ? UIUtils.formatAmount(complianceLog.getDestAmountCharge()) : "NA")
                .setAutoWidth(true)
                .setHeader(destAmountChargeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destAmountCharge.setKey("destAmountCharge").setResizable(true);
        destAmountCharge.setSortProperty("destAmountCharge");


        Header tranDateTimeHeader = new Header();
        tranDateTimeHeader.addClassName("form-header");
        tranDateTimeHeader.setText(getTranslation("ComplianceLog.tranDateTime"));
        Grid.Column transmissionDateTime = grid.addColumn(complianceLog -> complianceLog.getTranDateTime() != null ?
                        UIUtils.getLocalDateTimeString(complianceLog.getTranDateTime()) : "NA")
                .setAutoWidth(true)
                .setHeader(tranDateTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        transmissionDateTime.setKey("tranDateTime");
        transmissionDateTime.setSortProperty("tranDateTime");
        transmissionDateTime.setSortable(true).setResizable(true);

        Header respCodeHeader = new Header();
        respCodeHeader.addClassName("form-header");
        respCodeHeader.setText(getTranslation("ComplianceLog.respCode"));
        Grid.Column respCode = grid.addColumn(complianceLog -> complianceLog.getRespCode() != null ? complianceLog.getRespCode() : "NA")
                .setAutoWidth(true)
                .setHeader(respCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        respCode.setKey("respCode").setResizable(true);

        Header stanHeader = new Header();
        stanHeader.addClassName("form-header");
        stanHeader.setText(getTranslation("ComplianceLog.stan"));
        Grid.Column transaction = grid.addColumn(ComplianceLog::getStan)
                .setAutoWidth(true)
                .setHeader(stanHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        transaction.setKey("stan");
        transaction.setSortProperty("stan");
        transaction.setSortable(true).setResizable(true);

        Header destMobileNumberHeader = new Header();
        destMobileNumberHeader.addClassName("form-header");
        destMobileNumberHeader.setText(getTranslation("ComplianceLog.destMobileNumber"));
        Grid.Column destMobileNumber = grid.addColumn(complianceLog -> complianceLog.getDestMobileNumber() != null ? complianceLog.getDestMobileNumber() : "NA")
                .setAutoWidth(true)
                .setHeader(destMobileNumberHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destMobileNumber.setKey("destMobileNumber");
        destMobileNumber.setSortProperty("destMobileNumber");
        destMobileNumber.setSortable(true).setResizable(true);

        Header consumerNumberHeader = new Header();
        consumerNumberHeader.addClassName("form-header");
        consumerNumberHeader.setText(getTranslation("ComplianceLog.consumerNumber"));
        Grid.Column consumerNumber = grid.addColumn(complianceLog -> complianceLog.getConsumerNum() != null ? complianceLog.getConsumerNum() : "NA")
                .setAutoWidth(true)
                .setHeader(consumerNumberHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        consumerNumber.setKey("consumerNum");
        consumerNumber.setSortProperty("consumerNum");
        consumerNumber.setSortable(true).setResizable(true);

        Header externalTransactionIDHeader = new Header();
        externalTransactionIDHeader.addClassName("form-header");
        externalTransactionIDHeader.setText(getTranslation("ComplianceLog.externalId"));
        Grid.Column externalTransactionID = grid.addColumn(complianceLog -> complianceLog.getBillerTxnId() != null ? complianceLog.getBillerTxnId() : "NA")
                .setAutoWidth(true)
                .setHeader(externalTransactionIDHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        externalTransactionID.setKey("billerTxnId");
        externalTransactionID.setSortProperty("billerTxnId");
        externalTransactionID.setSortable(true).setResizable(true);

        Header externalBillerRespCodeHeader = new Header();
        externalBillerRespCodeHeader.addClassName("form-header");
        externalBillerRespCodeHeader.setText(getTranslation("ComplianceLog.externalRespCode"));
        Grid.Column externalBillerRespCode = grid.addColumn(complianceLog -> complianceLog.getBillerRespCode() != null ? complianceLog.getBillerRespCode() : "NA")
                .setAutoWidth(true)
                .setHeader(externalBillerRespCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        externalBillerRespCode.setKey("billerRespCode");
        externalBillerRespCode.setSortProperty("billerRespCode");
        externalBillerRespCode.setSortable(true).setResizable(true);

        Header externalRespCodeDescHeader = new Header();
        externalRespCodeDescHeader.addClassName("form-header");
        externalRespCodeDescHeader.setText(getTranslation("ComplianceLog.externalRespCodeDesc"));
        Grid.Column externalRespCodeDesc = grid.addColumn(complianceLog -> complianceLog.getBillerRespCodeDesc() != null ? complianceLog.getBillerRespCodeDesc() : "NA")
                .setAutoWidth(true)
                .setHeader(externalRespCodeDescHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        externalRespCodeDesc.setKey("billerRespCodeDesc");
        externalRespCodeDesc.setSortProperty("billerRespCodeDesc");
        externalRespCodeDesc.setSortable(true).setResizable(true);


        Header GPSLatitudeHeader = new Header();
        GPSLatitudeHeader.addClassName("form-header");
        GPSLatitudeHeader.setText(getTranslation("WebServiceSecurityParameters.GPSLatitude"));
        Grid.Column GPSLatitude = this.grid.addColumn(complianceLog -> complianceLog.getWebServiceSecurityParameters() != null ? complianceLog.getWebServiceSecurityParameters().getGPSLatitude() : "NA")
                .setAutoWidth(true)
                .setHeader(GPSLatitudeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        GPSLatitude.setWidth("100px");
        GPSLatitude.setKey("GPSLatitudeHeader").setResizable(true);
//        GPSLatitude.setSortProperty("WebServiceSecurityParameters.GPSLatitude").setSortable(true);

        Header GPSLongtitudeHeader = new Header();
        GPSLongtitudeHeader.addClassName("form-header");
        GPSLongtitudeHeader.setText(getTranslation("WebServiceSecurityParameters.GPSLongtitude"));
        Grid.Column GPSLongtitude = this.grid.addColumn(complianceLog -> complianceLog.getWebServiceSecurityParameters() != null ? complianceLog.getWebServiceSecurityParameters().getGPSLongtitude() : "NA")
                .setAutoWidth(true)
                .setHeader(GPSLongtitudeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        GPSLongtitude.setWidth("100px");
        GPSLongtitude.setKey("GPSLongtitudeHeader").setResizable(true);
//        GPSLongtitude.setSortProperty("WebServiceSecurityParameters.GPSLongtitude").setSortable(true);

//        Header cardNumberHeader = new Header();
//        cardNumberHeader.addClassName("form-header");
//        cardNumberHeader.setText(getTranslation("TransactionLog.cardNumber"));
//        Grid.Column cardNumber = grid.addColumn(TransactionLog::getCardNumber)
//                .setAutoWidth(true)
//                .setHeader(cardNumberHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        cardNumber.setKey("cardNumber");
//        cardNumber.setSortable(true).setResizable(true);

//        Header accountNumberHeader = new Header();
//        accountNumberHeader.addClassName("form-header");
//        accountNumberHeader.setText(getTranslation("TransactionLog.accountNumber"));
//        Grid.Column accountNumber = grid.addColumn(TransactionLog::getAccountNumber)
//                .setAutoWidth(true)
//                .setHeader(accountNumberHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        accountNumber.setKey("accountNumber");
//        accountNumber.setSortable(true).setResizable(true);


        // -------------- New Columns Added by Samreen Koondhar on 7/10/2025  Start ---------------


// SRC_AMT
        Header srcAmtHeader = new Header();
        srcAmtHeader.addClassName("form-header");
        srcAmtHeader.setText(getTranslation("ComplianceLog.srcAmt"));
        Grid.Column srcAmt = grid.addColumn(complianceLog -> complianceLog.getSrcAmt() != null ? UIUtils.formatAmount(complianceLog.getSrcAmt()) : "NA")
                .setAutoWidth(true)
                .setHeader(srcAmtHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcAmt.setKey("srcAmt");
        srcAmt.setSortProperty("srcAmt");
        srcAmt.setSortable(true).setResizable(true);

// SRC_CURRENCY
        Header srcCurrencyHeader = new Header();
        srcCurrencyHeader.addClassName("form-header");
        Grid.Column srcCurrency = grid.addColumn(complianceLog -> complianceLog.getSrcCurrency() != null ? complianceLog.getSrcCurrency() : "NA")
                .setAutoWidth(true)
                .setHeader(srcCurrencyHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcCurrencyHeader.setText(getTranslation("ComplianceLog.srcCurrency"));
        srcCurrency.setKey("srcCurrency");
        srcCurrency.setSortProperty("srcCurrency");
        srcCurrency.setSortable(true).setResizable(true);

// RAAST_REQUEST_ID
        Header raastRequestIdHeader = new Header();
        raastRequestIdHeader.addClassName("form-header");
        Grid.Column raastRequestId = grid.addColumn(complianceLog -> complianceLog.getRaastRequestId() != null ? complianceLog.getRaastRequestId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastRequestIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastRequestIdHeader.setText(getTranslation("ComplianceLog.raastRequestId"));
        raastRequestId.setKey("raastRequestId");
        raastRequestId.setSortProperty("raastRequestId");
        raastRequestId.setSortable(true).setResizable(true);

// RAAST_RECORD_ID
        Header raastRecordIdHeader = new Header();
        raastRecordIdHeader.addClassName("form-header");
        Grid.Column raastRecordId = grid.addColumn(complianceLog -> complianceLog.getRaastRecordId() != null ? complianceLog.getRaastRecordId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastRecordIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastRecordIdHeader.setText(getTranslation("ComplianceLog.raastRecordId"));
        raastRecordId.setKey("raastRecordId");
        raastRecordId.setSortProperty("raastRecordId");
        raastRecordId.setSortable(true).setResizable(true);

// RAAST_MSG_ID
        Header raastMsgIdHeader = new Header();
        raastMsgIdHeader.addClassName("form-header");
        Grid.Column raastMsgId = grid.addColumn(complianceLog -> complianceLog.getRaastMsgId() != null ? complianceLog.getRaastMsgId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastMsgIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastMsgIdHeader.setText(getTranslation("ComplianceLog.raastMsgId"));
        raastMsgId.setKey("raastMsgId");
        raastMsgId.setSortProperty("raastMsgId");
        raastMsgId.setSortable(true).setResizable(true);

// RAAST_ID
        Header raastIdHeader = new Header();
        raastIdHeader.addClassName("form-header");
        Grid.Column raastId = grid.addColumn(complianceLog -> complianceLog.getRaastId() != null ? complianceLog.getRaastId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastIdHeader.setText(getTranslation("ComplianceLog.raastId"));
        raastId.setKey("raastId");
        raastId.setSortProperty("raastId");
        raastId.setSortable(true).setResizable(true);

// IS_PAYMENT_POSTED
        Header isPaymentPostedHeader = new Header();
        isPaymentPostedHeader.addClassName("form-header");
        isPaymentPostedHeader.setText(getTranslation("ComplianceLog.isPaymentPosted"));
        Grid.Column isPaymentPosted = grid.addColumn(complianceLog -> complianceLog.getIsPaymentPosted() != null && complianceLog.getIsPaymentPosted() == 1 ? "Yes" : "No")
                .setAutoWidth(true)
                .setHeader(isPaymentPostedHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        isPaymentPosted.setKey("isPaymentPosted");
        isPaymentPosted.setSortProperty("isPaymentPosted");
        isPaymentPosted.setSortable(true).setResizable(true);

// IS_PAYMENT_STATUS_RECEIVED
        Header isPaymentStatusReceivedHeader = new Header();
        isPaymentStatusReceivedHeader.addClassName("form-header");
        isPaymentStatusReceivedHeader.setText(getTranslation("ComplianceLog.isPaymentStatusReceived"));
        Grid.Column isPaymentStatusReceived = grid.addColumn(complianceLog -> complianceLog.getIsPaymentStatusReceived() != null && complianceLog.getIsPaymentStatusReceived() == 1 ? "Yes" : "No")
                .setAutoWidth(true)
                .setHeader(isPaymentStatusReceivedHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        isPaymentStatusReceived.setKey("isPaymentStatusReceived");
        isPaymentStatusReceived.setSortProperty("isPaymentStatusReceived");
        isPaymentStatusReceived.setSortable(true).setResizable(true);

// IS_PAYMENT_ACCEPTED
        Header isPaymentAcceptedHeader = new Header();
        isPaymentAcceptedHeader.addClassName("form-header");
        isPaymentAcceptedHeader.setText(getTranslation("ComplianceLog.isPaymentAccepted"));
        Grid.Column isPaymentAccepted = grid.addColumn(complianceLog -> complianceLog.getIsPaymentAccepted() != null && complianceLog.getIsPaymentAccepted() == 1 ? "Yes" : "No")
                .setAutoWidth(true)
                .setHeader(isPaymentAcceptedHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        isPaymentAccepted.setKey("isPaymentAccepted");
        isPaymentAccepted.setSortProperty("isPaymentAccepted");
        isPaymentAccepted.setSortable(true).setResizable(true);

// IS_PAYMENT_RECEIVED
        Header isPaymentReceivedHeader = new Header();
        isPaymentReceivedHeader.addClassName("form-header");
        isPaymentReceivedHeader.setText(getTranslation("ComplianceLog.isPaymentReceived"));
        Grid.Column isPaymentReceived = grid.addColumn(complianceLog -> complianceLog.getIsPaymentReceived() != null && complianceLog.getIsPaymentReceived() == 1 ? "Yes" : "No")
                .setAutoWidth(true)
                .setHeader(isPaymentReceivedHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        isPaymentReceived.setKey("isPaymentReceived");
        isPaymentReceived.setSortProperty("isPaymentReceived");
        isPaymentReceived.setSortable(true).setResizable(true);

// IS_PAYMENT_STATUS_SENT
        Header isPaymentStatusSentHeader = new Header();
        isPaymentStatusSentHeader.addClassName("form-header");
        isPaymentStatusSentHeader.setText(getTranslation("ComplianceLog.isPaymentStatusSent"));
        Grid.Column isPaymentStatusSent = grid.addColumn(complianceLog -> complianceLog.getIsPaymentStatusSent() != null && complianceLog.getIsPaymentStatusSent() == 1 ? "Yes" : "No")
                .setAutoWidth(true)
                .setHeader(isPaymentStatusSentHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        isPaymentStatusSent.setKey("isPaymentStatusSent");
        isPaymentStatusSent.setSortProperty("isPaymentStatusSent");
        isPaymentStatusSent.setSortable(true).setResizable(true);

// PAYMENT_CREDIT_DATE_TIME
        Header paymentCreditDateTimeHeader = new Header();
        paymentCreditDateTimeHeader.addClassName("form-header");
        paymentCreditDateTimeHeader.setText(getTranslation("ComplianceLog.paymentCreditDateTime"));

        Grid.Column paymentCreditDateTime = grid.addColumn(new LocalDateTimeRenderer<>(

                        complianceLog -> complianceLog.getPaymentCreditDateTime() != null ?
                                complianceLog.getPaymentCreditDateTime().toInstant()
                                        .atZone(java.time.ZoneId.systemDefault())
                                        .toLocalDateTime() :
                                null,

                        java.time.format.DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss").withLocale(new Locale("en")))) // Aap apna desired format de sakte hain
                .setAutoWidth(true)
                .setHeader(paymentCreditDateTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);

        paymentCreditDateTime.setKey("paymentCreditDateTime");
        paymentCreditDateTime.setSortProperty("paymentCreditDateTime");
        paymentCreditDateTime.setSortable(true).setResizable(true);

// SRC_ACCOUNT_TITLE
        Header srcAccountTitleHeader = new Header();
        srcAccountTitleHeader.addClassName("form-header");
        Grid.Column srcAccountTitle = grid.addColumn(complianceLog -> complianceLog.getSrcAccountTitle() != null ? complianceLog.getSrcAccountTitle() : "NA")
                .setAutoWidth(true)
                .setHeader(srcAccountTitleHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcAccountTitleHeader.setText(getTranslation("ComplianceLog.srcAccountTitle"));
        srcAccountTitle.setKey("srcAccountTitle");
        srcAccountTitle.setSortProperty("srcAccountTitle");
        srcAccountTitle.setSortable(true).setResizable(true);

// SRC_BANK_CODE
        Header srcBankCodeHeader = new Header();
        srcBankCodeHeader.addClassName("form-header");
        Grid.Column srcBankCode = grid.addColumn(complianceLog -> complianceLog.getSrcBankCode() != null ? complianceLog.getSrcBankCode() : "NA")
                .setAutoWidth(true)
                .setHeader(srcBankCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcBankCodeHeader.setText(getTranslation("ComplianceLog.srcBankCode"));
        srcBankCode.setKey("srcBankCode");
        srcBankCode.setSortProperty("srcBankCode");
        srcBankCode.setSortable(true).setResizable(true);

// SERVICER
        Header servicerHeader = new Header();
        servicerHeader.addClassName("form-header");
        Grid.Column servicer = grid.addColumn(complianceLog -> complianceLog.getServicer() != null ? complianceLog.getServicer() : "NA")
                .setAutoWidth(true)
                .setHeader(servicerHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        servicerHeader.setText(getTranslation("ComplianceLog.servicer"));
        servicer.setKey("servicer");
        servicer.setSortProperty("servicer");
        servicer.setSortable(true).setResizable(true);

// ALIAS_STATUS
        Header aliasStatusHeader = new Header();
        aliasStatusHeader.addClassName("form-header");
        Grid.Column aliasStatus = grid.addColumn(complianceLog -> complianceLog.getAliasStatus() != null ? complianceLog.getAliasStatus() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasStatusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasStatusHeader.setText(getTranslation("ComplianceLog.aliasStatus"));
        aliasStatus.setKey("aliasStatus");
        aliasStatus.setSortProperty("aliasStatus");
        aliasStatus.setSortable(true).setResizable(true);

// ALIAS_EXPIRY
        Header aliasExpiryHeader = new Header();
        aliasExpiryHeader.addClassName("form-header");
        Grid.Column aliasExpiry = grid.addColumn(complianceLog -> complianceLog.getAliasExpiry() != null ? complianceLog.getAliasExpiry() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasExpiryHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasExpiryHeader.setText(getTranslation("ComplianceLog.aliasExpiry"));
        aliasExpiry.setKey("aliasExpiry");
        aliasExpiry.setSortProperty("aliasExpiry");
        aliasExpiry.setSortable(true).setResizable(true);

// ALIAS_START_DATE
        Header aliasStartDateHeader = new Header();
        aliasStartDateHeader.addClassName("form-header");
        Grid.Column aliasStartDate = grid.addColumn(complianceLog -> complianceLog.getAliasStartDate() != null ? complianceLog.getAliasStartDate() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasStartDateHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasStartDateHeader.setText(getTranslation("ComplianceLog.aliasStartDate"));
        aliasStartDate.setKey("aliasStartDate");
        aliasStartDate.setSortProperty("aliasStartDate");
        aliasStartDate.setSortable(true).setResizable(true);

// ALIAS_VALUE
        Header aliasValueHeader = new Header();
        aliasValueHeader.addClassName("form-header");
        Grid.Column aliasValue = grid.addColumn(complianceLog -> complianceLog.getAliasValue() != null ? complianceLog.getAliasValue() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasValueHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasValueHeader.setText(getTranslation("ComplianceLog.aliasValue"));
        aliasValue.setKey("aliasValue");
        aliasValue.setSortProperty("aliasValue");
        aliasValue.setSortable(true).setResizable(true);

// ALIAS_TYPE
        Header aliasTypeHeader = new Header();
        aliasTypeHeader.addClassName("form-header");
        Grid.Column aliasType = grid.addColumn(complianceLog -> complianceLog.getAliasType() != null ? complianceLog.getAliasType() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasTypeHeader.setText(getTranslation("ComplianceLog.aliasType"));
        aliasType.setKey("aliasType");
        aliasType.setSortProperty("aliasType");
        aliasType.setSortable(true).setResizable(true);

// USER_DOC_VALUE
        Header userDocValueHeader = new Header();
        userDocValueHeader.addClassName("form-header");
        Grid.Column userDocValue = grid.addColumn(complianceLog -> complianceLog.getUserDocValue() != null ? complianceLog.getUserDocValue() : "NA")
                .setAutoWidth(true)
                .setHeader(userDocValueHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        userDocValueHeader.setText(getTranslation("ComplianceLog.userDocValue"));
        userDocValue.setKey("userDocValue");
        userDocValue.setSortProperty("userDocValue");
        userDocValue.setSortable(true).setResizable(true);

// USER_DOC_TYPE
        Header userDocTypeHeader = new Header();
        userDocTypeHeader.addClassName("form-header");
        Grid.Column userDocType = grid.addColumn(complianceLog -> complianceLog.getUserDocType() != null ? complianceLog.getUserDocType() : "NA")
                .setAutoWidth(true)
                .setHeader(userDocTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        userDocTypeHeader.setText(getTranslation("ComplianceLog.userDocType"));
        userDocType.setKey("userDocType");
        userDocType.setSortProperty("userDocType");
        userDocType.setSortable(true).setResizable(true);

// ERROR_DESC
        Header errorDescHeader = new Header();
        errorDescHeader.addClassName("form-header");
        Grid.Column errorDesc = grid.addColumn(complianceLog -> complianceLog.getErrorDesc() != null ? complianceLog.getErrorDesc() : "NA")
                .setAutoWidth(true)
                .setHeader(errorDescHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        errorDescHeader.setText(getTranslation("ComplianceLog.errorDesc"));
        errorDesc.setKey("errorDesc");
        errorDesc.setSortProperty("errorDesc");
        errorDesc.setSortable(true).setResizable(true);

// ERROR_CODE
        Header errorCodeHeader = new Header();
        errorCodeHeader.addClassName("form-header");
        Grid.Column errorCode = grid.addColumn(complianceLog -> complianceLog.getErrorCode() != null ? complianceLog.getErrorCode() : "NA")
                .setAutoWidth(true)
                .setHeader(errorCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        errorCodeHeader.setText(getTranslation("ComplianceLog.errorCode"));
        errorCode.setKey("errorCode");
        errorCode.setSortProperty("errorCode");
        errorCode.setSortable(true).setResizable(true);

// ALIAS_RECORD_ID
        Header aliasRecordIdHeader = new Header();
        aliasRecordIdHeader.addClassName("form-header");
        Grid.Column aliasRecordId = grid.addColumn(complianceLog -> complianceLog.getAliasRecordId() != null ? complianceLog.getAliasRecordId() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasRecordIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasRecordIdHeader.setText(getTranslation("ComplianceLog.aliasRecordId"));
        aliasRecordId.setKey("aliasRecordId");
        aliasRecordId.setSortProperty("aliasRecordId");
        aliasRecordId.setSortable(true).setResizable(true);

// ACCOUNT_RECORD_ID
        Header accountRecordIdHeader = new Header();
        accountRecordIdHeader.addClassName("form-header");
        Grid.Column accountRecordId = grid.addColumn(complianceLog -> complianceLog.getAccountRecordId() != null ? complianceLog.getAccountRecordId() : "NA")
                .setAutoWidth(true)
                .setHeader(accountRecordIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        accountRecordIdHeader.setText(getTranslation("ComplianceLog.accountRecordId"));
        accountRecordId.setKey("accountRecordId");
        accountRecordId.setSortProperty("accountRecordId");
        accountRecordId.setSortable(true).setResizable(true);

// SETTLEMENT_DELAY_WALLET
        Header settlementDelayWalletHeader = new Header();
        settlementDelayWalletHeader.addClassName("form-header");
        Grid.Column settlementDelayWallet = grid.addColumn(complianceLog -> complianceLog.getSettlementDelayWallet() != null ? complianceLog.getSettlementDelayWallet() : "NA")
                .setAutoWidth(true)
                .setHeader(settlementDelayWalletHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        settlementDelayWalletHeader.setText(getTranslation("ComplianceLog.settlementDelayWallet"));
        settlementDelayWallet.setKey("settlementDelayWallet");
        settlementDelayWallet.setSortProperty("settlementDelayWallet");
        settlementDelayWallet.setSortable(true).setResizable(true);

// SRC_CHARGE_TYPE
        Header srcChargeTypeHeader = new Header();
        srcChargeTypeHeader.addClassName("form-header");
        Grid.Column srcChargeType = grid.addColumn(complianceLog -> complianceLog.getSrcChargeType() != null ? complianceLog.getSrcChargeType() : "NA")
                .setAutoWidth(true)
                .setHeader(srcChargeTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcChargeTypeHeader.setText(getTranslation("ComplianceLog.srcChargeType"));
        srcChargeType.setKey("srcChargeType");
        srcChargeType.setSortProperty("srcChargeType");
        srcChargeType.setSortable(true).setResizable(true);

// SETTLEMENT_DELAY_BANK
        Header settlementDelayBankHeader = new Header();
        settlementDelayBankHeader.addClassName("form-header");
        Grid.Column settlementDelayBank = grid.addColumn(complianceLog -> complianceLog.getSettlementDelayBank() != null ? complianceLog.getSettlementDelayBank() : "NA")
                .setAutoWidth(true)
                .setHeader(settlementDelayBankHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        settlementDelayBankHeader.setText(getTranslation("ComplianceLog.settlementDelayBank"));
        settlementDelayBank.setKey("settlementDelayBank");
        settlementDelayBank.setSortProperty("settlementDelayBank");
        settlementDelayBank.setSortable(true).setResizable(true);

// MERCHANT_PREFIX
        Header merchantPrefixHeader = new Header();
        merchantPrefixHeader.addClassName("form-header");
        Grid.Column merchantPrefix = grid.addColumn(complianceLog -> complianceLog.getMerchantPrefix() != null ? complianceLog.getMerchantPrefix() : "NA")
                .setAutoWidth(true)
                .setHeader(merchantPrefixHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        merchantPrefixHeader.setText(getTranslation("ComplianceLog.merchantPrefix"));
        merchantPrefix.setKey("merchantPrefix");
        merchantPrefix.setSortProperty("merchantPrefix");
        merchantPrefix.setSortable(true).setResizable(true);

// IS_REGISTERED
        Header isRegisteredHeader = new Header();
        isRegisteredHeader.addClassName("form-header");
        Grid.Column isRegistered = grid.addColumn(complianceLog -> complianceLog.getIsRegistered() != null ? complianceLog.getIsRegistered() : "NA")
                .setAutoWidth(true)
                .setHeader(isRegisteredHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        isRegisteredHeader.setText(getTranslation("ComplianceLog.isRegistered"));
        isRegistered.setKey("isRegistered");
        isRegistered.setSortProperty("isRegistered");
        isRegistered.setSortable(true).setResizable(true);

// DEST_CHARGE_WLLT
        Header destChargeWlltHeader = new Header();
        destChargeWlltHeader.addClassName("form-header");
        Grid.Column destChargeWllt = grid.addColumn(complianceLog -> complianceLog.getDestChargeWllt() != null ? complianceLog.getDestChargeWllt() : "NA")
                .setAutoWidth(true)
                .setHeader(destChargeWlltHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destChargeWlltHeader.setText(getTranslation("ComplianceLog.destChargeWllt"));
        destChargeWllt.setKey("destChargeWllt");
        destChargeWllt.setSortProperty("destChargeWllt");
        destChargeWllt.setSortable(true).setResizable(true);

// DEST_CHARGE_TYPE_WLLT
        Header destChargeTypeWlltHeader = new Header();
        destChargeTypeWlltHeader.addClassName("form-header");
        Grid.Column destChargeTypeWllt = grid.addColumn(complianceLog -> complianceLog.getDestChargeTypeWllt() != null ? complianceLog.getDestChargeTypeWllt() : "NA")
                .setAutoWidth(true)
                .setHeader(destChargeTypeWlltHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destChargeTypeWlltHeader.setText(getTranslation("ComplianceLog.destChargeTypeWllt"));
        destChargeTypeWllt.setKey("destChargeTypeWllt");
        destChargeTypeWllt.setSortProperty("destChargeTypeWllt");
        destChargeTypeWllt.setSortable(true).setResizable(true);

// DEST_CHARGE_BANK
        Header destChargeBankHeader = new Header();
        destChargeBankHeader.addClassName("form-header");
        Grid.Column destChargeBank = grid.addColumn(complianceLog -> complianceLog.getDestChargeBank() != null ? complianceLog.getDestChargeBank() : "NA")
                .setAutoWidth(true)
                .setHeader(destChargeBankHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destChargeBankHeader.setText(getTranslation("ComplianceLog.destChargeBank"));
        destChargeBank.setKey("destChargeBank");
        destChargeBank.setSortProperty("destChargeBank");
        destChargeBank.setSortable(true).setResizable(true);

// DEST_CHARGE_TYPE_BANK
        Header destChargeTypeBankHeader = new Header();
        destChargeTypeBankHeader.addClassName("form-header");
        Grid.Column destChargeTypeBank = grid.addColumn(complianceLog -> complianceLog.getDestChargeTypeBank() != null ? complianceLog.getDestChargeTypeBank() : "NA")
                .setAutoWidth(true)
                .setHeader(destChargeTypeBankHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destChargeTypeBankHeader.setText(getTranslation("ComplianceLog.destChargeTypeBank"));
        destChargeTypeBank.setKey("destChargeTypeBank");
        destChargeTypeBank.setSortProperty("destChargeTypeBank");
        destChargeTypeBank.setSortable(true).setResizable(true);

// CLOSURE_REASON
        Header closureReasonHeader = new Header();
        closureReasonHeader.addClassName("form-header");
        Grid.Column closureReason = grid.addColumn(complianceLog -> complianceLog.getClosureReason() != null ? complianceLog.getClosureReason() : "NA")
                .setAutoWidth(true)
                .setHeader(closureReasonHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        closureReasonHeader.setText(getTranslation("ComplianceLog.closureReason"));
        closureReason.setKey("closureReason");
        closureReason.setSortProperty("closureReason");
        closureReason.setSortable(true).setResizable(true);

// CLOSING_AUTHORIZER
        Header closingAuthorizerHeader = new Header();
        closingAuthorizerHeader.addClassName("form-header");
        Grid.Column closingAuthorizer = grid.addColumn(complianceLog -> complianceLog.getClosingAuthorizer() != null ? complianceLog.getClosingAuthorizer() : "NA")
                .setAutoWidth(true)
                .setHeader(closingAuthorizerHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        closingAuthorizerHeader.setText(getTranslation("ComplianceLog.closingAuthorizer"));
        closingAuthorizer.setKey("closingAuthorizer");
        closingAuthorizer.setSortProperty("closingAuthorizer");
        closingAuthorizer.setSortable(true).setResizable(true);

// CLOSURE_DATETIME
        Header closureDatetimeHeader = new Header();
        closureDatetimeHeader.addClassName("form-header");
        Grid.Column closureDatetime = grid.addColumn(complianceLog -> complianceLog.getClosureDatetime() != null ? complianceLog.getClosureDatetime() : "NA")
                .setAutoWidth(true)
                .setHeader(closureDatetimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        closureDatetimeHeader.setText(getTranslation("ComplianceLog.closureDatetime"));
        closureDatetime.setKey("closureDatetime");
        closureDatetime.setSortProperty("closureDatetime");
        closureDatetime.setSortable(true).setResizable(true);

// BUSINESS_NAME
        Header businessNameHeader = new Header();
        businessNameHeader.addClassName("form-header");
        Grid.Column businessName = grid.addColumn(complianceLog -> complianceLog.getBusinessName() != null ? complianceLog.getBusinessName() : "NA")
                .setAutoWidth(true)
                .setHeader(businessNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        businessNameHeader.setText(getTranslation("ComplianceLog.businessName"));
        businessName.setKey("businessName");
        businessName.setSortProperty("businessName");
        businessName.setSortable(true).setResizable(true);

// BATCH_STATUS_FILTER
        Header batchStatusFilterHeader = new Header();
        batchStatusFilterHeader.addClassName("form-header");
        Grid.Column batchStatusFilter = grid.addColumn(complianceLog -> complianceLog.getBatchStatusFilter() != null ? complianceLog.getBatchStatusFilter() : "NA")
                .setAutoWidth(true)
                .setHeader(batchStatusFilterHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        batchStatusFilterHeader.setText(getTranslation("ComplianceLog.batchStatusFilter"));
        batchStatusFilter.setKey("batchStatusFilter");
        batchStatusFilter.setSortProperty("batchStatusFilter");
        batchStatusFilter.setSortable(true).setResizable(true);

// BANK_ID
        Header bankIdHeader = new Header();
        bankIdHeader.addClassName("form-header");
        Grid.Column bankId = grid.addColumn(complianceLog -> complianceLog.getBankId() != null ? complianceLog.getBankId() : "NA")
                .setAutoWidth(true)
                .setHeader(bankIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        bankIdHeader.setText(getTranslation("ComplianceLog.bankId"));
        bankId.setKey("bankId");
        bankId.setSortProperty("bankId");
        bankId.setSortable(true).setResizable(true);

// RAAST_TRACE_REF_NO
        Header raastTraceRefNoHeader = new Header();
        raastTraceRefNoHeader.addClassName("form-header");
        Grid.Column raastTraceRefNo = grid.addColumn(complianceLog -> complianceLog.getRaastTraceRefNo() != null ? complianceLog.getRaastTraceRefNo() : "NA")
                .setAutoWidth(true)
                .setHeader(raastTraceRefNoHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastTraceRefNoHeader.setText(getTranslation("ComplianceLog.raastTraceRefNo"));
        raastTraceRefNo.setKey("raastTraceRefNo");
        raastTraceRefNo.setSortProperty("raastTraceRefNo");
        raastTraceRefNo.setSortable(true).setResizable(true);

// RAAST_END_TO_END_ID
        Header raastEndToEndIdHeader = new Header();
        raastEndToEndIdHeader.addClassName("form-header");
        Grid.Column raastEndToEndId = grid.addColumn(complianceLog -> complianceLog.getRaastEndToEndId() != null ? complianceLog.getRaastEndToEndId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastEndToEndIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastEndToEndIdHeader.setText(getTranslation("ComplianceLog.raastEndToEndId"));
        raastEndToEndId.setKey("raastEndToEndId");
        raastEndToEndId.setSortProperty("raastEndToEndId");
        raastEndToEndId.setSortable(true).setResizable(true);

// RAAST_RECON_MSG_ID
        Header raastReconMsgIdHeader = new Header();
        raastReconMsgIdHeader.addClassName("form-header");
        Grid.Column raastReconMsgId = grid.addColumn(complianceLog -> complianceLog.getRaastReconMsgId() != null ? complianceLog.getRaastReconMsgId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconMsgIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconMsgIdHeader.setText(getTranslation("ComplianceLog.raastReconMsgId"));
        raastReconMsgId.setKey("raastReconMsgId");
        raastReconMsgId.setSortProperty("raastReconMsgId");
        raastReconMsgId.setSortable(true).setResizable(true);

// RAAST_RECON_REPORT_ID
        Header raastReconReportIdHeader = new Header();
        raastReconReportIdHeader.addClassName("form-header");
        Grid.Column raastReconReportId = grid.addColumn(complianceLog -> complianceLog.getRaastReconReportId() != null ? complianceLog.getRaastReconReportId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconReportIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconReportIdHeader.setText(getTranslation("ComplianceLog.raastReconReportId"));
        raastReconReportId.setKey("raastReconReportId");
        raastReconReportId.setSortProperty("raastReconReportId");
        raastReconReportId.setSortable(true).setResizable(true);

// RAAST_RECON_DEBIT_AMOUNT
        Header raastReconDebitAmountHeader = new Header();
        raastReconDebitAmountHeader.addClassName("form-header");
        raastReconDebitAmountHeader.setText(getTranslation("ComplianceLog.raastReconDebitAmount"));
        Grid.Column raastReconDebitAmount = grid.addColumn(complianceLog -> complianceLog.getRaastReconDebitAmount() != null ? UIUtils.formatAmount(complianceLog.getRaastReconDebitAmount()) : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconDebitAmountHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconDebitAmount.setKey("raastReconDebitAmount");
        raastReconDebitAmount.setSortProperty("raastReconDebitAmount");
        raastReconDebitAmount.setSortable(true).setResizable(true);

// RAAST_RECON_CREDIT_AMOUNT
        Header raastReconCreditAmountHeader = new Header();
        raastReconCreditAmountHeader.addClassName("form-header");
        raastReconCreditAmountHeader.setText(getTranslation("ComplianceLog.raastReconCreditAmount"));
        Grid.Column raastReconCreditAmount = grid.addColumn(complianceLog -> complianceLog.getRaastReconCreditAmount() != null ? UIUtils.formatAmount(complianceLog.getRaastReconCreditAmount()) : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconCreditAmountHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconCreditAmount.setKey("raastReconCreditAmount");
        raastReconCreditAmount.setSortProperty("raastReconCreditAmount");
        raastReconCreditAmount.setSortable(true).setResizable(true);

// RAAST_RECON_TOTAL_NET_ENTRIES
        Header raastReconTotalNetEntriesHeader = new Header();
        raastReconTotalNetEntriesHeader.addClassName("form-header");
        Grid.Column raastReconTotalNetEntries = grid.addColumn(complianceLog -> complianceLog.getRaastReconTotalNetEntries() != null ? complianceLog.getRaastReconTotalNetEntries() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconTotalNetEntriesHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconTotalNetEntriesHeader.setText(getTranslation("ComplianceLog.raastReconTotalNetEntries"));
        raastReconTotalNetEntries.setKey("raastReconTotalNetEntries");
        raastReconTotalNetEntries.setSortProperty("raastReconTotalNetEntries");
        raastReconTotalNetEntries.setSortable(true).setResizable(true);

// RAAST_RECON_TOTAL_NET_AMOUNT
        Header raastReconTotalNetAmountHeader = new Header();
        raastReconTotalNetAmountHeader.addClassName("form-header");
        raastReconTotalNetAmountHeader.setText(getTranslation("ComplianceLog.raastReconTotalNetAmount"));
        Grid.Column raastReconTotalNetAmount = grid.addColumn(complianceLog -> complianceLog.getRaastReconTotalNetAmount() != null ? UIUtils.formatAmount(complianceLog.getRaastReconTotalNetAmount()) : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconTotalNetAmountHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconTotalNetAmount.setKey("raastReconTotalNetAmount");
        raastReconTotalNetAmount.setSortProperty("raastReconTotalNetAmount");
        raastReconTotalNetAmount.setSortable(true).setResizable(true);

// RAAST_RECON_TOTAL_NET_INDICATOR
        Header raastReconTotalNetIndicatorHeader = new Header();
        raastReconTotalNetIndicatorHeader.addClassName("form-header");
        Grid.Column raastReconTotalNetIndicator = grid.addColumn(complianceLog -> complianceLog.getRaastReconTotalNetIndicator() != null ? complianceLog.getRaastReconTotalNetIndicator() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconTotalNetIndicatorHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconTotalNetIndicatorHeader.setText(getTranslation("ComplianceLog.raastReconTotalNetIndicator"));
        raastReconTotalNetIndicator.setKey("raastReconTotalNetIndicator");
        raastReconTotalNetIndicator.setSortProperty("raastReconTotalNetIndicator");
        raastReconTotalNetIndicator.setSortable(true).setResizable(true);

// RAAST_RECON_TOTAL_CREDIT_NET_ENTRIES
        Header raastReconTotalCreditNetEntriesHeader = new Header();
        raastReconTotalCreditNetEntriesHeader.addClassName("form-header");
        Grid.Column raastReconTotalCreditNetEntries = grid.addColumn(complianceLog -> complianceLog.getRaastReconTotalCreditNetEntries() != null ? complianceLog.getRaastReconTotalCreditNetEntries() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconTotalCreditNetEntriesHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconTotalCreditNetEntriesHeader.setText(getTranslation("ComplianceLog.raastReconTotalCreditNetEntries"));
        raastReconTotalCreditNetEntries.setKey("raastReconTotalCreditNetEntries");
        raastReconTotalCreditNetEntries.setSortProperty("raastReconTotalCreditNetEntries");
        raastReconTotalCreditNetEntries.setSortable(true).setResizable(true);

// RAAST_RECON_TOTAL_CREDIT_NET_AMOUNT
        Header raastReconTotalCreditNetAmountHeader = new Header();
        raastReconTotalCreditNetAmountHeader.addClassName("form-header");
        raastReconTotalCreditNetAmountHeader.setText(getTranslation("ComplianceLog.raastReconTotalCreditNetAmount"));
        Grid.Column raastReconTotalCreditNetAmount = grid.addColumn(complianceLog -> complianceLog.getRaastReconTotalCreditNetAmount() != null ? UIUtils.formatAmount(complianceLog.getRaastReconTotalCreditNetAmount()) : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconTotalCreditNetAmountHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconTotalCreditNetAmount.setKey("raastReconTotalCreditNetAmount");
        raastReconTotalCreditNetAmount.setSortProperty("raastReconTotalCreditNetAmount");
        raastReconTotalCreditNetAmount.setSortable(true).setResizable(true);

// RAAST_RECON_TOTAL_DEBIT_NET_ENTRIES
        Header raastReconTotalDebitNetEntriesHeader = new Header();
        raastReconTotalDebitNetEntriesHeader.addClassName("form-header");
        Grid.Column raastReconTotalDebitNetEntries = grid.addColumn(complianceLog -> complianceLog.getRaastReconTotalDebitNetEntries() != null ? complianceLog.getRaastReconTotalDebitNetEntries() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconTotalDebitNetEntriesHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconTotalDebitNetEntriesHeader.setText(getTranslation("ComplianceLog.raastReconTotalDebitNetEntries"));
        raastReconTotalDebitNetEntries.setKey("raastReconTotalDebitNetEntries");
        // ------------------- End of Added New Columns -------------------


        // --- Start of New Added Columns for Grid/List View  //Samreen Koondhar on 03/11/2025---

        // IS_ALIAS_REGISTERED
        Header isAliasRegisteredHeader = new Header();
        isAliasRegisteredHeader.addClassName("form-header");
        isAliasRegisteredHeader.setText(getTranslation("ComplianceLog.isAliasRegistered"));
        Grid.Column isAliasRegistered = grid.addColumn(complianceLog -> complianceLog.getIsAliasRegistered() != null ? complianceLog.getIsAliasRegistered() : "NA")
                .setAutoWidth(true)
                .setHeader(isAliasRegisteredHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isAliasRegistered.setKey("isAliasRegistered");
        isAliasRegistered.setSortProperty("isAliasRegistered");
        isAliasRegistered.setSortable(true).setResizable(true);


// IS_ALIAS_DEFAULT
        Header isAliasDefaultHeader = new Header();
        isAliasDefaultHeader.addClassName("form-header");
        isAliasDefaultHeader.setText(getTranslation("ComplianceLog.isAliasDefault"));
        Grid.Column isAliasDefault = grid.addColumn(complianceLog -> complianceLog.getIsAliasDefault() != null ? complianceLog.getIsAliasDefault() : "NA")
                .setAutoWidth(true)
                .setHeader(isAliasDefaultHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isAliasDefault.setKey("isAliasDefault");
        isAliasDefault.setSortProperty("isAliasDefault");
        isAliasDefault.setSortable(true).setResizable(true);


// BENEFICIARY_ID
        Header beneficiaryIdHeader = new Header();
        beneficiaryIdHeader.addClassName("form-header");
        beneficiaryIdHeader.setText(getTranslation("ComplianceLog.beneficiaryId"));
        Grid.Column beneficiaryId = grid.addColumn(complianceLog -> complianceLog.getBeneficiaryId() != null ? complianceLog.getBeneficiaryId() : "NA")
                .setAutoWidth(true)
                .setHeader(beneficiaryIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        beneficiaryId.setKey("beneficiaryId");
        beneficiaryId.setSortProperty("beneficiaryId");
        beneficiaryId.setSortable(true).setResizable(true);


// BENE_BANK_CODE
        Header beneBankCodeHeader = new Header();
        beneBankCodeHeader.addClassName("form-header");
        beneBankCodeHeader.setText(getTranslation("ComplianceLog.beneBankCode"));
        Grid.Column beneBankCode = grid.addColumn(complianceLog -> complianceLog.getBeneBankCode() != null ? complianceLog.getBeneBankCode() : "NA")
                .setAutoWidth(true)
                .setHeader(beneBankCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        beneBankCode.setKey("beneBankCode");
        beneBankCode.setSortProperty("beneBankCode");
        beneBankCode.setSortable(true).setResizable(true);


// BENE_ACCT_TITLE
        Header beneAcctTitleHeader = new Header();
        beneAcctTitleHeader.addClassName("form-header");
        beneAcctTitleHeader.setText(getTranslation("ComplianceLog.beneAcctTitle"));
        Grid.Column beneAcctTitle = grid.addColumn(complianceLog -> complianceLog.getBeneAcctTitle() != null ? complianceLog.getBeneAcctTitle() : "NA")
                .setAutoWidth(true)
                .setHeader(beneAcctTitleHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        beneAcctTitle.setKey("beneAcctTitle");
        beneAcctTitle.setSortProperty("beneAcctTitle");
        beneAcctTitle.setSortable(true).setResizable(true);


// IS_BENEFICIARY_ALIAS
        Header isBeneficiaryAliasHeader = new Header();
        isBeneficiaryAliasHeader.addClassName("form-header");
        isBeneficiaryAliasHeader.setText(getTranslation("ComplianceLog.isBeneficiaryAlias"));
        Grid.Column isBeneficiaryAlias = grid.addColumn(complianceLog -> complianceLog.getIsBeneficiaryAlias() != null ? complianceLog.getIsBeneficiaryAlias() : "NA")
                .setAutoWidth(true)
                .setHeader(isBeneficiaryAliasHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isBeneficiaryAlias.setKey("isBeneficiaryAlias");
        isBeneficiaryAlias.setSortProperty("isBeneficiaryAlias");
        isBeneficiaryAlias.setSortable(true).setResizable(true);


// PAYMENT_PURPOSE
        Header paymentPurposeHeader = new Header();
        paymentPurposeHeader.addClassName("form-header");
        paymentPurposeHeader.setText(getTranslation("ComplianceLog.paymentPurpose"));
        Grid.Column paymentPurpose = grid.addColumn(complianceLog -> complianceLog.getPaymentPurpose() != null ? complianceLog.getPaymentPurpose() : "NA")
                .setAutoWidth(true)
                .setHeader(paymentPurposeHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        paymentPurpose.setKey("paymentPurpose");
        paymentPurpose.setSortProperty("paymentPurpose");
        paymentPurpose.setSortable(true).setResizable(true);


// CHANNEL_ID
        Header channelIdHeader = new Header();
        channelIdHeader.addClassName("form-header");
        channelIdHeader.setText(getTranslation("ComplianceLog.channelId"));
        Grid.Column channelId = grid.addColumn(complianceLog -> complianceLog.getChannelId() != null ? complianceLog.getChannelId() : "NA")
                .setAutoWidth(true)
                .setHeader(channelIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        channelId.setKey("channelId");
        channelId.setSortProperty("channelId");
        channelId.setSortable(true).setResizable(true);


// IS_REVERSAL_INITIATED
        Header isReversalInitiatedHeader = new Header();
        isReversalInitiatedHeader.addClassName("form-header");
        isReversalInitiatedHeader.setText(getTranslation("ComplianceLog.isReversalInitiated"));
        Grid.Column isReversalInitiated = grid.addColumn(complianceLog -> complianceLog.getIsReversalInitiated() != null ? complianceLog.getIsReversalInitiated() : "NA")
                .setAutoWidth(true)
                .setHeader(isReversalInitiatedHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isReversalInitiated.setKey("isReversalInitiated");
        isReversalInitiated.setSortProperty("isReversalInitiated");
        isReversalInitiated.setSortable(true).setResizable(true);


// IS_REVERSAL_SUCCESS
        Header isReversalSuccessHeader = new Header();
        isReversalSuccessHeader.addClassName("form-header");
        isReversalSuccessHeader.setText(getTranslation("ComplianceLog.isReversalSuccess"));
        Grid.Column isReversalSuccess = grid.addColumn(complianceLog -> complianceLog.getIsReversalSuccess() != null ? complianceLog.getIsReversalSuccess() : "NA")
                .setAutoWidth(true)
                .setHeader(isReversalSuccessHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isReversalSuccess.setKey("isReversalSuccess");
        isReversalSuccess.setSortProperty("isReversalSuccess");
        isReversalSuccess.setSortable(true).setResizable(true);


// REVERSAL_REASON
        Header reversalReasonHeader = new Header();
        reversalReasonHeader.addClassName("form-header");
        reversalReasonHeader.setText(getTranslation("ComplianceLog.reversalReason"));
        Grid.Column reversalReason = grid.addColumn(complianceLog -> complianceLog.getReversalReason() != null ? complianceLog.getReversalReason() : "NA")
                .setAutoWidth(true)
                .setHeader(reversalReasonHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        reversalReason.setKey("reversalReason");
        reversalReason.setSortProperty("reversalReason");
        reversalReason.setSortable(true).setResizable(true);


// IS_MERCHANT_TXN
        Header isMerchantTxnHeader = new Header();
        isMerchantTxnHeader.addClassName("form-header");
        isMerchantTxnHeader.setText(getTranslation("ComplianceLog.isMerchantTxn"));
        Grid.Column isMerchantTxn = grid.addColumn(complianceLog -> complianceLog.getIsMerchantTxn() != null ? complianceLog.getIsMerchantTxn() : "NA")
                .setAutoWidth(true)
                .setHeader(isMerchantTxnHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isMerchantTxn.setKey("isMerchantTxn");
        isMerchantTxn.setSortProperty("isMerchantTxn");
        isMerchantTxn.setSortable(true).setResizable(true);


// RULE_ID
        Header ruleIdHeader = new Header();
        ruleIdHeader.addClassName("form-header");
        ruleIdHeader.setText(getTranslation("ComplianceLog.ruleId"));
        Grid.Column ruleId = grid.addColumn(complianceLog -> complianceLog.getRuleId() != null ? complianceLog.getRuleId().toString() : "NA")
                .setAutoWidth(true)
                .setHeader(ruleIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        ruleId.setKey("ruleId");
        ruleId.setSortProperty("ruleId");
        ruleId.setSortable(true).setResizable(true);


// BENE_BANK_ACCT_NO
        Header beneBankAcctNoHeader = new Header();
        beneBankAcctNoHeader.addClassName("form-header");
        beneBankAcctNoHeader.setText(getTranslation("ComplianceLog.beneBankAcctNo"));
        Grid.Column beneBankAcctNo = grid.addColumn(complianceLog -> complianceLog.getBeneBankAcctNo() != null ? complianceLog.getBeneBankAcctNo() : "NA")
                .setAutoWidth(true)
                .setHeader(beneBankAcctNoHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        beneBankAcctNo.setKey("beneBankAcctNo");
        beneBankAcctNo.setSortProperty("beneBankAcctNo");
        beneBankAcctNo.setSortable(true).setResizable(true);


// PURPOSE_OF_TXN
        Header purposeOfTxnHeader = new Header();
        purposeOfTxnHeader.addClassName("form-header");
        purposeOfTxnHeader.setText(getTranslation("ComplianceLog.purposeOfTxn"));
        Grid.Column purposeOfTxn = grid.addColumn(complianceLog -> complianceLog.getPurposeOfTxn() != null ? complianceLog.getPurposeOfTxn() : "NA")
                .setAutoWidth(true)
                .setHeader(purposeOfTxnHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        purposeOfTxn.setKey("purposeOfTxn");
        purposeOfTxn.setSortProperty("purposeOfTxn");
        purposeOfTxn.setSortable(true).setResizable(true);


// MAP_ID
        Header mapIdHeader = new Header();
        mapIdHeader.addClassName("form-header");
        mapIdHeader.setText(getTranslation("ComplianceLog.mapId"));
        Grid.Column mapId = grid.addColumn(complianceLog -> complianceLog.getMapId() != null ? complianceLog.getMapId() : "NA")
                .setAutoWidth(true)
                .setHeader(mapIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        mapId.setKey("mapId");
        mapId.setSortProperty("mapId");
        mapId.setSortable(true).setResizable(true);

        /// ///end ////////
        return grid;
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(ComplianceLogListView) \n");

            List<ComplianceLog> complianceLogList = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {getTranslation("ComplianceLog.rrn"),
                    getTranslation("ComplianceLog.serviceName"),
                    getTranslation("ComplianceLog.origDataElement"),
                    getTranslation("ComplianceLog.mobileNumber"),
                    getTranslation("ComplianceLog.apiName"),
                    getTranslation("WalletGeneralLedger.channel"),
                    getTranslation("ComplianceLog.biller"),
                    getTranslation("ComplianceLog.TranCurrency"),
                    getTranslation("ComplianceLog.amountTran"),
                    getTranslation("ComplianceLog.srcAmountCharge"),
                    getTranslation("ComplianceLog.destAmountCharge"),
//                    getTranslation("ComplianceLog.taxAmount"),
                    getTranslation("ComplianceLog.tranDateTime"),
                    getTranslation("ComplianceLog.respCode"),
                    getTranslation("ComplianceLog.stan"),
                    getTranslation("ComplianceLog.destMobileNumber"),
                    getTranslation("ComplianceLog.consumerNumber"),
                    getTranslation("ComplianceLog.externalId"),
                    getTranslation("ComplianceLog.externalRespCode"),
                    getTranslation("ComplianceLog.externalRespCodeDesc"),
                    getTranslation("WebServiceSecurityParameters.GPSLatitude"),
                    getTranslation("WebServiceSecurityParameters.GPSLongtitude"),

                    // --- New Columns Added by Samreen Koondhar on 7/10/2025  Start ---
                    getTranslation("ComplianceLog.srcAmt"),
                    getTranslation("ComplianceLog.srcCurrency"),
                    getTranslation("ComplianceLog.raastRequestId"),
                    getTranslation("ComplianceLog.raastRecordId"),
                    getTranslation("ComplianceLog.raastMsgId"),
                    getTranslation("ComplianceLog.raastId"),
                    getTranslation("ComplianceLog.isPaymentPosted"),
                    getTranslation("ComplianceLog.isPaymentStatusReceived"),
                    getTranslation("ComplianceLog.isPaymentAccepted"),
                    getTranslation("ComplianceLog.isPaymentReceived"),
                    getTranslation("ComplianceLog.isPaymentStatusSent"),
                    getTranslation("ComplianceLog.paymentCreditDateTime"),
                    getTranslation("ComplianceLog.srcAccountTitle"),
                    getTranslation("ComplianceLog.srcBankCode"),
                    getTranslation("ComplianceLog.servicer"),
                    getTranslation("ComplianceLog.aliasStatus"),
                    getTranslation("ComplianceLog.aliasExpiry"),
                    getTranslation("ComplianceLog.aliasStartDate"),
                    getTranslation("ComplianceLog.aliasValue"),
                    getTranslation("ComplianceLog.aliasType"),
                    getTranslation("ComplianceLog.userDocValue"),
                    getTranslation("ComplianceLog.userDocType"),
                    getTranslation("ComplianceLog.errorDesc"),
                    getTranslation("ComplianceLog.errorCode"),
                    getTranslation("ComplianceLog.aliasRecordId"),
                    getTranslation("ComplianceLog.accountRecordId"),
                    getTranslation("ComplianceLog.settlementDelayWallet"),
                    getTranslation("ComplianceLog.srcChargeType"),
                    getTranslation("ComplianceLog.settlementDelayBank"),
                    getTranslation("ComplianceLog.merchantPrefix"),
                    getTranslation("ComplianceLog.isRegistered"),
                    getTranslation("ComplianceLog.destChargeWllt"),
                    getTranslation("ComplianceLog.destChargeTypeWllt"),
                    getTranslation("ComplianceLog.destChargeBank"),
                    getTranslation("ComplianceLog.destChargeTypeBank"),
                    getTranslation("ComplianceLog.closureReason"),
                    getTranslation("ComplianceLog.closingAuthorizer"),
                    getTranslation("ComplianceLog.closureDatetime"),
                    getTranslation("ComplianceLog.businessName"),
                    getTranslation("ComplianceLog.batchStatusFilter"),
                    getTranslation("ComplianceLog.bankId"),
                    getTranslation("ComplianceLog.raastTraceRefNo"),
                    getTranslation("ComplianceLog.raastEndToEndId"),
                    getTranslation("ComplianceLog.raastReconMsgId"),
                    getTranslation("ComplianceLog.raastReconReportId"),
                    getTranslation("ComplianceLog.raastReconDebitAmount"),
                    getTranslation("ComplianceLog.raastReconCreditAmount"),
                    getTranslation("ComplianceLog.raastReconTotalNetEntries"),
                    getTranslation("ComplianceLog.raastReconTotalNetAmount"),
                    getTranslation("ComplianceLog.raastReconTotalNetIndicator"),
                    getTranslation("ComplianceLog.raastReconTotalCreditNetEntries"),
                    getTranslation("ComplianceLog.raastReconTotalCreditNetAmount"),
                    getTranslation("ComplianceLog.raastReconTotalDebitNetEntries"),

                    //end

                    // --- Added by Samrren Koondhar on 03/11/2025
                    getTranslation("ComplianceLog.isAliasRegistered"),
                    getTranslation("ComplianceLog.isAliasDefault"),
                    getTranslation("ComplianceLog.beneficiaryId"),
                    getTranslation("ComplianceLog.beneBankCode"),
                    getTranslation("ComplianceLog.beneAcctTitle"),
                    getTranslation("ComplianceLog.isBeneficiaryAlias"),
                    getTranslation("ComplianceLog.paymentPurpose"),
                    getTranslation("ComplianceLog.channelId"),
                    getTranslation("ComplianceLog.isReversalInitiated"),
                    getTranslation("ComplianceLog.isReversalSuccess"),
                    getTranslation("ComplianceLog.reversalReason"),
                    getTranslation("ComplianceLog.isMerchantTxn"),
                    getTranslation("ComplianceLog.ruleId"),
                    getTranslation("ComplianceLog.beneBankAcctNo"),
                    getTranslation("ComplianceLog.purposeOfTxn"),
                    getTranslation("ComplianceLog.mapId"),
                    /// /end////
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

            for (ComplianceLog data : complianceLogList) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(data.getRrn() != null ? data.getRrn() : "NA");
                row.createCell(index++).setCellValue(data.getServiceName() != null ? data.getServiceName() : "NA");
                row.createCell(index++).setCellValue(data.getOrigDataElement() != null ? data.getOrigDataElement() : "NA");
                row.createCell(index++).setCellValue(data.getMobileNumber() != null ? data.getMobileNumber() : "NA");
                row.createCell(index++).setCellValue(data.getApiName() != null ? data.getApiName() : "NA");
                row.createCell(index++).setCellValue(data.getChannel() != null ? data.getChannel().getChannelName() : "NA");
                row.createCell(index++).setCellValue(data.getBillerName() != null ? data.getBillerName() : "NA");
                row.createCell(index++).setCellValue(data.getTranCurrency() != null ? checkIfUSDOrCDF(data.getTranCurrency()) : "NA");
                row.createCell(index++).setCellValue(data.getAmountTran() != null ? UIUtils.formatAmount(data.getAmountTran()) : "NA");
                row.createCell(index++).setCellValue(data.getSrcAmountCharge() != null ? UIUtils.formatAmount(data.getSrcAmountCharge()) : "NA");
                row.createCell(index++).setCellValue(data.getDestAmountCharge() != null ? UIUtils.formatAmount(data.getDestAmountCharge()) : "NA");
//                row.createCell(index++).setCellValue(data.getTaxAmount() != null ? UIUtils.formatAmount(data.getTaxAmount()) : "NA");
                row.createCell(index++).setCellValue(data.getTranDateTime() != null ? UIUtils.getLocalDateTimeString(data.getTranDateTime()) : "NA");
                row.createCell(index++).setCellValue(data.getRespCode() != null ? data.getRespCode().toString() : "");
                row.createCell(index++).setCellValue(data.getStan() != null ? data.getStan() : "NA");
                row.createCell(index++).setCellValue(data.getDestMobileNumber() != null ? data.getDestMobileNumber() : "NA");
                row.createCell(index++).setCellValue(data.getConsumerNum() != null ? data.getConsumerNum() : "NA");
                row.createCell(index++).setCellValue(data.getBillerTxnId() != null ? data.getBillerTxnId() : "NA");
                row.createCell(index++).setCellValue(data.getBillerRespCode() != null ? data.getBillerRespCode() : "NA");
                row.createCell(index++).setCellValue(data.getBillerRespCodeDesc() != null ? data.getBillerRespCodeDesc() : "NA");
                row.createCell(index++).setCellValue(data.getWebServiceSecurityParameters() != null ? data.getWebServiceSecurityParameters().getGPSLatitude() : "NA");
                row.createCell(index++).setCellValue(data.getWebServiceSecurityParameters() != null ? data.getWebServiceSecurityParameters().getGPSLongtitude() : "NA");

                // New Columns Data Insertion
                row.createCell(index++).setCellValue(data.getSrcAmt() != null ? data.getSrcAmt() : "NA");
                row.createCell(index++).setCellValue(data.getSrcCurrency() != null ? data.getSrcCurrency() : "NA");
                row.createCell(index++).setCellValue(data.getRaastRequestId() != null ? data.getRaastRequestId() : "NA");
                row.createCell(index++).setCellValue(data.getRaastRecordId() != null ? data.getRaastRecordId() : "NA");
                row.createCell(index++).setCellValue(data.getRaastMsgId() != null ? data.getRaastMsgId() : "NA");
                row.createCell(index++).setCellValue(data.getRaastId() != null ? data.getRaastId() : "NA");

                // NUMBER(1) fields ko Yes/No mein convert kiya gaya hai
                row.createCell(index++).setCellValue(data.getIsPaymentPosted() != null && data.getIsPaymentPosted() == 1 ? "Yes" : "No");
                row.createCell(index++).setCellValue(data.getIsPaymentStatusReceived() != null && data.getIsPaymentStatusReceived() == 1 ? "Yes" : "No");
                row.createCell(index++).setCellValue(data.getIsPaymentAccepted() != null && data.getIsPaymentAccepted() == 1 ? "Yes" : "No");
                row.createCell(index++).setCellValue(data.getIsPaymentReceived() != null && data.getIsPaymentReceived() == 1 ? "Yes" : "No");
                row.createCell(index++).setCellValue(data.getIsPaymentStatusSent() != null && data.getIsPaymentStatusSent() == 1 ? "Yes" : "No");

//                // PAYMENT_CREDIT_DATE_TIME
//                row.createCell(index++).setCellValue(data.getPaymentCreditDateTime() != null ? UIUtils.getLocalDateTimeString(data.getPaymentCreditDateTime()) : "NA");

                row.createCell(index++).setCellValue(data.getSrcAccountTitle() != null ? data.getSrcAccountTitle() : "NA");
                row.createCell(index++).setCellValue(data.getSrcBankCode() != null ? data.getSrcBankCode() : "NA");
                row.createCell(index++).setCellValue(data.getServicer() != null ? data.getServicer() : "NA");
                row.createCell(index++).setCellValue(data.getAliasStatus() != null ? data.getAliasStatus() : "NA");
                row.createCell(index++).setCellValue(data.getAliasExpiry() != null ? data.getAliasExpiry() : "NA");
                row.createCell(index++).setCellValue(data.getAliasStartDate() != null ? data.getAliasStartDate() : "NA");
                row.createCell(index++).setCellValue(data.getAliasValue() != null ? data.getAliasValue() : "NA");
                row.createCell(index++).setCellValue(data.getAliasType() != null ? data.getAliasType() : "NA");
                row.createCell(index++).setCellValue(data.getUserDocValue() != null ? data.getUserDocValue() : "NA");
                row.createCell(index++).setCellValue(data.getUserDocType() != null ? data.getUserDocType() : "NA");
                row.createCell(index++).setCellValue(data.getErrorDesc() != null ? data.getErrorDesc() : "NA");
                row.createCell(index++).setCellValue(data.getErrorCode() != null ? data.getErrorCode() : "NA");
                row.createCell(index++).setCellValue(data.getAliasRecordId() != null ? data.getAliasRecordId() : "NA");
                row.createCell(index++).setCellValue(data.getAccountRecordId() != null ? data.getAccountRecordId() : "NA");
                row.createCell(index++).setCellValue(data.getSettlementDelayWallet() != null ? data.getSettlementDelayWallet() : "NA");
                row.createCell(index++).setCellValue(data.getSrcChargeType() != null ? data.getSrcChargeType() : "NA");
                row.createCell(index++).setCellValue(data.getSettlementDelayBank() != null ? data.getSettlementDelayBank() : "NA");
                row.createCell(index++).setCellValue(data.getMerchantPrefix() != null ? data.getMerchantPrefix() : "NA");
                row.createCell(index++).setCellValue(data.getIsRegistered() != null ? data.getIsRegistered() : "NA");
                row.createCell(index++).setCellValue(data.getDestChargeWllt() != null ? data.getDestChargeWllt() : "NA");
                row.createCell(index++).setCellValue(data.getDestChargeTypeWllt() != null ? data.getDestChargeTypeWllt() : "NA");
                row.createCell(index++).setCellValue(data.getDestChargeBank() != null ? data.getDestChargeBank() : "NA");
                row.createCell(index++).setCellValue(data.getDestChargeTypeBank() != null ? data.getDestChargeTypeBank() : "NA");
                row.createCell(index++).setCellValue(data.getClosureReason() != null ? data.getClosureReason() : "NA");
                row.createCell(index++).setCellValue(data.getClosingAuthorizer() != null ? data.getClosingAuthorizer() : "NA");
                row.createCell(index++).setCellValue(data.getClosureDatetime() != null ? data.getClosureDatetime() : "NA");
                row.createCell(index++).setCellValue(data.getBusinessName() != null ? data.getBusinessName() : "NA");
                row.createCell(index++).setCellValue(data.getBatchStatusFilter() != null ? data.getBatchStatusFilter() : "NA");
                row.createCell(index++).setCellValue(data.getBankId() != null ? data.getBankId() : "NA");
                row.createCell(index++).setCellValue(data.getRaastTraceRefNo() != null ? data.getRaastTraceRefNo() : "NA");
                row.createCell(index++).setCellValue(data.getRaastEndToEndId() != null ? data.getRaastEndToEndId() : "NA");
                row.createCell(index++).setCellValue(data.getRaastReconMsgId() != null ? data.getRaastReconMsgId() : "NA");
                row.createCell(index++).setCellValue(data.getRaastReconReportId() != null ? data.getRaastReconReportId() : "NA");
                row.createCell(index++).setCellValue(data.getRaastReconDebitAmount() != null ? UIUtils.formatAmount(data.getRaastReconDebitAmount()) : "NA");
                row.createCell(index++).setCellValue(data.getRaastReconCreditAmount() != null ? UIUtils.formatAmount(data.getRaastReconCreditAmount()) : "NA");
                row.createCell(index++).setCellValue(data.getRaastReconTotalNetEntries() != null ? data.getRaastReconTotalNetEntries() : "NA");
                row.createCell(index++).setCellValue(data.getRaastReconTotalNetAmount() != null ? UIUtils.formatAmount(data.getRaastReconTotalNetAmount()) : "NA");
                row.createCell(index++).setCellValue(data.getRaastReconTotalNetIndicator() != null ? data.getRaastReconTotalNetIndicator() : "NA");
                row.createCell(index++).setCellValue(data.getRaastReconTotalCreditNetEntries() != null ? data.getRaastReconTotalCreditNetEntries() : "NA");
                row.createCell(index++).setCellValue(data.getRaastReconTotalCreditNetAmount() != null ? UIUtils.formatAmount(data.getRaastReconTotalCreditNetAmount()) : "NA");
                row.createCell(index++).setCellValue(data.getRaastReconTotalDebitNetEntries() != null ? data.getRaastReconTotalDebitNetEntries() : "NA");




// --- New Cell  ---
                row.createCell(index++).setCellValue(data.getIsAliasRegistered() != null ? data.getIsAliasRegistered() : "NA");
                row.createCell(index++).setCellValue(data.getIsAliasDefault() != null ? data.getIsAliasDefault() : "NA");
                row.createCell(index++).setCellValue(data.getBeneficiaryId() != null ? data.getBeneficiaryId() : "NA");
                row.createCell(index++).setCellValue(data.getBeneBankCode() != null ? data.getBeneBankCode() : "NA");
                row.createCell(index++).setCellValue(data.getBeneAcctTitle() != null ? data.getBeneAcctTitle() : "NA");
                row.createCell(index++).setCellValue(data.getIsBeneficiaryAlias() != null ? data.getIsBeneficiaryAlias() : "NA");
                row.createCell(index++).setCellValue(data.getPaymentPurpose() != null ? data.getPaymentPurpose() : "NA");
                row.createCell(index++).setCellValue(data.getChannelId() != null ? data.getChannelId() : "NA");
                row.createCell(index++).setCellValue(data.getIsReversalInitiated() != null ? data.getIsReversalInitiated() : "NA");
                row.createCell(index++).setCellValue(data.getIsReversalSuccess() != null ? data.getIsReversalSuccess() : "NA");
                row.createCell(index++).setCellValue(data.getReversalReason() != null ? data.getReversalReason() : "NA");
                row.createCell(index++).setCellValue(data.getIsMerchantTxn() != null ? data.getIsMerchantTxn() : "NA");
                row.createCell(index++).setCellValue(data.getRuleId() != null ? data.getRuleId().toString() : "NA");
                row.createCell(index++).setCellValue(data.getBeneBankAcctNo() != null ? data.getBeneBankAcctNo() : "NA");
                row.createCell(index++).setCellValue(data.getPurposeOfTxn() != null ? data.getPurposeOfTxn() : "NA");
                row.createCell(index++).setCellValue(data.getMapId() != null ? data.getMapId() : "NA");
// --- End ---
            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("ComplianceLog.xlsx", new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        } catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(ComplianceLogListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(ComplianceLogListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(ComplianceLogListView): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private byte[] convertToByteArray(XSSFWorkbook workbook) throws Exception {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            workbook.write(bos);
        }
        finally {
            bos.close();
        }
        return bos.toByteArray();
    }

    public boolean isDigitOnly(String text) {

        boolean isDigit = false;

        if (text.matches("[0-9]+") && text.length() > 2) {
            isDigit = true;
        } else {
            isDigit = false;
        }

        return isDigit;
    }

    public String checkIfUSDOrCDF(String currency) {
        if (currency.equals("976") || currency.equals("840")) {
            return getTranslation(EnumCaptions.CurrencyEnum.valueOfKey(currency).getName());
        }
        return currency;
    }


    private Component createChannel(ComplianceLog complianceLog) {
        ListItem item = new ListItem(complianceLog.getChannel() != null ? complianceLog.getChannel().getChannelName() : "NA");
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }


    // --- BULK EXPORT/DOWNLOAD  Updated by Samreen Koondhar on 04/11/2025----START ---
    ///////// --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 04/11/2025----START ---

    // EXCEL_COLUMNS_MAP_INTERNAL: Key = Field Name (Data Extraction) / Value = Translation Key (For getTranslation())
    private static final java.util.Map<String, String> EXCEL_COLUMNS_MAP_INTERNAL = new LinkedHashMap<String, String>() {{

        // --- ComplianceLog Fields --- // <--- Name Updated
        put("rrn", "ComplianceLog.rrn");
        put("serviceName", "ComplianceLog.serviceName");
        put("origDataElement", "ComplianceLog.origDataElement");
        put("mobileNumber", "ComplianceLog.mobileNumber");
        put("channel", "ComplianceLog.channel");
        put("apiName", "ComplianceLog.apiName");
        put("billerName", "ComplianceLog.biller");
        put("tranCurrency", "ComplianceLog.TranCurrency");
        put("amountTran", "ComplianceLog.amountTran");
        put("srcAmountCharge", "ComplianceLog.srcAmountCharge");
        put("destAmountCharge", "ComplianceLog.destAmountCharge");
        put("tranDateTime", "ComplianceLog.tranDateTime");
        put("respCode", "ComplianceLog.respCode");
        put("stan", "ComplianceLog.stan");
        put("destMobileNumber", "ComplianceLog.destMobileNumber");
        put("consumerNumber", "ComplianceLog.consumerNumber");
        put("externalId", "ComplianceLog.externalId");
        put("externalRespCode", "ComplianceLog.externalRespCode");
        put("externalRespCodeDesc", "ComplianceLog.externalRespCodeDesc");
        put("gpsLatitude", "ComplianceLog.gpsLatitude");
        put("gpsLongtitude", "ComplianceLog.gpsLongtitude");

        // --- New Columns Added by Samreen Koondhar on 7/10/2025 Start ---
        put("srcAmt", "ComplianceLog.srcAmt");
        put("srcCurrency", "ComplianceLog.srcCurrency");
        put("raastRequestId", "ComplianceLog.raastRequestId");
        put("raastRecordId", "ComplianceLog.raastRecordId");
        put("raastMsgId", "ComplianceLog.raastMsgId");
        put("raastId", "ComplianceLog.raastId");
        put("isPaymentPosted", "ComplianceLog.isPaymentPosted");
        put("isPaymentStatusReceived", "ComplianceLog.isPaymentStatusReceived");
        put("isPaymentAccepted", "ComplianceLog.isPaymentAccepted");
        put("isPaymentReceived", "ComplianceLog.isPaymentReceived");
        put("isPaymentStatusSent", "ComplianceLog.isPaymentStatusSent");
        put("paymentCreditDateTime", "ComplianceLog.paymentCreditDateTime");
        put("srcAccountTitle", "ComplianceLog.srcAccountTitle");
        put("srcBankCode", "ComplianceLog.srcBankCode");
        put("servicer", "ComplianceLog.servicer");
        put("aliasStatus", "ComplianceLog.aliasStatus");
        put("aliasExpiry", "ComplianceLog.aliasExpiry");
        put("aliasStartDate", "ComplianceLog.aliasStartDate");
        put("aliasValue", "ComplianceLog.aliasValue");
        put("aliasType", "ComplianceLog.aliasType");
        put("userDocValue", "ComplianceLog.userDocValue");
        put("userDocType", "ComplianceLog.userDocType");
        put("errorDesc", "ComplianceLog.errorDesc");
        put("errorCode", "ComplianceLog.errorCode");
        put("aliasRecordId", "ComplianceLog.aliasRecordId");
        put("accountRecordId", "ComplianceLog.accountRecordId");
        put("settlementDelayWallet", "ComplianceLog.settlementDelayWallet");
        put("srcChargeType", "ComplianceLog.srcChargeType");
        put("settlementDelayBank", "ComplianceLog.settlementDelayBank");
        put("merchantPrefix", "ComplianceLog.merchantPrefix");
        put("isRegistered", "ComplianceLog.isRegistered");
        put("destChargeWllt", "ComplianceLog.destChargeWllt");
        put("destChargeTypeWllt", "ComplianceLog.destChargeTypeWllt");
        put("destChargeBank", "ComplianceLog.destChargeBank");
        put("destChargeTypeBank", "ComplianceLog.destChargeTypeBank");
        put("closureReason", "ComplianceLog.closureReason");
        put("closingAuthorizer", "ComplianceLog.closingAuthorizer");
        put("closureDatetime", "ComplianceLog.closureDatetime");
        put("businessName", "ComplianceLog.businessName");
        put("batchStatusFilter", "ComplianceLog.batchStatusFilter");
        put("bankId", "ComplianceLog.bankId");
        put("raastTraceRefNo", "ComplianceLog.raastTraceRefNo");
        put("raastEndToEndId", "ComplianceLog.raastEndToEndId");
        put("raastReconMsgId", "ComplianceLog.raastReconMsgId");
        put("raastReconReportId", "ComplianceLog.raastReconReportId");
        put("raastReconDebitAmount", "ComplianceLog.raastReconDebitAmount");
        put("raastReconCreditAmount", "ComplianceLog.raastReconCreditAmount");
        put("raastReconTotalNetEntries", "ComplianceLog.raastReconTotalNetEntries");
        put("raastReconTotalNetAmount", "ComplianceLog.raastReconTotalNetAmount");
        put("raastReconTotalNetIndicator", "ComplianceLog.raastReconTotalNetIndicator");
        put("raastReconTotalCreditNetEntries", "ComplianceLog.raastReconTotalCreditNetEntries");
        put("raastReconTotalCreditNetAmount", "ComplianceLog.raastReconTotalCreditNetAmount");
        put("raastReconTotalDebitNetEntries", "ComplianceLog.raastReconTotalDebitNetEntries");
        // --- end 7/10/2025 ---
        // --- Added by Samrren Koondhar on 03/11/2025 ---
        put("isAliasRegistered", "ComplianceLog.isAliasRegistered");
        put("isAliasDefault", "ComplianceLog.isAliasDefault");
        put("beneficiaryId", "ComplianceLog.beneficiaryId");
        put("beneBankCode", "ComplianceLog.beneBankCode");
        put("beneAcctTitle", "ComplianceLog.beneAcctTitle");
        put("isBeneficiaryAlias", "ComplianceLog.isBeneficiaryAlias");
        put("paymentPurpose", "ComplianceLog.paymentPurpose");
        put("channelId", "ComplianceLog.channelId");
        put("isReversalInitiated", "ComplianceLog.isReversalInitiated");
        put("isReversalSuccess", "ComplianceLog.isReversalSuccess");
        put("reversalReason", "ComplianceLog.reversalReason");
        put("isMerchantTxn", "ComplianceLog.isMerchantTxn");
        put("ruleId", "ComplianceLog.ruleId");
        put("beneBankAcctNo", "ComplianceLog.beneBankAcctNo");
        put("purposeOfTxn", "ComplianceLog.purposeOfTxn");
        put("mapId", "ComplianceLog.mapId");
        // --- End 03/11/2025 ---
    }};

    public static final java.util.Map<String, String> EXCEL_COLUMNS_MAP = Collections.unmodifiableMap(EXCEL_COLUMNS_MAP_INTERNAL);

    public static final List<String> EXCEL_COLUMNS_ORDER = Collections.unmodifiableList(
            new java.util.ArrayList<>(EXCEL_COLUMNS_MAP.keySet()) // Contains field names: "rrn", "mobileNumber", "tranCurrency", etc.
    );


    private void handleBulkDownloadClick() {
        try {
            ComplianceLogFilter filter = this.complianceLogSearchForm.getCurrentFilter();
            List<ComplianceLog> allData = this.complianceLogImplementation.findAllComplianceLogForDownload(
                    filter.getRrnFilter(),           // 1. rrn
                    filter.getOrigDataElement(),      // 2. origDataElement
                    filter.getRespCodeFilter(),       // 3. respCode
                    filter.getStanFilter(),           // 4. stan
                    filter.getCnicFilter(),           // 5. cnic
                    null,
                    filter.getCardNumberFilter(),     // 7. cardNumber
                    filter.getAccountNumberFilter(),  // 8. accountNumber
                    filter.getMobileNumberFilter(),   // 9. mobileNumber
                    filter.getFileRefNumberFilter(),  // 10. fileRefNumber
                    filter.getApiNameFilter(),        // 11. apiName
                    filter.getServiceNameFilter(),    // 12. serviceName
                    filter.getDestinationMobileFilter(),// 13. destinationMobile
                    null,
                    null,
                    filter.getTranCurrencyFilter() != null ? filter.getTranCurrencyFilter().name() : null,
                    filter.getChannelUIFilter(),       // 17. channel
                    (filter.getBillerConfigurationFilter() != null ? filter.getBillerConfigurationFilter().getBillerName() : null),
                    filter.getConsumerNumberFilter(), // 19. consumerNumber
                    filter.getTransactionFromDateTime(),// 20. transactionDateFrom
                    filter.getTransactionToDateTime() // 21. transactionDateTo
            );

            if (allData.isEmpty()) {
                Notification.show(getTranslation("main.NoRecordFoundForDownload"), 3000, Notification.Position.BOTTOM_END);
                return;
            }

            // Excel Generation Logic
            Supplier<InputStream> excelGenerator = () -> {
                try {
                    ByteArrayOutputStream excelStream = new ByteArrayOutputStream();
                    Workbook workbook = new XSSFWorkbook();
                    Sheet sheet = workbook.createSheet("ComplianceLogs");

                    // --- BOLD STYLE CREATION ---
                    Font headerFont = workbook.createFont();
                    headerFont.setBold(true);

                    org.apache.poi.ss.usermodel.CellStyle headerCellStyle = workbook.createCellStyle();
                    headerCellStyle.setFont(headerFont);
                    // ---------------------------

                    // --- DECIMAL NUMBER STYLE CREATION (FIXED: decimalStyle definition added here) ---
                    org.apache.poi.ss.usermodel.DataFormat format = workbook.createDataFormat();
                    org.apache.poi.ss.usermodel.CellStyle decimalStyle = workbook.createCellStyle(); // <--- DECIMAL STYLE DECLARATION
                    decimalStyle.setDataFormat(format.getFormat("0.00"));
                    // --------------------------------------------------------------------------------

                    Class<?> clazz = ComplianceLog.class;

                    Row headerRow = sheet.createRow(0);
                    int colNumHeader = 0;

                    for (String fieldName : EXCEL_COLUMNS_ORDER) {
                        // ... (Header creation logic) ...
                        String translationKey = EXCEL_COLUMNS_MAP.get(fieldName);
                        org.apache.poi.ss.usermodel.Cell cell = headerRow.createCell(colNumHeader++);
                        cell.setCellValue(getTranslation(translationKey));
                        cell.setCellStyle(headerCellStyle);
                    }


                    int rowNum = 1;
                    for (ComplianceLog item : allData) {
                        Row row = sheet.createRow(rowNum++);
                        int colNumData = 0;

                        for (String fieldName : EXCEL_COLUMNS_ORDER) {
                            try {
                                String cellValue = "";

                                boolean isAmountColumn = fieldName.equals("amountTran") ||
                                        fieldName.equals("srcAmountCharge") ||
                                        fieldName.equals("destAmountCharge");

                                if (fieldName.equals("gpsLatitude")) {
                                    cellValue = item.getWebServiceSecurityParameters() != null ? item.getWebServiceSecurityParameters().getGPSLatitude() : "NA";
                                }
                                else if (fieldName.equals("gpsLongtitude")) {
                                    cellValue = item.getWebServiceSecurityParameters() != null ? item.getWebServiceSecurityParameters().getGPSLongtitude() : "NA";
                                }
                                else if (fieldName.equals("billerName")) {
                                    cellValue = item.getBillerName() != null ? item.getBillerName() : "NA";
                                }
                                // --- FIX FOR 1/0 BOOLEAN FIELDS (isPayment/isReversal fields) START ---
                                else if (fieldName.startsWith("isPayment") || fieldName.startsWith("isReversal") || fieldName.startsWith("isAlias")) {

                                    Field field = findField(clazz, fieldName);
                                    field.setAccessible(true);
                                    Object value = field.get(item);

                                    if (value instanceof Number) {

                                        cellValue = ((Number) value).intValue() == 1 ? "Yes" : "No";
                                    } else {
                                        cellValue = "No";
                                    }
                                }
                                // --- FIX FOR 1/0 BOOLEAN FIELDS END ---

                                else {
                                    Field field = findField(clazz, fieldName);
                                    field.setAccessible(true);
                                    Object value = field.get(item);

                                    if (value != null) {
                                        cellValue = value.toString();
                                    } else {
                                        cellValue = "NA";
                                    }

                                    if (isAmountColumn) {
                                        try {
                                            String sanitizedValue = cellValue.replaceAll(",", "");

                                            double numericValue = Double.parseDouble(sanitizedValue);

                                            numericValue = numericValue / 100.0;

                                            org.apache.poi.ss.usermodel.Cell cell = row.createCell(colNumData++);
                                            cell.setCellValue(numericValue);
                                            cell.setCellStyle(decimalStyle);

                                            continue;

                                        } catch (NumberFormatException nfe) {
                                            Logger.warn("Failed to parse amount for field " + fieldName + ": " + cellValue);
                                            cellValue = "N/A";
                                        }
                                    }

                                    if (fieldName.equals("tranDateTime") && cellValue.length() == 14) {
                                        try {
                                            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyyMMddHHmmss");
                                            SimpleDateFormat outputFormat = new SimpleDateFormat("MMM dd, yyyy HH:mm:ss");

                                            java.util.Date date = inputFormat.parse(cellValue);
                                            cellValue = outputFormat.format(date);

                                        } catch (java.text.ParseException e) {
                                            Logger.warn("Could not parse tranDateTime: " + cellValue);
                                        }
                                    }

                                }

                                row.createCell(colNumData++).setCellValue(cellValue);



                            } catch (NoSuchFieldException e) {

                                row.createCell(colNumData++).setCellValue("N/A");
                            } catch (Exception e) {

                                row.createCell(colNumData++).setCellValue("ERROR");
                                Logger.error("Error accessing field " + fieldName + ": " + e.getLocalizedMessage());
                            }
                        }
                    }


                    for (int i = 0; i < EXCEL_COLUMNS_ORDER.size(); i++) {
                        sheet.autoSizeColumn(i);
                    }

                    workbook.write(excelStream);
                    workbook.close();
                    return new ByteArrayInputStream(excelStream.toByteArray());

                } catch (Exception e) {
                    Logger.error("Error during Dynamic Excel Generation for ComplianceLog: " + e.getLocalizedMessage());
                    e.printStackTrace();
                    return new ByteArrayInputStream(new byte[0]);
                }
            };

            this.mzGrid.downloadAllAsExcel(this.mzGrid.getExcelFileName(), excelGenerator::get);
        } catch (Exception e) {
            Logger.error("Download All button click error (ComplianceLog): " + e.getLocalizedMessage());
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
    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}