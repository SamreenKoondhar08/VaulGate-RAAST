package com.gmail.moeez.spring.ui.components.navigation.bar;

import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.ui.components.logout.LogoutComponent;
import com.gmail.moeez.spring.ui.components.navigation.drawer.BrandExpression;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.navigation.tab.NaviTab;
import com.gmail.moeez.spring.ui.components.navigation.tab.NaviTabs;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.OldViews.MyProfile;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.contextmenu.SubMenu;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.server.InputStreamFactory;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.shared.Registration;
import com.vaadin.flow.spring.SpringVaadinSession;
import javassist.bytecode.stackmap.TypeData;

import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Locale;

import static java.util.Locale.ENGLISH;
import static java.util.Locale.FRENCH;

//@PreserveOnRefresh
@CssImport("./styles/components/app-bar.css")
public class AppBar extends FlexBoxLayout implements KeyNotifier {

    private String IMG_PATH = "/images/";
	private String CLASS_NAME = "app-bar";

	private FlexBoxLayout container;

	private BrandExpression brand;
	private Button menuIcon;
	private Button contextIcon;

	private H4 title;
	private FlexBoxLayout actionItems;
	private Image avatar;

	private Icon avatarIcon;

	private FlexBoxLayout tabContainer;
	private NaviTabs tabs;
	private ArrayList<Registration> tabSelectionListeners;
	private Button addTab;

	private TextField search;
	private Registration searchRegistration;

	private Label languageLabel;

//	@Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;

	public AppBar( String title, NaviTab... tabs) {
		setClassName(CLASS_NAME);

		initHeader();

		initMenuIcon();
		initContextIcon();
		initTitle(title);
		initSearch();

		initLanguage();

		initAvatar();
		initActionItems();
		initContainer();
		initTabs(tabs);
	}

	public AppBar(H4 title, Component... components) {
		super(components);
		this.title = title;
	}

	public AppBar(GeneralUserManagementImplementation generalUserManagementImplementation) {
        this.generalUserManagementImplementation = generalUserManagementImplementation;
    }

    public enum NaviMode {
		MENU, CONTEXTUAL
	}

	public AppBar(GeneralUserManagementImplementation generalUserManagementImplementation, String title, NaviTab... tabs) {
        this.generalUserManagementImplementation = generalUserManagementImplementation;

        setClassName(CLASS_NAME);
		initHeader();

		initMenuIcon();
		initContextIcon();


		initTitle(title);
		initSearch();

		initLanguage();

		initAvatar();
		initActionItems();
		initContainer();
		initTabs(tabs);
	}

	private void initHeader() {
		brand = new BrandExpression(getTranslation("main.ProjectName"));
//		mainContent.add(brand);
	}

	public void setNaviMode(NaviMode mode) {
		if (mode.equals(NaviMode.MENU)) {
			menuIcon.setVisible(true);
			contextIcon.setVisible(false);
		} else {
			menuIcon.setVisible(false);
			contextIcon.setVisible(true);
		}
	}

	private void initMenuIcon() {
		menuIcon = UIUtils.createTertiaryInlineButton(VaadinIcon.MENU);
		menuIcon.addClassName(CLASS_NAME + "__navi-icon");
		menuIcon.addClassName("custom-appBar-button");

		menuIcon.addClickListener(e -> MainLayout.get().getNaviDrawer().toggle());
		UIUtils.setAriaLabel("Menu", menuIcon);
		UIUtils.setLineHeight("1", menuIcon);
	}

	private void initContextIcon() {
		contextIcon = UIUtils
				.createTertiaryInlineButton(VaadinIcon.ARROW_LEFT);
		contextIcon.addClassNames(CLASS_NAME + "__context-icon");
		contextIcon.setVisible(false);
		UIUtils.setAriaLabel("Back", contextIcon);
		UIUtils.setLineHeight("1", contextIcon);
	}

	private void initTitle(String title) {
		this.title = new H4(title);
		this.title.setClassName(CLASS_NAME + "__title");
	}

	private void initSearch() {
		search = new TextField();
		search.setPlaceholder("Utility");
		search.setPrefixComponent(new Icon(VaadinIcon.SEARCH));
		search.setVisible(false);
	}

