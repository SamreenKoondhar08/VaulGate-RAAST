    package com.gmail.moeez.spring.ui.views.DeviceBind;

    import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindGlobalAuditLogging;
    import com.gmail.moeez.spring.Backend.Models.DeviceBind.GlobalDeviceBindMakerCheckerHistory;
    import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
    import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
    import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
    import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogsAuditLogging;
    import com.gmail.moeez.spring.Backend.Models.User.User;
    import com.gmail.moeez.spring.Backend.Repositories.MWCustDeviceBindConfigRepository;
    import com.gmail.moeez.spring.Backend.Repositories.MWCustDeviceLogRepository;
    import com.gmail.moeez.spring.Backend.RepositoryImplementations.*;
    import com.gmail.moeez.spring.ui.util.FontSize;
    import com.gmail.moeez.spring.ui.util.TextColor;
    import com.vaadin.flow.component.html.Label;
    import com.vaadin.flow.component.html.Div;
    import com.vaadin.flow.component.orderedlayout.FlexComponent;
    import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
    import com.gmail.moeez.spring.Backend.Models.MWSessionConfig;
    import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindConfig;
    import com.gmail.moeez.spring.Backend.Repositories.MWSessionLogRepository;
    import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.DeviceBindLogImplementation;
    import com.gmail.moeez.spring.ui.components.DialogBasic.DialogBasic;
    import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
    import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
    import com.gmail.moeez.spring.Backend.Models.User.UserAction;
    import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerActivityLoggingImplementation;
    import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerImplementation;
    import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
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
    import com.vaadin.flow.component.orderedlayout.VerticalLayout;
    import com.vaadin.flow.component.textfield.NumberField;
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
    import com.vaadin.flow.component.dialog.Dialog;

    import java.awt.*;
    import java.io.*;
    import java.time.LocalDateTime;
    import java.time.format.DateTimeFormatter;
    import java.util.List;
    import java.util.Optional;
    import java.util.stream.Collectors;

    @Route(value = "devicebind", layout = MainLayout.class)
    public class DeviceBindListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
        protected MyLogger Logger = MyLogger.getLogger(this.getClass());
        private Notification notification = new Notification();

        @Autowired
        private MWCustomerImplementation mwCustomerImplementation;

        @Autowired
        private MWSessionLogRepository mwSessionLogRepository;

        @Autowired
        private MWCustDeviceBindConfigRepository mwCustDeviceBindConfigRepository;

        @Autowired
        private DeviceBindRepositoryImplementation deviceBindRepositoryImplementation;

        @Autowired
        private CMSCustomerImplementation cmsCustomerImplementation;

        @Autowired
        private UserRepositoryImplementation userRepositoryImplementation;

        @Autowired
        private DeviceBindLogImplementation deviceBindLogImplementation;

        @Autowired
        private DeviceDeleteRepositoryImplementation deviceDeleteRepositoryImplementation;

        @Autowired
        private CMSCustomerActivityLoggingImplementation cmsCustomerActivityLoggingImplementation;

        @Autowired
        private MWCustDeviceLogRepository mwCustDeviceLogRepository;



        @Autowired
        private DeviceBindGlobalAuditLoggingImplementation deviceBindGlobalAuditLoggingImplementation;




        private MZGrid mzGrid;
        private PaginatedGrid<MWCustomerSearchEntity> grid;
    //    private PaginatedGrid<MWCustDeviceBindLog> gridDevice;

        public CMSCustomer cu;
        private FlexBoxLayout flexBoxLayout;
        private MWCustomerFilter filter;
        private Integer PageSize = 10;
        private DetailsDrawer detailsDrawer;
        private DetailsDrawerHeader detailsDrawerHeader;
        private MWCustomerSearchEntity selectedCmsCustomer;
        private DeviceBindSearchForm searchForm;
        private Button globalBtn ;
        private Button limitBtn ;
        private Button statusBtn;
        private Button maxBtn;
        private Label Heading;
        private String PreviousStatus;
        private NumberField numberField;
        private GlobalDeviceBindRepositoryImplementation globalDeviceBindRepositoryImplementation;
        private GlobalDeviceBindMakerCheckerHistory pendingChecker;

        private List<MWSessionConfig> deleteList;

        public DeviceBindListView(MWCustomerImplementation mwCustomerImplementation, DeviceBindRepositoryImplementation deviceBindRepositoryImplementation, DeviceBindLogImplementation deviceBindLogImplementation,
                                  MWSessionLogRepository mwSessionLogRepository, MWCustDeviceBindConfigRepository mwCustDeviceBindConfigRepository, MWCustDeviceLogRepository mwCustDeviceLogRepository,
                                  DeviceBindGlobalAuditLoggingImplementation deviceBindGlobalAuditLoggingImplementation, GlobalDeviceBindRepositoryImplementation globalDeviceBindRepositoryImplementation) {
            this.mwCustomerImplementation = mwCustomerImplementation;
            this.deviceBindLogImplementation=deviceBindLogImplementation;
            this.mwCustDeviceLogRepository =mwCustDeviceLogRepository ;
            this.mwSessionLogRepository =mwSessionLogRepository;
            this.mwCustDeviceBindConfigRepository =mwCustDeviceBindConfigRepository;
            this.deviceDeleteRepositoryImplementation =deviceDeleteRepositoryImplementation;
            this.globalDeviceBindRepositoryImplementation =globalDeviceBindRepositoryImplementation;


            this.deviceBindRepositoryImplementation =deviceBindRepositoryImplementation;

//            this.deviceBindGlobalAuditLogging =deviceBindGlobalAuditLogging;
            this.deviceBindGlobalAuditLoggingImplementation =deviceBindGlobalAuditLoggingImplementation;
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

        private void showDetails(MWCustomerSearchEntity cmsCustomer) {
            if (cmsCustomer != null) {
    //        Make detail drawer object
                detailsDrawer.setContent(new DeviceBindSliderDetails(cmsCustomer));
                /// Added by Hiba 17 Nov for logs
                log(cmsCustomer);
                ///
                detailsDrawer.show();
                secLog(UserAction.VIEW, cmsCustomer);
            }
        }

        ////// Added by Hiba 17 Nov for logs
        public void log(MWCustomerSearchEntity entity) {

            Logger.info("The Customer Grid selected , mobile number: " + entity.getMobileNumber() + "\n");

        }
        /////


    //    private Component createContent() {
    //        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid(),createGlobalBtn());
    //        this.searchForm.setMzGrid(this.mzGrid);
    //
    //        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
    //        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
    //        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
    //        return flexBoxLayout;
    //    }

        private Component createContent() {
            // Create a horizontal layout to hold the search form and the button
    //        HorizontalLayout searchAndButtonLayout = new HorizontalLayout(createSearchForm(), createGlobalBtn(),createLimitBtn());
            HorizontalLayout searchAndButtonLayout = new HorizontalLayout(createSearchForm(),createButtonWithHeading("Global Setting Device Binding", createGlobalBtn()),
                    createButtonWithHeading("Max Device Limit Setting", createLimitBtn()));
            searchAndButtonLayout.setAlignItems(FlexComponent.Alignment.CENTER); // Center items vertically
            searchAndButtonLayout.setWidthFull(); // Ensure it takes full width

            // Set margin and spacing as needed
            searchAndButtonLayout.setMargin(false);
            searchAndButtonLayout.setSpacing(true);

            flexBoxLayout = new FlexBoxLayout(searchAndButtonLayout, createMZGrid());
            this.searchForm.setMzGrid(this.mzGrid);

            flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
            flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
            flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
            return flexBoxLayout;
        }
        private Component createButtonWithHeading(String headingText, Component buttonComponent) {
            // Create the heading
    //        H3 heading = new H3(headingText);
    //        Label label = new Label(headingText);
            this.Heading=UIUtils.createH6Label(headingText);
            this.Heading.getStyle().set("margin", "0");

            // Create a layout for the button with border styling
            Div buttonContainer = new Div(buttonComponent);
//            buttonContainer.getStyle().set("border", "1px solid #ccc");
            buttonContainer.getStyle().set("padding", "5px");
//            buttonContainer.getStyle().set("border-radius", "5px");
            buttonContainer.getStyle().set("display", "inline-block");

            // Create a vertical layout to stack heading and button
            VerticalLayout layout = new VerticalLayout(this.Heading, buttonContainer);
            layout.setAlignItems(FlexComponent.Alignment.CENTER);
            layout.setSpacing(false);
            layout.setPadding(false);

            return layout;
        }


        private Component createSearchForm() {
            this.searchForm = new DeviceBindSearchForm(this.mwCustomerImplementation,this.deviceBindLogImplementation);
            FlexBoxLayout content = new FlexBoxLayout(this.searchForm);
            content.setPadding(Horizontal.XS, Vertical.S);
            return content;
        }

        private Component createGlobalBtn() {
            globalBtn = UIUtils.createPrimaryButton(getTranslation("main.Global"));
            globalBtn.addClassName("custom-primary-button");
            globalBtn.getStyle().set("margin-left", "auto");  // Move button to the right
            globalBtn.getStyle().set("font-size", "small");  // Adjust button size
            globalBtn.getStyle().set("padding", "4px 8px");  // Adjust padding for smaller button
            Optional<MWSessionConfig> optionalEntity = mwSessionLogRepository.findByCustomerId();
            MWSessionConfig entity = optionalEntity.get();
            PreviousStatus= entity.getDeviceBinding();

            this.pendingChecker=this.globalDeviceBindRepositoryImplementation.findGlobalDeviceBindPendingChecker();


                    if(this.pendingChecker != null){
                        statusBtn = UIUtils.createPrimaryButton("Pending from Checker");
                        statusBtn.setDisableOnClick(true);
                        statusBtn.addClassName("disabled-color");
                        statusBtn.getStyle().set("font-size", "small");  // Adjust button size
                        statusBtn.getStyle().set("padding", "4px 8px");  // Adjust padding for smaller button

                    }
                    else{
                        if ("1".equals(entity.getDeviceBinding())) {
                            statusBtn = UIUtils.createPrimaryButton("ON");
                            statusBtn.addClassName("custom-active-button");
                            statusBtn.getStyle().set("font-size", "small");  // Adjust button size
                            statusBtn.getStyle().set("padding", "4px 8px");  // Adjust padding for smaller button
                        }
                        else{
                            statusBtn = UIUtils.createPrimaryButton("OFF");
                            statusBtn.addClassName("custom-inactive-button");
                            statusBtn.getStyle().set("font-size", "small");  // Adjust button size
                            statusBtn.getStyle().set("padding", "4px 8px");  // Adjust padding for smaller button
                        }
                    }




            globalBtn.addClickListener(event -> {
                Dialog confirmDialog = new Dialog();
                confirmDialog.setCloseOnEsc(false);
                confirmDialog.setCloseOnOutsideClick(false);

                confirmDialog.add(new com.vaadin.flow.component.html.Label("Are you sure you want to change the global device-bind setting?"));
                globalBtn = UIUtils.createPrimaryButton(getTranslation("main.Global"));

                Button confirmButton = new Button("Confirm", e -> {
                    globalBtn.addClassName("custom-primary-button");

                    GlobalDeviceBindMakerCheckerHistory globalDeviceBindMakerCheckerHistory= new GlobalDeviceBindMakerCheckerHistory();

                    globalDeviceBindMakerCheckerHistory.setMakerUsername(((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());
                    globalDeviceBindMakerCheckerHistory.setMakerStatus("1");
                    globalDeviceBindMakerCheckerHistory.setMakeTime(LocalDateTime.now());
                    globalDeviceBindMakerCheckerHistory.setCheckerStatus("0");
                    if ("1".equals(entity.getDeviceBinding())) {
                        globalDeviceBindMakerCheckerHistory.setGlobalDeviceBindCheck(0);
                        Logger.info("switched to off"+globalDeviceBindMakerCheckerHistory.getGlobalDeviceBindCheck());
                    }
                    else{
                        globalDeviceBindMakerCheckerHistory.setGlobalDeviceBindCheck(1);
                        Logger.info("switched to on"+globalDeviceBindMakerCheckerHistory.getGlobalDeviceBindCheck());
                    }

                    this.globalDeviceBindRepositoryImplementation.save(globalDeviceBindMakerCheckerHistory);
//                    statusBtn = UIUtils.createPrimaryButton();
                    statusBtn.setText("Pending from Checker");
                    statusBtn.setDisableOnClick(true);
                    statusBtn.addClassName("disabled-color");
                    Logger.info("statusBtn"+statusBtn.getText());

//                    DeviceBindGlobalAuditLogging deviceBindGlobalAuditLogging =new DeviceBindGlobalAuditLogging();
//
//                    deviceBindGlobalAuditLogging.setPreviousStatus(this.PreviousStatus);
//                    deviceBindGlobalAuditLogging.setUpdatedStatus(entity.getDeviceBinding());
//                    deviceBindGlobalAuditLogging.setUpdate_user((User) SpringVaadinSession.getCurrent().getAttribute("User"));
//                    deviceBindGlobalAuditLogging.setUpdateDateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));
//                    Logger.info("PreviousStatus: "+this.PreviousStatus+" Updated Status: "+entity.getDeviceBinding()+
//                            " User: " + SpringVaadinSession.getCurrent().getAttribute("User") + " TIME: " +
//                            LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));
//                    this.deviceBindGlobalAuditLoggingImplementation.save(deviceBindGlobalAuditLogging);
                    confirmDialog.close();
                });

                Button cancelButton = new Button("Cancel", e -> confirmDialog.close());

                HorizontalLayout buttonsLayout = new HorizontalLayout(confirmButton, cancelButton);
                confirmDialog.add(buttonsLayout);

                confirmDialog.open();
            });
            HorizontalLayout buttonLayout = new HorizontalLayout(globalBtn, statusBtn);  // Add both buttons to a layout
            return buttonLayout;
//            return globalBtn;
        }


//        private Component createGlobalBtn() {
//            globalBtn = UIUtils.createPrimaryButton(getTranslation("main.Global"));
//            globalBtn.addClassName("custom-primary-button");
//            globalBtn.getStyle().set("margin-left", "auto");  // Move button to the right
//            globalBtn.getStyle().set("font-size", "small");  // Adjust button size
//            globalBtn.getStyle().set("padding", "4px 8px");  // Adjust padding for smaller button
//            Optional<MWSessionConfig> optionalEntity = mwSessionLogRepository.findByCustomerId();
//            MWSessionConfig entity = optionalEntity.get();
//            PreviousStatus= entity.getDeviceBinding();
//            if ("1".equals(entity.getDeviceBinding())) {
//                statusBtn = UIUtils.createPrimaryButton("ON");
//                statusBtn.addClassName("custom-active-button");
//                statusBtn.getStyle().set("font-size", "small");  // Adjust button size
//                statusBtn.getStyle().set("padding", "4px 8px");  // Adjust padding for smaller button
//            }
//            else{
//                statusBtn = UIUtils.createPrimaryButton("OFF");
//                statusBtn.addClassName("custom-inactive-button");
//                statusBtn.getStyle().set("font-size", "small");  // Adjust button size
//                statusBtn.getStyle().set("padding", "4px 8px");  // Adjust padding for smaller button
//            }
//            globalBtn.addClickListener(event -> {
//                Dialog confirmDialog = new Dialog();
//                confirmDialog.setCloseOnEsc(false);
//                confirmDialog.setCloseOnOutsideClick(false);
//
//                confirmDialog.add(new com.vaadin.flow.component.html.Label("Are you sure you want to change the global device-bind setting?"));
//                globalBtn = UIUtils.createPrimaryButton(getTranslation("main.Global"));
//
//                Button confirmButton = new Button("Confirm", e -> {
//                    globalBtn.addClassName("custom-primary-button");
//
//                    if (optionalEntity.isPresent()) {
//
//                        Logger.info("Global Device Bind Log(): status" + entity.getDeviceBinding() + "Current Status : enabled is "+
//                                "1".equals(entity.getDeviceBinding()) + "Updated By:" + SpringVaadinSession.getCurrent().getAttribute("User")
//                        +"Updated Time: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));
//                        if ("1".equals(entity.getDeviceBinding())) {
//                            entity.setDeviceBinding("0");
//                            presentSuccessfulNotification("Global device-bind is off now");
//                        } else {
//                            entity.setDeviceBinding("1");
//                            presentSuccessfulNotification("Global device-bind is on now");
//                        }
////                        mwSessionLogRepository.save(entity);
//                        UI.getCurrent().getPage().reload();
//                    }
////                    DeviceBindGlobalAuditLogging deviceBindGlobalAuditLogging =new DeviceBindGlobalAuditLogging();
////
////                    deviceBindGlobalAuditLogging.setPreviousStatus(this.PreviousStatus);
////                    deviceBindGlobalAuditLogging.setUpdatedStatus(entity.getDeviceBinding());
////                    deviceBindGlobalAuditLogging.setUpdate_user((User) SpringVaadinSession.getCurrent().getAttribute("User"));
////                    deviceBindGlobalAuditLogging.setUpdateDateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));
////                    Logger.info("PreviousStatus: "+this.PreviousStatus+" Updated Status: "+entity.getDeviceBinding()+
////                            " User: " + SpringVaadinSession.getCurrent().getAttribute("User") + " TIME: " +
////                            LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));
////                    this.deviceBindGlobalAuditLoggingImplementation.save(deviceBindGlobalAuditLogging);
//                    confirmDialog.close();
//                });
//
//                Button cancelButton = new Button("Cancel", e -> confirmDialog.close());
//
//                HorizontalLayout buttonsLayout = new HorizontalLayout(confirmButton, cancelButton);
//                confirmDialog.add(buttonsLayout);
//
//                confirmDialog.open();
//            });
//            HorizontalLayout buttonLayout = new HorizontalLayout(globalBtn, statusBtn);  // Add both buttons to a layout
//            return buttonLayout;
////            return globalBtn;
//        }
//        private void saveObjects(SMSOTPLogs entity) {
//            SMSOTPLogs smsotpLogs = this.smsOTPLogsImplementation.findById(entity.getId());
//
//            SMSOTPLogsAuditLogging smsotpLogsAuditLogging = new SMSOTPLogsAuditLogging();
//
//            smsotpLogsAuditLogging.setCustomerType(smsotpLogs.getCustomerType());
//            smsotpLogsAuditLogging.setMobileNumber(smsotpLogs.getMobileNumber());
//            smsotpLogsAuditLogging.setReason(smsotpLogs.getReason());
//            smsotpLogsAuditLogging.setSmsMessage(smsotpLogs.getSmsMessage());
//            smsotpLogsAuditLogging.setUpdate_user((User) SpringVaadinSession.getCurrent().getAttribute("User"));
//            smsotpLogsAuditLogging.setUpdateDateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")));
//
//            this.smsOTPAuditLoggingImplementation.save(smsotpLogsAuditLogging);
//        }
        private Component createLimitBtn() {
            limitBtn = UIUtils.createPrimaryButton(getTranslation("main.Limit"));
            limitBtn.addClassName("custom-primary-button");
            limitBtn.getStyle().set("margin-left", "auto");  // Move button to the right
            limitBtn.getStyle().set("font-size", "small");  // Adjust button size
            limitBtn.getStyle().set("padding", "4px 8px");  // Adjust padding for smaller button
            Optional<MWCustDeviceBindConfig> optionalEntity = mwCustDeviceBindConfigRepository.findByFirstId();
            MWCustDeviceBindConfig entity = optionalEntity.get();
            maxBtn = UIUtils.createPrimaryButton(entity.getMaxAllowedDevices());
            maxBtn.addClassName("custom-active-button");
            maxBtn.getStyle().set("font-size", "small");  // Adjust button size
            maxBtn.getStyle().set("padding", "4px 8px");  // Adjust padding for smaller button

            limitBtn.addClickListener(event -> {
                Dialog confirmDialog = new Dialog();

                NumberField numberField = new NumberField();
                numberField.getStyle().set("padding","10px");
                numberField.setLabel("Set max devices");
                numberField.getElement().executeJs(
                        "this.addEventListener('keydown', function(e) {" +
                                "  if (!['ArrowUp', 'ArrowDown', 'Backspace', 'Delete', 'Tab'].includes(e.key)) {" +
                                "    if (!/\\d/.test(e.key)) {" +
                                "      e.preventDefault();" +
                                "    }" +
                                "  }" +
                                "});"
                );

                numberField.setMin(0);
                numberField.setStep(1);
                numberField.setMax(100);
                confirmDialog.setCloseOnEsc(false);
                confirmDialog.setCloseOnOutsideClick(false);
                confirmDialog.add(numberField);
                Button confirmButton = UIUtils.createPrimaryButton("Confirm");

    //            confirmDialog.add(new com.vaadin.flow.component.html.Label("Are you sure you want to change the global device-bind setting?"));
                limitBtn = UIUtils.createPrimaryButton(getTranslation("main.Limit"));
                    if (optionalEntity.isPresent()) {
//                        MWCustDeviceBindConfig entity = optionalEntity.get();

                        System.out.println("optionalEntity.get(): " + entity.getMaxAllowedDevices());

                        numberField.setPlaceholder(entity.getMaxAllowedDevices());
                        confirmButton.addClickListener(e->{

                            if (numberField.getValue() != null){
                                int maxDevices = numberField.getValue().intValue(); // Convert to integer
    //                            entity.setMaxAllowedDevices(String.valueOf(maxDevices)); // Convert to string
                            entity.setMaxAllowedDevices(String.valueOf(maxDevices));
                            presentSuccessfulNotification("Max Allowed Device Changed");
                            mwCustDeviceBindConfigRepository.save(entity);
                                UI.getCurrent().getPage().reload();
                            }
                            confirmDialog.close();
                        });

                    }

                Button cancelButton = new Button("Cancel", e -> confirmDialog.close());

                HorizontalLayout buttonsLayout = new HorizontalLayout(confirmButton, cancelButton);
                confirmDialog.add(buttonsLayout);

                confirmDialog.open();
            });
            HorizontalLayout buttonLayout = new HorizontalLayout(limitBtn, maxBtn);  // Add both buttons to a layout
            return buttonLayout;
//            return limitBtn;
        }


        private Component createMZGrid() {
            this.mzGrid = new MZGrid(createGrid(), this.PageSize);
            this.mzGrid.getMZGridWithHeader().setVisible(false);
            this.mzGrid.getGrid().setRowsDraggable(false);
            this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
//                makeExcelFile();
            this.mzGrid.DownloadExcelFileButton.setEnabled(true);
            });

            return this.mzGrid;
        }
    //    private Component createMZGridDevice() {
    //
    //        this.mzGrid = new MZGrid(createGridDevice(), this.PageSize);
    //        this.mzGrid.getMZGridWithHeader().setVisible(false);
    //        this.mzGrid.getGrid().setRowsDraggable(false);
    //        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
    //            makeExcelFile();
    //            this.mzGrid.DownloadExcelFileButton.setEnabled(true);
    //        });
    //
    //        return this.mzGrid;
    //    }
    //    private PaginatedGrid createGridDevice() {
    //        this.gridDevice = new PaginatedGrid<>();
    //
    //        this.gridDevice.setSelectionMode(Grid.SelectionMode.SINGLE);
    //        Header mobileNumberHeader = new Header();
    //        mobileNumberHeader.addClassName("form-header");
    //        mobileNumberHeader.setText(getTranslation("MWCustomer.mobileNumber"));
    //        Grid.Column mobileNumber = gridDevice.addColumn(MWCustDeviceBindLog::getDeviceId)
    //                .setAutoWidth(true)
    //                .setHeader(mobileNumberHeader)
    //                .setFlexGrow(0)
    //                .setFrozen(true)
    //                .setTextAlign(ColumnTextAlign.END);
    //        mobileNumber.setKey("MobileNumber").setSortProperty("MobileNumber").setSortable(true).setResizable(true);
    //
    //
    //        return gridDevice;
    //    }
        private PaginatedGrid createGrid() {
            this.grid = new PaginatedGrid<>();

            this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

            this.grid.addItemClickListener(e -> {
                this.selectedCmsCustomer = e.getItem();


                if (UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUSTOMER_VIEW)) {
                    showDetails(e.getItem());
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



            ComponentRenderer<Badge, MWCustomerSearchEntity> customerTypeBadge = new ComponentRenderer<>(
                    mwCustomerSearchEntity -> {
                        return new Badge(makeCustomerType(mwCustomerSearchEntity), EnumCaptions.YesNoEnum.YES.getTheme());
                    }
            );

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
            deviceBindHeader.setText(getTranslation("main.UnBind"));
            Grid.Column deviceBind = this.grid.addColumn(new ComponentRenderer<>(this::showEditViewIcon))
                    .setAutoWidth(true)
                    .setHeader(deviceBindHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.END);
            deviceBind.setWidth("100px");
            deviceBind.setKey("editIcon").setResizable(true);
            deviceBind.setVisible(true);

            Header myDeviceBindHeader = new Header();
            myDeviceBindHeader.addClassName("form-header");
            myDeviceBindHeader.setText(getTranslation("main.Device"));
            Grid.Column myDeviceBind = this.grid.addColumn(new ComponentRenderer<>(this::showDeviceIcon))
                    .setAutoWidth(true)
                    .setHeader(myDeviceBindHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.END);
            myDeviceBind.setWidth("100px");
            myDeviceBind.setKey("editIconDevice").setResizable(true);
            myDeviceBind.setVisible(true);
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
            Grid.Column isMigrated = grid.addColumn(cmsCustomer -> cmsCustomer.getIsMigrated() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(String.valueOf(cmsCustomer.getIsMigrated().equals("1") ? true : false)).getName()) : "NA")
                    .setAutoWidth(true)
                    .setHeader(isMigratedHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.END);
            isMigrated.setKey("isMigrated").setSortProperty("isMigrated").setSortable(true).setResizable(true);

            Header isMigrateActiveHeader = new Header();
            isMigrateActiveHeader.addClassName("form-header");
            isMigrateActiveHeader.setText(getTranslation("MWCustomer.isMigrateActive"));
            Grid.Column isMigrateActive = grid.addColumn(cmsCustomer -> cmsCustomer.getIsMigratedActive() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(String.valueOf(cmsCustomer.getIsMigratedActive().equals("1") ? true : false)).getName()) : "NA")
                    .setAutoWidth(true)
                    .setHeader(isMigrateActiveHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.END);
            isMigrateActive.setKey("isMigrateActive").setSortProperty("isMigrateActive").setSortable(true).setResizable(true);

            Header firstLoginHeader = new Header();
            firstLoginHeader.addClassName("form-header");
            firstLoginHeader.setText(getTranslation("MWCustomer.firstLogin"));
            Grid.Column firstLogin = grid.addColumn(cmsCustomer -> cmsCustomer.getFirstLogin() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(String.valueOf(cmsCustomer.getFirstLogin().equals("1") ? true : false)).getName()) : "NA")
                    .setAutoWidth(true)
                    .setHeader(firstLoginHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.END);
            firstLogin.setKey("firstLogin").setSortProperty("firstLogin").setSortable(true).setResizable(true);

            Header hasWalletHeader = new Header();
            hasWalletHeader.addClassName("form-header");
            hasWalletHeader.setText(getTranslation("MWCustomer.hasWallet"));
            Grid.Column hasWallet = grid.addColumn(cmsCustomer -> cmsCustomer.getHasWallet() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(String.valueOf(cmsCustomer.getHasWallet().equals("1") ? true : false)).getName()) : "NA")
                    .setAutoWidth(true)
                    .setHeader(hasWalletHeader)
                    .setFlexGrow(0)
                    .setTextAlign(ColumnTextAlign.END);
            hasWallet.setKey("hasWallet").setSortProperty("hasWallet").setSortable(true).setResizable(true);

            Header migrateBalanceEnabledHeader = new Header();
            migrateBalanceEnabledHeader.addClassName("form-header");
            migrateBalanceEnabledHeader.setText(getTranslation("MWCustomer.migrateBalanceEnabled"));
            Grid.Column migrateBalanceEnabled = grid.addColumn(cmsCustomer -> cmsCustomer.getMigrateBalanceEnabled() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(String.valueOf(cmsCustomer.getMigrateBalanceEnabled().equals("1") ? true : false)).getName()) : "NA")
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
                        if ("1".equals(entity.getDeviceBindEnabled())) {
                        Logger.info("The CustomerStatusForm Started \n");
                        this.detailsDrawer.setVisible(true);
                        showUpdateStatus(entity);
                        }
                        else{
                            presentSuccessfulNotification("Device Bind is off");
                        }
                    });

                ListItem item = new ListItem("", button);
                item.setPadding(Vertical.XS);
                item.setSpacing(Right.M);
                return item;
            }

        private Component showDeviceIcon(MWCustomerSearchEntity entity) {
            Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.EDIT);
            UIUtils.setTextColor("var(--default-primary-color)", button);

                button.addClickListener(event -> {
                    Logger.info("The My Devices Started \n");
    //                MWCustomerImplementation mwCustomerImplementation, DeviceBindLogImplementation deviceBindLogImplementation
                    this.detailsDrawer.setVisible(true);
                    DialogBasic d1 = new DialogBasic(entity, this.mwCustomerImplementation,
                            grid,this.deviceBindLogImplementation, this.deviceDeleteRepositoryImplementation,
                            button,this.mwCustDeviceLogRepository);
    //                showUpdateStatus(entity);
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

        private void showUpdateStatus(MWCustomerSearchEntity customer) {
            try {
                detailsDrawer.setContent(
                        new DeviceEnabledForm(
                                customer,
                                this.mwCustomerImplementation,
                                this.deviceBindRepositoryImplementation,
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

        public String makeCustomerType(MWCustomerSearchEntity entity) {
            if (entity.getIsMigrated() != null && entity.getMigrateBalanceEnabled() != null) {
                if (entity.getIsMigrated().equals("1")
                        && entity.getIsMigratedActive().equals("0")
                        && entity.getHasWallet().equals("1")
                        && entity.getMigrateBalanceEnabled().equals("0")
                ) {
    //				return getTranslation("MWCustomer.bankClientLoggedIn");
                    return getTranslation(EnumCaptions.CustomerType.bankClientLoggedIn.getName());
                } else if (entity.getIsMigrated().equals("1")
                        && entity.getIsMigratedActive().equals("1")
                        && entity.getHasWallet().equals("0")
                        && entity.getMigrateBalanceEnabled().equals("0")
                ) {
    //				return getTranslation("MWCustomer.bankClientNotLoggedIn");
                    return getTranslation(EnumCaptions.CustomerType.bankClientNotLoggedIn.getName());
                } else if (entity.getIsMigrated().equals("1")
                        && entity.getIsMigratedActive().equals("0")
                        && entity.getHasWallet().equals("1")
                        && entity.getMigrateBalanceEnabled().equals("1")
                ) {
    //				return getTranslation("MWCustomer.nonBankClientLoggedIn");
                    return getTranslation(EnumCaptions.CustomerType.nonBankClientLoggedIn.getName());
                } else if (entity.getIsMigrated().equals("1")
                        && entity.getIsMigratedActive().equals("1")
                        && entity.getHasWallet().equals("0")
                        && entity.getMigrateBalanceEnabled().equals("1")
                ) {
    //				return getTranslation("MWCustomer.nonBankClientNotLoggedIn");
                    return getTranslation(EnumCaptions.CustomerType.nonBankClientNotLoggedIn.getName());
                } else if (entity.getIsMigrated().equals("0")
    //					&& entity.getIsMigratedActive().equals("0")
                        && entity.getHasWallet().equals("1")
    //					&& entity.getMigrateBalanceEnabled().equals("0")
                ) {
    //				return getTranslation("MWCustomer.signUpCustomer");
                    return getTranslation(EnumCaptions.CustomerType.signUpCustomer.getName());
                } else {
                    return "NA";
                }
            } else {
                return "NA";
            }
        }

//        private void makeExcelFile() {
//            try {
//                Logger.info("Making Excel File For Download Grid(CustomerListView) \n");
//
//                List<MWCustomerSearchEntity> list = grid.getDataProvider()
//                        .fetch(new Query<>())
//                        .collect(Collectors.toList());
//
//                XSSFWorkbook workbook = new XSSFWorkbook();
//
//                XSSFSheet sheet = workbook.createSheet("grid");
//                String[] columns = {
//                        getTranslation("MWCustomer.mobileNumber"),
//                        getTranslation("MWCustomer.customerType"),
//
//                        getTranslation("MWCustomer.isMigrated"),
//                        getTranslation("MWCustomer.isMigrateActive"),
//                        getTranslation("MWCustomer.firstLogin"),
//                        getTranslation("MWCustomer.hasWallet"),
//                        getTranslation("MWCustomer.migrateBalanceEnabled"),
//
//                        getTranslation("MWCustomer.Firstname"),
//                        getTranslation("MWCustomer.lastname"),
//                        getTranslation("MWCustomer.cnic"),
//                        getTranslation("MWCustomer.status"),
//                };
//
//
//                int rowNum = 0;
//                Font headerFont = workbook.createFont();
//                headerFont.setBold(true);
//                CellStyle headerCellStyle = workbook.createCellStyle();
//                headerCellStyle.setFont(headerFont);
//                // Create a Row
//                Row headerRow = sheet.createRow(0);
//
//                for (int initializer = 0; initializer < columns.length; initializer++) {
//                    sheet.autoSizeColumn(initializer);
//                    Cell cell = headerRow.createCell(initializer);
//                    cell.setCellValue(columns[initializer]);
//                    cell.setCellStyle(headerCellStyle);
//                }
//
//                for (MWCustomerSearchEntity cmsCustomer : list) {
//                    int index = 0;
//                    Row row = sheet.createRow(++rowNum);
//                    row.createCell(index++).setCellValue(cmsCustomer.getMobileNumber() != null ? cmsCustomer.getMobileNumber() : "NA");
//                    row.createCell(index++).setCellValue(makeCustomerType(cmsCustomer));
//
//                    row.createCell(index++).setCellValue(cmsCustomer.getIsMigrated() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getIsMigrated().equals("1") ? true : false).getName()) : "NA");
//                    row.createCell(index++).setCellValue(cmsCustomer.getIsMigratedActive() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getIsMigratedActive().equals("1") ? true : false).getName()) : "NA");
//                    row.createCell(index++).setCellValue(cmsCustomer.getFirstLogin() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getFirstLogin().equals("1") ? true : false).getName()) : "NA");
//                    row.createCell(index++).setCellValue(cmsCustomer.getHasWallet() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getHasWallet().equals("1") ? true : false).getName()) : "NA");
//                    row.createCell(index++).setCellValue(cmsCustomer.getMigrateBalanceEnabled() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(cmsCustomer.getMigrateBalanceEnabled().equals("1") ? true : false).getName()) : "NA");
//
//                    row.createCell(index++).setCellValue(cmsCustomer.getFirstname() != null ? cmsCustomer.getFirstname() : "NA");
//                    row.createCell(index++).setCellValue(cmsCustomer.getLastname() != null ? cmsCustomer.getLastname() : "NA");
//                    row.createCell(index++).setCellValue(cmsCustomer.getCnic() != null ? cmsCustomer.getCnic() : "NA");
//                    row.createCell(index++).setCellValue(cmsCustomer.getStatus() != null ? cmsCustomer.getStatus() : "NA");
//                }
//
//                for (int initializer = 0; initializer < columns.length; initializer++) {
//                    sheet.autoSizeColumn(initializer);
//                }
//
//                byte[] bytes = convertToByteArray(workbook);
//                StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
//                        new StreamResource("grid.xlsx", new InputStreamFactory() {
//                            @Override
//                            public InputStream createInputStream() {
//                                return new ByteArrayInputStream(bytes);
//                            }
//                        })
//                );
//                UI.getCurrent().getPage().setLocation(registration.getResourceUri());
//
//            } catch (FileNotFoundException e) {
//                Logger.error("Error in Downloading File(MWCustomerListView): \n" + ExceptionUtils.getStackTrace(e));
//            } catch (IOException e) {
//                Logger.error("Error in Downloading File(MWCustomerListView): \n" + ExceptionUtils.getStackTrace(e));
//            } catch (Exception e) {
//                Logger.error("Error in Downloading File(MWCustomerListView): \n" + ExceptionUtils.getStackTrace(e));
//            }
//        }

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
        private void presentSuccessfulNotification(String message){
            this.notification.removeAll();
            this.notification.setPosition(Notification.Position.BOTTOM_START);
            this.notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
            this.notification.setDuration(10000);
            this.notification.setText(message);
            this.notification.setOpened(true);
        }
        private void secLog(UserAction action, Object object) {
            ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
        }
    }