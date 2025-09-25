package com.gmail.moeez.spring.ui.views.Merchants.MWMerchantSession;

import com.gmail.moeez.spring.Backend.Models.Merchants.MWMerchantSessionLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants.MWMerchantImplementations;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants.MerchantActivityLogoutImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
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

@Route(value = "merchantssessionlogs", layout = MainLayout.class)
public class MWMerchantsSessionListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(this.getClass());
    private Notification notification = new Notification();

    @Autowired
    private MWMerchantImplementations mwMerchantImplementations;

    @Autowired
    private MerchantActivityLogoutImplementation merchantActivityLogoutImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<MWMerchantSessionLog> grid;

    private FlexBoxLayout flexBoxLayout;
    private MWCustomerFilter filter;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private MWMerchantSessionLog selectedMWMerchant;
    private MWMerchantsSessionSearchForm searchForm;


    public MWMerchantsSessionListView(MWMerchantImplementations mwMerchantImplementations) {
        this.mwMerchantImplementations = mwMerchantImplementations;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if (!UserSessionUtility.checkUserHasPermission(Access.VDN_MW_MERCHANT_SESSION_LIST)) {
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000, Notification.Position.BOTTOM_END);
        }

        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        UI.getCurrent().getPage().setTitle(getTranslation("main.MWMerchantSession"));
        try {
            Logger.info("MerchantSessionsList page started \n");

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

    ;

    private void showDetails(MWMerchantSessionLog mwMerchant) {
        if (mwMerchant != null) {
//        Make detail drawer object
            detailsDrawer.setContent(new MWMerchantsSessionSliderDetails(mwMerchant));
            /// Added by Hiba 17 Nov for logs
            log(mwMerchant);
            ///
            detailsDrawer.show();
            secLog(UserAction.VIEW, mwMerchant);
        }
    }
    ////// Added by Hiba 17 Nov for logs
    public void log( MWMerchantSessionLog entity){

        Logger.info("The MerchantSession Grid selected , Mobile Number: "+entity.getMerchant().getMobilenumber() + "\n");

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
        this.searchForm = new MWMerchantsSessionSearchForm(this.mwMerchantImplementations);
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

            if (UserSessionUtility.checkUserHasPermission(Access.VDN_MW_MERCHANT_SESSION_VIEW)) {
                showDetails(e.getItem());
            }
        });


        Header merchantidHeader = new Header();
        merchantidHeader.addClassName("form-header");
        merchantidHeader.setText(getTranslation("MWMerchant.merchantid"));
        Grid.Column merchantid = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getMerchant() != null ? mwMerchantSessionLog.getMerchant().getMerchantid() : "NA")
                .setAutoWidth(true)
                .setHeader(merchantidHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        merchantid.setKey("merchantid").setSortProperty("merchantid").setSortable(false).setResizable(true);

        Header merchantcodeHeader = new Header();
        merchantcodeHeader.addClassName("form-header");
        merchantcodeHeader.setText(getTranslation("MWMerchant.merchantcode"));
        Grid.Column merchantcode = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getMerchant() != null ? mwMerchantSessionLog.getMerchant().getMerchantcode() : "NA")
                .setAutoWidth(true)
                .setHeader(merchantcodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        merchantcode.setKey("merchantcode").setSortProperty("merchantcode").setSortable(false).setResizable(true);

        Header tokenHeader = new Header();
        tokenHeader.addClassName("form-header");
        tokenHeader.setText(getTranslation("MWMerchant.token"));
        Grid.Column token = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getToken() != null ? mwMerchantSessionLog.getToken() : "NA")
                .setAutoWidth(true)
                .setHeader(tokenHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        token.setKey("token").setSortProperty("token").setSortable(false).setResizable(true);

        Header createdDateTimeHeader = new Header();
        createdDateTimeHeader.addClassName("form-header");
        createdDateTimeHeader.setText(getTranslation("MWMerchant.createddatetime"));
        Grid.Column createdDateTime = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getCreatedatetime() != null ? UIUtils.getLocalDateTimeString(mwMerchantSessionLog.getCreatedatetime()) : "NA")
                .setAutoWidth(true)
                .setHeader(createdDateTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        createdDateTime.setKey("createdatetime").setSortProperty("createdatetime").setSortable(false).setResizable(true);

        Header endDateTimeHeader = new Header();
        endDateTimeHeader.addClassName("form-header");
        endDateTimeHeader.setText(getTranslation("MWMerchant.expiredatetime"));
        Grid.Column endDateTime = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getExpiredatetime() != null ? UIUtils.getLocalDateTimeString(mwMerchantSessionLog.getExpiredatetime()) : "NA")
                .setAutoWidth(true)
                .setHeader(endDateTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        endDateTime.setKey("expiredatetime").setSortProperty("expiredatetime").setSortable(false).setResizable(true);

        Header mobileNumberHeader = new Header();
        mobileNumberHeader.addClassName("form-header");
        mobileNumberHeader.setText(getTranslation("MWMerchant.mobilenumber"));
        Grid.Column mobileNumber = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getMerchant() != null ? mwMerchantSessionLog.getMerchant().getMobilenumber() : "NA")
                .setAutoWidth(true)
                .setHeader(mobileNumberHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        mobileNumber.setKey("MobileNumber").setSortProperty("MobileNumber").setSortable(true).setResizable(true);

        Header usernameHeader = new Header();
        usernameHeader.addClassName("form-header");
        usernameHeader.setText(getTranslation("MWMerchant.username"));
        Grid.Column username = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getMerchant() != null ? mwMerchantSessionLog.getMerchant().getUsername() : "NA")
                .setAutoWidth(true)
                .setHeader(usernameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        username.setKey("username").setSortProperty("username").setSortable(true).setResizable(true);

        Header businessnameHeader = new Header();
        businessnameHeader.addClassName("form-header");
        businessnameHeader.setText(getTranslation("MWMerchant.businessname"));
        Grid.Column businessname = grid.addColumn(mwMerchantSessionLog -> mwMerchantSessionLog.getMerchant() != null ? mwMerchantSessionLog.getMerchant().getBusinessname() : "NA")
                .setAutoWidth(true)
                .setHeader(businessnameHeader)
                .setFlexGrow(0)
//                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        businessname.setKey("businessname").setSortProperty("businessname").setSortable(true).setResizable(true);

        Header statusHeader = new Header();
        statusHeader.addClassName("form-header");
        statusHeader.setText(getTranslation("MWMerchantSession.isexpire"));
        Grid.Column status = grid.addColumn(entity -> entity.getExpired() != null ? getTranslation(EnumCaptions.YesNoBooleanEnum.valueOfKey(entity.getExpired()).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(statusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        status.setKey("isexpire").setSortProperty("isexpire").setSortable(false).setResizable(true);


        Header LoggoutSessionHeader = new Header();
        LoggoutSessionHeader.addClassName("form-header");
        LoggoutSessionHeader.setText(getTranslation("Logout.Logout"));
        Grid.Column LoggoutSession = this.grid.addColumn(new ComponentRenderer<>(this::LogoutSession))
                .setAutoWidth(true)
                .setHeader(LoggoutSessionHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        LoggoutSession.setWidth("100px");
        LoggoutSession.setKey("logoutSession").setResizable(true);
        LoggoutSession.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_MW_MERCHANT_SESSION_LOGOUT));


        return grid;
    }



    private Component LogoutSession(MWMerchantSessionLog entity) {
        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.EDIT);
        UIUtils.setTextColor("var(--default-primary-color)", button);

        button.addClickListener(event -> {
            Logger.info("The LogoutForm Started \n");

            LogoutRecord(entity);

        });

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }


    private void LogoutRecord(MWMerchantSessionLog merchantSessionLog){

        secLog(UserAction.LOGOUT,merchantSessionLog);
        MWMerchantLogoutSession mwMerchantLogoutSession = new MWMerchantLogoutSession(merchantSessionLog,this.mwMerchantImplementations,this.merchantActivityLogoutImplementation);
        mwMerchantLogoutSession.setDp(this.mzGrid.getDataProvider());
        mwMerchantLogoutSession.setDetailsDrawer(this.detailsDrawer);
        mwMerchantLogoutSession.setOpened(true);
    }


    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(MerchantsSessionListView) \n");

            List<MWMerchantSessionLog> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("MWMerchant.merchantid"),
                    getTranslation("MWMerchant.merchantcode"),
                    getTranslation("MWMerchant.token"),
                    getTranslation("MWMerchant.createddatetime"),
                    getTranslation("MWMerchant.expiredatetime"),
                    getTranslation("MWMerchant.mobilenumber"),
                    getTranslation("MWMerchant.username"),
                    getTranslation("MWMerchant.businessname"),
                    getTranslation("MWMerchantSession.isexpire"),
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

            for (MWMerchantSessionLog entity : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(entity.getMerchant() != null ? entity.getMerchant().getMerchantid() : "NA");
                row.createCell(index++).setCellValue(entity.getMerchant() != null ? entity.getMerchant().getMerchantcode() : "NA");
                row.createCell(index++).setCellValue(entity.getToken() != null ? entity.getToken() : "NA");
                row.createCell(index++).setCellValue(entity.getCreatedatetime() != null ? UIUtils.getLocalDateTimeString(entity.getCreatedatetime()) : "NA");
                row.createCell(index++).setCellValue(entity.getExpiredatetime() != null ? UIUtils.getLocalDateTimeString(entity.getExpiredatetime()) : "NA");
                row.createCell(index++).setCellValue(entity.getMerchant() != null ? entity.getMerchant().getMobilenumber() : "NA");
                row.createCell(index++).setCellValue(entity.getMerchant() != null ? entity.getMerchant().getUsername() : "NA");
                row.createCell(index++).setCellValue(entity.getMerchant() != null ? entity.getMerchant().getBusinessname() : "NA");
                row.createCell(index++).setCellValue(entity.getExpired() != null ? getTranslation(EnumCaptions.YesNoBooleanEnum.valueOfKey(entity.getExpired()).getName()) : "NA");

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