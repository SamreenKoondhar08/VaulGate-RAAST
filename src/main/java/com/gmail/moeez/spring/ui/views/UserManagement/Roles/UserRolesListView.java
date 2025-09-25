package com.gmail.moeez.spring.ui.views.UserManagement.Roles;


import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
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

//import org.vaadin.klaudeta.PaginatedGrid;

@Route(value="user-roles", layout = MainLayout.class)
public class UserRolesListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(UserRolesListView.class);
    private Notification notification = new Notification();
    private Class previousPageClass;
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;



    @Autowired
    private RoleRepositoryImplementation roleRepositoryImplementation;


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
        ///
        AddRecord.setDisableOnClick(true);
        AddRecord.setWidth("250");
        AddRecord.addClassName("custom-primary-button");
        AddRecord.addClassName("list-item");
        //region Anas For ticket VI-RAW-202111171 on 4 Jan 2022
        /*Added by Anas for user role permission report*/
        AddRecord.getStyle().set("margin-right","20px");
//endregion
        AddRecord.addClickListener(e -> {
            Logger.info("The RoleForm Started \n");
            RoleFormDialog roleFormDialog = new RoleFormDialog(roleRepositoryImplementation, new Role() , AddRecord);
            roleFormDialog.setOpened(true);
        });

        //region Anas For ticket VI-RAW-202111171 on 4 Jan 2022
        /*Below line commented  and added new line by Anas for user role permission report*/

        //AddRecordBox = new FlexBoxLayout(AddRecord);
        AddRecordBox = new FlexBoxLayout(AddRecord,new UserRolePermissionsExcelReport().createDownloadButtonGlobalReport(this.roleRepositoryImplementation));
//endregion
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

//		this.tabs.addClassName("tab-bar__heading");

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
        /// Added by Hiba 17 Nov for logs
        log(entity);
        ///
        secLog(UserAction.VIEW, entity);
        detailsDrawer.show();
    }


    ////// Added by Hiba 17 Nov for logs
    public void log(Role entity){

        Logger.info("The UserRole Grid selected , name: "+entity.getName() + "\n");

    }
    /////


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
        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
           Logger.info("Making Excel File For Download \n");
            this.mzGrid.DownloadExcelFileButton.setEnabled(true);


        });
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

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}