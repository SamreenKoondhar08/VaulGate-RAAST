package com.gmail.moeez.spring.ui.views.AdvertisementConfig;

import com.gmail.moeez.spring.Backend.Models.AdvertisementConfiguration.AdvertisementConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.Models.User.SecurityLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.AdvertisementConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSProductImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms.SmsConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.BoxShadowBorders;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.*;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SMSConfiguration.SMSConfigAddEditForm;
import com.gmail.moeez.spring.ui.views.SMSConfiguration.SMSConfigSearchForm;
import com.gmail.moeez.spring.ui.views.SMSConfiguration.SMSConfigSliderDetails;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.icon.VaadinIcon;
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

import java.io.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by Dawood on 4/3/2020.
 */
@Route(value="advertisementconfig", layout = MainLayout.class)
public class AdvertisementConfigListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(AdvertisementConfigListView.class);
    private Notification notification = new Notification();
    private AdvertisementConfigSearchForm advertisementConfigSearchForm;
    private ConfigurableFilterDataProvider<AdvertisementConfig,Void,AdvertisementConfigFilter> dp;

    @Autowired
    private AdvertisementConfigImplementation advertisementConfigImplementation;

    @Autowired
    private CMSProductImplementation cmsProductImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<AdvertisementConfig> grid;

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
    private AdvertisementConfig selectedAdvertisementConfig;

    public AdvertisementConfigListView(AdvertisementConfigImplementation advertisementConfigImplementation,
                                       CMSProductImplementation cmsProductImplementation){
        this.advertisementConfigImplementation = advertisementConfigImplementation;
        this.cmsProductImplementation = cmsProductImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_ADVERTISEMENT_CONFIG_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Advertisement Config Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("AdvertisementConfig"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
//            e.printStackTrace();
            Logger.error("Error in attaching view(" + AdvertisementConfigListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + AdvertisementConfigListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();

        Button AddRecord = UIUtils.createSmallButton("Add Advertisement Config");
        AddRecord.setWidth("250");
        AddRecord.addClassName("custom-primary-button");
        AddRecord.addClassName("list-item");
        AddRecord.addClickListener(e -> {
            Logger.info("The AdvertisementConfigAddEditForm Started \n");
            showAddRecord();
        });

        AddRecordBox = new FlexBoxLayout(AddRecord);
        AddRecordBox.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        AddRecordBox.setAlignItems(FlexComponent.Alignment.BASELINE);
        AddRecordBox.setPadding(Horizontal.RESPONSIVE_L, Bottom.XS);
        AddRecord.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_ADVERTISEMENT_CONFIG_CREATE));


        appBar.addComponentAtIndex(1, AddRecordBox);
        return appBar;
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.edit = new Tab(getTranslation("main.Edit"));
        this.edit.addClassNames("tab-bar__heading");
        this.edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_ADVERTISEMENT_CONFIG_EDIT));

        this.tabs = new Tabs(this.details, this.edit);

