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
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Right;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.TabsVariant;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.timepicker.TimePicker;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.data.renderer.LocalDateTimeRenderer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;
import org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.InputStream;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

//@PageTitle("Agent - Agent Transfers")
@Route(value = "agenttoagenttransfers", layout = MainLayout.class)
public class SuperAgentPerspectiveAgentToAgentTransfers extends SplitViewFrame implements BeforeEnterObserver {
	private RequestHandler requestHandler;
	private Notification notification = new Notification();
	protected MyLogger Logger = MyLogger.getLogger(SuperAgentPerspectiveAgentToAgentTransfers.class);

	private Grid<TransactionPortal> grid;
	private DetailsDrawer detailsDrawer;
	private String uploadDocumentStringData;
	private String uploadDocumentName;
	private TransactionPortal selectedItem;
	private List<TransactionPortal> transactionPortalList = new ArrayList<>();
	private FlexBoxLayout flexBoxLayout;
	private List<AgentListObj> subAgentInformationList;


	@Override
	protected void onAttach(AttachEvent attachEvent) {
		try {
			UI.getCurrent().getPage().setTitle(getTranslation("main.AgentAgentTransfers"));

			subAgentInformationList = getSubAgentsListAPICall();
			super.onAttach(attachEvent);
			createMainInstructions();
		}catch(Exception e){
			Logger.error("Error in making view (Super Agent Perspective Agent - Agent Transfers) \n", e.toString());
			e.printStackTrace();
		}
	}

	private void createMainInstructions(){
		setViewContent(createContent());
		setViewDetails(createDetailsDrawer());
		detailsDrawer.hide();
	}

	private Component createContent(){
		flexBoxLayout = new FlexBoxLayout(createSearchForm());
		flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
		flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
		flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
		return flexBoxLayout;
	}

	private Component createSearchForm() {
		FlexBoxLayout content = new FlexBoxLayout(createTransferSearchForm());
		content.setPadding(Horizontal.XS, Vertical.S);
		return content;
	}


