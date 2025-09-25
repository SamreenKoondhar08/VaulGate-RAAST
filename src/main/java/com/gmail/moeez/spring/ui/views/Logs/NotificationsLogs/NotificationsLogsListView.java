package com.gmail.moeez.spring.ui.views.Logs.NotificationsLogs;

import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.NotificationsLogsImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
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
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Created by Dawood on 3/31/2020.
 */
@Route(value="notificationslogs", layout = MainLayout.class)
public class NotificationsLogsListView  extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
        protected MyLogger Logger = MyLogger.getLogger(NotificationsLogsListView.class);
        private Notification notification = new Notification();
        private NotificationsLogsSearchForm notificationsLogsSearchForm;

        @Autowired
        private NotificationsLogsImplementation notificationsLogsImplementation;
        @Autowired
        private MWCustomerImplementation mwCustomerImplementation;

        @Autowired
        private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

        private MZGrid mzGrid;
        private PaginatedGrid<NotificationsLogs> grid;

        private FlexBoxLayout flexBoxLayout;
        private Integer PageSize = 10;
        private DetailsDrawer detailsDrawer;
        private DetailsDrawerHeader detailsDrawerHeader;

        private Tabs tabs;
        private Tab details;
        private NotificationsLogs notificationsLogs;

        public NotificationsLogsListView(NotificationsLogsImplementation notificationsLogsImplementation
                                         ,MWCustomerImplementation mwCustomerImplementation
                                         ,SwitchMessageFieldsImplementation switchMessageFieldsImplementation){
            this.notificationsLogsImplementation = notificationsLogsImplementation;
            this.mwCustomerImplementation = mwCustomerImplementation;
            this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
        }


        @Override
        public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
            if(!UserSessionUtility.checkUserHasPermission(Access.VDN_NOTIFICATION_LOG_LIST)){
                beforeEnterEvent.forwardTo(Home.class);
                Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
            }
            SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
        }

        @Override
        protected void onAttach(AttachEvent attachEvent) {
            Logger.info("Notifications Logs Page Started \n");
            UI.getCurrent().getPage().setTitle(getTranslation("NotificationsLogs"));
            try {
                notification.setDuration(1000);
                notification.setPosition(Notification.Position.BOTTOM_START);
                this.mzGrid = new MZGrid();
                super.onAttach(attachEvent);
                createMainInstructions();
                secLog(UserAction.VIEW_PAGE, "Page Started");

            }catch(Exception e){
                Logger.error("Error in attaching view(" + NotificationsLogsListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
            }
        }

        @Override
        protected void onDetach(DetachEvent detachEvent) {
            try {
                super.onDetach(detachEvent);
            }catch(Exception e){
                Logger.error("Error in detaching view(" + NotificationsLogsListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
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
                    detailsDrawer.setContent(new NotificationsLogsSliderDetails(this.notificationsLogs,this.switchMessageFieldsImplementation));
                }
            });

            detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("NotificationsLogs"), this.tabs);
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
            this.notificationsLogsSearchForm.setMzGrid(this.mzGrid);
            flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
            flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
            flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
            return flexBoxLayout;
        }

        private Component createSearchForm() {
            this.notificationsLogsSearchForm = new NotificationsLogsSearchForm(this.notificationsLogsImplementation,this.mwCustomerImplementation);
            FlexBoxLayout content = new FlexBoxLayout(this.notificationsLogsSearchForm);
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

        private void showDetails(NotificationsLogs notificationsLogs) {
            detailsDrawer.setContent(new NotificationsLogsSliderDetails(notificationsLogs,this.switchMessageFieldsImplementation));
            /// Added by Hiba 17 Nov for logs
            log(notificationsLogs);
            ///
            detailsDrawer.show();
            secLog(UserAction.VIEW,notificationsLogs);
        }
    ////// Added by Hiba 17 Nov for logs
    public void log( NotificationsLogs entity){

        Logger.info("The NotificationsLogs Grid selected , Notification Category: "+entity.getCategory() + "\n");

    }
    /////

        private PaginatedGrid createGrid() {
            this.grid = new PaginatedGrid<>();
            this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

            this.grid.addItemClickListener(e -> {
                this.notificationsLogs = e.getItem();
                if(UserSessionUtility.checkUserHasPermission(Access.VDN_NOTIFICATION_LOG_VIEW)) {
                    setViewDetails(createDetailsDrawer());
                    showDetails(e.getItem());
                }
            });


            Header notificationHeader = new Header();
            notificationHeader.addClassName("form-header");
            notificationHeader.setText(getTranslation("NotificationsLogs.NotificationTitle"));
            Grid.Column notificationTitle = grid.addColumn(NotificationsLogs::getNotificationTitle)
                    .setAutoWidth(true)
                    .setHeader(notificationHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            notificationTitle.setKey("notificationTitle");
            notificationTitle.setSortProperty("notificationTitle");
            notificationTitle.setSortable(true).setResizable(true);

            Header SendMessageHeader = new Header();
            SendMessageHeader.addClassName("form-header");
            SendMessageHeader.setText(getTranslation("main.SendNotification"));
            Grid.Column SendMessage = this.grid.addColumn(new ComponentRenderer<>(this::createNotificationIcon))
                    .setAutoWidth(true)
                    .setHeader(SendMessageHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.CENTER);
            SendMessage.setWidth("100px");
            SendMessage.setKey("send").setResizable(true);
            SendMessage.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_NOTIFICATION_LOG_SENDNOTIFICATION));

            Header customerHeader = new Header();
            customerHeader.addClassName("form-header");
            customerHeader.setText(getTranslation("NotificationsLogs.Customer"));
            Grid.Column customer = grid.addColumn(notificationsLogs1 -> notificationsLogs1.getCustomer() != null ? notificationsLogs1.getCustomer().getFirstname()
                    + " " + (notificationsLogs1.getCustomer().getLastname() != null ? notificationsLogs1.getCustomer().getLastname() : "") : "")
                    .setAutoWidth(true)
                    .setHeader(customerHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            customer.setKey("customer");
            customer.setSortProperty("customer");
            customer.setSortable(true).setResizable(true);


            Header customerTypeHeader = new Header();
            customerTypeHeader.addClassName("form-header");
            customerTypeHeader.setText(getTranslation("NotificationsLogs.CustomerType"));
            Grid.Column customertype = grid.addColumn(NotificationsLogs::getCustomerType)
                    .setAutoWidth(true)
                    .setHeader(customerTypeHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            customertype.setKey("customerType");
            customertype.setSortProperty("customerType");
            customertype.setSortable(true).setResizable(true);

            Header categoryHeader = new Header();
            categoryHeader.addClassName("form-header");
            categoryHeader.setText(getTranslation("NotificationsLogs.Category"));
            Grid.Column category = grid.addColumn(NotificationsLogs::getCategory)
                    .setAutoWidth(true)
                    .setHeader(categoryHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            category.setKey("category");
            category.setSortProperty("category");
            category.setSortable(true).setResizable(true);

            Header reasonHeader = new Header();
            reasonHeader.addClassName("form-header");
            reasonHeader.setText(getTranslation("NotificationsLogs.Reason"));
            Grid.Column reason = grid.addColumn(NotificationsLogs::getReason)
                    .setAutoWidth(true)
                    .setHeader(reasonHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            reason.setKey("reason");
            reason.setSortProperty("reason");
            reason.setSortable(true).setResizable(true);

            Header sentDateTimeHeader = new Header();
            sentDateTimeHeader.addClassName("form-header");
            sentDateTimeHeader.setText(getTranslation("NotificationsLogs.SentDateTime"));

            Grid.Column sentDateTime = grid.addColumn(notificationsLogs1 ->
                    notificationsLogs1.getSentDateTime() != null ? UIUtils.getLocalDateTimeString(notificationsLogs1.getSentDateTime()) : "NA")
                    .setAutoWidth(true)
                    .setHeader(sentDateTimeHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.START);
            sentDateTime.setKey("sentDateTime");
            sentDateTime.setSortProperty("sentDateTime");
            sentDateTime.setSortable(true).setResizable(true);

            return grid;
        }

    AgentPortalWsEntity agentPortalWsEntity;
    private Component createNotificationIcon(NotificationsLogs entity) {
        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.ENVELOPE);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            try {
                String typeFilter = "RESEND_NOTIFICATION";
                String reason = "RESEND_NOTIFICATION";
                String searchText = entity.getId().toString();

                RequestHandler requestHandler = new RequestHandler();
                Logger.info("Sending Notification to mobile number : " + entity.getCustomer().getMobileNumber() + "\n");
                this.agentPortalWsEntity = requestHandler.resendSMSAndNotification(typeFilter,reason,searchText);
                if (this.agentPortalWsEntity.getRespcode() != null && this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
                    Logger.info("Notification has been sent successfully to mobile number : " + entity.getCustomer().getMobileNumber() + "\n");
                    presentSuccessfulNotification(getTranslation("NotificationsLogs.SendSuccessful"));
                } else {
                    Logger.info("Notification send unsuccessful, response received : " + this.agentPortalWsEntity.getRespcode() + " " + this.agentPortalWsEntity.getRespcodedesc() + "\n");
                    presentUnsucessfulNotification((this.agentPortalWsEntity.getRespcode() != null ? this.agentPortalWsEntity.getRespcode() : "") + " " + (this.agentPortalWsEntity.getRespcodedesc()
                            != null ? this.agentPortalWsEntity.getRespcodedesc() : ""));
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


    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(NotificationsLogsListView) \n");

            List<NotificationsLogs> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("NotificationsLogs.NotificationTitle"),
                    getTranslation("NotificationsLogs.Customer"),
                    getTranslation("NotificationsLogs.CustomerType"),
                    getTranslation("NotificationsLogs.Category"),
                    getTranslation("NotificationsLogs.Reason"),
                    getTranslation("NotificationsLogs.SentDateTime"),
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

            for (NotificationsLogs notificationsLogs : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(notificationsLogs.getNotificationTitle() != null  ? notificationsLogs.getNotificationTitle() : "NA");
                row.createCell(index++).setCellValue(notificationsLogs.getCustomer() != null ? notificationsLogs.getCustomer().getFirstname() + " " + (notificationsLogs.getCustomer().getLastname() != null ? notificationsLogs.getCustomer().getLastname() : "") : "");
                row.createCell(index++).setCellValue(notificationsLogs.getCustomerType() != null ? notificationsLogs.getCustomerType() : "NA");
                row.createCell(index++).setCellValue(notificationsLogs.getCategory() != null ? notificationsLogs.getCategory() : "NA");
                row.createCell(index++).setCellValue(notificationsLogs.getReason() != null ? notificationsLogs.getReason() : "NA");
                row.createCell(index++).setCellValue(notificationsLogs.getSentDateTime() != null ? UIUtils.getLocalDateTimeString(notificationsLogs.getSentDateTime()) : "NA");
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
            Logger.error("Error in Downloading File(NotificationsLogsListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(NotificationsLogsListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(NotificationsLogsListView): \n" + ExceptionUtils.getStackTrace(e));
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
