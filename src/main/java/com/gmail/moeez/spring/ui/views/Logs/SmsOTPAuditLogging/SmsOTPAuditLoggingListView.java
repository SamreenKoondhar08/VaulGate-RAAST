package com.gmail.moeez.spring.ui.views.Logs.SmsOTPAuditLogging;

import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogsAuditLogging;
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
import com.gmail.moeez.spring.ui.views.Logs.SmsOTPLogs.SmsOTPDetails;
import com.gmail.moeez.spring.ui.views.Logs.SmsOTPLogs.SmsOTPLogsSearchForm;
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
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.TabsVariant;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.data.renderer.ComponentRenderer;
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
import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by Huzaifa on 10/6/2022.
 */
@Route(value="smsotauditlogging", layout = MainLayout.class)
public class SmsOTPAuditLoggingListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
        protected MyLogger Logger = MyLogger.getLogger(SmsOTPAuditLoggingListView.class);
        private Notification notification = new Notification();

        private SmsOTPAuditLoggingSearchForm smsOTPAuditLoggingSearchForm;

//        private SmsOTPLogsSearchForm smsOTPLogsSearchForm;
//
//        @Autowired
//        private SmsOTPLogsImplementation smsOTPLogsImplementation;

        @Autowired
        private SmsOTPAuditLoggingImplementation smsOTPAuditLoggingImplementation;

        private MZGrid mzGrid;
        private PaginatedGrid<SMSOTPLogsAuditLogging> grid;

        private FlexBoxLayout flexBoxLayout;
        private Integer PageSize = 10;
        private DetailsDrawer detailsDrawer;
        private DetailsDrawerHeader detailsDrawerHeader;

        private Tabs tabs;
        private Tab details;