	private Grid createGrid() {
		grid = new Grid<>();

		grid.setSelectionMode(Grid.SelectionMode.SINGLE);
		grid.addItemClickListener(event -> {
			this.selectedItem = event.getItem();
			showDetails(this.selectedItem);
		});

		grid.setItems(this.transactionPortalList);
		grid.setHeightByRows(true);

		Header referenceNumberHeader = new Header();
		referenceNumberHeader.addClassName("form-header");
		referenceNumberHeader.setText(getTranslation("AgentAgentTransfers.ReferenceNumber"));
		grid.addColumn(TransactionPortal::getTxnRefNumber)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setFrozen(true)
				.setHeader(referenceNumberHeader)
				.setSortable(true);

//		Header fromSubAgentIDHeader = new Header();
//		fromSubAgentIDHeader.addClassName("form-header");
//		fromSubAgentIDHeader.setText("From Sub-Agent");
//		grid.addColumn(TransactionPortal::getFromSubAgent)
//				.setAutoWidth(true)
//				.setFlexGrow(0)
//				.setHeader(fromSubAgentIDHeader)
//				.setSortable(true);

		Header fromSubAgentIDHeader = new Header();
		fromSubAgentIDHeader.addClassName("form-header");
		fromSubAgentIDHeader.setText(getTranslation("AgentAgentTransfers.FromSubAgent"));
		grid.addColumn(new ComponentRenderer<>(this::createFromSubAgent))
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(fromSubAgentIDHeader)
				.setSortable(true);

		Header toSubAgentIDHeader = new Header();
		toSubAgentIDHeader.addClassName("form-header");
		toSubAgentIDHeader.setText(getTranslation("AgentAgentTransfers.ToSubAgent"));
		grid.addColumn(new ComponentRenderer<>(this::createToSubAgent))
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(toSubAgentIDHeader)
				.setSortable(true);

		Header transactionCurrencyHeader = new Header();
		transactionCurrencyHeader.addClassName("form-header");
		transactionCurrencyHeader.setText(getTranslation("AgentAgentTransfers.Currency"));
		grid.addColumn(TransactionPortal::getTranCurrency)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(transactionCurrencyHeader)
				.setTextAlign(ColumnTextAlign.END);

		Header transactionAmountHeader = new Header();
		transactionAmountHeader.addClassName("form-header");
		transactionAmountHeader.setText(getTranslation("AgentAgentTransfers.Amount"));
		grid.addColumn(new ComponentRenderer<>(this::createTransactionAmountBalance))
				.setAutoWidth(true)
				.setHeader(transactionAmountHeader);

		Header dateTimeHeader = new Header();
		dateTimeHeader.addClassName("form-header");
		dateTimeHeader.setText(getTranslation("AgentAgentTransfers.DateTime"));
		grid.addColumn(new LocalDateTimeRenderer<>(TransactionPortal:: getDateTimeTranDT, DateTimeFormatter.ofPattern("HH:mm:ss MMM dd, YYYY").withLocale(new Locale("en"))))
				.setAutoWidth(true)
//				.setWidth("100px")
				.setComparator(TransactionPortal::getTranDateTime)
				.setFlexGrow(0)
				.setHeader(dateTimeHeader)
				.setTextAlign(ColumnTextAlign.END);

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
		statusHeader.setText(getTranslation("AgentAgentTransfers.Status"));
		grid.addColumn(RespCodeBadgeRenderer)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(statusHeader)
				.setTextAlign(ColumnTextAlign.END);

//		ComponentRenderer<Badge, TransactionPortal> PaymentMethodBadgeRenderer = new ComponentRenderer<>(
//				transactionPortal1 -> {
//					EnumCaptions.TransactionPaymentMethodEnum transactionPaymentMethodEnum = transactionPortal1.getTransactionPaymentMethodEnumName();
//					Badge badge = new Badge(transactionPaymentMethodEnum.getName(), transactionPaymentMethodEnum.getTheme());
//					UIUtils.setTooltip(transactionPaymentMethodEnum.getDesc(), badge);
//					return badge;
//				}
//		);
//		Header paymentMethodHeader = new Header();
//		paymentMethodHeader.addClassName("form-header");
//		paymentMethodHeader.setText("Payment Method");
//		grid.addColumn(PaymentMethodBadgeRenderer)
//				.setAutoWidth(true)
//				.setFlexGrow(0)
//				.setHeader(paymentMethodHeader)
//				.setTextAlign(ColumnTextAlign.END);


		return grid;
	}

	private Component createTransactionAmountBalance(TransactionPortal transactionPortal) {
		ListItem item = new ListItem(UIUtils.formatAmount(transactionPortal.getAmountTran()));
		item.setPadding(Vertical.XS);
		item.setSpacing(Right.M);
		return item;
	}

	private Component createToSubAgent(TransactionPortal transactionPortal) {
		ListItem item = new ListItem(transactionPortal.getDestagentid());
//		item.setPadding(Vertical.XS);
//		item.setSpacing(Right.M);
		return item;
	}

	private Component createFromSubAgent(TransactionPortal transactionPortal) {
//		ListItem item = new ListItem(transactionPortal.getAgentid());
		ListItem item = new ListItem(transactionPortal.getBusinessname());
//		item.setPadding(Vertical.XS);
//		item.setSpacing(Right.M);
		return item;
	}

	private Tabs createTabs(){
		// Header
		Tab details = new Tab(getTranslation("AgentAgentTransfers.Details"));
		details.addClassNames("tab-bar__heading");

//		Tab refundMoney = new Tab("Refund Money");
//		refundMoney.addClassNames("tab-bar__heading");

//		Tabs tabs = new Tabs(details, refundMoney);
		Tabs tabs = new Tabs(details);
		tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);

		tabs.setSelectedIndex(0);

		tabs.addSelectedChangeListener(e -> {
			Tab selectedTab = tabs.getSelectedTab();
			if (selectedTab.equals(details)) {
//				tabs.setSelectedIndex(0);
				detailsDrawer.setContent(createDetails(this.selectedItem));
			}
//			else if (selectedTab.equals(refundMoney)) {
////				tabs.setSelectedIndex(1);
//				detailsDrawer.setContent(createRefundOuter(this.selectedItem));
//			}
		});

