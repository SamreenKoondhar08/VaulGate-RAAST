package com.gmail.moeez.spring.ui.views.ActiveTransactionMonitoring;

import com.gmail.moeez.spring.Backend.Models.MVTransactionLog;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog.TransactionLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Right;
import com.gmail.moeez.spring.ui.layout.size.Top;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.gmail.moeez.spring.ui.views.TransactionLogging.TransactionLogListView;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.shared.Registration;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value="activetransactionlog", layout = MainLayout.class)
public class ActiveTransactionMonitoringListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(TransactionLogListView.class);
    private Notification notification = new Notification();

    private ConfigurableFilterDataProvider<TransactionLog,Void,String> dp;

    @Autowired
    private TransactionLogImplementation transactionLogImplementation;

    private MZGrid mzGrid;
    private Grid<MVTransactionLog> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 15;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Registration registration;


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_ACTIVETRANSACTION_LOG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        super.onDetach(detachEvent);
        // Turn off  Refresh
        if (registration != null) {
            registration.remove();
        }
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Active Transaction Log Page Started");
        UI.getCurrent().getPage().setTitle(getTranslation("main.ActiveTransactions"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            super.onAttach(attachEvent);
            createMainInstructions();
//            this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());

            attachEvent.getUI().setPollInterval(10000);
            registration = attachEvent.getUI().addPollListener( e -> {
                try {
                    this.grid.setItems(this.transactionLogImplementation.findAllMVTransactionLogs());
                } catch (Exception ex) {
                    Logger.error("Error refreshing Active Transactions grid: \n" + ExceptionUtils.getStackTrace(ex));
                }
            });

            secLog(UserAction.VIEW_PAGE, "Page Started");
        }catch(Exception e){
            Logger.error("Error in attaching view: \n" + ExceptionUtils.getStackTrace(e));
            presentUnsucessfulNotification(e);
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createGrid());
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Top.RESPONSIVE_X);
        flexBoxLayout.setMargin(Horizontal.RESPONSIVE_X, Top.RESPONSIVE_X);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.addClassName("v-scrollable");

        FlexBoxLayout section = new FlexBoxLayout(flexBoxLayout);
        section.setFlexDirection(FlexDirection.COLUMN);
        return section;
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

    private Grid<MVTransactionLog> createGrid() {
        this.grid = new Grid();
        this.grid.setItems(this.transactionLogImplementation.findAllMVTransactionLogs());

        this.grid.removeAllColumns();
        grid.setHeightByRows(true);

        Header rrnHeader = new Header();
        rrnHeader.addClassName("form-header");
        rrnHeader.setText(getTranslation("TransactionLog.rrn"));
        Grid.Column rrn = this.grid.addColumn(MVTransactionLog:: getRrn)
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
        serviceNameHeader.setText(getTranslation("TransactionLog.serviceName"));
        Grid.Column serviceName = grid.addColumn(MVTransactionLog::getServiceName)
                .setAutoWidth(true)
                .setHeader(serviceNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        serviceName.setKey("serviceName").setResizable(true);
        serviceName.setSortProperty("serviceName");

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
        Grid.Column mobileNumber = grid.addColumn(MVTransactionLog::getMobileNumber)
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
        apiNameHeader.setText(getTranslation("TransactionLog.apiName"));
        Grid.Column apiName = grid.addColumn(MVTransactionLog::getApiName)
                .setAutoWidth(true)
                .setHeader(apiNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        apiName.setKey("apiName").setResizable(true);
        apiName.setSortProperty("apiName");

        Header merchantCodeHeader = new Header();
        merchantCodeHeader.addClassName("form-header");
        merchantCodeHeader.setText(getTranslation("TransactionLog.merchantCode"));
        Grid.Column merchantCode = grid.addColumn(transactionLog -> transactionLog.getMerchantCode() != null ? transactionLog.getMerchantCode() : "NA")
                .setAutoWidth(true)
                .setHeader(merchantCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        merchantCode.setKey("merchantCode").setResizable(true);
        merchantCode.setSortProperty("merchantCode");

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
        Grid.Column Currency = grid.addColumn(transactionLog -> transactionLog.getTranCurrency() != null ? EnumCaptions.CurrencyEnum.valueOfKey(transactionLog.getTranCurrency()) : "NA")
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

        Header tranDateTimeHeader = new Header();
        tranDateTimeHeader.addClassName("form-header");
        tranDateTimeHeader.setText(getTranslation("TransactionLog.tranDateTime"));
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
        Grid.Column transaction = grid.addColumn(MVTransactionLog::getStan)
                .setAutoWidth(true)
                .setHeader(stanHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        transaction.setKey("stan");
        transaction.setSortProperty("stan");
        transaction.setSortable(true).setResizable(true);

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

        Header externalTransactionID2Header = new Header();
        externalTransactionID2Header.addClassName("form-header");
        externalTransactionID2Header.setText(getTranslation("TransactionLog.ExternalID2"));
        Grid.Column externalTransactionID2 = grid.addColumn(transactionLog -> transactionLog.getRefNum() != null ? transactionLog.getRefNum() : "NA")
                .setAutoWidth(true)
                .setHeader(externalTransactionID2Header)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        externalTransactionID2.setKey("refNum");
        externalTransactionID2.setSortProperty("refNum");
        externalTransactionID2.setSortable(true).setResizable(true);

//        Header branchCodeHeader = new Header();
//        branchCodeHeader.addClassName("form-header");
//        branchCodeHeader.setText(getTranslation("TransactionLog.BranchCode"));
//        Grid.Column branchCode = grid.addColumn(transactionLog -> transactionLog.getBranchCode() != null ? transactionLog.getBranchCode() : "NA")
//                .setAutoWidth(true)
//                .setHeader(branchCodeHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        branchCode.setKey("branchCode");
//        branchCode.setSortProperty("branchCode");
//        branchCode.setSortable(true).setResizable(true);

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

        return grid;
    }

    private Component createChannel(MVTransactionLog transactionLog) {
        ListItem item = new ListItem(transactionLog.getChannel() != null ? transactionLog.getChannel().getChannelName() : "NA");
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    private void presentUnsucessfulNotification(Exception message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
        this.notification.setDuration(10000);
        this.notification.setText("Error: " + message.getCause());
        this.notification.setOpened(true);
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}