//        private SMSOTPLogs selectSmsOTPLogs;
        private SMSOTPLogsAuditLogging selectSmsotpLogsAuditLogging;

        public SmsOTPAuditLoggingListView(SmsOTPAuditLoggingImplementation smsOTPAuditLoggingImplementation){
            this.smsOTPAuditLoggingImplementation = smsOTPAuditLoggingImplementation;
        }


        @Override
        public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
            if(!UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_OTP_AUDIT_LOGGING_LIST)){
                beforeEnterEvent.forwardTo(Home.class);
                Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
            }
            SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
        }

        @Override
        protected void onAttach(AttachEvent attachEvent) {
            Logger.info("Sms OTP Audit Logging Page Started \n");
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
                Logger.error("Error in attaching view(" + SmsOTPAuditLoggingListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
            }
        }

        @Override
        protected void onDetach(DetachEvent detachEvent) {
            try {
                super.onDetach(detachEvent);
            }catch(Exception e){
                Logger.error("Error in detaching view(" + SmsOTPAuditLoggingListView.class + "): \n" + e.getLocalizedMessage());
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
                    detailsDrawer.setContent(new SmsOTPAuditLoggingDetails(this.selectSmsotpLogsAuditLogging));
                }
            });

            detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("SmsOTPAuditLogging"), this.tabs);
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
            this.smsOTPAuditLoggingSearchForm.setMzGrid(this.mzGrid);
            flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
            flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
            return flexBoxLayout;
        }

        private Component createSearchForm() {
            this.smsOTPAuditLoggingSearchForm = new SmsOTPAuditLoggingSearchForm(this.smsOTPAuditLoggingImplementation);
            FlexBoxLayout content = new FlexBoxLayout(this.smsOTPAuditLoggingSearchForm);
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

        private void showDetails(SMSOTPLogsAuditLogging smsotpLogsAuditLogging) {
            detailsDrawer.setContent(new SmsOTPAuditLoggingDetails(smsotpLogsAuditLogging));

            /// Added by Hiba 17 Nov for logs
            log(smsotpLogsAuditLogging);
            ///
            detailsDrawer.show();
            secLog(UserAction.VIEW,smsotpLogsAuditLogging);
        }

    ////// Added by Hiba 17 Nov for logs
    public void log( SMSOTPLogsAuditLogging entity){

        Logger.info("The SMSOTPAuditLogging Grid selected , mobile number: "+entity.getMobileNumber()+ "\n");

    }
    /////

        private PaginatedGrid createGrid() {
            this.grid = new PaginatedGrid<>();
            this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

            this.grid.addItemClickListener(e -> {
                this.selectSmsotpLogsAuditLogging = e.getItem();
                if(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_OTP_LOG_VIEW)) {
                    setViewDetails(createDetailsDrawer());
                    showDetails(e.getItem());
                }
            });

            Header mobileHeader = new Header();
            mobileHeader.addClassName("form-header");
            mobileHeader.setText(getTranslation("SmsOTPAuditLogging.MobileNumber"));
            Grid.Column mobileNumber = grid.addColumn(SMSOTPLogsAuditLogging::getMobileNumber)
                    .setAutoWidth(true)
                    .setHeader(mobileHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            mobileNumber.setKey("mobileNumber");
            mobileNumber.setSortProperty("mobileNumber");
            mobileNumber.setSortable(true).setResizable(true);

//            Header SendMessageHeader = new Header();
//            SendMessageHeader.addClassName("form-header");
//            SendMessageHeader.setText(getTranslation("main.SendOTP"));
//            Grid.Column SendMessage = this.grid.addColumn(new ComponentRenderer<>(this::createNotificationIcon))
//                    .setAutoWidth(true)
//                    .setHeader(SendMessageHeader)
//                    .setFlexGrow(0)
//                    .setTextAlign(ColumnTextAlign.CENTER);
//            SendMessage.setWidth("100px");
//            SendMessage.setKey("send").setResizable(true);
//            SendMessage.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_OTP_LOG_SENDOTP));


            Header customerTypeHeader = new Header();
            customerTypeHeader.addClassName("form-header");
            customerTypeHeader.setText(getTranslation("SmsOTPAuditLogging.CustomerType"));
            Grid.Column customer = grid.addColumn(SMSOTPLogsAuditLogging::getCustomerType)
                    .setAutoWidth(true)
                    .setHeader(customerTypeHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            customer.setKey("customerType");
            customer.setSortProperty("customerType");
            customer.setSortable(true).setResizable(true);


            ///
            Header updateDateTimeHeader = new Header();
            updateDateTimeHeader.addClassName("form-header");
            updateDateTimeHeader.setText(getTranslation("SmsOTPAuditLogging.UpdateDateTime"));
            Grid.Column updateDateTime = grid.addColumn(SMSOTPLogsAuditLogging::getUpdateDateTime)
                    .setAutoWidth(true)
                    .setHeader(updateDateTimeHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            updateDateTime.setKey("updateDateTime");
            updateDateTime.setSortProperty("updateDateTime");
            updateDateTime.setSortable(true).setResizable(true);
            ///

            Header channelUserNameHeader = new Header();
            channelUserNameHeader.addClassName("form-header");
            channelUserNameHeader.setText(getTranslation("ChannelConfigurationLogin.UserName"));
            Grid.Column channelUserName = grid.addColumn(selectSmsotpLogsAuditLogging -> selectSmsotpLogsAuditLogging.getUpdate_user() != null ? selectSmsotpLogsAuditLogging.getUpdate_user().getUsername() : "NA")
                    //Grid.Column channelUserName = grid.addColumn(ChannelLogging::getUserName)
                    .setAutoWidth(true)
                    .setHeader(channelUserNameHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            channelUserName.setKey("update_user");
            channelUserName.setSortProperty("update_user");
            channelUserName.setSortable(true).setResizable(true);

            ///
//            Header otpHeader = new Header();
//            otpHeader.addClassName("form-header");
//            otpHeader.setText(getTranslation("SmsOTPLogs.OTP"));
//            Grid.Column OTP = grid.addColumn(SMSOTPLogsAuditLogging::getOTP)
//                    .setAutoWidth(true)
//                    .setHeader(otpHeader)
//                    .setFlexGrow(0)
//                    .setTextAlign(ColumnTextAlign.START);
//            OTP.setKey("OTP");
//            OTP.setSortProperty("OTP");
//            OTP.setSortable(true).setResizable(true);

//            ComponentRenderer<Badge, SMSOTPLogsAuditLogging> BadgeRenderer = new ComponentRenderer<>(
//                    smsotpLogsAuditLogging -> {
//                        EnumCaptions.TrueFalseEnum trueFalseEnum = EnumCaptions.TrueFalseEnum.valueOf(String.valueOf(smsotpLogsAuditLogging.isVerified()).toUpperCase());
//                        Badge badge = new Badge(getTranslation(trueFalseEnum.getName()), trueFalseEnum.getTheme());
//                        return badge;
//                    }
//            );

//            Header verifiedHeader = new Header();
//            verifiedHeader.addClassName("form-header");
//            verifiedHeader.setText(getTranslation("SmsOTPLogs.IsVerified"));
//            Grid.Column verified = grid.addColumn(BadgeRenderer)
//                    .setAutoWidth(true)
//                    .setHeader(verifiedHeader)
//                    .setFlexGrow(0)
//                    .setTextAlign(ColumnTextAlign.START);
//            verified.setKey("isVerified");
//            verified.setSortProperty("isVerified");
//            verified.setSortable(true).setResizable(true);

//            ComponentRenderer<Badge, SMSOTPLogsAuditLogging> BadgeRendererIsExpired = new ComponentRenderer<>(
//                    smsotpLogsAuditLogging -> {
//                        EnumCaptions.TrueFalseEnum trueFalseEnum = EnumCaptions.TrueFalseEnum.valueOf(String.valueOf(smsotpLogsAuditLogging.isExpired()).toUpperCase());
//                        Badge badge = new Badge(getTranslation(trueFalseEnum.getName()), trueFalseEnum.getTheme());
//                        return badge;
//                    }
//            );

//            Header expiredHeader = new Header();
//            expiredHeader.addClassName("form-header");
//            expiredHeader.setText(getTranslation("SmsOTPLogs.isExpired"));
//            Grid.Column isExpired = grid.addColumn(BadgeRendererIsExpired)
//                    .setAutoWidth(true)
//                    .setHeader(expiredHeader)
//                    .setFlexGrow(0)
//                    .setTextAlign(ColumnTextAlign.START);
//            isExpired.setKey("isExpired");
//            isExpired.setSortProperty("isExpired");
//            isExpired.setSortable(true).setResizable(true);


            Header reasonHeader = new Header();
            reasonHeader.addClassName("form-header");
            reasonHeader.setText(getTranslation("SmsOTPAuditLogging.Reason"));
            Grid.Column reason = grid.addColumn(SMSOTPLogsAuditLogging::getReason)
                    .setAutoWidth(true)
                    .setHeader(reasonHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            reason.setKey("reason");
            reason.setSortProperty("reason");
            reason.setSortable(true).setResizable(true);

//            Header sentDateTimeHeader = new Header();
//            sentDateTimeHeader.addClassName("form-header");
//            sentDateTimeHeader.setText(getTranslation("SmsOTPLogs.SentDateTime"));
//            Grid.Column sentDateTime = grid.addColumn(smsotpLogsAuditLogging ->
//                    smsotpLogsAuditLogging.getSentDateTime() != null ? UIUtils.getLocalDateTimeString(smsotpLogsAuditLogging.getSentDateTime()) : "NA")
//                    .setAutoWidth(true)
//                    .setHeader(sentDateTimeHeader)
//                    .setFlexGrow(0)
//                    .setTextAlign(ColumnTextAlign.START);
//            sentDateTime.setKey("sentDateTime");
//            sentDateTime.setSortProperty("sentDateTime");
//            sentDateTime.setSortable(true).setResizable(true);
//
//            Header ExpireHeader = new Header();
//            ExpireHeader.addClassName("form-header");
//            ExpireHeader.setText(getTranslation("SmsOTPLogs.ExpireDateTime"));
//            Grid.Column expireDateTime = grid.addColumn(smsotpLogsAuditLogging ->
//                    smsotpLogsAuditLogging.getSentDateTime() != null ? UIUtils.getLocalDateTimeString(smsotpLogsAuditLogging.getExpiryDateTime()) : "NA")
//                    .setAutoWidth(true)
//                    .setHeader(ExpireHeader)
//                    .setFlexGrow(0)
//                    .setTextAlign(ColumnTextAlign.START);
//            expireDateTime.setKey("expiryDateTime");
//            expireDateTime.setSortProperty("expiryDateTime");
//            expireDateTime.setSortable(true).setResizable(true);


            return grid;
        }

//        AgentPortalWsEntity agentPortalWsEntity;
//
//    private Component createNotificationIcon(SMSOTPLogsAuditLogging entity) {
//        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.ENVELOPE);
//        UIUtils.setTextColor("var(--default-primary-color)", button);
//        button.addClickListener(event -> {
//            try {
//                if(entity.isExpired() || entity.isVerified()) {
//                    presentUnsucessfulNotification(getTranslation("SmsOTPLogs.ExpiredMessage"));
//                }
//                else {
//                    String typeFilter = "RESEND_OTP";
//                    String reason = "RESEND_OTP";
//                    String searchText = entity.getId().toString();
//
//                    RequestHandler requestHandler = new RequestHandler();
//                    Logger.info("Sending OTP to mobile number : " + entity.getMobileNumber());
//                    this.agentPortalWsEntity = requestHandler.resendSMSAndNotification(typeFilter,reason,searchText);
//                    if (this.agentPortalWsEntity.getRespcode() != null && this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
//                        Logger.info("OTP has been sent successfully to mobile number : " + entity.getMobileNumber());
//                        presentSuccessfulNotification(getTranslation("SmsOTPLogs.SendSuccessful"));
//                    } else {
//                        Logger.info("OTP send unsuccessful, response received : " + this.agentPortalWsEntity.getRespcode() + " " + this.agentPortalWsEntity.getRespcodedesc());
//                        presentUnsucessfulNotification((this.agentPortalWsEntity.getRespcode() != null ? this.agentPortalWsEntity.getRespcode() : "") + " " + (this.agentPortalWsEntity.getRespcodedesc()
//                                != null ? this.agentPortalWsEntity.getRespcodedesc() : ""));
//                    }
//                }
//
//            }
//            catch (Exception ex){
//                Logger.error("Error : \n" + ExceptionUtils.getStackTrace(ex));
//                presentUnsucessfulNotification(ex);
//            }
//            secLog(UserAction.SEND, entity);
//        });
//
//        ListItem item = new ListItem("", button);
//        item.setPadding(Vertical.XS);
//        item.setSpacing(Right.M);
//        return item;
//    }

//    private void presentSuccessfulNotification(String message){
//        this.notification.removeAll();
//        this.notification.setPosition(Notification.Position.BOTTOM_START);
//        this.notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
//        this.notification.setDuration(10000);
//        this.notification.setText(message);
//        this.notification.setOpened(true);
//    }
//
//    private void presentUnsucessfulNotification(String message){
//        this.notification.removeAll();
//        this.notification.setPosition(Notification.Position.BOTTOM_END);
//        this.notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
//        this.notification.setDuration(10000);
//        this.notification.setText(message);
//        this.notification.setOpened(true);
//    }
//
//    private void presentUnsucessfulNotification(Exception message){
//        this.notification.removeAll();
//        this.notification.setPosition(Notification.Position.BOTTOM_END);
//        this.notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
//        this.notification.setDuration(10000);
//        this.notification.setText("Error: " + message.getCause().getMessage());
//        this.notification.setOpened(true);
//    }
//
//
//    private String boolToText(boolean bool){
//            return (bool == false ? "False" : "True");
//        }
//
        private void secLog(UserAction action, Object object){
            ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
        }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(SmsOTPAuditLoggingListView) \n");

            List<SMSOTPLogsAuditLogging> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("SmsOTPAuditLogging.MobileNumber"),
                    getTranslation("SmsOTPAuditLogging.CustomerType"),
                    getTranslation("SmsOTPAuditLogging.Reason"),
                    getTranslation("ChannelConfigurationLogin.UserName"),
                    getTranslation("SmsOTPAuditLogging.UpdateDateTime"),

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

            for (SMSOTPLogsAuditLogging smsotpLogsAuditLogging : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(smsotpLogsAuditLogging.getMobileNumber() != null  ? smsotpLogsAuditLogging.getMobileNumber() : "NA");
                row.createCell(index++).setCellValue(smsotpLogsAuditLogging.getCustomerType() != null  ? smsotpLogsAuditLogging.getCustomerType() : "NA");
                row.createCell(index++).setCellValue(smsotpLogsAuditLogging.getReason() != null ? smsotpLogsAuditLogging.getReason() : "NA");
                row.createCell(index++).setCellValue(smsotpLogsAuditLogging.getUpdate_user()!= null ?   smsotpLogsAuditLogging.getUpdate_user().getUsername(): "NA");
                row.createCell(index++).setCellValue(smsotpLogsAuditLogging.getUpdateDateTime() != null ? smsotpLogsAuditLogging.getUpdateDateTime() : "NA");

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
            Logger.error("Error in Downloading File(SmsOTPAuditLoggingListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(SmsOTPAuditLoggingListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(SmsOTPAuditLoggingListView): \n" + ExceptionUtils.getStackTrace(e));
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
    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }
}

