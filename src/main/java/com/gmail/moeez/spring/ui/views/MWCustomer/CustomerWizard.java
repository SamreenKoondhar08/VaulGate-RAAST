package com.gmail.moeez.spring.ui.views.MWCustomer;


import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.*;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.TabsVariant;
import com.vaadin.flow.router.*;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;

@CssImport("./styles/components/details-drawer.css")
@Route(value = "customerwizard", layout = MainLayout.class)
public class CustomerWizard extends SplitViewFrame implements BeforeEnterObserver, AfterNavigationListener {

    private Notification notification = new Notification();
    private MyLogger Logger = MyLogger.getLogger(CustomerWizard.class);


    @Autowired
    private MWCustomerImplementation mwCustomerImplementation;

    @Autowired
    private UserRepositoryImplementation userRepositoryImplementation;






    private MWCustomerSearchEntity entity;
    private Class previousPageClass;
    private Boolean hasId;

    private AppBar appBar;
    //	private FlexBoxLayout refreshBox;
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private Tab details;
    private Tab addEdit;
    private Tabs tabs;

    //	private Tabs tabsContainer = new Tabs();



    private Tab customerSendSecurityQuestionsTab = new Tab(getTranslation("CustomerSendSecurityQuestionsHistory.SecurityQuestions"));
    //  private Tab customerDetailTab = new Tab("CMSCustomer.AllDetails");
    ;

    private FlexBoxLayout mainContentStructure;
    private FlexBoxLayout mainContent = new FlexBoxLayout();

    @Override
    public void afterNavigation(AfterNavigationEvent afterNavigationEvent) {
        SpringVaadinSession.getCurrent().setAttribute("MWCustomer", null);
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if (!UserSessionUtility.checkUserHasPermission(Access.VDN_MW_CUSTOMER_VIEW)) {
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000, Notification.Position.BOTTOM_END);
        }

        if (((MWCustomerSearchEntity) SpringVaadinSession.getCurrent().getAttribute("MWCustomer")) == null) {
            beforeEnterEvent.forwardTo(MWCustomerListView.class);
        }
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        try {
            this.entity = (MWCustomerSearchEntity) SpringVaadinSession.getCurrent().getAttribute("MWCustomer");
            this.previousPageClass = (Class) SpringVaadinSession.getCurrent().getAttribute("PreviousPage");

            hasId = this.entity.getId() != null ? true : false;
            UI.getCurrent().getPage().setTitle(getTranslation("CustomerSendSecurityQuestionsHistory.SecurityQuestions"));

            Logger.info("MW Customer Wizard started for id : " + this.entity.getId() != null ? this.entity.getId().toString() : "");

            super.onAttach(attachEvent);
            notification.setDuration(10000);
            initAppBar();
            createMainInstructions();
            secLog(UserAction.VIEW, this.entity);

        } catch (Exception e) {
            Logger.error("Error in making view \n", ExceptionUtils.getStackTrace(e));
        }

    }
    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
//			this.appBar.remove(this.refreshBox);
        } catch (Exception e) {
            Logger.error("Error in detaching view: \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private AppBar initAppBar() {
        appBar = MainLayout.get().getAppBar();
        appBar.setNaviMode(AppBar.NaviMode.CONTEXTUAL);
        appBar.getContextIcon().addClickListener(e -> {
            UI.getCurrent().navigate(MWCustomerListView.class);
        });

        appBar.getContextIcon().addClassName("header_navigate");
        appBar.setTitle(this.entity.getFirstname() != null ? getTranslation("CMSCustomer.firstName") + " : " + this.entity.getFirstname() : "New Customer");


//		Button refreshButton = UIUtils.createSmallButton(getTranslation("main.refresh"));
//		refreshButton.setWidth("250");
//		refreshButton.addClassName("custom-primary-button");
//		refreshButton.addClassName("list-item");
//		refreshButton.addClickListener(e -> {
//			UI.getCurrent().getPage().reload();
//		});
//
//		refreshBox = new FlexBoxLayout(refreshButton);
//		refreshBox.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
//		refreshBox.setAlignItems(FlexComponent.Alignment.BASELINE);
//		refreshBox.setPadding(Horizontal.RESPONSIVE_L, Bottom.XS);
//
//
//		appBar.addComponentAtIndex(1, refreshBox);
        return appBar;
    }
    private void createMainInstructions() {
        setViewContent(createContent());
        setViewDetails(createDetailsDrawer());
        detailsDrawer.hide();
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

        this.details = new Tab(getTranslation("main.Details"));
        this.details.addClassNames("tab-bar__heading");
        this.tabs = new Tabs(this.details);

        this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);

        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("main.CMSCustomer"), this.tabs);
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
            detailsDrawer.setVisible(false);
        });

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    }
    private Component createContent() {
        mainContent = new CutomerSendSecurityQuestionsHistoryList(entity, this.mwCustomerImplementation, this.userRepositoryImplementation);

        mainContentStructure = new FlexBoxLayout(createProductTabSection(), mainContent);
        mainContentStructure.setFlexDirection(FlexDirection.COLUMN);
        mainContentStructure.setBoxSizing(BoxSizing.BORDER_BOX);
        mainContentStructure.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);

        return mainContentStructure;
    }

    private void makeMainContent(FlexBoxLayout mainContentComponent) {
        mainContentStructure.remove(mainContent);
        mainContentStructure.add(mainContentComponent);
        mainContent = mainContentComponent;
    }


//    private FlexBoxLayout showCustomerDetails(MWCustomerSearchEntity entity) {
//        return new CMSCustomerDetailsBox(entity);
//    }



    private FlexBoxLayout showSecurityQuestions(MWCustomerSearchEntity entity) {
        return new CutomerSendSecurityQuestionsHistoryList(entity, this.mwCustomerImplementation, this.userRepositoryImplementation);
    }

    private Component createProductTabSection() {

//		FlexBoxLayout section = new FlexBoxLayout();
//		section.setFlexDirection(FlexDirection.COLUMN);
//		section.setFlexWrap(FlexWrap.WRAP);
//		UIUtils.setBackgroundColor("white", section);
//		UIUtils.setBorderRadius(BorderRadius.M, section);

        //customerDetailTab.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_CUSTOMER_VIEW));
        customerSendSecurityQuestionsTab.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_LIST) || UserSessionUtility.checkUserHasPermission(Access.VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_ISSUE));
//

        Tabs tabs = new Tabs(customerSendSecurityQuestionsTab);
        tabs.setSelectedTab(this.customerSendSecurityQuestionsTab);

        UIUtils.setBackgroundColor("white", tabs);
        UIUtils.setBorderRadius(BorderRadius.M, tabs);


        tabs.addSelectedChangeListener(event -> {

//            if(event.getSelectedTab().equals(this.customerDetailTab)){
//                makeMainContent(showCustomerDetails(this.entity));
//            }
            if (event.getSelectedTab().equals(this.customerSendSecurityQuestionsTab)) {
                makeMainContent(showSecurityQuestions(this.entity));
            }



        });

//		section.add(tabs);
//		return section;
        return tabs;
    }








    public String textGenerator(String text) {
        return (text != null && !text.equals("")) ? text : "NA";
    }

    private void secLog(UserAction action, Object object) {
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }





}
