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
import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
import com.gmail.moeez.spring.ui.layout.size.*;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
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
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.TabsVariant;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.data.renderer.LocalDateTimeRenderer;
import com.vaadin.flow.data.validator.StringLengthValidator;
import com.vaadin.flow.router.*;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.shared.Registration;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;


//@PageTitle("Online Transactions")
@Route(value = "onlinetransactions", layout = MainLayout.class)
//@Push(PushMode.MANUAL)
public class OnlineTransactions extends SplitViewFrame implements BeforeEnterObserver, BeforeLeaveObserver {
	private RequestHandler requestHandler;
	private Notification notification = new Notification();
	protected MyLogger Logger = MyLogger.getLogger(OnlineTransactions.class);
	private Registration registration;

	private Grid<TransactionPortal> grid;
	private Label noTransactionLabel;

//	private ListDataProvider<TransactionPortal> dataProvider;
	private DetailsDrawer detailsDrawer;
//	private String uploadDocumentStringData;
//	private String uploadDocumentName;
	private TransactionPortal selectedItem;

	private Tab details;
	private Tab refundMoney ;
	private Tabs tabs;

	private List<TransactionPortal> transactionPortalList;


	@Override
	protected void onAttach(AttachEvent attachEvent) {
		UI.getCurrent().getPage().setTitle(getTranslation("main.OnlineTransactions"));

		try {
			super.onAttach(attachEvent);
			initAppBar();
			createMainInstructions();

			attachEvent.getUI().setPollInterval(10000);
//			attachEvent.getUI().addPollListener( e -> {
//				this.grid.setItems(paymentsMonitoringAPICall(MainLayout.get().getAppBar().getSelectedTab().getLabel().toUpperCase().replaceAll("","")));
//			});

			registration = attachEvent.getUI().addPollListener( e -> {
				List<TransactionPortal>transactionPortalList =  paymentsMonitoringAPICall(MainLayout.get().getAppBar().getSelectedTab().getLabel().toUpperCase().replaceAll("",""));
				if(transactionPortalList.size() > 0){
					this.grid.setVisible(true);
					this.grid.setItems(transactionPortalList);
					this.noTransactionLabel.setVisible(false);
				}
				else{
					this.grid.setVisible(false);
					this.noTransactionLabel.setVisible(true);
				}
//				this.grid.setItems(paymentsMonitoringAPICall(MainLayout.get().getAppBar().getSelectedTab().getLabel().toUpperCase().replaceAll("","")));
//				this.grid.setItems(paymentsMonitoringAPICall(MainLayout.get().getAppBar().getSelectedTab().getLabel().toUpperCase().replaceAll("","")));
			});


		}catch(Exception e){
			Logger.error("Error in making view (OnlineTransactions) \n", e.toString());
//			e.printStackTrace();
		}

//		filter();
	}

	private void createMainInstructions(){
//		this.dataProvider = DataProvider.ofCollection(paymentsMonitoringAPICall(MainLayout.get().getAppBar().getSelectedTab().getLabel().toUpperCase().replaceAll("","")));

		setViewContent(createContent());
		setViewDetails(createDetailsDrawer());
		detailsDrawer.hide();

	}

	private void initAppBar() {
		AppBar appBar = MainLayout.get().getAppBar();
		for (EnumCaptions.TransactionStatusEnum transactionLogStatusStatus : EnumCaptions.TransactionStatusEnum.values()) {
			appBar.addTab(getTranslation(transactionLogStatusStatus.getValue()));
		}
		appBar.addTabSelectionListener(e -> {
//			createMainInstructions();
			filter();
			detailsDrawer.hide();
		});
		appBar.centerTabs();
	}

	private Component createContent() {
		this.noTransactionLabel = new Label(getTranslation("OnlineTransactions.Notification.NoTransactionFound"));
		this.noTransactionLabel.setVisible(false);

		FlexBoxLayout content = new FlexBoxLayout(createGrid(), this.noTransactionLabel );
		content.setBoxSizing(BoxSizing.BORDER_BOX);
		content.setHeightFull();
		content.setPadding(Horizontal.RESPONSIVE_X, Top.RESPONSIVE_X);
		return content;
	}