	private void initAvatar() {
		avatar = new Image();
		avatar.setClassName(CLASS_NAME + "__avatar");
//		avatar.setSrc(IMG_PATH + "logos/illico_cash.png");
		avatar.setSrc(IMG_PATH + "logos/vslogo.png");
//		avatar.setAlt("User");
//		avatar = ((userProfile)(VaadinServletService.getCurrentServletRequest().getSession().getAttribute("userProfile"))).getProfilePicture();


////		Image profilePicture = convertToImage(	Base64.getDecoder().decode(	((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getProfilePictureBase64()	)	);
//		Image profilePicture = convertToImage(	Base64.getDecoder().decode(	((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getProfilePictureBase64()	)	);
////		avatar = ((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getProfilePicture();

//		avatar = MainLayout.profilePicture;
//		avatar = (Image)(convertToImage(	Base64.getDecoder().decode(	((userProfile)(SpringVaadinSession.getCurrent().getAttribute("userProfile"))).getProfilePictureBase64()	)));
//		avatar.setAlt("User menu");
//		avatar.setClassName(CLASS_NAME + "__avatar");


//		avatarIcon = new Icon(VaadinIcon.USER);


		ContextMenu contextMenu = new ContextMenu(avatar);
//		ContextMenu contextMenu = new ContextMenu(avatarIcon);
		contextMenu.setOpenOnClick(true);

//		contextMenu.addItem("Settings",
//				e -> Notification.show("Not implemented yet.", 3000,
//						Notification.Position.BOTTOM_CENTER));

//		contextMenu.addItem("Log Out",
//				e -> Notification.show("Not implemented yet.", 3000,
//						Notification.Position.BOTTOM_CENTER));

//		Working Log Out
//		contextMenu.addItem("Log Out",
//				e -> {
//					VaadinSession.getCurrent().getSession().invalidate();
//					UI.getCurrent().getPage().executeJavaScript("window.location.href=''");
////					UI.getCurrent().getPage().executeJs("window.location.href=''");
//				});



		contextMenu.addItem(getTranslation("main.MyProfile"), e ->{
			UI.getCurrent().navigate(MyProfile.class);
//			add(new LogoutComponent());
		});

		contextMenu.addItem(getTranslation("main.LogOut"), e ->{
			add(new LogoutComponent(this.generalUserManagementImplementation));
		});



	}

	private void initLanguage() {

     languageLabel = new Label("French");

//		languageLabel = new Label("English");

		if((((Locale)SpringVaadinSession.getCurrent().getAttribute("language")))!=null &&

				!((((Locale)SpringVaadinSession.getCurrent().getAttribute("language"))).equals(""))){



			if(((Locale)SpringVaadinSession.getCurrent().getAttribute("language")).equals(ENGLISH)){

				languageLabel.setText("English");

			}



			if(((Locale)SpringVaadinSession.getCurrent().getAttribute("language")).equals(FRENCH)){

				languageLabel.setText("French");

			}



		}





		ContextMenu contextMenu = new ContextMenu(languageLabel);

		contextMenu.setOpenOnClick(true);



//     ContextMenu contextMenu = new ContextMenu(avatar);



		final MenuItem French = contextMenu.addItem("French", e -> {

			SpringVaadinSession.getCurrent().setAttribute("language",FRENCH);

			UI.getCurrent().getPage().reload();

		});



		final MenuItem English = contextMenu.addItem("English", e -> {

			SpringVaadinSession.getCurrent().setAttribute("language",ENGLISH);

			UI.getCurrent().getPage().reload();

		});



		if(languageLabel.getText().equals("English")) {

			English.setCheckable(true);

			English.setChecked(true);

		}

		else if (languageLabel.getText().equals("French")) {

			French.setCheckable(true);

			French.setChecked(true);

		}


//		contextMenu.addItem("German", e ->{
//			SpringVaadinSession.getCurrent().setAttribute("language",GERMAN);
//			UI.getCurrent().getPage().reload();
//		});


	}

	private void initActionItems() {
		actionItems = new FlexBoxLayout();
		actionItems.addClassName(CLASS_NAME + "__action-items");
		actionItems.setVisible(false);
	}

	private void initContainer() {
		container = new FlexBoxLayout(menuIcon, contextIcon, this.title, search,
				actionItems, languageLabel, avatar);
//				actionItems, avatarIcon);
		container.addClassName(CLASS_NAME + "__container");
		container.setAlignItems(FlexComponent.Alignment.CENTER);
		container.setFlexGrow(1, search);


//		if(((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getPrimaryColor() != null && !((userProfile)(VaadinSession.getCurrent().getAttribute("userProfile"))).getPrimaryColor().equals("")) {
//			container.setBackgroundColor(((userProfile) (VaadinSession.getCurrent().getAttribute("userProfile"))).getPrimaryColor());
////		container.setBackgroundColor(((userProfile)(VaadinServletService.getCurrentServletRequest().getSession().getAttribute("userProfile"))).getSecondaryColor());
//		}
		add(container);
	}

	private void initTabs(NaviTab... tabs) {
		addTab = UIUtils.createSmallButton(VaadinIcon.PLUS);
		addTab.addClickListener(e -> this.tabs
				.setSelectedTab(addClosableNaviTab("New Tab", Home.class)));
		addTab.setVisible(false);

		this.tabs = tabs.length > 0 ? new NaviTabs(tabs) : new NaviTabs();
		this.tabs.setClassName(CLASS_NAME + "__tabs");
		this.tabs.setVisible(false);

		for (NaviTab tab : tabs) {
			configureTab(tab);
		}

		this.tabSelectionListeners = new ArrayList<>();

		tabContainer = new FlexBoxLayout(this.tabs, addTab);
		tabContainer.addClassName(CLASS_NAME + "__tab-container");
		tabContainer.setAlignItems(FlexComponent.Alignment.CENTER);
		add(tabContainer);
	}

