package com.gmail.moeez.spring.ui.views.EmailsConfig;

import com.gmail.moeez.spring.Backend.Models.Emails.EmailsConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Emails.EmailsConfigImplementaion;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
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
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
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
 * Created by Hritik on 14/06/2023.
 */

@Route(value="emailsconfig", layout = MainLayout.class)
public class EmailsConfigListView extends SplitViewFrame {
    protected MyLogger Logger = MyLogger.getLogger(EmailsConfigListView.class);

    private Notification notification = new Notification();
    private EmailsConfigSearchForm emailsConfigSearchForm;

    @Autowired
    private EmailsConfigImplementaion emailsConfigImplementaion;

    @Autowired
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    private MZGrid mzGrid;
    private PaginatedGrid<EmailsConfig> grid;
    private ConfigurableFilterDataProvider<EmailsConfig,Void, EmailsConfigFilter> dp;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab AddRecord;
    private Tab details;
    private Tab edit;
    private AppBar appBar;
    private FlexBoxLayout AddRecordBox;
    private EmailsConfig selectedEmailsConfig;

    public EmailsConfigListView(EmailsConfigImplementaion emailsConfigImplementaion) {
        this.emailsConfigImplementaion = emailsConfigImplementaion;
    }

//    @Override
//    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
//        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_EMAILS_CONFIG_LIST)){
//            beforeEnterEvent.forwardTo(Home.class);
//            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
//        }
//        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
//    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("Emails Config Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("EmailsConfig"));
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
            Logger.error("Error in attaching view(" + EmailsConfigListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
            this.appBar.remove(this.AddRecordBox);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + EmailsConfigListView.class + "): \n" + e.getLocalizedMessage());
        }
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();
        Button AddRecord = UIUtils.createSmallButton("Add Emails Config");
        AddRecord.setWidth("250");
        AddRecord.addClassName("custom-primary-button");
        AddRecord.addClassName("list-item");
        AddRecord.addClickListener(e -> {
            Logger.info("The EmailsAddEditForm Started \n");
            showAddRecord();
        });

        AddRecordBox = new FlexBoxLayout(AddRecord);
        AddRecordBox.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        AddRecordBox.setAlignItems(FlexComponent.Alignment.BASELINE);
        AddRecordBox.setPadding(Horizontal.RESPONSIVE_L, Bottom.XS);
        AddRecord.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_EMAILS_CONFIG_CREATE));

        appBar.addComponentAtIndex(1, AddRecordBox);
        return appBar;
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private void showAddRecord(){
//        this.detailsDrawer.setSizeFull(); //6
//        this.detailsDrawer.setVisible(true); //7
        EmailsAddEditForm emailsAddEditForm = new EmailsAddEditForm(
                new EmailsConfig(), this.emailsConfigImplementaion, this.switchMessageFieldsImplementation);
        emailsAddEditForm.setDp(this.emailsConfigSearchForm.getDp());
        emailsAddEditForm.setDetailsDrawer(this.detailsDrawer);

        this.details.setVisible(false);
        this.edit.setLabel("Email Settings");
        detailsDrawer.setContent(emailsAddEditForm);
        detailsDrawer.show();
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(), createMZGrid());
        this.emailsConfigSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");

        this.edit = new Tab(getTranslation("main.Edit"));
        this.edit.addClassNames("tab-bar__heading");
        this.edit.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_EMAILS_CONFIG_EDIT));

        this.tabs = new Tabs(this.details, this.edit);

