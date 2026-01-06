//package com.gmail.moeez.spring.ui.views;
//
//import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
//import com.gmail.moeez.spring.Configuration.TranslationProvider;
//import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
//import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
//import com.gmail.moeez.spring.ui.components.navigation.bar.TabBar;
//import com.gmail.moeez.spring.ui.components.navigation.drawer.NaviDrawer;
//import com.gmail.moeez.spring.ui.components.navigation.drawer.NaviItem;
//import com.gmail.moeez.spring.ui.components.navigation.drawer.NaviMenu;
//import com.gmail.moeez.spring.ui.util.UIUtils;
//import com.gmail.moeez.spring.ui.util.css.FlexDirection;
//import com.gmail.moeez.spring.ui.util.css.Overflow;
//import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
//import com.gmail.moeez.spring.services.EnumCaptions;
//import com.vaadin.flow.component.*;
//import com.vaadin.flow.component.dependency.CssImport;
//import com.vaadin.flow.component.dependency.JsModule;
//import com.vaadin.flow.component.html.Div;
//import com.vaadin.flow.component.html.Image;
//import com.vaadin.flow.component.icon.Icon;
//import com.vaadin.flow.component.icon.VaadinIcon;
//import com.vaadin.flow.component.notification.Notification;
//import com.vaadin.flow.component.page.Viewport;
//import com.vaadin.flow.router.AfterNavigationEvent;
//import com.vaadin.flow.router.AfterNavigationObserver;
//import com.vaadin.flow.router.RouterLayout;
//import com.vaadin.flow.server.*;
//import com.vaadin.flow.theme.lumo.Lumo;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//
//import java.io.ByteArrayInputStream;
//import java.io.InputStream;
//
//import static java.lang.System.setProperty;
//
//
//
//@CssImport(value = "./styles/components/floating-action-button.css", themeFor = "vaadin-button")
//@CssImport(value = "./styles/components/grid.css", themeFor = "vaadin-grid")
//@CssImport("./styles/lumo/border-radius.css")
//@CssImport("./styles/lumo/icon-size.css")
//@CssImport("./styles/lumo/margin.css")
//@CssImport("./styles/lumo/padding.css")
//@CssImport("./styles/lumo/shadow.css")
//@CssImport("./styles/lumo/spacing.css")
//@CssImport("./styles/lumo/typography.css")
//@CssImport("./styles/misc/box-shadow-borders.css")
//@CssImport(value = "./styles/styles.css", include = "lumo-badge")
//@JsModule("@vaadin/vaadin-lumo-styles/badge")
//@PWA(name = "Vaulsys ApiGateway", shortName = "VS ApiGateway", iconPath = "Icons/illico_cash.png", backgroundColor = "#FFB713", themeColor = "#FFB713"
//)
//@Viewport("width=device-width, minimum-scale=1.0, initial-scale=1.0, user-scalable=yes")
//
//public class MainLayout extends FlexBoxLayout
//        implements RouterLayout, PageConfigurator, AfterNavigationObserver {
//
//    private static final Logger log = LoggerFactory.getLogger(MainLayout.class);
//    private static final String CLASS_NAME = "root";
//
//    private Div appHeaderOuter;
//
//    private FlexBoxLayout row;
//    private NaviDrawer naviDrawer;
//    private FlexBoxLayout column;
//
//    private Div appHeaderInner;
//    private FlexBoxLayout viewContainer;
//    private Div appFooterInner;
//
//    private Div appFooterOuter;
//
//    private TabBar tabBar;
//    private boolean navigationTabs = false;
//    private AppBar appBar;
//    private AppBar appBarFooter;
//
//
//    @Autowired
//    private GeneralUserManagementImplementation generalUserManagementImplementation;
//
//
//    public MainLayout(GeneralUserManagementImplementation generalUserManagementImplementation) {
//        this.generalUserManagementImplementation = generalUserManagementImplementation;
////        SpringVaadinSession.getCurrent().getService().addSessionDestroyListener(new SessionDestroy(generalUserManagementImplementation));
//
//
////		getUI().getNavigator().addViewChangeListener(new ViewChangeListener() {
////			public boolean beforeViewChange(ViewChangeEvent event) {
////				return changeView;
////			}
////
////			@Override
////			public void afterViewChange(ViewChangeEvent event) {
////				// TODO Auto-generated method stub
////
////			}});
//
//        //THIS LINE OF CODE SETS THE PROPERTY OF INTERNATIONALIZATION
//        // I.E. Tell framework which class is going to handle different property value pair files
//        setProperty("vaadin.i18n.provider", TranslationProvider.class.getName());
//
//        VaadinSession.getCurrent()
//                .setErrorHandler((ErrorHandler) errorEvent -> {
//                    log.error("Uncaught UI exception",
//                            errorEvent.getThrowable());
//                    Notification.show(
//                            "We are sorry, but an internal error occurred");
//                });
//
//        addClassName(CLASS_NAME);
//        setFlexDirection(FlexDirection.COLUMN);
//        setSizeFull();
//
////		profilePicture = convertToImage(	Base64.getDecoder().decode(	((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getProfilePictureBase64()	)	);
//
//        // Initialise the UI building blocks
//        initStructure();
//
//        // Populate the navigation drawer
////		initNaviItems();	//Can be used.
//        initNaviItemsThroughEnums();    //Dawood bro
//
//        // Configure the headers and footers (optional)
//        initHeadersAndFooters();
//
//
//    }
//
//    /**
//     * Initialise the required components and containers.
//     */
//    private void initStructure() {
//
//
//        naviDrawer = new NaviDrawer();
//
//        viewContainer = new FlexBoxLayout();
//        viewContainer.addClassName(CLASS_NAME + "__view-container");
//        viewContainer.setOverflow(Overflow.HIDDEN);
//
////		viewContainer.setBackgroundColor(((userProfile)VaadinSession.getCurrent().getAttribute("userProfile")).getPrimaryColor());
////		viewContainer.setBackgroundColor(((userProfile)VaadinSession.getCurrent().getAttribute("userProfile")).getPrimaryColor());
////		viewContainer.getStyle().set("background",((userProfile)VaadinSession.getCurrent().getAttribute("userProfile")).getPrimaryColor());
//
//
////		if(((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getSecondaryColor() != null && !((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getSecondaryColor().equals("")) {
////			viewContainer.setBackgroundColor(((userProfile) (VaadinSession.getCurrent().getAttribute("userProfile"))).getSecondaryColor());
////		}
//
//
//        column = new FlexBoxLayout(viewContainer);
//        column.addClassName(CLASS_NAME + "__column");
//        column.setFlexDirection(FlexDirection.COLUMN);
//        column.setFlexGrow(1, viewContainer);
//        column.setOverflow(Overflow.HIDDEN);
//
//        row = new FlexBoxLayout(naviDrawer, column);
//        row.addClassName(CLASS_NAME + "__row");
//        row.setFlexGrow(1, column);
//        row.setOverflow(Overflow.HIDDEN);
//        add(row);
//        setFlexGrow(1, row);
//    }
//
//
////	Dawood bro
//
//    /**
//     * Initialise the navigation items.
//     */
//    private void initNaviItemsThroughEnums() {
//        NaviMenu menu = naviDrawer.getMenu();
//        menu.addNaviItem(VaadinIcon.HOME, getTranslation("main.HomePage"), Home.class);
//
//		makeUserManagementMenuThroughEnum(menu);
//
//		//Not Approved yet
////        EnumCaptions.ViewsEnum SendCustomerPINItemEnum = EnumCaptions.ViewsEnum.SendCustomerPIN;
////        NaviItem SendCustomerPINNaviItem = new NaviItem(SendCustomerPINItemEnum.getIcon(), getTranslation(SendCustomerPINItemEnum.getTitle()), SendCustomerPINItemEnum.getKey());
////        addNaviItemInMenuIfUserHavePrivilege(menu, SendCustomerPINNaviItem, UserSessionUtility.checkUserHasPermission(SendCustomerPINItemEnum.getAccess()));
//
////        Moeez Updated, Dated: August 27th 2021, Subject: VT-RAW-202108261
//
//
//
////        EnumCaptions.ViewsEnum MWCustomerListViewNaviItemEnum = EnumCaptions.ViewsEnum.Customers;
////        NaviItem MWCustomerListViewNaviItem = new NaviItem(MWCustomerListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerListViewNaviItemEnum.getTitle()), MWCustomerListViewNaviItemEnum.getKey());
////        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerListViewNaviItemEnum.getAccess()));
//
//        makeCustomerThroughEnum(menu);
//        makeSecurityQuestionsMenuThroughEnum(menu);
//        makeChannelMenuThroughEnum(menu);
//        makeLogsMenu(menu);
//        makeMerchantsMenuThroughEnum(menu);
//        makeSDCMenuThroughEnum(menu);
//        makeMonitoringThroughEnum(menu);
//
//        EnumCaptions.ViewsEnum SMSConfigListViewNaviItemEnum = EnumCaptions.ViewsEnum.SmsConfigurationListView;
//        NaviItem SMSConfigListViewNaviItem = new NaviItem(SMSConfigListViewNaviItemEnum.getIcon(), getTranslation(SMSConfigListViewNaviItemEnum.getTitle()), SMSConfigListViewNaviItemEnum.getKey());
//        addNaviItemInMenuIfUserHavePrivilege(menu, SMSConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(SMSConfigListViewNaviItemEnum.getAccess()));
//
//        EnumCaptions.ViewsEnum NotificationsConfigListViewNaviItemEnum = EnumCaptions.ViewsEnum.NotificationsConfigListView;
//        NaviItem NotificationsConfigListViewNaviItem = new NaviItem(NotificationsConfigListViewNaviItemEnum.getIcon(), getTranslation(NotificationsConfigListViewNaviItemEnum.getTitle()), NotificationsConfigListViewNaviItemEnum.getKey());
//        addNaviItemInMenuIfUserHavePrivilege(menu, NotificationsConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(NotificationsConfigListViewNaviItemEnum.getAccess()));
//
//        EnumCaptions.ViewsEnum CustomerNotificationsConfigListViewNaviItemEnum = EnumCaptions.ViewsEnum.CustomerNoficationsConfigListView;
//        NaviItem CustomerNotificationsConfigListViewNaviItem = new NaviItem(CustomerNotificationsConfigListViewNaviItemEnum.getIcon(), getTranslation(CustomerNotificationsConfigListViewNaviItemEnum.getTitle()), CustomerNotificationsConfigListViewNaviItemEnum.getKey());
//        addNaviItemInMenuIfUserHavePrivilege(menu, CustomerNotificationsConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(CustomerNotificationsConfigListViewNaviItemEnum.getAccess()));
//
//        EnumCaptions.ViewsEnum AdvertisementConfigListViewNaviItemEnum = EnumCaptions.ViewsEnum.AdvertismentConfigListView;
//        NaviItem AdvertisementConfigListViewNaviItem = new NaviItem(AdvertisementConfigListViewNaviItemEnum.getIcon(), getTranslation(AdvertisementConfigListViewNaviItemEnum.getTitle()), AdvertisementConfigListViewNaviItemEnum.getKey());
//        addNaviItemInMenuIfUserHavePrivilege(menu, AdvertisementConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(AdvertisementConfigListViewNaviItemEnum.getAccess()));
//
//        EnumCaptions.ViewsEnum SwitchResponseCodesListViewNaviItemEnum = EnumCaptions.ViewsEnum.SwitchResponseCodesListView;
//        NaviItem SwitchResponseCodesListViewNaviItem = new NaviItem(SwitchResponseCodesListViewNaviItemEnum.getIcon(), getTranslation(SwitchResponseCodesListViewNaviItemEnum.getTitle()), SwitchResponseCodesListViewNaviItemEnum.getKey());
//        addNaviItemInMenuIfUserHavePrivilege(menu, SwitchResponseCodesListViewNaviItem, UserSessionUtility.checkUserHasPermission(SwitchResponseCodesListViewNaviItemEnum.getAccess()));
//
//        EnumCaptions.ViewsEnum GoogleMapsCustomersViewItemEnum = EnumCaptions.ViewsEnum.GoogleMapsCustomersView;
//        NaviItem GoogleMapsCustomersViewNaviItem = new NaviItem(GoogleMapsCustomersViewItemEnum.getIcon(), getTranslation(GoogleMapsCustomersViewItemEnum.getTitle()), GoogleMapsCustomersViewItemEnum.getKey());
//        addNaviItemInMenuIfUserHavePrivilege(menu, GoogleMapsCustomersViewNaviItem, UserSessionUtility.checkUserHasPermission(GoogleMapsCustomersViewItemEnum.getAccess()));
//
//    }
//
//
//    private void makeCustomerThroughEnum(NaviMenu menu){
//
//
//        //////////////////////////////    Babar Added on 10/10/2022   ///////////////////////////
//
//        EnumCaptions.ViewsEnum MWCustomerListViewNaviItemEnum = EnumCaptions.ViewsEnum.Customers;
//        NaviItem MWCustomerListViewNaviItem = new NaviItem(MWCustomerListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerListViewNaviItemEnum.getTitle()), MWCustomerListViewNaviItemEnum.getKey());
//        MWCustomerListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum MWCustomerSessionListViewNaviItemEnum = EnumCaptions.ViewsEnum.CustomersSession;
//        NaviItem MWCustomerSessionListViewNaviItem = new NaviItem(MWCustomerSessionListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerSessionListViewNaviItemEnum.getTitle()), MWCustomerSessionListViewNaviItemEnum.getKey());
//        MWCustomerSessionListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum MWCustomerActivityLoggingListViewNaviItemEnum = EnumCaptions.ViewsEnum.CustomersActivityLogging;
//        NaviItem MWCustomerActivityLoggingListViewNaviItem = new NaviItem(MWCustomerActivityLoggingListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerActivityLoggingListViewNaviItemEnum.getTitle()), MWCustomerActivityLoggingListViewNaviItemEnum.getKey());
//        MWCustomerActivityLoggingListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum MWCustomerActivityLogoutListViewNaviItemEnum = EnumCaptions.ViewsEnum.CustomersActivityLogout;
//        NaviItem MWCustomerActivityLogoutListViewNaviItem = new NaviItem(MWCustomerActivityLogoutListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerActivityLogoutListViewNaviItemEnum.getTitle()), MWCustomerActivityLogoutListViewNaviItemEnum.getKey());
//        MWCustomerActivityLogoutListViewNaviItem.setVisible(false);
//
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.USER);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem CustomerNaviItem = new NaviItem(icon, getTranslation("main.MWCustomer"), null);
//
//        CustomerNaviItem.addSubItem(MWCustomerListViewNaviItem);
//        CustomerNaviItem.addSubItem(MWCustomerSessionListViewNaviItem);
//        CustomerNaviItem.addSubItem(MWCustomerActivityLoggingListViewNaviItem);
//        CustomerNaviItem.addSubItem(MWCustomerActivityLogoutListViewNaviItem);
//
//        menu.add(CustomerNaviItem);
//
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerSessionListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerSessionListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerActivityLoggingListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerActivityLoggingListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerActivityLogoutListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerActivityLogoutListViewNaviItemEnum.getAccess()));
//        CustomerNaviItem.setVisible(setParentNaviItemVisibility(menu,CustomerNaviItem));
//
//
//        ///////////////////////////// Babar Added on 10/10/2022 //////////////////////////////////
//
//
//    }
//
//
//    private void makeMerchantsMenuThroughEnum(NaviMenu menu){
//        EnumCaptions.ViewsEnum MWMerchantsListViewNaviItemEnum = EnumCaptions.ViewsEnum.Merchants;
//        NaviItem MWCustomerListViewNaviItem = new NaviItem(MWMerchantsListViewNaviItemEnum.getIcon(), getTranslation(MWMerchantsListViewNaviItemEnum.getTitle()), MWMerchantsListViewNaviItemEnum.getKey());
//        MWCustomerListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum MWMerchantsSessionListViewNaviItemEnum = EnumCaptions.ViewsEnum.MerchantsSession;
//        NaviItem MWMerchantsSessionListViewNaviItem = new NaviItem(MWMerchantsSessionListViewNaviItemEnum.getIcon(), getTranslation(MWMerchantsSessionListViewNaviItemEnum.getTitle()), MWMerchantsSessionListViewNaviItemEnum.getKey());
//        MWMerchantsSessionListViewNaviItem.setVisible(false);
//
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//
//        EnumCaptions.ViewsEnum MWMerchantsActivityLogoutListViewNaviItemEnum = EnumCaptions.ViewsEnum.MerchantsActivityLogout;
//        NaviItem MWMerchantLogoutListViewNaviItem = new NaviItem(MWMerchantsActivityLogoutListViewNaviItemEnum.getIcon(), getTranslation(MWMerchantsActivityLogoutListViewNaviItemEnum.getTitle()), MWMerchantsActivityLogoutListViewNaviItemEnum.getKey());
//        MWMerchantLogoutListViewNaviItem.setVisible(false);
//
//
//        ///////////////////////// Babar Added on 19/9/2022 - End  //////////////////////////////
//
//
//
//        //// Making Parent NaviItem /////
//
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.SHOP);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem MerchantsNaviItem = new NaviItem(icon, getTranslation("main.Merchant"), null);
//        MerchantsNaviItem.addSubItem(MWCustomerListViewNaviItem);
//        MerchantsNaviItem.addSubItem(MWMerchantsSessionListViewNaviItem);
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//        MerchantsNaviItem.addSubItem(MWMerchantLogoutListViewNaviItem);
//
//        ///////////////////////// Babar Added on 19/9/2022 - End  //////////////////////////////
//
//
//        /////////  Not using visibility method because NaviMenus internal operations are also done using that method //////
//
//        menu.add(MerchantsNaviItem);
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWMerchantsListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWMerchantsSessionListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWMerchantsSessionListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWMerchantLogoutListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWMerchantsActivityLogoutListViewNaviItemEnum.getAccess()));
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWMerchantLogoutListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWMerchantsActivityLogoutListViewNaviItemEnum.getAccess()));
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//        MerchantsNaviItem.setVisible(setParentNaviItemVisibility(menu, MerchantsNaviItem));
//
//    }
//
//    private void makeSDCMenuThroughEnum(NaviMenu menu){
//        EnumCaptions.ViewsEnum MWSDCListViewNaviItemEnum = EnumCaptions.ViewsEnum.SDC;
//        NaviItem MWSDCListViewNaviItem = new NaviItem(MWSDCListViewNaviItemEnum.getIcon(), getTranslation(MWSDCListViewNaviItemEnum.getTitle()), MWSDCListViewNaviItemEnum.getKey());
//        MWSDCListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum MWSDCSessionListViewNaviItemEnum = EnumCaptions.ViewsEnum.SDCSession;
//        NaviItem MWSDCSessionListViewNaviItem = new NaviItem(MWSDCSessionListViewNaviItemEnum.getIcon(), getTranslation(MWSDCSessionListViewNaviItemEnum.getTitle()), MWSDCSessionListViewNaviItemEnum.getKey());
//        MWSDCSessionListViewNaviItem.setVisible(false);
//
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//
//        EnumCaptions.ViewsEnum MWSDCActivityLogoutListViewNaviItemEnum = EnumCaptions.ViewsEnum.SDCActivityLogout;
//        NaviItem MWSDCActivityLogoutListViewNaviItem = new NaviItem(MWSDCActivityLogoutListViewNaviItemEnum.getIcon(), getTranslation(MWSDCActivityLogoutListViewNaviItemEnum.getTitle()), MWSDCActivityLogoutListViewNaviItemEnum.getKey());
//        MWSDCActivityLogoutListViewNaviItem.setVisible(false);
//
//
//        ///////////////////////// Babar Added on 19/9/2022 - End  //////////////////////////////
//
//
//        ////// Making Parent NaviItem ///////
//
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.MONEY_DEPOSIT);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem SDCNaviItem = new NaviItem(icon, getTranslation("main.SDC"), null);
//        SDCNaviItem.addSubItem(MWSDCListViewNaviItem);
//        SDCNaviItem.addSubItem(MWSDCSessionListViewNaviItem);
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//        SDCNaviItem.addSubItem(MWSDCActivityLogoutListViewNaviItem);
//
//        ///////////////////////// Babar Added on 19/9/2022 - End  //////////////////////////////
//
//
//        ///// Not using visibility method because NaviMenus internal operations are also done using that method /////////
//
//        menu.add(SDCNaviItem);
//
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWSDCListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWSDCListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWSDCSessionListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWSDCSessionListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWSDCActivityLogoutListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWSDCActivityLogoutListViewNaviItemEnum.getAccess()));
//
//        SDCNaviItem.setVisible(setParentNaviItemVisibility(menu, SDCNaviItem));
//    }
//
//
//
//
//    /**
//     * Configure the app's inner and outer headers and footers.
//     */
//    private void initHeadersAndFooters() {
//        // Default inner header setup:
//        // - When using tabbed navigation the view title, user avatar and main menu button will appear in the TabBar.
//        // - When tabbed navigation is turned off they appear in the AppBar.
//
////        appBar = new AppBar("");
//        appBar = new AppBar(this.generalUserManagementImplementation, "");
//        appBarFooter = new AppBar("");
//
//        // Tabbed navigation
//        if (navigationTabs) {
//            tabBar = new TabBar();
//            UIUtils.setTheme(Lumo.DARK, tabBar);
//
//            // Shift-click to add a new tab
//            for (NaviItem item : naviDrawer.getMenu().getNaviItems()) {
//                item.addClickListener(e -> {
//                    if (e.getButton() == 0 && e.isShiftKey()) {
//                        tabBar.setSelectedTab(tabBar.addClosableTab(item.getText(), item.getNavigationTarget()));
//                    }
//                });
//            }
//            appBar.getAvatar().setVisible(false);
//            appBarFooter.getAvatar().setVisible(false);
//            setAppHeaderInner(tabBar, appBar);
////			setAppHeaderOuter(tabBar, appBar);
//
////			UIUtils.setTheme(Lumo.LIGHT, appBarFooter);
////			setAppFooterOuter(appBarFooter);
//
//
//            // Default navigation
//        } else {
////			setAppHeaderOuter(appBar);
//            UIUtils.setTheme(Lumo.DARK, appBar);
//            setAppHeaderInner(appBar);
//
////			UIUtils.setTheme(Lumo.LIGHT, appBarFooter);
////			setAppFooterOuter(appBarFooter);
//
//
//        }
//    }
//
//    private void setAppHeaderOuter(Component... components) {
//        if (appHeaderOuter == null) {
//            appHeaderOuter = new Div();
//            appHeaderOuter.addClassName("app-header-outer");
//            getElement().insertChild(0, appHeaderOuter.getElement());
//        }
//        appHeaderOuter.removeAll();
//        appHeaderOuter.add(components);
//    }
//
//    private void setAppHeaderInner(Component... components) {
//        if (appHeaderInner == null) {
//            appHeaderInner = new Div();
//            appHeaderInner.addClassName("app-header-inner");
//            column.getElement().insertChild(0, appHeaderInner.getElement());
//        }
//        appHeaderInner.removeAll();
//        appHeaderInner.add(components);
//    }
//
//    private void setAppFooterInner(Component... components) {
//        if (appFooterInner == null) {
//            appFooterInner = new Div();
//            appFooterInner.addClassName("app-footer-inner");
//            column.getElement().insertChild(column.getElement().getChildCount(),
//                    appFooterInner.getElement());
//        }
//        appFooterInner.removeAll();
//        appFooterInner.add(components);
//    }
//
//    private void setAppFooterOuter(Component... components) {
//        if (appFooterOuter == null) {
//            appFooterOuter = new Div();
//            appFooterOuter.addClassName("app-footer-outer");
//            getElement().insertChild(getElement().getChildCount(),
//                    appFooterOuter.getElement());
//        }
//        appFooterOuter.removeAll();
//        appFooterOuter.add(components);
//    }
//
//    @Override
//    public void configurePage(InitialPageSettings settings) {
//        settings.addMetaTag("apple-mobile-web-app-capable", "yes");
//        settings.addMetaTag("apple-mobile-web-app-status-bar-style", "black");
//
////        settings.addFavIcon("icon", "images/logos/illico_cash-512x512.png", "256x256");
//        settings.addFavIcon("icon", "images/logos/illico_cash.png", "256x256");
////		settings.addFavIcon("icon", "frontend/images/favicons/favicon.ico", "256x256");
//    }
//
//    @Override
//    public void showRouterLayoutContent(HasElement content) {
//        this.viewContainer.getElement().appendChild(content.getElement());
//    }
//
//    public NaviDrawer getNaviDrawer() {
//        return naviDrawer;
//    }
//
//    public static MainLayout get() {
//        return (MainLayout) UI.getCurrent().getChildren()
//                .filter(component -> component.getClass() == MainLayout.class)
//                .findFirst().get();
//    }
//
//    public AppBar getAppBar() {
//        return appBar;
//    }
//
//    public AppBar getAppBarFooter() {
//        return appBarFooter;
//    }
//
//
//    @Override
//    public void afterNavigation(AfterNavigationEvent event) {
//        if (navigationTabs) {
//            afterNavigationWithTabs(event);
//        } else {
//            afterNavigationWithoutTabs(event);
//        }
//    }
//
//    private void afterNavigationWithTabs(AfterNavigationEvent e) {
//        NaviItem active = getActiveItem(e);
//        if (active == null) {
//            if (tabBar.getTabCount() == 0) {
//                tabBar.addClosableTab("", Home.class);
//            }
//        } else {
//            if (tabBar.getTabCount() > 0) {
//                tabBar.updateSelectedTab(active.getText(),
//                        active.getNavigationTarget());
//            } else {
//                tabBar.addClosableTab(active.getText(),
//                        active.getNavigationTarget());
//            }
//        }
//        appBar.getMenuIcon().setVisible(false);
//    }
//
//    private NaviItem getActiveItem(AfterNavigationEvent e) {
//        for (NaviItem item : naviDrawer.getMenu().getNaviItems()) {
//            if (item.isHighlighted(e)) {
//                return item;
//            }
//        }
//        return null;
//    }
//
//    private void afterNavigationWithoutTabs(AfterNavigationEvent e) {
//        NaviItem active = getActiveItem(e);
//        if (active != null) {
//            getAppBar().setTitle(active.getText());
//        }
//    }
//
//    private Image convertToImage(byte[] imageData) {
//        StreamResource streamResource = new StreamResource("profilePicture", new InputStreamFactory() {
//            @Override
//            public InputStream createInputStream() {
//                return new ByteArrayInputStream(imageData);
//            }
//        });
//        return new Image(streamResource, "Profile Picture");
//    }
//
//
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
////	Dawood bro
//
//    /**
//     * Using Enums for making the Menus
//     * Steps: 	1. Make (A) Navi Item For The View
//     * 2. If this view is a sub item then Add this Navi Item(A) in the parent Navi Item
//     * 3. Add the new Navi Item (A) in the menu with its privilege Access value
//     **/
//
//    private void makeChannelMenuThroughEnum(NaviMenu menu){
//
//
//        EnumCaptions.ViewsEnum ChannelConfigurationListViewEnum = EnumCaptions.ViewsEnum.ChannelConfigurationListView;
//        NaviItem ChannelConfigurationListViewNaviItem = new NaviItem(ChannelConfigurationListViewEnum.getIcon(), getTranslation(ChannelConfigurationListViewEnum.getTitle()), ChannelConfigurationListViewEnum.getKey());
//        ChannelConfigurationListViewNaviItem.setVisible(false);
//
//        ///// Making Parent NaviItem  /////
//
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.STORAGE);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem ChannelNaviItem = new NaviItem(icon, getTranslation("main.ChannelConfiguration"), null);
//        ChannelNaviItem.addSubItem(ChannelConfigurationListViewNaviItem);
//
//        ///// Not using visibility method because NaviMenus internal operations are also done using that method ////
//
//        menu.add(ChannelNaviItem);
//        addNaviItemInMenuIfUserHavePrivilege(menu, ChannelConfigurationListViewNaviItem, UserSessionUtility.checkUserHasPermission(ChannelConfigurationListViewEnum.getAccess()) );
//        ChannelNaviItem.setVisible(setParentNaviItemVisibility(menu, ChannelNaviItem));
//    }
//
//
//    private void makeLogsMenu(NaviMenu menu) {
//        EnumCaptions.ViewsEnum SmsOtpLogsEnum = EnumCaptions.ViewsEnum.SMSOTPLOGSLISTVIEW;
//        NaviItem SmsOtpLogsNaviItem = new NaviItem(SmsOtpLogsEnum.getIcon(), getTranslation(SmsOtpLogsEnum.getTitle()), SmsOtpLogsEnum.getKey());
//        SmsOtpLogsNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum SmsLogsEnum = EnumCaptions.ViewsEnum.SMSLogsListView;
//        NaviItem SmsLogsNaviItem = new NaviItem(SmsLogsEnum.getIcon(), getTranslation(SmsLogsEnum.getTitle()), SmsLogsEnum.getKey());
//        SmsLogsNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum NotificationsLogsEnum = EnumCaptions.ViewsEnum.NotificationsLogsListView;
//        NaviItem NotificationsLogsNaviItem = new NaviItem(NotificationsLogsEnum.getIcon(), getTranslation(NotificationsLogsEnum.getTitle()), NotificationsLogsEnum.getKey());
//        NotificationsLogsNaviItem.setVisible(false);
//
//        //Making Parent NaviItem
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.MONEY_EXCHANGE);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem LogsNaviItem = new NaviItem(icon, getTranslation("main.Logs"), null);
//        LogsNaviItem.addSubItem(SmsOtpLogsNaviItem);
//        LogsNaviItem.addSubItem(SmsLogsNaviItem);
//        LogsNaviItem.addSubItem(NotificationsLogsNaviItem);
//
//        //Not using visibility method because NaviMenus internal operations are also done using that method
//        menu.add(LogsNaviItem);
//        addNaviItemInMenuIfUserHavePrivilege(menu, SmsOtpLogsNaviItem, UserSessionUtility.checkUserHasPermission(SmsOtpLogsEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, SmsLogsNaviItem, UserSessionUtility.checkUserHasPermission(SmsLogsEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, NotificationsLogsNaviItem, UserSessionUtility.checkUserHasPermission(NotificationsLogsEnum.getAccess()));
//        LogsNaviItem.setVisible(setParentNaviItemVisibility(menu, LogsNaviItem));
//    }
//
//	private void makeUserManagementMenuThroughEnum(NaviMenu menu){
//		EnumCaptions.ViewsEnum UserManagementListViewEnum = EnumCaptions.ViewsEnum.UsersListView;
//		NaviItem UsersListViewNaviItem = new NaviItem(UserManagementListViewEnum.getIcon(), getTranslation(UserManagementListViewEnum.getTitle()), UserManagementListViewEnum.getKey());
//		UsersListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum RoleManagementListViewEnum = EnumCaptions.ViewsEnum.RoleManagementListView;
//		NaviItem RoleManagementListViewNaviItem = new NaviItem(RoleManagementListViewEnum.getIcon(), getTranslation(RoleManagementListViewEnum.getTitle()), RoleManagementListViewEnum.getKey());
//		RoleManagementListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum SecurityLoggingListViewEnum = EnumCaptions.ViewsEnum.SecurityLoggingListView;
//		NaviItem SecurityLoggingListViewNaviItem = new NaviItem(SecurityLoggingListViewEnum.getIcon(), getTranslation(SecurityLoggingListViewEnum.getTitle()), SecurityLoggingListViewEnum.getKey());
//		SecurityLoggingListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.USER_HEART);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem UserManagementNaviItem = new NaviItem(icon, getTranslation("main.UserManagement"), null);
//		UserManagementNaviItem.addSubItem(UsersListViewNaviItem);
//		UserManagementNaviItem.addSubItem(RoleManagementListViewNaviItem);
//		UserManagementNaviItem.addSubItem(SecurityLoggingListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(UserManagementNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, UsersListViewNaviItem, UserSessionUtility.checkUserHasPermission(UserManagementListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, RoleManagementListViewNaviItem, UserSessionUtility.checkUserHasPermission(RoleManagementListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, SecurityLoggingListViewNaviItem, UserSessionUtility.checkUserHasPermission(SecurityLoggingListViewEnum.getAccess()) );
//		UserManagementNaviItem.setVisible(setParentNaviItemVisibility(menu, UserManagementNaviItem));
//	}
//
//    private void makeSecurityQuestionsMenuThroughEnum(NaviMenu menu){
//        EnumCaptions.ViewsEnum SecurityQuestionsView = EnumCaptions.ViewsEnum.SecurityQuestionsView;
//        NaviItem SecurityQuestionsViewNaviItem = new NaviItem(SecurityQuestionsView.getIcon(), getTranslation(SecurityQuestionsView.getTitle()), SecurityQuestionsView.getKey());
//        SecurityQuestionsViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum CustomerSecurityQuestionsView = EnumCaptions.ViewsEnum.CustomerSecurityQuestionsView;
//        NaviItem CustomerSecurityQuestionsViewNaviItem = new NaviItem(CustomerSecurityQuestionsView.getIcon(), getTranslation(CustomerSecurityQuestionsView.getTitle()), CustomerSecurityQuestionsView.getKey());
//        CustomerSecurityQuestionsViewNaviItem.setVisible(false);
//
//        //Making Parent NaviItem
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.QUESTION);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem SecurityQuestionsNaviItem = new NaviItem(icon, getTranslation("main.SecurityQuestionsMenu"), null);
//        SecurityQuestionsNaviItem.addSubItem(SecurityQuestionsViewNaviItem);
//        SecurityQuestionsNaviItem.addSubItem(CustomerSecurityQuestionsViewNaviItem);
//
//        //Not using visibility method because NaviMenus internal operations are also done using that method
//        menu.add(SecurityQuestionsNaviItem);
//        addNaviItemInMenuIfUserHavePrivilege(menu, SecurityQuestionsViewNaviItem, UserSessionUtility.checkUserHasPermission(SecurityQuestionsView.getAccess()) );
//        addNaviItemInMenuIfUserHavePrivilege(menu, CustomerSecurityQuestionsViewNaviItem, UserSessionUtility.checkUserHasPermission(CustomerSecurityQuestionsView.getAccess()) );
//        SecurityQuestionsNaviItem.setVisible(setParentNaviItemVisibility(menu, SecurityQuestionsNaviItem));
//    }
//
//    private void makeMonitoringThroughEnum(NaviMenu menu){
//        EnumCaptions.ViewsEnum TransactionLogListViewEnum = EnumCaptions.ViewsEnum.TransactionLogListView;
//        NaviItem TransactionLogListViewNaviItem = new NaviItem(TransactionLogListViewEnum.getIcon(), getTranslation(TransactionLogListViewEnum.getTitle()), TransactionLogListViewEnum.getKey());
//        TransactionLogListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum ActiveTransactionLogListViewEnum = EnumCaptions.ViewsEnum.ActiveTransactionLogListView;
//        NaviItem ActiveTransactionLogListViewEnumNaviItem = new NaviItem(ActiveTransactionLogListViewEnum.getIcon(), getTranslation(ActiveTransactionLogListViewEnum.getTitle()), ActiveTransactionLogListViewEnum.getKey());
//        ActiveTransactionLogListViewEnumNaviItem.setVisible(false);
//
//        //Making Parent NaviItem
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CLIPBOARD_TEXT);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Monitoring"), null);
//        CMSNaviItem.addSubItem(TransactionLogListViewNaviItem);
//        CMSNaviItem.addSubItem(ActiveTransactionLogListViewEnumNaviItem);
//
//        //Not using visibility method because NaviMenus internal operations are also done using that method
//        menu.add(CMSNaviItem);
//        addNaviItemInMenuIfUserHavePrivilege(menu, TransactionLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(TransactionLogListViewEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, ActiveTransactionLogListViewEnumNaviItem, UserSessionUtility.checkUserHasPermission(ActiveTransactionLogListViewEnum.getAccess()) );
//        CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//    }
//
//
////	private void makeKYCMenuThroughEnum(NaviMenu menu){
////		EnumCaptions.ViewsEnum LiveKycMonitoringListViewEnum = EnumCaptions.ViewsEnum.LiveKycMonitoringListView;
////		NaviItem LiveKycMonitoringListViewNaviItem = new NaviItem(LiveKycMonitoringListViewEnum.getIcon(), getTranslation(LiveKycMonitoringListViewEnum.getTitle()), LiveKycMonitoringListViewEnum.getKey());
////		LiveKycMonitoringListViewNaviItem.setVisible(false);
////
////		EnumCaptions.ViewsEnum KycMonitoringListViewEnum = EnumCaptions.ViewsEnum.KycMonitoringListView;
////		NaviItem KycMonitoringListViewNaviItem = new NaviItem(KycMonitoringListViewEnum.getIcon(), getTranslation(KycMonitoringListViewEnum.getTitle()), KycMonitoringListViewEnum.getKey());
////		KycMonitoringListViewNaviItem.setVisible(false);
////
////		EnumCaptions.ViewsEnum KycNotificationConfigurationListViewEnum = EnumCaptions.ViewsEnum.KycNotificationConfigurationListView;
////		NaviItem KycNotificationConfigurationListViewNaviItem = new NaviItem(KycNotificationConfigurationListViewEnum.getIcon(), getTranslation(KycNotificationConfigurationListViewEnum.getTitle()), KycNotificationConfigurationListViewEnum.getKey());
////		KycNotificationConfigurationListViewNaviItem.setVisible(false);
////
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.USER_CHECK);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem KYCNaviItem = new NaviItem(icon, getTranslation("main.KYC"), null);
////		KYCNaviItem.addSubItem(LiveKycMonitoringListViewNaviItem);
////		KYCNaviItem.addSubItem(KycMonitoringListViewNaviItem);
////		KYCNaviItem.addSubItem(KycNotificationConfigurationListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(KYCNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, LiveKycMonitoringListViewNaviItem, UserSessionUtility.checkUserHasPermission(LiveKycMonitoringListViewEnum.getAccess()) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, KycMonitoringListViewNaviItem, UserSessionUtility.checkUserHasPermission(KycMonitoringListViewEnum.getAccess()) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, KycNotificationConfigurationListViewNaviItem, UserSessionUtility.checkUserHasPermission(KycNotificationConfigurationListViewEnum.getAccess()) );
////		KYCNaviItem.setVisible(setParentNaviItemVisibility(menu, KYCNaviItem));
////	}
//
////	private void makeMonitoringThroughEnum(NaviMenu menu){
////		EnumCaptions.ViewsEnum TransactionLogListViewEnum = EnumCaptions.ViewsEnum.TransactionLogListView;
////		NaviItem TransactionLogListViewNaviItem = new NaviItem(TransactionLogListViewEnum.getIcon(), getTranslation(TransactionLogListViewEnum.getTitle()), TransactionLogListViewEnum.getKey());
////		TransactionLogListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CLIPBOARD_TEXT);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Monitoring"), null);
////		CMSNaviItem.addSubItem(TransactionLogListViewNaviItem);
//////		CMSNaviItem.addSubItem(WalletGeneralLedgerListViewNaviItem);
////
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(TransactionLogListViewEnum.getAccess()) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
//
////	private void makeCustomerWalletMenuThroughEnum(NaviMenu menu){
////		EnumCaptions.ViewsEnum CMSWalletBalanceLogListViewEnum = EnumCaptions.ViewsEnum.CMSWalletBalanceLogListView;
////		NaviItem CMSWalletBalanceLogListViewNaviItem = new NaviItem(CMSWalletBalanceLogListViewEnum.getIcon(), getTranslation(CMSWalletBalanceLogListViewEnum.getTitle()), CMSWalletBalanceLogListViewEnum.getKey());
////		CMSWalletBalanceLogListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.WALLET);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem WalletNaviItem = new NaviItem(icon, getTranslation("main.CustomerWallet"), null);
////		WalletNaviItem.addSubItem(CMSWalletBalanceLogListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(WalletNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSWalletBalanceLogListViewEnum.getAccess()) );
////		WalletNaviItem.setVisible(setParentNaviItemVisibility(menu, WalletNaviItem));
////	}
////
////	private void makeBusinessWalletsMenuThroughEnum(NaviMenu menu){
////		EnumCaptions.ViewsEnum CMSBusinessEntityListViewEnum = EnumCaptions.ViewsEnum.CMSBusinessEntityListView;
////		NaviItem CMSBusinessEntityListViewNaviItem = new NaviItem(CMSBusinessEntityListViewEnum.getIcon(), getTranslation(CMSBusinessEntityListViewEnum.getTitle()), CMSBusinessEntityListViewEnum.getKey());
////		CMSBusinessEntityListViewNaviItem.setVisible(false);
////
////		EnumCaptions.ViewsEnum CMSBusinessWalletListViewEnum = EnumCaptions.ViewsEnum.CMSBusinessWalletListView;
////		NaviItem CMSBusinessWalletListViewNaviItem = new NaviItem(CMSBusinessWalletListViewEnum.getIcon(), getTranslation(CMSBusinessWalletListViewEnum.getTitle()), CMSBusinessWalletListViewEnum.getKey());
////		CMSBusinessWalletListViewNaviItem.setVisible(false);
////
////		EnumCaptions.ViewsEnum CMSBusinessWalletBalanceLogListViewEnum = EnumCaptions.ViewsEnum.CMSBusinessWalletBalanceLogListView;
////		NaviItem CMSBusinessWalletBalanceLogListViewNaviItem = new NaviItem(CMSBusinessWalletBalanceLogListViewEnum.getIcon(), getTranslation(CMSBusinessWalletBalanceLogListViewEnum.getTitle()), CMSBusinessWalletBalanceLogListViewEnum.getKey());
////		CMSBusinessWalletBalanceLogListViewNaviItem.setVisible(false);
////
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CREDIT_CARD);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.BusinessWallets"), null);
////		CMSNaviItem.addSubItem(CMSBusinessEntityListViewNaviItem);
////		CMSNaviItem.addSubItem(CMSBusinessWalletListViewNaviItem);
////		CMSNaviItem.addSubItem(CMSBusinessWalletBalanceLogListViewNaviItem);
////
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessEntityListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSBusinessEntityListViewEnum.getAccess()) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessWalletListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSBusinessWalletListViewEnum.getAccess()) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSBusinessWalletBalanceLogListViewEnum.getAccess()) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
////
////	private void makeElectronicMoneyInstitutionMenuThroughEnum(NaviMenu menu){
////		EnumCaptions.ViewsEnum CMSEMIWalletListViewEnum = EnumCaptions.ViewsEnum.CMSEMIWalletListView;
////		NaviItem CMSEMIWalletListViewNaviItem = new NaviItem(CMSEMIWalletListViewEnum.getIcon(), getTranslation(CMSEMIWalletListViewEnum.getTitle()), CMSEMIWalletListViewEnum.getKey());
////		CMSEMIWalletListViewNaviItem.setVisible(false);
////
////		EnumCaptions.ViewsEnum CMSEMIWalletBalanceLogListViewEnum = EnumCaptions.ViewsEnum.CMSEMIWalletBalanceLogListView;
////		NaviItem CMSEMIWalletBalanceLogListViewNaviItem = new NaviItem(CMSEMIWalletBalanceLogListViewEnum.getIcon(), getTranslation(CMSEMIWalletBalanceLogListViewEnum.getTitle()), CMSEMIWalletBalanceLogListViewEnum.getKey());
////		CMSEMIWalletBalanceLogListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.ElectronicMoneyInstitution"), null);
////		CMSNaviItem.addSubItem(CMSEMIWalletListViewNaviItem);
////		CMSNaviItem.addSubItem(CMSEMIWalletBalanceLogListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIWalletListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSEMIWalletListViewEnum.getAccess()) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSEMIWalletBalanceLogListViewEnum.getAccess()) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
////
////	private void makeEMISettlementMenuThroughEnum(NaviMenu menu){
////		EnumCaptions.ViewsEnum EMIAccountCollectionListViewEnum = EnumCaptions.ViewsEnum.EMIAccountCollectionListView;
////		NaviItem EMIAccountCollectionListViewNaviItem = new NaviItem(EMIAccountCollectionListViewEnum.getIcon(), getTranslation(EMIAccountCollectionListViewEnum.getTitle()), EMIAccountCollectionListViewEnum.getKey());
////		EMIAccountCollectionListViewNaviItem.setVisible(false);
////
////		EnumCaptions.ViewsEnum EMIAccountCollectionBalanceLogListViewEnum = EnumCaptions.ViewsEnum.EMIAccountCollectionBalanceLogListView;
////		NaviItem EMIAccountCollectionBalanceLogListViewNaviItem = new NaviItem(EMIAccountCollectionBalanceLogListViewEnum.getIcon(), getTranslation(EMIAccountCollectionBalanceLogListViewEnum.getTitle()), EMIAccountCollectionBalanceLogListViewEnum.getKey());
////		EMIAccountCollectionBalanceLogListViewNaviItem.setVisible(false);
////
////		EnumCaptions.ViewsEnum WalletGeneralLedgerListViewEnum = EnumCaptions.ViewsEnum.WalletGeneralLedgerListView;
////		NaviItem WalletGeneralLedgerListViewNaviItem = new NaviItem(WalletGeneralLedgerListViewEnum.getIcon(), getTranslation(WalletGeneralLedgerListViewEnum.getTitle()), WalletGeneralLedgerListViewEnum.getKey());
////		WalletGeneralLedgerListViewNaviItem.setVisible(false);
////
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem ParentNaviItem = new NaviItem(icon, getTranslation("main.EMISettlement"), null);
////		ParentNaviItem.addSubItem(EMIAccountCollectionListViewNaviItem);
////		ParentNaviItem.addSubItem(EMIAccountCollectionBalanceLogListViewNaviItem);
////		ParentNaviItem.addSubItem(WalletGeneralLedgerListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(ParentNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, EMIAccountCollectionListViewNaviItem, UserSessionUtility.checkUserHasPermission(EMIAccountCollectionListViewEnum.getAccess()) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, EMIAccountCollectionBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(EMIAccountCollectionBalanceLogListViewEnum.getAccess()) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, WalletGeneralLedgerListViewNaviItem, UserSessionUtility.checkUserHasPermission(WalletGeneralLedgerListViewEnum.getAccess()) );
////		ParentNaviItem.setVisible(setParentNaviItemVisibility(menu, ParentNaviItem));
////	}
////
////	private void makeProductMenuThroughEnum(NaviMenu menu){
////		EnumCaptions.ViewsEnum CMSWalletProductListViewEnum = EnumCaptions.ViewsEnum.CMSWalletProductListView;
////		NaviItem CMSWalletProductListViewNaviItem = new NaviItem(CMSWalletProductListViewEnum.getIcon(), getTranslation(CMSWalletProductListViewEnum.getTitle()), CMSWalletProductListViewEnum.getKey());
////		CMSWalletProductListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COGS);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Product"), null);
////		CMSNaviItem.addSubItem(CMSWalletProductListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSWalletProductListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSWalletProductListViewEnum.getAccess()) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
////
////	private void makeChargebackThroughEnum(NaviMenu menu){
////		EnumCaptions.ViewsEnum TransactionChargeBackMakerListViewEnum = EnumCaptions.ViewsEnum.TransactionChargeBackMakerListView;
////		NaviItem TransactionChargeBackMakerListViewNaviItem = new NaviItem(TransactionChargeBackMakerListViewEnum.getIcon(), getTranslation(TransactionChargeBackMakerListViewEnum.getTitle()), TransactionChargeBackMakerListViewEnum.getKey());
////		TransactionChargeBackMakerListViewNaviItem.setVisible(false);
////
////		EnumCaptions.ViewsEnum TransactionChargeBackCheckerListViewEnum = EnumCaptions.ViewsEnum.TransactionChargeBackCheckerListView;
////		NaviItem TransactionChargeBackCheckerListViewNaviItem = new NaviItem(TransactionChargeBackCheckerListViewEnum.getIcon(), getTranslation(TransactionChargeBackCheckerListViewEnum.getTitle()), TransactionChargeBackCheckerListViewEnum.getKey());
////		TransactionChargeBackCheckerListViewNaviItem.setVisible(false);
////
////		EnumCaptions.ViewsEnum TransactionChargeBackHistoryListViewEnum = EnumCaptions.ViewsEnum.TransactionChargeBackHistoryListView;
////		NaviItem TransactionChargeBackHistoryListViewNaviItem = new NaviItem(TransactionChargeBackHistoryListViewEnum.getIcon(), getTranslation(TransactionChargeBackHistoryListViewEnum.getTitle()), TransactionChargeBackHistoryListViewEnum.getKey());
////		TransactionChargeBackHistoryListViewNaviItem.setVisible(false);
////
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COIN_PILES);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Chargeback"), null);
////		CMSNaviItem.addSubItem(TransactionChargeBackMakerListViewNaviItem);
////		CMSNaviItem.addSubItem(TransactionChargeBackCheckerListViewNaviItem);
////		CMSNaviItem.addSubItem(TransactionChargeBackHistoryListViewNaviItem);
////
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackMakerListViewNaviItem, UserSessionUtility.checkUserHasPermission(TransactionChargeBackMakerListViewEnum.getAccess()) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackCheckerListViewNaviItem, UserSessionUtility.checkUserHasPermission(TransactionChargeBackCheckerListViewEnum.getAccess()) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackHistoryListViewNaviItem, UserSessionUtility.checkUserHasPermission(TransactionChargeBackHistoryListViewEnum.getAccess()) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
////
////	private void makeCRMThroughEnum(NaviMenu menu){
////		EnumCaptions.ViewsEnum CMSCustomerListViewEnum = EnumCaptions.ViewsEnum.CMSCustomerListView;
////		NaviItem CMSCustomerListViewNaviItem = new NaviItem(CMSCustomerListViewEnum.getIcon(), getTranslation(CMSCustomerListViewEnum.getTitle()), CMSCustomerListViewEnum.getKey());
////		CMSCustomerListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.GROUP);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.CRM"), null);
////		CMSNaviItem.addSubItem(CMSCustomerListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSCustomerListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSCustomerListViewEnum.getAccess()) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
//
//
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//    /**
//     * Initialise the navigation items.
//     */
//    private void initNaviItems() {
//        NaviMenu menu = naviDrawer.getMenu();
//        menu.addNaviItem(VaadinIcon.HOME, getTranslation("main.HomePage"), Home.class);
//
////		NaviItem repSchedulerDefinitionViewNaviItem = new NaviItem(VaadinIcon.USER, "Report Scheduler", repSchedulerDefinitionView.class);
////		repSchedulerDefinitionViewNaviItem.setVisible(UserSessionUtility.checkUserHasPermission(Access.REP_SCHEDULER_DEFINITION_LIST));
////		menu.add(repSchedulerDefinitionViewNaviItem);
//
////		makeKYCMenu(menu);
////		makeMonitoring(menu);
////		makeCustomerWalletMenu(menu);
////		makeBusinessWalletsMenu(menu);
////		makeElectronicMoneyInstitutionMenu(menu);
////		makeEMISettlementMenu(menu);
////		makeProductMenu(menu);
////		makeChargeback(menu);
////		makeCRM(menu);
//
////		NaviItem TaxListViewNaviItem = new NaviItem(VaadinIcon.TAXI, getTranslation("main.Tax"), TaxListView.class);
////		addNaviItemInMenuIfUserHavePrivilege(menu, TaxListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TAX_LIST));
////
////		NaviItem TransactionChargesListViewNaviItem = new NaviItem(VaadinIcon.BOOK_DOLLAR, getTranslation("main.TransactionCharges"), TransactionChargesListView.class);
////		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargesListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_CHARGES_LIST));
//    }
//
//
//	/*
//		Steps: 	1. Make (A) Navi Item For The View
//				2. If this view is a sub item then Add this Navi Item(A) in the parent Navi Item
//				3. Add the new Navi Item (A) in the menu with its privilege Access value
//	*/
//
////	private void makeKYCMenu(NaviMenu menu){
////		NaviItem LiveKycMonitoringListViewNaviItem = new NaviItem(VaadinIcon.STAR, getTranslation("main.LiveKYCMonitoring"), LiveKycMonitoringListView.class);
////		LiveKycMonitoringListViewNaviItem.setVisible(false);
////
////		NaviItem KycMonitoringListViewNaviItem = new NaviItem(VaadinIcon.STAR_O, getTranslation("main.KYCMonitoring"), KycMonitoringListView.class);
////		KycMonitoringListViewNaviItem.setVisible(false);
////
////		NaviItem KycNotificationConfigurationListViewNaviItem = new NaviItem(VaadinIcon.FILE, getTranslation("main.CMSCustomerNotificationConfiguration"), KycNotificationConfigurationListView.class);
////		KycNotificationConfigurationListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.USER_CHECK);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem KYCNaviItem = new NaviItem(icon, getTranslation("main.KYC"), null);
////		KYCNaviItem.addSubItem(LiveKycMonitoringListViewNaviItem);
////		KYCNaviItem.addSubItem(KycMonitoringListViewNaviItem);
////		KYCNaviItem.addSubItem(KycNotificationConfigurationListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(KYCNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, LiveKycMonitoringListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_LIVE_KYC_MONITORING_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, KycMonitoringListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_KYC_MONITORING_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, KycNotificationConfigurationListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_KYC_NOTIFICATION_CONF_LIST) );
////		KYCNaviItem.setVisible(setParentNaviItemVisibility(menu, KYCNaviItem));
////
//////		Works
//////		addNaviItemInMenuIfUserHavePrivilege(menu, KYCNaviItem,
//////				UserSessionUtility.checkUserHasPermission(Access.VDN_LIVE_KYC_MONITORING_LIST)
//////				|| UserSessionUtility.checkUserHasPermission(Access.VDN_KYC_MONITORING_LIST)
//////				|| UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_KYC_NOTIFICATION_CONF_LIST)
//////		);
////
////	}
//
////	private void makeCustomerWalletMenu(NaviMenu menu){
////
////
//////		NaviItem WalletEODBalanceListViewNaviItem = new NaviItem(VaadinIcon.SCALE_UNBALANCE, getTranslation("main.WalletEODBalance"), WalletEODBalanceListView.class);
//////		WalletEODBalanceListViewNaviItem.setVisible(false);
////
////		NaviItem CMSWalletBalanceLogListViewNaviItem = new NaviItem(VaadinIcon.NOTEBOOK, getTranslation("main.CMSWalletBalanceLog"), CMSWalletBalanceLogListView.class);
////		CMSWalletBalanceLogListViewNaviItem.setVisible(false);
////
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.WALLET);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem WalletNaviItem = new NaviItem(icon, getTranslation("main.CustomerWallet"), null);
//////		WalletNaviItem.addSubItem(WalletEODBalanceListViewNaviItem);
////		WalletNaviItem.addSubItem(CMSWalletBalanceLogListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(WalletNaviItem);
//////		addNaviItemInMenuIfUserHavePrivilege(menu, WalletEODBalanceListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_WALLET_EOD_BALANCE_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_WALLET_BALANCE_LOG_LIST) );
////		WalletNaviItem.setVisible(setParentNaviItemVisibility(menu, WalletNaviItem));
////	}
////
////	private void makeProductMenu(NaviMenu menu){
////		NaviItem CMProductListViewNaviItem = new NaviItem(VaadinIcon.BOOKMARK, getTranslation("main.ProductManager"), CMSWalletProductListView.class);
////		CMProductListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COGS);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Product"), null);
////		CMSNaviItem.addSubItem(CMProductListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMProductListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_WALLET_PRODUCT_LIST) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
////
////	private void makeBusinessWalletsMenu(NaviMenu menu){
////		NaviItem CMSBusinessEntityListViewNaviItem = new NaviItem(VaadinIcon.SUITCASE, getTranslation("main.CMSBusinessEntity"), CMSBusinessEntityListView.class);
////		CMSBusinessEntityListViewNaviItem.setVisible(false);
////
////		NaviItem CMSBusinessWalletListViewNaviItem = new NaviItem(VaadinIcon.WALLET, getTranslation("main.CMSBusinessWallet"), CMSBusinessWalletListView.class);
////		CMSBusinessWalletListViewNaviItem.setVisible(false);
////
////		NaviItem CMSBusinessWalletBalanceLogListViewNaviItem = new NaviItem(VaadinIcon.NOTEBOOK, getTranslation("main.CMSBusinessWalletBalanceLog"), CMSBusinessWalletBalanceLogListView.class);
////		CMSBusinessWalletBalanceLogListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CREDIT_CARD);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.BusinessWallets"), null);
////		CMSNaviItem.addSubItem(CMSBusinessEntityListViewNaviItem);
////		CMSNaviItem.addSubItem(CMSBusinessWalletListViewNaviItem);
////		CMSNaviItem.addSubItem(CMSBusinessWalletBalanceLogListViewNaviItem);
////
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessEntityListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_BUSINESS_ENTITY_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessWalletListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_BUSINESS_WALLET_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_BUSINESS_WALLET_BALANCE_LOG_LIST) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
////
////	private void makeElectronicMoneyInstitutionMenu(NaviMenu menu){
////		NaviItem CMSEMIWalletListViewNaviItem = new NaviItem(VaadinIcon.WALLET, getTranslation("main.CMSEMIWallet"), CMSEMIWalletListView.class);
////		CMSEMIWalletListViewNaviItem.setVisible(false);
////
////		NaviItem CMSEMIWalletBalanceLogListViewNaviItem = new NaviItem(VaadinIcon.NOTEBOOK, getTranslation("main.CMSEMIWalletBalanceLog"), CMSEMIWalletBalanceLogListView.class);
////		CMSEMIWalletBalanceLogListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.ElectronicMoneyInstitution"), null);
////		CMSNaviItem.addSubItem(CMSEMIWalletListViewNaviItem);
////		CMSNaviItem.addSubItem(CMSEMIWalletBalanceLogListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIWalletListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_EMI_WALLET_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_EMI_WALLET_BALANCE_LOG_LIST) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
////
////	private void makeEMISettlementMenu(NaviMenu menu){
////
////		NaviItem CMSEMIAccountCollectionListViewNaviItem = new NaviItem(VaadinIcon.USER_CARD, getTranslation("main.EMIAccountCollection"), EMIAccountCollectionListView.class);
////		CMSEMIAccountCollectionListViewNaviItem.setVisible(false);
////
////		NaviItem CMSEMIAccountCollectionBalanceLogListViewNaviItem = new NaviItem(VaadinIcon.USER_CARD, getTranslation("main.EMIAccountCollectionBalanceLog"), EMIAccountCollectionBalanceLogListView.class);
////		CMSEMIAccountCollectionBalanceLogListViewNaviItem.setVisible(false);
////
////		NaviItem WalletGeneralLedgerListViewNaviItem = new NaviItem(VaadinIcon.MONEY_EXCHANGE, getTranslation("main.WalletGeneralLedger"), WalletGeneralLedgerListView.class);
////		WalletGeneralLedgerListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem ParentNaviItem = new NaviItem(icon, getTranslation("main.EMISettlement"), null);
////		ParentNaviItem.addSubItem(CMSEMIAccountCollectionListViewNaviItem);
////		ParentNaviItem.addSubItem(CMSEMIAccountCollectionBalanceLogListViewNaviItem);
////		ParentNaviItem.addSubItem(WalletGeneralLedgerListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(ParentNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIAccountCollectionListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_EMI_ACCOUNT_COLLECTION_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIAccountCollectionBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_EMI_ACCOUNT_COLLECTION_BALANCE_LOG_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, WalletGeneralLedgerListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_WALLET_GENERAL_LEDGER_LIST) );
////		ParentNaviItem.setVisible(setParentNaviItemVisibility(menu, ParentNaviItem));
////	}
////
////	private void makeChargeback(NaviMenu menu){
////		NaviItem TransactionChargeBackListViewNaviItem = new NaviItem(VaadinIcon.BOOK_DOLLAR, getTranslation("main.TransactionChargebackMaker"), TransactionChargeBackMakerListView.class);
////		TransactionChargeBackListViewNaviItem.setVisible(false);
////
////		NaviItem TransactionChargeBackCheckerListViewNaviItem = new NaviItem(VaadinIcon.USER_CHECK, getTranslation("main.TransactionChargebackChecker"), TransactionChargeBackCheckerListView.class);
////		TransactionChargeBackCheckerListViewNaviItem.setVisible(false);
////
////		NaviItem TransactionChargeBackHistoryListViewNaviItem = new NaviItem(VaadinIcon.NOTEBOOK, getTranslation("main.TransactionChargeBackHistory"), TransactionChargeBackHistoryListView.class);
////		TransactionChargeBackHistoryListViewNaviItem.setVisible(false);
////
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COIN_PILES);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Chargeback"), null);
////		CMSNaviItem.addSubItem(TransactionChargeBackListViewNaviItem);
////		CMSNaviItem.addSubItem(TransactionChargeBackCheckerListViewNaviItem);
////		CMSNaviItem.addSubItem(TransactionChargeBackHistoryListViewNaviItem);
////
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_CHARGEBACK_MAKER_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackCheckerListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_CHARGEBACK_CHECKER_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackHistoryListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_CHARGEBACK_HISTORY_LIST) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
////
////	private void makeCRM(NaviMenu menu){
////		NaviItem CMSCustomerListViewNaviItem = new NaviItem(VaadinIcon.USER_CARD, getTranslation("main.CRM"), CMSCustomerListView.class);
////		CMSCustomerListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.GROUP);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.CRM"), null);
////		CMSNaviItem.addSubItem(CMSCustomerListViewNaviItem);
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, CMSCustomerListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_CUSTOMER_LIST) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
////
////	private void makeMonitoring(NaviMenu menu){
////		NaviItem TransactionLogListViewNaviItem = new NaviItem(VaadinIcon.BOOK, getTranslation("main.TransactionLog"), TransactionLogListView.class);
////		TransactionLogListViewNaviItem.setVisible(false);
////
//////		NaviItem WalletGeneralLedgerListViewNaviItem = new NaviItem(VaadinIcon.MONEY_EXCHANGE, getTranslation("main.WalletGeneralLedger"), WalletGeneralLedgerListView.class);
//////		WalletGeneralLedgerListViewNaviItem.setVisible(false);
////
////		//Making Parent NaviItem
////		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CLIPBOARD_TEXT);
////		icon.setColor("var(--default-secondary-color)");
////		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Monitoring"), null);
////		CMSNaviItem.addSubItem(TransactionLogListViewNaviItem);
//////		CMSNaviItem.addSubItem(WalletGeneralLedgerListViewNaviItem);
////
////
////		//Not using visibility method because NaviMenus internal operations are also done using that method
////		menu.add(CMSNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_LOG_LIST) );
//////		addNaviItemInMenuIfUserHavePrivilege(menu, WalletGeneralLedgerListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_WALLET_GENERAL_LEDGER_LIST) );
////		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
////	}
//
//
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//
//    private void addNaviItemInMenuIfUserHavePrivilege(NaviMenu menu, NaviItem naviItem, Boolean hasPermission) {
//        if (hasPermission) {
//            menu.add(naviItem);
//        }
//    }
//
//    private Boolean setParentNaviItemVisibility(NaviMenu naviMenu, NaviItem parentNaviItem) {
//        for (NaviItem childNaviItem : parentNaviItem.getSubItems()) {
//            if (naviMenu.getNaviItems().contains(childNaviItem)) {
//                return true;
//            }
//        }
//        return false;
//    }
//}








