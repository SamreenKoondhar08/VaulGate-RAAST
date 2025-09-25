package com.gmail.moeez.spring.ui.views.OldViews;

import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Backend.Models.*;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.services.RequestHandler;
import com.gmail.moeez.spring.ui.components.Badge;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.components.wallet.WalletComponent;
import com.gmail.moeez.spring.ui.layout.size.*;
import com.gmail.moeez.spring.ui.util.*;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.TabsVariant;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.data.validator.RegexpValidator;
import com.vaadin.flow.data.validator.StringLengthValidator;
import com.vaadin.flow.router.*;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.SpringVaadinSession;

import java.util.*;
import java.util.stream.Collectors;

//@PageTitle("Wallets And Accounts")
@CssImport("./styles/components/tab-bar.css")
// Temporarily writing Accounts View, Replace to accounts later
@Route(value = "accountsView", layout = MainLayout.class)
@ParentLayout(value = MainLayout.class)
public class AccountsView extends SplitViewFrame implements BeforeEnterObserver {
	private RequestHandler requestHandler;
	private Notification notification = new Notification();
	protected MyLogger Logger = MyLogger.getLogger(AccountsView.class);
//	private List<SubAgentInformation> subAgentInformationList;
	private List<AgentListObj> subAgentInformationList;



	private WalletComponent walletComponentUSD;
	private WalletComponent walletComponentCDF;
	private WalletComponent walletComponentCommissionUSD;
	private WalletComponent walletComponentCommissionCDF;

	private WalletsAndLinkedAccounts walletsAndLinkedAccounts;
	private Grid<LinkedAccount> grid;
	private DetailsDrawer detailsDrawer;

	private Tab walletTab;
	private Tab agentToAgentWalletTab;
	private String selectedWallet;
	private Tabs tabs;

	private Tab details;
	private Tab pushMoney ;
	private Tab pullMoney;

    private ListItem accountBalance;

	public AccountsView() {
	}

