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
import com.gmail.moeez.spring.ui.util.BoxShadowBorders;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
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
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.timepicker.TimePicker;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.data.renderer.LocalDateTimeRenderer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.InputStreamReader;
import java.io.Reader;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

@CssImport("./styles/components/details-drawer.css")
//@PageTitle("Bulk Payments")
@Route(value = "bulkpayments", layout = MainLayout.class)
public class BulkPaymentUpload extends SplitViewFrame implements BeforeEnterObserver {
    private RequestHandler requestHandler;
	private Notification notification = new Notification();
	protected MyLogger Logger = MyLogger.getLogger(BulkPaymentUpload.class);

	private DetailsDrawer detailsDrawer;
	private DetailsDrawerHeader detailsDrawerHeader;
	private Grid<BulkPaymentSummary> grid;
	private TransactionSearch transactionSearchForm;
	private List<BulkPaymentSummary> bulkPaymentSummaryList = new ArrayList<>();
	private FlexBoxLayout content;
//	private FlexBoxLayout flexBoxLayout;





	@Override
	protected void onAttach(AttachEvent attachEvent) {
		UI.getCurrent().getPage().setTitle(getTranslation("main.BulkPayment"));
		try {
			super.onAttach(attachEvent);
			notification.setDuration(10000);

			initAppBar();
			createMainInstructions();


		}catch(Exception e){
			Logger.error("Error in making view(Bulk Payment Upload View) \n", e.toString());
		}

	}

	private AppBar initAppBar() {
		AppBar appBar = MainLayout.get().getAppBar();
//		appBar.setNaviMode(AppBar.NaviMode.CONTEXTUAL);
		appBar.setTitle(getTranslation("main.BulkPayment"));
		return appBar;
	}

	private void createMainInstructions(){
		setViewContent(createContent());
		setViewDetails(createDetailsDrawer());
		detailsDrawer.hide();
	}

	private Component createContent() {
		content = new FlexBoxLayout(
				createLogoSection(),
				createFilesHeader()
//				, createGridContent()
		);
		content.setFlexDirection(FlexDirection.COLUMN);
		content.setMargin(Horizontal.AUTO, Vertical.RESPONSIVE_L);
		content.setMaxWidth("840px");
		return content;
	}

	private Component createFilesHeader() {
		Label title = UIUtils.createH3Label(getTranslation("BulkPayment.FilesUploaded"));
		FlexBoxLayout header = new FlexBoxLayout(title, createSearchForm());
//		header.setAlignItems(FlexComponent.Alignment.CENTER);
		header.setMargin(Bottom.M, Horizontal.RESPONSIVE_L, Top.L);
		header.setFlexDirection(FlexDirection.COLUMN);
		header.setFlexWrap(FlexWrap.WRAP);
		return header;
	}

	private Component createSearchForm() {
		FlexBoxLayout content = new FlexBoxLayout(createBulkPaymentSummarySearchForm());
		content.setPadding(Horizontal.XS, Vertical.S);
		return content;
	}

	private Component createGridContent() {
		FlexBoxLayout content = new FlexBoxLayout(createGrid());
		content.setBoxSizing(BoxSizing.BORDER_BOX);
		content.setHeightFull();
		content.setPadding(Horizontal.RESPONSIVE_X, Top.RESPONSIVE_X);
		return content;
	}

