package com.gmail.moeez.spring.ui.views.SMSConfiguration;

import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.NotificationsConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.NotificationsConfig.NotificationsConfigAddEditForm;
import com.gmail.moeez.spring.ui.views.NotificationsConfig.NotificationsConfigSearchForm;
import com.gmail.moeez.spring.ui.views.NotificationsConfig.NotificationsConfigSliderDetails;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.TabsVariant;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.Query;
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
 * Created by Dawood on 4/2/2020.
 */
@Route(value="smsconfig", layout = MainLayout.class)
public class SMSConfigListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(SMSConfigListView.class);
    private Notification notification = new Notification();
    private SMSConfigSearchForm smsConfigSearchForm;

    @Autowired
    private SmsConfigImplementation smsConfigImplementation;

    @Autowired
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    private ConfigurableFilterDataProvider<SMSConfig, Void, SMSConfigFilter> dp;
    private MZGrid mzGrid;
    private PaginatedGrid<SMSConfig> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab AddRecord;
    private Tab edit;
    private Tab details;
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;
    private SMSConfig selectedSmsConfig;

    public SMSConfigListView(SmsConfigImplementation smsConfigImplementation){
        this.smsConfigImplementation = smsConfigImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("SMS Config Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("SmsConfig"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
//            e.printStackTrace();
            Logger.error("Error in attaching view(" + SMSConfigListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + SMSConfigListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();

        Button AddRecord = UIUtils.createSmallButton("Add SMS Config");
        AddRecord.setWidth("250");
        AddRecord.addClassName("custom-primary-button");

        AddRecord.addClassName("list-item");
        AddRecord.setDisableOnClick(true);
        AddRecord.addClickListener(e -> {
            Logger.info("The SMSConfigAddEditForm started \n");
            showAddRecord();
            AddRecord.setEnabled(true);

        });

        AddRecordBox = new FlexBoxLayout(AddRecord);
        AddRecordBox.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        AddRecordBox.setAlignItems(FlexComponent.Alignment.BASELINE);
        AddRecordBox.setPadding(Horizontal.RESPONSIVE_L, Bottom.XS);
        AddRecord.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_CREATE));

        appBar.addComponentAtIndex(1, AddRecordBox);
        return appBar;
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.edit = new Tab(getTranslation("main.Edit"));
        this.edit.addClassNames("tab-bar__heading");
        this.edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_EDIT));

        this.tabs = new Tabs(this.details, this.edit);

