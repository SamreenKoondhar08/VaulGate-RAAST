package com.gmail.moeez.spring.ui.views.CustomerNotificationsConfig;

import com.gmail.moeez.spring.Backend.Models.Notifications.CustomerNotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.CustomerNotificationsConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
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
@Route(value="customernotificationsconfig", layout = MainLayout.class)
public class CustomerNotificationsConfigListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(CustomerNotificationsConfigListView.class);

    private Notification notification = new Notification();
    private CustomerNotificationsConfigSearchForm customerNotificationsConfigSearchForm;

    @Autowired
    private CustomerNotificationsConfigImplementation customerNotificationsConfigImplementation;

    @Autowired
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<CustomerNotificationsConfig> grid;
    private ConfigurableFilterDataProvider<CustomerNotificationsConfig,Void,CustomerNotificationsConfigFilter> dp;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab AddRecord;
    private Tab details;
    private Tab edit;
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;
    private CustomerNotificationsConfig selectedNotificationsConfig;

    public CustomerNotificationsConfigListView(CustomerNotificationsConfigImplementation customerNotificationsConfigImplementation){
        this.customerNotificationsConfigImplementation = customerNotificationsConfigImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_NOTIFICATIONS_CONFIG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Notifications Config Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("CustomerNotificationsConfig"));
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
            Logger.error("Error in attaching view(" + CustomerNotificationsConfigListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + CustomerNotificationsConfigListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();
        Button AddRecord = UIUtils.createSmallButton("Add Notifications Config");
        AddRecord.setWidth("250");
        AddRecord.addClassName("custom-primary-button");
        AddRecord.addClassName("list-item");
        AddRecord.addClickListener(e -> {
            Logger.info("The CustomerNotificationAddEditForm Started \n");
            showAddRecord();
        });

        AddRecordBox = new FlexBoxLayout(AddRecord);
        AddRecordBox.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        AddRecordBox.setAlignItems(FlexComponent.Alignment.BASELINE);
        AddRecordBox.setPadding(Horizontal.RESPONSIVE_L, Bottom.XS);
        AddRecord.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_NOTIFICATIONS_CONFIG_CREATE));

        appBar.addComponentAtIndex(1, AddRecordBox);
        return appBar;
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.edit = new Tab(getTranslation("main.Edit"));
        this.edit.addClassNames("tab-bar__heading");
        this.edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_NOTIFICATIONS_CONFIG_EDIT));

        this.tabs = new Tabs(this.details, this.edit);