	private Grid createGrid() {
		grid = new Grid<>();
		grid.setHeightByRows(true);
		grid.setSelectionMode(Grid.SelectionMode.SINGLE);

		grid.setItemDetailsRenderer(
				new ComponentRenderer<>(e -> {
					Grid<BulkPaymentTransaction> innerGrid = new Grid();
					innerGrid.setSelectionMode(Grid.SelectionMode.SINGLE);
					innerGrid.setHeightByRows(true);
					innerGrid.setItems(getBulkPaymentTransactionList(e));

					Header rrnHeader = new Header();
					rrnHeader.addClassName("form-header");
					rrnHeader.setText(getTranslation("BulkPayment.BulkPaymentTransaction.RRN"));
					innerGrid.addColumn(BulkPaymentTransaction::getRrn)
							.setAutoWidth(true)
							.setFlexGrow(0)
							.setFrozen(true)
							.setHeader(rrnHeader)
							.setSortable(true);


					ComponentRenderer<Badge, BulkPaymentTransaction> RespCodeBadgeRenderer = new ComponentRenderer<>(
							bulkPaymentTransaction ->  {
								EnumCaptions.TransactionResponseCodeEnum transactionResponseCodeEnum = bulkPaymentTransaction.getTransactionResponseCodeEnumName();
								Badge badge = new Badge(getTranslation(transactionResponseCodeEnum.getName()), transactionResponseCodeEnum.getTheme());
//								UIUtils.setTooltip(transactionResponseCodeEnum.getDesc(), badge);
								return badge;
							}
					);
					Header statusHeader = new Header();
					statusHeader.addClassName("form-header");
					statusHeader.setText(getTranslation("BulkPayment.BulkPaymentTransaction.Status"));
					innerGrid.addColumn(RespCodeBadgeRenderer)
							.setAutoWidth(true)
							.setFlexGrow(0)
							.setHeader(statusHeader)
							.setTextAlign(ColumnTextAlign.END)
							.setSortable(true)
							.setComparator((bulkPaymentTransaction1  , bulkPaymentTransaction2) -> bulkPaymentTransaction1.getRespcode()
											.compareToIgnoreCase(bulkPaymentTransaction2.getRespcode()));


					Header toWalletHeader = new Header();
					toWalletHeader.addClassName("form-header");
					toWalletHeader.setText(getTranslation("BulkPayment.BulkPaymentTransaction.ToMobile"));
					innerGrid.addColumn(BulkPaymentTransaction::getTowallet)
							.setAutoWidth(true)
							.setFlexGrow(0)
							.setHeader(toWalletHeader)
							.setSortable(true);

					Header transactionAmountHeader = new Header();
					transactionAmountHeader.addClassName("form-header");
					transactionAmountHeader.setText(getTranslation("BulkPayment.BulkPaymentTransaction.TransactionAmount"));
					innerGrid.addColumn(new ComponentRenderer<>(this::createTransactionAmountBalance))
							.setAutoWidth(true)
							.setHeader(transactionAmountHeader);

					Header currencyHeader = new Header();
					currencyHeader.addClassName("form-header");
					currencyHeader.setText(getTranslation("BulkPayment.BulkPaymentTransaction.WalletCurrency"));
					innerGrid.addColumn(BulkPaymentTransaction::getCurrency)
							.setAutoWidth(true)
							.setFlexGrow(0)
							.setHeader(currencyHeader)
							.setSortable(true);


					return innerGrid;
				}));


		Header filenameHeader = new Header();
		filenameHeader.addClassName("form-header");
		filenameHeader.setText(getTranslation("BulkPayment.BulkPaymentSummary.FileName"));
		grid.addColumn(BulkPaymentSummary::getFilename)
				.setAutoWidth(true)
				.setFlexGrow(0)
				.setFrozen(true)
				.setHeader(filenameHeader)
				.setSortable(true);


		Header usernameHeader = new Header();
		usernameHeader.addClassName("form-header");
		usernameHeader.setText(getTranslation("BulkPayment.BulkPaymentSummary.Username"));
		grid.addColumn(BulkPaymentSummary::getUsername)
				.setAutoWidth(true)
				.setFlexGrow(0)
//				.setFrozen(true)
				.setHeader(usernameHeader)
				.setSortable(true);

		Header uploadDateTimeHeader = new Header();
		uploadDateTimeHeader.addClassName("form-header");
		uploadDateTimeHeader.setText(getTranslation("BulkPayment.BulkPaymentSummary.UploadDateTime"));
		grid.addColumn(new LocalDateTimeRenderer<>((BulkPaymentSummary:: getUploaddatetimeDT), DateTimeFormatter.ofPattern("HH:mm:ss MMM dd, YYYY").withLocale(new Locale("en"))))
				.setAutoWidth(true)
//				.setWidth("100px")
				.setComparator(BulkPaymentSummary::getUploaddatetimeDT)
				.setFlexGrow(0)
				.setHeader(uploadDateTimeHeader)
				.setTextAlign(ColumnTextAlign.END);



		Header totalCountHeader = new Header();
		totalCountHeader.addClassName("form-header");
		totalCountHeader.setText(getTranslation("BulkPayment.BulkPaymentSummary.TotalCount"));
		grid.addColumn(BulkPaymentSummary::getTotalcount)
				.setAutoWidth(true)
				.setHeader(totalCountHeader);

		Header successfulCountHeader = new Header();
		successfulCountHeader.addClassName("form-header");
		successfulCountHeader.setText(getTranslation("BulkPayment.BulkPaymentSummary.SuccessfulCount"));
		grid.addColumn(BulkPaymentSummary::getSuccessfulcount)
				.setAutoWidth(true)
				.setHeader(successfulCountHeader);

		Header summaryHeader = new Header();
		summaryHeader.addClassName("form-header");
		summaryHeader.setText(getTranslation("BulkPayment.BulkPaymentSummary.SuccessfulPercentage"));
		grid.addColumn(BulkPaymentSummary::getSummary)
				.setAutoWidth(true)
				.setHeader(summaryHeader);

		return grid;
	}

