package com.gmail.moeez.spring.ui.views.Logs.SmsOTPLogs;

import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogsAuditLogging;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogsAuditLogging;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsOTPAuditLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsOTPLogsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.services.RequestHandler;
import com.gmail.moeez.spring.ui.components.Badge;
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
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.TabsVariant;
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
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Created by Dawood on 3/30/2020.
 */
@Route(value="smsotplogs", layout = MainLayout.class)
public class SmsOTPListView  extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(SmsOTPListView.class);
    private Notification notification = new Notification();
    private SmsOTPLogsSearchForm smsOTPLogsSearchForm;

    @Autowired
    private SmsOTPLogsImplementation smsOTPLogsImplementation;

    //////////
    @Autowired
    private SmsOTPAuditLoggingImplementation smsOTPAuditLoggingImplementation;
    //////////

    private MZGrid mzGrid;
    private PaginatedGrid<SMSOTPLogs> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab details;
    private SMSOTPLogs selectSmsOTPLogs;

    public SmsOTPListView(SmsOTPLogsImplementation smsOTPLogsImplementation, SmsOTPAuditLoggingImplementation smsOTPAuditLoggingImplementation){
        this.smsOTPLogsImplementation = smsOTPLogsImplementation;
        this.smsOTPAuditLoggingImplementation = smsOTPAuditLoggingImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_OTP_LOG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Sms OTP Logs Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("SmsOTPLogs"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
//                e.printStackTrace();
            Logger.error("Error in attaching view(" + SmsOTPListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + SmsOTPListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.tabs = new Tabs(this.details);

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                detailsDrawer.setContent(new SmsOTPDetails(this.selectSmsOTPLogs));
            }
        });

        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("SmsOTPLogs"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.smsOTPLogsSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.smsOTPLogsSearchForm = new SmsOTPLogsSearchForm(this.smsOTPLogsImplementation);
        FlexBoxLayout content = new FlexBoxLayout(this.smsOTPLogsSearchForm);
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

        private void showDetails(SMSOTPLogs smsotpLogs) {
            detailsDrawer.setContent(new SmsOTPDetails(smsotpLogs));
            /// Added by Hiba 17 Nov for logs
            log(smsotpLogs);
            ///
            detailsDrawer.show();
            secLog(UserAction.VIEW,smsotpLogs);
        }


    ////// Added by Hiba 17 Nov for logs
    public void log( SMSOTPLogs entity){

        Logger.info("The SMSOTP Grid selected , mobile number: "+entity.getMobileNumber() + "\n");

    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectSmsOTPLogs = e.getItem();
            if(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_OTP_LOG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());
            }
        });

        Header mobileHeader = new Header();
        mobileHeader.addClassName("form-header");
        mobileHeader.setText(getTranslation("SmsOTPLogs.MobileNumber"));
        Grid.Column mobileNumber = grid.addColumn(SMSOTPLogs::getMobileNumber)
                .setAutoWidth(true)
                .setHeader(mobileHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        mobileNumber.setKey("mobileNumber");
        mobileNumber.setSortProperty("mobileNumber");
        mobileNumber.setSortable(true).setResizable(true);

        Header SendMessageHeader = new Header();
        SendMessageHeader.addClassName("form-header");
        SendMessageHeader.setText(getTranslation("main.SendOTP"));
        Grid.Column SendMessage = this.grid.addColumn(new ComponentRenderer<>(this::createNotificationIcon))
                .setAutoWidth(true)
                .setHeader(SendMessageHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.CENTER);
        SendMessage.setWidth("100px");
        SendMessage.setKey("send").setResizable(true);
        SendMessage.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_OTP_LOG_SENDOTP));


        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("SmsOTPLogs.CustomerType"));
        Grid.Column customer = grid.addColumn(SMSOTPLogs::getCustomerType)
                .setAutoWidth(true)
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customer.setKey("customerType");
        customer.setSortProperty("customerType");
        customer.setSortable(true).setResizable(true);

        Header otpHeader = new Header();
        otpHeader.addClassName("form-header");
        otpHeader.setText(getTranslation("SmsOTPLogs.OTP"));
        Grid.Column OTP = grid.addColumn(SMSOTPLogs::getOTP)
                .setAutoWidth(true)
                .setHeader(otpHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        OTP.setKey("OTP");
        OTP.setSortProperty("OTP");
        OTP.setSortable(true).setResizable(true);

        ComponentRenderer<Badge, SMSOTPLogs> BadgeRenderer = new ComponentRenderer<>(
                smsotpLogs -> {
                    EnumCaptions.TrueFalseEnum trueFalseEnum = EnumCaptions.TrueFalseEnum.valueOf(String.valueOf(smsotpLogs.isVerified()).toUpperCase());
                    Badge badge = new Badge(getTranslation(trueFalseEnum.getName()), trueFalseEnum.getTheme());
                    return badge;
                }
        );

        Header verifiedHeader = new Header();
        verifiedHeader.addClassName("form-header");
        verifiedHeader.setText(getTranslation("SmsOTPLogs.IsVerified"));
        Grid.Column verified = grid.addColumn(BadgeRenderer)
                .setAutoWidth(true)
                .setHeader(verifiedHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        verified.setKey("isVerified");
        verified.setSortProperty("isVerified");
        verified.setSortable(true).setResizable(true);

        ComponentRenderer<Badge, SMSOTPLogs> BadgeRendererIsExpired = new ComponentRenderer<>(
                smsotpLogs -> {
                    EnumCaptions.TrueFalseEnum trueFalseEnum = EnumCaptions.TrueFalseEnum.valueOf(String.valueOf(smsotpLogs.isExpired()).toUpperCase());
                    Badge badge = new Badge(getTranslation(trueFalseEnum.getName()), trueFalseEnum.getTheme());
                    return badge;
                }
        );

        Header expiredHeader = new Header();
        expiredHeader.addClassName("form-header");
        expiredHeader.setText(getTranslation("SmsOTPLogs.isExpired"));
        Grid.Column isExpired = grid.addColumn(BadgeRendererIsExpired)
                .setAutoWidth(true)
                .setHeader(expiredHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isExpired.setKey("isExpired");
        isExpired.setSortProperty("isExpired");
        isExpired.setSortable(true).setResizable(true);


        Header reasonHeader = new Header();
        reasonHeader.addClassName("form-header");
        reasonHeader.setText(getTranslation("SmsOTPLogs.Reason"));
        Grid.Column reason = grid.addColumn(SMSOTPLogs::getReason)
                .setAutoWidth(true)
                .setHeader(reasonHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        reason.setKey("reason");
        reason.setSortProperty("reason");
        reason.setSortable(true).setResizable(true);

        Header sentDateTimeHeader = new Header();
        sentDateTimeHeader.addClassName("form-header");
        sentDateTimeHeader.setText(getTranslation("SmsOTPLogs.SentDateTime"));
        Grid.Column sentDateTime = grid.addColumn(smsotpLogs ->
                smsotpLogs.getSentDateTime() != null ? UIUtils.getLocalDateTimeString(smsotpLogs.getSentDateTime()) : "NA")
                .setAutoWidth(true)
                .setHeader(sentDateTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        sentDateTime.setKey("sentDateTime");
        sentDateTime.setSortProperty("sentDateTime");
        sentDateTime.setSortable(true).setResizable(true);

        Header ExpireHeader = new Header();
        ExpireHeader.addClassName("form-header");
        ExpireHeader.setText(getTranslation("SmsOTPLogs.ExpireDateTime"));
        Grid.Column expireDateTime = grid.addColumn(smsotpLogs ->
                smsotpLogs.getSentDateTime() != null ? UIUtils.getLocalDateTimeString(smsotpLogs.getExpiryDateTime()) : "NA")
                .setAutoWidth(true)
                .setHeader(ExpireHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        expireDateTime.setKey("expiryDateTime");
        expireDateTime.setSortProperty("expiryDateTime");
        expireDateTime.setSortable(true).setResizable(true);


        return grid;
    }

    AgentPortalWsEntity agentPortalWsEntity;

    private Component createNotificationIcon(SMSOTPLogs entity) {
        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.ENVELOPE);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {

            try {
                if(entity.isExpired() || entity.isVerified()) {
                    presentUnsucessfulNotification(getTranslation("SmsOTPLogs.ExpiredMessage"));
                }
                else {
                    String typeFilter = "RESEND_OTP";
                    String reason = "RESEND_OTP";
                    String searchText = entity.getId().toString();

                    RequestHandler requestHandler = new RequestHandler();
                    Logger.info("Sending OTP to mobile number : " + entity.getMobileNumber() + "\n");
                    this.agentPortalWsEntity = requestHandler.resendSMSAndNotification(typeFilter,reason,searchText);
                    if (this.agentPortalWsEntity.getRespcode() != null && this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
                        Logger.info("OTP has been sent successfully to mobile number : " + entity.getMobileNumber() + "\n");
                        presentSuccessfulNotification(getTranslation("SmsOTPLogs.SendSuccessful"));
                    } else {
                        Logger.info("OTP send unsuccessful, response received : " + this.agentPortalWsEntity.getRespcode() + " " + this.agentPortalWsEntity.getRespcodedesc() + "\n");
                        presentUnsucessfulNotification((this.agentPortalWsEntity.getRespcode() != null ? this.agentPortalWsEntity.getRespcode() : "") + " " + (this.agentPortalWsEntity.getRespcodedesc()
                                != null ? this.agentPortalWsEntity.getRespcodedesc() : ""));
                    }
                    //
                    saveObjects(entity);
                    //
                }

            }
            catch (Exception ex){
                Logger.error("Error : \n" + ExceptionUtils.getStackTrace(ex));
                presentUnsucessfulNotification(ex);
            }
            secLog(UserAction.SEND, entity);
        });

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    ////////////////// Added By Huzaifa - 10/11/2022 //////////////////

    private void saveObjects(SMSOTPLogs entity) {
        SMSOTPLogs smsotpLogs = this.smsOTPLogsImplementation.findById(entity.getId());

        SMSOTPLogsAuditLogging smsotpLogsAuditLogging = new SMSOTPLogsAuditLogging();

        smsotpLogsAuditLogging.setCustomerType(smsotpLogs.getCustomerType());
        smsotpLogsAuditLogging.setMobileNumber(smsotpLogs.getMobileNumber());
        smsotpLogsAuditLogging.setReason(smsotpLogs.getReason());
        smsotpLogsAuditLogging.setSmsMessage(smsotpLogs.getSmsMessage());
        smsotpLogsAuditLogging.setUpdate_user((User) SpringVaadinSession.getCurrent().getAttribute("User"));
        smsotpLogsAuditLogging.setUpdateDateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));

        this.smsOTPAuditLoggingImplementation.save(smsotpLogsAuditLogging);
    }

    ////////////////// Added By Huzaifa - 10/11/2022 //////////////////

    private void presentSuccessfulNotification(String message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_START);
        this.notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        this.notification.setDuration(10000);
        this.notification.setText(message);
        this.notification.setOpened(true);
    }

    private void presentUnsucessfulNotification(String message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        this.notification.setDuration(10000);
        this.notification.setText(message);
        this.notification.setOpened(true);
    }

    private void presentUnsucessfulNotification(Exception message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        this.notification.setDuration(10000);
        this.notification.setText("Error: " + message.getCause().getMessage());
        this.notification.setOpened(true);
    }


    private String boolToText(boolean bool){
        return (bool == false ? "False" : "True");
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(SmsOTPListView) \n");

            List<SMSOTPLogs> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("SmsOTPLogs.MobileNumber"),
                    getTranslation("SmsOTPLogs.CustomerType"),
                    getTranslation("SmsOTPLogs.OTP"),
                    getTranslation("SmsOTPLogs.IsVerified"),
                    getTranslation("SmsOTPLogs.isExpired"),
                    getTranslation("SmsOTPLogs.Reason"),
                    getTranslation("SmsOTPLogs.SentDateTime"),
                    getTranslation("SmsOTPLogs.ExpireDateTime"),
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

            for (SMSOTPLogs smsotpLogs : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(smsotpLogs.getMobileNumber() != null  ? smsotpLogs.getMobileNumber() : "NA");
                row.createCell(index++).setCellValue(smsotpLogs.getCustomerType() != null  ? smsotpLogs.getCustomerType() : "NA");
                row.createCell(index++).setCellValue(smsotpLogs.getOTP() != null  ? smsotpLogs.getOTP() : "NA");
                row.createCell(index++).setCellValue(getTranslation(EnumCaptions.TrueFalseEnum.valueOfKey(smsotpLogs.isVerified()).getName()));
                row.createCell(index++).setCellValue(getTranslation(EnumCaptions.TrueFalseEnum.valueOfKey(smsotpLogs.isExpired()).getName()));
                row.createCell(index++).setCellValue(smsotpLogs.getReason() != null ? smsotpLogs.getReason() : "NA");
                row.createCell(index++).setCellValue(smsotpLogs.getSentDateTime() != null ? UIUtils.getLocalDateTimeString(smsotpLogs.getSentDateTime()) : "NA");
                row.createCell(index++).setCellValue(smsotpLogs.getExpiryDateTime() != null ? UIUtils.getLocalDateTimeString(smsotpLogs.getExpiryDateTime()) : "NA");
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
            Logger.error("Error in Downloading File(SmsOTPListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(SmsOTPListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(SmsOTPListView): \n" + ExceptionUtils.getStackTrace(e));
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

}