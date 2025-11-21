package com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindChecker;


import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerActivityLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.DeviceBindRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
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
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindSearchForm;
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindSliderDetails;
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceEnabledForm;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MWCustomer.MWCustomerFilter;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.KeyNotifier;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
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

@Route(value = "devicebindchecker", layout = MainLayout.class)
public class DeviceBindCheckerView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(this.getClass());
    private Notification notification = new Notification();

    @Autowired
    private MWCustomerImplementation mwCustomerImplementation;

    @Autowired
    private DeviceBindRepositoryImplementation deviceBindRepositoryImplementation;

    @Autowired
    private CMSCustomerImplementation cmsCustomerImplementation;

    @Autowired
    private UserRepositoryImplementation userRepositoryImplementation;


    @Autowired
    private CMSCustomerActivityLoggingImplementation cmsCustomerActivityLoggingImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<DeviceBindMakerCheckerHistory> grid;

    public CMSCustomer cu;
    private FlexBoxLayout flexBoxLayout;
    private MWCustomerFilter filter;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private DeviceBindMakerCheckerHistory selectedCmsCustomer;
    private DeviceBindCheckerSearchForm searchForm;

    public DeviceBindCheckerView(MWCustomerImplementation mwCustomerImplementation, DeviceBindRepositoryImplementation deviceBindRepositoryImplementation) {
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.deviceBindRepositoryImplementation =deviceBindRepositoryImplementation;
    }
//    public DeviceBindListView(DeviceBindRepositoryImplementation deviceBindRepositoryImplementation) {
//        this.deviceBindRepositoryImplementation = deviceBindRepositoryImplementation;
//    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if (!UserSessionUtility.checkUserHasPermission(Access.VDN_RAAST_ACCESS_TOKEN_SESSION)) {
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000, Notification.Position.BOTTOM_END);
        }

        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        UI.getCurrent().getPage().setTitle(getTranslation("main.MWCustomer"));
        try {
            Logger.info("CustomerList page started \n");

            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.filter = new MWCustomerFilter();
            this.mzGrid = new MZGrid();

            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");
        } catch (Exception e) {
            Logger.error("Error in attaching view: \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private void createMainInstructions() {
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);
        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("TransactionLog.Details"));
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    }

    ;

