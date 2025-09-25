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
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.timepicker.TimePicker;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.data.renderer.LocalDateTimeRenderer;
import com.vaadin.flow.data.validator.StringLengthValidator;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

//@PageTitle("Reporting")
@Route(value = "reporting", layout = MainLayout.class)
public class Reporting extends SplitViewFrame implements BeforeEnterObserver {
	private RequestHandler requestHandler;
	private Notification notification = new Notification();
	protected MyLogger Logger = MyLogger.getLogger(Reporting.class);

	private Grid<TransactionPortal> grid;
	private DetailsDrawer detailsDrawer;
//	private String uploadDocumentStringData;
//	private String uploadDocumentName;
	private TransactionPortal selectedItem;
	private List<TransactionPortal> transactionPortalList = new ArrayList<>();
	private FlexBoxLayout flexBoxLayout;
	private List<AgentListObj> subAgentInformationList;

	private TransactionSearch transactionSearchForm;

	private Tabs tabs;
    private Tab details;
    private Tab refundMoney;


    @Override
	protected void onAttach(AttachEvent attachEvent) {
		try {
			UI.getCurrent().getPage().setTitle(getTranslation("main.Reporting"));

			if(((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUPER_AGENT.getKey())) {
				subAgentInformationList = getSubAgentsListAPICall();
			}
			else{
				subAgentInformationList = new ArrayList<>();
			}
			super.onAttach(attachEvent);
			createMainInstructions();
		}catch(Exception e){
			Logger.error("Error in making view (Reporting) \n", e.toString());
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
		FlexBoxLayout content = new FlexBoxLayout(createTransactionSearchForm());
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
        grid.setSizeFull();
		grid.setHeightByRows(true);

		Header referenceNumberHeader = new Header();
		referenceNumberHeader.addClassName("form-header");
		referenceNumberHeader.setText(getTranslation("Reporting.ReferenceNumber"));
		grid.addColumn(TransactionPortal::getTxnRefNumber)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setFrozen(true)
				.setHeader(referenceNumberHeader)
				.setSortable(true);

        if( ((	(userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUPER_AGENT.getKey()))){
//            Header agentIDHeader = new Header();
//            agentIDHeader.addClassName("form-header");
//            agentIDHeader.setText(getTranslation("Reporting.SubAgent"));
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
		tranTypeHeader.setText(getTranslation("Reporting.TransactionType"));
		grid.addColumn(TransactionPortal::getTrantype)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(tranTypeHeader)
				.setSortable(true);

		Header transactionCurrencyHeader = new Header();
		transactionCurrencyHeader.addClassName("form-header");
		transactionCurrencyHeader.setText(getTranslation("Reporting.Currency"));
		grid.addColumn(new ComponentRenderer<>(this::createCurrency))
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(transactionCurrencyHeader)
				.setTextAlign(ColumnTextAlign.END);

		Header transactionAmountHeader = new Header();
		transactionAmountHeader.addClassName("form-header");
		transactionAmountHeader.setText(getTranslation("Reporting.TransactionAmount"));
		grid.addColumn(new ComponentRenderer<>(this::createTransactionAmountBalance))
				.setAutoWidth(true)
				.setHeader(transactionAmountHeader);

		Header transactionCommissionHeader = new Header();
		transactionCommissionHeader.addClassName("form-header");
		transactionCommissionHeader.setText(getTranslation("Reporting.Commission"));
		grid.addColumn(new ComponentRenderer<>(this::createTransactionCommission))
				.setAutoWidth(true)
				.setHeader(transactionCommissionHeader);

		Header dateTimeHeader = new Header();
		dateTimeHeader.addClassName("form-header");
		dateTimeHeader.setText(getTranslation("Reporting.DateTime"));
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
		statusHeader.setText(getTranslation("Reporting.Status"));
		grid.addColumn(RespCodeBadgeRenderer)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setHeader(statusHeader)
				.setTextAlign(ColumnTextAlign.END);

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
		paymentMethodHeader.setText(getTranslation("Reporting.PaymentMethod"));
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

	private Component createTransactionAmountBalance(TransactionPortal transactionPortal) {
		ListItem item = new ListItem(transactionPortal.getAmountTran() != null ? UIUtils.formatAmount(transactionPortal.getAmountTran()): "");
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

	private Tabs createTabs(){
		// Header
		this.details = new Tab(getTranslation("Reporting.Details"));
		this.details.addClassNames("tab-bar__heading");

		this.refundMoney = new Tab(getTranslation("Reporting.RefundMoney"));
		this.refundMoney.addClassNames("tab-bar__heading");

		tabs = new Tabs(this.details, this.refundMoney);
		tabs.addThemeVariants(TabsVariant.LUMO_EQUAL_WIDTH_TABS);

		tabs.setSelectedIndex(0);

		tabs.addSelectedChangeListener(e -> {
			Tab selectedTab = tabs.getSelectedTab();
			if (selectedTab.equals(details)) {
//				tabs.setSelectedIndex(0);
				detailsDrawer.setContent(createDetails(this.selectedItem));
			} else if (selectedTab.equals(refundMoney)) {
//				tabs.setSelectedIndex(1);
				detailsDrawer.setContent(createRefundOuter(this.selectedItem));
			}
		});

		return tabs;
	}

	private DetailsDrawer createDetailsDrawer() {
		detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

		DetailsDrawerHeader detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("Reporting.TransactionDetails"), createTabs());
		detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
			detailsDrawer.hide();
		} );
		detailsDrawer.setHeader(detailsDrawerHeader);
		return detailsDrawer;
	}

	private void showDetails(TransactionPortal transactionLog) {
		grid.select(transactionLog);
		this.tabs.setSelectedTab(this.details);
		detailsDrawer.setContent(createDetails(transactionLog));
		detailsDrawer.show();
	}

	private Component createDetails(TransactionPortal transactionLog) {
		ListItem referenceNumber = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				transactionLog.getTxnRefNumber(), getTranslation("Reporting.ReferenceNumber"));
		referenceNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		referenceNumber.getContent().setSpacing(Bottom.XS);

//        ListItem agentID = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY_DEPOSIT),
//                transactionLog.getAgentid(), getTranslation("Reporting.FromAgent"));
//        agentID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        agentID.getContent().setSpacing(Bottom.XS);

//		String businessName = transactionLog.getBusinessname() != null ?
//				transactionLog.getBusinessname() +
//				((transactionLog.getAddress() != null && !transactionLog.getAddress().equals("")) ? (" : " + transactionLog.getAddress()) : "")
//				: "";

		ListItem fromAgentBusinessName = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY_DEPOSIT),
				transactionLog.getBusinessname() != null ?
						transactionLog.getBusinessname() +
								((transactionLog.getAddress() != null && !transactionLog.getAddress().equals("")) ? (" : " + transactionLog.getAddress()) : "")
						: "",
				getTranslation("Reporting.FromAgent"));
		fromAgentBusinessName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		fromAgentBusinessName.getContent().setSpacing(Bottom.XS);

//		String destBusinessName = transactionLog.getDestbusinessname() != null ?
//				transactionLog.getDestbusinessname() +
//				((transactionLog.getDestaddress() != null && !transactionLog.getDestaddress().equals("")) ? (" : " + transactionLog.getDestaddress()) : "")
//				: "";

        ListItem destAgentBusinessName = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY_WITHDRAW),
				transactionLog.getDestbusinessname() != null ?
						transactionLog.getDestbusinessname() +
								((transactionLog.getDestaddress() != null && !transactionLog.getDestaddress().equals("")) ? (" : " + transactionLog.getDestaddress()) : "")
						: "",
				getTranslation("Reporting.ToAgent"));
        destAgentBusinessName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destAgentBusinessName.getContent().setSpacing(Bottom.XS);
        destAgentBusinessName.setVisible(!((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.DIRECT_AGENT.getKey()));

		ListItem tranType = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.TAG),
				transactionLog.getTrantype(), getTranslation("Reporting.TransactionType"));
		tranType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		tranType.getContent().setSpacing(Bottom.XS);

		ListItem dateTime = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR),
				transactionLog.getDateTimeTranDT().format(DateTimeFormatter.ofPattern("HH:mm:ss MMM dd, YYYY").withLocale(new Locale("en")))
				, getTranslation("Reporting.DateTime"));
		dateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		dateTime.getContent().setSpacing(Bottom.XS);

		ListItem transactionAmount = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.COIN_PILES),
				transactionLog.getAmountTran()!=null ? UIUtils.formatAmount(transactionLog.getAmountTran()) : ".00", getTranslation("Reporting.TransactionAmount"));
		transactionAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		transactionAmount.getContent().setSpacing(Bottom.XS);

		ListItem transactionStatus = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.COG_O),
				getTranslation(EnumCaptions.TransactionResponseCodeEnum.valueOfKey(transactionLog.getRespCode()).getName()),
				getTranslation("Reporting.Status"));
		transactionStatus.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		transactionStatus.getContent().setSpacing(Bottom.XS);

		ListItem RefundReason = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.BOOK),
				transactionLog.getRefundMemo(), getTranslation("Reporting.RefundMemo"));
		RefundReason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		RefundReason.getContent().setSpacing(Bottom.XS);
		RefundReason.setVisible(
				EnumCaptions.TransactionResponseCodeEnum.valueOfKey(transactionLog.getRespCode()).equals(EnumCaptions.TransactionResponseCodeEnum.REFUND)
		);

		ListItem paymentMethod = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.ARCHIVES),
				getTranslation(EnumCaptions.TransactionPaymentMethodEnum.valueOfKey(transactionLog.getPaymentMethod()).getName()),
				getTranslation("Reporting.PaymentMethod"));
		paymentMethod.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		paymentMethod.getContent().setSpacing(Bottom.XS);

		ListItem currency = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.DIAMOND_O),
				transactionLog.getTranCurrency(), getTranslation("Reporting.TransactionCurrency"));
		currency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		currency.getContent().setSpacing(Bottom.XS);