package com.gmail.moeez.spring.ui.views;

import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
//import com.gmail.moeez.spring.Configuration.SessionManagement.SessionDestroy;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.Configuration.TranslationProvider;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
import com.gmail.moeez.spring.ui.components.navigation.bar.TabBar;
import com.gmail.moeez.spring.ui.components.navigation.drawer.NaviDrawer;
import com.gmail.moeez.spring.ui.components.navigation.drawer.NaviItem;
import com.gmail.moeez.spring.ui.components.navigation.drawer.NaviMenu;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.page.Viewport;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.router.RouterLayout;
import com.vaadin.flow.server.*;
import com.vaadin.flow.theme.lumo.Lumo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static java.lang.System.setProperty;


//@Route
//@CssImport(value = "./styles/components/charts.css", themeFor = "vaadin-chart", include = "vaadin-chart-default-theme")

//@PreserveOnRefresh
@CssImport(value = "./styles/components/floating-action-button.css", themeFor = "vaadin-button")
@CssImport(value = "./styles/components/grid.css", themeFor = "vaadin-grid")
@CssImport("./styles/lumo/border-radius.css")
@CssImport("./styles/lumo/icon-size.css")
@CssImport("./styles/lumo/margin.css")
@CssImport("./styles/lumo/padding.css")
@CssImport("./styles/lumo/shadow.css")
@CssImport("./styles/lumo/spacing.css")
@CssImport("./styles/lumo/typography.css")
@CssImport("./styles/misc/box-shadow-borders.css")
@CssImport(value = "./styles/styles.css", include = "lumo-badge")
@JsModule("@vaadin/vaadin-lumo-styles/badge")
//@PWA(name = "spring", shortName = "spring", iconPath = "images/logos/illico_cash.png", backgroundColor = "#233348", themeColor = "#233348"
//@PWA(name = "Vaulsys ApiGateway", shortName = "VS ApiGateway", iconPath = "Icons/illico_cash.png", backgroundColor = "#FFB713", themeColor = "#FFB713"
@PWA(name = "Vaulsys ApiGateway", shortName = "VS ApiGateway", iconPath = "images/logos/vs_logo.png", backgroundColor = "#FFB713", themeColor = "#FFB713"
//,startPath = "home"
)
@Viewport("width=device-width, minimum-scale=1.0, initial-scale=1.0, user-scalable=yes")
//@Push(value = PushMode.AUTOMATIC, transport = Transport.LONG_POLLING)
//@Push(PushMode.AUTOMATIC)

