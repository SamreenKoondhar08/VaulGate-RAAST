package com.gmail.moeez.spring.ui.views.SecurityQuestions.CustomerSecurityQuestions;

import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.CustomerSecurityQuestions;
import com.gmail.moeez.spring.Backend.Models.User.Log;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityQuestions.CustomerSecurityQuestionsImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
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


@Route(value="customersecurityquestions", layout = MainLayout.class)
public class CustomerSecurityQuestionsListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(CustomerSecurityQuestionsListView.class);
    private Notification notification = new Notification();
    private CustomerSecurityQuestionsSearchForm securityQuestionsSearchForm;

    @Autowired
    private CustomerSecurityQuestionsImplementation customerSecurityQuestionsImplementation;

    @Autowired
    private MWCustomerImplementation mwCustomerImplementation;

    @Autowired
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    private ConfigurableFilterDataProvider<CustomerSecurityQuestions, Void, CustomerSecurityQuestionsFilter> dp;
    private MZGrid mzGrid;
    private PaginatedGrid<CustomerSecurityQuestions> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab details;
    private AppBar appBar;
    private CustomerSecurityQuestions selectedEntity;

    public CustomerSecurityQuestionsListView(CustomerSecurityQuestionsImplementation customerSecurityQuestionsImplementation){
        this.customerSecurityQuestionsImplementation = customerSecurityQuestionsImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_SECURITY_QUESTIONS)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("CustomerSecurityQuestionsList Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("main.CustomerSecurityQuestions"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            this.mzGrid = new MZGrid();
            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
            Logger.error("Error in attaching view(" + CustomerSecurityQuestionsListView.class + "): \n"  + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + CustomerSecurityQuestionsListView.class + "): \n"  + ExceptionUtils.getStackTrace(e));
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();
        return appBar;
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
                detailsDrawer.setContent(new CustomerSecurityQuestionsSliderDetails(this.selectedEntity));
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.CustomerSecurityQuestions"), this.tabs);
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
        this.securityQuestionsSearchForm.setMzGrid(this.mzGrid);
        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSearchForm() {
        this.securityQuestionsSearchForm = new CustomerSecurityQuestionsSearchForm(this.customerSecurityQuestionsImplementation, this.mwCustomerImplementation,this.dp);
        FlexBoxLayout content = new FlexBoxLayout(this.securityQuestionsSearchForm);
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

    private void showDetails(CustomerSecurityQuestions entity) {
        detailsDrawer.setContent(new CustomerSecurityQuestionsSliderDetails(entity));

        /// Added by Hiba 17 Nov for logs
        log(entity);
        ///
        detailsDrawer.show();
        secLog(UserAction.VIEW,entity);
    }

    ////// Added by Hiba 17 Nov for logs
    public void log( CustomerSecurityQuestions entity){

        Logger.info("The CustomerSecurityQuestions Grid selected , Question: "+entity.getSecurityQuestions()+ "\n");

    }
    /////


    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            Logger.info("Click event triggered for item: " + e.getItem());
            this.selectedEntity = e.getItem();
            Logger.info("before if");
            if(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_SECURITY_QUESTIONS_LIST)) {
                Logger.info(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_SECURITY_QUESTIONS_LIST) + "in if has permission");
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());

            }
        });

        Header mwCustomerHeader = new Header();
        mwCustomerHeader.addClassName("form-header");
        mwCustomerHeader.setText(getTranslation("CustomerSecurityQuestions.mwCustomer"));
        Grid.Column mwCustomer = grid.addColumn(entity -> entity.getMwCustomer() != null ? entity.getMwCustomer().getUsername() : "NA")
                .setAutoWidth(true)
                .setHeader(mwCustomerHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        mwCustomer.setKey("mwCustomer");
        mwCustomer.setSortProperty("mwCustomer");
        mwCustomer.setSortable(true).setResizable(true);

        Header securityQuestionsHeader = new Header();
        securityQuestionsHeader.addClassName("form-header");
        securityQuestionsHeader.setText(getTranslation("CustomerSecurityQuestions.securityQuestionsEnglish"));
        Grid.Column securityQuestions = grid.addColumn(entity -> entity.getSecurityQuestions() != null ? entity.getSecurityQuestions().getQuestion() : "NA")
                .setAutoWidth(true)
                .setHeader(securityQuestionsHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        securityQuestions.setKey("securityQuestions.question");
        securityQuestions.setSortProperty("securityQuestions.question");
        securityQuestions.setSortable(true).setResizable(true);

        Header securityQuestionsFrenchHeader = new Header();
        securityQuestionsFrenchHeader.addClassName("form-header");
        securityQuestionsFrenchHeader.setText(getTranslation("CustomerSecurityQuestions.securityQuestionsFrench"));
        Grid.Column securityQuestionsFrench = grid.addColumn(entity -> entity.getSecurityQuestions() != null ? entity.getSecurityQuestions().getFrQuestion() : "NA")
                .setAutoWidth(true)
                .setHeader(securityQuestionsFrenchHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        securityQuestionsFrench.setKey("securityQuestionsFrench.question");
        securityQuestionsFrench.setSortProperty("securityQuestionsFrench.question");
        securityQuestionsFrench.setSortable(true).setResizable(true);

        Header questionOrderHeader = new Header();
        questionOrderHeader.addClassName("form-header");
        questionOrderHeader.setText(getTranslation("CustomerSecurityQuestions.questionOrder"));
        Grid.Column questionOrder = grid.addColumn(entity -> entity.getQuestionOrder() != null ? entity.getQuestionOrder() : "NA")
                .setAutoWidth(true)
                .setHeader(questionOrderHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        questionOrder.setKey("questionOrder");
        questionOrder.setSortProperty("questionOrder").setSortable(true);
        questionOrder.setResizable(true);

        return grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(CustomerSecurityQuestionsListView) \n");

            List<CustomerSecurityQuestions> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("CustomerSecurityQuestions.mwCustomer"),
                    getTranslation("CustomerSecurityQuestions.securityQuestionsEnglish"),
                    getTranslation("CustomerSecurityQuestions.securityQuestionsFrench"),
                    getTranslation("CustomerSecurityQuestions.questionOrder"),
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

            for (CustomerSecurityQuestions customerSecurityQuestions : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(customerSecurityQuestions.getMwCustomer() != null ? customerSecurityQuestions.getMwCustomer().getUsername() : "NA");
                row.createCell(index++).setCellValue(customerSecurityQuestions.getSecurityQuestions() != null ? customerSecurityQuestions.getSecurityQuestions().getQuestion() : "NA");
                row.createCell(index++).setCellValue(customerSecurityQuestions.getSecurityQuestions() != null ? customerSecurityQuestions.getSecurityQuestions().getFrQuestion() : "NA");
                row.createCell(index++).setCellValue(customerSecurityQuestions.getQuestionOrder() != null ? customerSecurityQuestions.getQuestionOrder() : "NA");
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
            Logger.error("Error in Downloading File(CustomerSecurityQuestionsListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(CustomerSecurityQuestionsListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(CustomerSecurityQuestionsListView): \n" + ExceptionUtils.getStackTrace(e));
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