//		this.tabs.addClassName("tab-bar__heading");

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                detailsDrawer.setContent(new SMSConfigSliderDetails(this.selectedSmsConfig,this.switchMessageFieldsImplementation));
//                this.detailsDrawer.setVisible(true);   //1
//                this.detailsDrawer.setWidth("400px"); //2
            } else if (selectedTab.equals(edit)) {
//                this.detailsDrawer.setSizeFull(); //3
//                this.detailsDrawer.setVisible(true); //4
                SMSConfigAddEditForm smsConfigAddEditForm = new SMSConfigAddEditForm(
                        this.selectedSmsConfig,this.smsConfigImplementation,this.switchMessageFieldsImplementation);
                smsConfigAddEditForm.setDp(this.smsConfigSearchForm.getDp());
                smsConfigAddEditForm.setDetailsDrawer(this.detailsDrawer);
                detailsDrawer.setContent(smsConfigAddEditForm);
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("SmsConfig"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
//            this.detailsDrawer.setVisible(false); //5
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };


//    private Component showEditRecord(SMSConfig smsConfig) {
//        this.details.setVisible(true);
//        this.AddRecord.setVisible(true);
//        this.AddRecord.setLabel(getTranslation("main.Edit"));
//        detailsDrawer.show();
////        //Make detail drawer object
//        return new SMSConfigAddEditForm(
//                smsConfig
//                , this.smsConfigImplementation
//                , this.switchMessageFieldsImplementation
//                , this.detailsDrawer
//        );
//    }
//
//    private void showAddRecord() {
////        Make detail drawer object
//        detailsDrawer.setContent(new SMSConfigAddEditForm(new SMSConfig(), this.smsConfigImplementation,
//                this.switchMessageFieldsImplementation
//                ,this.detailsDrawer));
//        this.details.setVisible(false);
//        this.AddRecord.setVisible(true);
//        this.AddRecord.setLabel(getTranslation("NotificationsConfig"));
//        detailsDrawer.show();
//    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.smsConfigSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.smsConfigSearchForm = new SMSConfigSearchForm(this.smsConfigImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.smsConfigSearchForm);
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

    private void showDetails(SMSConfig smsConfig) {
        detailsDrawer.setContent(new SMSConfigSliderDetails(smsConfig,this.switchMessageFieldsImplementation));
        /// Added by Hiba 17 Nov for logs
        log(smsConfig);
        ///
        detailsDrawer.show();
        secLog(UserAction.VIEW,smsConfig);
    }   ////// Added by Hiba 17 Nov for logs
    public void log(SMSConfig entity){

        Logger.info("The SMS Configuration Grid selected , Category: "+entity.getCategory() + "\n");
    }
    /////

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedSmsConfig = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());

            }
        });


        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("SmsConfig.CustomerType"));
        Grid.Column customer = grid.addColumn(smsConfig -> smsConfig.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(smsConfig.getCustomerType()) : "NA")
                .setAutoWidth(true)
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customer.setKey("customerType");
        customer.setSortProperty("customerType");
        customer.setSortable(true).setResizable(true);

        Header categoryHeader = new Header();
        categoryHeader.addClassName("form-header");
        categoryHeader.setText(getTranslation("SmsConfig.Category"));
        Grid.Column category = grid.addColumn(smsConfig -> smsConfig.getCategory() != null ? smsConfig.getCategory() : "NA")
                .setAutoWidth(true)
                .setHeader(categoryHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        category.setKey("category");
        category.setSortProperty("category");
        category.setSortable(true).setResizable(true);


        Header reasonHeader = new Header();
        reasonHeader.addClassName("form-header");
        reasonHeader.setText(getTranslation("SmsConfig.Reason"));
        Grid.Column reason = grid.addColumn(SMSConfig::getReason)
                .setAutoWidth(true)
                .setHeader(reasonHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        reason.setKey("reason");
        reason.setSortProperty("reason");
        reason.setSortable(true).setResizable(true);

        Header englishMessage = new Header();
        englishMessage.addClassName("form-header");
        englishMessage.setText(getTranslation("SmsConfig.EnglishMessage"));
        Grid.Column message = grid.addColumn(smsConfig -> smsConfig.getEngMessage() != null ? setMessageBody(smsConfig.getEngMessage(),smsConfig.getFields()) : "NA")
                .setAutoWidth(true)
                .setHeader(englishMessage)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        message.setKey("engMessage");
        message.setSortProperty("engMessage");
        message.setSortable(true).setResizable(true);
//
//        Header frenchMessageHeader = new Header();
//        frenchMessageHeader.addClassName("form-header");
//        frenchMessageHeader.setText(getTranslation("SmsConfig.FrenchMessage"));
//        Grid.Column frenchMessage = grid.addColumn(smsConfig -> smsConfig.getFraMessage() != null ? setMessageBody(smsConfig.getFraMessage(),smsConfig.getFields()) : "NA")
//                .setAutoWidth(true)
//                .setHeader(frenchMessageHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.START);
//        frenchMessage.setKey("fraMessage");
//        frenchMessage.setSortProperty("fraMessage");
//        frenchMessage.setSortable(true).setResizable(true);

        return grid;
    }


    private void showAddRecord(){
//        this.detailsDrawer.setSizeFull(); //6
//        this.detailsDrawer.setVisible(true); //7
        SMSConfigAddEditForm smsConfigAddEditForm = new SMSConfigAddEditForm(
                new SMSConfig(), this.smsConfigImplementation,this.switchMessageFieldsImplementation);
        smsConfigAddEditForm.setDp(this.smsConfigSearchForm.getDp());
        smsConfigAddEditForm.setDetailsDrawer(this.detailsDrawer);

        this.details.setVisible(false);
        this.edit.setLabel(getTranslation("SmsConfig"));
        detailsDrawer.setContent(smsConfigAddEditForm);
        detailsDrawer.show();
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private String setMessageBody(String body, String fieldCodes) {
        StringBuilder messageBody = new StringBuilder(body != null ? body : "");
        String[] fields = null;
        int iterator = 0;
        if(fieldCodes != null && !fieldCodes.equals("")) {
            fields = fieldCodes.split(",");
            for (int initializer = 0; initializer < messageBody.length(); initializer++) {
                if (messageBody.charAt(initializer) == '%') {
                    messageBody.replace(initializer, initializer + 1, " " + (this.switchMessageFieldsImplementation.
                            findByFieldCode(fields[iterator]) != null ? this.switchMessageFieldsImplementation.
                            findByFieldCode(fields[iterator]).getFieldName().toString() : "") + " ");
                    iterator = iterator != fields.length - 1 ? iterator + 1 : 0;
                }
            }
        }
        return messageBody.toString();
    }


    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(SmsConfigListView) \n");

            List<SMSConfig> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("SmsConfig.CustomerType"),
                    getTranslation("SmsConfig.Category"),
                    getTranslation("SmsConfig.Reason"),
                    getTranslation("SmsConfig.EnglishMessage"),
//                    getTranslation("SmsConfig.FrenchMessage"),
                    getTranslation("SmsConfig.DestinationEnglishMessage"),
//                    getTranslation("SmsConfig.DestinationFrenchMessage"),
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

            for (SMSConfig smsConfig : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(smsConfig.getCustomerType() != null ? getTranslation(EnumCaptions.CustomerTypeEnum.valueOfKey(smsConfig.getCustomerType()).getName()) : "NA");
                row.createCell(index++).setCellValue(smsConfig.getCategory() != null ? smsConfig.getCategory() : "NA");
                row.createCell(index++).setCellValue(smsConfig.getReason() != null ? smsConfig.getReason() : "NA");
                row.createCell(index++).setCellValue(smsConfig.getEngMessage() != null ? setMessageBody(smsConfig.getEngMessage(),smsConfig.getFields()) : "NA");
//                row.createCell(index++).setCellValue(smsConfig.getFraMessage() != null ? setMessageBody(smsConfig.getFraMessage(),smsConfig.getFields()) : "NA");
                row.createCell(index++).setCellValue(smsConfig.getDestEngMesage() != null ? setMessageBody(smsConfig.getDestEngMesage(),smsConfig.getDestFields()) : "NA");
//                row.createCell(index++).setCellValue(smsConfig.getDestFraMessage() != null ? setMessageBody(smsConfig.getDestFraMessage(),smsConfig.getDestFields()) : "NA");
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
            Logger.error("Error in Downloading File(SmsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(SmsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(SmsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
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