//		this.tabs.addClassName("tab-bar__heading");

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
        this.tabs.addSelectedChangeListener(e -> {
            Tab selectedTab = this.tabs.getSelectedTab();

            if (selectedTab.equals(this.details)) {
                details.setVisible(true);
                detailsDrawer.setContent(new EmailsConfigSliderDetails(this.selectedEmailsConfig,this.switchMessageFieldsImplementation));
//                this.detailsDrawer.setVisible(true);   //1
//                this.detailsDrawer.setWidth("400px"); //2
            } else if (selectedTab.equals(edit)) {
//                this.detailsDrawer.setSizeFull(); //3
//                this.detailsDrawer.setVisible(true); //4
                EmailsAddEditForm emailsAddEditForm = new EmailsAddEditForm(
                        this.selectedEmailsConfig,this.emailsConfigImplementaion,this.switchMessageFieldsImplementation
                );
                emailsAddEditForm.setDp(this.emailsConfigSearchForm.getDp());
                emailsAddEditForm.setDetailsDrawer(this.detailsDrawer);
                detailsDrawer.setContent(emailsAddEditForm);
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("EmailsConfig"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
//            this.detailsDrawer.setVisible(false); //5
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

    private Component createSearchForm() {
        this.emailsConfigSearchForm = new EmailsConfigSearchForm(this.dp, this.emailsConfigImplementaion);
        FlexBoxLayout content = new FlexBoxLayout(this.emailsConfigSearchForm);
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

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedEmailsConfig = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_EMAILS_CONFIG_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());
            }
        });


        Header subjectHeader = new Header();
        subjectHeader.addClassName("form-header");
        subjectHeader.setText(getTranslation("EmailsConfig.EnglishSubject"));
        Grid.Column subject = grid.addColumn(EmailsConfig::getEngSubject)
                .setAutoWidth(true)
                .setHeader(subjectHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        subject.setKey("engSubject");
        subject.setSortProperty("engSubject");
        subject.setSortable(true).setResizable(true);

        Header frenchSubjectHeader = new Header();
        frenchSubjectHeader.addClassName("form-header");
        frenchSubjectHeader.setText(getTranslation("EmailsConfig.FrenchSubject"));
        Grid.Column frenchSubject = grid.addColumn(EmailsConfig::getFraSubject)
                .setAutoWidth(true)
                .setHeader(frenchSubjectHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        frenchSubject.setKey("fraSubject");
        frenchSubject.setSortProperty("fraSubject");
        frenchSubject.setSortable(true).setResizable(true);

        Header customerTypeHeader = new Header();
        customerTypeHeader.addClassName("form-header");
        customerTypeHeader.setText(getTranslation("EmailsConfig.CustomerType"));
        Grid.Column customer = grid.addColumn(entity -> entity.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(entity.getCustomerType()) : "NA")
                .setAutoWidth(true)
                .setHeader(customerTypeHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        customer.setKey("customerType");
        customer.setSortProperty("customerType");
        customer.setSortable(true).setResizable(true);

        Header categoryHeader = new Header();
        categoryHeader.addClassName("form-header");
        categoryHeader.setText(getTranslation("EmailsConfig.Category"));
        Grid.Column category = grid.addColumn(entity -> entity.getCategory() != null ? entity.getCategory() : "NA")
                .setAutoWidth(true)
                .setHeader(categoryHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        category.setKey("category");
        category.setSortProperty("category");
        category.setSortable(true).setResizable(true);


        Header reasonHeader = new Header();
        reasonHeader.addClassName("form-header");
        reasonHeader.setText(getTranslation("EmailsConfig.Reason"));
        Grid.Column reason = grid.addColumn(EmailsConfig::getReason)
                .setAutoWidth(true)
                .setHeader(reasonHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        reason.setKey("reason");
        reason.setSortProperty("reason");
        reason.setSortable(true).setResizable(true);

        return grid;
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(EmailsConfigListView) \n");

            List<EmailsConfig> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("EmailsConfig.EnglishSubject"),
                    getTranslation("EmailsConfig.FrenchSubject"),
                    getTranslation("EmailsConfig.CustomerType"),
                    getTranslation("EmailsConfig.Category"),
                    getTranslation("EmailsConfig.Reason"),
                    getTranslation("EmailsConfig.EnglishMessage"),
                    getTranslation("EmailsConfig.FrenchMessage"),
                    getTranslation("EmailsConfig.DestEnglishSubject"),
                    getTranslation("EmailsConfig.DestFrenchSubject"),
                    getTranslation("EmailsConfig.DestEnglishMessage"),
                    getTranslation("EmailsConfig.DestFrenchMessage"),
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

            for (EmailsConfig emailsConfig : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(emailsConfig.getEngSubject() != null  ? emailsConfig.getEngSubject() : "NA");
                row.createCell(index++).setCellValue(emailsConfig.getFraSubject() != null  ? emailsConfig.getFraSubject() : "NA");
                row.createCell(index++).setCellValue(emailsConfig.getCustomerType() != null  ? emailsConfig.getCustomerType() : "NA");
                row.createCell(index++).setCellValue(emailsConfig.getCategory() != null  ? emailsConfig.getCategory() : "NA");
                row.createCell(index++).setCellValue(emailsConfig.getReason() != null ? emailsConfig.getReason() : "NA");
                row.createCell(index++).setCellValue(emailsConfig.getEngMessage() != null ? setMessageBody(emailsConfig.getEngMessage(),emailsConfig.getFields()) : "NA");
                row.createCell(index++).setCellValue(emailsConfig.getFraMessage() != null ? setMessageBody(emailsConfig.getFraMessage(),emailsConfig.getFields()): "NA");
                row.createCell(index++).setCellValue(emailsConfig.getDestEngSubject() != null  ? emailsConfig.getDestEngSubject() : "NA");
                row.createCell(index++).setCellValue(emailsConfig.getDestFraSubject() != null  ? emailsConfig.getDestFraSubject() : "NA");
                row.createCell(index++).setCellValue(emailsConfig.getDestEngMessage() != null ? setMessageBody(emailsConfig.getDestEngMessage(),emailsConfig.getDestFields()) : "NA");
                row.createCell(index++).setCellValue(emailsConfig.getDestFraMessage() != null ? setMessageBody(emailsConfig.getDestFraMessage(),emailsConfig.getDestFields()): "NA");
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
            Logger.error("Error in Downloading File(EmailsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(EmailsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(EmailsConfigListView): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private void showDetails(EmailsConfig emailsConfig) {
        detailsDrawer.setContent(new EmailsConfigSliderDetails(emailsConfig,this.switchMessageFieldsImplementation));
        /// Added by Hiba 17 Nov for logs
        log(emailsConfig);
        ///
        detailsDrawer.show();
        secLog(UserAction.VIEW,emailsConfig);
    }

    public void log(EmailsConfig entity){

        Logger.info("The EmailsConfig Grid selected , Subject: "+entity.getEngSubject()+ "\n");
    }

    private String setMessageBody(String body, String fieldCodes) {
        StringBuilder messageBody = new StringBuilder(body != null ? body : "");
        String[] fields = null;
        int iterator = 0;
        if(fieldCodes != null && !fieldCodes.equals("")) {
            fields = fieldCodes.split(",");
            for (int initializer = 0; initializer < messageBody.length(); initializer++) {
                if (messageBody.charAt(initializer) == '%') {
                    messageBody.replace(initializer, initializer + 1, " " + (this.switchMessageFieldsImplementation.
                            findByFieldCode(fields[iterator]) != null ? this.switchMessageFieldsImplementation.
                            findByFieldCode(fields[iterator]).getFieldName().toString() : "") + " ");
                    iterator = iterator != fields.length - 1 ? iterator + 1 : 0;
                }
            }
        }
        return messageBody.toString();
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