	@Override
	protected void onAttach(AttachEvent attachEvent) {
        UI.getCurrent().getPage().setTitle(getTranslation("main.WalletsAndAccounts"));
		try {
			if(!((	(userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUPER_AGENT.getKey()))) {
				subAgentInformationList = getSubAgentsListAPICall();
			}

			super.onAttach(attachEvent);
			createMainInstructions();
		}catch(Exception e){
			Logger.error("Error in making view(Accounts View) \n", e.toString());
			e.printStackTrace();
		}
	}

	private void createMainInstructions(){
		this.walletsAndLinkedAccounts = walletsAndLinkedAccountListAPICall();
		setViewContent(createContent());
		setViewDetails(createDetailsDrawer());
		detailsDrawer.hide();
	}

	private Component createContent() {
		FlexBoxLayout content = new FlexBoxLayout(createWalletSection(),createGridContent());
		content.setFlexDirection(FlexDirection.COLUMN);
//		content.setMargin(Horizontal.AUTO, Vertical.RESPONSIVE_L);
		content.setHeightFull();
		return content;

	}

	private FlexBoxLayout createWalletSection() {
		 this.walletComponentUSD =
				new WalletComponent("USD",
						//WalletGeneralLedger Balance
						this.walletsAndLinkedAccounts != null ?
								this.walletsAndLinkedAccounts.getWalletUSDBalance() != null ? this.walletsAndLinkedAccounts.getWalletUSDBalance() : ""
						: "",

						//WalletGeneralLedger Status
						this.walletsAndLinkedAccounts != null ?
								this.walletsAndLinkedAccounts.getWalletUSDStatus() != null ? this.walletsAndLinkedAccounts.getWalletUSDStatus() : ""
						: ""
				);

		 //Adding check to see if user is not Super Agent
		if(	((	(userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUB_AGENT.getKey()))
				//just making available for root user(testing purposes)
//				|| ((userProfile) ((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile"))).getUsername().equals("root")
		) {
				this.walletComponentUSD.addClickListener(e -> {
//					this.selectedWallet = this.walletComponentUSD.getWalletType();
//                    this.selectedWallet = "0";
                    this.selectedWallet = EnumCaptions.WalletTypesEnum.USD.getKey();
				showAgentToAgentWalletTransfer();
			});
		}

		this.walletComponentCDF =
				new WalletComponent("CDF",
						//WalletGeneralLedger Balance
						this.walletsAndLinkedAccounts != null ?
								this.walletsAndLinkedAccounts.getWalletCDFBalance() != null ? this.walletsAndLinkedAccounts.getWalletCDFBalance() : ""
						: "",

						//WalletGeneralLedger Status
						this.walletsAndLinkedAccounts != null ?
								this.walletsAndLinkedAccounts.getWalletCDFStatus() != null ? this.walletsAndLinkedAccounts.getWalletCDFStatus() : ""
						: ""
				);


		//Adding check to see if user is not Super Agent
		if(	((	(userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUB_AGENT.getKey()))
				//just making available for root user(testing purposes)
//				|| ((userProfile) ((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile"))).getUsername().equals("root")
		) {
			this.walletComponentCDF.addClickListener(e -> {
//				this.selectedWallet = this.walletComponentCDF.getWalletType();
//                this.selectedWallet = "1";
                this.selectedWallet = EnumCaptions.WalletTypesEnum.CDF.getKey();
				showAgentToAgentWalletTransfer();
			});
		}



		this.walletComponentCommissionUSD =
				new WalletComponent("Commission USD",
						//WalletGeneralLedger Balance
						this.walletsAndLinkedAccounts != null ?
								this.walletsAndLinkedAccounts.getWalletCommissionUSDBalance() != null ? this.walletsAndLinkedAccounts.getWalletCommissionUSDBalance() : ""
						: "",

						//WalletGeneralLedger Status
						this.walletsAndLinkedAccounts != null ?
								this.walletsAndLinkedAccounts.getWalletCommissionUSDStatus() != null ? this.walletsAndLinkedAccounts.getWalletCommissionUSDStatus() : ""
						: ""
				);

		this.walletComponentCommissionUSD.addClickListener(e -> {
//			this.selectedWallet = this.walletComponentCommissionUSD.getWalletType();
//            this.selectedWallet = "2";
            this.selectedWallet = EnumCaptions.WalletTypesEnum.COMMISSION_USD.getKey();
			showTransfer();
		});

		this.walletComponentCommissionCDF =
				new WalletComponent("Commission CDF",

						//WalletGeneralLedger Balance
						this.walletsAndLinkedAccounts != null ?
								this.walletsAndLinkedAccounts.getWalletCommissionCDFBalance() != null ? this.walletsAndLinkedAccounts.getWalletCommissionCDFBalance() : ""
								: "",

						//WalletGeneralLedger Status
						this.walletsAndLinkedAccounts != null ?
								this.walletsAndLinkedAccounts.getWalletCommissionCDFStatus() != null ? this.walletsAndLinkedAccounts.getWalletCommissionCDFStatus() : ""
						: ""


				);

		this.walletComponentCommissionCDF.addClickListener(e -> {
//			this.selectedWallet = this.walletComponentCommissionCDF.getWalletType();
//            this.selectedWallet = "3";
            this.selectedWallet = EnumCaptions.WalletTypesEnum.COMMISSION_CDF.getKey();
			showTransfer();

		});


		FlexBoxLayout wallets = new FlexBoxLayout(walletComponentUSD, walletComponentCDF, walletComponentCommissionUSD, walletComponentCommissionCDF);
		wallets.addClassName(BoxShadowBorders.BOTTOM);
		wallets.setFlexWrap(FlexWrap.WRAP);
		wallets.setAlignItems(FlexComponent.Alignment.CENTER);
		wallets.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
		wallets.setSpacing(Right.L);
		wallets.setPadding(Vertical.M);


		FlexBoxLayout header = new FlexBoxLayout(
				UIUtils.createIcon(IconSize.M, TextColor.TERTIARY, VaadinIcon.WALLET),
                UIUtils.createH3Label(getTranslation("WalletsAndAccounts.Wallets")));
		header.setAlignItems(FlexComponent.Alignment.CENTER);
		header.setMargin(Horizontal.RESPONSIVE_L, Vertical.RESPONSIVE_L);
		header.setSpacing(Right.L);

		FlexBoxLayout section = new FlexBoxLayout(header, wallets);
		section.setFlexDirection(FlexDirection.COLUMN);
		section.setSpacing(Right.L);


		return section;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
		if(	!(((ViewPriviledges) VaadinSession.getCurrent().getAttribute("viewPriviledges")).getAccounts().equals("1"))	){
			beforeEnterEvent.forwardTo(Home.class);
			Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
		}
	}

	////////////////////////////////////////////////////////////////////
	////////////////////////////////////////////////////////////////////

	private Component createGridContent() {
		FlexBoxLayout content = new FlexBoxLayout(createGrid());
		content.setBoxSizing(BoxSizing.BORDER_BOX);
//		content.setHeightFull();
		content.setPadding(Horizontal.RESPONSIVE_X, Top.RESPONSIVE_X);
		content.setFlexDirection(FlexDirection.COLUMN);
		content.addClassName("v-scrollable");


		FlexBoxLayout header = new FlexBoxLayout(
				UIUtils.createIcon(IconSize.M, TextColor.TERTIARY, VaadinIcon.INSTITUTION),
                UIUtils.createH3Label(getTranslation("WalletsAndAccounts.LinkedAccount")));
		header.setAlignItems(FlexComponent.Alignment.CENTER);
		header.setMargin(Horizontal.RESPONSIVE_L, Vertical.RESPONSIVE_L);
//		header.setMargin(Bottom.L, Horizontal.RESPONSIVE_L);
		header.setSpacing(Right.L);


		FlexBoxLayout section = new FlexBoxLayout(header, content);
		section.setFlexDirection(FlexDirection.COLUMN);
		section.setSpacing(Right.L);
		section.setPadding(Vertical.S, Horizontal.S);

		return section;
	}

	private Grid createGrid() {
		grid = new Grid<>();
		grid.addSelectionListener(event -> {
			event.getFirstSelectedItem().ifPresent(this::showDetails);
//			LinkedAccount selectedItem = event.getFirstSelectedItem().get();

		});
//		dataProvider = DataProvider.ofCollection(this.walletsAndLinkedAccounts.getLinkedAccounts());

//		grid.addThemeName("mobile");
//		grid.setDataProviderAndUpdateGrid(dataProvider);
		grid.setItems(this.walletsAndLinkedAccounts.getLinkedAccounts());
		grid.setSizeFull();
		grid.setHeightByRows(true);

//        grid.setMaxWidth("760px");
		grid.setMaxWidth("650px");

		Header accountNumberHeader = new Header();
		accountNumberHeader.addClassName("form-header");
        accountNumberHeader.setText(getTranslation("WalletsAndAccounts.AccountNumber"));
		accountNumberHeader.setVisible(true);

		grid.addColumn(LinkedAccount::getAccountNumber)
				.setAutoWidth(true)
				.setHeader(accountNumberHeader)
				.setFrozen(true)
				.setFlexGrow(0)
				.setTextAlign(ColumnTextAlign.END);

		Header bankCodeHeader = new Header();
		bankCodeHeader.addClassName("form-header");
        bankCodeHeader.setText(getTranslation("WalletsAndAccounts.BankCode"));
		grid.addColumn(LinkedAccount::getBankCode)
				.setAutoWidth(true)
				.setHeader(bankCodeHeader)
				.setFlexGrow(0)
				.setTextAlign(ColumnTextAlign.END);


		Header accountCurrencyHeader = new Header();
		accountCurrencyHeader.addClassName("form-header");
        accountCurrencyHeader.setText(getTranslation("WalletsAndAccounts.AccountCurrency"));
		grid.addColumn(LinkedAccount::getAccountCurrency)
				.setAutoWidth(true)
				.setHeader(accountCurrencyHeader)
				.setFlexGrow(0)
				.setTextAlign(ColumnTextAlign.END);


//		Header accountBalanceHeader = new Header();
//		accountBalanceHeader.addClassName("form-header");
//		accountBalanceHeader.setText("Account Balance");
//		grid.addColumn(new ComponentRenderer<>(this::createAccountBalance))
//				.setAutoWidth(true)
//				.setHeader(accountBalanceHeader)
//				.setFlexGrow(0)
//				.setTextAlign(ColumnTextAlign.END);


		ComponentRenderer<Badge, LinkedAccount> badgeLinkedAccountComponentRenderer = new ComponentRenderer<>(
				linkedAccount -> {
					EnumCaptions.AccountStatusEnum accountStatusEnum = linkedAccount.getAccountStatusEnumName();
					Badge badge = new Badge(getTranslation(accountStatusEnum.getName()), accountStatusEnum.getTheme());
//					UIUtils.setTooltip(accountStatusEnum.getDesc(), badge);
					return badge;
				}
		);
		Header accountStatusHeader = new Header();
		accountStatusHeader.addClassName("form-header");
        accountStatusHeader.setText(getTranslation("WalletsAndAccounts.AccountStatus"));
		grid.addColumn(badgeLinkedAccountComponentRenderer)
				.setAutoWidth(true)
				.setHeader(accountStatusHeader)
				.setFlexGrow(0)
				.setTextAlign(ColumnTextAlign.END);

		return grid;
	}

//	private Component createAccountBalance(LinkedAccount linkedAccount) {
//
//		ListItem item = new ListItem(UIUtils.formatAmount(linkedAccount.getAccountBalance()));
//		item.setPadding(Vertical.XS);
//		item.setSpacing(Right.M);
//		return item;
//	}

	private void showDetails(LinkedAccount linkedAccount) {
		this.details.setVisible(true);
		this.pushMoney.setVisible(true);
		this.pullMoney.setVisible(true);
		this.agentToAgentWalletTab.setVisible(false);
		this.walletTab.setVisible(false);

		detailsDrawer.setContent(createDetails(linkedAccount));
		tabs.setSelectedTab(this.details);
		detailsDrawer.show();
	}

	private void showTransfer() {
		this.details.setVisible(false);
		this.pushMoney.setVisible(false);
		this.pullMoney.setVisible(false);
		this.agentToAgentWalletTab.setVisible(false);
		this.walletTab.setVisible(true);


		detailsDrawer.setContent(createCommissionWalletToWalletTransfer(this.selectedWallet));
		tabs.setSelectedTab(this.walletTab);
		detailsDrawer.show();
	}

	private void showAgentToAgentWalletTransfer() {
		this.details.setVisible(false);
		this.pushMoney.setVisible(false);
		this.pullMoney.setVisible(false);
		this.walletTab.setVisible(false);
		this.agentToAgentWalletTab.setVisible(true);



		detailsDrawer.setContent(createAgentToAgentWalletTransfer(this.selectedWallet));
		tabs.setSelectedTab(this.agentToAgentWalletTab);
		detailsDrawer.show();
	}

	private DetailsDrawer createDetailsDrawer() {
		detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

		// Header
		this.details = new Tab(getTranslation("WalletsAndAccounts.Details"));
		this.details.addClassNames("tab-bar__heading");

		this.pushMoney = new Tab(getTranslation("WalletsAndAccounts.PushMoney"));
		this.pushMoney.addClassNames("tab-bar__heading");

		this.pullMoney = new Tab(getTranslation("WalletsAndAccounts.PullMoney"));
		this.pullMoney.addClassNames("tab-bar__heading");

		this.walletTab = new Tab(getTranslation("WalletsAndAccounts.TransferWalletToWallet"));
		this.walletTab.addClassNames("tab-bar__heading");

		this.agentToAgentWalletTab = new Tab(getTranslation("WalletsAndAccounts.TransferToFellowSubAgent"));
		this.agentToAgentWalletTab.addClassNames("tab-bar__heading");


		this.tabs = new Tabs(details, pushMoney, pullMoney, this.walletTab, this.agentToAgentWalletTab);

//		this.tabs.addClassName("tab-bar__heading");

		this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);
		this.tabs.addSelectedChangeListener(e -> {
			Tab selectedTab = this.tabs.getSelectedTab();

			if (selectedTab.equals(details)) {
				details.setVisible(true);
				detailsDrawer.setContent(createDetails(grid.getSelectionModel().getFirstSelectedItem().get()));
			} else if (selectedTab.equals(pushMoney)) {
				detailsDrawer.setContent(createPush(grid.getSelectionModel().getFirstSelectedItem().get()));
			} else if (selectedTab.equals(pullMoney)) {
				detailsDrawer.setContent(createPull(grid.getSelectionModel().getFirstSelectedItem().get()));
			}else if (selectedTab.equals(this.walletTab)) {
				detailsDrawer.setContent(createCommissionWalletToWalletTransfer(this.selectedWallet));
			}

		});

		DetailsDrawerHeader detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("WalletsAndAccounts.WalletLinkedAccountOperations"), this.tabs);
		detailsDrawerHeader.addCloseListener(buttonClickEvent -> detailsDrawer.hide());
		detailsDrawer.setHeader(detailsDrawerHeader);
		return detailsDrawer;
	}

	private Component createDetails(LinkedAccount linkedAccount) {
		ListItem accountNumber = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				linkedAccount.getAccountNumber(),  getTranslation("WalletsAndAccounts.AccountNumber"));
		accountNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		accountNumber.getContent().setSpacing(Bottom.XS);

//        ListItem accountBalance = new ListItem(UIUtils.createPrimaryButton(VaadinIcon.COIN_PILES),
//                UIUtils.formatAmount(linkedAccount.getAccountBalance()), "Account Balance");
//        accountBalance.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        accountBalance.getContent().setSpacing(Bottom.XS);

        Button getBalanceButton = UIUtils.createSmallButton(getTranslation("WalletsAndAccounts.GetAccountBalance"), VaadinIcon.ARROW_FORWARD);
        getBalanceButton.addClickListener(e -> getBalanceAPICall(linkedAccount));
        getBalanceButton.setWidth("120");
        getBalanceButton.addClassName("custom-primary-button");

        ListItem getBalanceListItem = new ListItem(getBalanceButton,"", "");
//        getBalanceListItem.addComponentAsFirst(getBalanceButton);
        getBalanceListItem.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        getBalanceListItem.getContent().setSpacing(Bottom.XS);


        this.accountBalance = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.CASH), "", getTranslation("WalletsAndAccounts.AccountBalance"));
