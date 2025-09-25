package com.gmail.moeez.spring.ui.views.Logs.SmsAuditLogging;

import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogsAuditLogging;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogsAuditLogging;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsAuditLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsLogsImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.services.RequestHandler;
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
import com.gmail.moeez.spring.ui.views.Logs.SmsLogs.SmsLogsDetails;
import com.gmail.moeez.spring.ui.views.Logs.SmsLogs.SmsLogsSearchForm;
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
@Route(value="smsauditlogs", layout = MainLayout.class)
public class SmsAuditLoggingListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(SmsAuditLoggingListView.class);
    private Notification notification = new Notification();
    //private SmsLogsSearchForm smsLogsSearchForm;
    private SmsAuditLoggingSearchForm smsAuditLoggingSearchForm;

//    @Autowired
//    private SmsLogsImplementation smsLogsImplementation;

    @Autowired
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    @Autowired
    private SmsAuditLoggingImplementation smsAuditLoggingImplementation;


    private MZGrid mzGrid;
    private PaginatedGrid<SMSLogsAuditLogging> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab details;
//    private SMSLogs selectedSmsLog;
    private SMSLogsAuditLogging selectedSmsLogsAuditLogging;
    private AgentPortalWsEntity agentPortalWsEntity;

    public SmsAuditLoggingListView(SmsAuditLoggingImplementation smsAuditLoggingImplementation, SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.smsAuditLoggingImplementation = smsAuditLoggingImplementation;
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if (!UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_AUDIT_LOGGING_LIST)) {
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000, Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Sms Audit Logging Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("SmsAuditLogging"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        } catch (Exception e) {
//            e.printStackTrace();
            Logger.error("Error in attaching view(" + SmsAuditLoggingListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        } catch (Exception e) {
            Logger.error("Error in detaching view(" + SmsAuditLoggingListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions() {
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
                detailsDrawer.setContent(new SmsAuditLoggingDetails(this.selectedSmsLogsAuditLogging, this.switchMessageFieldsImplementation));
            }
        });

        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("SmsAuditLogging"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    }

    ;

    private Component createContent() {
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.smsAuditLoggingSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.smsAuditLoggingSearchForm = new SmsAuditLoggingSearchForm(this.smsAuditLoggingImplementation);
        FlexBoxLayout content = new FlexBoxLayout(this.smsAuditLoggingSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid() {
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            makeExcelFile();

            this.mzGrid.DownloadExcelFileButton.setEnabled(true);
        });

        return this.mzGrid;
    }

    private void showDetails(SMSLogsAuditLogging smsLogsAuditLogging) {
        detailsDrawer.setContent(new SmsAuditLoggingDetails(smsLogsAuditLogging, this.switchMessageFieldsImplementation));
        /// Added by Hiba 17 Nov for logs
        log(smsLogsAuditLogging);
        ///
        detailsDrawer.show();
        secLog(UserAction.VIEW,smsLogsAuditLogging);
    }

    ////// Added by Hiba 17 Nov for logs
    public void log( SMSLogsAuditLogging entity){

        Logger.info("The SMSAuditLogging Grid selected , mobile number: "+entity.getMobileNumber()+ "\n");

    }
    /////

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedSmsLogsAuditLogging = e.getItem();
            if (UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_LOG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());
            }
        });

        Header mobileHeader = new Header();
        mobileHeader.addClassName("form-header");
        mobileHeader.setText(getTranslation("SmsAuditLogging.MobileNumber"));
        Grid.Column mobileNumber = grid.addColumn(SMSLogsAuditLogging::getMobileNumber)
                .setAutoWidth(true)
                .setHeader(mobileHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        mobileNumber.setKey("mobileNumber");
        mobileNumber.setSortProperty("mobileNumber");
        mobileNumber.setSortable(true).setResizable(true);

//        Header SendMessageHeader = new Header();
//        SendMessageHeader.addClassName("form-header");
//        SendMessageHeader.setText(getTranslation("main.SendMessage"));
//        Grid.Column SendMessage = this.grid.addColumn(new ComponentRenderer<>(this::createSendSMSIcon))
//                .setAutoWidth(true)
//                .setHeader(SendMessageHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.CENTER);
//        SendMessage.setWidth("100px");
//        SendMessage.setKey("send").setResizable(true);
//        SendMessage.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_LOG_SENDMESSAGE));


        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("SmsAuditLogging.CustomerType"));
        Grid.Column customer = grid.addColumn(smsLogsAuditLogging -> smsLogsAuditLogging.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(smsLogsAuditLogging.getCustomerType()) : "NA")
                .setAutoWidth(true)
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customer.setKey("customerType");
        customer.setSortProperty("customerType");
        customer.setSortable(true).setResizable(true);

        Header categoryHeader = new Header();
        categoryHeader.addClassName("form-header");
        categoryHeader.setText(getTranslation("SmsAuditLogging.Category"));
        Grid.Column category = grid.addColumn(smsLogsAuditLogging -> smsLogsAuditLogging.getCategory() != null ? smsLogsAuditLogging.getCategory() : "NA")
                .setAutoWidth(true)
                .setHeader(categoryHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        category.setKey("category");
        category.setSortProperty("category");
        category.setSortable(true).setResizable(true);


        ///
        Header updateDateTimeHeader = new Header();
        updateDateTimeHeader.addClassName("form-header");
        updateDateTimeHeader.setText(getTranslation("SmsOTPAuditLogging.UpdateDateTime"));
        Grid.Column updateDateTime = grid.addColumn(SMSLogsAuditLogging::getUpdateDateTime)
                .setAutoWidth(true)
                .setHeader(updateDateTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        updateDateTime.setKey("updateDateTime");
        updateDateTime.setSortProperty("updateDateTime");
        updateDateTime.setSortable(true).setResizable(true);
        ///

        Header userNameHeader = new Header();
        userNameHeader.addClassName("form-header");
        userNameHeader.setText(getTranslation("ChannelConfigurationLogin.UserName"));
        Grid.Column userName = grid.addColumn(selectedSmsLogsAuditLogging -> selectedSmsLogsAuditLogging.getUpdate_user() != null ? selectedSmsLogsAuditLogging.getUpdate_user().getUsername() : "NA")
                //Grid.Column channelUserName = grid.addColumn(ChannelLogging::getUserName)
                .setAutoWidth(true)
                .setHeader(userNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        userName.setKey("update_user");
        userName.setSortProperty("update_user");
        userName.setSortable(true).setResizable(true);

        ///
        Header reasonHeader = new Header();
        reasonHeader.addClassName("form-header");
        reasonHeader.setText(getTranslation("SmsAuditLogging.Reason"));
        Grid.Column reason = grid.addColumn(SMSLogsAuditLogging::getReason)
                .setAutoWidth(true)
                .setHeader(reasonHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        reason.setKey("reason");
        reason.setSortProperty("reason");
        reason.setSortable(true).setResizable(true);

//        Header sentDateTimeHeader = new Header();
//        sentDateTimeHeader.addClassName("form-header");
//        sentDateTimeHeader.setText(getTranslation("SmsAuditLogging.SentDateTime"));
//        Grid.Column sentDateTime = grid.addColumn(smsLogsAuditLogging ->
//                smsLogsAuditLogging.getSentDateTime() != null ? UIUtils.getLocalDateTimeString(smsLogsAuditLogging.getSentDateTime()) : "NA")
//                .setAutoWidth(true)
//                .setHeader(sentDateTimeHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.START);
//        sentDateTime.setKey("sentDateTime");
//        sentDateTime.setSortProperty("sentDateTime");
//        sentDateTime.setSortable(true).setResizable(true);

        return grid;
    }


//    private Component createSendSMSIcon(SMSLogsAuditLogging entity) {
//        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.ENVELOPE);
//        UIUtils.setTextColor("var(--default-primary-color)", button);
//        button.addClickListener(event -> {
//            try {
//                String typeFilter = "RESEND_SMS";
//                String reason = "RESEND_SMS";
//                String searchText = entity.getId().toString();
//                RequestHandler requestHandler = new RequestHandler();
//                Logger.info("Sending SMS to mobile number : " + entity.getMobileNumber());
//                this.agentPortalWsEntity = requestHandler.resendSMSAndNotification(typeFilter,reason,searchText);
//                if (this.agentPortalWsEntity.getRespcode() != null && this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
//                    Logger.info("SMS has been sent successfully to mobile number : " + entity.getMobileNumber());
//                    presentSuccessfulNotification(getTranslation("SmsAuditLogging.SendSuccessful"));
//                } else {
//                    Logger.info("SMS send unsuccessful, response received : " + this.agentPortalWsEntity.getRespcode() + " " + this.agentPortalWsEntity.getRespcodedesc());
//                    presentUnsucessfulNotification((this.agentPortalWsEntity.getRespcode() != null ? this.agentPortalWsEntity.getRespcode() : "") + " " + (this.agentPortalWsEntity.getRespcodedesc()
//                            != null ? this.agentPortalWsEntity.getRespcodedesc() : "")
//
//                    );
//                }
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


    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(SmsAuditLoggingListView) \n");

            List<SMSLogsAuditLogging> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("SmsAuditLogging.MobileNumber"),
                    getTranslation("SmsAuditLogging.CustomerType"),
                    getTranslation("SmsAuditLogging.Category"),
                    getTranslation("SmsAuditLogging.Reason"),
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

            for (SMSLogsAuditLogging smsLogsAuditLogging : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(smsLogsAuditLogging.getMobileNumber() != null  ? smsLogsAuditLogging.getMobileNumber() : "NA");
                row.createCell(index++).setCellValue(smsLogsAuditLogging.getCustomerType() != null ? getTranslation(EnumCaptions.CustomerTypeEnum.valueOfKey(smsLogsAuditLogging.getCustomerType()).getName()) : "NA");
                row.createCell(index++).setCellValue(smsLogsAuditLogging.getCategory() != null ? smsLogsAuditLogging.getCategory() : "NA");
                row.createCell(index++).setCellValue(smsLogsAuditLogging.getReason() != null ? smsLogsAuditLogging.getReason() : "NA");
                row.createCell(index++).setCellValue(smsLogsAuditLogging.getUpdate_user() != null ?   smsLogsAuditLogging.getUpdate_user().getUsername() : "NA");
                row.createCell(index++).setCellValue(smsLogsAuditLogging.getUpdateDateTime() != null ? smsLogsAuditLogging.getUpdateDateTime() : "NA");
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
            Logger.error("Error in Downloading File(SmsAuditLoggingListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(SmsAuditLoggingListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(SmsAuditLoggingListView): \n" + ExceptionUtils.getStackTrace(e));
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


