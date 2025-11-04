package com.gmail.moeez.spring.ui.views.RaastRejectCode;


import com.gmail.moeez.spring.Backend.Models.RaastRejectCode.RaastRejectCode;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastRejectCodeImplementation.RaastRejectCodeImplementation;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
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

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;


@Route(value="raastrejectcode", layout = MainLayout.class)
public class RaastRejectCodeListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {

    protected MyLogger Logger = MyLogger.getLogger(RaastRejectCodeListView.class);
    private Notification notification = new Notification();
    private RaastRejectCodeSearchForm raastRejectCodeSearchForm;
    private ConfigurableFilterDataProvider<RaastRejectCode, Void, RaastRejectCodeFilter> dp;
    @Autowired
    private RaastRejectCodeImplementation raastRejectCodeImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<RaastRejectCode> grid;
    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private RaastRejectCode selectedRaastRejectCode;

    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private Tabs tabs;
    private Tab detailsTab;


    public RaastRejectCodeListView(RaastRejectCodeImplementation raastRejectCodeImplementation){
        this.raastRejectCodeImplementation = raastRejectCodeImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_RAAST_REJECT_CODE_VIEW)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Raast Reject Code Search Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("RaastRejectCode"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");
        }catch(Exception e){
            Logger.error("Error in attaching view(" + RaastRejectCodeListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + RaastRejectCodeListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        this.detailsDrawer.hide();
    }

    private DetailsDrawer createDetailsDrawer() {
        this.detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.detailsTab = new Tab(getTranslation("main.Details"));
        this.detailsTab.addClassNames("tab-bar__heading");

        this.tabs = new Tabs(this.detailsTab);

        this.tabs.addSelectedChangeListener(e -> {
            if (this.tabs.getSelectedTab().equals(this.detailsTab) && this.selectedRaastRejectCode != null) {
                this.detailsDrawer.setContent(new RaastRejectCodeSliderDetails(this.selectedRaastRejectCode));
            }
        });

        this.detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("RaastRejectCode"), this.tabs);
        this.detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            this.detailsDrawer.hide();
        });

        this.detailsDrawer.setHeader(this.detailsDrawerHeader);
        return this.detailsDrawer;
    }


    private Component createContent(){
        this.raastRejectCodeSearchForm = new RaastRejectCodeSearchForm(this.raastRejectCodeImplementation,this.dp);

        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);


        this.raastRejectCodeSearchForm.setMzGrid(this.mzGrid);
        Button searchButton = this.raastRejectCodeSearchForm.getSearchButton();
        Component mzGridComponent = createMZGrid();
        if (searchButton != null) {
            searchButton.addClickListener(e -> {
                this.mzGrid.getMZGridWithHeader().setVisible(true);
                this.mzGrid.getGrid().getDataProvider().refreshAll();
            });
        }

        Button resetButton = this.raastRejectCodeSearchForm.getResetButton();
        if (resetButton != null) {
            resetButton.addClickListener(e -> {
                this.mzGrid.getMZGridWithHeader().setVisible(false);

            });
        }

        flexBoxLayout = new FlexBoxLayout(createSearchForm(), this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        FlexBoxLayout content = new FlexBoxLayout(this.raastRejectCodeSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        if (this.mzGrid == null) {
            this.grid = createGrid();
            this.mzGrid = new MZGrid(this.grid, this.PageSize);
        }

        this.mzGrid.getGrid().setRowsDraggable(false);
        String originalFileName = getTranslation("raastrejectcode");
        String cleanedFileName = originalFileName.replaceAll("[^a-zA-Z0-9\\s]", "_");
        cleanedFileName = cleanedFileName.replaceAll("_{2,}", "_")
                .replaceAll("^_|_$", "");

        if (cleanedFileName.isEmpty()) {
            cleanedFileName = "raastrejectcode";
        }
        this.mzGrid.setExcelFileName(cleanedFileName);
        Button downloadButton = this.mzGrid.getDownloadExcelFileButton();
        downloadButton.addClickListener(event -> {
            Logger.info("Making Custom Excel File for Download \n");
            makeExcelFile();
        });

        return this.mzGrid;
    }


    private void showDetails(RaastRejectCode raastRejectCode) {
        this.detailsDrawer.setContent(new RaastRejectCodeSliderDetails(raastRejectCode));
        this.detailsDrawer.show();
        secLog(UserAction.VIEW, raastRejectCode);
    }



    private PaginatedGrid createGrid() {
        PaginatedGrid<RaastRejectCode> newGrid = new PaginatedGrid<>();
        newGrid.setSelectionMode(Grid.SelectionMode.SINGLE);

        newGrid.addItemClickListener(event -> {
            this.selectedRaastRejectCode = event.getItem();

            if (this.selectedRaastRejectCode != null && UserSessionUtility.checkUserHasPermission(Access.VDN_RAAST_REJECT_CODE_VIEW)) {
                showDetails(this.selectedRaastRejectCode);
            }
        });

        Header systemRespCodeHeader = new Header();
        systemRespCodeHeader.addClassName("form-header");
        systemRespCodeHeader.setText(getTranslation("RaastRejectCode.SystemRespCode"));
        Grid.Column systemRespCodeColumn = newGrid.addColumn(
                        rejectCode -> rejectCode.getSystemRespCode() != null ? rejectCode.getSystemRespCode() : "NA"
                )
                .setAutoWidth(true)
                .setHeader(systemRespCodeHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        systemRespCodeColumn.setKey("systemRespCode");
        systemRespCodeColumn.setSortProperty("systemRespCode").setSortable(true).setResizable(true);

        Header codeHeader = new Header();
        codeHeader.addClassName("form-header");
        codeHeader.setText(getTranslation("RaastRejectCode.Code"));
        Grid.Column codeColumn = newGrid.addColumn(
                        rejectCode -> rejectCode.getCode() != null ? rejectCode.getCode() : "NA"
                )
                .setAutoWidth(true)
                .setHeader(codeHeader)
                .setFlexGrow(1)
                .setTextAlign(ColumnTextAlign.START);
        codeColumn.setKey("code");
        codeColumn.setSortProperty("code").setSortable(true).setResizable(true);

        Header descriptionHeader = new Header();
        descriptionHeader.addClassName("form-header");
        descriptionHeader.setText(getTranslation("RaastRejectCode.Description"));
        Grid.Column descriptionColumn = newGrid.addColumn(
                        rejectCode -> rejectCode.getDescription() != null ? rejectCode.getDescription() : "NA"
                )
                .setAutoWidth(true)
                .setHeader(descriptionHeader)
                .setFlexGrow(2)
                .setTextAlign(ColumnTextAlign.START);
        descriptionColumn.setKey("description");
        descriptionColumn.setSortProperty("description").setSortable(true).setResizable(true);


        return newGrid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(RaastRejectCodeListView) \n");

            List<RaastRejectCode> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();
            String originalName = getTranslation("RaastRejectCode");
            String worksheetAndFileName = originalName.isEmpty() ? "RaastRejectCode" : originalName;
            XSSFSheet sheet = workbook.createSheet(worksheetAndFileName);
            String downloadFileName = worksheetAndFileName + ".xlsx";


            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource(downloadFileName,  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );

            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(RaastRejectCodeListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(RaastRejectCodeListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(RaastRejectCodeListView): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private byte[] convertToByteArray(XSSFWorkbook workbook) throws Exception{
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            workbook.write(bos);
        }
        finally {
            bos.close();
        }
        return bos.toByteArray();
    }
}