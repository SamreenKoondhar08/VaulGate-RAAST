package com.gmail.moeez.spring.ui.views.DeviceBind.GlobalDeviceBindChecker;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindGlobalAuditLogging;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.GlobalDeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.MWSessionConfig;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Repositories.MWSessionLogRepository;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.*;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerActivityLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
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
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindChecker.DeviceBindCheckerSearchForm;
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
import java.time.format.DateTimeFormatter;
import java.util.Optional;

//public class GlobalDeviceBindCheckerListView {

    @Route(value = "globaldevicebindchecker", layout = MainLayout.class)
    public class GlobalDeviceBindCheckerListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
        protected MyLogger Logger = MyLogger.getLogger(this.getClass());
        private Notification notification = new Notification();

        @Autowired
        private MWCustomerImplementation mwCustomerImplementation;

        @Autowired
        private GlobalDeviceBindRepositoryImplementation deviceBindRepositoryImplementation;

        @Autowired
        private CMSCustomerImplementation cmsCustomerImplementation;

        @Autowired
        private UserRepositoryImplementation userRepositoryImplementation;


        @Autowired
        private CMSCustomerActivityLoggingImplementation cmsCustomerActivityLoggingImplementation;

        private MZGrid mzGrid;
        private PaginatedGrid<GlobalDeviceBindMakerCheckerHistory> grid;

        public CMSCustomer cu;
        private FlexBoxLayout flexBoxLayout;
        private MWCustomerFilter filter;
        private Integer PageSize = 10;
        private DetailsDrawer detailsDrawer;
        private DetailsDrawerHeader detailsDrawerHeader;
        private GlobalDeviceBindMakerCheckerHistory selectedCmsCustomer;
        private GlobalDeviceBindSearchForm searchForm;
        private GlobalDeviceBindRepositoryImplementation globalDeviceBindRepositoryImplementation;
        private String checkerStatusVal;
        private MWSessionLogRepository mwSessionLogRepository;
        private String previousStatus;
        private DeviceDeleteRepositoryImplementation deviceDeleteRepositoryImplementation;
        private DeviceBindGlobalAuditLoggingImplementation deviceBindGlobalAuditLoggingImplementation;

        public GlobalDeviceBindCheckerListView(MWCustomerImplementation mwCustomerImplementation, GlobalDeviceBindRepositoryImplementation globalDeviceBindRepositoryImplementation, MWSessionLogRepository mwSessionLogRepository, DeviceBindGlobalAuditLoggingImplementation deviceBindGlobalAuditLoggingImplementation) {
            this.mwCustomerImplementation = mwCustomerImplementation;
            this.mwSessionLogRepository =mwSessionLogRepository;
            this.globalDeviceBindRepositoryImplementation =globalDeviceBindRepositoryImplementation;
            this.deviceDeleteRepositoryImplementation =deviceDeleteRepositoryImplementation;
            this.deviceBindGlobalAuditLoggingImplementation =deviceBindGlobalAuditLoggingImplementation;
        }
//    public DeviceBindListView(GlobalDeviceBindRepositoryImplementation globalDeviceBindRepositoryImplementation) {
//        this.globalDeviceBindRepositoryImplementation = globalDeviceBindRepositoryImplementation;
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

        }


        ////// Added by Hiba 17 Nov for logs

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
            this.searchForm = new GlobalDeviceBindSearchForm(this.globalDeviceBindRepositoryImplementation);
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
            customerIdHeader.setText(getTranslation("DeviceBind.MakerUser"));
            Grid.Column customerId = this.grid.addColumn(GlobalDeviceBindMakerCheckerHistory::getMakerUsername)
                    .setAutoWidth(true)
                    .setFrozen(true)
                    .setHeader(customerIdHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.END);
            customerId.setWidth("100px");
            customerId.setKey("customerId").setSortProperty("customerId").setSortable(true).setResizable(true);

            Header mobileNumberHeader = new Header();
            mobileNumberHeader.addClassName("form-header");
            mobileNumberHeader.setText(getTranslation("DeviceBind.CreatedAt"));
            Grid.Column mobileNumber = grid.addColumn(GlobalDeviceBindMakerCheckerHistory::getMakeTime)
                    .setAutoWidth(true)
                    .setHeader(mobileNumberHeader)
                    .setFlexGrow(0)
                    .setFrozen(true)
                    .setTextAlign(ColumnTextAlign.END);
            mobileNumber.setKey("MobileNumber").setSortProperty("MobileNumber").setSortable(true).setResizable(true);

            Header reasonHeader = new Header();
            reasonHeader.addClassName("form-header");
            reasonHeader.setText(getTranslation("DeviceBind.RequestedStatus"));
            Grid.Column reason = grid.addColumn(globalDeviceBindMakerCheckerHistory ->
                            globalDeviceBindMakerCheckerHistory.getGlobalDeviceBindCheck() == 1  ? "ON" : "OFF")
                    .setAutoWidth(true)
                    .setHeader(reasonHeader)
                    .setFlexGrow(0)
                    .setFrozen(true)
                    .setTextAlign(ColumnTextAlign.END);
            reason.setKey("reason").setSortProperty("reason").setSortable(true).setResizable(true);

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

