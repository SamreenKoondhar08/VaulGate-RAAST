package com.gmail.moeez.spring.ui.views.MWCustomer;

import com.gmail.moeez.spring.Backend.Models.CMS.CustomerSendSecurityQuestionsHistory;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Right;
import com.gmail.moeez.spring.ui.layout.size.Top;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.views.TransactionLogging.TransactionLogListView;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.server.StreamRegistration;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.io.ByteArrayInputStream;
import java.util.Base64;

public class CutomerSendSecurityQuestionsHistoryList extends FlexBoxLayout {

    protected MyLogger Logger = MyLogger.getLogger(TransactionLogListView.class);
    private Notification notification = new Notification();
    private CustomerSendSecurityQuestionsHistorySearchForm customerSendSecurityQuestionsHistorySearchForm;

    private MWCustomerImplementation mwCustomerImplementation;
    private UserRepositoryImplementation userRepositoryImplementation;
    private MWCustomerSearchEntity entity;

    private MZGrid mzGrid;
    private PaginatedGrid<CustomerSendSecurityQuestionsHistory> grid;

    private FlexBoxLayout flexBoxLayout;
    private Integer PageSize = 10;
    private DetailsDrawer detailsDrawer;
    private Tab tab;



    public CutomerSendSecurityQuestionsHistoryList(MWCustomerSearchEntity entity, MWCustomerImplementation mwCustomerImplementation, UserRepositoryImplementation userRepositoryImplementation) {
        this.entity = entity;
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.userRepositoryImplementation = userRepositoryImplementation;

        try {
            this.setFlexDirection(FlexDirection.ROW);
            this.setFlexWrap(FlexWrap.WRAP);
            this.setAlignItems(Alignment.BASELINE);
            this.setPadding(Top.RESPONSIVE_L);

            UIUtils.setBackgroundColor("white", this);
            UIUtils.setBorderRadius(BorderRadius.M, this);

            add(createContent());
        }catch(Exception e){
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }
    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(
                new H4(getTranslation("CustomerSendSecurityQuestionsHistory.title")),
                createSendButtonForm(),
                createSearchForm(),
                createMZGrid());
        this.customerSendSecurityQuestionsHistorySearchForm.setMzGrid(this.mzGrid);

        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private Component createSendButtonForm(){
        CustomerSendSecurityQuestionsHistory customerSendSecurityQuestionsHistory = new CustomerSendSecurityQuestionsHistory();
        customerSendSecurityQuestionsHistory.setMwCustomer(this.entity);
        return new CustomerSendSecurityQuestionForm(customerSendSecurityQuestionsHistory, this.mwCustomerImplementation);
    }

    private Component createSearchForm() {
        this.customerSendSecurityQuestionsHistorySearchForm = new CustomerSendSecurityQuestionsHistorySearchForm(this.entity, this.mwCustomerImplementation, this.userRepositoryImplementation );
        FlexBoxLayout content = new FlexBoxLayout(new H4(getTranslation("CustomerSendSecurityQuestionsHistory.history")), this.customerSendSecurityQuestionsHistorySearchForm);
        content.setPadding(Horizontal.XS, Top.L);
        content.setFlexDirection(FlexDirection.COLUMN);
        return content;
    }

    private Component createMZGrid(){
        this.mzGrid = new MZGrid(createGrid(), this.PageSize);
        this.mzGrid.getMZGridWithHeader().setVisible(false);
        this.mzGrid.getGrid().setRowsDraggable(false);
        return this.mzGrid;
    }

    private PaginatedGrid createGrid() {
        this.grid = new PaginatedGrid<>();

//		this.grid.addItemClickListener(e -> {
//			if(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_WALLET_STATUS_HISTORY_VIEW)) {
//				showDetails(e.getItem());
//			}
//		});

        Header userHeader = new Header();
        userHeader.addClassName("form-header");
        userHeader.setText(getTranslation("CustomerSendSecurityQuestionsHistory.user"));
        Grid.Column user = this.grid.addColumn(customerSendSecurityQuestionsHistory -> customerSendSecurityQuestionsHistory.getUser() != null ? customerSendSecurityQuestionsHistory.getUser().getUsername() : "NA")
                .setAutoWidth(true)
                .setFrozen(true)
                .setHeader(userHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        user.setWidth("100px");
        user.setKey("user");
        user.setSortProperty("user").setSortable(true).setResizable(true);

        Header ipHeader = new Header();
        ipHeader.addClassName("form-header");
        ipHeader.setText(getTranslation("CustomerSendSecurityQuestionsHistory.ip"));
        Grid.Column ip = this.grid.addColumn(customerSendSecurityQuestionsHistory -> customerSendSecurityQuestionsHistory.getSystemIp() != null ? customerSendSecurityQuestionsHistory.getSystemIp() : "NA")
                .setAutoWidth(true)
                .setHeader(ipHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        ip.setWidth("100px");
        ip.setKey("ip");
        ip.setSortProperty("ip").setSortable(true).setResizable(true);

        Header secretQuestionSendDateHeader = new Header();
        secretQuestionSendDateHeader.addClassName("form-header");
        secretQuestionSendDateHeader.setText(getTranslation("CustomerSendSecurityQuestionsHistory.secretQuestionSendDate"));
        Grid.Column secretQuestionSendDate = grid.addColumn(
//				new LocalDateTimeRenderer<>(
                customerSendSecurityQuestionsHistory ->  customerSendSecurityQuestionsHistory.getSecretQuestionSendDate() != null ? UIUtils.getLocalDateTime(customerSendSecurityQuestionsHistory.getSecretQuestionSendDate()) : "NA")
//		)
                .setAutoWidth(true)
                .setHeader(secretQuestionSendDateHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END)
                ;
        secretQuestionSendDate.setKey("secretQuestionSendDate");
        secretQuestionSendDate.setSortProperty("secretQuestionSendDate");
        secretQuestionSendDate.setSortable(true).setResizable(true);

//        Header fileNameHeader = new Header();
//        fileNameHeader.addClassName("form-header");
//        fileNameHeader.setText(getTranslation("CustomerSendSecurityQuestionsHistory.fileName"));
//        Grid.Column fileName = grid.addColumn(
//                customerSendSecurityQuestionsHistory ->  customerSendSecurityQuestionsHistory.getFileName() != null ? customerSendSecurityQuestionsHistory.getFileName() : "NA")
////		)
//                .setAutoWidth(true)
//                .setHeader(fileNameHeader)
//                .setFlexGrow(0)
//                .setTextAlign(ColumnTextAlign.END)
//                ;
//        fileName.setKey("fileName").setResizable(true);
//        fileName.setSortProperty("fileName");
//        fileName.setSortable(true);

        if(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_DOWNLOAD)) {
            Header fileDownloadHeader = new Header();
            fileDownloadHeader.addClassName("form-header");
            fileDownloadHeader.setText(getTranslation("CustomerSendSecurityQuestionsHistory.file"));
            Grid.Column fileDownload = grid.addColumn(new ComponentRenderer<>(this::createFileDownloadIcon))
                    .setAutoWidth(true)
                    .setHeader(fileDownloadHeader);
            fileDownload.setKey("fileDownload").setResizable(true);
            fileDownload.setWidth("200px");
        }

        return grid;
    }

    private Component createChannel(TransactionLog transactionLog) {
        ListItem item = new ListItem(transactionLog.getChannel() != null ? transactionLog.getChannel().getChannelName() : "NA");
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        return item;
    }

    private Component createFileDownloadIcon(CustomerSendSecurityQuestionsHistory customerSendSecurityQuestionsHistory) {
        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.DOWNLOAD);
        UIUtils.setTextColor("var(--default-primary-color)", button);
        button.addClickListener(event -> {
            try {
                final StreamResource resource = new StreamResource(customerSendSecurityQuestionsHistory.getFileName(),
                        () -> new ByteArrayInputStream(Base64.getDecoder().decode(customerSendSecurityQuestionsHistory.getFile())));
                final StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(resource);
                UI.getCurrent().getPage().open(registration.getResourceUri().toString());
                secLog(UserAction.DOWNLOAD, customerSendSecurityQuestionsHistory);
            }catch(Exception e1){
                Logger.error("Error on Document Download \n" + ExceptionUtils.getStackTrace(e1));
            }
        });

        ListItem item = new ListItem(customerSendSecurityQuestionsHistory.getFileName());
        item.setPadding(Vertical.XS);
        item.setSpacing(Right.M);
        item.setPrefix(button);
//		item.setMaxWidth("300px");

        return item;
    }
    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public DetailsDrawer getDetailsDrawer() {
        return detailsDrawer;
    }

    public void setDetailsDrawer(DetailsDrawer detailsDrawer) {
        this.detailsDrawer = detailsDrawer;
    }

    public Tab getTab() {
        return tab;
    }

    public void setTab(Tab tab) {
        this.tab = tab;
    }

    private void presentSuccessfulNotification(){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_START);
        this.notification.setThemeName(NotificationVariant.LUMO_CONTRAST.getVariantName());
        this.notification.setDuration(10000);
        this.notification.setText(getTranslation("main.SaveSuccessful"));
        this.notification.setOpened(true);
    }

    private void presentUnsucessfulNotification(Exception message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
        this.notification.setDuration(10000);
        this.notification.setText("Error: " + message.getCause().getMessage());
        this.notification.setOpened(true);
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }







}