	private Grid createGrid() {
		grid = new Grid<>();

		grid.setSelectionMode(Grid.SelectionMode.SINGLE);
		grid.addItemClickListener(event -> {
			this.selectedItem = event.getItem();
			showDetails(this.selectedItem);
		});

//		grid.setDataProviderAndUpdateGrid(this.dataProvider);
//		grid.setItems(paymentsMonitoringAPICall(MainLayout.get().getAppBar().getSelectedTab().getLabel().toUpperCase().replaceAll("","")));
		grid.setHeightByRows(true);

		grid.setVisible(false);

		this.transactionPortalList = paymentsMonitoringAPICall(MainLayout.get().getAppBar().getSelectedTab().getLabel().toUpperCase().replaceAll("",""));
		if(this.transactionPortalList.size() > 0){
			grid.setItems(transactionPortalList);
			grid.setVisible(true);
		}

//		grid.setHeightFull();
//		grid.setItems(paymentsMonitoringAPICall(MainLayout.get().getAppBar().getSelectedTab().getLabel().toUpperCase().replaceAll("","")));

		Header referenceNumberHeader = new Header();
		referenceNumberHeader.addClassName("form-header");
		referenceNumberHeader.setText(getTranslation("OnlineTransactions.ReferenceNumber"));
		grid.addColumn(TransactionPortal::getTxnRefNumber)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setFrozen(true)
				.setHeader(referenceNumberHeader)
				.setSortable(true);

		if( ((	(userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUPER_AGENT.getKey()))){
//            Header agentIDHeader = new Header();
//            agentIDHeader.addClassName("form-header");
//            agentIDHeader.setText(getTranslation("OnlineTransactions.AgentID"));
//            grid.addColumn(TransactionPortal::getAgentid)
//                    .setAutoWidth(true)
//                    .setFlexGrow(0)
//                    .setHeader(agentIDHeader)
//                    .setSortable(true);

			Header businessNameHeader = new Header();
			businessNameHeader.addClassName("form-header");
			businessNameHeader.setText(getTranslation("Reporting.businessname"));
			grid.addColumn(TransactionPortal::getBusinessname)
					.setAutoWidth(true)
					.setFlexGrow(0)
					.setHeader(businessNameHeader)
					.setSortable(true);
        }

		Header tranTypeHeader = new Header();
		tranTypeHeader.addClassName("form-header");
		tranTypeHeader.setText(getTranslation("OnlineTransactions.TransactionType"));
		grid.addColumn(TransactionPortal::getTrantype)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(tranTypeHeader)
				.setSortable(true);



		Header transactionCurrencyHeader = new Header();
		transactionCurrencyHeader.addClassName("form-header");
		transactionCurrencyHeader.setText(getTranslation("OnlineTransactions.Currency"));
		grid.addColumn(new ComponentRenderer<>(this::createCurrency))
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(transactionCurrencyHeader)
				.setTextAlign(ColumnTextAlign.END);

		Header transactionAmountHeader = new Header();
		transactionAmountHeader.addClassName("form-header");
		transactionAmountHeader.setText(getTranslation("OnlineTransactions.TransactionAmount"));
		grid.addColumn(new ComponentRenderer<>(this::createTransactionAmountBalance))
				.setAutoWidth(true)
				.setHeader(transactionAmountHeader);

		Header transactionCommissionHeader = new Header();
        transactionCommissionHeader.addClassName("form-header");
        transactionCommissionHeader.setText(getTranslation("OnlineTransactions.Commission"));
		grid.addColumn(new ComponentRenderer<>(this::createTransactionCommission))
				.setAutoWidth(true)
				.setHeader(transactionCommissionHeader);


		Header dateTimeHeader = new Header();
		dateTimeHeader.addClassName("form-header");
		dateTimeHeader.setText(getTranslation("OnlineTransactions.DateTime"));
		grid.addColumn(new LocalDateTimeRenderer<>(TransactionPortal:: getDateTimeTranDT, DateTimeFormatter.ofPattern("HH:mm:ss MMM dd, YYYY").withLocale(new Locale("en"))))
				.setAutoWidth(true)
//				.setWidth("150px")
				.setComparator(TransactionPortal::getTranDateTime)
				.setFlexGrow(0)
				.setHeader(dateTimeHeader)
				.setTextAlign(ColumnTextAlign.END);



//		grid.addColumn(new ComponentRenderer<>(this::createRespCode))
		ComponentRenderer<Badge, TransactionPortal> RespCodeBadgeRenderer = new ComponentRenderer<>(
				transactionPortal1 -> {
					EnumCaptions.TransactionResponseCodeEnum transactionResponseCodeEnum = transactionPortal1.getTransactionResponseCodeEnumName();
					Badge badge = new Badge(getTranslation(transactionResponseCodeEnum.getName()), transactionResponseCodeEnum.getTheme());
//					UIUtils.setTooltip(transactionResponseCodeEnum.getDesc(), badge);
					return badge;
				}
		);
		Header statusHeader = new Header();
		statusHeader.addClassName("form-header");
		statusHeader.setText(getTranslation("OnlineTransactions.Status"));
		grid.addColumn(RespCodeBadgeRenderer)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(statusHeader)
				.setTextAlign(ColumnTextAlign.END);

		//		grid.addColumn(new ComponentRenderer<>(this::createRespCode))
		ComponentRenderer<Badge, TransactionPortal> PaymentMethodBadgeRenderer = new ComponentRenderer<>(
				transactionPortal1 -> {
					EnumCaptions.TransactionPaymentMethodEnum transactionPaymentMethodEnum = transactionPortal1.getTransactionPaymentMethodEnumName();
					Badge badge = new Badge(getTranslation(transactionPaymentMethodEnum.getName()), transactionPaymentMethodEnum.getTheme());
//					UIUtils.setTooltip(transactionPaymentMethodEnum.getDesc(), badge);
					return badge;
				}
		);
		Header paymentMethodHeader = new Header();
		paymentMethodHeader.addClassName("form-header");
		paymentMethodHeader.setText(getTranslation("OnlineTransactions.PaymentMethod"));
//		grid.addColumn(TransactionPortal::getPaymentMethod)
		grid.addColumn(PaymentMethodBadgeRenderer)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(paymentMethodHeader)
				.setTextAlign(ColumnTextAlign.END);



		return grid;
	}

	private Component createCurrency(TransactionPortal transactionPortal) {
		ListItem item = new ListItem((transactionPortal.getTranCurrency() != null && !transactionPortal.getTranCurrency().equals("")) ? transactionPortal.getTranCurrency() : "No Currency");
		item.setPadding(Vertical.XS);
		item.setSpacing(Right.M);
		return item;
	}

	private Component createTransactionCommission(TransactionPortal transactionPortal) {
		ListItem item = new ListItem(transactionPortal.getCommission() != null ? UIUtils.formatAmount(transactionPortal.getCommission()) : "");
		item.setPadding(Vertical.XS);
		item.setSpacing(Right.M);
		return item;
	}


	private Component createTransactionAmountBalance(TransactionPortal transactionPortal) {
		ListItem item = new ListItem(transactionPortal.getAmountTran() != null ? UIUtils.formatAmount(transactionPortal.getAmountTran()): "");
		item.setPadding(Vertical.XS);
		item.setSpacing(Right.M);
		return item;
	}

	private Component createToWallet(BulkPaymentTransaction transactionPortal) {
		ListItem item = new ListItem(transactionPortal.getTowallet() != null ? transactionPortal.getTowallet(): "Not available");
		item.setPadding(Vertical.XS);
		item.setSpacing(Right.M);
		return item;
	}

	private DetailsDrawer createDetailsDrawer() {
		detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

		// Header
		this.details = new Tab(getTranslation("OnlineTransactions.Details"));
		this.details.addClassNames("tab-bar__heading");

		this.refundMoney = new Tab(getTranslation("OnlineTransactions.RefundMoney"));
		this.refundMoney.addClassNames("tab-bar__heading");


		this.tabs = new Tabs(this.details, this.refundMoney);
		this.tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);

		tabs.addSelectedChangeListener(e -> {
			Tab selectedTab = tabs.getSelectedTab();
			if (selectedTab.equals(this.details)) {
				detailsDrawer.setContent(createDetails(this.selectedItem));
			} else if (selectedTab.equals(this.refundMoney)) {
				detailsDrawer.setContent(createRefundOuter(this.selectedItem));
			}
		});



		DetailsDrawerHeader detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("OnlineTransactions.PaymentDetails"), tabs);
		detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
			detailsDrawer.hide();
		} );
		detailsDrawer.setHeader(detailsDrawerHeader);
		return detailsDrawer;
	}



	private void showDetails(TransactionPortal transactionLog) {
		grid.select(transactionLog);
		detailsDrawer.setContent(createDetails(transactionLog));
		tabs.setSelectedTab(this.details);
		detailsDrawer.show();
	}

	private Component createDetails(TransactionPortal transactionLog) {
		ListItem referenceNumber = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				transactionLog.getTxnRefNumber(), getTranslation("OnlineTransactions.ReferenceNumber"));
		referenceNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		referenceNumber.getContent().setSpacing(Bottom.XS);