//    private void showDetails(DeviceBindMakerCheckerHistory cmsCustomer) {
//        if (cmsCustomer != null) {
////        Make detail drawer object
//            detailsDrawer.setContent(new DeviceBindSliderDetails(cmsCustomer));
//            /// Added by Hiba 17 Nov for logs
//            log(cmsCustomer);
//            ///
//            detailsDrawer.show();
//            secLog(UserAction.VIEW, cmsCustomer);
//        }
//    }

    ////// Added by Hiba 17 Nov for logs
    public void log(DeviceBindMakerCheckerHistory entity) {

        Logger.info("The Customer Grid selected , mobile number: " + entity.getMobileNo() + "\n");

    }
    /////


    private Component createContent() {
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.searchForm.setMzGrid(this.mzGrid);

        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.searchForm = new DeviceBindCheckerSearchForm(this.deviceBindRepositoryImplementation);
        FlexBoxLayout content = new FlexBoxLayout(this.searchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid() {
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
//        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
//            makeExcelFile();
//        this.mzGrid.DownloadExcelFileButton.setEnabled(true);
//        });

        return this.mzGrid;
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedCmsCustomer = e.getItem();

//            if (UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUSTOMER_VIEW)) {
//                showDetails(e.getItem());
//            }
        });

        Header customerIdHeader = new Header();
        customerIdHeader.addClassName("form-header");
        customerIdHeader.setText(getTranslation("MWCustomer.customerId"));
        Grid.Column customerId = this.grid.addColumn(DeviceBindMakerCheckerHistory::getCustomerID)
                .setAutoWidth(true)
                .setFrozen(true)
                .setHeader(customerIdHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        customerId.setWidth("100px");
        customerId.setKey("customerId").setSortProperty("customerId").setSortable(true).setResizable(true);

        Header mobileNumberHeader = new Header();
        mobileNumberHeader.addClassName("form-header");
        mobileNumberHeader.setText(getTranslation("MWCustomer.mobileNumber"));
        Grid.Column mobileNumber = grid.addColumn(DeviceBindMakerCheckerHistory::getMobileNo)
                .setAutoWidth(true)
                .setHeader(mobileNumberHeader)
                .setFlexGrow(0)
                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        mobileNumber.setKey("MobileNumber").setSortProperty("MobileNumber").setSortable(true).setResizable(true);

        Header reasonHeader = new Header();
        reasonHeader.addClassName("form-header");
        reasonHeader.setText(getTranslation("MWCustomer.Reason"));
        Grid.Column reason = grid.addColumn(DeviceBindMakerCheckerHistory::getReason )
                .setAutoWidth(true)
                .setHeader(reasonHeader)
                .setFlexGrow(0)
                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        reason.setKey("reason").setSortProperty("reason").setSortable(true).setResizable(true);

        Header bindCheckHeader = new Header();
        bindCheckHeader.addClassName("form-header");
        bindCheckHeader.setText(getTranslation("DeviceBind.BindStatus"));
        Grid.Column bindCheck = grid.addColumn(DeviceBindMakerCheckerHistory::getDeviceBindCheck )
                .setAutoWidth(true)
                .setHeader(bindCheckHeader)
                .setFlexGrow(0)
                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        bindCheck.setKey("bindCheck").setSortProperty("bindCheck").setSortable(true).setResizable(true);

        Header makerHeader = new Header();
        makerHeader.addClassName("form-header");
        makerHeader.setText(getTranslation("TransactionLog.makerUser"));
        Grid.Column maker = grid.addColumn(DeviceBindMakerCheckerHistory::getMakerusername )
                .setAutoWidth(true)
                .setHeader(makerHeader)
                .setFlexGrow(0)
                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        maker.setKey("maker").setSortProperty("maker").setSortable(true).setResizable(true);

//        Header editIconHeader = new Header();
//        editIconHeader.addClassName("form-header");
//        editIconHeader.setText(getTranslation("main.Enable/Disable"));
//        Grid.Column editIcon = this.grid.addColumn(new ComponentRenderer<>(this::showEditViewIcon))
//                .setAutoWidth(true)
//                .setHeader(editIconHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        editIcon.setWidth("100px");
//        editIcon.setKey("editIcon").setResizable(true);
//        editIcon.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUSTOMER_STATUS));
////////////////////////////////////////  1/12/22/////

        Header deviceBindHeader = new Header();
        deviceBindHeader.addClassName("form-header");
        deviceBindHeader.setText(getTranslation("main.Enable/Disable"));
        Grid.Column deviceBind = this.grid.addColumn(new ComponentRenderer<>(this::showEditViewIcon))
                .setAutoWidth(true)
                .setHeader(deviceBindHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        deviceBind.setWidth("100px");
        deviceBind.setKey("editIcon").setResizable(true);
        deviceBind.setVisible(true);
//        Header securityIconHeader = new Header();
//        securityIconHeader.addClassName("form-header");
//        securityIconHeader.setText(getTranslation("main.SecurityQuestion"));
//        Grid.Column securityIcon = this.grid.addColumn(new ComponentRenderer<>(this::showSecurityIcon))
//                .setAutoWidth(true)
//                .setHeader(securityIconHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        securityIcon.setWidth("100px");
//        securityIcon.setKey("securityIcon").setResizable(true);
//        securityIcon.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUSTOMER_STATUS));

///////////////////////////////////// 1/12/22/////////


//        Header statusHeader = new Header();
//        statusHeader.addClassName("form-header");
//        statusHeader.setText(getTranslation("MWCustomer.status"));
//        Grid.Column status = grid.addColumn(entity -> entity.getStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getStatus()).getName()) : "NA", getTranslation("MWCustomer.status"))
//                .setAutoWidth(true)
//                .setHeader(statusHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        status.setKey("status").setSortProperty("status").setSortable(true).setResizable(true);

        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("MWCustomer.customerType"));
//        customerTypeHeader.setMinWidth("800px");
//        customerTypeHeader.setWidth("950px");


        return grid;
    }

    private Component showEditViewIcon(DeviceBindMakerCheckerHistory entity) {
        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.EDIT);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            Logger.info("The CustomerStatusForm Started \n");
            this.detailsDrawer.setVisible(true);
            showUpdateStatus(entity);
        });
        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }
    /////

//    private Component showSecurityIcon(CMSCustomer entity){
////        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.EDIT);
////        UIUtils.setTextColor("var(--default-primary-color)", button);
////        button.addClickListener(event -> {
////            Logger.info("The Security Questions Form Started \n");
////            showSecurityQuestions(entity);
////        });
////        ListItem item = new ListItem("", button);
////        item.setPadding(Vertical.XS);
////        item.setSpacing(Right.M);
////        return item;
////
////    }

//    public FlexBoxLayout showSecurityQuestions(CMSCustomer entity) {
//       // return new CustomerSendSecurityQuestionsHistoryList(entity, this.cmsCustomerImplementation, this.userRepositoryImplementation);
//        return  new CutomerSendSecurityQuestionsHistoryList(entity, this.cmsCustomerImplementation, this.userRepositoryImplementation);
//    }

    private void showUpdateStatus(DeviceBindMakerCheckerHistory customer) {
        try {
            detailsDrawer.setContent(
                    new DeviceEnabledCheckerForm(
                            customer,
                            this.deviceBindRepositoryImplementation,
                            this.mwCustomerImplementation,
                            this.mzGrid.getDataProvider(),
                            this.detailsDrawer,
                            this.cmsCustomerActivityLoggingImplementation
                    )
            );
            detailsDrawer.show();
            secLog(UserAction.EDIT, customer);
        } catch (Exception e) {
            Logger.error("Error in attaching view(" + DeviceEnabledForm.class + "): \n" + ExceptionUtils.getStackTrace(e));
            Notification notification = new Notification();
            notification.setPosition(Notification.Position.BOTTOM_END);
            notification.setDuration(2000);
            notification.setText("An error has occured!!");
        }
    }