//@HtmlImport("./styles/my-lumo-theme.html")
public class MainLayout extends FlexBoxLayout
        implements RouterLayout, PageConfigurator, AfterNavigationObserver {

    private static final Logger log = LoggerFactory.getLogger(MainLayout.class);
    private static final String CLASS_NAME = "root";
//	public static Image profilePicture ;

    private Div appHeaderOuter;

    private FlexBoxLayout row;
    private NaviDrawer naviDrawer;
    private FlexBoxLayout column;

    private Div appHeaderInner;
    private FlexBoxLayout viewContainer;
    private Div appFooterInner;

    private Div appFooterOuter;

    private TabBar tabBar;
    private boolean navigationTabs = false;
    private AppBar appBar;
    private AppBar appBarFooter;


    @Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;


    public MainLayout(GeneralUserManagementImplementation generalUserManagementImplementation) {
        this.generalUserManagementImplementation = generalUserManagementImplementation;
//        SpringVaadinSession.getCurrent().getService().addSessionDestroyListener(new SessionDestroy(generalUserManagementImplementation));


//		getUI().getNavigator().addViewChangeListener(new ViewChangeListener() {
//			public boolean beforeViewChange(ViewChangeEvent event) {
//				return changeView;
//			}
//
//			@Override
//			public void afterViewChange(ViewChangeEvent event) {
//				// TODO Auto-generated method stub
//
//			}});

        //THIS LINE OF CODE SETS THE PROPERTY OF INTERNATIONALIZATION
        // I.E. Tell framework which class is going to handle different property value pair files
        setProperty("vaadin.i18n.provider", TranslationProvider.class.getName());

        VaadinSession.getCurrent()
                .setErrorHandler((ErrorHandler) errorEvent -> {
                    log.error("Uncaught UI exception",
                            errorEvent.getThrowable());
                    Notification.show(
                            "We are sorry, but an internal error occurred");
                });

        addClassName(CLASS_NAME);
        setFlexDirection(FlexDirection.COLUMN);
        setSizeFull();

//		profilePicture = convertToImage(	Base64.getDecoder().decode(	((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getProfilePictureBase64()	)	);

        // Initialise the UI building blocks
        initStructure();

        // Populate the navigation drawer
//		initNaviItems();	//Can be used.
        initNaviItemsThroughEnums();    //Dawood bro

        // Configure the headers and footers (optional)
        initHeadersAndFooters();


    }

    /**
     * Initialise the required components and containers.
     */
    private void initStructure() {


        naviDrawer = new NaviDrawer();

        viewContainer = new FlexBoxLayout();
        viewContainer.addClassName(CLASS_NAME + "__view-container");
        viewContainer.setOverflow(Overflow.HIDDEN);

//		viewContainer.setBackgroundColor(((userProfile)VaadinSession.getCurrent().getAttribute("userProfile")).getPrimaryColor());
//		viewContainer.setBackgroundColor(((userProfile)VaadinSession.getCurrent().getAttribute("userProfile")).getPrimaryColor());
//		viewContainer.getStyle().set("background",((userProfile)VaadinSession.getCurrent().getAttribute("userProfile")).getPrimaryColor());


//		if(((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getSecondaryColor() != null && !((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getSecondaryColor().equals("")) {
//			viewContainer.setBackgroundColor(((userProfile) (VaadinSession.getCurrent().getAttribute("userProfile"))).getSecondaryColor());
//		}


        column = new FlexBoxLayout(viewContainer);
        column.addClassName(CLASS_NAME + "__column");
        column.setFlexDirection(FlexDirection.COLUMN);
        column.setFlexGrow(1, viewContainer);
        column.setOverflow(Overflow.HIDDEN);

        row = new FlexBoxLayout(naviDrawer, column);
        row.addClassName(CLASS_NAME + "__row");
        row.setFlexGrow(1, column);
        row.setOverflow(Overflow.HIDDEN);
        add(row);
        setFlexGrow(1, row);
    }


//	Dawood bro

    /**
     * Initialise the navigation items.
     */
    private void initNaviItemsThroughEnums() {
        NaviMenu menu = naviDrawer.getMenu();
        menu.addNaviItem(VaadinIcon.HOME, getTranslation("main.HomePage"), Home.class);

        makeUserManagementMenuThroughEnum(menu);

        //Not Approved yet
//        EnumCaptions.ViewsEnum SendCustomerPINItemEnum = EnumCaptions.ViewsEnum.SendCustomerPIN;
//        NaviItem SendCustomerPINNaviItem = new NaviItem(SendCustomerPINItemEnum.getIcon(), getTranslation(SendCustomerPINItemEnum.getTitle()), SendCustomerPINItemEnum.getKey());
//        addNaviItemInMenuIfUserHavePrivilege(menu, SendCustomerPINNaviItem, UserSessionUtility.checkUserHasPermission(SendCustomerPINItemEnum.getAccess()));


//        EnumCaptions.ViewsEnum MWMerchantsSessionListViewNaviItemEnum = EnumCaptions.ViewsEnum.Merchants;
//        NaviItem MWMerchantsSessionListViewNaviItem = new NaviItem(MWMerchantsSessionListViewNaviItemEnum.getIcon(), getTranslation(MWMerchantsSessionListViewNaviItemEnum.getTitle()), MWMerchantsSessionListViewNaviItemEnum.getKey());
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWMerchantsSessionListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWMerchantsSessionListViewNaviItemEnum.getAccess()));