//        ListItem agentID = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY_DEPOSIT),
//                transactionLog.getAgentid(), getTranslation("OnlineTransactions.FromAgent"));
//        agentID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        agentID.getContent().setSpacing(Bottom.XS);
//
//        ListItem destAgentID = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY_WITHDRAW),
//                transactionLog.getDestagentid(), getTranslation("OnlineTransactions.ToAgent"));
//        destAgentID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        destAgentID.getContent().setSpacing(Bottom.XS);

//		ListItem fromAgentBusinessName = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY_DEPOSIT),
//				transactionLog.getBusinessname() + " :" + transactionLog.getAddress(), getTranslation("Reporting.FromAgent"));
//		fromAgentBusinessName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//		fromAgentBusinessName.getContent().setSpacing(Bottom.XS);
//
//		ListItem destAgentBusinessName = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY_WITHDRAW),
//				transactionLog.getDestbusinessname() + " :" + transactionLog.getDestaddress(), getTranslation("Reporting.ToAgent"));
//		destAgentBusinessName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//		destAgentBusinessName.getContent().setSpacing(Bottom.XS);

//		String businessName = transactionLog.getBusinessname() != null ?
//				transactionLog.getBusinessname() +
//				((transactionLog.getAddress() != null && !transactionLog.getAddress().equals("")) ? (" : " + transactionLog.getAddress()) : "")
//				: "";

		ListItem fromAgentBusinessName = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY_DEPOSIT),
				transactionLog.getBusinessname() != null ?
						transactionLog.getBusinessname() +
								((transactionLog.getAddress() != null && !transactionLog.getAddress().equals("")) ? (" : " + transactionLog.getAddress()) : "")
						: "",
				getTranslation("OnlineTransactions.FromAgent"));
		fromAgentBusinessName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		fromAgentBusinessName.getContent().setSpacing(Bottom.XS);


		String destBusinessName = transactionLog.getDestbusinessname() != null ?
				transactionLog.getDestbusinessname() +
				((transactionLog.getDestaddress() != null && !transactionLog.getDestaddress().equals("")) ? (" : " + transactionLog.getDestaddress()) : "")
				: "";

		ListItem destAgentBusinessName = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY_WITHDRAW),
				destBusinessName != null  ? destBusinessName : "",
				getTranslation("OnlineTransactions.ToAgent"));
		destAgentBusinessName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		destAgentBusinessName.getContent().setSpacing(Bottom.XS);
		destAgentBusinessName.setVisible(!((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.DIRECT_AGENT.getKey()));




		ListItem tranType = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.TAG),
				transactionLog.getTrantype(), getTranslation("OnlineTransactions.TransactionType"));
		tranType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		tranType.getContent().setSpacing(Bottom.XS);

		ListItem dateTime = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR),
				transactionLog.getDateTimeTranDT().format(DateTimeFormatter.ofPattern("HH:mm:ss MMM dd, YYYY").withLocale(new Locale("en")))
				, getTranslation("OnlineTransactions.DateTime"));
		dateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		dateTime.getContent().setSpacing(Bottom.XS);

		ListItem transactionAmount = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.COIN_PILES),
				transactionLog.getAmountTran()!= null ? UIUtils.formatAmount(transactionLog.getAmountTran()) : "", getTranslation("OnlineTransactions.TransactionAmount"));
		transactionAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		transactionAmount.getContent().setSpacing(Bottom.XS);

		ListItem transactionStatus = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.COG_O),
				getTranslation(EnumCaptions.TransactionResponseCodeEnum.valueOfKey(transactionLog.getRespCode()).getName()),
				getTranslation("OnlineTransactions.Status"));
		transactionStatus.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		transactionStatus.getContent().setSpacing(Bottom.XS);

		ListItem RefundReason = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.BOOK),
				transactionLog.getRefundMemo(), getTranslation("OnlineTransactions.RefundMemo"));
		RefundReason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		RefundReason.getContent().setSpacing(Bottom.XS);
		RefundReason.setVisible(
				EnumCaptions.TransactionResponseCodeEnum.valueOfKey(transactionLog.getRespCode()).equals(EnumCaptions.TransactionResponseCodeEnum.REFUND)
		);


		ListItem paymentMethod = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.ARCHIVES),
				getTranslation(EnumCaptions.TransactionPaymentMethodEnum.valueOfKey(transactionLog.getPaymentMethod()).getName()),
				getTranslation("OnlineTransactions.PaymentMethod"));
		paymentMethod.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		paymentMethod.getContent().setSpacing(Bottom.XS);

		ListItem currency = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.DIAMOND_O),
				transactionLog.getTranCurrency(), getTranslation("OnlineTransactions.TransactionCurrency"));
		currency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		currency.getContent().setSpacing(Bottom.XS);

		Div details = new Div(referenceNumber, fromAgentBusinessName, destAgentBusinessName,tranType, dateTime, transactionAmount, transactionStatus, RefundReason, paymentMethod, currency);
		details.addClassName(LumoStyles.Padding.Vertical.S);
		return details;
	}

	private Component createRefundOuter(TransactionPortal transactionPortal){
		if(transactionPortal.getTransactionResponseCodeEnumName().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED)
				&& ((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentID().equals(transactionPortal.getAgentid())
		){
			return createRefund(transactionPortal);
		}

		if(transactionPortal.getTransactionResponseCodeEnumName().equals(EnumCaptions.TransactionResponseCodeEnum.REFUND)
				&& ((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentID().equals(transactionPortal.getAgentid())
		){
			return createRefundedDownload(transactionPortal);
		}

		VerticalLayout fallback = new VerticalLayout(new Label(getTranslation("OnlineTransactions.Notification.CannotRefund")));
		return fallback;
	}

	private VerticalLayout createRefundedDownload(TransactionPortal transactionPortal){
		//Refund View
//		Label memoRead = new Label("Refund Memo:  "+ transactionPortal.getRefundMemo());
		TextArea memoRead = new TextArea(getTranslation("OnlineTransactions.RefundMemo"));
		memoRead.setValue(transactionPortal.getRefundMemo());
		memoRead.getStyle().set("minHeight", "200px");
		memoRead.setWidthFull();
		memoRead.setReadOnly(true);

//		Button downloadRefundDocument = new Button("Download Refund Document", event -> {
//			try {
//				ByteArrayInputStream temp = new ByteArrayInputStream(convertToBytes(transactionPortal));
//				final StreamResource resource = new StreamResource(transactionPortal.getRefundDocumentName(),
//						() -> temp);
//				final StreamRegistration registration = VaadinSession.getCurrent().getResourceRegistry().registerResource(resource);
//				UI.getCurrent().getPage().setLocation(registration.getResourceUri());
//			}catch(Exception e){
//				e.printStackTrace();
//			}
//		});
//		downloadRefundDocument.setEnabled((transactionPortal.getTransactionResponseCodeEnumName().equals(EnumCaptions.TransactionResponseCodeEnum.REFUND)) && (transactionPortal.getRefundDocumentBase64() !=null && !transactionPortal.getRefundDocumentBase64().equals("")) ? true : false);
//		return new VerticalLayout(memoRead, downloadRefundDocument);

		return new VerticalLayout(memoRead);

	}

	private FormLayout createRefund(TransactionPortal transactionPortal) {
//		Boolean isRefunded = transactionPortal.getTransactionResponseCodeEnumName().equals(EnumCaptions.TransactionResponseCodeEnum.REFUND);
		Binder<TransactionRefund> binder = new Binder<>();

//		TextField memo = new TextField();
//		memo.setRequiredIndicatorVisible(true);
//		memo.setRequired(true);

		TextArea memo = new TextArea();
		memo.getStyle().set("minHeight", "200px");
		memo.setRequiredIndicatorVisible(true);
		memo.setRequired(true);
		memo.setWidthFull();

//		MemoryBuffer buffer = new MemoryBuffer();
//		Upload upload = new Upload(buffer);
//		upload.setAutoUpload(true);
//		upload.setMaxFileSize(512000);
//		upload.setMaxFiles(1);
//		upload.addSucceededListener(event -> {
//			try {
//				uploadDocumentStringData = convertStreamToString(buffer.getInputStream());
//				uploadDocumentName = buffer.getFileName();
//			} catch (IOException ex) {
////				Logger.getLogger(MembersAccount.class.getName()).log(Level.SEVERE, null, ex);
//				ex.printStackTrace();
//			}
//		});
//		upload.addClassName("custom-upload-button");

		PasswordField pin = new PasswordField();
		pin.setRequiredIndicatorVisible(true);
		pin.setRequired(true);
		pin.setClearButtonVisible(false);
		pin.setMaxLength(4);
		pin.setMinLength(4);

		binder.forField(memo)
				.withValidator(new StringLengthValidator(
						getTranslation("OnlineTransactions.Notification.MemoLength") + " (min: 10, max: 250)", 10, 250))
				.bind(TransactionRefund::getMemo, TransactionRefund::setMemo);
		binder.forField(pin)
				.withValidator(new StringLengthValidator(
						getTranslation("main.Notification.PinLength") + "(4)", 4, 4))
				.bind(TransactionRefund::getPin, TransactionRefund::setPin);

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
		form.addFormItem(memo, getTranslation("OnlineTransactions.Memo"));
		form.addFormItem(pin, getTranslation("main.PIN"));
//		form.addFormItem(upload ,"Document (Max Size: 512Kb)");

//		Button save = UIUtils.createPrimaryButton("Refund");
//		Button cancel = UIUtils.createTertiaryButton("Cancel");

		Button save = UIUtils.createPrimaryButton(getTranslation("OnlineTransactions.Refund"));
		save.addClassName("custom-primary-button");
		Button cancel = UIUtils.createPrimaryButton(getTranslation("main.Cancel"));
		cancel.addClassName("custom-secondary-button");


		save.addClickListener(e -> {
//			Custom Validation to check if any field is null
			if(memo.getValue() !=null && !memo.getValue().equals("")
					&& pin.getValue() != null && !pin.getValue().equals("")
			) {


				if (binder.isValid()) {
//					TransactionRefund transactionRefund = new TransactionRefund(transactionPortal , memo.getValue(), uploadDocumentStringData , uploadDocumentName , LocalDateTime.now().toString(), pin.getValue());

					TransactionRefund transactionRefund = new TransactionRefund();
					transactionRefund.setMemo(memo.getValue());
					transactionRefund.setTransactionPortal(transactionPortal);
					transactionRefund.setPin(pin.getValue());
					transactionRefund.setUploadDateTime(LocalDateTime.now().toString());
					paymentRefundAPICall(transactionRefund);

					this.transactionPortalList = paymentsMonitoringAPICall(MainLayout.get().getAppBar().getSelectedTab().getLabel().toUpperCase().replaceAll("",""));
					dataProviderChange(this.transactionPortalList);

				}
				//Remove Block later because this block may never be used
				else {
					BinderValidationStatus<TransactionRefund> validate = binder.validate();
					String errorText = validate.getFieldValidationStatuses()
							.stream().filter(BindingValidationStatus::isError)
							.map(BindingValidationStatus::getMessage)
							.map(Optional::get).distinct()
							.collect(Collectors.joining(", "));

					this.notification.setText(errorText);
					this.notification.setDuration(10000);
					this.notification.setPosition(Notification.Position.BOTTOM_END);
					this.notification.setOpened(true);
				}
			}else{
				this.notification.setText(getTranslation("main.KindlyProvideInformationError"));
				this.notification.setDuration(10000);
				this.notification.setPosition(Notification.Position.BOTTOM_END);
				this.notification.setOpened(true);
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

	public List<TransactionPortal> paymentsMonitoringAPICall(String name){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntity = requestHandler.paymentsMonitoringAPICall(name);
		return (agentPortalWsEntity.getTransactionportallist() != null  ) ? agentPortalWsEntity.getTransactionportallist() : new ArrayList<>();
}


	public void paymentRefundAPICall(TransactionRefund transactionRefund){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntity = requestHandler.paymentRefundAPICall(transactionRefund);
		if (agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
			notification.setText(getTranslation("OnlineTransactions.Notification.RefundSuccessful"));
			notification.setDuration(10000);
			notification.setPosition(Notification.Position.BOTTOM_START);
			notification.setOpened(true);
//			grid.setItems(agentPortalWsEntity.getTransactionportallist());
			detailsDrawer.hide();
		}
	}

	String convertStreamToString(InputStream is) throws IOException {
		byte[] targetArray = IOUtils.toByteArray(is);
//		String temp99 = Base64.getEncoder().encodeToString(targetArray);
		return Base64.getEncoder().encodeToString(targetArray);
	}

	byte[] convertToBytes(TransactionPortal transactionPortal) throws IOException {
//		byte[] temp = Base64.getDecoder().decode(transactionPortal.getRefundDocument());
		return  Base64.getDecoder().decode(transactionPortal.getRefundDocumentBase64());
	}


	@Override
	public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
		if(	!(((ViewPriviledges) VaadinSession.getCurrent().getAttribute("viewPriviledges")).getOnlineTransactions().equals("1"))	){
			beforeEnterEvent.forwardTo(Home.class);
			Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
		}
	}

	private void filter() {
		Tab selectedTab = MainLayout.get().getAppBar().getSelectedTab();

//		if(((CombinedDashboardGraph) SpringVaadinSession.getCurrent().getAttribute("combinedDashboardGraph")) != null){
//			this.combinedDashboardGraph = (CombinedDashboardGraph) SpringVaadinSession.getCurrent().getAttribute("combinedDashboardGraph");
//			SpringVaadinSession.getCurrent().setAttribute("combinedDashboardGraph", null);
//		}
//		else {
		if (selectedTab != null) {
			grid.setItems(paymentsMonitoringAPICall(MainLayout.get().getAppBar().getSelectedTab().getLabel().toUpperCase()));
		}
//		}

	}


	private void dataProviderChange(List<TransactionPortal> transactionPortalList) {
//		if(grid == null && transactionPortalList.size()>0) {
//			flexBoxLayout.add(createGrid());
////			verticalLayout.add(createGrid());
//		}
		grid.setItems(transactionPortalList);

//		if(!(transactionPortalList.size() > 0)){
//			grid.setVisible(false);
//		}
	}


	@Override
	public void beforeLeave(BeforeLeaveEvent event) {
		// Turn off  Refresh
		if (registration != null) {
			registration.remove();
		}
	}
}
