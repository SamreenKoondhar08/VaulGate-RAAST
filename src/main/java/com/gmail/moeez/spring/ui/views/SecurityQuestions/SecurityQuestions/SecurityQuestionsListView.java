package com.gmail.moeez.spring.ui.views.SecurityQuestions.SecurityQuestions;

import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.CustomerSecurityQuestions;
import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.SecurityQuestions;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityQuestions.SecurityQuestionsImplementation;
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


@Route(value="securityquestions", layout = MainLayout.class)
public class SecurityQuestionsListView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(SecurityQuestionsListView.class);
    private Notification notification = new Notification();
    private SecurityQuestionsSearchForm securityQuestionsSearchForm;

    @Autowired
    private SecurityQuestionsImplementation securityQuestionsImplementation;

    @Autowired
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    private ConfigurableFilterDataProvider<SecurityQuestions, Void, SecurityQuestionsFilter> dp;
    private MZGrid mzGrid;
    private PaginatedGrid<SecurityQuestions> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;

    private Tabs tabs;
    private Tab details;
    private AppBar appBar;
    private SecurityQuestions selectedEntity;

    public SecurityQuestionsListView(SecurityQuestionsImplementation securityQuestionsImplementation){
        this.securityQuestionsImplementation = securityQuestionsImplementation;
    }


    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_SECURITY_QUESTIONS_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("SecurityQuestionsList Page Started \n");
        UI.getCurrent().getPage().setTitle(getTranslation("main.SecurityQuestions"));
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
            Logger.error("Error in attaching view(" + SecurityQuestionsListView.class + "): \n"  + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + SecurityQuestionsListView.class + "): \n" + ExceptionUtils.getStackTrace(e));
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
                detailsDrawer.setContent(new SecurityQuestionsSliderDetails(this.selectedEntity));
            }
        });


        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.SecurityQuestions"), this.tabs);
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
        this.securityQuestionsSearchForm = new SecurityQuestionsSearchForm(this.securityQuestionsImplementation,this.dp);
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

    private void showDetails(SecurityQuestions entity) {
        detailsDrawer.setContent(new SecurityQuestionsSliderDetails(entity));

        /// Added by Hiba 17 Nov for logs
        log(entity);
        ///
        detailsDrawer.show();
        secLog(UserAction.VIEW,entity);
    }


    ////// Added by Hiba 17 Nov for logs
    public void log( SecurityQuestions entity){

        Logger.info("The SecurityQuestions Grid selected , Description: "+entity.getDescription() + "\n");

    }
    /////


    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();
        this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        this.grid.addItemClickListener(e -> {
            this.selectedEntity = e.getItem();

            if(UserSessionUtility.checkUserHasPermission(Access.VDN_SECURITY_QUESTIONS_VIEW)) {
                setViewDetails(createDetailsDrawer());
                showDetails(e.getItem());

            }
        });

        Header questionHeader = new Header();
        questionHeader.addClassName("form-header");
        questionHeader.setText(getTranslation("SecurityQuestions.question"));
        Grid.Column question = grid.addColumn(entity -> entity.getQuestion() != null ? entity.getQuestion() : "NA")
                .setAutoWidth(true)
                .setHeader(questionHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        question.setKey("question");
        question.setSortProperty("question");
        question.setSortable(true).setResizable(true);

        Header frQuestionHeader = new Header();
        frQuestionHeader.addClassName("form-header");
        frQuestionHeader.setText(getTranslation("SecurityQuestions.frQuestion"));
        Grid.Column frQuestion = grid.addColumn(entity -> entity.getFrQuestion() != null ? entity.getFrQuestion() : "NA")
                .setAutoWidth(true)
                .setHeader(frQuestionHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        frQuestion.setKey("frQuestion");
        frQuestion.setSortProperty("frQuestion");
        frQuestion.setSortable(true).setResizable(true);

        Header descriptionHeader = new Header();
        descriptionHeader.addClassName("form-header");
        descriptionHeader.setText(getTranslation("SecurityQuestions.description"));
        Grid.Column description = grid.addColumn(entity -> entity.getDescription() != null ? entity.getDescription() : "NA")
                .setAutoWidth(true)
                .setHeader(descriptionHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.START);
        description.setKey("description");
//        description.setSortProperty("description").setSortable(true);
        description.setResizable(true);

        return grid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    private void makeExcelFile() {
        try {
            Logger.info("Making Excel File For Download Grid(SecurityQuestionsListView) \n");

            List<SecurityQuestions> list = grid.getDataProvider()
                    .fetch(new Query<>())
                    .collect(Collectors.toList());

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("grid");
            String[] columns = {
                    getTranslation("SecurityQuestions.question"),
                    getTranslation("SecurityQuestions.frQuestion"),
                    getTranslation("SecurityQuestions.description"),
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

            for (SecurityQuestions securityQuestions : list) {
                int index = 0;
                Row row = sheet.createRow(++rowNum);
                row.createCell(index++).setCellValue(securityQuestions.getQuestion() != null ? securityQuestions.getQuestion() : "NA");
                row.createCell(index++).setCellValue(securityQuestions.getFrQuestion() != null ? securityQuestions.getFrQuestion() : "NA");
                row.createCell(index++).setCellValue(securityQuestions.getDescription() != null ? securityQuestions.getDescription() : "NA");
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
            Logger.error("Error in Downloading File(SecurityQuestionsListView): \n" + ExceptionUtils.getStackTrace(e));
        } catch (IOException e) {
            Logger.error("Error in Downloading File(SecurityQuestionsListView): \n" + ExceptionUtils.getStackTrace(e));
        }
        catch (Exception e) {
            Logger.error("Error in Downloading File(SecurityQuestionsListView): \n" + ExceptionUtils.getStackTrace(e));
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