		return tabs;
	}

	private DetailsDrawer createDetailsDrawer() {
		detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

		DetailsDrawerHeader detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("AgentAgentTransfers.TransfersDetails"), createTabs());
		detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
			detailsDrawer.hide();
		} );
		detailsDrawer.setHeader(detailsDrawerHeader);
		return detailsDrawer;
	}

	private void showDetails(TransactionPortal transactionLog) {
		grid.select(transactionLog);
		detailsDrawer.setContent(createDetails(transactionLog));
		detailsDrawer.show();
	}

	private Component createDetails(TransactionPortal transactionLog) {
		ListItem referenceNumber = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				transactionLog.getTxnRefNumber(), getTranslation("AgentAgentTransfers.ReferenceNumber"));
		referenceNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		referenceNumber.getContent().setSpacing(Bottom.XS);

		ListItem dateTime = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR),
				transactionLog.getDateTimeTranDT().format(DateTimeFormatter.ofPattern("HH:mm:ss MMM dd, YYYY").withLocale(new Locale("en")))
				, getTranslation("AgentAgentTransfers.DateTime"));
		dateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		dateTime.getContent().setSpacing(Bottom.XS);

		ListItem transactionAmount = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.COIN_PILES),
				UIUtils.formatAmount(transactionLog.getAmountTran()), getTranslation("AgentAgentTransfers.Amount"));
		transactionAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		transactionAmount.getContent().setSpacing(Bottom.XS);

		ListItem transactionStatus = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.COG_O),
				getTranslation(EnumCaptions.TransactionResponseCodeEnum.valueOfKey(transactionLog.getRespCode()).getName()),
				getTranslation("AgentAgentTransfers.Status"));
		transactionStatus.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		transactionStatus.getContent().setSpacing(Bottom.XS);

		ListItem RefundReason = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.BOOK),
				transactionLog.getRefundMemo(), getTranslation("AgentAgentTransfers.RefundMemo"));
		RefundReason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		RefundReason.getContent().setSpacing(Bottom.XS);
		RefundReason.setVisible(
				EnumCaptions.TransactionResponseCodeEnum.valueOfKey(transactionLog.getRespCode()).equals(EnumCaptions.TransactionResponseCodeEnum.REFUND.getKey())
		);

		ListItem currency = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.DIAMOND_O),
				transactionLog.getTranCurrency(), getTranslation("AgentAgentTransfers.TransactionCurrency"));
		currency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		currency.getContent().setSpacing(Bottom.XS);

//		ListItem fromSubAgent = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER),
//				transactionLog.getAgentid(), getTranslation("AgentAgentTransfers.FromSubAgent"));
//		fromSubAgent.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//		fromSubAgent.getContent().setSpacing(Bottom.XS);
//
//		ListItem toSubAgent = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER),
////				transactionLog.getToSubAgent().getSubAgentID(), "Sub Agent ID");
//				transactionLog.getDestagentid(), getTranslation("AgentAgentTransfers.ToSubAgent"));
//		toSubAgent.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//		toSubAgent.getContent().setSpacing(Bottom.XS);


//		String businessName = transactionLog.getBusinessname() != null ?
//				transactionLog.getBusinessname() +
//				((transactionLog.getAddress() != null && !transactionLog.getAddress().equals("")) ? (" : " + transactionLog.getAddress()) : "")
//				: "";

		ListItem fromSubAgent = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER),
				transactionLog.getBusinessname() != null ?
						transactionLog.getBusinessname() +
								((transactionLog.getAddress() != null && !transactionLog.getAddress().equals("")) ? (" : " + transactionLog.getAddress()) : "")
						: "",
						getTranslation("AgentAgentTransfers.FromSubAgent"));
//						" :" + transactionLog.getAddress(), getTranslation("AgentAgentTransfers.FromSubAgent"));
		fromSubAgent.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		fromSubAgent.getContent().setSpacing(Bottom.XS);