// Added  items in UI - Samreen Koondhar, 29-09-2025
        makeSystemConfigMenuThroughEnum(menu);
        makePACSConfigMenuThroughEnum(menu);
        makeRaastFtOutSafMenuThroughEnum(menu);
        makeRaastAccessTokenMenuThroughEnum(menu);
        makeFraudMenu(menu);
        makeRaastRejectCodeMenuThroughEnum(menu);
        makeRaastMessageLogMenuThroughEnum(menu);
        makeDuplicateRequestMenuThroughEnum(menu);

		makeRequestForCancellationMenuThroughEnum(menu);

// Removed Customer from UI - Samreen Koondhar, 26-09-2025
//        makeCustomerThroughEnum(menu);

        // Removed Device Bind from UI - Samreen Koondhar, 26-09-2025
//        makeDeviceBindMenu(menu);

        // Removed Security Questions from UI - Samreen Koondhar, 26-09-2025
//        makeSecurityQuestionsMenuThroughEnum(menu);
        makeChannelMenuThroughEnum(menu);
        makeLogsMenu(menu);

        // Removed Merchants from UI - Samreen Koondhar, 26-09-2025

//        makeMerchantsMenuThroughEnum(menu);

        // Removed SDC from UI - Samreen Koondhar, 26-09-2025
//        makeSDCMenuThroughEnum(menu);
        //makeAgentMenuThroughEnum(menu);
        makeMonitoringThroughEnum(menu);
        makeConfigurationsThroughEnum(menu);

        EnumCaptions.ViewsEnum SMSConfigListViewNaviItemEnum = EnumCaptions.ViewsEnum.SmsConfigurationListView;
        NaviItem SMSConfigListViewNaviItem = new NaviItem(SMSConfigListViewNaviItemEnum.getIcon(), getTranslation(SMSConfigListViewNaviItemEnum.getTitle()), SMSConfigListViewNaviItemEnum.getKey());
        addNaviItemInMenuIfUserHavePrivilege(menu, SMSConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(SMSConfigListViewNaviItemEnum.getAccess()));

        EnumCaptions.ViewsEnum NotificationsConfigListViewNaviItemEnum = EnumCaptions.ViewsEnum.NotificationsConfigListView;
        NaviItem NotificationsConfigListViewNaviItem = new NaviItem(NotificationsConfigListViewNaviItemEnum.getIcon(), getTranslation(NotificationsConfigListViewNaviItemEnum.getTitle()), NotificationsConfigListViewNaviItemEnum.getKey());
        addNaviItemInMenuIfUserHavePrivilege(menu, NotificationsConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(NotificationsConfigListViewNaviItemEnum.getAccess()));

        //////////////////// Removed Customer from UI - Samreen Koondhar, 11-11-2025
//        EnumCaptions.ViewsEnum CustomerNotificationsConfigListViewNaviItemEnum = EnumCaptions.ViewsEnum.CustomerNoficationsConfigListView;
//        NaviItem CustomerNotificationsConfigListViewNaviItem = new NaviItem(CustomerNotificationsConfigListViewNaviItemEnum.getIcon(), getTranslation(CustomerNotificationsConfigListViewNaviItemEnum.getTitle()), CustomerNotificationsConfigListViewNaviItemEnum.getKey());
//        addNaviItemInMenuIfUserHavePrivilege(menu, CustomerNotificationsConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(CustomerNotificationsConfigListViewNaviItemEnum.getAccess()));

        EnumCaptions.ViewsEnum AdvertisementConfigListViewNaviItemEnum = EnumCaptions.ViewsEnum.AdvertismentConfigListView;
        NaviItem AdvertisementConfigListViewNaviItem = new NaviItem(AdvertisementConfigListViewNaviItemEnum.getIcon(), getTranslation(AdvertisementConfigListViewNaviItemEnum.getTitle()), AdvertisementConfigListViewNaviItemEnum.getKey());
        addNaviItemInMenuIfUserHavePrivilege(menu, AdvertisementConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(AdvertisementConfigListViewNaviItemEnum.getAccess()));

        EnumCaptions.ViewsEnum SwitchResponseCodesListViewNaviItemEnum = EnumCaptions.ViewsEnum.SwitchResponseCodesListView;
        NaviItem SwitchResponseCodesListViewNaviItem = new NaviItem(SwitchResponseCodesListViewNaviItemEnum.getIcon(), getTranslation(SwitchResponseCodesListViewNaviItemEnum.getTitle()), SwitchResponseCodesListViewNaviItemEnum.getKey());
        addNaviItemInMenuIfUserHavePrivilege(menu, SwitchResponseCodesListViewNaviItem, UserSessionUtility.checkUserHasPermission(SwitchResponseCodesListViewNaviItemEnum.getAccess()));

        //////////////////// Removed GoogleMapsCustomers from UI - Samreen Koondhar, 11-11-2025
