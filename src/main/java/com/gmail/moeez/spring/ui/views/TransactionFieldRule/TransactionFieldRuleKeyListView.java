package com.gmail.moeez.spring.ui.views.TransactionFieldRule;


import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.FraudRepositoryImplementation.FraudConfigurationImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.ui.components.Badge;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Right;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.TransactionFieldRule.TransactionFieldRuleDetail.TransactionFieldRuleDetailGrid;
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
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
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
import java.util.List;
import java.util.stream.Collectors;


@Route(value="realtimefraud/configuration/transactionfieldrule", layout = MainLayout.class)
public class TransactionFieldRuleKeyListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    private MyLogger Logger = MyLogger.getLogger(TransactionFieldRuleKeyListView.class);
    private Notification notification = new Notification();
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;
    private String detailsDrawerWidth;

    @Autowired
    private FraudConfigurationImplementation fraudConfigurationImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<TxnBlockKey> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;

    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private Tabs tabs;
    private Tab details;
    private Tab AddRecord;
    private Tab enableDisable;
    private Tab delete;

    private TransactionFieldRuleKeySearchForm transactionFieldRuleKeySearchForm;
//    private TxnBlockKey selectedEntity;

    public TransactionFieldRuleKeyListView(FraudConfigurationImplementation fraudConfigurationImplementation) {
        this.fraudConfigurationImplementation = fraudConfigurationImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        secLog(UserAction.PAGE_OPEN, null);


//        if(!(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_CREATE) || UserSessionUtility.checkUserHasPermission(Access.VDN_USER_EDIT))){
        if(!(UserSessionUtility.checkUserHasPermission(Access.FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_LIST) )){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }

    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("FRM Transaction Field Rule Key List started");
        try {
            UI.getCurrent().getPage().setTitle(getTranslation("main.Fraud.RealTimeFraudConfiguration.TransactionFieldRule"));

            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();

            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();

        }catch(Exception e){
            Logger.error("Error in making view(FRM Transaction Field Rule List View): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(FRM Transaction Field Rule List View): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

//    private AppBar initAppBar() {
//        appBar = MainLayout.get().getAppBar();
//
//        Button AddRecord = UIUtils.createPrimaryButton(getTranslation("FRM.TransactionFieldRule.Key.addRule"));
//        AddRecord.setWidth("250");
//        AddRecord.addClassName("list-item");
//        AddRecord.addClickListener(e -> {
//            showAddRecord();
//        });
private AppBar initAppBar() {
    appBar = MainLayout.get().getAppBar();

    Button AddRecord = UIUtils.createSmallButton("Add Transaction Field Rule");
    AddRecord.setWidth("250");
    AddRecord.addClassName("custom-primary-button");

    AddRecord.addClassName("list-item");
    AddRecord.setDisableOnClick(true);
    AddRecord.addClickListener(e -> {
        Logger.info("The TransactionFieldRule AddEditForm started \n");
        showAddRecord();
        AddRecord.setEnabled(true);

    });
        AddRecordBox = new FlexBoxLayout(AddRecord);
        AddRecordBox.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        AddRecordBox.setAlignItems(FlexComponent.Alignment.BASELINE);
        AddRecordBox.setPadding(Horizontal.RESPONSIVE_L, Bottom.XS);
        AddRecordBox.setVisible(UserSessionUtility.checkUserHasPermission(Access.FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_CREATE));
        AddRecordBox.setBackgroundColor(LumoStyles.Color.Contrast._80);
        appBar.addComponentAtIndex(1, AddRecordBox);
        return appBar;
    }

    private void showAddRecord() {
        secLog(UserAction.CREATE_FORM, null);

        detailsDrawer.setContent(new TransactionFieldRuleKeyAddForm(new TxnBlockKey(), this.fraudConfigurationImplementation, this.detailsDrawer, this.transactionFieldRuleKeySearchForm.getMzGrid().getDataProvider()));

        this.AddRecord.setLabel(getTranslation("FRM.TransactionFieldRule.Key.addRule"));

        // *** YAHAN UPDATE KAREIN ***
        // Full width aur full height set karein
        detailsDrawer.setWidth("100%");
        detailsDrawer.setHeight("100%");

        // Agar aap 'full-width-drawer' class use kar rahe hain, to CSS mein isko 100% width aur height bhi dein.
        // detailsDrawer.addClassName("full-width-drawer");

        detailsDrawerHeader.setTitle(getTranslation("main.Fraud.RealTimeFraudConfiguration.TransactionFieldRule"));

        detailsDrawer.show();
    }

    private void showEditRecord(TxnBlockKey entity) {
        secLog(UserAction.EDIT_FORM, entity);

        this.AddRecord.setVisible(true);
        this.tabs.setSelectedTab(this.AddRecord);

        this.details.setVisible(false);
        this.delete.setVisible(false);
        this.enableDisable.setVisible(false);

        this.AddRecord.setLabel(getTranslation("main.Edit"));
        detailsDrawer.setContent( new TransactionFieldRuleKeyEditForm(
                this.fraudConfigurationImplementation
//                , this.selectedEntity
//                , entity
                , entity
                , this.detailsDrawer
        ));

        detailsDrawerHeader.setTitle(getTranslation("main.Fraud.RealTimeFraudConfiguration.TransactionFieldRule"));
        detailsDrawer.setWidth(detailsDrawerWidth);
        detailsDrawer.show();
    }

    private void showDeleteRecord(TxnBlockKey entity) {
        secLog(UserAction.DELETE_FORM, entity);

//        Make detail drawer object
//        detailsDrawer.setContent(new TransactionTypeRuleKeyDeleteForm(this.fraudConfigurationImplementation, entity, this.detailsDrawer, this.grid));
        this.details.setVisible(false);
        this.enableDisable.setVisible(false);
        this.AddRecord.setVisible(false);

        this.delete.setVisible(true);
        this.tabs.setSelectedTab(this.delete);

        detailsDrawerHeader.setTitle(getTranslation("main.Fraud.RealTimeFraudConfiguration.TransactionFieldRule"));
        detailsDrawer.setWidth(detailsDrawerWidth);
        detailsDrawer.show();
    }

    private void showEnableDisableRecord(TxnBlockKey entity) {
        secLog(UserAction.ENABLE_DISABLE_FORM, entity);

//        Make detail drawer object
        detailsDrawer.setContent(new TransactionFieldRuleKeyEnableDisableForm(this.fraudConfigurationImplementation, entity, this.detailsDrawer, this.grid));
        this.details.setVisible(false);
        this.AddRecord.setVisible(false);
        this.delete.setVisible(false);

        this.enableDisable.setVisible(true);
        this.tabs.setSelectedTab(this.enableDisable);

        detailsDrawerHeader.setTitle(getTranslation("main.Fraud.RealTimeFraudConfiguration.TransactionFieldRule"));
        detailsDrawer.setWidth(detailsDrawerWidth);
        detailsDrawer.show();
    }

    private void showDetails(TxnBlockKey entity) {
        secLog(UserAction.VIEW, entity);

        this.detailsDrawer.setContent(new TransactionFieldRuleKeySliderDetails(entity));
        this.tabs.setSelectedTab(this.details);
        this.details.setVisible(true);
        this.AddRecord.setVisible(false);

        this.delete.setVisible(false);
        this.enableDisable.setVisible(false);

        detailsDrawerHeader.setTitle(getTranslation("main.Fraud.RealTimeFraudConfiguration.TransactionFieldRule"));
        detailsDrawer.setWidth(detailsDrawerWidth);
        detailsDrawer.show();
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
    }


    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.AddRecord = new Tab(getTranslation("FRM.TransactionFieldRule.Key.addRule"));
        this.AddRecord.addClassNames("tab-bar__heading");

        this.enableDisable = new Tab(getTranslation("FRM.TransactionType.Key.enableDisable"));
        this.enableDisable.addClassNames("tab-bar__heading");
        this.enableDisable.setVisible(false);

        this.delete = new Tab(getTranslation("FRM.TransactionType.Key.delete"));
        this.delete.addClassNames("tab-bar__heading");
        this.delete.setVisible(false);

        this.tabs = new Tabs(this.details, this.AddRecord, this.enableDisable, this.delete);

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.Fraud.RealTimeFraudConfiguration.TransactionTypeRuleConfiguration"), this.tabs);

        // *** YAHAN FIX KIYA GAYA HAI ***
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();

            // Full screen size ko default size par wapas set karna
            detailsDrawer.setWidth(detailsDrawerWidth);
            detailsDrawer.setHeight(null); // Height ko wapas 'auto' ya default par set karna
        } );


        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);

        detailsDrawerWidth = detailsDrawer.getWidth();

        return detailsDrawer;
    };

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        transactionFieldRuleKeySearchForm.setMzGrid(this.mzGrid);

        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.transactionFieldRuleKeySearchForm = new TransactionFieldRuleKeySearchForm( this.fraudConfigurationImplementation);
        FlexBoxLayout content = new FlexBoxLayout(this.transactionFieldRuleKeySearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        this.mzGrid.setWidthFull();
        this.mzGrid.getDownloadExcelFileButton().addClickListener(e ->{
            makeExcelFile();
        });
        return this.mzGrid;
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setWidthFull();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);
//        this.grid.addItemClickListener(e -> {
//            this.selectedEntity = e.getItem();
//
//            if(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_VIEW)) {
//                showDetails(e.getItem());
//            }
//        });

        Header ruleNameHeader = new Header();
        ruleNameHeader.addClassName("form-header");
        ruleNameHeader.setText(getTranslation("FRM.TransactionType.Key.ruleName"));
        Grid.Column ruleName = grid.addColumn(user ->  user.getRuleName() != null  ? user.getRuleName() : "NA")
                .setAutoWidth(true)
                .setHeader(ruleNameHeader)
                .setFrozen(true)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        ruleName.setKey("ruleName");
        ruleName.setSortProperty("ruleName").setSortable(true).setResizable(true);

        Header transactionCodeHeader = new Header();
        transactionCodeHeader.addClassName("form-header");
        transactionCodeHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.txnCodeName"));
        Grid.Column transactionCode = grid.addColumn(entity ->  entity.getTransactionCode() != null  ? entity.getTransactionCode().getTransactionName() : "NA")
                .setAutoWidth(true)
                .setHeader(transactionCodeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        transactionCode.setKey("transactionCode");
        transactionCode.setSortProperty("transactionCode").setSortable(true).setResizable(true);

        Header channelUIHeader = new Header();
        channelUIHeader.addClassName("form-header");
        channelUIHeader.setText(getTranslation("FRM.TransactionType.Key.channelUI"));
        Grid.Column channelUI = grid.addColumn(entity ->  entity.getChannelUI() != null  ? entity.getChannelUI().getChannelName() : "NA")
                .setAutoWidth(true)
                .setHeader(channelUIHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        channelUI.setKey("channelUI");
        channelUI.setSortProperty("channelUI").setSortable(true).setResizable(true);

        Header expandHeader = new Header();
        expandHeader.addClassName("form-header");
        expandHeader.setText(getTranslation("FRM.TransactionType.Key.expandDetail"));
        Grid.Column expand = grid.addColumn(new ComponentRenderer<>(this::createExpandIcon))
                .setAutoWidth(true)
                .setHeader(expandHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        expand.setWidth("100px");
        expand.setKey("expand").setResizable(true);
        expand.setVisible(UserSessionUtility.checkUserHasPermission(Access.FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_LIST));


        ComponentRenderer<Badge, TxnBlockKey> IsSystemRuleBadgeRenderer = new ComponentRenderer<>(
                entity ->  {
                    EnumCaptions.YesNoEnum yesNoEnum = EnumCaptions.YesNoEnum.valueOfKey(entity.getIsSystemRule());
                    Badge badge = new Badge(getTranslation(yesNoEnum.getName()), yesNoEnum.getTheme());
                    return badge;
                }
        );

        Header isSystemRuleHeader = new Header();
        isSystemRuleHeader.addClassName("form-header");
        isSystemRuleHeader.setText(getTranslation("FRM.TransactionType.Key.isSystemRule"));
        Grid.Column isSystemRule = this.grid.addColumn(IsSystemRuleBadgeRenderer)
                .setAutoWidth(true)
                .setHeader(isSystemRuleHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        isSystemRule.setWidth("100px");
        isSystemRule.setKey("isSystemRule").setResizable(true);


        ComponentRenderer<Badge, TxnBlockKey> EnabledBadgeRenderer = new ComponentRenderer<>(
                entity ->  {
                    EnumCaptions.YesNoEnum yesNoEnum = EnumCaptions.YesNoEnum.valueOfKey(entity.getEnabled());
                    Badge badge = new Badge(getTranslation(yesNoEnum.getName()), yesNoEnum.getTheme());
                    return badge;
                }
        );

        Header enabledHeader = new Header();
        enabledHeader.addClassName("form-header");
        enabledHeader.setText(getTranslation("FRM.TransactionType.Key.enabled"));
        Grid.Column enabled = this.grid.addColumn(EnabledBadgeRenderer)
                .setAutoWidth(true)
                .setHeader(enabledHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        enabled.setWidth("100px");
        enabled.setKey("enabled").setResizable(true);

        Header enableDisableHeader = new Header();
        enableDisableHeader.addClassName("form-header");
        enableDisableHeader.setText(getTranslation("FRM.TransactionType.Key.enableDisable"));
        Grid.Column enableDisable = this.grid.addColumn(new ComponentRenderer<>(this::makeEnableDisableIcon))
                .setAutoWidth(true)
                .setHeader(enableDisableHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        enableDisable.setWidth("100px");
        enableDisable.setKey("enableDisable").setResizable(true);
        enableDisable.setVisible(UserSessionUtility.checkUserHasPermission(Access.FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_ENABLE_DISABLE));

        Header viewHeader = new Header();
        viewHeader.addClassName("form-header");
        viewHeader.setText(getTranslation("FRM.TransactionType.Key.view"));
        Grid.Column view = this.grid.addColumn(new ComponentRenderer<>(this::makeViewIcon))
                .setAutoWidth(true)
                .setHeader(viewHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        view.setWidth("100px");
        view.setKey("view").setResizable(true);
        view.setVisible(UserSessionUtility.checkUserHasPermission(Access.FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_VIEW));

        Header editHeader = new Header();
        editHeader.addClassName("form-header");
        editHeader.setText(getTranslation("FRM.TransactionType.Key.edit"));
        Grid.Column edit = this.grid.addColumn(new ComponentRenderer<>(this::makeEditIcon))
                .setAutoWidth(true)
                .setHeader(editHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        edit.setWidth("100px");
        edit.setKey("edit").setResizable(true);
        edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_EDIT));

//        Header deleteHeader = new Header();
//        deleteHeader.addClassName("form-header");
//        deleteHeader.setText(getTranslation("FRM.TransactionType.Key.delete"));
//        Grid.Column delete = this.grid.addColumn(new ComponentRenderer<>(this::makeDeleteIcon))
//                .setAutoWidth(true)
//                .setHeader(deleteHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END);
//        delete.setWidth("100px");
//        delete.setKey("delete").setResizable(true);

        makeInnerGrid(this.grid);


        return grid;
    }

    private void makeInnerGrid(PaginatedGrid<TxnBlockKey> grid){
        grid.setDetailsVisibleOnClick(false);
        grid.setItemDetailsRenderer(new ComponentRenderer<>(entity -> {
            return new TransactionFieldRuleDetailGrid(this.fraudConfigurationImplementation, entity, this.detailsDrawer, this.detailsDrawerHeader, this.tabs, this.details, this.AddRecord, this.enableDisable, this.delete);
        }));
    }

    private Component makeEditIcon(TxnBlockKey entity) {
//        this.selectedEntity = entity;

        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.EDIT);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            if(entity.getIsSystemRule()!=null && !entity.getIsSystemRule().equals("1")) {
                showEditRecord(entity);
            }else{
                presentCustomNotification("FRM.TransactionType.Key.notification.systemRuleNotification");
            }
        });

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    private Component makeViewIcon(TxnBlockKey entity) {
//        this.selectedEntity = entity;

        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.SEARCH);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            showDetails(entity);
        });

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    private Component makeEnableDisableIcon(TxnBlockKey entity) {
        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.RANDOM);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            showEnableDisableRecord(entity);
        });

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    private Component makeDeleteIcon(TxnBlockKey entity) {
        Button button = UIUtils.createTertiaryButton(VaadinIcon.CLOSE);
        UIUtils.setTextColor( LumoStyles.Color.Error._100, button.getIcon());
        button.addClickListener(event -> {
            showDeleteRecord(entity);
        });

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    private Component createExpandIcon(TxnBlockKey entity) {
        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.ARROW_CIRCLE_DOWN);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            secLog(UserAction.EXPAND_DETAILS, entity);
            grid.setDetailsVisible(entity, !grid.isDetailsVisible(entity));
        });

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(TransactionFieldRuleKeyListView)");

            List<TxnBlockKey> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("FRM.TransactionType.Key.ruleName"),
                    getTranslation("FRM.TransactionFieldRule.Key.txnCodeName"),
                    getTranslation("FRM.TransactionType.Key.channelUI"),
                    getTranslation("FRM.TransactionType.Key.isSystemRule"),
                    getTranslation("FRM.TransactionType.Key.enabled"),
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

            for (TxnBlockKey entity : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(entity.getRuleName() != null  ? entity.getRuleName() : "NA");
                row.createCell(index++).setCellValue(entity.getTransactionCode() != null  ? entity.getTransactionCode().getTransactionName() : "NA");
                row.createCell(index++).setCellValue(entity.getChannelUI() != null  ? entity.getChannelUI().getChannelName() : "NA");
                row.createCell(index++).setCellValue(entity.getIsSystemRule() != null  ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(entity.getIsSystemRule()).getName()) : "NA");
                row.createCell(index++).setCellValue(entity.getEnabled() != null  ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(entity.getEnabled()).getName()) : "NA");
            }

            for (int initializer = 0; initializer < columns.length; initializer++) {
                sheet.autoSizeColumn(initializer);
            }

            byte[] bytes = convertToByteArray(workbook);
            StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(
                    new StreamResource("Records.xlsx",  new InputStreamFactory() {
                        @Override
                        public InputStream createInputStream() {
                            return new ByteArrayInputStream(bytes);
                        }
                    })
            );
            UI.getCurrent().getPage().setLocation(registration.getResourceUri());

        }
        catch (FileNotFoundException e) {
            Logger.error("Error in Downloading File(TransactionFieldRuleKeyListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(TransactionFieldRuleKeyListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(TransactionFieldRuleKeyListView): \n" + ExceptionUtils.getStackTrace(e));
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


    private void presentCustomNotification(String message){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_START);
        notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        notification.setDuration(10000);
        notification.setText(getTranslation(message));
        notification.setOpened(true);
    }


    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}