//        accountBalance.setPrefix(transferCDF);
//        this.accountBalance.addComponentAsFirst(getBalance);
        this.accountBalance.setId("GetAccountBalance");
        this.accountBalance.setReverse(true);
//        this.accountBalance.setDividerVisible(true);



		ListItem bankCode = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				linkedAccount.getBankCode(), getTranslation("WalletsAndAccounts.BankCode"));
		bankCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		bankCode.getContent().setSpacing(Bottom.XS);

		ListItem accountCurrency = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.DIAMOND_O),
				linkedAccount.getAccountCurrency(), getTranslation("WalletsAndAccounts.AccountCurrency"));
		accountCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		accountCurrency.getContent().setSpacing(Bottom.XS);

		ListItem accountStatus = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.COG_O),
				getTranslation(EnumCaptions.AccountStatusEnum.valueOfKey(linkedAccount.getAccountStatus()).getName()),
				getTranslation("WalletsAndAccounts.AccountStatus"));
		accountStatus.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		accountStatus.getContent().setSpacing(Bottom.XS);


//		for (ListItem item : new ListItem[]{accountNumber, bankCode, accountCurrency, accountStatus,
//				accountBalance}) {
//			item.setReverse(true);
//			item.setWhiteSpace(WhiteSpace.PRE_LINE);
//		}

		Div details = new Div(accountNumber, bankCode, accountCurrency, accountStatus, getBalanceListItem, this.accountBalance);
		details.addClassName(LumoStyles.Padding.Vertical.S);
		return details;
	}

	private FormLayout createPull(LinkedAccount linkedAccount) {
		List<EnumCaptions.WalletTypesEnum> availableElements = new ArrayList<>();
		Binder<PushPullTransferMoney> binder = new Binder<>();

		TextField amount = new TextField();
		amount.setRequiredIndicatorVisible(true);
		amount.setRequired(true);

		PasswordField pin = new PasswordField();
		pin.setRequiredIndicatorVisible(true);
		pin.setRequired(true);
		pin.setClearButtonVisible(false);
		pin.setMaxLength(4);
		pin.setMinLength(4);

		ComboBox<EnumCaptions.WalletTypesEnum> walletType = new ComboBox();

		if(linkedAccount.getAccountCurrency().equals("USD")){
			availableElements.add(EnumCaptions.WalletTypesEnum.USD);
			walletType.setDataProvider(DataProvider.ofCollection(availableElements));
		}
		if(linkedAccount.getAccountCurrency().equals("CDF")){
			availableElements.add(EnumCaptions.WalletTypesEnum.CDF);
			walletType.setDataProvider(DataProvider.ofCollection(availableElements));
		}

		walletType.setItemLabelGenerator(EnumCaptions.WalletTypesEnum::getName);
//		walletType.setItemLabelGenerator(walletTypesEnum -> getTranslation(walletTypesEnum.getName()));

		walletType.setRequiredIndicatorVisible(true);
		walletType.setRequired(true);

//		binder.forField(amount)
//				.withValidator(new StringLengthValidator(
//						"Please add amount", 1, null))
//				.bind(PushPullTransferMoney::getAmount, PushPullTransferMoney::setAmount);
		binder.forField(amount)
				.withValidator(new StringLengthValidator(
						getTranslation("main.Pleaseenteramount"), 1, 13))
				.withValidator(new RegexpValidator(
						getTranslation("main.Invalidamount"), "^\\d+\\.\\d{0,2}$"))
				.bind(PushPullTransferMoney::getAmount, PushPullTransferMoney::setAmount);

		binder.forField(pin)
				.withValidator(new StringLengthValidator(
						getTranslation("main.Pleaseenterpin"), 4, 4))
				.bind(PushPullTransferMoney::getPin, PushPullTransferMoney::setPin);


		// Form layout
		FormLayout form = new FormLayout();
		form.addClassNames(LumoStyles.Padding.Bottom.L,
				LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
		form.setResponsiveSteps(
				new FormLayout.ResponsiveStep("0", 1,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("600px", 2,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("1024px", 3,
						FormLayout.ResponsiveStep.LabelsPosition.TOP));
		form.addFormItem(amount, getTranslation("main.PullAmount"));
		form.addFormItem(walletType, getTranslation("WalletsAndAccounts.WalletType"));
		form.addFormItem(pin, getTranslation("main.PIN"));

		Button save = UIUtils.createPrimaryButton(getTranslation("main.Pull"));
		save.addClassName("custom-primary-button");
		Button cancel = UIUtils.createPrimaryButton(getTranslation("main.Cancel"));
		cancel.addClassName("custom-secondary-button");


		save.addClickListener(e -> {
			try {
//			Custom Validation to check if any field is null
				if (amount.getValue() != null && !amount.getValue().equals("")
						&& pin.getValue() != null && !pin.getValue().equals("")
						&& walletType.getValue() != null && !walletType.getValue().toString().equals("")) {

					if (((EnumCaptions.WalletTypesEnum) walletType.getValue()).equals(EnumCaptions.WalletTypesEnum.COMMISSION_CDF)
					 || ((EnumCaptions.WalletTypesEnum) walletType.getValue()).equals(EnumCaptions.WalletTypesEnum.COMMISSION_USD)
					) {

						notification.setText(getTranslation("WalletsAndAccounts.PullCommissionAccountError"));
						notification.setDuration(1000);
						notification.setPosition(Notification.Position.BOTTOM_END);
						notification.setOpened(true);
						throw new Exception("Money cannot be pushed into Commission accounts");
					}

					if (binder.isValid()) {
						PushPullTransferMoney pushPullTransferMoney = new PushPullTransferMoney();
						pushPullTransferMoney.setAmount(amount.getValue().replaceAll("\\.",""));
						pushPullTransferMoney.setWalletType(((EnumCaptions.WalletTypesEnum) walletType.getValue()).getKey());
						pushPullTransferMoney.setPin( pin.getValue());
						pushPullTransferMoney.setLinkedAccount(linkedAccount);

//						PushPullTransferMoney pushPullTransferMoney = new PushPullTransferMoney(EnumCaptions.TransferAPITypeEnum.PUSH, amount.getValue(), pin.getValue(), ((EnumCaptions.WalletTypesEnum) walletType.getValue()).getKey(), linkedAccount);

						if(	(walletType.getValue().equals(EnumCaptions.WalletTypesEnum.CDF) || walletType.getValue().equals(EnumCaptions.WalletTypesEnum.USD))	) {
//							walletsAndLinkedAccountPushMoneyAPICall(pushPullTransferMoney);
							walletsAndLinkedAccountPullMoneyAPICall(pushPullTransferMoney);
						}

//						if(	(walletType.getValue().equals(EnumCaptions.WalletTypesEnum.COMMISSION_CDF) || walletType.getValue().equals(EnumCaptions.WalletTypesEnum.COMMISSION_USD))) {
//							transferMoneySelfCommissionWalletToBankAccount(pushPullTransferMoney);
//						}
					}

					//Remove Block later because this block may never be used
					else {
						BinderValidationStatus<PushPullTransferMoney> validate = binder.validate();
						String errorText = validate.getFieldValidationStatuses()
								.stream().filter(BindingValidationStatus::isError)
								.map(BindingValidationStatus::getMessage)
								.map(Optional::get).distinct()
								.collect(Collectors.joining(", "));

						notification.setText(errorText);
						notification.setDuration(10000);
						notification.setPosition(Notification.Position.BOTTOM_END);
						notification.setOpened(true);

					}

				} else {
//				Notification notification = new Notification("Kindly provide the required informations");
					notification.setText(getTranslation("main.KindlyProvideInformationError"));
					notification.setDuration(10000);
					notification.setPosition(Notification.Position.BOTTOM_END);
					notification.setOpened(true);
				}

			}catch(Exception ex){
				/*if(ex.getMessage() != null && ex.getMessage().equals("Money cannot be pushed into Commission accounts")) {
					System.out.println(ex.getMessage());
				}else{
					ex.printStackTrace();
				}
				*/
					ex.printStackTrace();
			}
		});

		cancel.addClickListener(e -> {
			detailsDrawer.hide();
		});

        // Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(save, cancel);
		save.getStyle().set("marginRight", "10px");
        form.add(actions);

		return form;
	}

	private FormLayout createPush(LinkedAccount linkedAccount) {
		List<EnumCaptions.WalletTypesEnum> availableElements = new ArrayList<>();
		Binder<PushPullTransferMoney> binder = new Binder<>();

		TextField amount = new TextField();
		amount.setRequiredIndicatorVisible(true);
		amount.setRequired(true);

		PasswordField pin = new PasswordField();
		pin.setRequiredIndicatorVisible(true);
		pin.setRequired(true);
		pin.setClearButtonVisible(false);
		pin.setMaxLength(4);
		pin.setMinLength(4);

		ComboBox<EnumCaptions.WalletTypesEnum> walletType = new ComboBox<EnumCaptions.WalletTypesEnum>();

		if(linkedAccount.getAccountCurrency().equals("USD")){
			availableElements.add(EnumCaptions.WalletTypesEnum.USD);
			availableElements.add(EnumCaptions.WalletTypesEnum.COMMISSION_USD);
			walletType.setDataProvider(DataProvider.ofCollection(availableElements));

		}
		if(linkedAccount.getAccountCurrency().equals("CDF")){
			availableElements.add(EnumCaptions.WalletTypesEnum.CDF);
			availableElements.add(EnumCaptions.WalletTypesEnum.COMMISSION_CDF);
			walletType.setDataProvider(DataProvider.ofCollection(availableElements));
		}

		walletType.setItemLabelGenerator(EnumCaptions.WalletTypesEnum::getName);
//		walletType.setItemLabelGenerator(walletTypesEnum -> getTranslation(walletTypesEnum.getName()));

//		walletType.setDataProviderAndUpdateGrid(DataProvider.ofCollection(EnumCaptions.WalletTypesEnum.listOfValues()));
//		walletType.setItemLabelGenerator(EnumCaptions.WalletTypesEnum::getName);

//		binder.forField(amount)
//				.withValidator(new StringLengthValidator(
//						"Please add amount", 1, null))
//				.bind(PushPullTransferMoney::getAmount, PushPullTransferMoney::setAmount);
		binder.forField(amount)
				.withValidator(new StringLengthValidator(
						getTranslation("main.Pleaseenteramount"), 1, 13))
				.withValidator(new RegexpValidator(
						getTranslation("main.Invalidamount"), "^\\d+\\.\\d{0,2}$"))
				.bind(PushPullTransferMoney::getAmount, PushPullTransferMoney::setAmount);

		binder.forField(pin)
				.withValidator(new StringLengthValidator(
						getTranslation("main.Pleaseenterpin"), 4, 4))
				.bind(PushPullTransferMoney::getPin, PushPullTransferMoney::setPin);

//		binder.forField(walletType)
//				.withValidator(new StringLengthValidator(
//						"Please enter pin", 1, null))
//				.bind(PushPullTransferMoney::getSrcWalletType, PushPullTransferMoney::setSrcWalletType);

		// Form layout
		FormLayout form = new FormLayout();
		form.addClassNames(LumoStyles.Padding.Bottom.L,
				LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
		form.setResponsiveSteps(
				new FormLayout.ResponsiveStep("0", 1,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("600px", 2,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("1024px", 3,
						FormLayout.ResponsiveStep.LabelsPosition.TOP));
		form.addFormItem(amount, getTranslation("main.PushAmount"));
		form.addFormItem(walletType, getTranslation("WalletsAndAccounts.WalletType"));
		form.addFormItem(pin,getTranslation("main.PIN"));

		Button save = UIUtils.createPrimaryButton(getTranslation("main.Push"));
		save.addClassName("custom-primary-button");
		Button cancel = UIUtils.createPrimaryButton(getTranslation("main.Cancel"));
		cancel.addClassName("custom-secondary-button");

		save.addClickListener(e -> {
			try {
//			Custom Validation to check if any field is null
				if (amount.getValue() != null && !amount.getValue().equals("")
						&& pin.getValue() != null && !pin.getValue().equals("")
						&& walletType.getValue() != null && !walletType.getValue().toString().equals("")) {

					if (binder.isValid()) {
						PushPullTransferMoney pushPullTransferMoney = new PushPullTransferMoney();
						pushPullTransferMoney.setAmount(amount.getValue().replaceAll("\\.", ""));
						pushPullTransferMoney.setPin(pin.getValue());
						pushPullTransferMoney.setWalletType(((EnumCaptions.WalletTypesEnum) walletType.getValue()).getKey());
						pushPullTransferMoney.setLinkedAccount(linkedAccount);

//					PushPullTransferMoney pushPullTransferMoney = new PushPullTransferMoney(EnumCaptions.TransferAPITypeEnum.PULL, amount.getValue(), pin.getValue(), ((EnumCaptions.WalletTypesEnum)walletType.getValue()).getKey() , linkedAccount);

						if ((walletType.getValue().equals(EnumCaptions.WalletTypesEnum.CDF) || walletType.getValue().equals(EnumCaptions.WalletTypesEnum.USD))) {

//					walletsAndLinkedAccountPullMoneyAPICall(pushPullTransferMoney);
							walletsAndLinkedAccountPushMoneyAPICall(pushPullTransferMoney);
//						this.walletsAndLinkedAccounts = walletsAndLinkedAccountListAPICall();
						}

						if ((walletType.getValue().equals(EnumCaptions.WalletTypesEnum.COMMISSION_CDF) || walletType.getValue().equals(EnumCaptions.WalletTypesEnum.COMMISSION_USD))) {
							transferMoneySelfCommissionWalletToBankAccount(pushPullTransferMoney);
						}

					}

					//Remove Block later because this block may never be used
					else {
						BinderValidationStatus<PushPullTransferMoney> validate = binder.validate();
						String errorText = validate.getFieldValidationStatuses()
								.stream().filter(BindingValidationStatus::isError)
								.map(BindingValidationStatus::getMessage)
								.map(Optional::get).distinct()
								.collect(Collectors.joining(", "));

						notification.setText(errorText);
						notification.setDuration(10000);
						notification.setPosition(Notification.Position.BOTTOM_END);
						notification.setOpened(true);
					}

				} else {
//				Notification notification = new Notification("Kindly provide the required informations");
                    notification.setText(getTranslation("main.KindlyProvideInformationError"));
					notification.setDuration(10000);
					notification.setPosition(Notification.Position.BOTTOM_END);
					notification.setOpened(true);
				}

			}catch (Exception ex) {
					ex.printStackTrace();
			}
		});

		cancel.addClickListener(e -> {
			detailsDrawer.hide();
		});

		// Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(save, cancel);
		save.getStyle().set("marginRight", "10px");
		form.add(actions);

		return form;
	}

	private FormLayout createCommissionWalletToWalletTransfer(String fromWallet) {
//		String toWallet = new String();
		Label fromWalletLabel = new Label();
		Label toWalletLabel = new Label();

		//Changing from here
//		if(EnumCaptions.WalletTypesEnum.COMMISSION_USD.getName().equals(fromWallet)){
//			fromWalletLabel.setText(EnumCaptions.WalletTypesEnum.COMMISSION_USD.getName());
//			toWalletLabel.setText(EnumCaptions.WalletTypesEnum.USD.getName());
//		}
//
//		if(EnumCaptions.WalletTypesEnum.COMMISSION_CDF.getName().equals(fromWallet)){
//			fromWalletLabel.setText(EnumCaptions.WalletTypesEnum.COMMISSION_CDF.getName());
//			toWalletLabel.setText(EnumCaptions.WalletTypesEnum.CDF.getName());
//		}

        if(EnumCaptions.WalletTypesEnum.COMMISSION_USD.getKey().equals(fromWallet)){
            fromWalletLabel.setText(EnumCaptions.WalletTypesEnum.COMMISSION_USD.getName());
            toWalletLabel.setText(EnumCaptions.WalletTypesEnum.USD.getName());
        }

        if(EnumCaptions.WalletTypesEnum.COMMISSION_CDF.getKey().equals(fromWallet)){
            fromWalletLabel.setText(EnumCaptions.WalletTypesEnum.COMMISSION_CDF.getName());
            toWalletLabel.setText(EnumCaptions.WalletTypesEnum.CDF.getName());
        }


		Binder<PushPullTransferMoney> binder = new Binder<>();

		TextField amount = new TextField();
		amount.setRequiredIndicatorVisible(true);
		amount.setRequired(true);

		PasswordField pin = new PasswordField();
		pin.setRequiredIndicatorVisible(true);
		pin.setRequired(true);
		pin.setClearButtonVisible(false);
		pin.setMaxLength(4);
		pin.setMinLength(4);

		binder.forField(amount)
				.withValidator(new StringLengthValidator(
						getTranslation("main.Pleaseenteramount"), 1, 13))
				.withValidator(new RegexpValidator(
						getTranslation("main.Invalidamount"), "^\\d+\\.\\d{0,2}$"))
				.bind(PushPullTransferMoney::getAmount, PushPullTransferMoney::setAmount);

		binder.forField(pin)
				.withValidator(new StringLengthValidator(
						getTranslation("main.Pleaseenterpin"), 4, 4))
				.bind(PushPullTransferMoney::getPin, PushPullTransferMoney::setPin);

		// Form layout
		FormLayout form = new FormLayout();
		form.addClassNames(LumoStyles.Padding.Bottom.L,
				LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
		form.setResponsiveSteps(
				new FormLayout.ResponsiveStep("0", 1,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("600px", 2,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("1024px", 3,
						FormLayout.ResponsiveStep.LabelsPosition.TOP));
		form.addFormItem(fromWalletLabel, getTranslation("WalletsAndAccounts.TransferFromWallet"));
		form.addFormItem(toWalletLabel, getTranslation("WalletsAndAccounts.TransferToWallet"));
		form.addFormItem(amount, getTranslation("WalletsAndAccounts.Amount"));
		form.addFormItem(pin, getTranslation("main.PIN"));

		Button save = UIUtils.createPrimaryButton(getTranslation("main.Transfer"));
		save.addClassName("custom-primary-button");
		Button cancel = UIUtils.createPrimaryButton(getTranslation("main.Cancel"));
		cancel.addClassName("custom-secondary-button");

		save.addClickListener(e -> {
//			Custom Validation to check if any field is null
			if(amount.getValue() !=null && !amount.getValue().equals("")
					&& pin.getValue() != null && !pin.getValue().equals("")
			) {

				if (binder.isValid()) {
					PushPullTransferMoney pushPullTransferMoney = new PushPullTransferMoney();
					pushPullTransferMoney.setAmount(amount.getValue().replaceAll("\\.",""));
					pushPullTransferMoney.setPin(pin.getValue());
					pushPullTransferMoney.setWalletType(fromWallet);

//					PushPullTransferMoney pushPullTransferMoney = new PushPullTransferMoney(EnumCaptions.TransferAPITypeEnum.COMMISSION_TO_WALLET, amount.getValue(), pin.getValue(), EnumCaptions.WalletTypesEnum.valueOfName(fromWalletLabel.getText()).getKey(), EnumCaptions.WalletTypesEnum.valueOfName(toWalletLabel.getText()).getKey());
					transferMoneySelfCommissionWalletToWallet(pushPullTransferMoney);
//					this.walletsAndLinkedAccounts = walletsAndLinkedAccountListAPICall();

				}

				//Remove Block later because this block may never be used
				else {
					BinderValidationStatus<PushPullTransferMoney> validate = binder.validate();
					String errorText = validate.getFieldValidationStatuses()
							.stream().filter(BindingValidationStatus::isError)
							.map(BindingValidationStatus::getMessage)
							.map(Optional::get).distinct()
							.collect(Collectors.joining(", "));

					notification.setText(errorText);
					notification.setDuration(10000);
					notification.setPosition(Notification.Position.BOTTOM_END);
					notification.setOpened(true);
				}

			}else{
				notification.setText(getTranslation("main.KindlyProvideInformationError"));
				notification.setDuration(10000);
				notification.setPosition(Notification.Position.BOTTOM_END);
				notification.setOpened(true);
			}
		});

		cancel.addClickListener(e -> {
			detailsDrawer.hide();
		});

		// Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(save, cancel);
		save.getStyle().set("marginRight", "10px");
		form.add(actions);

		return form;
	}

	private FormLayout createAgentToAgentWalletTransfer(String fromWallet) {
        Label fromWalletLabel = new Label();
        fromWalletLabel.setText(EnumCaptions.WalletTypesEnum.valueOfKey(fromWallet).getName());


//		ComboBox<SubAgentInformation> subAgentList = new ComboBox<SubAgentInformation>();
		ComboBox<AgentListObj> subAgentList = new ComboBox<AgentListObj>();
		subAgentList.setItemLabelGenerator(agentListObj -> agentListObj.getBusinessname() + " : " + agentListObj.getAddress());

		subAgentList.setItems(this.subAgentInformationList.size() < 1 ?
				!((	(userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUPER_AGENT.getKey()))
					? getSubAgentsListAPICall() : new ArrayList<>()
				: this.subAgentInformationList  );

		subAgentList.setClearButtonVisible(true);


		Binder<PushPullTransferMoney> binder = new Binder<>();

		TextField amount = new TextField();
		amount.setRequiredIndicatorVisible(true);
		amount.setRequired(true);

		PasswordField pin = new PasswordField();
		pin.setRequiredIndicatorVisible(true);
		pin.setRequired(true);
		pin.setClearButtonVisible(false);
		pin.setMaxLength(4);
		pin.setMinLength(4);

		binder.forField(amount)
				.withValidator(new StringLengthValidator(
						getTranslation("main.Pleaseenteramount"), 1, 13))
				.withValidator(new RegexpValidator(
						getTranslation("main.Invalidamount"), "^\\d+\\.\\d{0,2}$"))
				.bind(PushPullTransferMoney::getAmount, PushPullTransferMoney::setAmount);

		binder.forField(pin)
				.withValidator(new StringLengthValidator(
						getTranslation("main.Pleaseenterpin"), 4, 4))
				.bind(PushPullTransferMoney::getPin, PushPullTransferMoney::setPin);

		// Form layout
		FormLayout form = new FormLayout();
		form.addClassNames(LumoStyles.Padding.Bottom.L,
				LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
		form.setResponsiveSteps(
				new FormLayout.ResponsiveStep("0", 1,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("600px", 2,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("1024px", 3,
						FormLayout.ResponsiveStep.LabelsPosition.TOP));

        form.addFormItem(fromWalletLabel, getTranslation("WalletsAndAccounts.FromWallet"));
        form.addFormItem(subAgentList, getTranslation("WalletsAndAccounts.SubAgent"));
		form.addFormItem(amount, getTranslation("WalletsAndAccounts.Amount"));
		form.addFormItem(pin, getTranslation("main.PIN"));

		Button save = UIUtils.createPrimaryButton(getTranslation("main.Transfer"));
		save.addClassName("custom-primary-button");
		Button cancel = UIUtils.createPrimaryButton(getTranslation("main.Cancel"));
		cancel.addClassName("custom-secondary-button");

		save.addClickListener(e -> {
//			Custom Validation to check if any field is null
			if(amount.getValue() !=null && !amount.getValue().equals("")
					&& pin.getValue() != null && !pin.getValue().equals("")
					&& subAgentList.getValue() != null //&& !subAgentList.getValue().equals("")
			) {

				if (binder.isValid()) {
					PushPullTransferMoney pushPullTransferMoney = new PushPullTransferMoney();
					pushPullTransferMoney.setAmount(amount.getValue().replaceAll("\\.",""));
					pushPullTransferMoney.setPin(pin.getValue());
//                    pushPullTransferMoney.setWalletType(EnumCaptions.WalletTypesEnum.valueOfName(fromWallet).getKey());
                    pushPullTransferMoney.setWalletType(fromWallet);
					pushPullTransferMoney.setAgentListObj( subAgentList.getValue());

//					PushPullTransferMoney pushPullTransferMoney = new PushPullTransferMoney(EnumCaptions.TransferAPITypeEnum.SUB_AGENT_WALLET_TO_SUB_AGENT_WALLET, amount.getValue(), pin.getValue(), EnumCaptions.WalletTypesEnum.valueOfName(fromWallet).getKey(), subAgentList.getValue());
					transferMoneySubAgentWalletToSubAgentWalletAPICall(pushPullTransferMoney);
//					this.walletsAndLinkedAccounts = walletsAndLinkedAccountListAPICall();

				}

				//Remove Block later because this block may never be used
				else {
					BinderValidationStatus<PushPullTransferMoney> validate = binder.validate();
					String errorText = validate.getFieldValidationStatuses()
							.stream().filter(BindingValidationStatus::isError)
							.map(BindingValidationStatus::getMessage)
							.map(Optional::get).distinct()
							.collect(Collectors.joining(", "));

					notification.setText(errorText);
					notification.setDuration(10000);
					notification.setPosition(Notification.Position.BOTTOM_END);
					notification.setOpened(true);
				}

			}else{
				notification.setText(getTranslation("main.KindlyProvideInformationError"));
				notification.setDuration(10000);
				notification.setPosition(Notification.Position.BOTTOM_END);
				notification.setOpened(true);
			}
		});

		cancel.addClickListener(e -> {
			detailsDrawer.hide();
		});

		// Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(save, cancel);
		save.getStyle().set("marginRight", "10px");
		form.add(actions);

		return form;
	}

	/////////////////////////////////////////////////////////////////////////////////////////
	/////////////////////////////////////////////////////////////////////////////////////////
	/////////////////////////////////////////////////////////////////////////////////////////
	//API Calls

	// Synced
	public WalletsAndLinkedAccounts walletsAndLinkedAccountListAPICall(){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntity = requestHandler.walletsAndLinkedAccountListAPICall();
		return agentPortalWsEntity.getWalletsAndLinkedAccounts() != null ? agentPortalWsEntity.getWalletsAndLinkedAccounts() : new WalletsAndLinkedAccounts();
	}

	// Synced
	public void walletsAndLinkedAccountPushMoneyAPICall(PushPullTransferMoney pushPullTransferMoney){
		requestHandler = new RequestHandler();

        AgentPortalWsEntity agentPortalWsEntityReturned = requestHandler.walletsAndLinkedAccountPushMoneyAPICall(pushPullTransferMoney);
		if (agentPortalWsEntityReturned.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
//			createMainInstructions();
			notification.setText(getTranslation("WalletsAndAccounts.MoneyTransfered"));
			notification.setDuration(10000);
			notification.setPosition(Notification.Position.BOTTOM_START);
			notification.setOpened(true);

			this.walletsAndLinkedAccounts = walletsAndLinkedAccountListAPICall();


			this.walletComponentUSD.walletBalanceField.setText(
					this.walletComponentUSD.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletUSDBalance()));

			this.walletComponentUSD.walletStatusField.setText(
					this.walletComponentUSD.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletUSDStatus()));

			this.walletComponentCDF.walletBalanceField.setText(
					this.walletComponentCDF.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCDFBalance()));

			this.walletComponentCDF.walletStatusField.setText(
					this.walletComponentCDF.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCDFStatus()));

			this.walletComponentCommissionUSD.walletBalanceField.setText(
					this.walletComponentCommissionUSD.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCommissionUSDBalance()));

			this.walletComponentCommissionUSD.walletStatusField.setText(
					this.walletComponentCommissionUSD.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCommissionUSDStatus()));

			this.walletComponentCommissionCDF.walletBalanceField.setText(
					this.walletComponentCommissionCDF.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCommissionCDFBalance()));

			this.walletComponentCommissionCDF.walletStatusField.setText(
					this.walletComponentCommissionCDF.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCommissionCDFStatus()));


			grid.setItems(this.walletsAndLinkedAccounts.getLinkedAccounts());
			this.detailsDrawer.hide();
		}
	}

	// Synced
	public void walletsAndLinkedAccountPullMoneyAPICall(PushPullTransferMoney pushPullTransferMoney){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntityReturned = requestHandler.walletsAndLinkedAccountPullMoneyAPICall(pushPullTransferMoney);
		if (agentPortalWsEntityReturned.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
//			createMainInstructions();
			notification.setText(getTranslation("WalletsAndAccounts.MoneyTransfered"));
			notification.setDuration(10000);
			notification.setPosition(Notification.Position.BOTTOM_START);
			notification.setOpened(true);

			this.walletsAndLinkedAccounts = walletsAndLinkedAccountListAPICall();


			this.walletComponentUSD.walletBalanceField.setText(
					this.walletComponentUSD.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletUSDBalance()));

			this.walletComponentUSD.walletStatusField.setText(
					this.walletComponentUSD.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletUSDStatus()));

			this.walletComponentCDF.walletBalanceField.setText(
					this.walletComponentCDF.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCDFBalance()));

			this.walletComponentCDF.walletStatusField.setText(
					this.walletComponentCDF.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCDFStatus()));

			this.walletComponentCommissionUSD.walletBalanceField.setText(
					this.walletComponentCommissionUSD.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCommissionUSDBalance()));

			this.walletComponentCommissionUSD.walletStatusField.setText(
					this.walletComponentCommissionUSD.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCommissionUSDStatus()));

			this.walletComponentCommissionCDF.walletBalanceField.setText(
					this.walletComponentCommissionCDF.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCommissionCDFBalance()));

			this.walletComponentCommissionCDF.walletStatusField.setText(
					this.walletComponentCommissionCDF.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCommissionCDFStatus()));

			grid.setItems(this.walletsAndLinkedAccounts.getLinkedAccounts());
			this.detailsDrawer.hide();
		}
	}

	//Synced
	public void transferMoneySelfCommissionWalletToWallet(PushPullTransferMoney pushPullTransferMoney){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntityReturned = requestHandler.transferMoneySelfCommissionWalletToWalletAPICall(pushPullTransferMoney);
		if (agentPortalWsEntityReturned.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
//			createMainInstructions();
			notification.setText(getTranslation("WalletsAndAccounts.MoneyTransfered"));
			notification.setDuration(10000);
			notification.setPosition(Notification.Position.BOTTOM_START);
			notification.setOpened(true);

            this.walletsAndLinkedAccounts = walletsAndLinkedAccountListAPICall();


			this.walletComponentUSD.walletBalanceField.setText(
					this.walletComponentUSD.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletUSDBalance()));

			this.walletComponentUSD.walletStatusField.setText(
					this.walletComponentUSD.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletUSDStatus()));

			this.walletComponentCDF.walletBalanceField.setText(
					this.walletComponentCDF.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCDFBalance()));

			this.walletComponentCDF.walletStatusField.setText(
					this.walletComponentCDF.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCDFStatus()));

			this.walletComponentCommissionUSD.walletBalanceField.setText(
					this.walletComponentCommissionUSD.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCommissionUSDBalance()));

			this.walletComponentCommissionUSD.walletStatusField.setText(
					this.walletComponentCommissionUSD.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCommissionUSDStatus()));

			this.walletComponentCommissionCDF.walletBalanceField.setText(
					this.walletComponentCommissionCDF.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCommissionCDFBalance()));

			this.walletComponentCommissionCDF.walletStatusField.setText(
					this.walletComponentCommissionCDF.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCommissionCDFStatus()));