	/* === MENU ICON === */

	public Button getMenuIcon() {
		return menuIcon;
	}

	/* === CONTEXT ICON === */

	public Button getContextIcon() {
		return contextIcon;
	}

	public void setContextIcon(Icon icon) {
		contextIcon.setIcon(icon);
	}

	/* === TITLE === */

	public String getTitle() {
		return this.title.getText();
	}

	public void setTitle(String title) {
		this.title.setText(title);
	}

	/* === ACTION ITEMS === */

	public Component addActionItem(Component component) {
		actionItems.add(component);
		updateActionItemsVisibility();
		return component;
	}

	public Button addActionItem(VaadinIcon icon) {
		Button button = UIUtils.createButton(icon, ButtonVariant.LUMO_SMALL,
				ButtonVariant.LUMO_TERTIARY);
		addActionItem(button);
		return button;
	}

	public void removeAllActionItems() {
		actionItems.removeAll();
		updateActionItemsVisibility();
	}

	/* === AVATAR == */

//	public Image getAvatar() {
//		return avatar;
//	}

		public Icon getAvatar() {
		return avatarIcon;
	}

	/* === TABS === */

	public void centerTabs() {
		tabs.addClassName(LumoStyles.Margin.Horizontal.AUTO);
	}

	private void configureTab(Tab tab) {
		tab.addClassName(CLASS_NAME + "__tab");
		tab.addClassName("app-app-bar__text_custom2");

		updateTabsVisibility();
	}

	public Tab addTab(String text) {
		Tab tab = tabs.addTab(text);
		configureTab(tab);
		return tab;
	}

	public Tab addTab(String text,
                      Class<? extends Component> navigationTarget) {
		Tab tab = tabs.addTab(text, navigationTarget);
		configureTab(tab);
		return tab;
	}

	public Tab addClosableNaviTab(String text,
                                  Class<? extends Component> navigationTarget) {
		Tab tab = tabs.addClosableTab(text, navigationTarget);
		configureTab(tab);
		return tab;
	}

	public Tab getSelectedTab() {
		return tabs.getSelectedTab();
	}

	public void setSelectedTab(Tab selectedTab) {
		tabs.setSelectedTab(selectedTab);
	}

	public void updateSelectedTab(String text,
	                              Class<? extends Component> navigationTarget) {
		tabs.updateSelectedTab(text, navigationTarget);
	}

	public void navigateToSelectedTab() {
		tabs.navigateToSelectedTab();
	}

	public void addTabSelectionListener(
			ComponentEventListener<Tabs.SelectedChangeEvent> listener) {
		Registration registration = tabs.addSelectedChangeListener(listener);
		tabSelectionListeners.add(registration);
	}

	public int getTabCount() {
		return tabs.getTabCount();
	}

	public void removeAllTabs() {
		tabSelectionListeners.forEach(registration -> registration.remove());
		tabSelectionListeners.clear();
		tabs.removeAll();
		updateTabsVisibility();
	}

	/* === ADD TAB BUTTON === */

	public void setAddTabVisible(boolean visible) {
		addTab.setVisible(visible);
	}

	/* === SEARCH === */

	public void searchModeOn() {
		menuIcon.setVisible(false);
		title.setVisible(false);
		actionItems.setVisible(false);
		tabContainer.setVisible(false);

		contextIcon.setIcon(new Icon(VaadinIcon.ARROW_BACKWARD));
		contextIcon.setVisible(true);
		searchRegistration = contextIcon
				.addClickListener(e -> searchModeOff());

		search.setVisible(true);
		search.focus();
	}

	public void addSearchListener(HasValue.ValueChangeListener listener) {
		search.addValueChangeListener(listener);
	}

	public void setSearchPlaceholder(String placeholder) {
		search.setPlaceholder(placeholder);
	}

	private void searchModeOff() {
		menuIcon.setVisible(true);
		title.setVisible(true);
		tabContainer.setVisible(true);

		updateActionItemsVisibility();
		updateTabsVisibility();

		contextIcon.setVisible(false);
		searchRegistration.remove();

		search.clear();
		search.setVisible(false);
	}

	/* === RESET === */

	public void reset() {
		title.setText("");
		setNaviMode(AppBar.NaviMode.MENU);
		removeAllActionItems();
		removeAllTabs();
	}

	/* === UPDATE VISIBILITY === */

	private void updateActionItemsVisibility() {
		actionItems.setVisible(actionItems.getComponentCount() > 0);
	}

	private void updateTabsVisibility() {
		tabs.setVisible(tabs.getComponentCount() > 0);
	}


    public void setAvatar(Image avatar) {
        this.avatar = avatar;
    }

	private Image convertToImage(byte[] imageData){
		StreamResource streamResource = new StreamResource("profilePicture", new InputStreamFactory() {
			@Override
			public InputStream createInputStream() {
				return new ByteArrayInputStream(imageData);
			}
		});
		return new Image(streamResource, "Profile Picture");
	}

}