//		this.tabs.addClassName("tab-bar__heading");

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                detailsDrawer.setContent(new CustomerNotificationsConfigSliderDetails(this.selectedNotificationsConfig,this.switchMessageFieldsImplementation));
//                this.detailsDrawer.setVisible(true);   //1
//                this.detailsDrawer.setWidth("400px"); //2
            } else if (selectedTab.equals(edit)) {
//                this.detailsDrawer.setSizeFull(); //3
//                this.detailsDrawer.setVisible(true); //4
                CustomerNotificationsAddEditForm customerNotificationsAddEditForm = new CustomerNotificationsAddEditForm(
                        this.selectedNotificationsConfig,this.customerNotificationsConfigImplementation,this.switchMessageFieldsImplementation
                );
                customerNotificationsAddEditForm.setDp(this.customerNotificationsConfigSearchForm.getDp());
                customerNotificationsAddEditForm.setDetailsDrawer(this.detailsDrawer);
                detailsDrawer.setContent(customerNotificationsAddEditForm);
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("CustomerNotificationsConfig"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
//            this.detailsDrawer.setVisible(false); //5
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

//
//    private Component showEditRecord(CustomerNotificationsConfig customerNotificationsConfig) {
//        this.details.setVisible(true);
//        this.AddRecord.setVisible(true);
//        this.AddRecord.setLabel(getTranslation("main.Edit"));
//        detailsDrawer.show();
////        //Make detail drawer object
//        return new CustomerNotificationsAddEditForm(
//                customerNotificationsConfig
//                , this.customerNotificationsConfigImplementation
//                , this.switchMessageFieldsImplementation
//                , this.detailsDrawer
//        );
//    }

//    private void showAddRecord() {
////        Make detail drawer object
//        detailsDrawer.setContent(new CustomerNotificationsAddEditForm(new CustomerNotificationsConfig(), this.customerNotificationsConfigImplementation,
//                this.switchMessageFieldsImplementation
//                ,this.detailsDrawer));
//        this.details.setVisible(false);
//        this.AddRecord.setVisible(true);
//        this.AddRecord.setLabel(getTranslation("CustomerNotificationsConfig"));
//        detailsDrawer.show();
//    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.customerNotificationsConfigSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.customerNotificationsConfigSearchForm = new CustomerNotificationsConfigSearchForm(this.customerNotificationsConfigImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.customerNotificationsConfigSearchForm);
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

    private void showDetails(CustomerNotificationsConfig customerNotificationsConfig) {
        detailsDrawer.setContent(new CustomerNotificationsConfigSliderDetails(customerNotificationsConfig,this.switchMessageFieldsImplementation));
        /// Added by Hiba 17 Nov for logs
        log(customerNotificationsConfig);
        ///
        detailsDrawer.show();
        secLog(UserAction.VIEW,customerNotificationsConfig);
    }

    ////// Added by Hiba 17 Nov for logs
    public void log(CustomerNotificationsConfig entity){

        Logger.info("The CustomerNotificationsConfig Grid selected , Title: "+entity.getEngTitle()+ "\n");
    }
    /////

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedNotificationsConfig = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_NOTIFICATIONS_CONFIG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());
            }
        });


        Header titleHeader = new Header();
        titleHeader.addClassName("form-header");
        titleHeader.setText(getTranslation("CustomerNotificationsConfig.EnglishTitle"));
        Grid.Column title = grid.addColumn(CustomerNotificationsConfig::getEngTitle)
                .setAutoWidth(true)
                .setHeader(titleHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        title.setKey("engTitle");
        title.setSortProperty("engTitle");
        title.setSortable(true).setResizable(true);

        Header frenchtitleHeader = new Header();
        frenchtitleHeader.addClassName("form-header");
        frenchtitleHeader.setText(getTranslation("CustomerNotificationsConfig.FrenchTitle"));
        Grid.Column frenchtitle = grid.addColumn(CustomerNotificationsConfig::getFraTitle)
                .setAutoWidth(true)
                .setHeader(frenchtitleHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        frenchtitle.setKey("fraTitle");
        frenchtitle.setSortProperty("fraTitle");
        frenchtitle.setSortable(true).setResizable(true);

        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("CustomerNotificationsConfig.CustomerType"));
        Grid.Column customer = grid.addColumn(entity -> entity.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(entity.getCustomerType()) : "NA")
                .setAutoWidth(true)
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customer.setKey("customerType");
        customer.setSortProperty("customerType");
        customer.setSortable(true).setResizable(true);

        Header categoryHeader = new Header();
        categoryHeader.addClassName("form-header");
        categoryHeader.setText(getTranslation("CustomerNotificationsConfig.Category"));
        Grid.Column category = grid.addColumn(entity -> entity.getCategory() != null ? entity.getCategory() : "NA")
                .setAutoWidth(true)
                .setHeader(categoryHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        category.setKey("category");
        category.setSortProperty("category");
        category.setSortable(true).setResizable(true);


        Header reasonHeader = new Header();
        reasonHeader.addClassName("form-header");
        reasonHeader.setText(getTranslation("CustomerNotificationsConfig.Reason"));
        Grid.Column reason = grid.addColumn(CustomerNotificationsConfig::getReason)
                .setAutoWidth(true)
                .setHeader(reasonHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        reason.setKey("reason");
        reason.setSortProperty("reason");
        reason.setSortable(true).setResizable(true);

        return grid;
    }

    private void showAddRecord(){
//        this.detailsDrawer.setSizeFull(); //6
//        this.detailsDrawer.setVisible(true); //7
        CustomerNotificationsAddEditForm customerNotificationsAddEditForm = new CustomerNotificationsAddEditForm(
                new CustomerNotificationsConfig(), this.customerNotificationsConfigImplementation, this.switchMessageFieldsImplementation);
        customerNotificationsAddEditForm.setDp(this.customerNotificationsConfigSearchForm.getDp());
        customerNotificationsAddEditForm.setDetailsDrawer(this.detailsDrawer);

        this.details.setVisible(false);
        this.edit.setLabel(getTranslation("CustomerNotificationsConfig"));
        detailsDrawer.setContent(customerNotificationsAddEditForm);
        detailsDrawer.show();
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

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(CustomerNotificationsConfigListView) \n");

            List<CustomerNotificationsConfig> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("CustomerNotificationsConfig.EnglishTitle"),
                    getTranslation("CustomerNotificationsConfig.FrenchTitle"),
                    getTranslation("CustomerNotificationsConfig.CustomerType"),
                    getTranslation("CustomerNotificationsConfig.Category"),
                    getTranslation("CustomerNotificationsConfig.Reason"),
                    getTranslation("CustomerNotificationsConfig.EnglishMessage"),
                    getTranslation("CustomerNotificationsConfig.FrenchMessage"),
                    getTranslation("CustomerNotificationsConfig.DestEnglishTitle"),
                    getTranslation("CustomerNotificationsConfig.DestFrenchTitle"),
                    getTranslation("CustomerNotificationsConfig.DestEnglishMessage"),
                    getTranslation("CustomerNotificationsConfig.DestFrenchMessage"),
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

            for (CustomerNotificationsConfig customerNotificationsConfig : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(customerNotificationsConfig.getEngTitle() != null  ? customerNotificationsConfig.getEngTitle() : "NA");
                row.createCell(index++).setCellValue(customerNotificationsConfig.getFraTitle() != null  ? customerNotificationsConfig.getFraTitle() : "NA");
                row.createCell(index++).setCellValue(customerNotificationsConfig.getCustomerType() != null  ? customerNotificationsConfig.getCustomerType() : "NA");
                row.createCell(index++).setCellValue(customerNotificationsConfig.getCategory() != null  ? customerNotificationsConfig.getCategory() : "NA");
                row.createCell(index++).setCellValue(customerNotificationsConfig.getReason() != null ? customerNotificationsConfig.getReason() : "NA");
                row.createCell(index++).setCellValue(customerNotificationsConfig.getEngBody() != null ? setMessageBody(customerNotificationsConfig.getEngBody(),customerNotificationsConfig.getFields()) : "NA");
                row.createCell(index++).setCellValue(customerNotificationsConfig.getFraBody() != null ? setMessageBody(customerNotificationsConfig.getFraBody(),customerNotificationsConfig.getFields()): "NA");
                row.createCell(index++).setCellValue(customerNotificationsConfig.getDestEngTitle() != null  ? customerNotificationsConfig.getDestEngTitle() : "NA");
                row.createCell(index++).setCellValue(customerNotificationsConfig.getDestFraTitle() != null  ? customerNotificationsConfig.getDestFraTitle() : "NA");
                row.createCell(index++).setCellValue(customerNotificationsConfig.getDestEngBody() != null ? setMessageBody(customerNotificationsConfig.getDestEngBody(),customerNotificationsConfig.getDestFields()) : "NA");
                row.createCell(index++).setCellValue(customerNotificationsConfig.getDestFraBody() != null ? setMessageBody(customerNotificationsConfig.getDestFraBody(),customerNotificationsConfig.getDestFields()): "NA");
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
            Logger.error("Error in Downloading File(CustomerNotificationsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(CustomerNotificationsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(CustomerNotificationsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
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