//        EnumCaptions.ViewsEnum GoogleMapsCustomersViewItemEnum = EnumCaptions.ViewsEnum.GoogleMapsCustomersView;
//        NaviItem GoogleMapsCustomersViewNaviItem = new NaviItem(GoogleMapsCustomersViewItemEnum.getIcon(), getTranslation(GoogleMapsCustomersViewItemEnum.getTitle()), GoogleMapsCustomersViewItemEnum.getKey());
//        addNaviItemInMenuIfUserHavePrivilege(menu, GoogleMapsCustomersViewNaviItem, UserSessionUtility.checkUserHasPermission(GoogleMapsCustomersViewItemEnum.getAccess()));

        ///////////////////////// Hritik Added on 14/6/2023 - Start ////////////////////////
        EnumCaptions.ViewsEnum EmailsConfigListViewNaviItemEnum = EnumCaptions.ViewsEnum.EmailsConfigListView;
        NaviItem EmailsConfigListViewNaviItem = new NaviItem(EmailsConfigListViewNaviItemEnum.getIcon(), getTranslation(EmailsConfigListViewNaviItemEnum.getTitle()), EmailsConfigListViewNaviItemEnum.getKey());
        addNaviItemInMenuIfUserHavePrivilege(menu, EmailsConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(EmailsConfigListViewNaviItemEnum.getAccess()));
        ///////////////////////// Hritik Added on 14/6/2023 - End ////////////////////////

        //EmailsSettingListViewNaviItemEnum

        EnumCaptions.ViewsEnum EmailsSettingListViewNaviItemEnum = EnumCaptions.ViewsEnum.EmailsSettingListView;
        NaviItem EmailsSettingListViewNaviItem = new NaviItem(EmailsSettingListViewNaviItemEnum.getIcon(), getTranslation(EmailsSettingListViewNaviItemEnum.getTitle()), EmailsSettingListViewNaviItemEnum.getKey());
        addNaviItemInMenuIfUserHavePrivilege(menu, EmailsSettingListViewNaviItem, UserSessionUtility.checkUserHasPermission(EmailsSettingListViewNaviItemEnum.getAccess()));
        //

    }


    /**
     * Configure the app's inner and outer headers and footers.
     */
    private void initHeadersAndFooters() {
        // Default inner header setup:
        // - When using tabbed navigation the view title, user avatar and main menu button will appear in the TabBar.
        // - When tabbed navigation is turned off they appear in the AppBar.

//        appBar = new AppBar("");
        appBar = new AppBar(this.generalUserManagementImplementation, "");
        appBarFooter = new AppBar("");

        // Tabbed navigation
        if (navigationTabs) {
            tabBar = new TabBar();
            UIUtils.setTheme(Lumo.DARK, tabBar);

            // Shift-click to add a new tab
            for (NaviItem item : naviDrawer.getMenu().getNaviItems()) {
                item.addClickListener(e -> {
                    if (e.getButton() == 0 && e.isShiftKey()) {
                        tabBar.setSelectedTab(tabBar.addClosableTab(item.getText(), item.getNavigationTarget()));
                    }
                });
            }
            appBar.getAvatar().setVisible(false);
            appBarFooter.getAvatar().setVisible(false);
            setAppHeaderInner(tabBar, appBar);
//			setAppHeaderOuter(tabBar, appBar);

//			UIUtils.setTheme(Lumo.LIGHT, appBarFooter);
//			setAppFooterOuter(appBarFooter);


            // Default navigation
        } else {
//			setAppHeaderOuter(appBar);
            UIUtils.setTheme(Lumo.DARK, appBar);
            setAppHeaderInner(appBar);

//			UIUtils.setTheme(Lumo.LIGHT, appBarFooter);
//			setAppFooterOuter(appBarFooter);


        }
    }

    private void setAppHeaderOuter(Component... components) {
        if (appHeaderOuter == null) {
            appHeaderOuter = new Div();
            appHeaderOuter.addClassName("app-header-outer");
            getElement().insertChild(0, appHeaderOuter.getElement());
        }
        appHeaderOuter.removeAll();
        appHeaderOuter.add(components);
    }

    private void setAppHeaderInner(Component... components) {
        if (appHeaderInner == null) {
            appHeaderInner = new Div();
            appHeaderInner.addClassName("app-header-inner");
            column.getElement().insertChild(0, appHeaderInner.getElement());
        }
        appHeaderInner.removeAll();
        appHeaderInner.add(components);
    }

    private void setAppFooterInner(Component... components) {
        if (appFooterInner == null) {
            appFooterInner = new Div();
            appFooterInner.addClassName("app-footer-inner");
            column.getElement().insertChild(column.getElement().getChildCount(),
                    appFooterInner.getElement());
        }
        appFooterInner.removeAll();
        appFooterInner.add(components);
    }

    private void setAppFooterOuter(Component... components) {
        if (appFooterOuter == null) {
            appFooterOuter = new Div();
            appFooterOuter.addClassName("app-footer-outer");
            getElement().insertChild(getElement().getChildCount(),
                    appFooterOuter.getElement());
        }
        appFooterOuter.removeAll();
        appFooterOuter.add(components);
    }

    @Override
    public void configurePage(InitialPageSettings settings) {
        settings.addMetaTag("apple-mobile-web-app-capable", "yes");
        settings.addMetaTag("apple-mobile-web-app-status-bar-style", "black");

//        settings.addFavIcon("icon", "images/logos/illico_cash-512x512.png", "256x256");
//        settings.addFavIcon("icon", "images/logos/illico_cash.png", "256x256");
        settings.addFavIcon("icon", "images/logos/vs_logo.png", "256x256");
//		settings.addFavIcon("icon", "frontend/images/favicons/favicon.ico", "256x256");
    }

    @Override
    public void showRouterLayoutContent(HasElement content) {
        this.viewContainer.getElement().appendChild(content.getElement());
    }

    public NaviDrawer getNaviDrawer() {
        return naviDrawer;
    }

    public static MainLayout get() {
        return (MainLayout) UI.getCurrent().getChildren()
                .filter(component -> component.getClass() == MainLayout.class)
                .findFirst().get();
    }

    public AppBar getAppBar() {
        return appBar;
    }

    public AppBar getAppBarFooter() {
        return appBarFooter;
    }


    @Override
    public void afterNavigation(AfterNavigationEvent event) {
        if (navigationTabs) {
            afterNavigationWithTabs(event);
        } else {
            afterNavigationWithoutTabs(event);
        }
    }

    private void afterNavigationWithTabs(AfterNavigationEvent e) {
        NaviItem active = getActiveItem(e);
        if (active == null) {
            if (tabBar.getTabCount() == 0) {
                tabBar.addClosableTab("", Home.class);
            }
        } else {
            if (tabBar.getTabCount() > 0) {
                tabBar.updateSelectedTab(active.getText(),
                        active.getNavigationTarget());
            } else {
                tabBar.addClosableTab(active.getText(),
                        active.getNavigationTarget());
            }
        }
        appBar.getMenuIcon().setVisible(false);
    }

    private NaviItem getActiveItem(AfterNavigationEvent e) {
        for (NaviItem item : naviDrawer.getMenu().getNaviItems()) {
            if (item.isHighlighted(e)) {
                return item;
            }
        }
        return null;
    }

    private void afterNavigationWithoutTabs(AfterNavigationEvent e) {
        NaviItem active = getActiveItem(e);
        if (active != null) {
            getAppBar().setTitle(active.getText());
        }
    }

    private Image convertToImage(byte[] imageData) {
        StreamResource streamResource = new StreamResource("profilePicture", new InputStreamFactory() {
            @Override
            public InputStream createInputStream() {
                return new ByteArrayInputStream(imageData);
            }
        });
        return new Image(streamResource, "Profile Picture");
    }


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//	Dawood bro

    /**
     * Using Enums for making the Menus
     * Steps: 	1. Make (A) Navi Item For The View
     * 2. If this view is a sub item then Add this Navi Item(A) in the parent Navi Item
     * 3. Add the new Navi Item (A) in the menu with its privilege Access value
     **/

    private void makeLogsMenu(NaviMenu menu) {
        EnumCaptions.ViewsEnum SmsOtpLogsEnum = EnumCaptions.ViewsEnum.SMSOTPLOGSLISTVIEW;
        NaviItem SmsOtpLogsNaviItem = new NaviItem(SmsOtpLogsEnum.getIcon(), getTranslation(SmsOtpLogsEnum.getTitle()), SmsOtpLogsEnum.getKey());
        SmsOtpLogsNaviItem.setVisible(false);

        //
        EnumCaptions.ViewsEnum SmsOtpAuditLoggingEnum = EnumCaptions.ViewsEnum.SMSOTPAUDITLOGGINGLISTVIEW;
        NaviItem SmsOtpAuditLoggingNaviItem = new NaviItem(SmsOtpAuditLoggingEnum.getIcon(), getTranslation(SmsOtpAuditLoggingEnum.getTitle()), SmsOtpAuditLoggingEnum.getKey());
        SmsOtpAuditLoggingNaviItem.setVisible(false);
        //

        EnumCaptions.ViewsEnum SmsLogsEnum = EnumCaptions.ViewsEnum.SMSLogsListView;
        NaviItem SmsLogsNaviItem = new NaviItem(SmsLogsEnum.getIcon(), getTranslation(SmsLogsEnum.getTitle()), SmsLogsEnum.getKey());
        SmsLogsNaviItem.setVisible(false);

        //
        EnumCaptions.ViewsEnum SmsAuditLoggingEnum = EnumCaptions.ViewsEnum.SMSAuditLoggingListView;
        NaviItem SmsAuditLoggingNaviItem = new NaviItem(SmsAuditLoggingEnum.getIcon(), getTranslation(SmsAuditLoggingEnum.getTitle()), SmsAuditLoggingEnum.getKey());
        SmsAuditLoggingNaviItem.setVisible(false);
        //
        EnumCaptions.ViewsEnum NotificationsLogsEnum = EnumCaptions.ViewsEnum.NotificationsLogsListView;
        NaviItem NotificationsLogsNaviItem = new NaviItem(NotificationsLogsEnum.getIcon(), getTranslation(NotificationsLogsEnum.getTitle()), NotificationsLogsEnum.getKey());
        NotificationsLogsNaviItem.setVisible(false);

        //
//        EnumCaptions.ViewsEnum NotificationsAuditLoggingEnum = EnumCaptions.ViewsEnum.NotificationsLogsListView;
//        NaviItem NotificationsAuditLoggingNaviItem = new NaviItem(NotificationsAuditLoggingEnum.getIcon(), getTranslation(NotificationsAuditLoggingEnum.getTitle()), NotificationsAuditLoggingEnum.getKey());
//        NotificationsAuditLoggingNaviItem.setVisible(false);
        //

        ///////////////////////// Fatima Added on 18/6/2025 - Start ////////////////////////
// Removed Device Bind from UI - Samreen Koondhar, 26-09-2025
//        EnumCaptions.ViewsEnum CustDeviceBindLogEnum = EnumCaptions.ViewsEnum.CustDeviceBindLogsListView;
//        NaviItem CustDeviceBindLogsNaviItem = new NaviItem(CustDeviceBindLogEnum.getIcon(), getTranslation(CustDeviceBindLogEnum.getTitle()), CustDeviceBindLogEnum.getKey());
//        CustDeviceBindLogsNaviItem.setVisible(false);

        EnumCaptions.ViewsEnum CustDeviceLogEnum = EnumCaptions.ViewsEnum.CustDeviceLogsListView;
        NaviItem CustDeviceLogsNaviItem = new NaviItem(CustDeviceLogEnum.getIcon(), getTranslation(CustDeviceLogEnum.getTitle()), CustDeviceLogEnum.getKey());
        CustDeviceLogsNaviItem.setVisible(false);

        ///////////////////////// Fatima Added on 18/6/2025 - Start ////////////////////////

        //Making Parent NaviItem
        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.MONEY_EXCHANGE);
        icon.setColor("var(--default-secondary-color)");
        NaviItem LogsNaviItem = new NaviItem(icon, getTranslation("main.Logs"), null);
        LogsNaviItem.addSubItem(SmsOtpLogsNaviItem);
        LogsNaviItem.addSubItem(SmsOtpAuditLoggingNaviItem);
        LogsNaviItem.addSubItem(SmsLogsNaviItem);
        LogsNaviItem.addSubItem(SmsAuditLoggingNaviItem);
        LogsNaviItem.addSubItem(NotificationsLogsNaviItem);
//        LogsNaviItem.addSubItem(EmailsLogsNaviItem);
        ///////////////////////// Fatima Added on 18/6/2025 - Start ////////////////////////

        // Removed Device Bind from UI - Samreen Koondhar, 26-09-2025
//        LogsNaviItem.addSubItem(CustDeviceBindLogsNaviItem);
        LogsNaviItem.addSubItem(CustDeviceLogsNaviItem);
        ///////////////////////// Fatima Added on 18/6/2025 - Start ////////////////////////

        //Not using visibility method because NaviMenus internal operations are also done using that method
        menu.add(LogsNaviItem);
        addNaviItemInMenuIfUserHavePrivilege(menu, SmsOtpLogsNaviItem, UserSessionUtility.checkUserHasPermission(SmsOtpLogsEnum.getAccess()));
        addNaviItemInMenuIfUserHavePrivilege(menu, SmsOtpAuditLoggingNaviItem, UserSessionUtility.checkUserHasPermission(SmsOtpAuditLoggingEnum.getAccess()));
        addNaviItemInMenuIfUserHavePrivilege(menu, SmsLogsNaviItem, UserSessionUtility.checkUserHasPermission(SmsLogsEnum.getAccess()));
        addNaviItemInMenuIfUserHavePrivilege(menu, SmsAuditLoggingNaviItem, UserSessionUtility.checkUserHasPermission(SmsAuditLoggingEnum.getAccess()));
        addNaviItemInMenuIfUserHavePrivilege(menu, NotificationsLogsNaviItem, UserSessionUtility.checkUserHasPermission(NotificationsLogsEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, NotificationsAuditLoggingNaviItem, UserSessionUtility.checkUserHasPermission(NotificationsAuditLoggingEnum.getAccess()));

        ///////////////////////// Fatima Added on 18/6/2025 - Start ////////////////////////
        // Removed Device Bind from UI - Samreen Koondhar, 26-09-2025
//        addNaviItemInMenuIfUserHavePrivilege(menu, CustDeviceBindLogsNaviItem, UserSessionUtility.checkUserHasPermission(CustDeviceBindLogEnum.getAccess()));
        addNaviItemInMenuIfUserHavePrivilege(menu, CustDeviceLogsNaviItem, UserSessionUtility.checkUserHasPermission(CustDeviceLogEnum.getAccess()));
        ///////////////////////// Fatima Added on 18/6/2025 - Start ////////////////////////
        LogsNaviItem.setVisible(setParentNaviItemVisibility(menu, LogsNaviItem));
    }

    private void makeUserManagementMenuThroughEnum(NaviMenu menu){
        EnumCaptions.ViewsEnum UserManagementListViewEnum = EnumCaptions.ViewsEnum.UsersListView;
        NaviItem UsersListViewNaviItem = new NaviItem(UserManagementListViewEnum.getIcon(), getTranslation(UserManagementListViewEnum.getTitle()), UserManagementListViewEnum.getKey());
        UsersListViewNaviItem.setVisible(false);

        EnumCaptions.ViewsEnum RoleManagementListViewEnum = EnumCaptions.ViewsEnum.RoleManagementListView;
        NaviItem RoleManagementListViewNaviItem = new NaviItem(RoleManagementListViewEnum.getIcon(), getTranslation(RoleManagementListViewEnum.getTitle()), RoleManagementListViewEnum.getKey());
        RoleManagementListViewNaviItem.setVisible(false);

        EnumCaptions.ViewsEnum SecurityLoggingListViewEnum = EnumCaptions.ViewsEnum.SecurityLoggingListView;
        NaviItem SecurityLoggingListViewNaviItem = new NaviItem(SecurityLoggingListViewEnum.getIcon(), getTranslation(SecurityLoggingListViewEnum.getTitle()), SecurityLoggingListViewEnum.getKey());
        SecurityLoggingListViewNaviItem.setVisible(false);

        //Making Parent NaviItem
        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.USER_HEART);
        icon.setColor("var(--default-secondary-color)");
        NaviItem UserManagementNaviItem = new NaviItem(icon, getTranslation("main.UserManagement"), null);
        UserManagementNaviItem.addSubItem(UsersListViewNaviItem);
        UserManagementNaviItem.addSubItem(RoleManagementListViewNaviItem);
        UserManagementNaviItem.addSubItem(SecurityLoggingListViewNaviItem);

        //Not using visibility method because NaviMenus internal operations are also done using that method
        menu.add(UserManagementNaviItem);
        addNaviItemInMenuIfUserHavePrivilege(menu, UsersListViewNaviItem, UserSessionUtility.checkUserHasPermission(UserManagementListViewEnum.getAccess()) );
        addNaviItemInMenuIfUserHavePrivilege(menu, RoleManagementListViewNaviItem, UserSessionUtility.checkUserHasPermission(RoleManagementListViewEnum.getAccess()) );
        addNaviItemInMenuIfUserHavePrivilege(menu, SecurityLoggingListViewNaviItem, UserSessionUtility.checkUserHasPermission(SecurityLoggingListViewEnum.getAccess()) );
        UserManagementNaviItem.setVisible(setParentNaviItemVisibility(menu, UserManagementNaviItem));
    }


    // Removed Merchants from UI - Samreen Koondhar, 26-09-2025

//    private void makeMerchantsMenuThroughEnum(NaviMenu menu){
//        EnumCaptions.ViewsEnum MWMerchantsListViewNaviItemEnum = EnumCaptions.ViewsEnum.Merchants;
//        NaviItem MWCustomerListViewNaviItem = new NaviItem(MWMerchantsListViewNaviItemEnum.getIcon(), getTranslation(MWMerchantsListViewNaviItemEnum.getTitle()), MWMerchantsListViewNaviItemEnum.getKey());
//        MWCustomerListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum MWMerchantsSessionListViewNaviItemEnum = EnumCaptions.ViewsEnum.MerchantsSession;
//        NaviItem MWMerchantsSessionListViewNaviItem = new NaviItem(MWMerchantsSessionListViewNaviItemEnum.getIcon(), getTranslation(MWMerchantsSessionListViewNaviItemEnum.getTitle()), MWMerchantsSessionListViewNaviItemEnum.getKey());
//        MWMerchantsSessionListViewNaviItem.setVisible(false);
//
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//
//        EnumCaptions.ViewsEnum MWMerchantsActivityLogoutListViewNaviItemEnum = EnumCaptions.ViewsEnum.MerchantsActivityLogout;
//        NaviItem MWMerchantLogoutListViewNaviItem = new NaviItem(MWMerchantsActivityLogoutListViewNaviItemEnum.getIcon(), getTranslation(MWMerchantsActivityLogoutListViewNaviItemEnum.getTitle()), MWMerchantsActivityLogoutListViewNaviItemEnum.getKey());
//        MWMerchantLogoutListViewNaviItem.setVisible(false);
//
//
//        ///////////////////////// Babar Added on 19/9/2022 - End  //////////////////////////////
//
//
//
//        //// Making Parent NaviItem /////
//
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.SHOP);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem MerchantsNaviItem = new NaviItem(icon, getTranslation("main.Merchant"), null);
//        MerchantsNaviItem.addSubItem(MWCustomerListViewNaviItem);
//        MerchantsNaviItem.addSubItem(MWMerchantsSessionListViewNaviItem);
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//        MerchantsNaviItem.addSubItem(MWMerchantLogoutListViewNaviItem);
//
//        ///////////////////////// Babar Added on 19/9/2022 - End  //////////////////////////////
//
//
//        /////////  Not using visibility method because NaviMenus internal operations are also done using that method //////
//
//        menu.add(MerchantsNaviItem);
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWMerchantsListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWMerchantsSessionListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWMerchantsSessionListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWMerchantLogoutListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWMerchantsActivityLogoutListViewNaviItemEnum.getAccess()));
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWMerchantLogoutListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWMerchantsActivityLogoutListViewNaviItemEnum.getAccess()));
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//        MerchantsNaviItem.setVisible(setParentNaviItemVisibility(menu, MerchantsNaviItem));
//
//    }


    // Removed SDC from UI - Samreen Koondhar, 26-09-2025

//    private void makeSDCMenuThroughEnum(NaviMenu menu){
//        EnumCaptions.ViewsEnum MWSDCListViewNaviItemEnum = EnumCaptions.ViewsEnum.SDC;
//        NaviItem MWSDCListViewNaviItem = new NaviItem(MWSDCListViewNaviItemEnum.getIcon(), getTranslation(MWSDCListViewNaviItemEnum.getTitle()), MWSDCListViewNaviItemEnum.getKey());
//        MWSDCListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum MWSDCSessionListViewNaviItemEnum = EnumCaptions.ViewsEnum.SDCSession;
//        NaviItem MWSDCSessionListViewNaviItem = new NaviItem(MWSDCSessionListViewNaviItemEnum.getIcon(), getTranslation(MWSDCSessionListViewNaviItemEnum.getTitle()), MWSDCSessionListViewNaviItemEnum.getKey());
//        MWSDCSessionListViewNaviItem.setVisible(false);
//
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//
//        EnumCaptions.ViewsEnum MWSDCActivityLogoutListViewNaviItemEnum = EnumCaptions.ViewsEnum.SDCActivityLogout;
//        NaviItem MWSDCActivityLogoutListViewNaviItem = new NaviItem(MWSDCActivityLogoutListViewNaviItemEnum.getIcon(), getTranslation(MWSDCActivityLogoutListViewNaviItemEnum.getTitle()), MWSDCActivityLogoutListViewNaviItemEnum.getKey());
//        MWSDCActivityLogoutListViewNaviItem.setVisible(false);
//
//
//        ///////////////////////// Babar Added on 19/9/2022 - End  //////////////////////////////
//
//
//        ////// Making Parent NaviItem ///////
//
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.MONEY_DEPOSIT);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem SDCNaviItem = new NaviItem(icon, getTranslation("main.SDC"), null);
//        SDCNaviItem.addSubItem(MWSDCListViewNaviItem);
//        SDCNaviItem.addSubItem(MWSDCSessionListViewNaviItem);
//
//        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//        SDCNaviItem.addSubItem(MWSDCActivityLogoutListViewNaviItem);
//
//        ///////////////////////// Babar Added on 19/9/2022 - End  //////////////////////////////
//
//
//        ///// Not using visibility method because NaviMenus internal operations are also done using that method /////////
//
//        menu.add(SDCNaviItem);
//
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWSDCListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWSDCListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWSDCSessionListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWSDCSessionListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWSDCActivityLogoutListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWSDCActivityLogoutListViewNaviItemEnum.getAccess()));
//
//        SDCNaviItem.setVisible(setParentNaviItemVisibility(menu, SDCNaviItem));
//    }

//    private void makeAgentMenuThroughEnum(NaviMenu menu){
//        EnumCaptions.ViewsEnum MWAgentListViewNaviItemEnum = EnumCaptions.ViewsEnum.AGENT;
//        NaviItem MWAgentListViewNaviItem = new NaviItem(MWAgentListViewNaviItemEnum.getIcon(), getTranslation(MWAgentListViewNaviItemEnum.getTitle()), MWAgentListViewNaviItemEnum.getKey());
//        MWAgentListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum MWAgentSessionListViewNaviItemEnum = EnumCaptions.ViewsEnum.AGENTSESSION;
//        NaviItem MWAgentSessionListViewNaviItem = new NaviItem(MWAgentSessionListViewNaviItemEnum.getIcon(), getTranslation(MWAgentSessionListViewNaviItemEnum.getTitle()), MWAgentSessionListViewNaviItemEnum.getKey());
//        MWAgentSessionListViewNaviItem.setVisible(false);
//
//
//        //Making Parent NaviItem
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.ACADEMY_CAP);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem AgentNaviItem = new NaviItem(icon, getTranslation("main.Agent"), null);
//        AgentNaviItem.addSubItem(MWAgentListViewNaviItem);
//        AgentNaviItem.addSubItem(MWAgentSessionListViewNaviItem);
//
//        //Not using visibility method because NaviMenus internal operations are also done using that method
//        menu.add(AgentNaviItem);
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWAgentListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWAgentListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWAgentSessionListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWAgentSessionListViewNaviItemEnum.getAccess()));
//        AgentNaviItem.setVisible(setParentNaviItemVisibility(menu, AgentNaviItem));
//    }


    // Removed Device Bind from UI - Samreen Koondhar, 26-09-2025

