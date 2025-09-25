package com.gmail.moeez.spring.ui.views.TransactionLogging;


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
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

//import org.vaadin.klaudeta.PaginatedGrid;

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
                    getTranslation("WebServiceSecurityParameters.GPSLongtitude")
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

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}