//		this.tabs.addClassName("tab-bar__heading");

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                detailsDrawer.setContent(new AdvertisementConfigSliderDetails(this.selectedAdvertisementConfig));
                this.detailsDrawer.setVisible(true);   //1
                this.detailsDrawer.setWidth("400px"); //2
            } else if (selectedTab.equals(edit)) {
                this.detailsDrawer.setSizeFull(); //3
                this.detailsDrawer.setVisible(true); //4
                AdvertisementConfigAddEditForm advertisementConfigAddEditForm = new AdvertisementConfigAddEditForm(
                        this.selectedAdvertisementConfig,this.advertisementConfigImplementation,this.cmsProductImplementation);
                advertisementConfigAddEditForm.setDp(this.advertisementConfigSearchForm.getDp());
                advertisementConfigAddEditForm.setDetailsDrawer(this.detailsDrawer);
                detailsDrawer.setContent(advertisementConfigAddEditForm);
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("AdvertisementConfig"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
            this.detailsDrawer.setVisible(false); //5
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.advertisementConfigSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.advertisementConfigSearchForm = new AdvertisementConfigSearchForm(this.advertisementConfigImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.advertisementConfigSearchForm);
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

    private void showDetails(AdvertisementConfig advertisementConfig) {
        detailsDrawer.setContent(new AdvertisementConfigSliderDetails(advertisementConfig));
        /// Added by Hiba 17 Nov for logs
        log(advertisementConfig);
        ///
        detailsDrawer.show();
        secLog(UserAction.VIEW,advertisementConfig);
    }

    ////// Added by Hiba 17 Nov for logs
    public void log(AdvertisementConfig entity){

        Logger.info("The AdvertisementConfiguration Grid selected , Category: "+entity.getCategory()+ "\n");
    }
    /////

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedAdvertisementConfig = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_ADVERTISEMENT_CONFIG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());

            }
        });


        Header advertisementTypeHeader = new Header();
        advertisementTypeHeader.addClassName("form-header");
        advertisementTypeHeader.setText(getTranslation("AdvertisementConfig.AdvertisementType"));
        Grid.Column advertisementType = grid.addColumn(advertisementConfig -> advertisementConfig.getAdvertisementType() != null ? EnumCaptions.AdvertisementTypeEnum.valueOfKey(advertisementConfig.getAdvertisementType()) : "NA")
                .setAutoWidth(true)
                .setHeader(advertisementTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        advertisementType.setKey("advertisementType");
        advertisementType.setSortProperty("advertisementType");
        advertisementType.setSortable(true).setResizable(true);

        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("AdvertisementConfig.CustomerType"));
        Grid.Column customer = grid.addColumn(advertisementConfig -> advertisementConfig.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(advertisementConfig.getCustomerType()) : "NA")
                .setAutoWidth(true)
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customer.setKey("customerType");
        customer.setSortProperty("customerType");
        customer.setSortable(true).setResizable(true);

        Header categoryHeader = new Header();
        categoryHeader.addClassName("form-header");
        categoryHeader.setText(getTranslation("AdvertisementConfig.Category"));
        Grid.Column category = grid.addColumn(advertisementConfig -> advertisementConfig.getCategory() != null ? advertisementConfig.getCategory() : "NA")
                .setAutoWidth(true)
                .setHeader(categoryHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        category.setKey("category");
        category.setSortProperty("category");
        category.setSortable(true).setResizable(true);


//        Header productHeader = new Header();
//        productHeader.addClassName("form-header");
//        productHeader.setText(getTranslation("AdvertisementConfig.Product"));
//        Grid.Column product = grid.addColumn(advertisementConfig -> advertisementConfig.getProduct() != null ? advertisementConfig.getProduct().getPRODUCT_NAME() : "NA")
//                .setAutoWidth(true)
//                .setHeader(productHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.START);
//        product.setKey("product");
//        product.setSortProperty("product");
//        product.setSortable(true).setResizable(true);

        Header ageHeader = new Header();
        ageHeader.addClassName("form-header");
        ageHeader.setText(getTranslation("AdvertisementConfig.Age"));
        Grid.Column age = grid.addColumn(advertisementConfig -> advertisementConfig.getAge() != null ? advertisementConfig.getAge() : "NA")
                .setAutoWidth(true)
                .setHeader(ageHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        age.setKey("age");
        age.setSortProperty("age");
        age.setSortable(true).setResizable(true);

        return grid;
    }

    private void showAddRecord(){
        this.detailsDrawer.setSizeFull(); //6
        this.detailsDrawer.setVisible(true); //7
        AdvertisementConfigAddEditForm advertisementConfigAddEditForm = new AdvertisementConfigAddEditForm(
                new AdvertisementConfig(), this.advertisementConfigImplementation, this.cmsProductImplementation);
        advertisementConfigAddEditForm.setDp(this.advertisementConfigSearchForm.getDp());
        advertisementConfigAddEditForm.setDetailsDrawer(this.detailsDrawer);

        this.details.setVisible(false);
        this.edit.setLabel(getTranslation("AdvertisementConfig"));
        detailsDrawer.setContent(advertisementConfigAddEditForm);
        detailsDrawer.show();
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(AdvertisementConfigListView) \n");

            List<AdvertisementConfig> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {getTranslation("AdvertisementConfig.AdvertisementType"),
                    getTranslation("AdvertisementConfig.CustomerType"),
                    getTranslation("AdvertisementConfig.Category"),
                    getTranslation("AdvertisementConfig.Age"),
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

            for (AdvertisementConfig advertisementConfig : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(advertisementConfig.getAdvertisementType() != null ? getTranslation(EnumCaptions.AdvertisementTypeEnum.valueOfKey(advertisementConfig.getAdvertisementType()).getName()) : "NA");
                row.createCell(index++).setCellValue(advertisementConfig.getCustomerType() != null ? getTranslation(EnumCaptions.CustomerTypeEnum.valueOfKey(advertisementConfig.getCustomerType()).getName()) : "NA");
                row.createCell(index++).setCellValue(advertisementConfig.getCategory() != null ? advertisementConfig.getCategory() : "NA");
                row.createCell(index++).setCellValue(advertisementConfig.getAge() != null ? advertisementConfig.getAge() : "NA");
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
            Logger.error("Error in Downloading File(AdvertisementConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(AdvertisementConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (Exception e) {
            Logger.error("Error in Downloading File(AdvertisementConfigListView): \n" + ExceptionUtils.getStackTrace(e));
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