//   private void makeDeviceBindMenu(NaviMenu menu){
//
//        ////////////////////// Babar Added on 15/9/2022 ///////////////////////////
//
//        EnumCaptions.ViewsEnum DeviceBindListViewNaviItemEnum = EnumCaptions.ViewsEnum.DeviceBind;
//        NaviItem DeviceBindListViewNaviItem = new NaviItem(DeviceBindListViewNaviItemEnum.getIcon(), getTranslation(DeviceBindListViewNaviItemEnum.getTitle()),DeviceBindListViewNaviItemEnum.getKey());
//        DeviceBindListViewNaviItem.setVisible(false);
//
//       EnumCaptions.ViewsEnum GlobalDeviceBindListViewNaviItemEnum = EnumCaptions.ViewsEnum.GlobalDeviceBind;
//       NaviItem GlobalDeviceBindListViewNaviItem = new NaviItem(GlobalDeviceBindListViewNaviItemEnum.getIcon(), getTranslation(GlobalDeviceBindListViewNaviItemEnum.getTitle()),GlobalDeviceBindListViewNaviItemEnum.getKey());
//       GlobalDeviceBindListViewNaviItem.setVisible(false);
//
//
//        EnumCaptions.ViewsEnum DeviceBindCheckerViewNaviItemEnum = EnumCaptions.ViewsEnum.DeviceBindChecker;
//        NaviItem DeviceBindCheckerViewNaviItem = new NaviItem(DeviceBindCheckerViewNaviItemEnum.getIcon(), getTranslation(DeviceBindCheckerViewNaviItemEnum.getTitle()),DeviceBindCheckerViewNaviItemEnum.getKey());
//        DeviceBindCheckerViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum DeviceDeleteCheckerViewNaviItemEnum = EnumCaptions.ViewsEnum.DeviceDeleteChecker;
//        NaviItem DeviceDeleteCheckerViewNaviItem = new NaviItem(DeviceDeleteCheckerViewNaviItemEnum.getIcon(), getTranslation(DeviceDeleteCheckerViewNaviItemEnum.getTitle()),DeviceDeleteCheckerViewNaviItemEnum.getKey());
//        DeviceDeleteCheckerViewNaviItem.setVisible(false);
////        EnumCaptions.ViewsEnum MWCustomerSessionListViewNaviItemEnum = EnumCaptions.ViewsEnum.CustomersSession;
////        NaviItem MWCustomerSessionListViewNaviItem = new NaviItem(MWCustomerSessionListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerSessionListViewNaviItemEnum.getTitle()), MWCustomerSessionListViewNaviItemEnum.getKey());
////        MWCustomerSessionListViewNaviItem.setVisible(false);
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.USER);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem CustomerNaviItem = new NaviItem(icon, getTranslation("DeviceBind.Title"), null);
//        CustomerNaviItem.addSubItem(DeviceBindListViewNaviItem);
//        CustomerNaviItem.addSubItem(DeviceBindCheckerViewNaviItem);
//        CustomerNaviItem.addSubItem(GlobalDeviceBindListViewNaviItem);
//        CustomerNaviItem.addSubItem(DeviceDeleteCheckerViewNaviItem);
//
////        CustomerNaviItem.addSubItem(MWCustomerSessionListViewNaviItem);
//        menu.add(CustomerNaviItem);
////       addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerListViewNaviItem, );
//        addNaviItemInMenuIfUserHavePrivilege(menu, DeviceBindListViewNaviItem,UserSessionUtility.checkUserHasPermission(DeviceBindListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, DeviceBindCheckerViewNaviItem,UserSessionUtility.checkUserHasPermission(DeviceBindCheckerViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, DeviceDeleteCheckerViewNaviItem,UserSessionUtility.checkUserHasPermission(DeviceDeleteCheckerViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, GlobalDeviceBindListViewNaviItem,UserSessionUtility.checkUserHasPermission(GlobalDeviceBindListViewNaviItemEnum.getAccess()));
////        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerSessionListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerSessionListViewNaviItemEnum.getAccess()));
//
//        CustomerNaviItem.setVisible(setParentNaviItemVisibility(menu,CustomerNaviItem));
//
//    }


//Added by Samreen koondhar on 29/09/25 - start
//  System Configuration
    private void makeSystemConfigMenuThroughEnum(NaviMenu menu){

        EnumCaptions.ViewsEnum SystemConfigurationListViewEnum = EnumCaptions.ViewsEnum.SystemConfigurationListView;
        NaviItem SystemConfigurationListViewNaviItem = new NaviItem(SystemConfigurationListViewEnum.getIcon(), getTranslation(SystemConfigurationListViewEnum.getTitle()), SystemConfigurationListViewEnum.getKey());
        SystemConfigurationListViewNaviItem.setVisible(false);

        ///// Making Parent NaviItem  /////

        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COGS);
        icon.setColor("var(--default-secondary-color)");
        NaviItem SystemConfigNaviItem = new NaviItem(icon, getTranslation("main.SystemConfiguration"), null);

        SystemConfigNaviItem.addSubItem(SystemConfigurationListViewNaviItem);

        // Not using visibility method because NaviMenus internal operations are also done using that method
        menu.add(SystemConfigNaviItem);

        addNaviItemInMenuIfUserHavePrivilege(menu, SystemConfigurationListViewNaviItem, UserSessionUtility.checkUserHasPermission(SystemConfigurationListViewEnum.getAccess()));

        SystemConfigNaviItem.setVisible(setParentNaviItemVisibility(menu, SystemConfigNaviItem));
    }


// PACSConfiguration
    private void makePACSConfigMenuThroughEnum(NaviMenu menu){

        EnumCaptions.ViewsEnum PACSConfigurationListViewEnum = EnumCaptions.ViewsEnum.PACSConfigurationListView;
        NaviItem PACSConfigurationListViewNaviItem = new NaviItem(
                PACSConfigurationListViewEnum.getIcon(),
                getTranslation(PACSConfigurationListViewEnum.getTitle()),
                PACSConfigurationListViewEnum.getKey()
        );
        PACSConfigurationListViewNaviItem.setVisible(false);

        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.FILE_TEXT_O);
        icon.setColor("var(--default-secondary-color)");
        NaviItem PACSConfigNaviItem = new NaviItem(icon, getTranslation("main.PACSConfig"), null);

        PACSConfigNaviItem.addSubItem(PACSConfigurationListViewNaviItem);

        menu.add(PACSConfigNaviItem);

        addNaviItemInMenuIfUserHavePrivilege(
                menu,
                PACSConfigurationListViewNaviItem,
                UserSessionUtility.checkUserHasPermission(PACSConfigurationListViewEnum.getAccess())
        );

        PACSConfigNaviItem.setVisible(setParentNaviItemVisibility(menu, PACSConfigNaviItem));
    }

    // Raast Fund Transfer Outbound SAF Log menu configuration
    private void makeRaastFtOutSafMenuThroughEnum(NaviMenu menu){

        // 1. Raast FT OUT SAF Added by Samreen Koondhar on 30/9/2025
        EnumCaptions.ViewsEnum raastFtOutSafListViewEnum = EnumCaptions.ViewsEnum.RaastFtOutSafListView;
        NaviItem raastFtOutSafListViewNaviItem = new NaviItem(raastFtOutSafListViewEnum.getIcon(), getTranslation(raastFtOutSafListViewEnum.getTitle()), raastFtOutSafListViewEnum.getKey());
        raastFtOutSafListViewNaviItem.setVisible(false);

        // 2. Raast FT IN Tracker Added by Samreen Koondhar on 1/10/2025
        EnumCaptions.ViewsEnum raastFtInTrackerListViewEnum = EnumCaptions.ViewsEnum.RaastFTInTrackerListView;
        NaviItem raastFtInTrackerListViewNaviItem = new NaviItem(raastFtInTrackerListViewEnum.getIcon(), getTranslation(raastFtInTrackerListViewEnum.getTitle()), raastFtInTrackerListViewEnum.getKey());
        raastFtInTrackerListViewNaviItem.setVisible(false);

        // 3. Raast FT OUT Tracker Added by Samreen Koondhar on 1/10/2025
        EnumCaptions.ViewsEnum raastFtOutTrackerListViewEnum = EnumCaptions.ViewsEnum.RaastFTOutTrackerListView;
        NaviItem raastFtOutTrackerListViewNaviItem = new NaviItem(raastFtOutTrackerListViewEnum.getIcon(), getTranslation(raastFtOutTrackerListViewEnum.getTitle()), raastFtOutTrackerListViewEnum.getKey());
        raastFtOutTrackerListViewNaviItem.setVisible(false);


        // Making Parent NaviItem
        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.LIST_UL);
        icon.setColor("var(--default-secondary-color)");
        NaviItem RaastFtOutSafNaviItem = new NaviItem(icon, getTranslation("main.RaastOutboundLog"), null);


        RaastFtOutSafNaviItem.addSubItem(raastFtOutSafListViewNaviItem);
        RaastFtOutSafNaviItem.addSubItem(raastFtInTrackerListViewNaviItem);
        RaastFtOutSafNaviItem.addSubItem(raastFtOutTrackerListViewNaviItem);


        menu.add(RaastFtOutSafNaviItem);


        addNaviItemInMenuIfUserHavePrivilege(menu, raastFtOutSafListViewNaviItem, UserSessionUtility.checkUserHasPermission(raastFtOutSafListViewEnum.getAccess()));
        addNaviItemInMenuIfUserHavePrivilege(menu, raastFtInTrackerListViewNaviItem, UserSessionUtility.checkUserHasPermission(raastFtInTrackerListViewEnum.getAccess()));
        addNaviItemInMenuIfUserHavePrivilege(menu, raastFtOutTrackerListViewNaviItem, UserSessionUtility.checkUserHasPermission(raastFtOutTrackerListViewEnum.getAccess()));


        RaastFtOutSafNaviItem.setVisible(setParentNaviItemVisibility(menu, RaastFtOutSafNaviItem));
    }


//   Raast Access Token Added by Samreen Koondhar on 2/10/2025
private void makeRaastAccessTokenMenuThroughEnum(NaviMenu menu){

    EnumCaptions.ViewsEnum RaastAccessTokenListViewEnum = EnumCaptions.ViewsEnum.RaastAccessTokenListView;
    NaviItem RaastAccessTokenListViewNaviItem = new NaviItem(RaastAccessTokenListViewEnum.getIcon(), getTranslation(RaastAccessTokenListViewEnum.getTitle()), RaastAccessTokenListViewEnum.getKey());
    RaastAccessTokenListViewNaviItem.setVisible(false);

    ///// Making Parent NaviItem /////

    Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.KEY_O);
    icon.setColor("var(--default-secondary-color)");

    NaviItem RaastAccessTokenNaviItem = new NaviItem(icon, getTranslation("main.RaastAccessToken"), null);

    RaastAccessTokenNaviItem.addSubItem(RaastAccessTokenListViewNaviItem);

    menu.add(RaastAccessTokenNaviItem);

    addNaviItemInMenuIfUserHavePrivilege(menu, RaastAccessTokenListViewNaviItem, UserSessionUtility.checkUserHasPermission(RaastAccessTokenListViewEnum.getAccess()));

    RaastAccessTokenNaviItem.setVisible(setParentNaviItemVisibility(menu, RaastAccessTokenNaviItem));
}


    public void makeFraudMenu(NaviMenu menu) {

        NaviItem FraudNaviItems = menu.addNaviItem(VaadinIcon.RANDOM, getTranslation("main.Fraud"), null);

        EnumCaptions.ViewsEnum TransactionFieldRuleViewEnum = EnumCaptions.ViewsEnum.TransactionFieldRuleListView;
        NaviItem TransactionFieldRuleViewNaviItem = new NaviItem(
                TransactionFieldRuleViewEnum.getIcon(),
                getTranslation(TransactionFieldRuleViewEnum.getTitle()),
                TransactionFieldRuleViewEnum.getKey()
        );
        TransactionFieldRuleViewNaviItem.setVisible(false);

        FraudNaviItems.addSubItem(TransactionFieldRuleViewNaviItem);
        addNaviItemInMenuIfUserHavePrivilege(
                menu,
                TransactionFieldRuleViewNaviItem,
                UserSessionUtility.checkUserHasPermission(TransactionFieldRuleViewEnum.getAccess())
        );
        FraudNaviItems.setVisible(setParentNaviItemVisibility(menu, FraudNaviItems));
    }



    private void makeRaastRejectCodeMenuThroughEnum(NaviMenu menu){

        EnumCaptions.ViewsEnum RaastRejectCodeListViewEnum = EnumCaptions.ViewsEnum.RaastRejectCodeListView;
        NaviItem RaastRejectCodeListViewNaviItem = new NaviItem(RaastRejectCodeListViewEnum.getIcon(), getTranslation(RaastRejectCodeListViewEnum.getTitle()), RaastRejectCodeListViewEnum.getKey());
        RaastRejectCodeListViewNaviItem.setVisible(false);

        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.BAN);
        icon.setColor("var(--default-secondary-color)");
        NaviItem RaastRejectCodeNaviItem = new NaviItem(icon, getTranslation("main.RaastRejectCode"), null);

        RaastRejectCodeNaviItem.addSubItem(RaastRejectCodeListViewNaviItem);

        menu.add(RaastRejectCodeNaviItem);

        addNaviItemInMenuIfUserHavePrivilege(menu, RaastRejectCodeListViewNaviItem, UserSessionUtility.checkUserHasPermission(RaastRejectCodeListViewEnum.getAccess()));

        RaastRejectCodeNaviItem.setVisible(setParentNaviItemVisibility(menu, RaastRejectCodeNaviItem));
    }

    //   Raast Message Log Added by Samreen Koondhar on 28/10/2025
    private void makeRaastMessageLogMenuThroughEnum(NaviMenu menu){

        // Message Log List View (Child Item)
        EnumCaptions.ViewsEnum RaastMessageLogListViewEnum = EnumCaptions.ViewsEnum.RaastMessageLogListView;
        NaviItem RaastMessageLogListViewNaviItem = new NaviItem(RaastMessageLogListViewEnum.getIcon(), getTranslation(RaastMessageLogListViewEnum.getTitle()), RaastMessageLogListViewEnum.getKey());
        RaastMessageLogListViewNaviItem.setVisible(false);

        ///// Making Parent NaviItem /////

        // FIX: Message Log ke liye ek alag icon use kiya gaya hai (e.g., VaadinIcon.NOTEBOOK)
        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.NOTEBOOK);
        icon.setColor("var(--default-secondary-color)");

        NaviItem RaastMessageLogNaviItem = new NaviItem(icon, getTranslation("main.RaastMessageLog"), null);

        // Child item ko parent mein add kiya
        RaastMessageLogNaviItem.addSubItem(RaastMessageLogListViewNaviItem);

        // Parent item ko menu mein add kiya
        menu.add(RaastMessageLogNaviItem);

        // Child item ki visibility check ki
        addNaviItemInMenuIfUserHavePrivilege(menu, RaastMessageLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(RaastMessageLogListViewEnum.getAccess()));

        // Parent item ki final visibility set ki
        RaastMessageLogNaviItem.setVisible(setParentNaviItemVisibility(menu, RaastMessageLogNaviItem));
    }


    //////////////////// Removed Customer from UI - Samreen Koondhar, 11-11-2025
//    private void makeCustomerThroughEnum(NaviMenu menu){
//
//
//        ////////////////////// Babar Added on 15/9/2022 ///////////////////////////
//
//        EnumCaptions.ViewsEnum MWCustomerListViewNaviItemEnum = EnumCaptions.ViewsEnum.Customers;
//        NaviItem MWCustomerListViewNaviItem = new NaviItem(MWCustomerListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerListViewNaviItemEnum.getTitle()), MWCustomerListViewNaviItemEnum.getKey());
//        MWCustomerListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum MWCustomerSessionListViewNaviItemEnum = EnumCaptions.ViewsEnum.CustomersSession;
//        NaviItem MWCustomerSessionListViewNaviItem = new NaviItem(MWCustomerSessionListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerSessionListViewNaviItemEnum.getTitle()), MWCustomerSessionListViewNaviItemEnum.getKey());
//        MWCustomerSessionListViewNaviItem.setVisible(false);
//        //      Huzaifa Elahi Customer Device Session History 20/06/25
//
//        // Session with device bind
//        EnumCaptions.ViewsEnum MWCustomerDeviceHistoryListViewNaviItemEnum = EnumCaptions.ViewsEnum.CustomersDeviceHistory;
//        NaviItem MWCustomerDeviceHistoryListViewNaviItem = new NaviItem(MWCustomerDeviceHistoryListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerDeviceHistoryListViewNaviItemEnum.getTitle()), MWCustomerDeviceHistoryListViewNaviItemEnum.getKey());
//        MWCustomerDeviceHistoryListViewNaviItem.setVisible(false);
//
//        //      Huzaifa Elahi Customer Device Session History 20/06/25
//        EnumCaptions.ViewsEnum MWCustomerActivityLoggingListViewNaviItemEnum = EnumCaptions.ViewsEnum.CustomersActivityLogging;
//        NaviItem MWCustomerActivityLoggingListViewNaviItem = new NaviItem(MWCustomerActivityLoggingListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerActivityLoggingListViewNaviItemEnum.getTitle()), MWCustomerActivityLoggingListViewNaviItemEnum.getKey());
//        MWCustomerActivityLoggingListViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum MWCustomerActivityLogoutListViewNaviItemEnum = EnumCaptions.ViewsEnum.CustomersActivityLogout;
//        NaviItem MWCustomerActivityLogoutListViewNaviItem = new NaviItem(MWCustomerActivityLogoutListViewNaviItemEnum.getIcon(), getTranslation(MWCustomerActivityLogoutListViewNaviItemEnum.getTitle()), MWCustomerActivityLogoutListViewNaviItemEnum.getKey());
//        MWCustomerActivityLogoutListViewNaviItem.setVisible(false);
//
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.USER);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem CustomerNaviItem = new NaviItem(icon, getTranslation("main.MWCustomer"), null);
//
//        CustomerNaviItem.addSubItem(MWCustomerListViewNaviItem);
//        CustomerNaviItem.addSubItem(MWCustomerSessionListViewNaviItem);
//        CustomerNaviItem.addSubItem(MWCustomerDeviceHistoryListViewNaviItem);
//        CustomerNaviItem.addSubItem(MWCustomerActivityLoggingListViewNaviItem);
//        CustomerNaviItem.addSubItem(MWCustomerActivityLogoutListViewNaviItem);
//
//        menu.add(CustomerNaviItem);
//
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerSessionListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerSessionListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerDeviceHistoryListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerDeviceHistoryListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerActivityLoggingListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerActivityLoggingListViewNaviItemEnum.getAccess()));
//        addNaviItemInMenuIfUserHavePrivilege(menu, MWCustomerActivityLogoutListViewNaviItem, UserSessionUtility.checkUserHasPermission(MWCustomerActivityLogoutListViewNaviItemEnum.getAccess()));
//        CustomerNaviItem.setVisible(setParentNaviItemVisibility(menu,CustomerNaviItem));
//
//
//        ////////////////////// Babar Added on 15/9/2022 ///////////////////////////
//
//
//    }

    // Removed Security Questions from UI - Samreen Koondhar, 26-09-2025