//            Header deviceBindHeader = new Header();
//            deviceBindHeader.addClassName("form-header");
//            deviceBindHeader.setText(getTranslation("main.Enable/Disable"));
//            Grid.Column deviceBind = this.grid.addColumn(new ComponentRenderer<>(this::showEditViewIcon))
//                    .setAutoWidth(true)
//                    .setHeader(deviceBindHeader)
//                    .setFlexGrow(0)
//                    .setTextAlign(ColumnTextAlign.END);
//            deviceBind.setWidth("100px");
//            deviceBind.setKey("editIcon").setResizable(true);
//            deviceBind.setVisible(true);

            Header approveHeader = new Header();
            approveHeader.addClassName("form-header");
            approveHeader.setText(getTranslation("DeviceBind.Approve"));
            Grid.Column approve = grid.addColumn(new ComponentRenderer<>(this::approveBtn))
                    .setAutoWidth(true)
                    .setHeader(approveHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.END);
            approve.setKey("approve").setSortProperty("approve").setSortable(true).setResizable(true);

            Header rejectHeader = new Header();
            rejectHeader.addClassName("form-header");
            rejectHeader.setText(getTranslation("DeviceBind.Reject"));
            Grid.Column reject = grid.addColumn(new ComponentRenderer<>(this::rejectBtn))
                    .setAutoWidth(true)
                    .setHeader(rejectHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.END);
            reject.setKey("reject").setSortProperty("reject").setSortable(true).setResizable(true);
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

        private Component approveBtn(GlobalDeviceBindMakerCheckerHistory entity){
            Logger.info("approve");
            Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.EDIT);
            UIUtils.setTextColor("var(--default-primary-color)", button);

            button.addClickListener(event -> {
                Logger.info("The CustomerStatusForm Started \n");
//            this.detailsDrawer.setVisible(true);
                this.checkerStatusVal = "1";
                Logger.info("approve this.checkerStatusVal"+this.checkerStatusVal);
                makerStatus(entity,this.checkerStatusVal);
            });
//        ListItem item = new ListItem("", button);
//        item.setPadding(Vertical.XS);
//        item.setSpacing(Right.M);
            return button;
        }

        private Component rejectBtn(GlobalDeviceBindMakerCheckerHistory entity){
            Logger.info("reject");
            Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.EDIT);
            UIUtils.setTextColor("var(--default-primary-color)", button);

            button.addClickListener(event -> {
                this.checkerStatusVal = "2";
                Logger.info("The CustomerStatusForm Started \n");
//            this.detailsDrawer.setVisible(true);
                Logger.info("reject this.checkerStatusVal"+this.checkerStatusVal);
                makerStatus(entity,this.checkerStatusVal);
            });
//        ListItem item = new ListItem("", button);
//        item.setPadding(Vertical.XS);
//        item.setSpacing(Right.M);
            return button;
        }

        private void makerStatus(GlobalDeviceBindMakerCheckerHistory globalDeviceBindMakerCheckerHistory,String checkerStatusVal){
            try {
                globalDeviceBindMakerCheckerHistory.setCheckerStatus(checkerStatusVal);
                globalDeviceBindMakerCheckerHistory.setCheckerUsername(((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());
                globalDeviceBindMakerCheckerHistory.setCheckTime(LocalDateTime.now());
                globalDeviceBindRepositoryImplementation.save(globalDeviceBindMakerCheckerHistory);

                try{

                    Optional<MWSessionConfig> optionalEntity = mwSessionLogRepository.findByCustomerId();
                    MWSessionConfig entity = optionalEntity.get();
                    this.previousStatus= entity.getDeviceBinding();
                    entity.setDeviceBinding(String.valueOf(globalDeviceBindMakerCheckerHistory.getGlobalDeviceBindCheck()));
                    mwSessionLogRepository.save(entity);


                    DeviceBindGlobalAuditLogging deviceBindGlobalAuditLogging =new DeviceBindGlobalAuditLogging();

                    deviceBindGlobalAuditLogging.setPreviousStatus(this.previousStatus);
                    deviceBindGlobalAuditLogging.setUpdatedStatus(entity.getDeviceBinding());
                    deviceBindGlobalAuditLogging.setUpdate_user((User) SpringVaadinSession.getCurrent().getAttribute("User"));
                    deviceBindGlobalAuditLogging.setUpdateDateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));
                    Logger.info("PreviousStatus: "+this.previousStatus+" Updated Status: "+entity.getDeviceBinding()+
                            " User: " + SpringVaadinSession.getCurrent().getAttribute("User") + " TIME: " +
                            LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));
                    deviceBindGlobalAuditLoggingImplementation.save(deviceBindGlobalAuditLogging);
                    if(checkerStatusVal == "1"){
                        presentSuccessfulNotification("Approved");
                    }
                    else{
                        presentUnsucessfulNotification("Rejected");
                    }

                }
                catch (Exception e ){
                    Logger.info("Exception:" + e);
                }
            }
            catch (Exception e){
                Logger.info("Exception:" + e);
            }
            this.mzGrid.getDataProvider().refreshAll();





        }

        private void presentSuccessfulNotification(String message) {
            Notification notification = new Notification();
            notification.setPosition(Notification.Position.BOTTOM_START);
            notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
            notification.setDuration(10000);
            notification.setText(message);
            notification.setOpened(true);
        }

        private void presentUnsucessfulNotification(String message) {
            Notification notification = new Notification();
            notification.setPosition(Notification.Position.BOTTOM_END);
            notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
            notification.setDuration(10000);
            notification.setText(message);
            notification.setOpened(true);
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
//}