//		String destBusinessName = transactionLog.getDestbusinessname() != null ?
//				transactionLog.getDestbusinessname() +
//				((transactionLog.getDestaddress() != null && !transactionLog.getDestaddress().equals("")) ? (" : " + transactionLog.getDestaddress()) : "")
//				: "";

		ListItem toSubAgent = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER),
				transactionLog.getDestbusinessname() != null ?
						transactionLog.getDestbusinessname() +
								((transactionLog.getDestaddress() != null && !transactionLog.getDestaddress().equals("")) ? (" : " + transactionLog.getDestaddress()) : "")
						: "",
				getTranslation("AgentAgentTransfers.ToSubAgent"));
//					+ " :" + transactionLog.getDestaddress(),

				toSubAgent.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		toSubAgent.getContent().setSpacing(Bottom.XS);

//		for (ListItem item : new ListItem[]{referenceNumber, dateTime, transactionAmount, transactionStatus, paymentMethod, currency}) {
//			item.setReverse(true);
//			item.setWhiteSpace(WhiteSpace.PRE_LINE);
//		}

		Div details = new Div(referenceNumber, dateTime, currency, transactionAmount, fromSubAgent, toSubAgent, transactionStatus);
		details.addClassName(LumoStyles.Padding.Vertical.S);
		return details;
	}


	private FormLayout createTransferSearchForm() {
		Notification notification = new Notification();
		notification.setDuration(10000);
		notification.setPosition(Notification.Position.BOTTOM_START);

		Binder<TransactionSearch> binder = new Binder<>();

		TextField txnRefNumber = new TextField();
		txnRefNumber.setPlaceholder(getTranslation("AgentAgentTransfers.ReferenceNumber"));
		txnRefNumber.setRequiredIndicatorVisible(true);
		txnRefNumber.setRequired(true);

		DatePicker tranDateFrom = new DatePicker();
		tranDateFrom.setPlaceholder(getTranslation("AgentAgentTransfers.FromDate"));
		tranDateFrom.setClearButtonVisible(true);
		tranDateFrom.setRequired(true);
		tranDateFrom.setRequiredIndicatorVisible(true);

		TimePicker tranTimeFrom = new TimePicker();
		tranTimeFrom.setPlaceholder(getTranslation("AgentAgentTransfers.FromTime"));
		tranTimeFrom.setClearButtonVisible(true);

		DatePicker tranDateTo = new DatePicker();
		tranDateTo.setClearButtonVisible(true);
		tranDateTo.setRequired(true);
		tranDateTo.setRequiredIndicatorVisible(true);
		tranDateTo.setPlaceholder(getTranslation("AgentAgentTransfers.ToDate"));

		TimePicker tranTimeTo = new TimePicker();
		tranTimeTo.setClearButtonVisible(true);
		tranTimeTo.setPlaceholder(getTranslation("AgentAgentTransfers.ToTime"));

//		ComboBox<EnumCaptions.TransactionResponseCodeEnum> respCode = new ComboBox();
//		respCode.setDataProviderAndUpdateGrid(DataProvider.ofCollection(EnumCaptions.TransactionResponseCodeEnum.listOfValues()));
//		respCode.setItemLabelGenerator(EnumCaptions.TransactionResponseCodeEnum::getName);
//		respCode.setClearButtonVisible(true);
//		respCode.setPlaceholder("Status");

		ComboBox<String> tranCurrency = new ComboBox<>();
		tranCurrency.setItems("USD", "CDF");
		tranCurrency.setClearButtonVisible(true);
		tranCurrency.setPlaceholder(getTranslation("AgentAgentTransfers.TransactionCurrency"));

		ComboBox<AgentListObj> fromSubAgentList = new ComboBox<AgentListObj>();
//		fromSubAgentList.setItemLabelGenerator(AgentListObj::getAgentid);
		fromSubAgentList.setItemLabelGenerator(agentListObj -> agentListObj.getBusinessname() + " :" + agentListObj.getAddress());

		fromSubAgentList.setItems(this.subAgentInformationList.size() < 1 ? getSubAgentsListAPICall() : this.subAgentInformationList  );
		fromSubAgentList.setClearButtonVisible(true);
		fromSubAgentList.setPlaceholder(getTranslation("AgentAgentTransfers.FromSubAgent"));
		//		fromSubAgentList.setVisible(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUPER_AGENT.getKey()));


		ComboBox<AgentListObj> toSubAgentList = new ComboBox<AgentListObj>();
//		toSubAgentList.setItemLabelGenerator(AgentListObj::getAgentid);
		toSubAgentList.setItemLabelGenerator(agentListObj -> agentListObj.getBusinessname() + " :" + agentListObj.getAddress());
		toSubAgentList.setItems(this.subAgentInformationList.size() < 1 ? getSubAgentsListAPICall() : this.subAgentInformationList  );
		toSubAgentList.setClearButtonVisible(true);
		toSubAgentList.setPlaceholder(getTranslation("AgentAgentTransfers.ToSubAgent"));
//		toSubAgentList.setVisible(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUPER_AGENT.getKey()));




		// Form layout
		FormLayout form = new FormLayout();
		form.addClassNames(LumoStyles.Padding.Bottom.XS,
				LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
		form.setResponsiveSteps(
				new FormLayout.ResponsiveStep("0", 1,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("600px", 3,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("1024px", 4,
						FormLayout.ResponsiveStep.LabelsPosition.TOP));

		form.add(tranDateFrom, 1);
		form.add(tranTimeFrom ,1);
		form.add(tranDateTo, 1);
		form.add(tranTimeTo ,1);
		form.add(txnRefNumber,1);
//		form.add(respCode ,1);
		form.add(tranCurrency ,1);
		form.add(fromSubAgentList ,1);
		form.add(toSubAgentList ,1);
		form.addClassName("custom-form");

//		Button save = UIUtils.createPrimaryButton("Utility");
//		Button cancel = UIUtils.createErrorButton("Reset");

		Button save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
		save.addClassName("custom-primary-button");
		Button cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
		cancel.addClassName("custom-secondary-button");

		save.addClickListener(e -> {
			try {
				//Check if the compulsary fields are null
				if(
				(tranDateFrom.getValue() != null && tranDateTo.getValue() !=null) || (!txnRefNumber.getValue().equals(""))
//						|| (toSubAgentList.getValue() != null )
//						|| (fromSubAgentList.getValue() != null )
				) {

					//Check if the dates are inappropriate
					if ((tranDateFrom.getValue() != null && !tranDateFrom.getValue().equals(""))
							&& (tranDateTo.getValue() != null && !tranDateTo.getValue().equals(""))
							&& (tranDateTo.getValue().isBefore(tranDateFrom.getValue()) || tranDateTo.getValue().equals(tranDateFrom.getValue()))
					) {
						notification.setText(getTranslation("main.KindlyProvideAppropriateDateLength"));
						notification.setDuration(2000);
						notification.setPosition(Notification.Position.BOTTOM_END);
						notification.setOpened(true);
						throw new Exception("Kindly provide appropriate date lengths");
					}

					if (binder.isValid()) {
						TransactionSearch transactionSearch =
								new TransactionSearch(
										//Transaction Number
										(txnRefNumber.getValue() != null && !txnRefNumber.getValue().equals("")) ? txnRefNumber.getValue().toString().replaceAll("-", "") : null

										//Transaction Date Time From
										, (tranDateFrom.getValue() != null ? tranDateFrom.getValue().toString().replaceAll("-", "")
										.concat(tranTimeFrom.getValue() != null && !tranTimeFrom.getValue().equals("") ? tranTimeFrom.getValue().toString().replaceAll("-", "") : "000000") : null)

										//Transaction Date Time To
										, (tranDateTo.getValue() != null ? tranDateTo.getValue().toString().replaceAll("-", "")
										.concat((tranTimeTo.getValue() != null && !tranTimeFrom.getValue().equals("") ? tranTimeTo.getValue().toString().replaceAll("-", "") : "000000")) : null)

										//Response Code
//										, (respCode.getValue() != null && !respCode.getValue().equals("")) ? respCode.getValue().getKey() : null
										, null

										//Payment Method
										,  null

										//Transaction Currency
										, (tranCurrency.getValue() != null && !tranCurrency.getValue().equals("")) ? tranCurrency.getValue() : null

										//Sub Agent
//										, (toSubAgentList.getValue() != null && !toSubAgentList.getValue().equals("")) ? toSubAgentList.getValue().getAgentid() : null
										,  null

										//Ratings
										, null
								);

						if(fromSubAgentList.getValue() != null && !fromSubAgentList.getValue().equals("")) {
							transactionSearch.setFromSubAgent(fromSubAgentList.getValue().getAgentid());
						}

						if(toSubAgentList.getValue() != null && !toSubAgentList.getValue().equals("")) {
							transactionSearch.setToSubAgent(toSubAgentList.getValue().getAgentid());
						}

						this.transactionPortalList = transactionSearchAPICall(transactionSearch);
						dataProviderChange(this.transactionPortalList);
					}

					//Remove Block later because this block may never be used
					else {
						BinderValidationStatus<TransactionSearch> validate = binder.validate();
						String errorText = validate.getFieldValidationStatuses()
								.stream().filter(BindingValidationStatus::isError)
								.map(BindingValidationStatus::getMessage)
								.map(Optional::get).distinct()
								.collect(Collectors.joining(", "));

						notification.setText(errorText);
						notification.setOpened(true);
					}
				}else{
					notification.setText(getTranslation("main.KindlyProvideCompulsoryInformationDateTimeFiltersReferenceNumber"));
					notification.setPosition(Notification.Position.BOTTOM_END);
					notification.setOpened(true);
					throw new Exception("Kindly provide the compulsory information(Date Time Filters/ Reference Number)");
				}

			}catch(Exception ex){
					ex.printStackTrace();
			}
		});

		cancel.addClickListener(e -> {
			txnRefNumber.clear();
			tranCurrency.clear();
//			respCode.clear();
			tranDateFrom.clear();
			tranTimeFrom.clear();
			tranDateTo.clear();
			tranTimeTo.clear();

			toSubAgentList.clear();
			fromSubAgentList.clear();

			if(grid != null){grid.setItems(new ArrayList<>());}
		});

		// Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(save, cancel);
		actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
		form.add(actions,4);
		return form;
	}


	private List<TransactionPortal> transactionSearchAPICall(TransactionSearch transactionSearch){
		AgentPortalWsEntity agentPortalWsEntity;
		requestHandler = new RequestHandler();
		agentPortalWsEntity = requestHandler.superAgentPerspectiveAgentToAgentTransfersListAPICall(transactionSearch);

		return agentPortalWsEntity.getTransactionportallist() != null ? agentPortalWsEntity.getTransactionportallist() : new ArrayList<>();

	}

	private List<AgentListObj> getSubAgentsListAPICall(){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntity = requestHandler.getSuperAgentsSubAgentsListAPICall();
		return agentPortalWsEntity.getAgentlist() != null ? agentPortalWsEntity.getAgentlist() : new ArrayList<>();
	}



	private String convertStreamToString(InputStream is) throws IOException {
//		byte[] targetArray = IOUtils.toByteArray(is);
		return Base64.getEncoder().encodeToString(IOUtils.toByteArray(is));
	}

	private byte[] convertToBytes(TransactionPortal transactionPortal) throws IOException {
		return  Base64.getDecoder().decode(transactionPortal.getRefundDocumentBase64());
	}

	private void dataProviderChange(List<TransactionPortal> transactionPortalList) {
//		if(grid == null) {
//			flexBoxLayout.add(createGrid());
////			verticalLayout.add(createGrid());
//		}
//		grid.setItems(transactionPortalList);

		if(transactionPortalList.size()>0) {
			if(grid == null) {
				flexBoxLayout.add(createGrid());
			}
			grid.setItems(transactionPortalList);
			grid.setVisible(true);
		}

		if(!(transactionPortalList.size() > 0) && grid != null){
			grid.setVisible(false);
		}
	}


	@Override
	public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
		if(	!(((ViewPriviledges) VaadinSession.getCurrent().getAttribute("viewPriviledges")).getTransfers().equals("1"))	){
			beforeEnterEvent.forwardTo(Home.class);
			Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
		}
	}
}