//		for (ListItem item : new ListItem[]{referenceNumber, dateTime, transactionAmount, transactionStatus, paymentMethod, currency}) {
//			item.setReverse(true);
//			item.setWhiteSpace(WhiteSpace.PRE_LINE);
//		}

		Div details = new Div(referenceNumber, tranType, fromAgentBusinessName, destAgentBusinessName, dateTime, transactionAmount, transactionStatus, paymentMethod,  RefundReason, currency);
		details.addClassName(LumoStyles.Padding.Vertical.S);
		return details;
	}

	private Component createRefundOuter(TransactionPortal transactionPortal){

//		if(!((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentID().equals(transactionPortal.getAgentid())){
//			return fallback;
//		}

		if(transactionPortal.getTransactionResponseCodeEnumName().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED)
			&& ((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentID().equals(transactionPortal.getAgentid())
		){
			return createRefund(transactionPortal);
		}

		if(transactionPortal.getTransactionResponseCodeEnumName().equals(EnumCaptions.TransactionResponseCodeEnum.REFUND)
				&& ((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentID().equals(transactionPortal.getAgentid())){
			return createRefundedDownload(transactionPortal);
		}

		VerticalLayout fallback = new VerticalLayout(new Label(getTranslation("Reporting.Notification.CannotRefund")));
		return fallback;
	}

	private VerticalLayout createRefundedDownload(TransactionPortal transactionPortal){
		//Refund View
		TextArea memoRead = new TextArea( getTranslation("Reporting.RefundMemo") + ":");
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
		Binder<TransactionRefund> binder = new Binder<>();

		TextArea memo = new TextArea();
		memo.getStyle().set("minHeight", "200px");
		memo.setRequiredIndicatorVisible(true);
		memo.setRequired(true);
		memo.setWidthFull();

//		MemoryBuffer buffer = new MemoryBuffer();
//		Upload upload = new Upload(buffer);
//		upload.setAutoUpload(true);
//		upload.setMaxFiles(1);
//		upload.setMaxFileSize(512000);
//		upload.addSucceededListener(event -> {
//			try {
//				uploadDocumentStringData = convertStreamToString(buffer.getInputStream());
//				uploadDocumentName = buffer.getFileName();
//			} catch (IOException ex) {
//				ex.printStackTrace();
//			}
//		});
////		upload.getElement().addEventListener("file-reject", event -> onFileRejected(upload.getMaxFileSize(), event));
//		upload.getElement().addEventListener("file-reject", event -> Notification.show("File larger than allowed size (512kb)"));

		PasswordField pin = new PasswordField();
		pin.setRequiredIndicatorVisible(true);
		pin.setRequired(true);
		pin.setClearButtonVisible(false);
		pin.setMaxLength(4);
		pin.setMinLength(4);

		binder.forField(memo)
				.withValidator(new StringLengthValidator(
						getTranslation("main.KindlyProvideMemoAppropriateLength") + " (min: 10, max: 250)", 10, 250))
				.bind(TransactionRefund::getMemo, TransactionRefund::setMemo);
		binder.forField(pin)
				.withValidator(new StringLengthValidator(
						getTranslation("main.Notification.PinLength")+ " (4)", 4, 4))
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
		form.addFormItem(memo, getTranslation("Reporting.Memo"));
		form.addFormItem(pin, getTranslation("main.PIN"));
//		form.addFormItem(upload ,"Document (Max Size: 512Kb)");

//		Button save = UIUtils.createPrimaryButton("Refund");
//		Button cancel = UIUtils.createTertiaryButton("Cancel");

		Button save = UIUtils.createPrimaryButton(getTranslation("main.Refund"));
		save.addClassName("custom-primary-button");
		Button cancel = UIUtils.createPrimaryButton(getTranslation("main.Cancel"));
		cancel.addClassName("custom-secondary-button");

		Notification saved = new Notification();
		saved.setDuration(10000);
		saved.setPosition(Notification.Position.BOTTOM_START);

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
					this.transactionPortalList = transactionSearchAPICall(this.transactionSearchForm);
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

					saved.setText(errorText);
					saved.setOpened(true);
				}
			}else{
				saved.setText(getTranslation("main.KindlyProvideInformationError"));
				saved.setOpened(true);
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

	private FormLayout createTransactionSearchForm() {
		Notification notification = new Notification();
		notification.setDuration(10000);
		notification.setPosition(Notification.Position.BOTTOM_START);

		Binder<TransactionSearch> binder = new Binder<>();

		TextField txnRefNumber = new TextField();
		txnRefNumber.setPlaceholder(getTranslation("Reporting.ReferenceNumber"));
		txnRefNumber.setRequiredIndicatorVisible(true);
		txnRefNumber.setRequired(true);

		DatePicker tranDateFrom = new DatePicker();
		tranDateFrom.setPlaceholder(getTranslation("Reporting.FromDate"));
		tranDateFrom.setClearButtonVisible(true);
		tranDateFrom.setRequired(true);
		tranDateFrom.setRequiredIndicatorVisible(true);

		TimePicker tranTimeFrom = new TimePicker();
		tranTimeFrom.setPlaceholder(getTranslation("Reporting.FromTime"));
		tranTimeFrom.setClearButtonVisible(true);

		DatePicker tranDateTo = new DatePicker();
		tranDateTo.setClearButtonVisible(true);
		tranDateTo.setRequired(true);
		tranDateTo.setRequiredIndicatorVisible(true);
		tranDateTo.setPlaceholder(getTranslation("Reporting.ToDate"));

		TimePicker tranTimeTo = new TimePicker();
		tranTimeTo.setClearButtonVisible(true);
		tranTimeTo.setPlaceholder(getTranslation("Reporting.ToTime"));

		ComboBox<EnumCaptions.TransactionResponseCodeEnum> respCode = new ComboBox();
		respCode.setDataProvider(DataProvider.ofCollection(EnumCaptions.TransactionResponseCodeEnum.listOfValues()));
//		respCode.setItemLabelGenerator(EnumCaptions.TransactionResponseCodeEnum::getName);
		respCode.setItemLabelGenerator(transactionResponseCodeEnum -> getTranslation(transactionResponseCodeEnum.getName()));
		respCode.setClearButtonVisible(true);
		respCode.setPlaceholder(getTranslation("Reporting.Status"));

		ComboBox<EnumCaptions.TransactionPaymentMethodEnum> paymentMethod = new ComboBox();
		paymentMethod.setDataProvider(DataProvider.ofCollection(EnumCaptions.TransactionPaymentMethodEnum.listOfValues()));
//		paymentMethod.setItemLabelGenerator(EnumCaptions.TransactionPaymentMethodEnum::getName);
		paymentMethod.setItemLabelGenerator(transactionPaymentMethodEnum -> getTranslation(transactionPaymentMethodEnum.getName()));
		paymentMethod.setClearButtonVisible(true);
		paymentMethod.setPlaceholder(getTranslation("Reporting.PaymentMethod"));

		ComboBox<String> tranCurrency = new ComboBox<>();
		tranCurrency.setItems("USD", "CDF");
		tranCurrency.setClearButtonVisible(true);
		tranCurrency.setPlaceholder(getTranslation("Reporting.TransactionCurrency"));

		ComboBox<AgentListObj> subAgentList = new ComboBox<AgentListObj>();
//		subAgentList.setItems(this.subAgentInformationList.size() < 1 ? getSubAgentsListAPICall() : this.subAgentInformationList  );
		subAgentList.setItems(this.subAgentInformationList );
//		subAgentList.setItemLabelGenerator(AgentListObj::getAddress);
		subAgentList.setItemLabelGenerator(agentListObj -> agentListObj.getBusinessname() + " : " + agentListObj.getAddress());
		subAgentList.setClearButtonVisible(true);
		subAgentList.setPlaceholder(getTranslation("Reporting.SubAgent"));
		subAgentList.setVisible(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUPER_AGENT.getKey()));


		ComboBox<EnumCaptions.RatingsEnum> ratingsEnumComboBox = new ComboBox();
		ratingsEnumComboBox.setDataProvider(DataProvider.ofCollection(EnumCaptions.RatingsEnum.listOfValues()));
		ratingsEnumComboBox.setItemLabelGenerator(EnumCaptions.RatingsEnum::getName);
		ratingsEnumComboBox.setClearButtonVisible(true);
		ratingsEnumComboBox.setPlaceholder(getTranslation("Reporting.SubAgentRating"));
		ratingsEnumComboBox.setVisible(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentType().equals(EnumCaptions.AgentTypesEnum.SUPER_AGENT.getKey()));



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
		form.add(respCode ,1);
		form.add(paymentMethod ,1);
		form.add(tranCurrency ,1);
		form.add(subAgentList ,1);
		form.add(ratingsEnumComboBox ,1);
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
//						|| ((subAgentList.getValue() != null )
//						&& (ratingsEnumComboBox.getValue() != null ))
				) {

					//Check if the dates are inappropriate
					if ((tranDateFrom.getValue() != null && !tranDateFrom.getValue().equals(""))
							&& (tranDateTo.getValue() != null && !tranDateTo.getValue().equals(""))
							&& (tranDateTo.getValue().isBefore(tranDateFrom.getValue()) || tranDateTo.getValue().equals(tranDateFrom.getValue()))
					) {
						notification.setText(getTranslation("Reporting.Notification.KindlyProvideAppropriateDateLengths"));
						notification.setDuration(20000);
						notification.setPosition(Notification.Position.BOTTOM_END);
						notification.setOpened(true);
						throw new Exception("Kindly provide appropriate date lengths");
					}

                    //Check if ratings is done with Sub agent selected
                    if (ratingsEnumComboBox.getValue() != null) {
                        if(subAgentList.getValue() == null) {
                            notification.setText(getTranslation("Reporting.Notification.KindlyProvideInformationAgents"));
                            notification.setDuration(20000);
                            notification.setPosition(Notification.Position.BOTTOM_END);
                            notification.setOpened(true);
                            throw new Exception("Kindly provide the compulsory information(Sub Agent/ Sub Agent Rating)");
                        }
                    }

					if (binder.isValid()) {
						this.transactionSearchForm =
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
										, (respCode.getValue() != null && !respCode.getValue().equals("")) ? respCode.getValue().getKey() : null

										//Payment Method
										, (paymentMethod.getValue() != null && !paymentMethod.getValue().equals("")) ? paymentMethod.getValue().getKey() : null

										//Transaction Currency
										, (tranCurrency.getValue() != null && !tranCurrency.getValue().equals("")) ? tranCurrency.getValue() : null

										//Sub Agent
										, (subAgentList.getValue() != null && !subAgentList.getValue().equals("")) ? subAgentList.getValue().getAgentid() : null

//										Ratings
										, (ratingsEnumComboBox.getValue() != null && !ratingsEnumComboBox.getValue().equals("")) ? ratingsEnumComboBox.getValue().getKey() : null
								);

						this.transactionPortalList = transactionSearchAPICall(this.transactionSearchForm);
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
					notification.setText(getTranslation("Reporting.Notification.KindlyProvideCompulsoryInformation"));
					notification.setPosition(Notification.Position.BOTTOM_END);
					notification.setDuration(1000);
					notification.setOpened(true);
					throw new Exception("Kindly provide the compulsory information(Date Time Filters/ Reference Number)");
				}

			}catch(Exception ex){
					ex.printStackTrace();
			}
		});

		cancel.addClickListener(e -> {
			txnRefNumber.clear();
			paymentMethod.clear();
			tranCurrency.clear();
			respCode.clear();
			tranDateFrom.clear();
			tranTimeFrom.clear();
			tranDateTo.clear();
			tranTimeTo.clear();

			subAgentList.clear();
			ratingsEnumComboBox.clear();
			if(grid != null){grid.setItems(new ArrayList<>());}
		});

		// Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(save, cancel);
		actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
		form.add(actions,4);
		return form;
	}


