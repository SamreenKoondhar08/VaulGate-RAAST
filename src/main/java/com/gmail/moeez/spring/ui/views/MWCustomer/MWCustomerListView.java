package com.gmail.moeez.spring.ui.views.MWCustomer;


import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerActivityLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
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
import com.gmail.moeez.spring.ui.views.Home;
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

@Route(value = "customer", layout = MainLayout.class)
public class MWCustomerListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(this.getClass());
    private Notification notification = new Notification();

    @Autowired
    private MWCustomerImplementation mwCustomerImplementation;

   @Autowired
   private CMSCustomerActivityLoggingImplementation cmsCustomerActivityLoggingImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<MWCustomerSearchEntity> grid;

    private FlexBoxLayout flexBoxLayout;
    private MWCustomerFilter filter;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private MWCustomerSearchEntity selectedCmsCustomer;
    private MWCustomerSearchForm searchForm;


    public MWCustomerListView(MWCustomerImplementation mwCustomerImplementation) {
        this.mwCustomerImplementation = mwCustomerImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if (!UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUSTOMER_LIST)) {
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000, Notification.Position.BOTTOM_END);
        }

        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
//        Logger.info("CMS EMI Customer Ledger Page Started");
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
//            e.printStackTrace();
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

    private void showDetails(MWCustomerSearchEntity cmsCustomer) {
        if (cmsCustomer != null) {
//        Make detail drawer object
            detailsDrawer.setContent(new MWCustomerSliderDetails(cmsCustomer));
            /// Added by Hiba 17 Nov for logs
            log(cmsCustomer);
            ///
            detailsDrawer.show();
            secLog(UserAction.VIEW, cmsCustomer);
        }
    }
    ////// Added by Hiba 17 Nov for logs
    public void log(MWCustomerSearchEntity entity){

        Logger.info("The Customer Grid selected , mobile number: " + entity.getMobileNumber() + "\n");

    }
    /////





    private Component createContent() {
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.searchForm.setMzGrid(this.mzGrid);
//        this.searchForm.setMzGridDataProvider();

        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.searchForm = new MWCustomerSearchForm(this.mwCustomerImplementation);
        FlexBoxLayout content = new FlexBoxLayout(this.searchForm);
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

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedCmsCustomer = e.getItem();

            if (UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUSTOMER_VIEW)) {
                showDetails(e.getItem());
            }
            if(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_SECURITY_QUESTIONS_LIST)) {
                Logger.info(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_SECURITY_QUESTIONS_LIST) + "in if has permission");

            }
        });

//        Header customerIdHeader = new Header();
//        customerIdHeader.addClassName("form-header");
//        customerIdHeader.setText(getTranslation("MWCustomer.customerId"));
//        Grid.Column customerId = this.grid.addColumn(MWCustomer:: getCustomerId)
//                .setAutoWidth(true)
//                .setFrozen(true)
//                .setHeader(customerIdHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        customerId.setWidth("100px");
//        customerId.setKey("customerId").setSortProperty("customerId").setSortable(true).setResizable(true);

        Header mobileNumberHeader = new Header();
        mobileNumberHeader.addClassName("form-header");
        mobileNumberHeader.setText(getTranslation("MWCustomer.mobileNumber"));
        Grid.Column mobileNumber = grid.addColumn(MWCustomerSearchEntity::getMobileNumber)
                .setAutoWidth(true)
                .setHeader(mobileNumberHeader)
                .setFlexGrow(0)
                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        mobileNumber.setKey("MobileNumber").setSortProperty("MobileNumber").setSortable(true).setResizable(true);

        Header statusHeader = new Header();
        statusHeader.addClassName("form-header");
        statusHeader.setText(getTranslation("MWCustomer.status"));
        Grid.Column status = grid.addColumn(entity -> entity.getStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getStatus()).getName()) : "NA", getTranslation("MWCustomer.status"))
                .setAutoWidth(true)
                .setHeader(statusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        status.setKey("status").setSortProperty("status").setSortable(true).setResizable(true);

        ComponentRenderer<Badge, MWCustomerSearchEntity> customerTypeBadge = new ComponentRenderer<>(
                mwCustomerSearchEntity -> {
                    return new Badge(makeCustomerType(mwCustomerSearchEntity), EnumCaptions.YesNoEnum.YES.getTheme());
                }
        );

        Header editIconHeader = new Header();
        editIconHeader.addClassName("form-header");
        editIconHeader.setText(getTranslation("main.Enable/Disable"));
        Grid.Column editIcon = this.grid.addColumn(new ComponentRenderer<>(this::showEditViewIcon))
                .setAutoWidth(true)
                .setHeader(editIconHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        editIcon.setWidth("100px");
        editIcon.setKey("editIcon").setResizable(true);
        editIcon.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUSTOMER_STATUS));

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

        Grid.Column customerType = this.grid.addColumn(customerTypeBadge)
