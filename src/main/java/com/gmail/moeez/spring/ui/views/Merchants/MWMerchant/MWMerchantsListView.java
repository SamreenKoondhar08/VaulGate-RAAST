package com.gmail.moeez.spring.ui.views.Merchants.MWMerchant;

import com.gmail.moeez.spring.Backend.Models.Merchants.MWMerchant;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants.MWMerchantImplementations;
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

@Route(value = "merchants", layout = MainLayout.class)
public class MWMerchantsListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(this.getClass());
    private Notification notification = new Notification();

    @Autowired
    private MWMerchantImplementations mwMerchantImplementations;


    private MZGrid mzGrid;
    private PaginatedGrid<MWMerchant> grid;

    private FlexBoxLayout flexBoxLayout;
    private MWCustomerFilter filter;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private MWMerchant selectedMWMerchant;
    private MWMerchantsSearchForm searchForm;


    public MWMerchantsListView(MWMerchantImplementations mwMerchantImplementations) {
        this.mwMerchantImplementations = mwMerchantImplementations;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if (!UserSessionUtility.checkUserHasPermission(Access.VDN_MW_MERCHANT_LIST)) {
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000, Notification.Position.BOTTOM_END);
        }

        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        UI.getCurrent().getPage().setTitle(getTranslation("main.MWMerchant"));
        try {
            Logger.info("MerchantList page started \n");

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
        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.Details"));
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    }

    private void showDetails(MWMerchant mwMerchant) {
        if (mwMerchant != null) {
//        Make detail drawer object
            detailsDrawer.setContent(new MWMerchantsSliderDetails(mwMerchant));
            /// Added by Hiba 17 Nov for logs
            log(mwMerchant);
            ///
            detailsDrawer.show();
            secLog(UserAction.VIEW, mwMerchant);
        }
    }
    ////// Added by Hiba 17 Nov for logs
    public void log( MWMerchant entity){

        Logger.info("The Merchant Grid selected , Mobile Number: "+entity.getMobilenumber() + "\n");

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
        this.searchForm = new MWMerchantsSearchForm(this.mwMerchantImplementations);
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
            this.selectedMWMerchant = e.getItem();

            if (UserSessionUtility.checkUserHasPermission(Access.VDN_MW_MERCHANT_VIEW)) {
                showDetails(e.getItem());
            }
        });


        Header merchantidHeader = new Header();
        merchantidHeader.addClassName("form-header");
        merchantidHeader.setText(getTranslation("MWMerchant.merchantid"));
        Grid.Column merchantid = grid.addColumn(MWMerchant::getMerchantid)
                .setAutoWidth(true)
                .setHeader(merchantidHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        merchantid.setKey("merchantid").setSortProperty("merchantid").setSortable(false).setResizable(true);

        Header merchantcodeHeader = new Header();
        merchantcodeHeader.addClassName("form-header");
        merchantcodeHeader.setText(getTranslation("MWMerchant.merchantcode"));
        Grid.Column merchantcode = grid.addColumn(MWMerchant::getMerchantcode)
                .setAutoWidth(true)
                .setHeader(merchantcodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        merchantcode.setKey("merchantcode").setSortProperty("merchantcode").setSortable(false).setResizable(true);

        Header mobileNumberHeader = new Header();
        mobileNumberHeader.addClassName("form-header");
        mobileNumberHeader.setText(getTranslation("MWMerchant.mobilenumber"));
        Grid.Column mobileNumber = grid.addColumn(MWMerchant::getMobilenumber)
                .setAutoWidth(true)
                .setHeader(mobileNumberHeader)
                .setFlexGrow(0)
//                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        mobileNumber.setKey("MobileNumber").setSortProperty("MobileNumber").setSortable(true).setResizable(true);

        Header emailaddressHeader = new Header();
        emailaddressHeader.addClassName("form-header");
        emailaddressHeader.setText(getTranslation("MWMerchant.emailaddress"));
        Grid.Column emailaddress = grid.addColumn(MWMerchant::getEmailaddress)
                .setAutoWidth(true)
                .setHeader(emailaddressHeader)
                .setFlexGrow(0)
//                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        emailaddress.setKey("emailaddress").setSortProperty("emailaddress").setSortable(true).setResizable(true);

        Header usernameHeader = new Header();
        usernameHeader.addClassName("form-header");
        usernameHeader.setText(getTranslation("MWMerchant.username"));
        Grid.Column username = grid.addColumn(MWMerchant::getUsername)
                .setAutoWidth(true)
                .setHeader(usernameHeader)
                .setFlexGrow(0)
//                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        username.setKey("username").setSortProperty("username").setSortable(true).setResizable(true);

        Header businessnameHeader = new Header();
        businessnameHeader.addClassName("form-header");
        businessnameHeader.setText(getTranslation("MWMerchant.businessname"));
        Grid.Column businessname = grid.addColumn(MWMerchant::getBusinessname)
                .setAutoWidth(true)
                .setHeader(businessnameHeader)
                .setFlexGrow(0)
//                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        businessname.setKey("businessname").setSortProperty("businessname").setSortable(true).setResizable(true);

        Header merchantTypeHeader = new Header();
        merchantTypeHeader.addClassName("form-header");
        merchantTypeHeader.setText(getTranslation("MWMerchant.Type"));
        Grid.Column type = grid.addColumn(mwMerchant -> setType(mwMerchant.getMerchanttype()))
                .setAutoWidth(true)
                .setHeader(merchantTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        type.setKey("merchanttype").setSortProperty("merchanttype").setSortable(false).setResizable(true);

        Header firstLoginHeader = new Header();
        firstLoginHeader.addClassName("form-header");
        firstLoginHeader.setText(getTranslation("MWCustomer.firstLogin"));
        Grid.Column firstLogin = grid.addColumn(cmsCustomer -> cmsCustomer.getFirstlogin() != null ? getTranslation(EnumCaptions.YesNoEnumBoolean.valueOfKey(cmsCustomer.getFirstlogin().equals("1") ? true : false).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(firstLoginHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        firstLogin.setKey("firstLogin").setSortProperty("firstLogin").setSortable(false).setResizable(true);

        Header firstNameHeader = new Header();
        firstNameHeader.addClassName("form-header");
        firstNameHeader.setText(getTranslation("MWCustomer.Firstname"));
        Grid.Column firstName = grid.addColumn(MWMerchant::getFirstname)
                .setAutoWidth(true)
                .setHeader(firstNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        firstName.setKey("firstname").setSortProperty("firstname").setSortable(false).setResizable(true);


        Header lastNameHeader = new Header();
        lastNameHeader.addClassName("form-header");
        lastNameHeader.setText(getTranslation("MWCustomer.lastname"));
        Grid.Column lastName = grid.addColumn(MWMerchant::getLastname)
                .setAutoWidth(true)
                .setHeader(lastNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        lastName.setKey("lastname").setSortProperty("lastname").setSortable(false).setResizable(true);

        Header statusHeader = new Header();
        statusHeader.addClassName("form-header");
        statusHeader.setText(getTranslation("MWMerchant.status"));
        Grid.Column status = grid.addColumn(entity -> entity.getStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getStatus()).getName()) : "NA", getTranslation("MWCustomer.status"))
                .setAutoWidth(true)
                .setHeader(statusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        status.setKey("status").setSortProperty("status").setSortable(false).setResizable(true);

        Header cnicHeader = new Header();
        cnicHeader.addClassName("form-header");
        cnicHeader.setText(getTranslation("MWCustomer.cnic"));
        Grid.Column cnic = grid.addColumn(MWMerchant::getCnic)
                .setAutoWidth(true)
                .setHeader(cnicHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        cnic.setKey("cnic").setSortProperty("cnic").setSortable(false).setResizable(true);

        return grid;
    }

    private String setType(String type){
        if(type == null || type.equals("")){
            return "Biller";
        }
        else if(type.equals("1")){
            return "Merchant";
        }
        else if(type.equals("2")){
            return "Branch";
        }
        else if(type.equals("3")){
            return "Shop";
        }
        else if(type.equals("4")){
            return "Till";
        }
        return null;
    }


    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(MerchantListView)\n");

            List<MWMerchant> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("MWMerchant.merchantid"),
                    getTranslation("MWMerchant.merchantcode"),
                    getTranslation("MWMerchant.mobilenumber"),
                    getTranslation("MWMerchant.emailaddress"),
                    getTranslation("MWMerchant.username"),
                    getTranslation("MWMerchant.businessname"),
                    getTranslation("MWMerchant.Type"),
                    getTranslation("MWCustomer.firstLogin"),
                    getTranslation("MWCustomer.Firstname"),
                    getTranslation("MWCustomer.lastname"),
                    getTranslation("MWMerchant.status"),
                    getTranslation("MWCustomer.cnic")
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

            for (MWMerchant entity : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(entity.getMerchantid() != null ? entity.getMerchantid() : "NA");
                row.createCell(index++).setCellValue(entity.getMerchantcode() != null ? entity.getMerchantcode() : "NA");
                row.createCell(index++).setCellValue(entity.getMobilenumber() != null ? entity.getMobilenumber() : "NA");
                row.createCell(index++).setCellValue(entity.getEmailaddress() != null ? entity.getEmailaddress() : "NA");
                row.createCell(index++).setCellValue(entity.getUsername() != null ? entity.getUsername() : "NA");
                row.createCell(index++).setCellValue(entity.getBusinessname() != null ? entity.getBusinessname() : "NA");
                row.createCell(index++).setCellValue(setType(entity.getMerchanttype()));
                row.createCell(index++).setCellValue(entity.getFirstlogin() != null ? getTranslation(EnumCaptions.YesNoEnumBoolean.valueOfKey(entity.getFirstlogin().equals("1") ? true : false).getName()) : "NA");
                row.createCell(index++).setCellValue(entity.getFirstname() != null ? entity.getFirstname() : "NA");
                row.createCell(index++).setCellValue(entity.getLastname() != null ? entity.getLastname() : "NA");
                row.createCell(index++).setCellValue(entity.getStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getStatus()).getName()) : "NA");
                row.createCell(index++).setCellValue(entity.getCnic() != null ? entity.getCnic() : "NA");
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
            Logger.error("Error in Downloading File(MWMerchantsListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(MWMerchantsListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(MWMerchantsListView): \n" + ExceptionUtils.getStackTrace(e));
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