//    private void makeExcelFile() {
//        try {
//            Logger.info("Making Excel File For Download Grid(CustomerListView) \n");
//
//            List<MWCustomerSearchEntity> list = grid.getDataProvider()
//                    .fetch(new Query<>())
//                    .collect(Collectors.toList());
//
//            XSSFWorkbook workbook = new XSSFWorkbook();
//
//            XSSFSheet sheet = workbook.createSheet("grid");
//            String[] columns = {
//                    getTranslation("MWCustomer.mobileNumber"),
//                    getTranslation("MWCustomer.customerType"),
//
//                    getTranslation("MWCustomer.isMigrated"),
//                    getTranslation("MWCustomer.isMigrateActive"),
//                    getTranslation("MWCustomer.firstLogin"),
//                    getTranslation("MWCustomer.hasWallet"),
//                    getTranslation("MWCustomer.migrateBalanceEnabled"),
//
//                    getTranslation("MWCustomer.Firstname"),
//                    getTranslation("MWCustomer.lastname"),
//                    getTranslation("MWCustomer.cnic"),
//                    getTranslation("MWCustomer.status"),
//            };
//
//
//            int rowNum = 0;
//            Font headerFont = workbook.createFont();
//            headerFont.setBold(true);
//            CellStyle headerCellStyle = workbook.createCellStyle();
//            headerCellStyle.setFont(headerFont);
//            // Create a Row
//            Row headerRow = sheet.createRow(0);
//
//            for (int initializer = 0; initializer < columns.length; initializer++) {
//                sheet.autoSizeColumn(initializer);
//                Cell cell = headerRow.createCell(initializer);
//                cell.setCellValue(columns[initializer]);
//                cell.setCellStyle(headerCellStyle);
//            }
//
//            for (MWCustomerSearchEntity cmsCustomer : list) {
//                int index = 0;
//                Row row = sheet.createRow(++rowNum);
//                row.createCell(index++).setCellValue(cmsCustomer.getMobileNumber() != null ? cmsCustomer.getMobileNumber() : "NA");
//                row.createCell(index++).setCellValue(makeCustomerType(cmsCustomer));
//
//                row.createCell(index++).setCellValue(cmsCustomer.getIsMigrated() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getIsMigrated().equals("1") ? true : false).getName()) : "NA");
//                row.createCell(index++).setCellValue(cmsCustomer.getIsMigratedActive() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getIsMigratedActive().equals("1") ? true : false).getName()) : "NA");
//                row.createCell(index++).setCellValue(cmsCustomer.getFirstLogin() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getFirstLogin().equals("1") ? true : false).getName()) : "NA");
//                row.createCell(index++).setCellValue(cmsCustomer.getHasWallet() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getHasWallet().equals("1") ? true : false).getName()) : "NA");
//                row.createCell(index++).setCellValue(cmsCustomer.getMigrateBalanceEnabled() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getMigrateBalanceEnabled().equals("1") ? true : false).getName()) : "NA");
//
//                row.createCell(index++).setCellValue(cmsCustomer.getFirstname() != null ? cmsCustomer.getFirstname() : "NA");
//                row.createCell(index++).setCellValue(cmsCustomer.getLastname() != null ? cmsCustomer.getLastname() : "NA");
//                row.createCell(index++).setCellValue(cmsCustomer.getCnic() != null ? cmsCustomer.getCnic() : "NA");
//                row.createCell(index++).setCellValue(cmsCustomer.getStatus() != null ? cmsCustomer.getStatus() : "NA");
//            }
//
//            for (int initializer = 0; initializer < columns.length; initializer++) {
//                sheet.autoSizeColumn(initializer);
//            }
//
//            byte[] bytes = convertToByteArray(workbook);
//            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
//                    new StreamResource("grid.xlsx", new InputStreamFactory() {
//                        @Override
//                        public InputStream createInputStream() {
//                            return new ByteArrayInputStream(bytes);
//                        }
//                    })
//            );
//            UI.getCurrent().getPage().setLocation(registration.getResourceUri());
//
//        } catch (FileNotFoundException e) {
//            Logger.error("Error in Downloading File(MWCustomerListView): \n" + ExceptionUtils.getStackTrace(e));
//        } catch (IOException e) {
//            Logger.error("Error in Downloading File(MWCustomerListView): \n" + ExceptionUtils.getStackTrace(e));
//        } catch (Exception e) {
//            Logger.error("Error in Downloading File(MWCustomerListView): \n" + ExceptionUtils.getStackTrace(e));
//        }
//    }

    private byte[] convertToByteArray(XSSFWorkbook workbook) throws Exception {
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

    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}