//			grid.setItems(this.walletsAndLinkedAccounts.getLinkedAccounts());
			this.detailsDrawer.hide();

		}
	}

	//NOT SYNCED
	public void transferMoneySubAgentWalletToSubAgentWalletAPICall(PushPullTransferMoney pushPullTransferMoney){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntityReturned = requestHandler.transferMoneySubAgentWalletToAnotherSubAgentWalletAPICall(pushPullTransferMoney);
		if (agentPortalWsEntityReturned.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
//			createMainInstructions();
			notification.setText(getTranslation("WalletsAndAccounts.MoneyTransfered"));
			notification.setDuration(10000);
			notification.setPosition(Notification.Position.BOTTOM_START);
			notification.setOpened(true);

			this.walletsAndLinkedAccounts = walletsAndLinkedAccountListAPICall();


			this.walletComponentUSD.walletBalanceField.setText(
					this.walletComponentUSD.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletUSDBalance()));

			this.walletComponentUSD.walletStatusField.setText(
					this.walletComponentUSD.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletUSDStatus()));

			this.walletComponentCDF.walletBalanceField.setText(
					this.walletComponentCDF.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCDFBalance()));

			this.walletComponentCDF.walletStatusField.setText(
					this.walletComponentCDF.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCDFStatus()));

			this.walletComponentCommissionUSD.walletBalanceField.setText(
					this.walletComponentCommissionUSD.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCommissionUSDBalance()));

			this.walletComponentCommissionUSD.walletStatusField.setText(
					this.walletComponentCommissionUSD.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCommissionUSDStatus()));

			this.walletComponentCommissionCDF.walletBalanceField.setText(
					this.walletComponentCommissionCDF.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCommissionCDFBalance()));

			this.walletComponentCommissionCDF.walletStatusField.setText(
					this.walletComponentCommissionCDF.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCommissionCDFStatus()));