//    private void makeSecurityQuestionsMenuThroughEnum(NaviMenu menu){
//        EnumCaptions.ViewsEnum SecurityQuestionsView = EnumCaptions.ViewsEnum.SecurityQuestionsView;
//        NaviItem SecurityQuestionsViewNaviItem = new NaviItem(SecurityQuestionsView.getIcon(), getTranslation(SecurityQuestionsView.getTitle()), SecurityQuestionsView.getKey());
//        SecurityQuestionsViewNaviItem.setVisible(false);
//
//        EnumCaptions.ViewsEnum CustomerSecurityQuestionsView = EnumCaptions.ViewsEnum.CustomerSecurityQuestionsView;
//        NaviItem CustomerSecurityQuestionsViewNaviItem = new NaviItem(CustomerSecurityQuestionsView.getIcon(), getTranslation(CustomerSecurityQuestionsView.getTitle()), CustomerSecurityQuestionsView.getKey());
//        CustomerSecurityQuestionsViewNaviItem.setVisible(false);
//
//        //Making Parent NaviItem
//        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.QUESTION);
//        icon.setColor("var(--default-secondary-color)");
//        NaviItem SecurityQuestionsNaviItem = new NaviItem(icon, getTranslation("main.SecurityQuestionsMenu"), null);
//        SecurityQuestionsNaviItem.addSubItem(SecurityQuestionsViewNaviItem);
//        SecurityQuestionsNaviItem.addSubItem(CustomerSecurityQuestionsViewNaviItem);
//
//        //Not using visibility method because NaviMenus internal operations are also done using that method
//        menu.add(SecurityQuestionsNaviItem);
//        addNaviItemInMenuIfUserHavePrivilege(menu, SecurityQuestionsViewNaviItem, UserSessionUtility.checkUserHasPermission(SecurityQuestionsView.getAccess()) );
//        addNaviItemInMenuIfUserHavePrivilege(menu, CustomerSecurityQuestionsViewNaviItem, UserSessionUtility.checkUserHasPermission(CustomerSecurityQuestionsView.getAccess()) );
//        SecurityQuestionsNaviItem.setVisible(setParentNaviItemVisibility(menu, SecurityQuestionsNaviItem));
//    }
//

    // Samreen Koondhar: Added Duplicate Request Menu 30-12-2025
    private void makeDuplicateRequestMenuThroughEnum(NaviMenu menu) {

        EnumCaptions.ViewsEnum duplicateRequestListViewEnum = EnumCaptions.ViewsEnum.DuplicateRequestListView;

        NaviItem duplicateRequestListViewNaviItem = new NaviItem(
                duplicateRequestListViewEnum.getIcon(),
                getTranslation(duplicateRequestListViewEnum.getTitle()),
                duplicateRequestListViewEnum.getKey()
        );
        duplicateRequestListViewNaviItem.setVisible(false);

        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COPY);
        icon.setColor("var(--default-secondary-color)");

        NaviItem duplicateRequestParentNaviItem = new NaviItem(icon, getTranslation("main.DuplicateRequest"), null);

        duplicateRequestParentNaviItem.addSubItem(duplicateRequestListViewNaviItem);

        menu.add(duplicateRequestParentNaviItem);

        addNaviItemInMenuIfUserHavePrivilege(menu, duplicateRequestListViewNaviItem,
                UserSessionUtility.checkUserHasPermission(duplicateRequestListViewEnum.getAccess()));

        duplicateRequestParentNaviItem.setVisible(setParentNaviItemVisibility(menu, duplicateRequestParentNaviItem));
    }

	//MFahad Adding:
	private void makeRequestForCancellationMenuThroughEnum(NaviMenu menu) {

		EnumCaptions.ViewsEnum requestForCancellationListViewEnum = EnumCaptions.ViewsEnum.RequestForCancellationListView;

		NaviItem requestForCancellationListViewNaviItem = new NaviItem(
			requestForCancellationListViewEnum.getIcon(),
			getTranslation(requestForCancellationListViewEnum.getTitle()),
			requestForCancellationListViewEnum.getKey()
		);
		requestForCancellationListViewNaviItem.setVisible(false);

		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COPY);
		icon.setColor("var(--default-secondary-color)");

		NaviItem requestForCancellationParentNaviItem = new NaviItem(icon, getTranslation("main.RequestForCancellation"), null);

		requestForCancellationParentNaviItem.addSubItem(requestForCancellationListViewNaviItem);

		menu.add(requestForCancellationParentNaviItem);

		addNaviItemInMenuIfUserHavePrivilege(menu, requestForCancellationListViewNaviItem,
			UserSessionUtility.checkUserHasPermission(requestForCancellationListViewEnum.getAccess()));

		requestForCancellationParentNaviItem.setVisible(setParentNaviItemVisibility(menu, requestForCancellationParentNaviItem));
	}

    private void makeChannelMenuThroughEnum(NaviMenu menu){

//		EnumCaptions.ViewsEnum ChannelParamsListViewEnum = EnumCaptions.ViewsEnum.ChannelParamsListView;
//		NaviItem ChannelParamsNaviItem = new NaviItem(ChannelParamsListViewEnum.getIcon(), getTranslation(ChannelParamsListViewEnum.getTitle()), ChannelParamsListViewEnum.getKey());
//		ChannelParamsNaviItem.setVisible(false);

        ////// Removed  channel configuration login  from UI - Samreen Koondhar, 11-11-2025///////////
//        EnumCaptions.ViewsEnum ChannelConfigurationLoginListViewEnum = EnumCaptions.ViewsEnum.ChannelConfigurationLoginListView;
//        NaviItem ChannelConfigurationLoginListViewNaviItem = new NaviItem(ChannelConfigurationLoginListViewEnum.getIcon(), getTranslation(ChannelConfigurationLoginListViewEnum.getTitle()), ChannelConfigurationLoginListViewEnum.getKey());
//        ChannelConfigurationLoginListViewNaviItem.setVisible(false);

        EnumCaptions.ViewsEnum ChannelConfigurationListViewEnum = EnumCaptions.ViewsEnum.ChannelConfigurationListView;
        NaviItem ChannelConfigurationListViewNaviItem = new NaviItem(ChannelConfigurationListViewEnum.getIcon(), getTranslation(ChannelConfigurationListViewEnum.getTitle()), ChannelConfigurationListViewEnum.getKey());
        ChannelConfigurationListViewNaviItem.setVisible(false);

        ///// Making Parent NaviItem  /////

        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.STORAGE);
        icon.setColor("var(--default-secondary-color)");
        NaviItem ChannelNaviItem = new NaviItem(icon, getTranslation("main.ChannelConfiguration"), null);
        //ChannelNaviItem.addSubItem(ChannelParamsNaviItem);
        ChannelNaviItem.addSubItem(ChannelConfigurationListViewNaviItem);
        ////// Removed  channel configuration login  from UI - Samreen Koondhar, 11-11-2025///////////
//        ChannelNaviItem.addSubItem(ChannelConfigurationLoginListViewNaviItem);

        // Not using visibility method because NaviMenus internal operations are also done using that method
        menu.add(ChannelNaviItem);
        //addNaviItemInMenuIfUserHavePrivilege(menu, ChannelParamsNaviItem, UserSessionUtility.checkUserHasPermission(ChannelParamsListViewEnum.getAccess()) );
        addNaviItemInMenuIfUserHavePrivilege(menu, ChannelConfigurationListViewNaviItem, UserSessionUtility.checkUserHasPermission(ChannelConfigurationListViewEnum.getAccess()));
////// Removed  channel configuration login  from UI - Samreen Koondhar, 11-11-2025///////////
        //        addNaviItemInMenuIfUserHavePrivilege(menu, ChannelConfigurationLoginListViewNaviItem, UserSessionUtility.checkUserHasPermission(ChannelConfigurationLoginListViewEnum.getAccess()));
        ChannelNaviItem.setVisible(setParentNaviItemVisibility(menu, ChannelNaviItem));
    }


    private void makeMonitoringThroughEnum(NaviMenu menu){
        EnumCaptions.ViewsEnum TransactionLogListViewEnum = EnumCaptions.ViewsEnum.TransactionLogListView;
        NaviItem TransactionLogListViewNaviItem = new NaviItem(TransactionLogListViewEnum.getIcon(), getTranslation(TransactionLogListViewEnum.getTitle()), TransactionLogListViewEnum.getKey());
        TransactionLogListViewNaviItem.setVisible(false);

        EnumCaptions.ViewsEnum ActiveTransactionLogListViewEnum = EnumCaptions.ViewsEnum.ActiveTransactionLogListView;
        NaviItem ActiveTransactionLogListViewEnumNaviItem = new NaviItem(ActiveTransactionLogListViewEnum.getIcon(), getTranslation(ActiveTransactionLogListViewEnum.getTitle()), ActiveTransactionLogListViewEnum.getKey());
        ActiveTransactionLogListViewEnumNaviItem.setVisible(false);

        // ********* ComplianceLog item added here *********
        EnumCaptions.ViewsEnum ComplianceLogListViewEnum = EnumCaptions.ViewsEnum.ComplianceLogListView;
        NaviItem ComplianceLogListViewNaviItem = new NaviItem(ComplianceLogListViewEnum.getIcon(), getTranslation(ComplianceLogListViewEnum.getTitle()), ComplianceLogListViewEnum.getKey());
        ComplianceLogListViewNaviItem.setVisible(false);
        // **************************************************

        //Making Parent NaviItem
        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CLIPBOARD_TEXT);
        icon.setColor("var(--default-secondary-color)");
        NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Monitoring"), null);

        // Sub-items have been added
        CMSNaviItem.addSubItem(TransactionLogListViewNaviItem);
        CMSNaviItem.addSubItem(ActiveTransactionLogListViewEnumNaviItem);
        CMSNaviItem.addSubItem(ComplianceLogListViewNaviItem); // <-- New item added here

        //Not using visibility method because NaviMenus internal operations are also done using that method
        menu.add(CMSNaviItem);
        addNaviItemInMenuIfUserHavePrivilege(menu, TransactionLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(TransactionLogListViewEnum.getAccess()));
        addNaviItemInMenuIfUserHavePrivilege(menu, ActiveTransactionLogListViewEnumNaviItem, UserSessionUtility.checkUserHasPermission(ActiveTransactionLogListViewEnum.getAccess()) );

        // ********* Visibility check for ComplianceLog item added here *********
        addNaviItemInMenuIfUserHavePrivilege(menu, ComplianceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(ComplianceLogListViewEnum.getAccess()));
        // ************************************************************************

        CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
    }


    ///////////////////////// Fatima Added on 18/6/2025 - Start ////////////////////////

    private void makeConfigurationsThroughEnum(NaviMenu menu){
        EnumCaptions.ViewsEnum CustomerConfigListViewNavItemEnum = EnumCaptions.ViewsEnum.CustomerConfigurationListView;
        NaviItem CustomerConfigListViewNaviItem = new NaviItem(CustomerConfigListViewNavItemEnum.getIcon(), getTranslation(CustomerConfigListViewNavItemEnum.getTitle()), CustomerConfigListViewNavItemEnum.getKey());
        CustomerConfigListViewNaviItem.setVisible(false);

        EnumCaptions.ViewsEnum SessionConfigListViewNavItemEnum = EnumCaptions.ViewsEnum.SessionConfigurationListView;
        NaviItem SessionConfigListViewNaviItem = new NaviItem(SessionConfigListViewNavItemEnum.getIcon(), getTranslation(SessionConfigListViewNavItemEnum.getTitle()), SessionConfigListViewNavItemEnum.getKey());
        SessionConfigListViewNaviItem.setVisible(false);

// Removed Device Bind from UI - Samreen Koondhar, 26-09-2025

//        EnumCaptions.ViewsEnum CustDeviceBindConfigListViewNavItemEnum = EnumCaptions.ViewsEnum.CustDeviceBindConfigurationListView;
//        NaviItem CustDeviceBindConfigListViewNaviItem = new NaviItem(CustDeviceBindConfigListViewNavItemEnum.getIcon(), getTranslation(CustDeviceBindConfigListViewNavItemEnum.getTitle()), CustDeviceBindConfigListViewNavItemEnum.getKey());
//        CustDeviceBindConfigListViewNaviItem.setVisible(false);


        //Making Parent NaviItem
        Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CLIPBOARD_TEXT);
        icon.setColor("var(--default-secondary-color)");
        NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Configuration"), null);
        CMSNaviItem.addSubItem(CustomerConfigListViewNaviItem);
        CMSNaviItem.addSubItem(SessionConfigListViewNaviItem);
        // Removed Device Bind from UI - Samreen Koondhar, 26-09-2025
//        CMSNaviItem.addSubItem(CustDeviceBindConfigListViewNaviItem);

        //Not using visibility method because NaviMenus internal operations are also done using that method
        menu.add(CMSNaviItem);
        addNaviItemInMenuIfUserHavePrivilege(menu, CustomerConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(CustomerConfigListViewNavItemEnum.getAccess()));
        addNaviItemInMenuIfUserHavePrivilege(menu, SessionConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(SessionConfigListViewNavItemEnum.getAccess()) );

        // Removed Device Bind from UI - Samreen Koondhar, 26-09-2025
//        addNaviItemInMenuIfUserHavePrivilege(menu, CustDeviceBindConfigListViewNaviItem, UserSessionUtility.checkUserHasPermission(CustDeviceBindConfigListViewNavItemEnum.getAccess()) );
        CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
    }
    ///////////////////////// Fatima Added on 18/6/2025 - Start ////////////////////////


//	private void makeKYCMenuThroughEnum(NaviMenu menu){
//		EnumCaptions.ViewsEnum LiveKycMonitoringListViewEnum = EnumCaptions.ViewsEnum.LiveKycMonitoringListView;
//		NaviItem LiveKycMonitoringListViewNaviItem = new NaviItem(LiveKycMonitoringListViewEnum.getIcon(), getTranslation(LiveKycMonitoringListViewEnum.getTitle()), LiveKycMonitoringListViewEnum.getKey());
//		LiveKycMonitoringListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum KycMonitoringListViewEnum = EnumCaptions.ViewsEnum.KycMonitoringListView;
//		NaviItem KycMonitoringListViewNaviItem = new NaviItem(KycMonitoringListViewEnum.getIcon(), getTranslation(KycMonitoringListViewEnum.getTitle()), KycMonitoringListViewEnum.getKey());
//		KycMonitoringListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum KycNotificationConfigurationListViewEnum = EnumCaptions.ViewsEnum.KycNotificationConfigurationListView;
//		NaviItem KycNotificationConfigurationListViewNaviItem = new NaviItem(KycNotificationConfigurationListViewEnum.getIcon(), getTranslation(KycNotificationConfigurationListViewEnum.getTitle()), KycNotificationConfigurationListViewEnum.getKey());
//		KycNotificationConfigurationListViewNaviItem.setVisible(false);
//
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.USER_CHECK);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem KYCNaviItem = new NaviItem(icon, getTranslation("main.KYC"), null);
//		KYCNaviItem.addSubItem(LiveKycMonitoringListViewNaviItem);
//		KYCNaviItem.addSubItem(KycMonitoringListViewNaviItem);
//		KYCNaviItem.addSubItem(KycNotificationConfigurationListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(KYCNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, LiveKycMonitoringListViewNaviItem, UserSessionUtility.checkUserHasPermission(LiveKycMonitoringListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, KycMonitoringListViewNaviItem, UserSessionUtility.checkUserHasPermission(KycMonitoringListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, KycNotificationConfigurationListViewNaviItem, UserSessionUtility.checkUserHasPermission(KycNotificationConfigurationListViewEnum.getAccess()) );
//		KYCNaviItem.setVisible(setParentNaviItemVisibility(menu, KYCNaviItem));
//	}

//	private void makeMonitoringThroughEnum(NaviMenu menu){
//		EnumCaptions.ViewsEnum TransactionLogListViewEnum = EnumCaptions.ViewsEnum.TransactionLogListView;
//		NaviItem TransactionLogListViewNaviItem = new NaviItem(TransactionLogListViewEnum.getIcon(), getTranslation(TransactionLogListViewEnum.getTitle()), TransactionLogListViewEnum.getKey());
//		TransactionLogListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CLIPBOARD_TEXT);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Monitoring"), null);
//		CMSNaviItem.addSubItem(TransactionLogListViewNaviItem);
////		CMSNaviItem.addSubItem(WalletGeneralLedgerListViewNaviItem);
//
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(TransactionLogListViewEnum.getAccess()) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}

