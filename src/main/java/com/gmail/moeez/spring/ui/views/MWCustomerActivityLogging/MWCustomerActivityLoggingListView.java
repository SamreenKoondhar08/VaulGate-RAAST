package com.gmail.moeez.spring.ui.views.MWCustomerActivityLogging;

import com.gmail.moeez.spring.Backend.Models.CustomerActivityLogging;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerActivityLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MWCustomer.MWCustomerFilter;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.KeyNotifier;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.notification.Notification;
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

@Route(value = "customeractivitylist", layout = MainLayout.class)
public class MWCustomerActivityLoggingListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(this.getClass());
    private Notification notification = new Notification();

    @Autowired
    private CMSCustomerActivityLoggingImplementation cmsCustomerActivityLoggingImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<CustomerActivityLogging> grid;

    private FlexBoxLayout flexBoxLayout;
    private MWCustomerFilter filter;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private CustomerActivityLogging customerActivityLogging;
    private MWCustomerActivityLoggingSearchForm searchForm;


    public MWCustomerActivityLoggingListView(CMSCustomerActivityLoggingImplementation cmsCustomerActivityLoggingImplementation) {
        this.cmsCustomerActivityLoggingImplementation = cmsCustomerActivityLoggingImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if (!UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUSTOMER_ACTIVITY_LOGGING_LIST)) {
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000, Notification.Position.BOTTOM_END);
        }

        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {

        UI.getCurrent().getPage().setTitle(getTranslation("main.MWMerchantSession"));
        try {
            Logger.info("CustomerActivityLoggingList page started \n");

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
        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.Details"));
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    }



//    private void showDetails(CustomerActivityLogging customerActivityLogging) {
//        if (customerActivityLogging != null) {
//            detailsDrawer.setContent(new MWCustomerActivityLoggingSliderDetails(customerActivityLogging));
//            detailsDrawer.show();
//            secLog(UserAction.VIEW, customerActivityLogging);
//        }
//    }

    private Component createContent() {
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.searchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.searchForm = new MWCustomerActivityLoggingSearchForm(this.cmsCustomerActivityLoggingImplementation);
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

//        this.grid.addItemClickListener(e -> {
//            this.customerActivityLogging = e.getItem();
//
//            if (UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUSTOMER_SESSION_VIEW)) {
//                showDetails(e.getItem());
//            }
//
//
//        });


//        Header merchantidHeader = new Header();
//        merchantidHeader.addClassName("form-header");
//        merchantidHeader.setText(getTranslation("MWCustomer.customerid"));
//        Grid.Column merchantid = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getMwCustomerSearchEntity()!= null ? mwMerchantSessionLog.getMwCustomerSearchEntity().getCustomer_id() : "NA")
//                .setAutoWidth(true)
//                .setHeader(merchantidHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        merchantid.setKey("customerid").setSortProperty("customerid").setSortable(false).setResizable(true);
//


//        Header usernameHeader = new Header();
//        usernameHeader.addClassName("form-header");
//        usernameHeader.setText(getTranslation("MWMerchant.username"));
//        Grid.Column username = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getMw_username() != null ? mwMerchantSessionLog.getMw_username() : "NA")
//                .setAutoWidth(true)
//                .setHeader(usernameHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        username.setKey("username").setSortProperty("username").setSortable(true).setResizable(true);


        Header mobileNumberHeader = new Header();
        mobileNumberHeader.addClassName("form-header");
        mobileNumberHeader.setText(getTranslation("MWMerchant.mobilenumber"));
        Grid.Column mobileNumber = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getMw_mobile_number() != null ? mwMerchantSessionLog.getMw_mobile_number() : "NA")
                .setAutoWidth(true)
                .setHeader(mobileNumberHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        mobileNumber.setKey("MobileNumber").setSortProperty("MobileNumber").setSortable(true).setResizable(true);


        Header reasonHeader = new Header();
        reasonHeader.addClassName("form-header");
        reasonHeader.setText(getTranslation("MWCustomer.reason"));
        Grid.Column reason = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getReason() != null ? mwMerchantSessionLog.getReason() : "NA")
                .setAutoWidth(true)
                .setHeader(reasonHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        reason.setKey("reason").setSortProperty("reason").setSortable(true).setResizable(true);


        Header oldStatusHeader = new Header();
        oldStatusHeader.addClassName("form-header");
        oldStatusHeader.setText(getTranslation("MWCustomer.oldStatus"));
        Grid.Column oldStatus = grid.addColumn(customerActivityLogging -> customerActivityLogging.getOldStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(customerActivityLogging.getOldStatus()).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(oldStatusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        oldStatus.setKey("oldstatus").setSortProperty("oldstatus").setSortable(true).setResizable(true);


        Header newStatusHeader = new Header();
        newStatusHeader.addClassName("form-header");
        newStatusHeader.setText(getTranslation("MWCustomer.newStatus"));
        Grid.Column newStatus = grid.addColumn(customerActivityLogging -> customerActivityLogging.getNewStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(customerActivityLogging.getNewStatus()).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(newStatusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        newStatus.setKey("newstatus").setSortProperty("newstatus").setSortable(true).setResizable(true);


        Header updateUserHeader = new Header();
        updateUserHeader.addClassName("form-header");
        updateUserHeader.setText(getTranslation("MWCustomer.updatedUser"));
        Grid.Column updateUser = grid.addColumn(customerActivityLogging -> customerActivityLogging.getUpdate_user() != null ? customerActivityLogging.getUpdate_user().getUsername() : "NA")
                .setAutoWidth(true)
                .setHeader(updateUserHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        updateUser.setKey("updateuser").setSortProperty("updateuser").setSortable(true).setResizable(true);


        Header updateDateTimeHeader = new Header();
        updateDateTimeHeader.addClassName("form-header");
        updateDateTimeHeader.setText(getTranslation("MWCustomer.updateDateTime"));
        Grid.Column updateDateTime = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getUpdated_Date() != null ? mwMerchantSessionLog.getUpdated_Date() : "NA")
                .setAutoWidth(true)
                .setHeader(updateDateTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        updateDateTime.setKey("updateDateTime").setSortProperty("updateDateTime").setSortable(false).setResizable(true);


        return grid;
    }



    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(CustomerActivityLoggingListView) \n");

            List<CustomerActivityLogging> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("MWMerchant.mobilenumber"),
                    getTranslation("MWCustomer.reason"),
                    getTranslation("MWCustomer.oldStatus"),
                    getTranslation("MWCustomer.newStatus"),
                    getTranslation("MWCustomer.updatedUser"),
                    getTranslation("MWCustomer.updateDateTime"),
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

            for (CustomerActivityLogging entity : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(entity.getMw_mobile_number() != null ? entity.getMw_mobile_number() : "NA");
                row.createCell(index++).setCellValue(entity.getReason() != null ? entity.getReason() : "NA");
                row.createCell(index++).setCellValue(entity.getOldStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getOldStatus()).getName()) : "NA");
                row.createCell(index++).setCellValue(entity.getNewStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getNewStatus()).getName()) : "NA");
                row.createCell(index++).setCellValue(entity.getUpdate_user()!= null ?   entity.getUpdate_user().getUsername(): "NA");
                row.createCell(index++).setCellValue(entity.getUpdated_Date()!= null ?   entity.getUpdated_Date(): "NA");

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
            Logger.error("Error in Downloading File(MWMerchantsSessionListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(MWMerchantsSessionListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(MWMerchantsSessionListView): \n" + ExceptionUtils.getStackTrace(e));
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