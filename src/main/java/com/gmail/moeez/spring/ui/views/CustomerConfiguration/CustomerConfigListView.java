package com.gmail.moeez.spring.ui.views.CustomerConfiguration;


import com.gmail.moeez.spring.Backend.Models.Customer.CustomerConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Customer.CustomerConfigImplementation;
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
 * Created by Fatima on 17/6/2025.
 */
@Route(value="customerconfig", layout = MainLayout.class)
public class CustomerConfigListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(CustomerConfigListView.class);
    private Notification notification = new Notification();
    private CustomerConfigSearchForm customerConfigSearchForm;

    @Autowired
    private CustomerConfigImplementation customerConfigImplementation;

    @Autowired
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    private ConfigurableFilterDataProvider<CustomerConfig, Void, CustomerConfigFilter> dp;
    private MZGrid mzGrid;
    private PaginatedGrid<CustomerConfig> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;

    private Tabs tabs;
    private Tab AddRecord;
    private Tab edit;
    private Tab details;
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;
    private CustomerConfig selectedCustomerConfig;

    public CustomerConfigListView(CustomerConfigImplementation customerConfigImplementation){
        this.customerConfigImplementation = customerConfigImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_CONFIG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("SMS Config Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("CustomerConfig"));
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
            Logger.error("Error in attaching view(" + CustomerConfigListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + CustomerConfigListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();

        return appBar;
    }
    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.customerConfigSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.customerConfigSearchForm = new CustomerConfigSearchForm(this.customerConfigImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.customerConfigSearchForm);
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

    private void showDetails(CustomerConfig customerConfig) {
//        detailsDrawer.setContent(new CustomerConfigSliderDetails(customerConfig,this.switchMessageFieldsImplementation));
        /// Added by Hiba 17 Nov for logs
        log(customerConfig);
        ///
        secLog(UserAction.VIEW,customerConfig);
    }   ////// Added by Hiba 17 Nov for logs
    public void log(CustomerConfig entity){

        Logger.info("The SMS Configuration Grid selected , Category: "+entity.getCategory() + "\n");
    }
    /////

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedCustomerConfig = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_VIEW)) {
                showDetails(e.getItem());

            }
        });


        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("CustomerConfig.CustomerType"));
        Grid.Column customer = grid.addColumn(customerConfig -> customerConfig.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(customerConfig.getCustomerType()) : "NA")
                .setAutoWidth(true)
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customer.setKey("customerType");
        customer.setSortProperty("customerType");
        customer.setSortable(true).setResizable(true);

        Header categoryHeader = new Header();
        categoryHeader.addClassName("form-header");
        categoryHeader.setText(getTranslation("CustomerConfig.Category"));
        Grid.Column category = grid.addColumn(customerConfig -> customerConfig.getCategory() != null ? customerConfig.getCategory() : "NA")
                .setAutoWidth(true)
                .setHeader(categoryHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        category.setKey("category");
        category.setSortProperty("category");
        category.setSortable(true).setResizable(true);


        Header mobileNumberHeader = new Header();
        mobileNumberHeader.addClassName("form-header");
        mobileNumberHeader.setText(getTranslation("CustomerConfig.MobileNumber"));
        Grid.Column mobileNumber = grid.addColumn(CustomerConfig::getMobileNumber)
                .setAutoWidth(true)
                .setHeader(mobileNumberHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        mobileNumber.setKey("mobileNumber");
        mobileNumber.setSortProperty("mobileNumber");
        mobileNumber.setSortable(true).setResizable(true);


        Header customerIdHeader = new Header();
        customerIdHeader.addClassName("form-header");
        customerIdHeader.setText(getTranslation("CustomerConfig.CustomerId"));
        Grid.Column customerId = grid.addColumn(CustomerConfig::getCustomerId)
                .setAutoWidth(true)
                .setHeader(customerIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customerId.setKey("customerId");
        customerId.setSortProperty("customerId");
        customerId.setSortable(true).setResizable(true);


//        Header customerNameHeader = new Header();
//        customerNameHeader.addClassName("form-header");
//        customerNameHeader.setText(getTranslation("CustomerConfig.CustomerName"));
//        Grid.Column customerName = grid.addColumn(customerConfig ->
//                        customerConfig.getCustomerId() != null ?
//                                (customerConfig.getCustomerId().getFirstname() + " " +
//                                        (customerConfig.getCustomerId().getLastname() != null ? customerConfig.getCustomerId().getLastname() : "")) : "NA")
//                .setAutoWidth(true)
//                .setHeader(customerNameHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.START);
//        customerName.setKey("customerName");
//        customerName.setSortProperty("customerNameId");
//        customerName.setSortable(true).setResizable(true);
//


        Header deviceIdHeader = new Header();
        deviceIdHeader.addClassName("form-header");
        deviceIdHeader.setText(getTranslation("CustomerConfig.DeviceId"));
        Grid.Column deviceId = grid.addColumn(CustomerConfig::getDeviceId)
                .setAutoWidth(true)
                .setHeader(deviceIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        deviceId.setKey("deviceId");
        deviceId.setSortProperty("deviceId");
        deviceId.setSortable(true).setResizable(true);



        Header failLoginAttemptsHeader = new Header();
        failLoginAttemptsHeader.addClassName("form-header");
            failLoginAttemptsHeader.setText(getTranslation("CustomerConfig.FailLoginAttempts"));
        Grid.Column failLoginAttempts = grid.addColumn(CustomerConfig::getFailLoginAttempts)
                .setAutoWidth(true)
                .setHeader(failLoginAttemptsHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        failLoginAttempts.setKey("failLoginAttempts");
        failLoginAttempts.setSortProperty("failLoginAttempts");
        failLoginAttempts.setSortable(true).setResizable(true);


        return grid;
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
            Logger.info("Making Excel File For Download Grid(CustomerConfigListView) \n");

            List<CustomerConfig> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet(getTranslation("CustomerConfig"));
            String[] columns = {
                    getTranslation("CustomerConfig.CustomerType"),
                    getTranslation("CustomerConfig.Category"),
                    getTranslation("CustomerConfig.MobileNumber"),
                    getTranslation("CustomerConfig.CustomerId"),
                    getTranslation("CustomerConfig.DeviceId"),
                    getTranslation("CustomerConfig.FailLoginAttempts"),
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

            for (CustomerConfig customerConfig : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(customerConfig.getCustomerType() != null ? getTranslation(EnumCaptions.CustomerTypeEnum.valueOfKey(customerConfig.getCustomerType()).getName()) : "NA");
                row.createCell(index++).setCellValue(customerConfig.getCategory() != null ? customerConfig.getCategory() : "NA");
                row.createCell(index++).setCellValue(customerConfig.getMobileNumber() != null ? customerConfig.getMobileNumber() : "NA");
                row.createCell(index++).setCellValue(customerConfig.getCustomerId() != null ? customerConfig.getCustomerId() : "NA");
                row.createCell(index++).setCellValue(customerConfig.getDeviceId() != null ? customerConfig.getDeviceId() : "NA");
                row.createCell(index++).setCellValue(customerConfig.getFailLoginAttempts() != null ? customerConfig.getFailLoginAttempts() : "NA");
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
            Logger.error("Error in Downloading File(CustomerConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(CustomerConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(CustomerConfigListView): \n" + ExceptionUtils.getStackTrace(e));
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
