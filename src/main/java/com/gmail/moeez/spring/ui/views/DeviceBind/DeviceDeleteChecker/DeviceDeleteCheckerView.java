package com.gmail.moeez.spring.ui.views.DeviceBind.DeviceDeleteChecker;


import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceDeleteMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerActivityLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.DeviceBindLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.DeviceDeleteRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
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
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceDeleteChecker.DeviceDeleteCheckerSearchForm;
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindChecker.DeviceEnabledCheckerForm;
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
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;

@Route(value = "devicedeletechecker", layout = MainLayout.class)
public class DeviceDeleteCheckerView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(this.getClass());
    private Notification notification = new Notification();

    @Autowired
    private MWCustomerImplementation mwCustomerImplementation;

    @Autowired
    private DeviceDeleteRepositoryImplementation deviceDeleteRepositoryImplementation;

    @Autowired
    private DeviceBindLogImplementation deviceBindLogImplementation;

    @Autowired
    private CMSCustomerImplementation cmsCustomerImplementation;

    @Autowired
    private UserRepositoryImplementation userRepositoryImplementation;


    @Autowired
    private CMSCustomerActivityLoggingImplementation cmsCustomerActivityLoggingImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<DeviceDeleteMakerCheckerHistory> grid;

    public CMSCustomer cu;
    private FlexBoxLayout flexBoxLayout;
    private MWCustomerFilter filter;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private DeviceDeleteMakerCheckerHistory selectedCmsCustomer;
    private DeviceDeleteCheckerSearchForm searchForm;

    public DeviceDeleteCheckerView(MWCustomerImplementation mwCustomerImplementation, DeviceDeleteRepositoryImplementation deviceDeleteRepositoryImplementation, DeviceBindLogImplementation deviceBindLogImplementation) {
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.deviceDeleteRepositoryImplementation =deviceDeleteRepositoryImplementation;
        this.deviceBindLogImplementation =deviceBindLogImplementation;
    }
//    public DeviceBindListView(DeviceDeleteRepositoryImplementation deviceDeleteRepositoryImplementation) {
//        this.deviceDeleteRepositoryImplementation = deviceDeleteRepositoryImplementation;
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
    private void presentSuccessfulNotification(String message){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_START);
        notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        notification.setDuration(10000);
        notification.setText((message));
        notification.setOpened(true);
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

//    private void showDetails(DeviceDeleteMakerCheckerHistory cmsCustomer) {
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
    public void log(DeviceDeleteMakerCheckerHistory entity) {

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
        this.searchForm = new DeviceDeleteCheckerSearchForm(this.deviceDeleteRepositoryImplementation);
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

        Header IDHeader = new Header();
        IDHeader.addClassName("form-header");
        IDHeader.setText("ID");
        Grid.Column ID = grid.addColumn(DeviceDeleteMakerCheckerHistory::getId)
                .setAutoWidth(true)
                .setHeader(IDHeader)
                .setFlexGrow(0)
                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        ID.setKey("ID").setSortProperty("ID").setSortable(true).setResizable(true);

        Header customerIdHeader = new Header();
        customerIdHeader.addClassName("form-header");
        customerIdHeader.setText(getTranslation("MWCustomer.customerId"));
        Grid.Column customerId = grid.addColumn(DeviceDeleteMakerCheckerHistory::getCustomerID)
                .setAutoWidth(true)
                .setHeader(customerIdHeader)
                .setFlexGrow(0)
                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        customerId.setKey("customerId").setSortProperty("customerId").setSortable(true).setResizable(true);

        Header mobileNoHeader = new Header();
        mobileNoHeader.addClassName("form-header");
        mobileNoHeader.setText(getTranslation("MWCustomer.mobileNumber"));
        Grid.Column mobileNo = grid.addColumn(DeviceDeleteMakerCheckerHistory::getMobileNo)
                .setAutoWidth(true)
                .setHeader(mobileNoHeader)
                .setFlexGrow(0)
                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        mobileNo.setKey("mobileNo").setSortProperty("mobileNo").setSortable(true).setResizable(true);

        Header DeviceIDHeader = new Header();
        DeviceIDHeader.addClassName("form-header");
        DeviceIDHeader.setText("Device ID");
        Grid.Column DeviceID = grid.addColumn(history->history.getDeviceId().getDeviceId())
                .setAutoWidth(true)
                .setHeader(DeviceIDHeader)
                .setFlexGrow(0)
                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        DeviceID.setKey("DeviceID").setSortProperty("DeviceID").setSortable(true).setResizable(true);

        Header makerHeader = new Header();
        makerHeader.addClassName("form-header");
        makerHeader.setText(getTranslation("TransactionLog.makerUser"));
        Grid.Column maker = grid.addColumn(DeviceDeleteMakerCheckerHistory::getMakerusername)
                .setAutoWidth(true)
                .setHeader(makerHeader)
                .setFlexGrow(0)
                .setFrozen(true)
                .setTextAlign(ColumnTextAlign.END);
        maker.setKey("maker").setSortProperty("maker").setSortable(true).setResizable(true);


////////////////////////////////////////  1/12/22/////

        Header deviceBindHeader = new Header();
        deviceBindHeader.addClassName("form-header");
        deviceBindHeader.setText(getTranslation("main.Enable/Disable"));
        Grid.Column deviceBind = this.grid.addColumn(new ComponentRenderer<>(this::showDeleteViewIcon))
                .setAutoWidth(true)
                .setHeader(deviceBindHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        deviceBind.setWidth("100px");
        deviceBind.setKey("editIcon").setResizable(true);
        deviceBind.setVisible(true);


        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("MWCustomer.customerType"));
//        customerTypeHeader.setMinWidth("800px");
//        customerTypeHeader.setWidth("950px");


        return grid;
    }

    private Component showDeleteViewIcon(DeviceDeleteMakerCheckerHistory entity) {
        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.MINUS_CIRCLE_O);

        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            Logger.info("The CustomerStatusForm Started \n");

            entity.setCheck_time(LocalDateTime.now());
            entity.setCheckerstatus("1");
            entity.setCheckerusername(((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());

            this.deviceBindLogImplementation.deletebyDeviceId(entity.getDeviceId().getId());
            this.deviceDeleteRepositoryImplementation.save(entity);
            presentSuccessfulNotification("Deleted Successfully"  + "\n");

//            this.grid.getDataProvider().refreshAll();
//            showUpdateStatus(entity);
        });
        this.grid.getDataProvider().refreshAll();

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }
    /////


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