//			grid.setItems(this.walletsAndLinkedAccounts.getLinkedAccounts());
			this.detailsDrawer.hide();

		}
	}

	//Synced
	public void transferMoneySelfCommissionWalletToBankAccount(PushPullTransferMoney pushPullTransferMoney){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntityReturned = requestHandler.transferMoneySelfCommissionWalletToBankAPICall(pushPullTransferMoney);
		if (agentPortalWsEntityReturned.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
//			createMainInstructions();
			notification.setText(getTranslation("WalletsAndAccounts.MoneyTransfered"));
			notification.setDuration(10000);
			notification.setPosition(Notification.Position.BOTTOM_START);
			notification.setOpened(true);

			this.walletsAndLinkedAccounts = walletsAndLinkedAccountListAPICall();


			this.walletComponentUSD.walletBalanceField.setText(
					this.walletComponentUSD.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletUSDBalance()));

			this.walletComponentUSD.walletStatusField.setText(
					this.walletComponentUSD.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletUSDStatus()));

			this.walletComponentCDF.walletBalanceField.setText(
					this.walletComponentCDF.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCDFBalance()));

			this.walletComponentCDF.walletStatusField.setText(
					this.walletComponentCDF.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCDFStatus()));

			this.walletComponentCommissionUSD.walletBalanceField.setText(
					this.walletComponentCommissionUSD.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCommissionUSDBalance()));

			this.walletComponentCommissionUSD.walletStatusField.setText(
					this.walletComponentCommissionUSD.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCommissionUSDStatus()));

			this.walletComponentCommissionCDF.walletBalanceField.setText(
					this.walletComponentCommissionCDF.appendWalletBalance(
							this.walletsAndLinkedAccounts.getWalletCommissionCDFBalance()));

			this.walletComponentCommissionCDF.walletStatusField.setText(
					this.walletComponentCommissionCDF.appendWalletStatus(
							this.walletsAndLinkedAccounts.getWalletCommissionCDFStatus()));

