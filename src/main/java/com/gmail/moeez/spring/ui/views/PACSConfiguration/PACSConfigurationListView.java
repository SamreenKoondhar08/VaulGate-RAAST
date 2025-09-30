package com.gmail.moeez.spring.ui.views.PACSConfiguration;

import com.gmail.moeez.spring.Backend.Models.PACSConfiguration.PACSConfiguration;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.PACSConfigurationImplementation.PACSConfigurationImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
// import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation; // REMOVED
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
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

/**
 * Created by Samreen Koondhar on 2025/09/29.
 */
@Route(value="pacsconfig", layout = MainLayout.class)
public class PACSConfigurationListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(PACSConfigurationListView.class);
    private Notification notification = new Notification();
    private PACSConfigurationSearchForm pacsConfigSearchForm;

    @Autowired
    private PACSConfigurationImplementation pacsConfigurationImplementation;

    // SwitchMessageFieldsImplementation ki zaroorat nahi hai
    // @Autowired
    // private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    private ConfigurableFilterDataProvider<PACSConfiguration, Void, PACSConfigurationFilter> dp;
    private MZGrid mzGrid;
    private PaginatedGrid<PACSConfiguration> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab AddRecord;
    private Tab edit;
    private Tab details;
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;
    private PACSConfiguration selectedPACSConfig;

    public PACSConfigurationListView(PACSConfigurationImplementation pacsConfigurationImplementation){
        this.pacsConfigurationImplementation = pacsConfigurationImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        // Permission check ka naam 'VDN_SMS_CONFIG_LIST' se 'VDN_PACS_CONFIG_LIST' mein badalna behtar hoga agar aapke project mein yeh naam change hua hai.
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("PACS Config Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("PACSConfig"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
            Logger.error("Error in attaching view(" + PACSConfigurationListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + PACSConfigurationListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();

        Button AddRecord = UIUtils.createSmallButton("Add PACS Config");
        AddRecord.setWidth("250");
        AddRecord.addClassName("custom-primary-button");

        AddRecord.addClassName("list-item");
        AddRecord.setDisableOnClick(true);
        AddRecord.addClickListener(e -> {
            Logger.info("The PACSConfigurationAddEditForm started \n");
            showAddRecord();
            AddRecord.setEnabled(true);

        });

        AddRecordBox = new FlexBoxLayout(AddRecord);
        AddRecordBox.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        AddRecordBox.setAlignItems(FlexComponent.Alignment.BASELINE);
        AddRecordBox.setPadding(Horizontal.RESPONSIVE_L, Bottom.XS);
        // Permission check 'VDN_SMS_CONFIG_CREATE' se 'VDN_PACS_CONFIG_CREATE' mein badalna behtar hoga.
        AddRecord.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_CREATE));

        appBar.addComponentAtIndex(1, AddRecordBox);
        return appBar;
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.edit = new Tab(getTranslation("main.Edit"));
        this.edit.addClassNames("tab-bar__heading");
        // Permission check 'VDN_SMS_CONFIG_EDIT' se 'VDN_PACS_CONFIG_EDIT' mein badalna behtar hoga.
        this.edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_EDIT));

        this.tabs = new Tabs(this.details, this.edit);

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                // SwitchMessageFieldsImplementation argument nikal diya gaya hai
                detailsDrawer.setContent(new PACSConfigurationSliderDetails(this.selectedPACSConfig));
            } else if (selectedTab.equals(edit)) {
                // SwitchMessageFieldsImplementation argument nikal diya gaya hai
                PACSConfigurationAddEditForm pacsConfigAddEditForm = new PACSConfigurationAddEditForm(
                        this.selectedPACSConfig,this.pacsConfigurationImplementation);
                pacsConfigAddEditForm.setDp(this.pacsConfigSearchForm.getDp());
                pacsConfigAddEditForm.setDetailsDrawer(this.detailsDrawer);
                detailsDrawer.setContent(pacsConfigAddEditForm);
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.PACSConfig"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };


    private Component createContent(){
        this.pacsConfigSearchForm = new PACSConfigurationSearchForm(this.pacsConfigurationImplementation,this.dp);
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.pacsConfigSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        FlexBoxLayout content = new FlexBoxLayout(this.pacsConfigSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.getDownloadExcelFileButton().addClickListener(event -> {
            makeExcelFile();
            this.mzGrid.getDownloadExcelFileButton().setEnabled(true); // Changed this back to getDownloadExcelFileButton()
        });
        return this.mzGrid;
    }

    private void showDetails(PACSConfiguration pacsConfig) {
        // SwitchMessageFieldsImplementation argument nikal diya gaya hai
        detailsDrawer.setContent(new PACSConfigurationSliderDetails(pacsConfig));
        log(pacsConfig);
        detailsDrawer.show();
        secLog(UserAction.VIEW,pacsConfig);
    }

    public void log(PACSConfiguration entity){
        Logger.info("The PACS Configuration Grid selected , REQTYPE: "+entity.getReqType() + "\n");
    }


    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedPACSConfig = e.getItem();

            // Permission check 'VDN_SMS_CONFIG_VIEW' se 'VDN_PACS_CONFIG_VIEW' mein badalna behtar hoga.
            if(UserSessionUtility.checkUserHasPermission(Access.VDN_SMS_CONFIG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());
            }
        });

        // 1. Request Type Column
        Header reqTypeHeader = new Header();
        reqTypeHeader.addClassName("form-header");
        reqTypeHeader.setText(getTranslation("PACSConfig.ReqType"));
        Grid.Column reqType = grid.addColumn(PACSConfiguration::getReqType)
                .setAutoWidth(true)
                .setHeader(reqTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        reqType.setKey("reqType");
        reqType.setSortProperty("reqType");
        reqType.setSortable(true).setResizable(true);

        // 2. Original Message Type Column
        Header origMsgTypeHeader = new Header();
        origMsgTypeHeader.addClassName("form-header");
        origMsgTypeHeader.setText(getTranslation("PACSConfig.OrigMsgType"));
        Grid.Column origMsgType = grid.addColumn(PACSConfiguration::getOrigMsgType)
                .setAutoWidth(true)
                .setHeader(origMsgTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        origMsgType.setKey("origMsgType");
        origMsgType.setSortProperty("origMsgType");
        origMsgType.setSortable(true).setResizable(true);

        // 3. Transaction Status Column
        Header tranStatusHeader = new Header();
        tranStatusHeader.addClassName("form-header");
        tranStatusHeader.setText(getTranslation("PACSConfig.TranStatus"));
        Grid.Column tranStatus = grid.addColumn(PACSConfiguration::getTranStatus)
                .setAutoWidth(true)
                .setHeader(tranStatusHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        tranStatus.setKey("tranStatus");
        tranStatus.setSortProperty("tranStatus");
        tranStatus.setSortable(true).setResizable(true);

        // 4. Reason Code Column
        Header reasonCodeHeader = new Header();
        reasonCodeHeader.addClassName("form-header");
        reasonCodeHeader.setText(getTranslation("PACSConfig.ReasonCode"));
        Grid.Column reasonCode = grid.addColumn(PACSConfiguration::getReasonCode)
                .setAutoWidth(true)
                .setHeader(reasonCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        reasonCode.setKey("reasonCode");
        reasonCode.setSortProperty("reasonCode");
        reasonCode.setSortable(true).setResizable(true);

        // 5. REASON DESCRIPTION Column (NEWLY ADDED)
        Header reasonDescHeader = new Header();
        reasonDescHeader.addClassName("form-header");
        reasonDescHeader.setText(getTranslation("PACSConfig.ReasonDesc"));
        Grid.Column reasonDesc = grid.addColumn(PACSConfiguration::getReasonDesc)
                .setAutoWidth(true)
                .setHeader(reasonDescHeader)
                .setFlexGrow(1) // FlexGrow ko 1 kar diya taake zyada jagah le sake
                .setTextAlign(ColumnTextAlign.START);
        reasonDesc.setKey("reasonDesc");
        reasonDesc.setSortProperty("reasonDesc");
        reasonDesc.setSortable(true).setResizable(true);


        // 6. Is Enabled Column
        Header isEnabledHeader = new Header();
        isEnabledHeader.addClassName("form-header");
        isEnabledHeader.setText(getTranslation("PACSConfig.IsEnabled"));
        Grid.Column isEnabled = grid.addColumn(pacsConfig -> pacsConfig.getIsEnabled() != null && pacsConfig.getIsEnabled() == 1 ? "Enable" : "Disable")
                .setAutoWidth(true)
                .setHeader(isEnabledHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        isEnabled.setKey("isEnabled");
        isEnabled.setSortProperty("isEnabled");
        isEnabled.setSortable(true).setResizable(true);

        // 7. Action Revert Column
        Header actionRevertHeader = new Header();
        actionRevertHeader.addClassName("form-header");
        actionRevertHeader.setText(getTranslation("PACSConfig.ActionRevert"));
        Grid.Column actionRevert = grid.addColumn(pacsConfig -> pacsConfig.getActionRevert() != null && pacsConfig.getActionRevert() == 1 ? "Yes" : "No")
                .setAutoWidth(true)
                .setHeader(actionRevertHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        actionRevert.setKey("actionRevert");
        actionRevert.setSortProperty("actionRevert");
        actionRevert.setSortable(true).setResizable(true);

        return grid;
    }


    private void showAddRecord(){
        // SwitchMessageFieldsImplementation argument nikal diya gaya hai
        PACSConfigurationAddEditForm pacsConfigAddEditForm = new PACSConfigurationAddEditForm(
                new PACSConfiguration(), this.pacsConfigurationImplementation);
        pacsConfigAddEditForm.setDp(this.pacsConfigSearchForm.getDp());
        pacsConfigAddEditForm.setDetailsDrawer(this.detailsDrawer);

        this.details.setVisible(false);
        this.edit.setLabel(getTranslation("PACSConfig"));
        detailsDrawer.setContent(pacsConfigAddEditForm);
        detailsDrawer.show();
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    // setMessageBody method ki zaroorat nahi hai
    // private String setMessageBody(String body, String fieldCodes) {
    //     return body;
    // }


    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(PACSConfigurationListView) \n");

            List<PACSConfiguration> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("PACSConfig.ReqType"),
                    getTranslation("PACSConfig.OrigMsgType"),
                    getTranslation("PACSConfig.TranStatus"),
                    getTranslation("PACSConfig.ReasonCode"),
                    getTranslation("PACSConfig.IsEnabled"),
                    getTranslation("PACSConfig.ActionRevert"),
                    getTranslation("PACSConfig.ReasonDesc"),
            };


            int rowNum = 0;
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerFont);
            Row headerRow = sheet.createRow(0);

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
                Cell cell = headerRow.createCell(initializer);
                cell.setCellValue(columns[initializer]);
                cell.setCellStyle(headerCellStyle);
            }

            for (PACSConfiguration pacsConfig : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(pacsConfig.getReqType() != null ? pacsConfig.getReqType() : "NA");
                row.createCell(index++).setCellValue(pacsConfig.getOrigMsgType() != null ? pacsConfig.getOrigMsgType() : "NA");
                row.createCell(index++).setCellValue(pacsConfig.getTranStatus() != null ? pacsConfig.getTranStatus() : "NA");
                row.createCell(index++).setCellValue(pacsConfig.getReasonCode() != null ? pacsConfig.getReasonCode() : "NA");
                // isEnabled ki value ko String mein convert kar diya gaya hai (1/0 se Enable/Disable)
                row.createCell(index++).setCellValue(pacsConfig.getIsEnabled() != null && pacsConfig.getIsEnabled() == 1 ? "Enable" : "Disable");
                // actionRevert ki value ko String mein convert kar diya gaya hai (1/0 se Yes/No)
                row.createCell(index++).setCellValue(pacsConfig.getActionRevert() != null && pacsConfig.getActionRevert() == 1 ? "Yes" : "No");
                row.createCell(index++).setCellValue(pacsConfig.getReasonDesc() != null ? pacsConfig.getReasonDesc() : "");
            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("pacs_config_grid.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(PACSConfigurationListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(PACSConfigurationListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(PACSConfigurationListView): \n" + ExceptionUtils.getStackTrace(e));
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