//                .setAutoWidth(true)
//                .setWidth("950px")
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        customerType.setWidth("250px");
        customerType.setKey("customerType").setResizable(true);


        Header isMigratedHeader = new Header();
        isMigratedHeader.addClassName("form-header");
        isMigratedHeader.setText(getTranslation("MWCustomer.isMigrated"));
        Grid.Column isMigrated = grid.addColumn(cmsCustomer -> cmsCustomer.getIsMigrated() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getIsMigrated()).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(isMigratedHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        isMigrated.setKey("isMigrated").setSortProperty("isMigrated").setSortable(true).setResizable(true);

        Header isMigrateActiveHeader = new Header();
        isMigrateActiveHeader.addClassName("form-header");
        isMigrateActiveHeader.setText(getTranslation("MWCustomer.isMigrateActive"));
        Grid.Column isMigrateActive = grid.addColumn(cmsCustomer -> cmsCustomer.getIsMigratedActive() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getIsMigratedActive()).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(isMigrateActiveHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        isMigrateActive.setKey("isMigrateActive").setSortProperty("isMigrateActive").setSortable(true).setResizable(true);

        Header firstLoginHeader = new Header();
        firstLoginHeader.addClassName("form-header");
        firstLoginHeader.setText(getTranslation("MWCustomer.firstLogin"));
        Grid.Column firstLogin = grid.addColumn(cmsCustomer -> cmsCustomer.getFirstLogin() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getFirstLogin()).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(firstLoginHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        firstLogin.setKey("firstLogin").setSortProperty("firstLogin").setSortable(true).setResizable(true);

        Header hasWalletHeader = new Header();
        hasWalletHeader.addClassName("form-header");
        hasWalletHeader.setText(getTranslation("MWCustomer.hasWallet"));
        Grid.Column hasWallet = grid.addColumn(cmsCustomer -> cmsCustomer.getHasWallet() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getHasWallet()).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(hasWalletHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        hasWallet.setKey("hasWallet").setSortProperty("hasWallet").setSortable(true).setResizable(true);

        Header migrateBalanceEnabledHeader = new Header();
        migrateBalanceEnabledHeader.addClassName("form-header");
        migrateBalanceEnabledHeader.setText(getTranslation("MWCustomer.migrateBalanceEnabled"));
        Grid.Column migrateBalanceEnabled = grid.addColumn(cmsCustomer -> cmsCustomer.getMigrateBalanceEnabled() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getMigrateBalanceEnabled()).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(migrateBalanceEnabledHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        migrateBalanceEnabled.setKey("migrateBalanceEnabled").setSortProperty("migrateBalanceEnabled").setSortable(true).setResizable(true);

        Header firstNameHeader = new Header();
        firstNameHeader.addClassName("form-header");
        firstNameHeader.setText(getTranslation("MWCustomer.Firstname"));
        Grid.Column firstName = grid.addColumn(MWCustomerSearchEntity::getFirstname)
                .setAutoWidth(true)
                .setHeader(firstNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        firstName.setKey("firstname").setSortProperty("firstname").setSortable(true).setResizable(true);


        Header lastNameHeader = new Header();
        lastNameHeader.addClassName("form-header");
        lastNameHeader.setText(getTranslation("MWCustomer.lastname"));
        Grid.Column lastName = grid.addColumn(MWCustomerSearchEntity::getLastname)
                .setAutoWidth(true)
                .setHeader(lastNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        lastName.setKey("lastname").setSortProperty("lastname").setSortable(true).setResizable(true);

        Header cnicHeader = new Header();
        cnicHeader.addClassName("form-header");
        cnicHeader.setText(getTranslation("MWCustomer.cnic"));
        Grid.Column cnic = grid.addColumn(MWCustomerSearchEntity::getCnic)
                .setAutoWidth(true)
                .setHeader(cnicHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        cnic.setKey("cnic").setSortProperty("cnic").setSortable(true).setResizable(true);




        return grid;
    }

    private Component showEditViewIcon(MWCustomerSearchEntity entity) {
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

    private void showUpdateStatus(MWCustomerSearchEntity customer) {
        try {
            detailsDrawer.setContent(
                    new CustomerStatusForm(
                            customer,
                            this.mwCustomerImplementation,
                            this.mzGrid.getDataProvider(),
                            this.detailsDrawer,cmsCustomerActivityLoggingImplementation
                    )
            );
            detailsDrawer.show();
            secLog(UserAction.EDIT, customer);
        } catch (Exception e) {
            Logger.error("Error in attaching view(" + CustomerStatusForm.class + "): \n" + ExceptionUtils.getStackTrace(e));
            Notification notification = new Notification();
            notification.setPosition(Notification.Position.BOTTOM_END);
            notification.setDuration(2000);
            notification.setText("An error has occured!!");
        }
    }

    public String makeCustomerType(MWCustomerSearchEntity entity){
        if(entity.getIsMigrated() != null && entity.getMigrateBalanceEnabled() != null) {
            if (entity.getIsMigrated().equals("1")
                    && entity.getIsMigratedActive().equals("0")
                    && entity.getHasWallet().equals("1")
                    && entity.getMigrateBalanceEnabled().equals("0")
            ) {
//				return getTranslation("MWCustomer.bankClientLoggedIn");
                return getTranslation(EnumCaptions.CustomerType.bankClientLoggedIn.getName());
            }
            else if (entity.getIsMigrated().equals("1")
                    && entity.getIsMigratedActive().equals("1")
                    && entity.getHasWallet().equals("0")
                    && entity.getMigrateBalanceEnabled().equals("0")
            ) {
//				return getTranslation("MWCustomer.bankClientNotLoggedIn");
                return getTranslation(EnumCaptions.CustomerType.bankClientNotLoggedIn.getName());
            }
            else if (entity.getIsMigrated().equals("1")
                    && entity.getIsMigratedActive().equals("0")
                    && entity.getHasWallet().equals("1")
                    && entity.getMigrateBalanceEnabled().equals("1")
            ) {
//				return getTranslation("MWCustomer.nonBankClientLoggedIn");
                return getTranslation(EnumCaptions.CustomerType.nonBankClientLoggedIn.getName());
            }
            else if (entity.getIsMigrated().equals("1")
                    && entity.getIsMigratedActive().equals("1")
                    && entity.getHasWallet().equals("0")
                    && entity.getMigrateBalanceEnabled().equals("1")
            ) {
//				return getTranslation("MWCustomer.nonBankClientNotLoggedIn");
                return getTranslation(EnumCaptions.CustomerType.nonBankClientNotLoggedIn.getName());
            }
            else if (entity.getIsMigrated().equals("0")
//					&& entity.getIsMigratedActive().equals("0")
                    && entity.getHasWallet().equals("1")
//					&& entity.getMigrateBalanceEnabled().equals("0")
            ) {
//				return getTranslation("MWCustomer.signUpCustomer");
                return getTranslation(EnumCaptions.CustomerType.signUpCustomer.getName());
            }
            else {
                return "NA";
            }
        }else{
            return "NA";
        }
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(CustomerListView)");

            List<MWCustomerSearchEntity> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("MWCustomer.mobileNumber"),
                    getTranslation("MWCustomer.customerType"),
                    getTranslation("MWCustomer.status"),

                    getTranslation("MWCustomer.isMigrated"),
                    getTranslation("MWCustomer.isMigrateActive"),
                    getTranslation("MWCustomer.firstLogin"),
                    getTranslation("MWCustomer.hasWallet"),
                    getTranslation("MWCustomer.migrateBalanceEnabled"),

                    getTranslation("MWCustomer.Firstname"),
                    getTranslation("MWCustomer.lastname"),
                    getTranslation("MWCustomer.cnic"),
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

            for (MWCustomerSearchEntity cmsCustomer : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(cmsCustomer.getMobileNumber() != null ? cmsCustomer.getMobileNumber() : "NA");
                row.createCell(index++).setCellValue(makeCustomerType(cmsCustomer));
                row.createCell(index++).setCellValue(cmsCustomer.getStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(cmsCustomer.getStatus()).getName()) : "NA");

                row.createCell(index++).setCellValue(cmsCustomer.getIsMigrated() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getIsMigrated()).getName()) : "NA");
                row.createCell(index++).setCellValue(cmsCustomer.getIsMigratedActive() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getIsMigratedActive()).getName()) : "NA");
                row.createCell(index++).setCellValue(cmsCustomer.getFirstLogin() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getFirstLogin()).getName()) : "NA");
                row.createCell(index++).setCellValue(cmsCustomer.getHasWallet() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getHasWallet()).getName()) : "NA");
                row.createCell(index++).setCellValue(cmsCustomer.getMigrateBalanceEnabled() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getMigrateBalanceEnabled()).getName()) : "NA");

                row.createCell(index++).setCellValue(cmsCustomer.getFirstname() != null ? cmsCustomer.getFirstname() : "NA");
                row.createCell(index++).setCellValue(cmsCustomer.getLastname() != null ? cmsCustomer.getLastname() : "NA");
                row.createCell(index++).setCellValue(cmsCustomer.getCnic() != null ? cmsCustomer.getCnic() : "NA");
            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("grid.xlsx", new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        } catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(MWCustomerListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(MWCustomerListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(MWCustomerListView): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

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