//			grid.setItems(this.walletsAndLinkedAccounts.getLinkedAccounts());
			this.detailsDrawer.hide();

		}
	}




//	Need to develop API by Raza bhai
	private List<AgentListObj> getSubAgentsListAPICall(){
		requestHandler = new RequestHandler();

//		AgentPortalWsEntity agentPortalWsEntity = requestHandler.getSuperAgentsSubAgentsListAPICall();
		AgentPortalWsEntity agentPortalWsEntity = requestHandler.getSubAgentsListAPICall();
//		return agentPortalWsEntity.getSubAgentInformationList() != null ? agentPortalWsEntity.getSubAgentInformationList() : new ArrayList<>();
		return agentPortalWsEntity.getAgentlist() != null  ? agentPortalWsEntity.getAgentlist() : new ArrayList<>();
	}



    private void getBalanceAPICall(LinkedAccount linkedAccount){
        requestHandler = new RequestHandler();

        AgentPortalWsEntity agentPortalWsEntity = requestHandler.getBalanceAPICall(linkedAccount);
        if(agentPortalWsEntity.getAvailablebalance() != null && !agentPortalWsEntity.getAvailablebalance().equals("")){
//        	System.out.println("Get Balance Check");
            this.accountBalance.setPrimaryText(UIUtils.formatAmount(agentPortalWsEntity.getAvailablebalance()));
        }


    }

}
