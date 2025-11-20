package com.gmail.moeez.spring.ui.views.TransactionLogging;


import com.gmail.moeez.spring.Backend.Models.ComplianceLog;
import com.gmail.moeez.spring.Backend.Models.Currency;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.*;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Biller.BillerConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog.TransactionLogImplementation;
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
import java.text.SimpleDateFormat;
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




@Route(value="transactionlog", layout = MainLayout.class)
public class TransactionLogListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(TransactionLogListView.class);
    private Notification notification = new Notification();
    private TransactionLoggingSearchForm transactionLoggingSearchForm;

    @Autowired
    private TransactionLogImplementation transactionLogImplementation;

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
    private PaginatedGrid<TransactionLog> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_LOG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }

        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    public TransactionLogListView(TransactionLogImplementation transactionLogImplementation, SwitchRespCodesImplementation switchRespCodesImplementation, TransactionCodeImplementation transactionCodeImplementation
                                ,ChannelUIImplementation channelUIImplementation,BillerConfigImplementation billerConfigImplementation) {
        this.transactionLogImplementation = transactionLogImplementation;
        this.switchRespCodesImplementation = switchRespCodesImplementation;
        this.transactionCodeImplementation = transactionCodeImplementation;
        this.channelUIImplementation = channelUIImplementation;
        this.billerConfigImplementation = billerConfigImplementation;
    }


    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Transaction Log Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("main.TransactionLog"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();

            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");
        }catch(Exception e){
            Logger.error("Error in attaching view: \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.transactionLoggingSearchForm.setMzGrid(this.mzGrid);

        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);
        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("TransactionLog.Details"));
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        } );

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

    private void showDetails(TransactionLog transactionLog) {
        detailsDrawer.setContent(new TransactionLogSliderDetails(transactionLog));
        /// Added by Hiba 17 Nov for logs
        log(transactionLog);
        ///
        detailsDrawer.show();
        secLog(UserAction.VIEW, transactionLog);
    }

    ////// Added by Hiba 17 Nov for logs
    public void log( TransactionLog entity){

        Logger.info("The TransactionLog Grid selected , Mobile Number: "+entity.getMobileNumber()+ "\n");
    }
    /////

    private Component createSearchForm() {
        this.transactionLoggingSearchForm = new TransactionLoggingSearchForm(this.transactionLogImplementation, this.switchRespCodesImplementation
                                                ,this.transactionCodeImplementation
                                                ,this.illicoReqTransactionCodeImplementation
                                                ,this.channelUIImplementation,this.billerConfigImplementation);
        FlexBoxLayout content = new FlexBoxLayout(this.transactionLoggingSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }


//    private Component createMZGrid(){
//        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
//        this.mzGrid.getMZGridWithHeader().setVisible(false);
//        this.mzGrid.getGrid().setRowsDraggable(false);
//
//        String originalFileName = getTranslation("TransactionLog");
//
//        if (originalFileName == null || originalFileName.trim().isEmpty()) {
//            this.mzGrid.setExcelFileName("TransactionLog");
//        } else {
//            this.mzGrid.setExcelFileName(originalFileName);
//        }
//
//        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
//            this.mzGrid.getDownloadExcelFileButton().setEnabled(false);
//            Logger.info("Making Excel File for CURRENT PAGE Download \n");
//            this.makeExcelFile();
//        });
//
//        // --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 04/11/2025----START ---
//        Button downloadAllButton = new Button(getTranslation("main.DownloadAll"), VaadinIcon.DOWNLOAD.create());
//        downloadAllButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
//        downloadAllButton.addClassName("custom-download-button");
//
//        downloadAllButton.addClickListener(event -> {
//            this.handleBulkDownloadClick(); // Logic moved to a separate method
//        });
//        // --- BULK EXPORT/DOWNLOAD END ---
//
//        Component header = this.mzGrid.getTableHeader();
//
//        if (header instanceof FlexBoxLayout) {
//            ((FlexBoxLayout) header).add(downloadAllButton);
//        }
//        return this.mzGrid;
//    }



    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.setExcelFileName("Transactionlog");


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
            if(UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_LOG_VIEW)) {
                showDetails(e.getItem());
            }
        });

        Header rrnHeader = new Header();
        rrnHeader.addClassName("form-header");
        rrnHeader.setText(getTranslation("TransactionLog.rrn"));
        Grid.Column rrn = this.grid.addColumn(TransactionLog:: getRrn)
                .setAutoWidth(true)
                .setFrozen(true)
                .setHeader(rrnHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        rrn.setWidth("100px");
        rrn.setKey("rrn");
        rrn.setSortProperty("rrn").setSortable(true).setResizable(true);

//        Header channelHeader = new Header();
//        channelHeader.addClassName("form-header");
//        channelHeader.setText(getTranslation("WalletGeneralLedger.channel"));
////        Grid.Column channel = this.grid.addColumn(new ComponentRenderer<>(this::createChannel))
//        Grid.Column channel = this.grid.addColumn(transactionLog -> transactionLog.getChannel() != null ? transactionLog.getChannel().getChannelName() : "NA")
//                .setAutoWidth(true)
//                .setHeader(channelHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        channel.setWidth("100px");
//        channel.setKey("channel");
//        channel.setSortProperty("channel").setSortable(true).setResizable(true);


        Header origDataElementHeader = new Header();
        origDataElementHeader.addClassName("form-header");
        origDataElementHeader.setText(getTranslation("TransactionLog.origDataElement"));
        Grid.Column origDataElement = grid.addColumn(transactionLog -> transactionLog.getOrigDataElement() != null ? transactionLog.getOrigDataElement() : "NA")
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
        mobileNumberHeader.setText(getTranslation("TransactionLog.mobileNumber"));
        Grid.Column mobileNumber = grid.addColumn(TransactionLog::getMobileNumber)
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

//        Header serviceNameHeader = new Header();
//        serviceNameHeader.addClassName("form-header");
//        serviceNameHeader.setText(getTranslation("TransactionLog.serviceName"));
//        Grid.Column serviceName = grid.addColumn(TransactionLog::getServiceName)
//                .setAutoWidth(true)
//                .setHeader(serviceNameHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        serviceName.setKey("serviceName").setResizable(true);
//        serviceName.setSortProperty("serviceName");

        Header apiNameHeader = new Header();
        apiNameHeader.addClassName("form-header");
        apiNameHeader.setText(getTranslation("TransactionLog.apiName"));
        Grid.Column apiName = grid.addColumn(TransactionLog::getApiName)
                .setAutoWidth(true)
                .setHeader(apiNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        apiName.setKey("apiName").setResizable(true);
        apiName.setSortProperty("apiName");



        Header billerHeader = new Header();
        billerHeader.addClassName("form-header");
        billerHeader.setText(getTranslation("TransactionLog.biller"));
        Grid.Column biller = grid.addColumn(transactionLog -> transactionLog.getBillerName() != null ? transactionLog.getBillerName() : "NA")
                .setAutoWidth(true)
                .setHeader(billerHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        biller.setKey("billerName").setResizable(true);
        biller.setSortProperty("billerName");


        Header CurrencyHeader = new Header();
        CurrencyHeader.addClassName("form-header");
        CurrencyHeader.setText(getTranslation("TransactionLog.TranCurrency"));
        Grid.Column Currency = grid.addColumn(transactionlog -> transactionlog.getTranCurrency() != null ? checkIfUSDOrCDF(transactionlog.getTranCurrency()) : "NA")
                .setAutoWidth(true)
                .setHeader(CurrencyHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        Currency.setKey("tranCurrency");
        Currency.setSortProperty("tranCurrency").setSortable(true).setResizable(true);

        Header amountHeader = new Header();
        amountHeader.addClassName("form-header");
        amountHeader.setText(getTranslation("TransactionLog.amountTran"));
        Grid.Column amount = grid.addColumn(transactionLog -> transactionLog.getAmountTran() != null ? UIUtils.formatAmount(transactionLog.getAmountTran()) : "NA")
                .setAutoWidth(true)
                .setHeader(amountHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        amount.setKey("amountTran").setResizable(true);
        amount.setSortProperty("amountTran");

        Header srcAmountChargeHeader = new Header();
        srcAmountChargeHeader.addClassName("form-header");
        srcAmountChargeHeader.setText(getTranslation("TransactionLog.srcAmountCharge"));
        Grid.Column srcAmountCharge = grid.addColumn(transactionLog -> transactionLog.getSrcAmountCharge() != null ? UIUtils.formatAmount(transactionLog.getSrcAmountCharge()) : "NA")
                .setAutoWidth(true)
                .setHeader(srcAmountChargeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcAmountCharge.setKey("srcAmountCharge").setResizable(true);
        srcAmountCharge.setSortProperty("srcAmountCharge");

        Header destAmountChargeHeader = new Header();
        destAmountChargeHeader.addClassName("form-header");
        destAmountChargeHeader.setText(getTranslation("TransactionLog.destAmountCharge"));
        Grid.Column destAmountCharge = grid.addColumn(transactionLog -> transactionLog.getDestAmountCharge() != null ? UIUtils.formatAmount(transactionLog.getDestAmountCharge()) : "NA")
                .setAutoWidth(true)
                .setHeader(destAmountChargeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destAmountCharge.setKey("destAmountCharge").setResizable(true);
        destAmountCharge.setSortProperty("destAmountCharge");

//        Header taxAmountHeader = new Header();
//        taxAmountHeader.addClassName("form-header");
//        taxAmountHeader.setText(getTranslation("TransactionLog.taxAmount"));
//        Grid.Column taxAmount = grid.addColumn(transactionLog -> transactionLog.getTaxAmount() != null ? UIUtils.formatAmount(transactionLog.getTaxAmount()) : "NA")
//                .setAutoWidth(true)
//                .setHeader(taxAmountHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        taxAmount.setKey("taxAmount").setResizable(true);
//        taxAmount.setSortProperty("taxAmount");



        Header tranDateTimeHeader = new Header();
        tranDateTimeHeader.addClassName("form-header");
        tranDateTimeHeader.setText(getTranslation("TransactionLog.tranDateTime"));
//        Grid.Column transmissionDateTime = grid.addColumn(new LocalDateTimeRenderer<>(
//                transactionLog ->   UIUtils.getLocalDateTimeFromPlainDateFormat(transactionLog.getTranDateTime()),
////                walletGeneralLedger ->  UIUtils.getLocalDateTimeFromPlainDateFormat(walletGeneralLedger.getTransmissionDateTime().toString()),
//                DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss").withLocale(new Locale("en"))))
        Grid.Column transmissionDateTime = grid.addColumn(transactionLog -> transactionLog.getTranDateTime() != null ?
                UIUtils.getLocalDateTimeString(transactionLog.getTranDateTime()) : "NA")
                .setAutoWidth(true)
                .setHeader(tranDateTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END)
        ;
        transmissionDateTime.setKey("tranDateTime");
        transmissionDateTime.setSortProperty("tranDateTime");
        transmissionDateTime.setSortable(true).setResizable(true);

        Header respCodeHeader = new Header();
        respCodeHeader.addClassName("form-header");
        respCodeHeader.setText(getTranslation("TransactionLog.respCode"));
        Grid.Column respCode = grid.addColumn(transactionLog -> transactionLog.getRespCode() != null ? transactionLog.getRespCode() : "NA" )
                .setAutoWidth(true)
                .setHeader(respCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        respCode.setKey("respCode").setResizable(true);

        Header stanHeader = new Header();
        stanHeader.addClassName("form-header");
        stanHeader.setText(getTranslation("TransactionLog.stan"));
        Grid.Column transaction = grid.addColumn(TransactionLog::getStan)
                .setAutoWidth(true)
                .setHeader(stanHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        transaction.setKey("stan");
        transaction.setSortProperty("stan");
        transaction.setSortable(true).setResizable(true);

//        Header cnicHeader = new Header();
//        cnicHeader.addClassName("form-header");
//        cnicHeader.setText(getTranslation("TransactionLog.cnic"));
//        Grid.Column cnic = grid.addColumn(TransactionLog::getCnic)
//                .setAutoWidth(true)
//                .setHeader(cnicHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        cnic.setKey("cnic");
//        cnic.setSortProperty("cnic");

        Header destMobileNumberHeader = new Header();
        destMobileNumberHeader.addClassName("form-header");
        destMobileNumberHeader.setText(getTranslation("TransactionLog.destMobileNumber"));
        Grid.Column destMobileNumber = grid.addColumn(transactionLog -> transactionLog.getDestMobileNumber() != null ? transactionLog.getDestMobileNumber() : "NA")
                .setAutoWidth(true)
                .setHeader(destMobileNumberHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destMobileNumber.setKey("destMobileNumber");
        destMobileNumber.setSortProperty("destMobileNumber");
        destMobileNumber.setSortable(true).setResizable(true);

        Header consumerNumberHeader = new Header();
        consumerNumberHeader.addClassName("form-header");
        consumerNumberHeader.setText(getTranslation("TransactionLog.consumerNumber"));
        Grid.Column consumerNumber = grid.addColumn(transactionLog -> transactionLog.getConsumerNum() != null ? transactionLog.getConsumerNum() : "NA")
                .setAutoWidth(true)
                .setHeader(consumerNumberHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        consumerNumber.setKey("consumerNum");
        consumerNumber.setSortProperty("consumerNum");
        consumerNumber.setSortable(true).setResizable(true);

        Header externalTransactionIDHeader = new Header();
        externalTransactionIDHeader.addClassName("form-header");
        externalTransactionIDHeader.setText(getTranslation("TransactionLog.externalId"));
        Grid.Column externalTransactionID = grid.addColumn(transactionLog -> transactionLog.getBillerTxnId() != null ? transactionLog.getBillerTxnId() : "NA")
                .setAutoWidth(true)
                .setHeader(externalTransactionIDHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        externalTransactionID.setKey("billerTxnId");
        externalTransactionID.setSortProperty("billerTxnId");
        externalTransactionID.setSortable(true).setResizable(true);

        Header externalBillerRespCodeHeader = new Header();
        externalBillerRespCodeHeader.addClassName("form-header");
        externalBillerRespCodeHeader.setText(getTranslation("TransactionLog.externalRespCode"));
        Grid.Column externalBillerRespCode = grid.addColumn(transactionLog -> transactionLog.getBillerRespCode() != null ? transactionLog.getBillerRespCode() : "NA")
                .setAutoWidth(true)
                .setHeader(externalBillerRespCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        externalBillerRespCode.setKey("billerRespCode");
        externalBillerRespCode.setSortProperty("billerRespCode");
        externalBillerRespCode.setSortable(true).setResizable(true);

        Header externalRespCodeDescHeader = new Header();
        externalRespCodeDescHeader.addClassName("form-header");
        externalRespCodeDescHeader.setText(getTranslation("TransactionLog.externalRespCodeDesc"));
        Grid.Column externalRespCodeDesc = grid.addColumn(transactionLog -> transactionLog.getBillerRespCodeDesc() != null ? transactionLog.getBillerRespCodeDesc() : "NA")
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
        Grid.Column GPSLatitude = this.grid.addColumn(transactionLog -> transactionLog.getWebServiceSecurityParameters() != null ? transactionLog.getWebServiceSecurityParameters().getGPSLatitude() : "NA")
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
        Grid.Column GPSLongtitude = this.grid.addColumn(transactionLog -> transactionLog.getWebServiceSecurityParameters() != null ? transactionLog.getWebServiceSecurityParameters().getGPSLongtitude() : "NA")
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
        srcAmtHeader.setText(getTranslation("TransactionLog.srcAmt"));
        Grid.Column srcAmt = grid.addColumn(transactionLog -> transactionLog.getSrcAmt() != null ? UIUtils.formatAmount(transactionLog.getSrcAmt()) : "NA")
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
        Grid.Column srcCurrency = grid.addColumn(transactionLog -> transactionLog.getSrcCurrency() != null ? transactionLog.getSrcCurrency() : "NA")
                .setAutoWidth(true)
                .setHeader(srcCurrencyHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcCurrencyHeader.setText(getTranslation("TransactionLog.srcCurrency"));
        srcCurrency.setKey("srcCurrency");
        srcCurrency.setSortProperty("srcCurrency");
        srcCurrency.setSortable(true).setResizable(true);

// RAAST_REQUEST_ID
        Header raastRequestIdHeader = new Header();
        raastRequestIdHeader.addClassName("form-header");
        Grid.Column raastRequestId = grid.addColumn(transactionLog -> transactionLog.getRaastRequestId() != null ? transactionLog.getRaastRequestId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastRequestIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastRequestIdHeader.setText(getTranslation("TransactionLog.raastRequestId"));
        raastRequestId.setKey("raastRequestId");
        raastRequestId.setSortProperty("raastRequestId");
        raastRequestId.setSortable(true).setResizable(true);

// RAAST_RECORD_ID
        Header raastRecordIdHeader = new Header();
        raastRecordIdHeader.addClassName("form-header");
        Grid.Column raastRecordId = grid.addColumn(transactionLog -> transactionLog.getRaastRecordId() != null ? transactionLog.getRaastRecordId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastRecordIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastRecordIdHeader.setText(getTranslation("TransactionLog.raastRecordId"));
        raastRecordId.setKey("raastRecordId");
        raastRecordId.setSortProperty("raastRecordId");
        raastRecordId.setSortable(true).setResizable(true);

// RAAST_MSG_ID
        Header raastMsgIdHeader = new Header();
        raastMsgIdHeader.addClassName("form-header");
        Grid.Column raastMsgId = grid.addColumn(transactionLog -> transactionLog.getRaastMsgId() != null ? transactionLog.getRaastMsgId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastMsgIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastMsgIdHeader.setText(getTranslation("TransactionLog.raastMsgId"));
        raastMsgId.setKey("raastMsgId");
        raastMsgId.setSortProperty("raastMsgId");
        raastMsgId.setSortable(true).setResizable(true);

// RAAST_ID
        Header raastIdHeader = new Header();
        raastIdHeader.addClassName("form-header");
        Grid.Column raastId = grid.addColumn(transactionLog -> transactionLog.getRaastId() != null ? transactionLog.getRaastId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastIdHeader.setText(getTranslation("TransactionLog.raastId"));
        raastId.setKey("raastId");
        raastId.setSortProperty("raastId");
        raastId.setSortable(true).setResizable(true);

// IS_PAYMENT_POSTED
        Header isPaymentPostedHeader = new Header();
        isPaymentPostedHeader.addClassName("form-header");
        isPaymentPostedHeader.setText(getTranslation("TransactionLog.isPaymentPosted"));
        Grid.Column isPaymentPosted = grid.addColumn(transactionLog -> transactionLog.getIsPaymentPosted() != null && transactionLog.getIsPaymentPosted() == 1 ? "Yes" : "No")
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
        isPaymentStatusReceivedHeader.setText(getTranslation("TransactionLog.isPaymentStatusReceived"));
        Grid.Column isPaymentStatusReceived = grid.addColumn(transactionLog -> transactionLog.getIsPaymentStatusReceived() != null && transactionLog.getIsPaymentStatusReceived() == 1 ? "Yes" : "No")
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
        isPaymentAcceptedHeader.setText(getTranslation("TransactionLog.isPaymentAccepted"));
        Grid.Column isPaymentAccepted = grid.addColumn(transactionLog -> transactionLog.getIsPaymentAccepted() != null && transactionLog.getIsPaymentAccepted() == 1 ? "Yes" : "No")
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
        isPaymentReceivedHeader.setText(getTranslation("TransactionLog.isPaymentReceived"));
        Grid.Column isPaymentReceived = grid.addColumn(transactionLog -> transactionLog.getIsPaymentReceived() != null && transactionLog.getIsPaymentReceived() == 1 ? "Yes" : "No")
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
        isPaymentStatusSentHeader.setText(getTranslation("TransactionLog.isPaymentStatusSent"));
        Grid.Column isPaymentStatusSent = grid.addColumn(transactionLog -> transactionLog.getIsPaymentStatusSent() != null && transactionLog.getIsPaymentStatusSent() == 1 ? "Yes" : "No")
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
        paymentCreditDateTimeHeader.setText(getTranslation("TransactionLog.paymentCreditDateTime"));

        Grid.Column paymentCreditDateTime = grid.addColumn(new LocalDateTimeRenderer<>(

                        transactionLog -> transactionLog.getPaymentCreditDateTime() != null ?
                                transactionLog.getPaymentCreditDateTime().toInstant()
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
        Grid.Column srcAccountTitle = grid.addColumn(transactionLog -> transactionLog.getSrcAccountTitle() != null ? transactionLog.getSrcAccountTitle() : "NA")
                .setAutoWidth(true)
                .setHeader(srcAccountTitleHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcAccountTitleHeader.setText(getTranslation("TransactionLog.srcAccountTitle"));
        srcAccountTitle.setKey("srcAccountTitle");
        srcAccountTitle.setSortProperty("srcAccountTitle");
        srcAccountTitle.setSortable(true).setResizable(true);

// SRC_BANK_CODE
        Header srcBankCodeHeader = new Header();
        srcBankCodeHeader.addClassName("form-header");
        Grid.Column srcBankCode = grid.addColumn(transactionLog -> transactionLog.getSrcBankCode() != null ? transactionLog.getSrcBankCode() : "NA")
                .setAutoWidth(true)
                .setHeader(srcBankCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcBankCodeHeader.setText(getTranslation("TransactionLog.srcBankCode"));
        srcBankCode.setKey("srcBankCode");
        srcBankCode.setSortProperty("srcBankCode");
        srcBankCode.setSortable(true).setResizable(true);

// SERVICER
        Header servicerHeader = new Header();
        servicerHeader.addClassName("form-header");
        Grid.Column servicer = grid.addColumn(transactionLog -> transactionLog.getServicer() != null ? transactionLog.getServicer() : "NA")
                .setAutoWidth(true)
                .setHeader(servicerHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        servicerHeader.setText(getTranslation("TransactionLog.servicer"));
        servicer.setKey("servicer");
        servicer.setSortProperty("servicer");
        servicer.setSortable(true).setResizable(true);

// ALIAS_STATUS
        Header aliasStatusHeader = new Header();
        aliasStatusHeader.addClassName("form-header");
        Grid.Column aliasStatus = grid.addColumn(transactionLog -> transactionLog.getAliasStatus() != null ? transactionLog.getAliasStatus() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasStatusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasStatusHeader.setText(getTranslation("TransactionLog.aliasStatus"));
        aliasStatus.setKey("aliasStatus");
        aliasStatus.setSortProperty("aliasStatus");
        aliasStatus.setSortable(true).setResizable(true);

// ALIAS_EXPIRY
        Header aliasExpiryHeader = new Header();
        aliasExpiryHeader.addClassName("form-header");
        Grid.Column aliasExpiry = grid.addColumn(transactionLog -> transactionLog.getAliasExpiry() != null ? transactionLog.getAliasExpiry() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasExpiryHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasExpiryHeader.setText(getTranslation("TransactionLog.aliasExpiry"));
        aliasExpiry.setKey("aliasExpiry");
        aliasExpiry.setSortProperty("aliasExpiry");
        aliasExpiry.setSortable(true).setResizable(true);

// ALIAS_START_DATE
        Header aliasStartDateHeader = new Header();
        aliasStartDateHeader.addClassName("form-header");
        Grid.Column aliasStartDate = grid.addColumn(transactionLog -> transactionLog.getAliasStartDate() != null ? transactionLog.getAliasStartDate() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasStartDateHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasStartDateHeader.setText(getTranslation("TransactionLog.aliasStartDate"));
        aliasStartDate.setKey("aliasStartDate");
        aliasStartDate.setSortProperty("aliasStartDate");
        aliasStartDate.setSortable(true).setResizable(true);

// ALIAS_VALUE
        Header aliasValueHeader = new Header();
        aliasValueHeader.addClassName("form-header");
        Grid.Column aliasValue = grid.addColumn(transactionLog -> transactionLog.getAliasValue() != null ? transactionLog.getAliasValue() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasValueHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasValueHeader.setText(getTranslation("TransactionLog.aliasValue"));
        aliasValue.setKey("aliasValue");
        aliasValue.setSortProperty("aliasValue");
        aliasValue.setSortable(true).setResizable(true);

// ALIAS_TYPE
        Header aliasTypeHeader = new Header();
        aliasTypeHeader.addClassName("form-header");
        Grid.Column aliasType = grid.addColumn(transactionLog -> transactionLog.getAliasType() != null ? transactionLog.getAliasType() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasTypeHeader.setText(getTranslation("TransactionLog.aliasType"));
        aliasType.setKey("aliasType");
        aliasType.setSortProperty("aliasType");
        aliasType.setSortable(true).setResizable(true);

// USER_DOC_VALUE
        Header userDocValueHeader = new Header();
        userDocValueHeader.addClassName("form-header");
        Grid.Column userDocValue = grid.addColumn(transactionLog -> transactionLog.getUserDocValue() != null ? transactionLog.getUserDocValue() : "NA")
                .setAutoWidth(true)
                .setHeader(userDocValueHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        userDocValueHeader.setText(getTranslation("TransactionLog.userDocValue"));
        userDocValue.setKey("userDocValue");
        userDocValue.setSortProperty("userDocValue");
        userDocValue.setSortable(true).setResizable(true);

// USER_DOC_TYPE
        Header userDocTypeHeader = new Header();
        userDocTypeHeader.addClassName("form-header");
        Grid.Column userDocType = grid.addColumn(transactionLog -> transactionLog.getUserDocType() != null ? transactionLog.getUserDocType() : "NA")
                .setAutoWidth(true)
                .setHeader(userDocTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        userDocTypeHeader.setText(getTranslation("TransactionLog.userDocType"));
        userDocType.setKey("userDocType");
        userDocType.setSortProperty("userDocType");
        userDocType.setSortable(true).setResizable(true);

// ERROR_DESC
        Header errorDescHeader = new Header();
        errorDescHeader.addClassName("form-header");
        Grid.Column errorDesc = grid.addColumn(transactionLog -> transactionLog.getErrorDesc() != null ? transactionLog.getErrorDesc() : "NA")
                .setAutoWidth(true)
                .setHeader(errorDescHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        errorDescHeader.setText(getTranslation("TransactionLog.errorDesc"));
        errorDesc.setKey("errorDesc");
        errorDesc.setSortProperty("errorDesc");
        errorDesc.setSortable(true).setResizable(true);

// ERROR_CODE
        Header errorCodeHeader = new Header();
        errorCodeHeader.addClassName("form-header");
        Grid.Column errorCode = grid.addColumn(transactionLog -> transactionLog.getErrorCode() != null ? transactionLog.getErrorCode() : "NA")
                .setAutoWidth(true)
                .setHeader(errorCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        errorCodeHeader.setText(getTranslation("TransactionLog.errorCode"));
        errorCode.setKey("errorCode");
        errorCode.setSortProperty("errorCode");
        errorCode.setSortable(true).setResizable(true);

// ALIAS_RECORD_ID
        Header aliasRecordIdHeader = new Header();
        aliasRecordIdHeader.addClassName("form-header");
        Grid.Column aliasRecordId = grid.addColumn(transactionLog -> transactionLog.getAliasRecordId() != null ? transactionLog.getAliasRecordId() : "NA")
                .setAutoWidth(true)
                .setHeader(aliasRecordIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        aliasRecordIdHeader.setText(getTranslation("TransactionLog.aliasRecordId"));
        aliasRecordId.setKey("aliasRecordId");
        aliasRecordId.setSortProperty("aliasRecordId");
        aliasRecordId.setSortable(true).setResizable(true);

// ACCOUNT_RECORD_ID
        Header accountRecordIdHeader = new Header();
        accountRecordIdHeader.addClassName("form-header");
        Grid.Column accountRecordId = grid.addColumn(transactionLog -> transactionLog.getAccountRecordId() != null ? transactionLog.getAccountRecordId() : "NA")
                .setAutoWidth(true)
                .setHeader(accountRecordIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        accountRecordIdHeader.setText(getTranslation("TransactionLog.accountRecordId"));
        accountRecordId.setKey("accountRecordId");
        accountRecordId.setSortProperty("accountRecordId");
        accountRecordId.setSortable(true).setResizable(true);

// SETTLEMENT_DELAY_WALLET
        Header settlementDelayWalletHeader = new Header();
        settlementDelayWalletHeader.addClassName("form-header");
        Grid.Column settlementDelayWallet = grid.addColumn(transactionLog -> transactionLog.getSettlementDelayWallet() != null ? transactionLog.getSettlementDelayWallet() : "NA")
                .setAutoWidth(true)
                .setHeader(settlementDelayWalletHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        settlementDelayWalletHeader.setText(getTranslation("TransactionLog.settlementDelayWallet"));
        settlementDelayWallet.setKey("settlementDelayWallet");
        settlementDelayWallet.setSortProperty("settlementDelayWallet");
        settlementDelayWallet.setSortable(true).setResizable(true);

// SRC_CHARGE_TYPE
        Header srcChargeTypeHeader = new Header();
        srcChargeTypeHeader.addClassName("form-header");
        Grid.Column srcChargeType = grid.addColumn(transactionLog -> transactionLog.getSrcChargeType() != null ? transactionLog.getSrcChargeType() : "NA")
                .setAutoWidth(true)
                .setHeader(srcChargeTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        srcChargeTypeHeader.setText(getTranslation("TransactionLog.srcChargeType"));
        srcChargeType.setKey("srcChargeType");
        srcChargeType.setSortProperty("srcChargeType");
        srcChargeType.setSortable(true).setResizable(true);

// SETTLEMENT_DELAY_BANK
        Header settlementDelayBankHeader = new Header();
        settlementDelayBankHeader.addClassName("form-header");
        Grid.Column settlementDelayBank = grid.addColumn(transactionLog -> transactionLog.getSettlementDelayBank() != null ? transactionLog.getSettlementDelayBank() : "NA")
                .setAutoWidth(true)
                .setHeader(settlementDelayBankHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        settlementDelayBankHeader.setText(getTranslation("TransactionLog.settlementDelayBank"));
        settlementDelayBank.setKey("settlementDelayBank");
        settlementDelayBank.setSortProperty("settlementDelayBank");
        settlementDelayBank.setSortable(true).setResizable(true);

// MERCHANT_PREFIX
        Header merchantPrefixHeader = new Header();
        merchantPrefixHeader.addClassName("form-header");
        Grid.Column merchantPrefix = grid.addColumn(transactionLog -> transactionLog.getMerchantPrefix() != null ? transactionLog.getMerchantPrefix() : "NA")
                .setAutoWidth(true)
                .setHeader(merchantPrefixHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        merchantPrefixHeader.setText(getTranslation("TransactionLog.merchantPrefix"));
        merchantPrefix.setKey("merchantPrefix");
        merchantPrefix.setSortProperty("merchantPrefix");
        merchantPrefix.setSortable(true).setResizable(true);

// IS_REGISTERED
        Header isRegisteredHeader = new Header();
        isRegisteredHeader.addClassName("form-header");
        Grid.Column isRegistered = grid.addColumn(transactionLog -> transactionLog.getIsRegistered() != null ? transactionLog.getIsRegistered() : "NA")
                .setAutoWidth(true)
                .setHeader(isRegisteredHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        isRegisteredHeader.setText(getTranslation("TransactionLog.isRegistered"));
        isRegistered.setKey("isRegistered");
        isRegistered.setSortProperty("isRegistered");
        isRegistered.setSortable(true).setResizable(true);

// DEST_CHARGE_WLLT
        Header destChargeWlltHeader = new Header();
        destChargeWlltHeader.addClassName("form-header");
        Grid.Column destChargeWllt = grid.addColumn(transactionLog -> transactionLog.getDestChargeWllt() != null ? transactionLog.getDestChargeWllt() : "NA")
                .setAutoWidth(true)
                .setHeader(destChargeWlltHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destChargeWlltHeader.setText(getTranslation("TransactionLog.destChargeWllt"));
        destChargeWllt.setKey("destChargeWllt");
        destChargeWllt.setSortProperty("destChargeWllt");
        destChargeWllt.setSortable(true).setResizable(true);

// DEST_CHARGE_TYPE_WLLT
        Header destChargeTypeWlltHeader = new Header();
        destChargeTypeWlltHeader.addClassName("form-header");
        Grid.Column destChargeTypeWllt = grid.addColumn(transactionLog -> transactionLog.getDestChargeTypeWllt() != null ? transactionLog.getDestChargeTypeWllt() : "NA")
                .setAutoWidth(true)
                .setHeader(destChargeTypeWlltHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destChargeTypeWlltHeader.setText(getTranslation("TransactionLog.destChargeTypeWllt"));
        destChargeTypeWllt.setKey("destChargeTypeWllt");
        destChargeTypeWllt.setSortProperty("destChargeTypeWllt");
        destChargeTypeWllt.setSortable(true).setResizable(true);

// DEST_CHARGE_BANK
        Header destChargeBankHeader = new Header();
        destChargeBankHeader.addClassName("form-header");
        Grid.Column destChargeBank = grid.addColumn(transactionLog -> transactionLog.getDestChargeBank() != null ? transactionLog.getDestChargeBank() : "NA")
                .setAutoWidth(true)
                .setHeader(destChargeBankHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destChargeBankHeader.setText(getTranslation("TransactionLog.destChargeBank"));
        destChargeBank.setKey("destChargeBank");
        destChargeBank.setSortProperty("destChargeBank");
        destChargeBank.setSortable(true).setResizable(true);

// DEST_CHARGE_TYPE_BANK
        Header destChargeTypeBankHeader = new Header();
        destChargeTypeBankHeader.addClassName("form-header");
        Grid.Column destChargeTypeBank = grid.addColumn(transactionLog -> transactionLog.getDestChargeTypeBank() != null ? transactionLog.getDestChargeTypeBank() : "NA")
                .setAutoWidth(true)
                .setHeader(destChargeTypeBankHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        destChargeTypeBankHeader.setText(getTranslation("TransactionLog.destChargeTypeBank"));
        destChargeTypeBank.setKey("destChargeTypeBank");
        destChargeTypeBank.setSortProperty("destChargeTypeBank");
        destChargeTypeBank.setSortable(true).setResizable(true);

// CLOSURE_REASON
        Header closureReasonHeader = new Header();
        closureReasonHeader.addClassName("form-header");
        Grid.Column closureReason = grid.addColumn(transactionLog -> transactionLog.getClosureReason() != null ? transactionLog.getClosureReason() : "NA")
                .setAutoWidth(true)
                .setHeader(closureReasonHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        closureReasonHeader.setText(getTranslation("TransactionLog.closureReason"));
        closureReason.setKey("closureReason");
        closureReason.setSortProperty("closureReason");
        closureReason.setSortable(true).setResizable(true);

// CLOSING_AUTHORIZER
        Header closingAuthorizerHeader = new Header();
        closingAuthorizerHeader.addClassName("form-header");
        Grid.Column closingAuthorizer = grid.addColumn(transactionLog -> transactionLog.getClosingAuthorizer() != null ? transactionLog.getClosingAuthorizer() : "NA")
                .setAutoWidth(true)
                .setHeader(closingAuthorizerHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        closingAuthorizerHeader.setText(getTranslation("TransactionLog.closingAuthorizer"));
        closingAuthorizer.setKey("closingAuthorizer");
        closingAuthorizer.setSortProperty("closingAuthorizer");
        closingAuthorizer.setSortable(true).setResizable(true);

// CLOSURE_DATETIME
        Header closureDatetimeHeader = new Header();
        closureDatetimeHeader.addClassName("form-header");
        Grid.Column closureDatetime = grid.addColumn(transactionLog -> transactionLog.getClosureDatetime() != null ? transactionLog.getClosureDatetime() : "NA")
                .setAutoWidth(true)
                .setHeader(closureDatetimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        closureDatetimeHeader.setText(getTranslation("TransactionLog.closureDatetime"));
        closureDatetime.setKey("closureDatetime");
        closureDatetime.setSortProperty("closureDatetime");
        closureDatetime.setSortable(true).setResizable(true);

// BUSINESS_NAME
        Header businessNameHeader = new Header();
        businessNameHeader.addClassName("form-header");
        Grid.Column businessName = grid.addColumn(transactionLog -> transactionLog.getBusinessName() != null ? transactionLog.getBusinessName() : "NA")
                .setAutoWidth(true)
                .setHeader(businessNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        businessNameHeader.setText(getTranslation("TransactionLog.businessName"));
        businessName.setKey("businessName");
        businessName.setSortProperty("businessName");
        businessName.setSortable(true).setResizable(true);

// BATCH_STATUS_FILTER
        Header batchStatusFilterHeader = new Header();
        batchStatusFilterHeader.addClassName("form-header");
        Grid.Column batchStatusFilter = grid.addColumn(transactionLog -> transactionLog.getBatchStatusFilter() != null ? transactionLog.getBatchStatusFilter() : "NA")
                .setAutoWidth(true)
                .setHeader(batchStatusFilterHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        batchStatusFilterHeader.setText(getTranslation("TransactionLog.batchStatusFilter"));
        batchStatusFilter.setKey("batchStatusFilter");
        batchStatusFilter.setSortProperty("batchStatusFilter");
        batchStatusFilter.setSortable(true).setResizable(true);

// BANK_ID
        Header bankIdHeader = new Header();
        bankIdHeader.addClassName("form-header");
        Grid.Column bankId = grid.addColumn(transactionLog -> transactionLog.getBankId() != null ? transactionLog.getBankId() : "NA")
                .setAutoWidth(true)
                .setHeader(bankIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        bankIdHeader.setText(getTranslation("TransactionLog.bankId"));
        bankId.setKey("bankId");
        bankId.setSortProperty("bankId");
        bankId.setSortable(true).setResizable(true);

// RAAST_TRACE_REF_NO
        Header raastTraceRefNoHeader = new Header();
        raastTraceRefNoHeader.addClassName("form-header");
        Grid.Column raastTraceRefNo = grid.addColumn(transactionLog -> transactionLog.getRaastTraceRefNo() != null ? transactionLog.getRaastTraceRefNo() : "NA")
                .setAutoWidth(true)
                .setHeader(raastTraceRefNoHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastTraceRefNoHeader.setText(getTranslation("TransactionLog.raastTraceRefNo"));
        raastTraceRefNo.setKey("raastTraceRefNo");
        raastTraceRefNo.setSortProperty("raastTraceRefNo");
        raastTraceRefNo.setSortable(true).setResizable(true);

// RAAST_END_TO_END_ID
        Header raastEndToEndIdHeader = new Header();
        raastEndToEndIdHeader.addClassName("form-header");
        Grid.Column raastEndToEndId = grid.addColumn(transactionLog -> transactionLog.getRaastEndToEndId() != null ? transactionLog.getRaastEndToEndId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastEndToEndIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastEndToEndIdHeader.setText(getTranslation("TransactionLog.raastEndToEndId"));
        raastEndToEndId.setKey("raastEndToEndId");
        raastEndToEndId.setSortProperty("raastEndToEndId");
        raastEndToEndId.setSortable(true).setResizable(true);

// RAAST_RECON_MSG_ID
        Header raastReconMsgIdHeader = new Header();
        raastReconMsgIdHeader.addClassName("form-header");
        Grid.Column raastReconMsgId = grid.addColumn(transactionLog -> transactionLog.getRaastReconMsgId() != null ? transactionLog.getRaastReconMsgId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconMsgIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconMsgIdHeader.setText(getTranslation("TransactionLog.raastReconMsgId"));
        raastReconMsgId.setKey("raastReconMsgId");
        raastReconMsgId.setSortProperty("raastReconMsgId");
        raastReconMsgId.setSortable(true).setResizable(true);

// RAAST_RECON_REPORT_ID
        Header raastReconReportIdHeader = new Header();
        raastReconReportIdHeader.addClassName("form-header");
        Grid.Column raastReconReportId = grid.addColumn(transactionLog -> transactionLog.getRaastReconReportId() != null ? transactionLog.getRaastReconReportId() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconReportIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconReportIdHeader.setText(getTranslation("TransactionLog.raastReconReportId"));
        raastReconReportId.setKey("raastReconReportId");
        raastReconReportId.setSortProperty("raastReconReportId");
        raastReconReportId.setSortable(true).setResizable(true);

// RAAST_RECON_DEBIT_AMOUNT
        Header raastReconDebitAmountHeader = new Header();
        raastReconDebitAmountHeader.addClassName("form-header");
        raastReconDebitAmountHeader.setText(getTranslation("TransactionLog.raastReconDebitAmount"));
        Grid.Column raastReconDebitAmount = grid.addColumn(transactionLog -> transactionLog.getRaastReconDebitAmount() != null ? UIUtils.formatAmount(transactionLog.getRaastReconDebitAmount()) : "NA")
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
        raastReconCreditAmountHeader.setText(getTranslation("TransactionLog.raastReconCreditAmount"));
        Grid.Column raastReconCreditAmount = grid.addColumn(transactionLog -> transactionLog.getRaastReconCreditAmount() != null ? UIUtils.formatAmount(transactionLog.getRaastReconCreditAmount()) : "NA")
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
        Grid.Column raastReconTotalNetEntries = grid.addColumn(transactionLog -> transactionLog.getRaastReconTotalNetEntries() != null ? transactionLog.getRaastReconTotalNetEntries() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconTotalNetEntriesHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconTotalNetEntriesHeader.setText(getTranslation("TransactionLog.raastReconTotalNetEntries"));
        raastReconTotalNetEntries.setKey("raastReconTotalNetEntries");
        raastReconTotalNetEntries.setSortProperty("raastReconTotalNetEntries");
        raastReconTotalNetEntries.setSortable(true).setResizable(true);

// RAAST_RECON_TOTAL_NET_AMOUNT
        Header raastReconTotalNetAmountHeader = new Header();
        raastReconTotalNetAmountHeader.addClassName("form-header");
        raastReconTotalNetAmountHeader.setText(getTranslation("TransactionLog.raastReconTotalNetAmount"));
        Grid.Column raastReconTotalNetAmount = grid.addColumn(transactionLog -> transactionLog.getRaastReconTotalNetAmount() != null ? UIUtils.formatAmount(transactionLog.getRaastReconTotalNetAmount()) : "NA")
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
        Grid.Column raastReconTotalNetIndicator = grid.addColumn(transactionLog -> transactionLog.getRaastReconTotalNetIndicator() != null ? transactionLog.getRaastReconTotalNetIndicator() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconTotalNetIndicatorHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconTotalNetIndicatorHeader.setText(getTranslation("TransactionLog.raastReconTotalNetIndicator"));
        raastReconTotalNetIndicator.setKey("raastReconTotalNetIndicator");
        raastReconTotalNetIndicator.setSortProperty("raastReconTotalNetIndicator");
        raastReconTotalNetIndicator.setSortable(true).setResizable(true);

// RAAST_RECON_TOTAL_CREDIT_NET_ENTRIES
        Header raastReconTotalCreditNetEntriesHeader = new Header();
        raastReconTotalCreditNetEntriesHeader.addClassName("form-header");
        Grid.Column raastReconTotalCreditNetEntries = grid.addColumn(transactionLog -> transactionLog.getRaastReconTotalCreditNetEntries() != null ? transactionLog.getRaastReconTotalCreditNetEntries() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconTotalCreditNetEntriesHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconTotalCreditNetEntriesHeader.setText(getTranslation("TransactionLog.raastReconTotalCreditNetEntries"));
        raastReconTotalCreditNetEntries.setKey("raastReconTotalCreditNetEntries");
        raastReconTotalCreditNetEntries.setSortProperty("raastReconTotalCreditNetEntries");
        raastReconTotalCreditNetEntries.setSortable(true).setResizable(true);

// RAAST_RECON_TOTAL_CREDIT_NET_AMOUNT
        Header raastReconTotalCreditNetAmountHeader = new Header();
        raastReconTotalCreditNetAmountHeader.addClassName("form-header");
        raastReconTotalCreditNetAmountHeader.setText(getTranslation("TransactionLog.raastReconTotalCreditNetAmount"));
        Grid.Column raastReconTotalCreditNetAmount = grid.addColumn(transactionLog -> transactionLog.getRaastReconTotalCreditNetAmount() != null ? UIUtils.formatAmount(transactionLog.getRaastReconTotalCreditNetAmount()) : "NA")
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
        Grid.Column raastReconTotalDebitNetEntries = grid.addColumn(transactionLog -> transactionLog.getRaastReconTotalDebitNetEntries() != null ? transactionLog.getRaastReconTotalDebitNetEntries() : "NA")
                .setAutoWidth(true)
                .setHeader(raastReconTotalDebitNetEntriesHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        raastReconTotalDebitNetEntriesHeader.setText(getTranslation("TransactionLog.raastReconTotalDebitNetEntries"));
        raastReconTotalDebitNetEntries.setKey("raastReconTotalDebitNetEntries");

        // ------------------- End of Added New Columns -------------------

        // --- Start of New Added Columns for Grid/List View  //Samreen Koondhar on 03/11/2025---

// IS_ALIAS_REGISTERED
        Header isAliasRegisteredHeader = new Header();
        isAliasRegisteredHeader.addClassName("form-header");
        isAliasRegisteredHeader.setText(getTranslation("TransactionLog.isAliasRegistered")); // Translation key change karein
        Grid.Column isAliasRegistered = grid.addColumn(transactionLog -> transactionLog.getIsAliasRegistered() != null ? transactionLog.getIsAliasRegistered() : "NA")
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
        isAliasDefaultHeader.setText(getTranslation("TransactionLog.isAliasDefault")); // Translation key change karein
        Grid.Column isAliasDefault = grid.addColumn(transactionLog -> transactionLog.getIsAliasDefault() != null ? transactionLog.getIsAliasDefault() : "NA")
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
        beneficiaryIdHeader.setText(getTranslation("TransactionLog.beneficiaryId"));
        Grid.Column beneficiaryId = grid.addColumn(transactionLog -> transactionLog.getBeneficiaryId() != null ? transactionLog.getBeneficiaryId() : "NA")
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
        beneBankCodeHeader.setText(getTranslation("TransactionLog.beneBankCode"));
        Grid.Column beneBankCode = grid.addColumn(transactionLog -> transactionLog.getBeneBankCode() != null ? transactionLog.getBeneBankCode() : "NA")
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
        beneAcctTitleHeader.setText(getTranslation("TransactionLog.beneAcctTitle"));
        Grid.Column beneAcctTitle = grid.addColumn(transactionLog -> transactionLog.getBeneAcctTitle() != null ? transactionLog.getBeneAcctTitle() : "NA")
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
        isBeneficiaryAliasHeader.setText(getTranslation("TransactionLog.isBeneficiaryAlias"));
        Grid.Column isBeneficiaryAlias = grid.addColumn(transactionLog -> transactionLog.getIsBeneficiaryAlias() != null ? transactionLog.getIsBeneficiaryAlias() : "NA")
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
        paymentPurposeHeader.setText(getTranslation("TransactionLog.paymentPurpose"));
        Grid.Column paymentPurpose = grid.addColumn(transactionLog -> transactionLog.getPaymentPurpose() != null ? transactionLog.getPaymentPurpose() : "NA")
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
        channelIdHeader.setText(getTranslation("TransactionLog.channelId"));
        Grid.Column channelId = grid.addColumn(transactionLog -> transactionLog.getChannelId() != null ? transactionLog.getChannelId() : "NA")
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
        isReversalInitiatedHeader.setText(getTranslation("TransactionLog.isReversalInitiated"));
        Grid.Column isReversalInitiated = grid.addColumn(transactionLog -> transactionLog.getIsReversalInitiated() != null ? transactionLog.getIsReversalInitiated() : "NA")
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
        isReversalSuccessHeader.setText(getTranslation("TransactionLog.isReversalSuccess"));
        Grid.Column isReversalSuccess = grid.addColumn(transactionLog -> transactionLog.getIsReversalSuccess() != null ? transactionLog.getIsReversalSuccess() : "NA")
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
        reversalReasonHeader.setText(getTranslation("TransactionLog.reversalReason"));
        Grid.Column reversalReason = grid.addColumn(transactionLog -> transactionLog.getReversalReason() != null ? transactionLog.getReversalReason() : "NA")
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
        isMerchantTxnHeader.setText(getTranslation("TransactionLog.isMerchantTxn"));
        Grid.Column isMerchantTxn = grid.addColumn(transactionLog -> transactionLog.getIsMerchantTxn() != null ? transactionLog.getIsMerchantTxn() : "NA")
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
        ruleIdHeader.setText(getTranslation("TransactionLog.ruleId"));
// RULE_ID NUMBER type hai, isliye isko END align kiya hai
        Grid.Column ruleId = grid.addColumn(transactionLog -> transactionLog.getRuleId() != null ? transactionLog.getRuleId().toString() : "NA")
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
        beneBankAcctNoHeader.setText(getTranslation("TransactionLog.beneBankAcctNo"));
        Grid.Column beneBankAcctNo = grid.addColumn(transactionLog -> transactionLog.getBeneBankAcctNo() != null ? transactionLog.getBeneBankAcctNo() : "NA")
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
        purposeOfTxnHeader.setText(getTranslation("TransactionLog.purposeOfTxn"));
        Grid.Column purposeOfTxn = grid.addColumn(transactionLog -> transactionLog.getPurposeOfTxn() != null ? transactionLog.getPurposeOfTxn() : "NA")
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
        mapIdHeader.setText(getTranslation("TransactionLog.mapId"));
        Grid.Column mapId = grid.addColumn(transactionLog -> transactionLog.getMapId() != null ? transactionLog.getMapId() : "NA")
                .setAutoWidth(true)
                .setHeader(mapIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        mapId.setKey("mapId");
        mapId.setSortProperty("mapId");
        mapId.setSortable(true).setResizable(true);


// ------------------- End of New Added Columns//Samreen -------------------
        return grid;
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(TransactionLogListView) \n");

            List<TransactionLog> transactionLogList = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {getTranslation("TransactionLog.rrn"),
                    getTranslation("TransactionLog.origDataElement"),
                    getTranslation("TransactionLog.mobileNumber"),
                    getTranslation("TransactionLog.transactionType"),
                    getTranslation("WalletGeneralLedger.channel"),
                    getTranslation("TransactionLog.biller"),
                   // getTranslation("TransactionLog.serviceName"),
                    getTranslation("TransactionLog.TranCurrency"),
                    getTranslation("TransactionLog.amountTran"),
                    getTranslation("TransactionLog.srcAmountCharge"),
                    getTranslation("TransactionLog.destAmountCharge"),
//                    getTranslation("TransactionLog.taxAmount"),
                    getTranslation("TransactionLog.tranDateTime"),
                    getTranslation("TransactionLog.respCode"),
                    getTranslation("TransactionLog.stan"),
                    getTranslation("TransactionLog.destMobileNumber"),
                    getTranslation("TransactionLog.consumerNumber"),
                    getTranslation("TransactionLog.externalId"),
                    getTranslation("TransactionLog.externalRespCode"),
                    getTranslation("TransactionLog.externalRespCodeDesc"),
                    getTranslation("WebServiceSecurityParameters.GPSLatitude"),
                    getTranslation("WebServiceSecurityParameters.GPSLongtitude"),

                    // --- New Columns Added by Samreen Koondhar on 7/10/2025  Start ---
                    getTranslation("TransactionLog.srcAmt"),
                    getTranslation("TransactionLog.srcCurrency"),
                    getTranslation("TransactionLog.raastRequestId"),
                    getTranslation("TransactionLog.raastRecordId"),
                    getTranslation("TransactionLog.raastMsgId"),
                    getTranslation("TransactionLog.raastId"),
                    getTranslation("TransactionLog.isPaymentPosted"),
                    getTranslation("TransactionLog.isPaymentStatusReceived"),
                    getTranslation("TransactionLog.isPaymentAccepted"),
                    getTranslation("TransactionLog.isPaymentReceived"),
                    getTranslation("TransactionLog.isPaymentStatusSent"),
                    getTranslation("TransactionLog.paymentCreditDateTime"),
                    getTranslation("TransactionLog.srcAccountTitle"),
                    getTranslation("TransactionLog.srcBankCode"),
                    getTranslation("TransactionLog.servicer"),
                    getTranslation("TransactionLog.aliasStatus"),
                    getTranslation("TransactionLog.aliasExpiry"),
                    getTranslation("TransactionLog.aliasStartDate"),
                    getTranslation("TransactionLog.aliasValue"),
                    getTranslation("TransactionLog.aliasType"),
                    getTranslation("TransactionLog.userDocValue"),
                    getTranslation("TransactionLog.userDocType"),
                    getTranslation("TransactionLog.errorDesc"),
                    getTranslation("TransactionLog.errorCode"),
                    getTranslation("TransactionLog.aliasRecordId"),
                    getTranslation("TransactionLog.accountRecordId"),
                    getTranslation("TransactionLog.settlementDelayWallet"),
                    getTranslation("TransactionLog.srcChargeType"),
                    getTranslation("TransactionLog.settlementDelayBank"),
                    getTranslation("TransactionLog.merchantPrefix"),
                    getTranslation("TransactionLog.isRegistered"),
                    getTranslation("TransactionLog.destChargeWllt"),
                    getTranslation("TransactionLog.destChargeTypeWllt"),
                    getTranslation("TransactionLog.destChargeBank"),
                    getTranslation("TransactionLog.destChargeTypeBank"),
                    getTranslation("TransactionLog.closureReason"),
                    getTranslation("TransactionLog.closingAuthorizer"),
                    getTranslation("TransactionLog.closureDatetime"),
                    getTranslation("TransactionLog.businessName"),
                    getTranslation("TransactionLog.batchStatusFilter"),
                    getTranslation("TransactionLog.bankId"),
                    getTranslation("TransactionLog.raastTraceRefNo"),
                    getTranslation("TransactionLog.raastEndToEndId"),
                    getTranslation("TransactionLog.raastReconMsgId"),
                    getTranslation("TransactionLog.raastReconReportId"),
                    getTranslation("TransactionLog.raastReconDebitAmount"),
                    getTranslation("TransactionLog.raastReconCreditAmount"),
                    getTranslation("TransactionLog.raastReconTotalNetEntries"),
                    getTranslation("TransactionLog.raastReconTotalNetAmount"),
                    getTranslation("TransactionLog.raastReconTotalNetIndicator"),
                    getTranslation("TransactionLog.raastReconTotalCreditNetEntries"),
                    getTranslation("TransactionLog.raastReconTotalCreditNetAmount"),
                    getTranslation("TransactionLog.raastReconTotalDebitNetEntries"),
                    //end


                    // --- Added by Samrren Koondhar on 03/11/2025

                    getTranslation("TransactionLog.isAliasRegistered"),
                    getTranslation("TransactionLog.isAliasDefault"),
                    getTranslation("TransactionLog.beneficiaryId"),
                    getTranslation("TransactionLog.beneBankCode"),
                    getTranslation("TransactionLog.beneAcctTitle"),
                    getTranslation("TransactionLog.isBeneficiaryAlias"),
                    getTranslation("TransactionLog.paymentPurpose"),
                    getTranslation("TransactionLog.channelId"),
                    getTranslation("TransactionLog.isReversalInitiated"),
                    getTranslation("TransactionLog.isReversalSuccess"),
                    getTranslation("TransactionLog.reversalReason"),
                    getTranslation("TransactionLog.isMerchantTxn"),
                    getTranslation("TransactionLog.ruleId"),
                    getTranslation("TransactionLog.beneBankAcctNo"),
                    getTranslation("TransactionLog.purposeOfTxn"),
                    getTranslation("TransactionLog.mapId"),

// --- End ---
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

            for (TransactionLog data : transactionLogList) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(data.getRrn() != null ? data.getRrn() : "NA");
                row.createCell(index++).setCellValue(data.getOrigDataElement() != null ? data.getOrigDataElement() : "NA");
                row.createCell(index++).setCellValue(data.getMobileNumber() != null ? data.getMobileNumber() : "NA");
                row.createCell(index++).setCellValue(data.getApiName() != null ? data.getApiName() : "NA");
                row.createCell(index++).setCellValue(data.getChannel() != null ? data.getChannel().getChannelName() : "NA");
                row.createCell(index++).setCellValue(data.getBillerName() != null ? data.getBillerName() : "NA");
              //  row.createCell(index++).setCellValue(data.getServiceName() != null ? data.getServiceName() : "NA");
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
                    new StreamResource("TransactionLog.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(TransactionLogListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(TransactionLogListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(TransactionLogListView): \n" + ExceptionUtils.getStackTrace(e));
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

    public boolean isDigitOnly(String text){

        boolean isDigit = false;

        if (text.matches("[0-9]+") && text.length() > 2) {
            isDigit = true;
        }else {
            isDigit = false;
        }

        return isDigit;
    }

    public String checkIfUSDOrCDF(String currency){
        if(currency.equals("976") || currency.equals("840")){
            return getTranslation(EnumCaptions.CurrencyEnum.valueOfKey(currency).getName());
        }
        return currency;
    }



    private Component createChannel(TransactionLog transactionLog) {
        ListItem item = new ListItem(transactionLog.getChannel() != null ? transactionLog.getChannel().getChannelName() : "NA");
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }


    // Assuming Vaadin/Notification and Logger classes are available in your environment.
    // Assuming TransactionLogFilter and TransactionLog classes are defined elsewhere.
    // Assuming getTranslation() method is available in this class.

    ///////// --- BULK EXPORT/DOWNLOAD Added by Samreen Koondhar on 04/11/2025----START ---

    // EXCEL_COLUMNS_MAP_INTERNAL: Key = Field Name (Data Extraction) / Value = Translation Key (For getTranslation())
    private static final java.util.Map<String, String> EXCEL_COLUMNS_MAP_INTERNAL = new LinkedHashMap<String, String>() {{

        // --- TransactionLog Fields ---
        put("rrn", "TransactionLog.rrn");
        put("origDataElement", "TransactionLog.origDataElement");
        put("mobileNumber", "TransactionLog.mobileNumber");
        put("channel", "TransactionLog.channel");
        put("apiName", "TransactionLog.apiName");
        put("billerName", "TransactionLog.biller");
        put("tranCurrency", "TransactionLog.TranCurrency");
        put("amountTran", "TransactionLog.amountTran");
        put("srcAmountCharge", "TransactionLog.srcAmountCharge");
        put("destAmountCharge", "TransactionLog.destAmountCharge");
        put("tranDateTime", "TransactionLog.tranDateTime");
        put("respCode", "TransactionLog.respCode");
        put("stan", "TransactionLog.stan");
        put("destMobileNumber", "TransactionLog.destMobileNumber");
        put("consumerNumber", "TransactionLog.consumerNumber");
        put("externalId", "TransactionLog.externalId");
        put("externalRespCode", "TransactionLog.externalRespCode");
        put("externalRespCodeDesc", "TransactionLog.externalRespCodeDesc");
        put("gpsLatitude", "TransactionLog.gpsLatitude");
        put("gpsLongtitude", "TransactionLog.gpsLongtitude");

        // --- New Columns Added by Samreen Koondhar on 7/10/2025 Start ---
        put("srcAmt", "TransactionLog.srcAmt");
        put("srcCurrency", "TransactionLog.srcCurrency");
        put("raastRequestId", "TransactionLog.raastRequestId");
        put("raastRecordId", "TransactionLog.raastRecordId");
        put("raastMsgId", "TransactionLog.raastMsgId");
        put("raastId", "TransactionLog.raastId");
        put("isPaymentPosted", "TransactionLog.isPaymentPosted");
        put("isPaymentStatusReceived", "TransactionLog.isPaymentStatusReceived");
        put("isPaymentAccepted", "TransactionLog.isPaymentAccepted");
        put("isPaymentReceived", "TransactionLog.isPaymentReceived");
        put("isPaymentStatusSent", "TransactionLog.isPaymentStatusSent");
        put("paymentCreditDateTime", "TransactionLog.paymentCreditDateTime");
        put("srcAccountTitle", "TransactionLog.srcAccountTitle");
        put("srcBankCode", "TransactionLog.srcBankCode");
        put("servicer", "TransactionLog.servicer");
        put("aliasStatus", "TransactionLog.aliasStatus");
        put("aliasExpiry", "TransactionLog.aliasExpiry");
        put("aliasStartDate", "TransactionLog.aliasStartDate");
        put("aliasValue", "TransactionLog.aliasValue");
        put("aliasType", "TransactionLog.aliasType");
        put("userDocValue", "TransactionLog.userDocValue");
        put("userDocType", "TransactionLog.userDocType");
        put("errorDesc", "TransactionLog.errorDesc");
        put("errorCode", "TransactionLog.errorCode");
        put("aliasRecordId", "TransactionLog.aliasRecordId");
        put("accountRecordId", "TransactionLog.accountRecordId");
        put("settlementDelayWallet", "TransactionLog.settlementDelayWallet");
        put("srcChargeType", "TransactionLog.srcChargeType");
        put("settlementDelayBank", "TransactionLog.settlementDelayBank");
        put("merchantPrefix", "TransactionLog.merchantPrefix");
        put("isRegistered", "TransactionLog.isRegistered");
        put("destChargeWllt", "TransactionLog.destChargeWllt");
        put("destChargeTypeWllt", "TransactionLog.destChargeTypeWllt");
        put("destChargeBank", "TransactionLog.destChargeBank");
        put("destChargeTypeBank", "TransactionLog.destChargeTypeBank");
        put("closureReason", "TransactionLog.closureReason");
        put("closingAuthorizer", "TransactionLog.closingAuthorizer");
        put("closureDatetime", "TransactionLog.closureDatetime");
        put("businessName", "TransactionLog.businessName");
        put("batchStatusFilter", "TransactionLog.batchStatusFilter");
        put("bankId", "TransactionLog.bankId");
        put("raastTraceRefNo", "TransactionLog.raastTraceRefNo");
        put("raastEndToEndId", "TransactionLog.raastEndToEndId");
        put("raastReconMsgId", "TransactionLog.raastReconMsgId");
        put("raastReconReportId", "TransactionLog.raastReconReportId");
        put("raastReconDebitAmount", "TransactionLog.raastReconDebitAmount");
        put("raastReconCreditAmount", "TransactionLog.raastReconCreditAmount");
        put("raastReconTotalNetEntries", "TransactionLog.raastReconTotalNetEntries");
        put("raastReconTotalNetAmount", "TransactionLog.raastReconTotalNetAmount");
        put("raastReconTotalNetIndicator", "TransactionLog.raastReconTotalNetIndicator");
        put("raastReconTotalCreditNetEntries", "TransactionLog.raastReconTotalCreditNetEntries");
        put("raastReconTotalCreditNetAmount", "TransactionLog.raastReconTotalCreditNetAmount");
        put("raastReconTotalDebitNetEntries", "TransactionLog.raastReconTotalDebitNetEntries");

        // --- end 7/10/2025 ---
        // --- Added by Samrren Koondhar on 03/11/2025 ---
        put("isAliasRegistered", "TransactionLog.isAliasRegistered");
        put("isAliasDefault", "TransactionLog.isAliasDefault");
        put("beneficiaryId", "TransactionLog.beneficiaryId");
        put("beneBankCode", "TransactionLog.beneBankCode");
        put("beneAcctTitle", "TransactionLog.beneAcctTitle");
        put("isBeneficiaryAlias", "TransactionLog.isBeneficiaryAlias");
        put("paymentPurpose", "TransactionLog.paymentPurpose");
        put("channelId", "TransactionLog.channelId");
        put("isReversalInitiated", "TransactionLog.isReversalInitiated");
        put("isReversalSuccess", "TransactionLog.isReversalSuccess");
        put("reversalReason", "TransactionLog.reversalReason");
        put("isMerchantTxn", "TransactionLog.isMerchantTxn");
        put("ruleId", "TransactionLog.ruleId");
        put("beneBankAcctNo", "TransactionLog.beneBankAcctNo");
        put("purposeOfTxn", "TransactionLog.purposeOfTxn");
        put("mapId", "TransactionLog.mapId");
        // --- End 03/11/2025 ---
    }};

    public static final java.util.Map<String, String> EXCEL_COLUMNS_MAP = Collections.unmodifiableMap(EXCEL_COLUMNS_MAP_INTERNAL);

    public static final List<String> EXCEL_COLUMNS_ORDER = Collections.unmodifiableList(
            new java.util.ArrayList<>(EXCEL_COLUMNS_MAP.keySet()) // Contains field names: "rrn", "mobileNumber", "tranCurrency", etc.
    );


    private void handleBulkDownloadClick() {
        try {
            TransactionLogFilter filter = this.transactionLoggingSearchForm.getCurrentFilter();

            List<TransactionLog> allData = this.transactionLogImplementation.findAllTransactionLogForDownload(
                    filter.getRrnFilter(),           // 1. rrn
                    filter.getOrigDataElement(),      // 2. origDataElement
                    filter.getRespCodeFilter(),       // 3. respCode
                    filter.getStanFilter(),           // 4. stan
                    filter.getCnicFilter(),           // 5. cnic

                    // 6. transactionType (Aapka pehle null tha)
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

                    // 16. tranCurrency
                    filter.getTranCurrencyFilter() != null ? filter.getTranCurrencyFilter().name() : null,

                    filter.getChannelUIFilter(),       // 17. channel

                    // *** FIX YAHAN HAI: BILLER FILTER (18th Parameter) ***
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
                    Sheet sheet = workbook.createSheet("TransactionLogs");

                    // --- BOLD STYLE CREATION ---
                    Font headerFont = workbook.createFont();
                    headerFont.setBold(true);

                    org.apache.poi.ss.usermodel.CellStyle headerCellStyle = workbook.createCellStyle();
                    headerCellStyle.setFont(headerFont);
                    // ---------------------------

                    // --- DECIMAL NUMBER STYLE CREATION ---
                    org.apache.poi.ss.usermodel.DataFormat format = workbook.createDataFormat();
                    org.apache.poi.ss.usermodel.CellStyle decimalStyle = workbook.createCellStyle();
                    decimalStyle.setDataFormat(format.getFormat("0.00"));
                    // --------------------------------------------------------------------------------

                    Class<?> clazz = TransactionLog.class;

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
                    for (TransactionLog item : allData) {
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

                    // Optional: Auto size columns
                    for (int i = 0; i < EXCEL_COLUMNS_ORDER.size(); i++) {
                        sheet.autoSizeColumn(i);
                    }

                    workbook.write(excelStream);
                    workbook.close();
                    return new ByteArrayInputStream(excelStream.toByteArray());

                } catch (Exception e) {
                    Logger.error("Error during Dynamic Excel Generation for TransactionLog: " + e.getLocalizedMessage());
                    e.printStackTrace();
                    return new ByteArrayInputStream(new byte[0]);
                }
            };

            this.mzGrid.downloadAllAsExcel(this.mzGrid.getExcelFileName(), excelGenerator::get);
        } catch (Exception e) {
            Logger.error("Download All button click error (TransactionLog): " + e.getLocalizedMessage());
            Notification.show(getTranslation("main.DownloadError"), 3000, Notification.Position.BOTTOM_END);
        }
    }
    // findField utility method (Nested/Inherited fields ke liye zaroori)
    private Field findField(Class<?> clazz, String fieldName) throws NoSuchFieldException {
        Class<?> currentClass = clazz;
        while (currentClass != null) {
            try {
                // Try to find the field in the current class
                return currentClass.getDeclaredField(fieldName);
            } catch (NoSuchFieldException e) {
                // If not found, check the superclass
                currentClass = currentClass.getSuperclass();
            }
        }
        throw new NoSuchFieldException("Field " + fieldName + " not found in class " + clazz.getName() + " or its superclasses");
    }
// end -------------------------------------------------------

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}