	private Component createTransactionAmountBalance(BulkPaymentTransaction transactionPortal) {
		ListItem item = new ListItem(transactionPortal.getAmounttransaction() != null ? UIUtils.formatAmount(transactionPortal.getAmounttransaction()): "");
		item.setPadding(Vertical.XS);
		item.setSpacing(Right.M);
		return item;
	}




	private FormLayout createBulkPaymentSummarySearchForm() {
		Notification notification = new Notification();
		notification.setDuration(10000);
		notification.setPosition(Notification.Position.BOTTOM_START);

		Binder<TransactionSearch> binder = new Binder<>();

		TextField fileName = new TextField();
		fileName.setPlaceholder(getTranslation("BulkPayment.BulkPaymentSummary.FileName"));

		DatePicker tranDateFrom = new DatePicker();
		tranDateFrom.setPlaceholder(getTranslation("BulkPayment.FromDate"));
		tranDateFrom.setClearButtonVisible(true);
		tranDateFrom.setRequired(true);
		tranDateFrom.setRequiredIndicatorVisible(true);

		TimePicker tranTimeFrom = new TimePicker();
		tranTimeFrom.setPlaceholder(getTranslation("BulkPayment.FromTime"));
		tranTimeFrom.setClearButtonVisible(true);

		DatePicker tranDateTo = new DatePicker();
		tranDateTo.setClearButtonVisible(true);
		tranDateTo.setRequired(true);
		tranDateTo.setRequiredIndicatorVisible(true);
		tranDateTo.setPlaceholder(getTranslation("BulkPayment.ToDate"));

		TimePicker tranTimeTo = new TimePicker();
		tranTimeTo.setClearButtonVisible(true);
		tranTimeTo.setPlaceholder(getTranslation("BulkPayment.ToTime"));

		// Form layout
		FormLayout form = new FormLayout();
		form.addClassNames(LumoStyles.Padding.Bottom.XS,
				LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
		form.setResponsiveSteps(
				new FormLayout.ResponsiveStep("0", 1,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("600px", 5,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("1024px", 5,
						FormLayout.ResponsiveStep.LabelsPosition.TOP));

		form.add(tranDateFrom, 1);
		form.add(tranTimeFrom ,1);
		form.add(tranDateTo, 1);
		form.add(tranTimeTo ,1);
		form.add(fileName ,1);
		form.addClassName("custom-form");

		Button save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
		save.addClassName("custom-primary-button");
		Button cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
		cancel.addClassName("custom-secondary-button");

		save.addClickListener(e -> {
			try {
				//Check if the compulsary fields are null
				if(
						(tranDateFrom.getValue() != null && tranDateTo.getValue() !=null)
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
						this.transactionSearchForm = new TransactionSearch();
						this.transactionSearchForm.setTranDateTimeFrom(
								(tranDateFrom.getValue() != null ? tranDateFrom.getValue().toString().replaceAll("-", "")
										.concat(tranTimeFrom.getValue() != null && !tranTimeFrom.getValue().equals("") ? tranTimeFrom.getValue().toString().replaceAll("-", "") : "000000") : null)
						);
						this.transactionSearchForm.setTranDateTimeTo(
								(tranDateTo.getValue() != null ? tranDateTo.getValue().toString().replaceAll("-", "")
										.concat((tranTimeTo.getValue() != null && !tranTimeFrom.getValue().equals("") ? tranTimeTo.getValue().toString().replaceAll("-", "") : "000000")) : null)
						);

						this.transactionSearchForm.setFileName(fileName.getValue());
						this.bulkPaymentSummaryList = bulkPaymentSummarySearchAPICall(this.transactionSearchForm);
						dataProviderChange(this.bulkPaymentSummaryList);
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
					notification.setText(getTranslation("BulkPayment.Notifications.KindlyProvideCompulsoryInformation"));
					notification.setPosition(Notification.Position.BOTTOM_END);
					notification.setDuration(1000);
					notification.setOpened(true);
					throw new Exception("Kindly provide the compulsory information(Date Time Filters)");
				}

			}catch(Exception ex){
				if(ex.getMessage() != null && ex.getMessage().equals("Money cannot be pushed into Commission accounts")) {
					System.out.println(ex.getMessage());
				}else{
					ex.printStackTrace();
				}
			}
		});

		cancel.addClickListener(e -> {
			tranDateFrom.clear();
			tranTimeFrom.clear();
			tranDateTo.clear();
			tranTimeTo.clear();

			if(grid != null){grid.setItems(new ArrayList<>());}
		});

		// Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(save, cancel);
		actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
		form.add(actions,5);
		return form;
	}

	private FlexBoxLayout createLogoSection() {
		Icon image = VaadinIcon.CLOUD_UPLOAD.create();
		image.addClassName(LumoStyles.Margin.Horizontal.L);
		image.setColor("#FFB713");
		UIUtils.setBorderRadius(BorderRadius._50, image);
		image.setSize("200px");

		ListItem UploadDocument = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.DOLLAR), getTranslation("BulkPayment.UploadBulkPaymentFile"), "");
//		UploadDocument.setPrimaryText("Upload Bulk Payment File");
		UploadDocument.getPrimary().addClassName(LumoStyles.Heading.H2);
		UploadDocument.setDividerVisible(false);
		UploadDocument.setId("UploadDocument");
		UploadDocument.setReverse(true);

		///////////////////////////////////////////////////////////////////////////////////
//		List<BulkPaymentTransaction> bulkPaymentTransactionListList = new ArrayList<>();
//		MemoryBuffer buffer = new MemoryBuffer();
//		Upload upload = new Upload(buffer);
//		upload.setAutoUpload(true);
//		upload.setMaxFileSize(512000);
//		upload.setMaxFiles(1);
//		upload.addSucceededListener(event -> {
//			try {
//				//Check if csv file is being uploaded
////				Boolean csvFile = buffer.getFileName().substring(
////						buffer.getFileName().lastIndexOf("."),
////						buffer.getFileName().length())
////						.equals(".csv") ? true : false;
//				if(buffer.getFileName().substring(
//						buffer.getFileName().lastIndexOf("."),
//						buffer.getFileName().length())
//						.equals(".csv") ? true : false) {
//
//					Reader temp = new InputStreamReader(buffer.getInputStream());
////				CSVFormat csvFormat = CSVFormat.newFormat('\t').withHeader().withFirstRecordAsHeader();
//					CSVFormat csvFormat = CSVFormat.newFormat(',').withHeader().withFirstRecordAsHeader();
//					CSVParser parser = new CSVParser(temp, csvFormat);
//					List<CSVRecord> list = parser.getRecords();
//
//						for (CSVRecord row : list) {
//							BulkPaymentTransaction bulkPaymentTransactionList = new BulkPaymentTransaction(row, "name");
//							bulkPaymentTransactionListList.add(bulkPaymentTransactionList);
//						}
//
//					bulkPaymentAPICall(bulkPaymentTransactionListList);
//					System.out.println("Upload Successful");
//				}
//
//				else{
//					Notification.show("Not a CSV file" , 10000, Notification.Position.BOTTOM_START);
//				}
//
//
//			}
////			catch (IOException ex) {
////				Notification.show("Incorrect file format" , 10000, Notification.Position.BOTTOM_START);
////				Logger.error("Incorrect file format", e);
////				ex.printStackTrace();
////			}
//			catch(Exception e){
//				Notification.show("Incorrect file format" , 10000, Notification.Position.BOTTOM_START);
//				Logger.error("Incorrect file format", e);
//				e.printStackTrace();
//			}
//		});
//		upload.addClassName("custom-upload-button");
//
//
//		FlexBoxLayout listItems = new FlexBoxLayout(UploadDocument, upload);
//		listItems.setFlexDirection(FlexDirection.COLUMN);
//        listItems.setFlexWrap(FlexWrap.WRAP);

		////////////////////////////////////////////////////////////////////////////////////

		Button uploadFile = UIUtils.createSmallButton(getTranslation("BulkPayment.UploadFile"), VaadinIcon.ARROW_FORWARD);
		uploadFile.addClickListener(e -> showDetails());
		uploadFile.setWidth("140");
		uploadFile.addClassName("custom-primary-button");

		FlexBoxLayout listItems = new FlexBoxLayout(UploadDocument, uploadFile);
		listItems.setFlexDirection(FlexDirection.COLUMN);
        listItems.setFlexWrap(FlexWrap.WRAP);

        FlexBoxLayout section = new FlexBoxLayout(image, listItems);
		section.addClassName(BoxShadowBorders.BOTTOM);
		section.setAlignItems(FlexComponent.Alignment.CENTER);
		section.setFlex("1", listItems);
		section.setFlexWrap(FlexWrap.WRAP);
		section.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
		section.setPadding(Bottom.L);
		return section;
	}

	private DetailsDrawer createDetailsDrawer() {
		detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);

//		DetailsDrawerHeader detailsDrawerHeader = new DetailsDrawerHeader("Payment Details", tabs);
//		DetailsDrawerHeader detailsDrawerHeader = new DetailsDrawerHeader("Transfer Money");

		detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("BulkPayment.UploadBulkPaymentFile"));
		detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
			detailsDrawer.hide();
		} );
		detailsDrawer.setHeader(detailsDrawerHeader);
		return detailsDrawer;
	};

	private void showDetails() {
		detailsDrawer.setContent(createUploadPaymentFile());
		detailsDrawerHeader.setTitle(getTranslation("BulkPayment.UploadBulkPaymentFile"));
		detailsDrawer.show();
	}

	private FormLayout createUploadPaymentFile() {

		List<BulkPaymentTransaction> bulkPaymentTransactionListList = new ArrayList<>();
		MemoryBuffer buffer = new MemoryBuffer();
		Upload upload = new Upload(buffer);
		upload.setAutoUpload(true);
		upload.setMaxFileSize(512000);
		upload.setMaxFiles(1);
		upload.addSucceededListener(event -> {
			try {
				//Check if csv file is being uploaded
				if(buffer.getFileName().substring(
						buffer.getFileName().lastIndexOf("."),
						buffer.getFileName().length())
						.equals(".csv") ? true : false) {

					Reader temp = new InputStreamReader(buffer.getInputStream());
					CSVFormat csvFormat = CSVFormat.newFormat(',').withHeader().withFirstRecordAsHeader();
					CSVParser parser = new CSVParser(temp, csvFormat);
					List<CSVRecord> list = parser.getRecords();

						for (CSVRecord row : list) {
							BulkPaymentTransaction bulkPaymentTransaction = new BulkPaymentTransaction(row, "name");
							bulkPaymentTransactionListList.add(bulkPaymentTransaction);
						}

//					bulkPaymentAPICall(bulkPaymentTransactionListList);
//					System.out.println("Upload Successful");
				}

				else{
					Notification.show(getTranslation("BulkPayment.Notifications.NotACSVFile") , 10000, Notification.Position.BOTTOM_START);
				}


			}
			catch(Exception e){
				Notification.show(getTranslation("BulkPayment.Notifications.IncorrectFileFormat") , 10000, Notification.Position.BOTTOM_START);
				Logger.error("Incorrect file format", e);
				e.printStackTrace();
			}
		});
		upload.addClassName("custom-upload-button");

		PasswordField pin = new PasswordField();
		pin.setRequiredIndicatorVisible(true);
		pin.setRequired(true);
		pin.setClearButtonVisible(false);
		pin.setMaxLength(4);
		pin.setMinLength(4);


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
		form.addFormItem(upload, "");
		form.addFormItem(pin, getTranslation("main.PIN"));

		Button save = UIUtils.createPrimaryButton(getTranslation("main.Confirm"));
		save.addClassName("custom-primary-button");
		Button cancel = UIUtils.createPrimaryButton(getTranslation("main.Cancel"));
		cancel.addClassName("custom-secondary-button");

		save.addClickListener(e -> {
//			if (binder.writeBeanIfValid(merchantPushPullMoneyExecuting)) {
//			Custom Validation to check if any field is null
			if( pin.getValue() != null && !pin.getValue().equals("")
			) {

				if (bulkPaymentTransactionListList.size() >0 ) {
					bulkPaymentAPICall(bulkPaymentTransactionListList, pin.getValue(), buffer.getFileName());
				}
				else {
					notification.setText(getTranslation("BulkPayment.Notifications.NoFileUploadedIncorrectFileFormat"));
					notification.setPosition(Notification.Position.BOTTOM_END);
					notification.setDuration(1000);
					notification.setOpened(true);

				}
			}else{
				notification.setText(getTranslation("main.KindlyProvideInformationError"));
				notification.setPosition(Notification.Position.BOTTOM_END);
				notification.setDuration(1000);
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

	private void dataProviderChange(List<BulkPaymentSummary> transactionPortalList) {

		if(transactionPortalList.size()>0) {
			if(grid == null) {
				content.add(createGrid());
			}

			grid.setItems(transactionPortalList);
			grid.setVisible(true);

		}

		if(!(transactionPortalList.size() > 0) && grid != null){
			grid.setVisible(false);
		}
	}

	private void bulkPaymentAPICall(List<BulkPaymentTransaction> bulkPaymentTransactionList, String pin, String filename){
		requestHandler = new RequestHandler();

		if ((requestHandler.bulkPaymentAPICall(bulkPaymentTransactionList, pin, filename)).getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) {
//            createMainInstructions();
			notification.setDuration(10000);
			notification.setText(getTranslation("BulkPayment.Notifications.BulkPaymentSuccessful"));
			notification.setPosition(Notification.Position.BOTTOM_START);
			notification.setOpened(true);
			detailsDrawer.hide();
		}
	}

	private List<BulkPaymentSummary> bulkPaymentSummarySearchAPICall(TransactionSearch transactionSearch){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntity = requestHandler.bulkPaymentSummarySearchAPICall(transactionSearch);
		return agentPortalWsEntity.getBulkpaymentsummarylist() != null ? agentPortalWsEntity.getBulkpaymentsummarylist() : new ArrayList<>();
	}

	private List<BulkPaymentTransaction> getBulkPaymentTransactionList(BulkPaymentSummary bulkPaymentSummary){
		requestHandler = new RequestHandler();

		AgentPortalWsEntity agentPortalWsEntity = requestHandler.getBulkPaymentTransactionListAPICall(bulkPaymentSummary);
		return agentPortalWsEntity.getBulkpaymenttransactionlist() != null ? agentPortalWsEntity.getBulkpaymenttransactionlist() : new ArrayList<>();
	}


	@Override
	public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
		if(	!(((ViewPriviledges) VaadinSession.getCurrent().getAttribute("viewPriviledges")).getBulkPayment().equals("1"))	){
			beforeEnterEvent.forwardTo(Home.class);
			Notification.show(getTranslation("main.Permissiondenied"), 3000,Notification.Position.BOTTOM_END);
		}

	}
}
