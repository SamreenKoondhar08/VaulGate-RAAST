package com.gmail.moeez.spring.ui.views.TransactionFieldRule.TransactionFieldRuleDetail;

import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockRule;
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
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Right;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.data.provider.SortDirection;
import com.vaadin.flow.data.renderer.ComponentRenderer;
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

import java.io.*;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionFieldRuleDetailGrid extends FlexBoxLayout {
    private MyLogger Logger = MyLogger.getLogger(TransactionFieldRuleDetailGrid.class);
    private Notification notification = new Notification();

    private FraudConfigurationImplementation fraudConfigurationImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<TxnBlockRule> grid;
    private ConfigurableFilterDataProvider<TxnBlockRule,Void, TransactionFieldRuleDetailFilter> dp;
    private TransactionFieldRuleDetailFilter filter = new TransactionFieldRuleDetailFilter();
    private TxnBlockKey txnBlockKey;
//    private TxnBlockRule selectedEntity;
    private Button AddRecordButton;

    private Integer PageSize = 10;

    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private Tabs tabs;
    private Tab details;
    private Tab AddRecordTab;
    private Tab enableDisableTab;
    private Tab deleteTab;

    public TransactionFieldRuleDetailGrid(FraudConfigurationImplementation fraudConfigurationImplementation, TxnBlockKey txnBlockKey, DetailsDrawer detailsDrawer, DetailsDrawerHeader detailsDrawerHeader, Tabs tabs, Tab details, Tab addRecordTab, Tab enableDisableTab, Tab deleteTab) {
        this.detailsDrawer = detailsDrawer;
        this.detailsDrawerHeader = detailsDrawerHeader;
        this.tabs = tabs;
        this.details = details;
        this.AddRecordTab = addRecordTab;
        this.enableDisableTab = enableDisableTab;
        this.deleteTab = deleteTab;

        this.txnBlockKey = txnBlockKey;
        this.fraudConfigurationImplementation = fraudConfigurationImplementation;
        this.filter.setTxnBlockKey(this.txnBlockKey);

        this.AddRecordButton = UIUtils.createPrimaryButton(getTranslation("FRM.TransactionField.detail.add"));
        this.AddRecordButton.setMaxWidth("250px");
        this.AddRecordButton.addClassName("list-item");
        this.AddRecordButton.addClickListener(e -> {
            showAddRecord();
        });
        this.AddRecordButton.setVisible(UserSessionUtility.checkUserHasPermission(Access.FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_CREATE));


        H4 heading = new H4(getTranslation("FRM.TransactionField.Key.detail"));
//        UIUtils.setTextColor(LumoStyles.Color.Primary._100, heading);
        add(heading, this.AddRecordButton, createMZGrid());
        this.setWidthFull();
        this.setHeightFull();
        this.setBackgroundColor(LumoStyles.Color.Contrast._5);
        this.setJustifyContentMode(JustifyContentMode.AROUND);
        this.setJustifyContentMode(JustifyContentMode.CENTER);
        this.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        this.setMargin(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        this.setPadding(Horizontal.RESPONSIVE_M, Vertical.RESPONSIVE_M);
        this.setMargin(Horizontal.RESPONSIVE_M, Vertical.RESPONSIVE_M);
        this.setPadding(Horizontal.RESPONSIVE_L, Vertical.RESPONSIVE_L);
        this.setMargin(Horizontal.RESPONSIVE_L, Vertical.RESPONSIVE_L);
        this.setBoxSizing(BoxSizing.BORDER_BOX);
        this.setFlexDirection(FlexDirection.COLUMN);
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
        this.mzGrid.setWidthFull();
        return this.mzGrid;
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
//        this.dp = getGridDataProvider();
//        this.grid.setDataProvider(this.dp);

        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);
        this.grid.setWidthFull();
        this.grid.setHeightByRows(true);
//        this.grid.addItemClickListener(e -> {
//            this.selectedEntity = e.getItem();
//
//            if(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_VIEW)) {
////                showDetails(e.getItem());
//            }
//        });

        Header fieldInfoHeader = new Header();
        fieldInfoHeader.addClassName("form-header");
        fieldInfoHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.fieldID"));
        Grid.Column fieldInfo = grid.addColumn(entity ->  entity.getFieldInfo() != null  ? entity.getFieldInfo().getFieldName() : "NA")
                .setAutoWidth(true)
                .setHeader(fieldInfoHeader)
//                .setFrozen(true)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        fieldInfo.setKey("fieldInfo");
        fieldInfo.setSortProperty("fieldInfo").setSortable(true).setResizable(true);

        ComponentRenderer<Badge, TxnBlockRule> conditionBadgeRenderer = new ComponentRenderer<>(
                frmTransactionTypeRuleDetail ->  {
                    EnumCaptions.OperatorConditions operatorConditions = EnumCaptions.OperatorConditions.valueOfKey(frmTransactionTypeRuleDetail.getCondition());
                    Badge badge = new Badge(getTranslation(operatorConditions.getName()), operatorConditions.getTheme());
                    return badge;
                }
        );

        Header conditionHeader = new Header();
        conditionHeader.addClassName("form-header");
        conditionHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.condition"));
        Grid.Column condition = grid.addColumn(conditionBadgeRenderer)
                .setAutoWidth(true)
                .setHeader(conditionHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        condition.setKey("condition");
        condition.setSortProperty("condition").setSortable(true).setResizable(true);

        Header valueHeader = new Header();
        valueHeader.addClassName("form-header");
        valueHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.value"));
        Grid.Column value = grid.addColumn(entity ->  entity.getValue() != null  ? entity.getValue() : "NA")
                .setAutoWidth(true)
                .setHeader(valueHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        value.setKey("value");
        value.setSortProperty("value").setSortable(true).setResizable(true);

        Header responseHeader = new Header();
        responseHeader.addClassName("form-header");
        responseHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.response"));
        Grid.Column response = grid.addColumn(entity ->  entity.getFrmResponse() != null  ? entity.getFrmResponse().toString() : "NA")
                .setAutoWidth(true)
                .setHeader(responseHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        response.setKey("switchRespCodes");
        response.setSortProperty("switchRespCodes").setSortable(true).setResizable(true);

        Header priorityHeader = new Header();
        priorityHeader.addClassName("form-header");
        priorityHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.priority"));
        Grid.Column priority = grid.addColumn(entity ->  entity.getPriority() != null  ? entity.getPriority() : "NA")
                .setAutoWidth(true)
                .setHeader(priorityHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        priority.setKey("priority");
        priority.setSortProperty("priority").setSortable(true).setResizable(true);

        ComponentRenderer<Badge, TxnBlockRule> EnabledBadgeRenderer = new ComponentRenderer<>(
                TxnBlockRule ->  {
                    EnumCaptions.YesNoEnum yesNoEnum = EnumCaptions.YesNoEnum.valueOfKey(TxnBlockRule.getEnabled());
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
        enableDisable.setVisible(UserSessionUtility.checkUserHasPermission(Access.FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_ENABLE_DISABLE));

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
        view.setVisible(UserSessionUtility.checkUserHasPermission(Access.FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_VIEW));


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
        edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_EDIT));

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

        return grid;
    }

    private Component makeViewIcon(TxnBlockRule entity) {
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

    private Component makeEditIcon(TxnBlockRule entity) {
//        this.selectedEntity = entity;

        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.EDIT);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            showEditRecord(entity);
        });

        ListItem item = new ListItem("", button);
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    private Component makeEnableDisableIcon(TxnBlockRule entity) {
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

    private Component makeDeleteIcon(TxnBlockRule entity) {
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

    private void showDetails(TxnBlockRule entity) {
        secLog(UserAction.VIEW, entity);

        detailsDrawer.setContent(new TransactionFieldRuleDetailSliderDetails(entity, this.txnBlockKey));
        this.tabs.setSelectedTab(this.details);
        this.details.setVisible(true);

        this.AddRecordTab.setVisible(false);
//        this.AddRecordTab.setLabel(getTranslation("FRM.TransactionType.Detail.editRule"));
        this.deleteTab.setVisible(false);
        this.enableDisableTab.setVisible(false);

        detailsDrawerHeader.setTitle(getTranslation("FRM.TransactionField.Key.detail"));
        detailsDrawer.show();
    }

    private void showAddRecord() {
        secLog(UserAction.CREATE_FORM, null);

//        Make detail drawer object
        detailsDrawer.setContent(new TransactionFieldRuleDetailAddEditForm(this.fraudConfigurationImplementation, new TxnBlockRule(this.txnBlockKey), this.detailsDrawer, this.dp));
        this.details.setVisible(false);
        this.deleteTab.setVisible(false);
        this.enableDisableTab.setVisible(false);
        this.AddRecordTab.setVisible(true);
        this.AddRecordTab.setLabel(getTranslation("FRM.TransactionField.detail.add"));
        detailsDrawerHeader.setTitle(getTranslation("FRM.TransactionField.Key.detail"));
        detailsDrawer.show();
    }

    private void showEditRecord(TxnBlockRule entity) {
        secLog(UserAction.EDIT_FORM, entity);

        this.details.setVisible(false);
        this.AddRecordTab.setVisible(true);
        this.tabs.setSelectedTab(this.AddRecordTab);

        this.deleteTab.setVisible(false);
        this.enableDisableTab.setVisible(false);

        this.AddRecordTab.setLabel(getTranslation("FRM.TransactionField.detail.edit"));
        detailsDrawerHeader.setTitle(getTranslation("FRM.TransactionField.Key.detail"));

        detailsDrawer.setContent(new TransactionFieldRuleDetailAddEditForm(
                this.fraudConfigurationImplementation
//                , this.selectedEntity
//                , txnBlockKey
                , entity
                , this.detailsDrawer
                , this.dp
        ));
        detailsDrawer.show();
    }

    private void showDeleteRecord(TxnBlockRule frmTransactionTypeRuleDetail) {
        secLog(UserAction.DELETE_FORM, txnBlockKey);

//        Make detail drawer object
//        detailsDrawer.setContent(new TransactionTypeRuleDetailDeleteForm(this.fraudConfigurationImplementation, frmTransactionTypeRuleDetail, this.detailsDrawer, this.grid));
        this.details.setVisible(false);
        this.enableDisableTab.setVisible(false);
        this.AddRecordTab.setVisible(false);

        this.deleteTab.setVisible(true);
        this.tabs.setSelectedTab(this.deleteTab);

        detailsDrawerHeader.setTitle(getTranslation("FRM.TransactionField.Key.detail"));
        detailsDrawer.show();
    }


    private void showEnableDisableRecord(TxnBlockRule entity) {
        secLog(UserAction.ENABLE_DISABLE_FORM, entity);

//        Make detail drawer object
        detailsDrawer.setContent(new TransactionFieldRuleDetailEnableDisableForm(this.fraudConfigurationImplementation, entity, this.detailsDrawer, this.grid));
        this.details.setVisible(false);
        this.AddRecordTab.setVisible(false);
        this.deleteTab.setVisible(false);

        this.enableDisableTab.setVisible(true);
        this.tabs.setSelectedTab(this.enableDisableTab);
        detailsDrawerHeader.setTitle(getTranslation("FRM.TransactionField.Key.detail"));
        detailsDrawer.show();
    }

    private ConfigurableFilterDataProvider<TxnBlockRule,Void, TransactionFieldRuleDetailFilter> getGridDataProvider(){
        DataProvider<TxnBlockRule, TransactionFieldRuleDetailFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<TransactionFieldRuleDetailFilter> filter = query.getFilter();

                            List<TxnBlockRule> list =
                                    this.fraudConfigurationImplementation.findFRMTransactionFieldRuleDetailByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getTxnBlockKey()).orElse(null)

                                    );

                            this.mzGrid.updateGrid(list);
                            return list.stream();
                        },

                        query -> {
                            Optional<TransactionFieldRuleDetailFilter> filter = query.getFilter();
                            return this.fraudConfigurationImplementation.countFRMTransactionFieldRuleDetailByFilterCriteria(
                                    filter.map(f -> f.getTxnBlockKey()).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.filter);
        return this.dp;
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(TransactionFieldRuleKeyListView)");

            List<TxnBlockRule> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("FRM.TransactionFieldRule.Key.fieldID"),
                    getTranslation("FRM.TransactionFieldRule.Key.condition"),
                    getTranslation("FRM.TransactionFieldRule.Key.value"),
                    getTranslation("FRM.TransactionFieldRule.Key.response"),
                    getTranslation("FRM.TransactionFieldRule.Key.priority"),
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

            for (TxnBlockRule entity : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(entity.getFieldInfo() != null  ? entity.getFieldInfo().getFieldName() : "NA");
                row.createCell(index++).setCellValue(entity.getCondition() != null  ? getTranslation(EnumCaptions.OperatorConditions.valueOfKey(entity.getCondition()).getName()) : "NA");
                row.createCell(index++).setCellValue(entity.getValue() != null  ? entity.getValue() : "NA");
                row.createCell(index++).setCellValue(entity.getFrmResponse() != null  ? entity.getFrmResponse().toString() : "NA");
                row.createCell(index++).setCellValue(entity.getPriority() != null  ? entity.getPriority() : "NA");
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
            Logger.error("Error in Downloading File(TransactionFieldRuleDetailGrid): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(TransactionFieldRuleDetailGrid): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(TransactionFieldRuleDetailGrid): \n" + ExceptionUtils.getStackTrace(e));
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