//	public List<TransactionPortal> transactionSearchAPICall(TransactionSearch transactionSearch){
//		Client client = Client.create();
//		AgentPortalWsEntity cr;
//		try {
//			WebResource webResource = client.resource(new PortalProperties().getPropertyValue("middleware.URL")+ new PortalProperties().getPropertyValue("middleware.transactionSearchAPI"));	//"dashboardGraphTestAPI");
//
//			AgentPortalWsEntity agentPortalWsEntity = new AgentPortalWsEntity();
//			agentPortalWsEntity.setUserProfile(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")));
//			agentPortalWsEntity.getUserProfile().setProfilePicture(null);
//			agentPortalWsEntity.setTransactionSearch(transactionSearch);
//
//			cr = webResource.type(MediaType.APPLICATION_JSON)
//					.accept(MediaType.APPLICATION_JSON)
//					.post(AgentPortalWsEntity.class, agentPortalWsEntity);
//
//			System.out.println("Response Received [" + cr.toString() + "]");
//			return cr.getTransactionPortalList();
////            return cr;
//		}
//		catch(Exception e){
//			e.printStackTrace();
//		}
//		return new ArrayList<>();
//	}

//	public AgentPortalWsEntity paymentRefundAPICall(TransactionRefund transactionRefund){
//		Client client = Client.create();
//		AgentPortalWsEntity cr;
//		try {
//			WebResource webResource = client.resource(new PortalProperties().getPropertyValue("middleware.URL")+ new PortalProperties().getPropertyValue("middleware.paymentRefundAPI"));	//"dashboardGraphTestAPI");
//
//			AgentPortalWsEntity agentPortalWsEntity = new AgentPortalWsEntity();
//			agentPortalWsEntity.setUserProfile(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")));
//			agentPortalWsEntity.getUserProfile().setProfilePicture(null);
//			agentPortalWsEntity.setTransactionRefund(transactionRefund);
//
//			cr = webResource.type(MediaType.APPLICATION_JSON)
//					.accept(MediaType.APPLICATION_JSON)
//					.post(AgentPortalWsEntity.class, agentPortalWsEntity);
//
//			System.out.println("Response Received [" + cr.toString() + "]");
//			return cr;
////            return cr;
//		}
//		catch(Exception e){
//			e.printStackTrace();
//		}
//		return new AgentPortalWsEntity();
//	}

	private List<TransactionPortal> transactionSearchAPICall(TransactionSearch transactionSearch){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntity = requestHandler.transactionSearchAPICall(transactionSearch);
		return agentPortalWsEntity.getTransactionportallist() != null ? agentPortalWsEntity.getTransactionportallist() : new ArrayList<>();
	}

	private List<AgentListObj> getSubAgentsListAPICall(){
		requestHandler = new RequestHandler();

//		AgentPortalWsEntity agentPortalWsEntity = requestHandler.getSubAgentsListAPICall();
		AgentPortalWsEntity agentPortalWsEntity = requestHandler.getSuperAgentsSubAgentsListAPICall();
		return agentPortalWsEntity.getAgentlist() != null ? agentPortalWsEntity.getAgentlist() : new ArrayList<>();
	}

	private void paymentRefundAPICall(TransactionRefund transactionRefund){
		requestHandler = new RequestHandler();

        AgentPortalWsEntity agentPortalWsEntity = requestHandler.paymentRefundAPICall(transactionRefund);
		if (agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
//			createMainInstructions();
//			Notification notification = new Notification("Money Pushed");
			notification.setText(getTranslation("Reporting.Notification.RefundSuccessful"));
			notification.setDuration(10000);
			notification.setPosition(Notification.Position.BOTTOM_START);
			notification.setOpened(true);
//			grid.setItems(agentPortalWsEntity.getTransactionportallist());
			detailsDrawer.hide();
		}
	}

	private String convertStreamToString(InputStream is) throws IOException {
//		byte[] targetArray = IOUtils.toByteArray(is);
		return Base64.getEncoder().encodeToString(IOUtils.toByteArray(is));
	}

	private byte[] convertToBytes(TransactionPortal transactionPortal) throws IOException {
		return  Base64.getDecoder().decode(transactionPortal.getRefundDocumentBase64());
	}

	private void dataProviderChange(List<TransactionPortal> transactionPortalList) {
		if(transactionPortalList.size()>0) {
            if(grid == null) {
                flexBoxLayout.add(createGrid());
            }
//			verticalLayout.add(createGrid());

            grid.setItems(transactionPortalList);
            grid.setVisible(true);

        }


		if(!(transactionPortalList.size() > 0) && grid != null){
			grid.setVisible(false);
		}
	}


	@Override
	public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
		if(	!(((ViewPriviledges) VaadinSession.getCurrent().getAttribute("viewPriviledges")).getReporting().equals("1"))	){
			beforeEnterEvent.forwardTo(Home.class);
			Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
		}
	}
}
