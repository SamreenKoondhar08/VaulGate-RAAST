package com.gmail.moeez.spring.ui.views.UserManagement.Users;


import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Models.User.UserRoles;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserPwdPolicyImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.ui.components.Badge;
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
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

//import org.vaadin.klaudeta.PaginatedGrid;

@Route(value="user", layout = MainLayout.class)
public class UsersListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(UsersListView.class);
    private Notification notification = new Notification();
    private Class previousPageClass;
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;

    @Autowired
    private SecurityLogImplementation securityLogImplementation;

    @Autowired
    private UserRepositoryImplementation userRepositoryImplementation;

    @Autowired
    private UserPwdPolicyImplementation userPwdPolicyImplementation;


    private MZGrid mzGrid;
    private PaginatedGrid<User> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;

    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private Tabs tabs;
    private Tab details;

    private UsersSearchForm userRolesSearchForm;
    private User selectedEntity;

    public UsersListView(UserRepositoryImplementation userRepositoryImplementation) {
        this.userRepositoryImplementation = userRepositoryImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
//        if(!(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_CREATE) || UserSessionUtility.checkUserHasPermission(Access.VDN_USER_EDIT))){
        if(!(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_LIST) )){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }

    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("User List started \n");
        try {
            UI.getCurrent().getPage().setTitle(getTranslation("main.Users"));
//            UI.getCurrent().getPage().setTitle(getTranslation("User.editUser"));

            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();

            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
            Logger.error("Error in making view(User List View): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(User List View): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();

        Button AddRecord = UIUtils.createSmallButton(getTranslation("User.addUser"));
        AddRecord.setWidth("250");
        AddRecord.addClassName("custom-primary-button");
        AddRecord.addClassName("list-item");
        AddRecord.addClickListener(e -> {

            Logger.info("The UserAddEditForm Started \n");
            SpringVaadinSession.getCurrent().setAttribute("UserVariable", new User());
            SpringVaadinSession.getCurrent().setAttribute("PreviousPage", UsersListView.class);
            UI.getCurrent().navigate(UserAddEditForm.class);
        });

        AddRecordBox = new FlexBoxLayout(AddRecord);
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
                detailsDrawer.setContent(new UsersSliderDetails(this.selectedEntity, this.userRepositoryImplementation, this.userPwdPolicyImplementation, this.mzGrid.getDataProvider(), this.detailsDrawer));
                secLog(UserAction.VIEW, this.selectedEntity);
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.Users"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        } );

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

    private void showDetails(User entity) {
        detailsDrawer.setContent(new UsersSliderDetails(entity, this.userRepositoryImplementation, this.userPwdPolicyImplementation, this.mzGrid.getDataProvider(), this.detailsDrawer));
        this.tabs.setSelectedTab(this.details);
        this.details.setVisible(true);
        /// Added by Hiba 17 Nov for logs
        log(entity);
        ///
        secLog(UserAction.VIEW, entity);
        detailsDrawer.show();
    }



    ////// Added by Hiba 17 Nov for logs
    public void log(User entity){

        Logger.info("The User Grid selected , user name: "+entity.getUsername() + "\n");

    }
    //////


    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        userRolesSearchForm.setMzGrid(this.mzGrid);

        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.userRolesSearchForm = new UsersSearchForm(this.securityLogImplementation, this.userRepositoryImplementation);
        FlexBoxLayout content = new FlexBoxLayout(this.userRolesSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getDownloadExcelFileButton().addClickListener(e -> {
            makeExcelFile();
          this.mzGrid.DownloadExcelFileButton.setEnabled(true);
        });
        return this.mzGrid;
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();

        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);
        this.grid.addItemClickListener(e -> {
            this.selectedEntity = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_VIEW)) {
                showDetails(e.getItem());
            }
        });

        ComponentRenderer<Badge, User> LoggedBadgeRenderer = new ComponentRenderer<>(
                user -> {
                    EnumCaptions.YesNoBooleanEnum yesNoBooleanEnum = EnumCaptions.YesNoBooleanEnum.valueOfKey(user.getLogged());
                    Badge badge = new Badge(getTranslation(yesNoBooleanEnum.getName()), yesNoBooleanEnum.getTheme());
                    return badge;
                }
        );
        Header loggedHeader = new Header();
        loggedHeader.addClassName("form-header");
        loggedHeader.setText(getTranslation("User.logged"));
        Grid.Column logged = this.grid.addColumn(LoggedBadgeRenderer)
                .setAutoWidth(true)
                .setFrozen(true)
                .setHeader(loggedHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        logged.setWidth("100px");
        logged.setKey("logged").setResizable(true);

        Header firstNameHeader = new Header();
        firstNameHeader.addClassName("form-header");
        firstNameHeader.setText(getTranslation("User.firstName"));
        Grid.Column firstName = grid.addColumn(user ->  user.getFirstName() != null  ? user.getFirstName() : "NA")
                .setAutoWidth(true)
                .setHeader(firstNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        firstName.setKey("firstName");
        firstName.setSortProperty("firstName").setSortable(true).setResizable(true);

        Header lastNameHeader = new Header();
        lastNameHeader.addClassName("form-header");
        lastNameHeader.setText(getTranslation("User.lastName"));
        Grid.Column lastName = grid.addColumn(user ->  user.getLastName() != null  ? user.getLastName() : "NA")
                .setAutoWidth(true)
                .setHeader(lastNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        lastName.setKey("lastName");
        lastName.setSortProperty("lastName").setSortable(true).setResizable(true);

        Header usernameHeader = new Header();
        usernameHeader.addClassName("form-header");
        usernameHeader.setText(getTranslation("User.username"));
        Grid.Column username = grid.addColumn(user ->  user.getUsername() != null  ? user.getUsername() : "NA")
                .setAutoWidth(true)
                .setHeader(usernameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        username.setKey("username");
        username.setSortProperty("username").setSortable(true).setResizable(true);

        Header statusHeader = new Header();
        statusHeader.addClassName("form-header");
        statusHeader.setText(getTranslation("User.status"));
        Grid.Column status = grid.addColumn(user ->  user.getStatus() != null  ? getTranslation(EnumCaptions.UIUserStatusEnum.valueOfKey(String.valueOf(user.getStatus())).getName()) : "NA")
                .setAutoWidth(true)
                .setHeader(statusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        status.setKey("status");
        status.setSortProperty("status").setSortable(true).setResizable(true);

        Header lastIpHeader = new Header();
        lastIpHeader.addClassName("form-header");
        lastIpHeader.setText(getTranslation("User.lastIp"));
        Grid.Column lastIp = grid.addColumn(user ->  user.getLastIp() != null  ? user.getLastIp() : "NA")
                .setAutoWidth(true)
                .setHeader(lastIpHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        lastIp.setKey("lastIp");
        lastIp.setSortProperty("lastIp").setSortable(true).setResizable(true);


        Header lastLoginDateHeader = new Header();
        lastLoginDateHeader.addClassName("form-header");
        lastLoginDateHeader.setText(getTranslation("User.lastLoginDateTime"));
        Grid.Column lastLoginDate = grid.addColumn(user ->  user.getLastLoginDateTime() != null  ? user.getLastLoginDateTime().format(
                DateTimeFormatter.ofPattern(
                        "MMM dd, YYYY HH:mm:ss",
                        SpringVaadinSession.getCurrent().getAttribute("language") != null
                                ? ((Locale)SpringVaadinSession.getCurrent().getAttribute("language"))
                                : Locale.ENGLISH
                )
        ) : "NA")
                .setAutoWidth(true)
                .setHeader(lastLoginDateHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        lastLoginDate.setKey("lastLoginDate");
        lastLoginDate.setSortProperty("lastLoginDate").setSortable(true).setResizable(true);

        Header createdDateTimeHeader = new Header();
        createdDateTimeHeader.addClassName("form-header");
        createdDateTimeHeader.setText(getTranslation("User.createdDateTime"));
        Grid.Column createdDateTime = grid.addColumn(user ->  user.getCreatedDateTime() != null  ? user.getCreatedDateTime().format(
                DateTimeFormatter.ofPattern(
                        "MMM dd, YYYY HH:mm:ss",
                        SpringVaadinSession.getCurrent().getAttribute("language") != null
                                ? ((Locale)SpringVaadinSession.getCurrent().getAttribute("language"))
                                : Locale.ENGLISH
                )
        ) : "NA")
                .setAutoWidth(true)
                .setHeader(createdDateTimeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        createdDateTime.setKey("createdDateTime");
        createdDateTime.setSortProperty("createdDateTime").setSortable(true).setResizable(true);

        Header creatorUserHeader = new Header();
        creatorUserHeader.addClassName("form-header");
        creatorUserHeader.setText(getTranslation("User.creatorUser"));
        Grid.Column creatorUser = grid.addColumn(role ->  role.getCreatorUser() != null  ? role.getCreatorUser().getUsername() : "NA")
                .setAutoWidth(true)
                .setHeader(creatorUserHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        creatorUser.setKey("creatorUser");
        creatorUser.setSortProperty("creatorUser").setSortable(true).setResizable(true);

        //region Anas For ticket VI-RAW-202111171 on 4 Jan 2022
        Header userRoleHeader = new Header();
        userRoleHeader.addClassName("form-header");
        userRoleHeader.setText(getTranslation("User.userRoleHeader"));
        Grid.Column userRole = grid.addColumn(user ->  user.getUserRoles() != null  ? makeRolesCommaSeperated(user.getUserRoles()) : "NA")
                .setAutoWidth(true)
                .setHeader(userRoleHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        userRole.setKey("roleName");
        userRole.setSortProperty("roleName").setSortable(true).setResizable(true);
        //endregion
        return grid;
    }

    //region Anas For ticket VI-RAW-202111171 on 4 Jan 2022
    private String makeRolesCommaSeperated(List<UserRoles> userRolesList){
        String rolesNames="";
        if(userRolesList != null && userRolesList.toArray().length > 0){
            for(UserRoles userRoles : userRolesList){
                if(userRoles != null){
                    rolesNames +=userRoles.getRoles().getName() + ",";
                }
            }
            return rolesNames.length()>0 ? rolesNames.substring(0,rolesNames.length()-1):rolesNames ;
            // return rolesNames;
        }
        return "NA";
    }
    //endregion

    private void makeExcelFile() {
        try {

//            ComponentRenderer<Badge, User> LoggedBadgeRenderer = new ComponentRenderer<>(
//                    user -> {
//                        EnumCaptions.YesNoBooleanEnum yesNoBooleanEnum = EnumCaptions.YesNoBooleanEnum.valueOfKey(user.getLogged());
//                        Badge badge = new Badge(getTranslation(yesNoBooleanEnum.getName()), yesNoBooleanEnum.getTheme());
//                        return badge;
//                    }
//            );
            Logger.info("Making Excel File For Download Grid(UserListView) \n");

            List<User> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {  getTranslation("User.logged"),
                    getTranslation("User.firstName"),
                    getTranslation("User.lastName"),
                    getTranslation("User.username"),
                    getTranslation("User.status"),
                    getTranslation("User.lastIp"),
                    getTranslation("User.lastLoginDateTime"),
                    getTranslation("User.createdDateTime"),
                    getTranslation("User.creatorUser"),
                    getTranslation("User.userRoleHeader"),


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

            for (User user : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(getTranslation(EnumCaptions.YesNoBooleanEnum.valueOfKey(user.getLogged()).getName()));
                row.createCell(index++).setCellValue(user.getFirstName() != null  ? user.getFirstName() : "NA");
                row.createCell(index++).setCellValue(user.getLastName() != null  ? user.getLastName() : "NA");
                row.createCell(index++).setCellValue(user.getUsername() != null  ? user.getUsername() : "NA");
                row.createCell(index++).setCellValue(user.getStatus() != null  ? getTranslation(EnumCaptions.UIUserStatusEnum.valueOfKey(String.valueOf(user.getStatus())).getName()) : "NA");
                row.createCell(index++).setCellValue(user.getLastIp() != null  ? user.getLastIp() : "NA");
                row.createCell(index++).setCellValue( user.getLastLoginDateTime() != null  ? user.getLastLoginDateTime().format(
                        DateTimeFormatter.ofPattern(
                                "MMM dd, YYYY HH:mm:ss",
                                SpringVaadinSession.getCurrent().getAttribute("language") != null
                                        ? ((Locale)SpringVaadinSession.getCurrent().getAttribute("language"))
                                        : Locale.ENGLISH
                        )
                ) : "NA");
                row.createCell(index++).setCellValue(user.getCreatedDateTime() != null  ? user.getCreatedDateTime().format(
                        DateTimeFormatter.ofPattern(
                                "MMM dd, YYYY HH:mm:ss",
                                SpringVaadinSession.getCurrent().getAttribute("language") != null
                                        ? ((Locale)SpringVaadinSession.getCurrent().getAttribute("language"))
                                        : Locale.ENGLISH
                        )
                ) : "NA");
                row.createCell(index++).setCellValue(user.getCreatorUser() != null  ? user.getCreatorUser().getUsername() : "NA");
                row.createCell(index++).setCellValue(user.getUserRoles() != null  ? makeRolesCommaSeperated(user.getUserRoles()) : "NA");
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
            Logger.error("Error in Downloading File(UserListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(UserListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(UserListView): \n" + ExceptionUtils.getStackTrace(e));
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

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}