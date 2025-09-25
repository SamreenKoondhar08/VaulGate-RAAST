package com.gmail.moeez.spring.ui.views.SwitchResponseCodes;

import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchRespCodesImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.TabsVariant;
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

import java.io.*;
import java.util.List;
import java.util.stream.Collectors;

@Route(value="switchresponsecodes", layout = MainLayout.class)
public class SwitchResponseCodesListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(SwitchResponseCodesListView.class);
    private Notification notification = new Notification();

    private SwitchResponseCodesSearchForm switchResponseCodesSearchForm;

    @Autowired
    private SwitchRespCodesImplementation switchRespCodesImplementation;
    private ConfigurableFilterDataProvider<SwitchRespCodes, Void, SwitchResponseCodesFilters> dp;
    private MZGrid mzGrid;
    private PaginatedGrid<SwitchRespCodes> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab edit;
    private Tab details;
    private AppBar appBar;
    private SwitchRespCodes selectedEntity;

    public SwitchResponseCodesListView(SwitchRespCodesImplementation switchRespCodesImplementation){
        this.switchRespCodesImplementation = switchRespCodesImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_SWITCH_RESPONSE_CODES_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("ResponseCodeDefinitions Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("main.SwitchResponseCodes"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
//            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
//            e.printStackTrace();
            Logger.error("Error in attaching view(" + SwitchResponseCodesListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

//    @Override
//    protected void onDetach(DetachEvent detachEvent) {
//        try {
//            super.onDetach(detachEvent);
//            this.appBar.remove(this.AddRecordBox);
//        }catch(Exception e){
//            Logger.error("Error in detaching view(" + Swwit.class + "): \n" + e.getLocalizedMessage());
//        }
//    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.edit = new Tab(getTranslation("main.Edit"));
        this.edit.addClassNames("tab-bar__heading");
        this.edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_SWITCH_RESPONSE_CODES_EDIT));

        this.tabs = new Tabs(this.details, this.edit);

//		this.tabs.addClassName("tab-bar__heading");

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                detailsDrawer.setContent(new SwitchResponseCodesSliderDetails(this.selectedEntity));
            } else if (selectedTab.equals(edit)) {
                SwitchResponseCodesAddEditForm switchResponseCodesAddEditForm = new SwitchResponseCodesAddEditForm(
                        this.selectedEntity,this.switchRespCodesImplementation);
                switchResponseCodesAddEditForm.setDp(this.switchResponseCodesSearchForm.getDp());
                switchResponseCodesAddEditForm.setDetailsDrawer(this.detailsDrawer);
                detailsDrawer.setContent(switchResponseCodesAddEditForm);
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.SwitchResponseCodes"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.switchResponseCodesSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.switchResponseCodesSearchForm = new SwitchResponseCodesSearchForm(this.switchRespCodesImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.switchResponseCodesSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            makeExcelFile();
            this.mzGrid.DownloadExcelFileButton.setEnabled(true);
        });

        return this.mzGrid;
    }

    private void showDetails(SwitchRespCodes switchRespCodes) {
        detailsDrawer.setContent(new SwitchResponseCodesSliderDetails(switchRespCodes));
        /// Added by Hiba 17 Nov for logs
        log(switchRespCodes);
        ///
        detailsDrawer.show();
        secLog(UserAction.VIEW,switchRespCodes);
    }
    ////// Added by Hiba 17 Nov for logs
    public void log(SwitchRespCodes entity){

        Logger.info("The SwitchResponseCode Grid selected , Display Name: "+entity.getDisplayName() + "\n");
    }
    /////

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedEntity = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_SWITCH_RESPONSE_CODES_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());
            }
        });


        Header displayNameHeader = new Header();
        displayNameHeader.addClassName("form-header");
        displayNameHeader.setText(getTranslation("SwitchResponseCodes.DisplayName"));
        Grid.Column displayName = grid.addColumn(SwitchRespCodes::getDisplayName)
                .setAutoWidth(true)
                .setHeader(displayNameHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        displayName.setKey("displayName");
        displayName.setSortProperty("displayName");
        displayName.setSortable(true).setResizable(true);

        Header titleHeader = new Header();
        titleHeader.addClassName("form-header");
        titleHeader.setText(getTranslation("SwitchResponseCodes.Title"));
        Grid.Column title = grid.addColumn(SwitchRespCodes::getTitle)
                .setAutoWidth(true)
                .setHeader(titleHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        title.setKey("title");
        title.setSortProperty("title");
        title.setSortable(true).setResizable(true);

        Header frenchTitleHeader = new Header();
        frenchTitleHeader.addClassName("form-header");
        frenchTitleHeader.setText(getTranslation("SwitchResponseCodes.FrenchTitle"));
        Grid.Column frenchTitle = grid.addColumn(SwitchRespCodes::getFraTitle)
                .setAutoWidth(true)
                .setHeader(frenchTitleHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        frenchTitle.setKey("fraTitle");
        frenchTitle.setSortProperty("fraTitle");
        frenchTitle.setSortable(true).setResizable(true);

        Header entityHeader = new Header();
        entityHeader.addClassName("form-header");
        entityHeader.setText(getTranslation("SwitchResponseCodes.Entity"));
        Grid.Column entity = grid.addColumn(SwitchRespCodes::getEntity)
                .setAutoWidth(true)
                .setHeader(entityHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        entity.setKey("entity");
        entity.setSortProperty("entity");
        entity.setSortable(true).setResizable(true);

        Header codeHeader = new Header();
        codeHeader.addClassName("form-header");
        codeHeader.setText(getTranslation("SwitchResponseCodes.Code"));
        Grid.Column code = grid.addColumn(SwitchRespCodes::getCode)
                .setAutoWidth(true)
                .setHeader(codeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        code.setKey("code");
        code.setSortProperty("code");
        code.setSortable(true).setResizable(true);

        Header descriptionHeader = new Header();
        descriptionHeader.addClassName("form-header");
        descriptionHeader.setText(getTranslation("SwitchResponseCodes.Description"));
        Grid.Column description = grid.addColumn(SwitchRespCodes::getDescription)
                .setAutoWidth(true)
                .setHeader(descriptionHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        description.setKey("description");
        description.setSortProperty("description");
        description.setSortable(true).setResizable(true);

        Header descriptionFrenchHeader = new Header();
        descriptionFrenchHeader.addClassName("form-header");
        descriptionFrenchHeader.setText(getTranslation("SwitchResponseCodes.FrenchDescription"));
        Grid.Column frenchDescription = grid.addColumn(SwitchRespCodes::getFraDescription)
                .setAutoWidth(true)
                .setHeader(descriptionFrenchHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        frenchDescription.setKey("fraDescription");
        frenchDescription.setSortProperty("fraDescription");
        frenchDescription.setSortable(true).setResizable(true);

        return grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(ResponseCodesDefinitionListView) \n");

            List<SwitchRespCodes> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("SwitchResponseCodes.DisplayName"),
                    getTranslation("SwitchResponseCodes.Entity"),
                    getTranslation("SwitchResponseCodes.Code"),
                    getTranslation("SwitchResponseCodes.Description"),
                    getTranslation("SwitchResponseCodes.FrenchDescription"),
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

            for (SwitchRespCodes switchRespCodes : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(switchRespCodes.getDisplayName() != null  ? switchRespCodes.getDisplayName() : "NA");
                row.createCell(index++).setCellValue(switchRespCodes.getEntity() != null  ? switchRespCodes.getEntity() : "NA");
                row.createCell(index++).setCellValue(switchRespCodes.getCode() != null  ? switchRespCodes.getCode() : "NA");
                row.createCell(index++).setCellValue(switchRespCodes.getDescription() != null  ? switchRespCodes.getDescription() : "NA");
                row.createCell(index++).setCellValue(switchRespCodes.getFraDescription() != null  ? switchRespCodes.getFraDescription() : "NA");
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
            Logger.error("Error in Downloading File(SwitchResponseCodesListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(SwitchResponseCodesListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(SwitchResponseCodesListView): \n" + ExceptionUtils.getStackTrace(e));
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

}

