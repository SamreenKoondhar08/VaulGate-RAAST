package com.gmail.moeez.spring.ui.views.SystemConfiguration;


import com.gmail.moeez.spring.Backend.Models.SystemConfig.SystemConfig;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SystemConfigImplementation.SystemConfigImplementation;
import com.gmail.moeez.spring.Backend.Repositories.SystemConfigRepo.SystemConfigRepo;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import com.vaadin.flow.data.renderer.TextRenderer;


@Route(value="systemconfiguration", layout = MainLayout.class)
public class SystemConfigurationListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(SystemConfigurationListView.class);
    private Notification notification = new Notification();
    private SystemConfigurationSearchForm systemConfigurationSearchForm;
    private ConfigurableFilterDataProvider<SystemConfig, Void, SystemConfigurationFilter> dp;
    @Autowired
    private SystemConfigImplementation systemConfigImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<SystemConfig> grid;
    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;

    public SystemConfigurationListView(SystemConfigImplementation systemConfigImplementation){
        this.systemConfigImplementation = systemConfigImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_SYSTEM_CONFIG_VIEW)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("System Configuration Search Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("SystemConfiguration"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + SystemConfigurationListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.systemConfigurationSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.systemConfigurationSearchForm = new SystemConfigurationSearchForm(this.systemConfigImplementation, this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.systemConfigurationSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);

        String originalFileName = getTranslation("main.SystemConfiguration");

        String cleanedFileName = originalFileName.replaceAll("[^a-zA-Z0-9\\.]", "_");

        cleanedFileName = cleanedFileName.replaceAll("_{2,}", "_")
                .replaceAll("^_|_$", "");

        if (cleanedFileName.isEmpty()) {
            cleanedFileName = "SystemConfiguration";
        }

        this.mzGrid.setExcelFileName(cleanedFileName);

        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            Logger.info("Making Excel File for Download \n");
            this.mzGrid.getDownloadExcelFileButton().setEnabled(true);
        });
        return this.mzGrid;
    }


    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.NONE);

        Header identifierHeader = new Header();
        identifierHeader.addClassName("form-header");
        identifierHeader.setText(getTranslation("SystemConfig.Identifier"));
        Grid.Column identifierColumn = this.grid.addColumn(SystemConfig::getIdentifier)
                .setAutoWidth(true)
                .setHeader(identifierHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        identifierColumn.setKey("identifier");
        identifierColumn.setSortProperty("identifier").setSortable(true).setResizable(true);

        Header valueHeader = new Header();
        valueHeader.addClassName("form-header");
        valueHeader.setText(getTranslation("SystemConfig.Value"));

        Grid.Column valueColumn = grid.addColumn(new TextRenderer<>(
                        systemConfig -> {
                            String value = systemConfig.getValue();

                            if (value != null && (value.equals("1") || value.equalsIgnoreCase("true"))) {
                                return getTranslation("main.Enabled");
                            }
                            else if (value != null && (value.equals("0") || value.equalsIgnoreCase("false"))) {
                                return getTranslation("main.Disabled");
                            }
                            return value;
                        }))
                .setAutoWidth(true)
                .setHeader(valueHeader)
                .setFlexGrow(2)
                .setTextAlign(ColumnTextAlign.START);

        valueColumn.setKey("value");
        valueColumn.setSortProperty("value");
        valueColumn.setSortable(true).setResizable(true);
        return grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}