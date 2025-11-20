package com.gmail.moeez.spring.ui.views.UserManagement.Roles;


import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRolesImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.RoleTreeSelectionPanel.RoleFormDialog;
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
import com.gmail.moeez.spring.ui.views.UserManagement.Users.UsersListView;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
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
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;

import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.button.ButtonVariant;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.*;
import java.util.function.Supplier;

import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.server.InputStreamFactory;
import com.vaadin.flow.server.StreamRegistration;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.VaadinSession;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Collectors;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;



@Route(value="user-roles", layout = MainLayout.class)
public class UserRolesListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(UserRolesListView.class);
    private Notification notification = new Notification();
    private Class previousPageClass;
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;

    @Autowired
    private RoleRepositoryImplementation roleRepositoryImplementation;
    @Autowired
    private UserRolesImplementation userRolesImplementation;
    private MZGrid mzGrid;
    private PaginatedGrid<Role> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;

    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private Tabs tabs;
    private Tab details;

    private UserRolesSearchForm userRolesSearchForm;
    private Role selectedEntity;
    public Button AddRecord;

    public UserRolesListView(RoleRepositoryImplementation roleRepositoryImplementation) {
        this.roleRepositoryImplementation = roleRepositoryImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_ROLE_CREATE) || UserSessionUtility.checkUserHasPermission(Access.VDN_USER_ROLE_EDIT))){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }

    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {

        Logger.info("User Role List started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("main.Role"));
        try {
            UI.getCurrent().getPage().setTitle(getTranslation("Role.editRole"));

            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();

            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
            Logger.error("Error in making view(User Role List View): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(User Roles List View): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();

        AddRecord = UIUtils.createSmallButton(getTranslation("Role.addRole"));

        AddRecord.setDisableOnClick(true);
        AddRecord.setWidth("250");
        AddRecord.addClassName("custom-primary-button");
        AddRecord.addClassName("list-item");

        AddRecord.getStyle().set("margin-right","20px");


        AddRecord.addClickListener(e -> {
            Logger.info("The RoleForm Started \n");
            RoleFormDialog roleFormDialog = new RoleFormDialog(roleRepositoryImplementation, new Role() , AddRecord);
            roleFormDialog.setOpened(true);
            roleFormDialog.addDetachListener(event -> {
                AddRecord.setEnabled(true);
            });
        });

        AddRecordBox = new FlexBoxLayout(AddRecord,new UserRolePermissionsExcelReport().createDownloadButtonGlobalReport(this.roleRepositoryImplementation));

        AddRecordBox.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        AddRecordBox.setAlignItems(FlexComponent.Alignment.BASELINE);
        AddRecordBox.setPadding(Horizontal.RESPONSIVE_L, Bottom.XS);
        AddRecordBox.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_ROLE_CREATE));

        appBar.addComponentAtIndex(1, AddRecordBox);
        return appBar;
    }


    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
    }


    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.tabs = new Tabs(this.details);

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                detailsDrawer.setContent(new UserRolesSliderDetails(this.roleRepositoryImplementation, this.selectedEntity));
                secLog(UserAction.VIEW, this.selectedEntity);

            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.Role"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        } );

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

    private void showDetails(Role entity) {
        detailsDrawer.setContent(new UserRolesSliderDetails(this.roleRepositoryImplementation, entity));
        this.tabs.setSelectedTab(this.details);
        this.details.setVisible(true);

        log(entity);

        secLog(UserAction.VIEW, entity);
        detailsDrawer.show();
    }



    public void log(Role entity){

        Logger.info("The UserRole Grid selected , name: "+entity.getName() + "\n");

    }



    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        userRolesSearchForm.setMzGrid(this.mzGrid);

        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.userRolesSearchForm = new UserRolesSearchForm(this.roleRepositoryImplementation);
        FlexBoxLayout content = new FlexBoxLayout(this.userRolesSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }


    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.setExcelFileName("Role");


        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File For Download \n");
            makeExcelFile();
            this.mzGrid.DownloadExcelFileButton.setEnabled(true);
        });


        Button downloadAllButton = new Button(getTranslation("main.DownloadAll"), VaadinIcon.DOWNLOAD.create());
        downloadAllButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        downloadAllButton.addClassName("custom-download-button");

        downloadAllButton.addClickListener(event -> {
            this.handleBulkDownloadClick();
        });

        Component header = this.mzGrid.getTableHeader();
        if (header instanceof FlexBoxLayout) {
            ((FlexBoxLayout) header).add(downloadAllButton);
        }


        return this.mzGrid;
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();

        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);
        this.grid.addItemClickListener(e -> {
            this.selectedEntity = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_ROLE_VIEW)) {
                showDetails(e.getItem());
            }
        });

        Header nameHeader = new Header();
        nameHeader.addClassName("form-header");
        nameHeader.setText(getTranslation("Role.roleName"));
        Grid.Column name = this.grid.addColumn(role ->  role.getName() != null  ? role.getName() : "NA")
                .setAutoWidth(true)
                .setFrozen(true)
                .setHeader(nameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        name.setWidth("100px");
        name.setKey("name").setResizable(true);
        name.setSortProperty("name").setSortable(true);

        Header statusHeader = new Header();
        statusHeader.addClassName("form-header");
        statusHeader.setText(getTranslation("Role.status"));
        Grid.Column status = grid.addColumn(role ->  role.getStatus() != null  ? getTranslation(EnumCaptions.ActiveInactiveEnum.valueOfKey(role.getStatus()).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(statusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        status.setKey("status");
        status.setSortProperty("status").setSortable(true).setResizable(true);

        Header creatorUserHeader = new Header();
        creatorUserHeader.addClassName("form-header");
        creatorUserHeader.setText(getTranslation("Role.creatorUser"));
        Grid.Column creatorUser = grid.addColumn(role ->  role.getCreatorUser() != null  ? role.getCreatorUser().getUsername() : "NA")
                .setAutoWidth(true)
                .setHeader(creatorUserHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        creatorUser.setKey("creatorUser");
        creatorUser.setSortProperty("creatorUser").setSortable(true).setResizable(true);

        return grid;
    }




    private void makeExcelFile() {
        try {
            Logger.info("Making Simple Excel File For Download Grid (UserRolesListView) \n");

            // Grid ke data provider se saara data fetch karein
            List<Role> roles = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            // Agar data nahi hai
            if (roles.isEmpty()) {
                Notification.show(getTranslation("main.NoRecordFoundForDownload"), 3000, Notification.Position.BOTTOM_END);
                return;
            }

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Roles");

            // --- Column Names Define Karein ---
            String[] columns = {
                    getTranslation("Role.roleName"),
                    getTranslation("Role.status"),
                    getTranslation("Role.creatorUser")
            };

            // --- Header Style aur Row Banaayein ---
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerFont);

            Row headerRow = sheet.createRow(0);
            int colNum = 0;
            for (String columnName : columns) {
                Cell cell = headerRow.createCell(colNum++);
                cell.setCellValue(columnName);
                cell.setCellStyle(headerCellStyle);
            }

            // --- Data Rows Daalein aur Status Convert Karein ---
            int rowNum = 1;

            for (Role role : roles) {
                Row row = sheet.createRow(rowNum++);
                colNum = 0;

                // 1. Role Name
                row.createCell(colNum++).setCellValue(role.getName() != null ? role.getName() : "NA");

                // 2. Status (Important: Yahan Conversion ho rahi hai)
                String statusValue;
                if (role.getStatus() != null) {
                    // Bulk export waali logic yahan use ho rahi hai
                    statusValue = getTranslation(EnumCaptions.ActiveInactiveEnum.valueOfKey(role.getStatus()).getName());
                } else {
                    statusValue = "NA";
                }
                row.createCell(colNum++).setCellValue(statusValue);

                // 3. Creator User
                row.createCell(colNum++).setCellValue(role.getCreatorUser() != null ? role.getCreatorUser().getUsername() : "NA");
            }

            // --- Columns Auto-Size Karein ---
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            // --- File Download Ke Liye Stream Banayein ---
            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource(this.mzGrid.getExcelFileName() + ".xlsx",  new InputStreamFactory() { // mzGrid.getExcelFileName() use kiya
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (Exception e) {
            Logger.error("Error in Simple Excel Download (UserRolesListView): \n" + ExceptionUtils.getStackTrace(e));
            Notification.show(getTranslation("main.DownloadError"), 3000, Notification.Position.BOTTOM_END);
        }
    }

    // convertToByteArray method wahi rahega jo aapne diya hai
    private byte[] convertToByteArray(Workbook workbook) throws Exception{
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            workbook.write(bos);
        }
        finally {
            bos.close();
        }
        return bos.toByteArray();
    }
    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }




    // --- BULK EXPORT GETTER METHODS  Added by Samreen Koondhar on 06/11/2025---
    private static final java.util.Map<String, String> EXCEL_COLUMNS_MAP = Collections.unmodifiableMap(
            new LinkedHashMap<String, String>() {{
                put("name", "Role.roleName");
                put("status", "Role.status");
                put("creatorUser", "Role.creatorUser");
            }}
    );

    private static final List<String> EXCEL_COLUMNS_ORDER = Collections.unmodifiableList(
            new java.util.ArrayList<>(EXCEL_COLUMNS_MAP.keySet())
    );

    private void handleBulkDownloadClick() {
        Logger.info("Starting Bulk Download for all Roles with applied filters.\n");

        try {
            String roleName = this.userRolesSearchForm.getRoleNameValue();


            List<Role> allData = this.userRolesImplementation.findAllRolesForDownload(
                    roleName
            );

            if (allData.isEmpty()) {
                Notification.show(getTranslation("main.NoRecordFoundForDownload"), 3000, Notification.Position.BOTTOM_END);
                return;
            }

            Supplier<InputStream> excelGenerator = () -> {
                try {
                    ByteArrayOutputStream excelStream = new ByteArrayOutputStream();
                    Workbook workbook = new XSSFWorkbook();
                    Sheet sheet = workbook.createSheet("Role");

                    Font headerFont = workbook.createFont();
                    headerFont.setBold(true);
                    org.apache.poi.ss.usermodel.CellStyle headerCellStyle = workbook.createCellStyle();
                    headerCellStyle.setFont(headerFont);

                    List<String> orderedFields = EXCEL_COLUMNS_ORDER;

                    int colNum = 0;
                    Row headerRow = sheet.createRow(0);

                    for (String fieldName : orderedFields) {
                        String userFriendlyName = EXCEL_COLUMNS_MAP.getOrDefault(fieldName, fieldName);
                        org.apache.poi.ss.usermodel.Cell cell = headerRow.createCell(colNum++);
                        cell.setCellValue(getTranslation(userFriendlyName));
                        cell.setCellStyle(headerCellStyle);
                    }

                    int rowNum = 1;

                    for (Role role : allData) {
                        Row row = sheet.createRow(rowNum++);
                        colNum = 0;

                        for (String fieldName : orderedFields) {
                            String cellValue = "NA";

                            if (fieldName.equals("name")) {
                                cellValue = role.getName() != null ? role.getName() : "NA";
                            } else if (fieldName.equals("status")) {

                                cellValue = role.getStatus() != null ? getTranslation(EnumCaptions.ActiveInactiveEnum.valueOfKey(role.getStatus()).getName()) : "NA";
                            } else if (fieldName.equals("creatorUser")) {
                                cellValue = role.getCreatorUser() != null ? role.getCreatorUser().getUsername() : "NA";
                            }


                            row.createCell(colNum++).setCellValue(cellValue);
                        }
                    }

                    for (int i = 0; i < orderedFields.size(); i++) {
                        sheet.autoSizeColumn(i);
                    }

                    workbook.write(excelStream);
                    workbook.close();
                    return new ByteArrayInputStream(excelStream.toByteArray());

                } catch (Exception e) {
                    Logger.error("Error during Excel Generation for Role List Bulk Download: " + ExceptionUtils.getStackTrace(e));
                    return new ByteArrayInputStream(new byte[0]);
                }
            };

            this.mzGrid.downloadAllAsExcel(this.mzGrid.getExcelFileName(), excelGenerator::get);

        } catch (Exception e) {
            Logger.error("Download All button click error (Role List): " + ExceptionUtils.getStackTrace(e));
            Notification.show(getTranslation("main.DownloadError"), 3000, Notification.Position.BOTTOM_END);
        }
    }}