//	private void makeCustomerWalletMenuThroughEnum(NaviMenu menu){
//		EnumCaptions.ViewsEnum CMSWalletBalanceLogListViewEnum = EnumCaptions.ViewsEnum.CMSWalletBalanceLogListView;
//		NaviItem CMSWalletBalanceLogListViewNaviItem = new NaviItem(CMSWalletBalanceLogListViewEnum.getIcon(), getTranslation(CMSWalletBalanceLogListViewEnum.getTitle()), CMSWalletBalanceLogListViewEnum.getKey());
//		CMSWalletBalanceLogListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.WALLET);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem WalletNaviItem = new NaviItem(icon, getTranslation("main.CustomerWallet"), null);
//		WalletNaviItem.addSubItem(CMSWalletBalanceLogListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(WalletNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSWalletBalanceLogListViewEnum.getAccess()) );
//		WalletNaviItem.setVisible(setParentNaviItemVisibility(menu, WalletNaviItem));
//	}
//
//	private void makeBusinessWalletsMenuThroughEnum(NaviMenu menu){
//		EnumCaptions.ViewsEnum CMSBusinessEntityListViewEnum = EnumCaptions.ViewsEnum.CMSBusinessEntityListView;
//		NaviItem CMSBusinessEntityListViewNaviItem = new NaviItem(CMSBusinessEntityListViewEnum.getIcon(), getTranslation(CMSBusinessEntityListViewEnum.getTitle()), CMSBusinessEntityListViewEnum.getKey());
//		CMSBusinessEntityListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum CMSBusinessWalletListViewEnum = EnumCaptions.ViewsEnum.CMSBusinessWalletListView;
//		NaviItem CMSBusinessWalletListViewNaviItem = new NaviItem(CMSBusinessWalletListViewEnum.getIcon(), getTranslation(CMSBusinessWalletListViewEnum.getTitle()), CMSBusinessWalletListViewEnum.getKey());
//		CMSBusinessWalletListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum CMSBusinessWalletBalanceLogListViewEnum = EnumCaptions.ViewsEnum.CMSBusinessWalletBalanceLogListView;
//		NaviItem CMSBusinessWalletBalanceLogListViewNaviItem = new NaviItem(CMSBusinessWalletBalanceLogListViewEnum.getIcon(), getTranslation(CMSBusinessWalletBalanceLogListViewEnum.getTitle()), CMSBusinessWalletBalanceLogListViewEnum.getKey());
//		CMSBusinessWalletBalanceLogListViewNaviItem.setVisible(false);
//
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CREDIT_CARD);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.BusinessWallets"), null);
//		CMSNaviItem.addSubItem(CMSBusinessEntityListViewNaviItem);
//		CMSNaviItem.addSubItem(CMSBusinessWalletListViewNaviItem);
//		CMSNaviItem.addSubItem(CMSBusinessWalletBalanceLogListViewNaviItem);
//
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessEntityListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSBusinessEntityListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessWalletListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSBusinessWalletListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSBusinessWalletBalanceLogListViewEnum.getAccess()) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}
//
//	private void makeElectronicMoneyInstitutionMenuThroughEnum(NaviMenu menu){
//		EnumCaptions.ViewsEnum CMSEMIWalletListViewEnum = EnumCaptions.ViewsEnum.CMSEMIWalletListView;
//		NaviItem CMSEMIWalletListViewNaviItem = new NaviItem(CMSEMIWalletListViewEnum.getIcon(), getTranslation(CMSEMIWalletListViewEnum.getTitle()), CMSEMIWalletListViewEnum.getKey());
//		CMSEMIWalletListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum CMSEMIWalletBalanceLogListViewEnum = EnumCaptions.ViewsEnum.CMSEMIWalletBalanceLogListView;
//		NaviItem CMSEMIWalletBalanceLogListViewNaviItem = new NaviItem(CMSEMIWalletBalanceLogListViewEnum.getIcon(), getTranslation(CMSEMIWalletBalanceLogListViewEnum.getTitle()), CMSEMIWalletBalanceLogListViewEnum.getKey());
//		CMSEMIWalletBalanceLogListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.ElectronicMoneyInstitution"), null);
//		CMSNaviItem.addSubItem(CMSEMIWalletListViewNaviItem);
//		CMSNaviItem.addSubItem(CMSEMIWalletBalanceLogListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIWalletListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSEMIWalletListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSEMIWalletBalanceLogListViewEnum.getAccess()) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}
//
//	private void makeEMISettlementMenuThroughEnum(NaviMenu menu){
//		EnumCaptions.ViewsEnum EMIAccountCollectionListViewEnum = EnumCaptions.ViewsEnum.EMIAccountCollectionListView;
//		NaviItem EMIAccountCollectionListViewNaviItem = new NaviItem(EMIAccountCollectionListViewEnum.getIcon(), getTranslation(EMIAccountCollectionListViewEnum.getTitle()), EMIAccountCollectionListViewEnum.getKey());
//		EMIAccountCollectionListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum EMIAccountCollectionBalanceLogListViewEnum = EnumCaptions.ViewsEnum.EMIAccountCollectionBalanceLogListView;
//		NaviItem EMIAccountCollectionBalanceLogListViewNaviItem = new NaviItem(EMIAccountCollectionBalanceLogListViewEnum.getIcon(), getTranslation(EMIAccountCollectionBalanceLogListViewEnum.getTitle()), EMIAccountCollectionBalanceLogListViewEnum.getKey());
//		EMIAccountCollectionBalanceLogListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum WalletGeneralLedgerListViewEnum = EnumCaptions.ViewsEnum.WalletGeneralLedgerListView;
//		NaviItem WalletGeneralLedgerListViewNaviItem = new NaviItem(WalletGeneralLedgerListViewEnum.getIcon(), getTranslation(WalletGeneralLedgerListViewEnum.getTitle()), WalletGeneralLedgerListViewEnum.getKey());
//		WalletGeneralLedgerListViewNaviItem.setVisible(false);
//
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem ParentNaviItem = new NaviItem(icon, getTranslation("main.EMISettlement"), null);
//		ParentNaviItem.addSubItem(EMIAccountCollectionListViewNaviItem);
//		ParentNaviItem.addSubItem(EMIAccountCollectionBalanceLogListViewNaviItem);
//		ParentNaviItem.addSubItem(WalletGeneralLedgerListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(ParentNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, EMIAccountCollectionListViewNaviItem, UserSessionUtility.checkUserHasPermission(EMIAccountCollectionListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, EMIAccountCollectionBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(EMIAccountCollectionBalanceLogListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, WalletGeneralLedgerListViewNaviItem, UserSessionUtility.checkUserHasPermission(WalletGeneralLedgerListViewEnum.getAccess()) );
//		ParentNaviItem.setVisible(setParentNaviItemVisibility(menu, ParentNaviItem));
//	}
//
//	private void makeProductMenuThroughEnum(NaviMenu menu){
//		EnumCaptions.ViewsEnum CMSWalletProductListViewEnum = EnumCaptions.ViewsEnum.CMSWalletProductListView;
//		NaviItem CMSWalletProductListViewNaviItem = new NaviItem(CMSWalletProductListViewEnum.getIcon(), getTranslation(CMSWalletProductListViewEnum.getTitle()), CMSWalletProductListViewEnum.getKey());
//		CMSWalletProductListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COGS);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Product"), null);
//		CMSNaviItem.addSubItem(CMSWalletProductListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSWalletProductListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSWalletProductListViewEnum.getAccess()) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}
//
//	private void makeChargebackThroughEnum(NaviMenu menu){
//		EnumCaptions.ViewsEnum TransactionChargeBackMakerListViewEnum = EnumCaptions.ViewsEnum.TransactionChargeBackMakerListView;
//		NaviItem TransactionChargeBackMakerListViewNaviItem = new NaviItem(TransactionChargeBackMakerListViewEnum.getIcon(), getTranslation(TransactionChargeBackMakerListViewEnum.getTitle()), TransactionChargeBackMakerListViewEnum.getKey());
//		TransactionChargeBackMakerListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum TransactionChargeBackCheckerListViewEnum = EnumCaptions.ViewsEnum.TransactionChargeBackCheckerListView;
//		NaviItem TransactionChargeBackCheckerListViewNaviItem = new NaviItem(TransactionChargeBackCheckerListViewEnum.getIcon(), getTranslation(TransactionChargeBackCheckerListViewEnum.getTitle()), TransactionChargeBackCheckerListViewEnum.getKey());
//		TransactionChargeBackCheckerListViewNaviItem.setVisible(false);
//
//		EnumCaptions.ViewsEnum TransactionChargeBackHistoryListViewEnum = EnumCaptions.ViewsEnum.TransactionChargeBackHistoryListView;
//		NaviItem TransactionChargeBackHistoryListViewNaviItem = new NaviItem(TransactionChargeBackHistoryListViewEnum.getIcon(), getTranslation(TransactionChargeBackHistoryListViewEnum.getTitle()), TransactionChargeBackHistoryListViewEnum.getKey());
//		TransactionChargeBackHistoryListViewNaviItem.setVisible(false);
//
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COIN_PILES);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Chargeback"), null);
//		CMSNaviItem.addSubItem(TransactionChargeBackMakerListViewNaviItem);
//		CMSNaviItem.addSubItem(TransactionChargeBackCheckerListViewNaviItem);
//		CMSNaviItem.addSubItem(TransactionChargeBackHistoryListViewNaviItem);
//
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackMakerListViewNaviItem, UserSessionUtility.checkUserHasPermission(TransactionChargeBackMakerListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackCheckerListViewNaviItem, UserSessionUtility.checkUserHasPermission(TransactionChargeBackCheckerListViewEnum.getAccess()) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackHistoryListViewNaviItem, UserSessionUtility.checkUserHasPermission(TransactionChargeBackHistoryListViewEnum.getAccess()) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}
//
//	private void makeCRMThroughEnum(NaviMenu menu){
//		EnumCaptions.ViewsEnum CMSCustomerListViewEnum = EnumCaptions.ViewsEnum.CMSCustomerListView;
//		NaviItem CMSCustomerListViewNaviItem = new NaviItem(CMSCustomerListViewEnum.getIcon(), getTranslation(CMSCustomerListViewEnum.getTitle()), CMSCustomerListViewEnum.getKey());
//		CMSCustomerListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.GROUP);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.CRM"), null);
//		CMSNaviItem.addSubItem(CMSCustomerListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSCustomerListViewNaviItem, UserSessionUtility.checkUserHasPermission(CMSCustomerListViewEnum.getAccess()) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Initialise the navigation items.
     */
    private void initNaviItems() {
        NaviMenu menu = naviDrawer.getMenu();
        menu.addNaviItem(VaadinIcon.HOME, getTranslation("main.HomePage"), Home.class);

//		NaviItem repSchedulerDefinitionViewNaviItem = new NaviItem(VaadinIcon.USER, "Report Scheduler", repSchedulerDefinitionView.class);
//		repSchedulerDefinitionViewNaviItem.setVisible(UserSessionUtility.checkUserHasPermission(Access.REP_SCHEDULER_DEFINITION_LIST));
//		menu.add(repSchedulerDefinitionViewNaviItem);

//		makeKYCMenu(menu);
//		makeMonitoring(menu);
//		makeCustomerWalletMenu(menu);
//		makeBusinessWalletsMenu(menu);
//		makeElectronicMoneyInstitutionMenu(menu);
//		makeEMISettlementMenu(menu);
//		makeProductMenu(menu);
//		makeChargeback(menu);
//		makeCRM(menu);

//		NaviItem TaxListViewNaviItem = new NaviItem(VaadinIcon.TAXI, getTranslation("main.Tax"), TaxListView.class);
//		addNaviItemInMenuIfUserHavePrivilege(menu, TaxListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TAX_LIST));
//
//		NaviItem TransactionChargesListViewNaviItem = new NaviItem(VaadinIcon.BOOK_DOLLAR, getTranslation("main.TransactionCharges"), TransactionChargesListView.class);
//		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargesListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_CHARGES_LIST));
    }


	/*
		Steps: 	1. Make (A) Navi Item For The View
				2. If this view is a sub item then Add this Navi Item(A) in the parent Navi Item
				3. Add the new Navi Item (A) in the menu with its privilege Access value
	*/

//	private void makeKYCMenu(NaviMenu menu){
//		NaviItem LiveKycMonitoringListViewNaviItem = new NaviItem(VaadinIcon.STAR, getTranslation("main.LiveKYCMonitoring"), LiveKycMonitoringListView.class);
//		LiveKycMonitoringListViewNaviItem.setVisible(false);
//
//		NaviItem KycMonitoringListViewNaviItem = new NaviItem(VaadinIcon.STAR_O, getTranslation("main.KYCMonitoring"), KycMonitoringListView.class);
//		KycMonitoringListViewNaviItem.setVisible(false);
//
//		NaviItem KycNotificationConfigurationListViewNaviItem = new NaviItem(VaadinIcon.FILE, getTranslation("main.CMSCustomerNotificationConfiguration"), KycNotificationConfigurationListView.class);
//		KycNotificationConfigurationListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.USER_CHECK);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem KYCNaviItem = new NaviItem(icon, getTranslation("main.KYC"), null);
//		KYCNaviItem.addSubItem(LiveKycMonitoringListViewNaviItem);
//		KYCNaviItem.addSubItem(KycMonitoringListViewNaviItem);
//		KYCNaviItem.addSubItem(KycNotificationConfigurationListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(KYCNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, LiveKycMonitoringListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_LIVE_KYC_MONITORING_LIST) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, KycMonitoringListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_KYC_MONITORING_LIST) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, KycNotificationConfigurationListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_KYC_NOTIFICATION_CONF_LIST) );
//		KYCNaviItem.setVisible(setParentNaviItemVisibility(menu, KYCNaviItem));
//
////		Works
////		addNaviItemInMenuIfUserHavePrivilege(menu, KYCNaviItem,
////				UserSessionUtility.checkUserHasPermission(Access.VDN_LIVE_KYC_MONITORING_LIST)
////				|| UserSessionUtility.checkUserHasPermission(Access.VDN_KYC_MONITORING_LIST)
////				|| UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_KYC_NOTIFICATION_CONF_LIST)
////		);
//
//	}

//	private void makeCustomerWalletMenu(NaviMenu menu){
//
//
////		NaviItem WalletEODBalanceListViewNaviItem = new NaviItem(VaadinIcon.SCALE_UNBALANCE, getTranslation("main.WalletEODBalance"), WalletEODBalanceListView.class);
////		WalletEODBalanceListViewNaviItem.setVisible(false);
//
//		NaviItem CMSWalletBalanceLogListViewNaviItem = new NaviItem(VaadinIcon.NOTEBOOK, getTranslation("main.CMSWalletBalanceLog"), CMSWalletBalanceLogListView.class);
//		CMSWalletBalanceLogListViewNaviItem.setVisible(false);
//
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.WALLET);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem WalletNaviItem = new NaviItem(icon, getTranslation("main.CustomerWallet"), null);
////		WalletNaviItem.addSubItem(WalletEODBalanceListViewNaviItem);
//		WalletNaviItem.addSubItem(CMSWalletBalanceLogListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(WalletNaviItem);
////		addNaviItemInMenuIfUserHavePrivilege(menu, WalletEODBalanceListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_WALLET_EOD_BALANCE_LIST) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_WALLET_BALANCE_LOG_LIST) );
//		WalletNaviItem.setVisible(setParentNaviItemVisibility(menu, WalletNaviItem));
//	}
//
//	private void makeProductMenu(NaviMenu menu){
//		NaviItem CMProductListViewNaviItem = new NaviItem(VaadinIcon.BOOKMARK, getTranslation("main.ProductManager"), CMSWalletProductListView.class);
//		CMProductListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COGS);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Product"), null);
//		CMSNaviItem.addSubItem(CMProductListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMProductListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_WALLET_PRODUCT_LIST) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}
//
//	private void makeBusinessWalletsMenu(NaviMenu menu){
//		NaviItem CMSBusinessEntityListViewNaviItem = new NaviItem(VaadinIcon.SUITCASE, getTranslation("main.CMSBusinessEntity"), CMSBusinessEntityListView.class);
//		CMSBusinessEntityListViewNaviItem.setVisible(false);
//
//		NaviItem CMSBusinessWalletListViewNaviItem = new NaviItem(VaadinIcon.WALLET, getTranslation("main.CMSBusinessWallet"), CMSBusinessWalletListView.class);
//		CMSBusinessWalletListViewNaviItem.setVisible(false);
//
//		NaviItem CMSBusinessWalletBalanceLogListViewNaviItem = new NaviItem(VaadinIcon.NOTEBOOK, getTranslation("main.CMSBusinessWalletBalanceLog"), CMSBusinessWalletBalanceLogListView.class);
//		CMSBusinessWalletBalanceLogListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CREDIT_CARD);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.BusinessWallets"), null);
//		CMSNaviItem.addSubItem(CMSBusinessEntityListViewNaviItem);
//		CMSNaviItem.addSubItem(CMSBusinessWalletListViewNaviItem);
//		CMSNaviItem.addSubItem(CMSBusinessWalletBalanceLogListViewNaviItem);
//
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessEntityListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_BUSINESS_ENTITY_LIST) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessWalletListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_BUSINESS_WALLET_LIST) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSBusinessWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_BUSINESS_WALLET_BALANCE_LOG_LIST) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}
//
//	private void makeElectronicMoneyInstitutionMenu(NaviMenu menu){
//		NaviItem CMSEMIWalletListViewNaviItem = new NaviItem(VaadinIcon.WALLET, getTranslation("main.CMSEMIWallet"), CMSEMIWalletListView.class);
//		CMSEMIWalletListViewNaviItem.setVisible(false);
//
//		NaviItem CMSEMIWalletBalanceLogListViewNaviItem = new NaviItem(VaadinIcon.NOTEBOOK, getTranslation("main.CMSEMIWalletBalanceLog"), CMSEMIWalletBalanceLogListView.class);
//		CMSEMIWalletBalanceLogListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.ElectronicMoneyInstitution"), null);
//		CMSNaviItem.addSubItem(CMSEMIWalletListViewNaviItem);
//		CMSNaviItem.addSubItem(CMSEMIWalletBalanceLogListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIWalletListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_EMI_WALLET_LIST) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIWalletBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_EMI_WALLET_BALANCE_LOG_LIST) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}
//
//	private void makeEMISettlementMenu(NaviMenu menu){
//
//		NaviItem CMSEMIAccountCollectionListViewNaviItem = new NaviItem(VaadinIcon.USER_CARD, getTranslation("main.EMIAccountCollection"), EMIAccountCollectionListView.class);
//		CMSEMIAccountCollectionListViewNaviItem.setVisible(false);
//
//		NaviItem CMSEMIAccountCollectionBalanceLogListViewNaviItem = new NaviItem(VaadinIcon.USER_CARD, getTranslation("main.EMIAccountCollectionBalanceLog"), EMIAccountCollectionBalanceLogListView.class);
//		CMSEMIAccountCollectionBalanceLogListViewNaviItem.setVisible(false);
//
//		NaviItem WalletGeneralLedgerListViewNaviItem = new NaviItem(VaadinIcon.MONEY_EXCHANGE, getTranslation("main.WalletGeneralLedger"), WalletGeneralLedgerListView.class);
//		WalletGeneralLedgerListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem ParentNaviItem = new NaviItem(icon, getTranslation("main.EMISettlement"), null);
//		ParentNaviItem.addSubItem(CMSEMIAccountCollectionListViewNaviItem);
//		ParentNaviItem.addSubItem(CMSEMIAccountCollectionBalanceLogListViewNaviItem);
//		ParentNaviItem.addSubItem(WalletGeneralLedgerListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(ParentNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIAccountCollectionListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_EMI_ACCOUNT_COLLECTION_LIST) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSEMIAccountCollectionBalanceLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_EMI_ACCOUNT_COLLECTION_BALANCE_LOG_LIST) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, WalletGeneralLedgerListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_WALLET_GENERAL_LEDGER_LIST) );
//		ParentNaviItem.setVisible(setParentNaviItemVisibility(menu, ParentNaviItem));
//	}
//
//	private void makeChargeback(NaviMenu menu){
//		NaviItem TransactionChargeBackListViewNaviItem = new NaviItem(VaadinIcon.BOOK_DOLLAR, getTranslation("main.TransactionChargebackMaker"), TransactionChargeBackMakerListView.class);
//		TransactionChargeBackListViewNaviItem.setVisible(false);
//
//		NaviItem TransactionChargeBackCheckerListViewNaviItem = new NaviItem(VaadinIcon.USER_CHECK, getTranslation("main.TransactionChargebackChecker"), TransactionChargeBackCheckerListView.class);
//		TransactionChargeBackCheckerListViewNaviItem.setVisible(false);
//
//		NaviItem TransactionChargeBackHistoryListViewNaviItem = new NaviItem(VaadinIcon.NOTEBOOK, getTranslation("main.TransactionChargeBackHistory"), TransactionChargeBackHistoryListView.class);
//		TransactionChargeBackHistoryListViewNaviItem.setVisible(false);
//
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.COIN_PILES);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Chargeback"), null);
//		CMSNaviItem.addSubItem(TransactionChargeBackListViewNaviItem);
//		CMSNaviItem.addSubItem(TransactionChargeBackCheckerListViewNaviItem);
//		CMSNaviItem.addSubItem(TransactionChargeBackHistoryListViewNaviItem);
//
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_CHARGEBACK_MAKER_LIST) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackCheckerListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_CHARGEBACK_CHECKER_LIST) );
//		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionChargeBackHistoryListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_CHARGEBACK_HISTORY_LIST) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}
//
//	private void makeCRM(NaviMenu menu){
//		NaviItem CMSCustomerListViewNaviItem = new NaviItem(VaadinIcon.USER_CARD, getTranslation("main.CRM"), CMSCustomerListView.class);
//		CMSCustomerListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.GROUP);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.CRM"), null);
//		CMSNaviItem.addSubItem(CMSCustomerListViewNaviItem);
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, CMSCustomerListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_CMS_CUSTOMER_LIST) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}
//
//	private void makeMonitoring(NaviMenu menu){
//		NaviItem TransactionLogListViewNaviItem = new NaviItem(VaadinIcon.BOOK, getTranslation("main.TransactionLog"), TransactionLogListView.class);
//		TransactionLogListViewNaviItem.setVisible(false);
//
////		NaviItem WalletGeneralLedgerListViewNaviItem = new NaviItem(VaadinIcon.MONEY_EXCHANGE, getTranslation("main.WalletGeneralLedger"), WalletGeneralLedgerListView.class);
////		WalletGeneralLedgerListViewNaviItem.setVisible(false);
//
//		//Making Parent NaviItem
//		Icon icon = UIUtils.createTertiaryIcon(VaadinIcon.CLIPBOARD_TEXT);
//		icon.setColor("var(--default-secondary-color)");
//		NaviItem CMSNaviItem = new NaviItem(icon, getTranslation("main.Monitoring"), null);
//		CMSNaviItem.addSubItem(TransactionLogListViewNaviItem);
////		CMSNaviItem.addSubItem(WalletGeneralLedgerListViewNaviItem);
//
//
//		//Not using visibility method because NaviMenus internal operations are also done using that method
//		menu.add(CMSNaviItem);
//		addNaviItemInMenuIfUserHavePrivilege(menu, TransactionLogListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_TRANSACTION_LOG_LIST) );
////		addNaviItemInMenuIfUserHavePrivilege(menu, WalletGeneralLedgerListViewNaviItem, UserSessionUtility.checkUserHasPermission(Access.VDN_WALLET_GENERAL_LEDGER_LIST) );
//		CMSNaviItem.setVisible(setParentNaviItemVisibility(menu, CMSNaviItem));
//	}


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


    private void addNaviItemInMenuIfUserHavePrivilege(NaviMenu menu, NaviItem naviItem, Boolean hasPermission) {
        if (hasPermission) {
            menu.add(naviItem);
        }
    }

    private Boolean setParentNaviItemVisibility(NaviMenu naviMenu, NaviItem parentNaviItem) {
        for (NaviItem childNaviItem : parentNaviItem.getSubItems()) {
            if (naviMenu.getNaviItems().contains(childNaviItem)) {
                return true;
            }
        }
        return false;
    }
}
