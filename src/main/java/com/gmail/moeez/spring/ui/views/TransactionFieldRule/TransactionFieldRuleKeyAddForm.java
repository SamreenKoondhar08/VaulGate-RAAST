package com.gmail.moeez.spring.ui.views.TransactionFieldRule;

import com.gmail.moeez.spring.Backend.GeneralDataProviders.ChannelUIDataProvider;
import com.gmail.moeez.spring.Backend.GeneralDataProviders.FRMResponseDataProvider;
import com.gmail.moeez.spring.Backend.GeneralDataProviders.FieldInfoDataProvider;
import com.gmail.moeez.spring.Backend.GeneralDataProviders.TransactionCodeDataProvider;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.Fraud.FRMResponse;
import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
import com.gmail.moeez.spring.Backend.Models.Fraud.FieldInfo;
import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockRule;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.FraudRepositoryImplementation.FraudConfigurationImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.Badge;
import com.gmail.moeez.spring.ui.components.Divider;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Right;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.views.TransactionFieldRule.TransactionFieldRuleDetail.TransactionFieldRuleDetailFilter;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.H5;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionFieldRuleKeyAddForm extends FlexBoxLayout {
	private MyLogger Logger = MyLogger.getLogger(TransactionFieldRuleKeyAddForm.class);
	private ConfigurableFilterDataProvider<TxnBlockKey,Void, TransactionFieldRuleKeyFilter> dp;
	private ConfigurableFilterDataProvider<TxnBlockRule,Void, TransactionFieldRuleDetailFilter> rulesDp;
	private FraudConfigurationImplementation fraudConfigurationImplementation;

	//TransactionFieldRuleKey elements
	private TxnBlockKey keyEntity;
	private TxnBlockKey keyEntityUpdated;
	private Binder<TxnBlockKey> keyBinder = new Binder<>(TxnBlockKey.class);

	private DetailsDrawer detailsDrawer;
	private Boolean hasId;

	//Form Elements
	private TextField ruleName = new TextField();
	private ComboBox<TransactionCode> transactionCodeComboBox = new ComboBox();
	private ComboBox<ChannelUI> channelUIComboBox = new ComboBox();
	private TextArea description = new TextArea();

	private FormLayout keyForm;
	private Button save;
	private Button cancel;


	/////////////////////////////////////////////////////////////////////
	//TransactionFieldRuleDetail elements
	private TxnBlockRule ruleEntity = new TxnBlockRule();
	private TxnBlockRule ruleEntityUpdated = ruleEntity;
	private Binder<TxnBlockRule> ruleBinder = new Binder<>(TxnBlockRule.class);

	//Form Elements
	private ComboBox<FieldInfo> fieldInfoComboBox = new ComboBox();
	private ComboBox<EnumCaptions.OperatorConditions> conditionsComboBox = new ComboBox();
	private TextField value = new TextField();
	private ComboBox<FRMResponse> frmResponseComboBox = new ComboBox();
	private TextField priority = new TextField();

	private FormLayout ruleForm;
	private Button addRule;
	private Button resetRule;
	private List<TxnBlockRule> txnBlockRulesList = new ArrayList<>();


	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	private MZGrid mzGrid;
	private PaginatedGrid<TxnBlockRule> grid;
	private Integer PageSize = 10;



	public TransactionFieldRuleKeyAddForm(TxnBlockKey keyEntity, FraudConfigurationImplementation fraudConfigurationImplementation, DetailsDrawer detailsDrawer, ConfigurableFilterDataProvider<TxnBlockKey,Void, TransactionFieldRuleKeyFilter> dp) {
		this.keyEntity = keyEntity;
		this.keyEntityUpdated = keyEntity;
		this.fraudConfigurationImplementation = fraudConfigurationImplementation;
		this.detailsDrawer = detailsDrawer;
		this.dp = dp;
		this.hasId = this.keyEntity.getId() != null ? true : false;



//		this.add(new H4("Provide rule information"));
		makeKeyForm();
//		this.add(new Divider("30px"));

//		this.add(new H4("Add rules here"));
		makeRuleForm();
//		this.add(new Divider("30px"));

		this.add(createMZGrid());

//		makeConfirmButtom();
//		this.add(new Divider("30px"));

//		this.setFlexDirection(FlexDirection.COLUMN);
//		this.setFlexWrap(FlexWrap.WRAP);
	}


	//Start/////////////////////////////////////////////////////////////////////////////////////////////////////////////
//	Key Block

	private void makeKeyForm(){
		initiateKeyFormFields();
		initiateKeyBinder();
		initiateKeyForm();
		this.add(this.keyForm);
	}

	private void initiateKeyFormFields(){
		ruleName.setPlaceholder(getTranslation("FRM.TransactionType.Key.ruleName"));
		ruleName.setRequiredIndicatorVisible(true);
		ruleName.setReadOnly(this.keyEntity.getId() != null);
		ruleName.setWidth("100%");

		channelUIComboBox.setPlaceholder(getTranslation("FRM.TransactionType.Key.channelUI"));
		channelUIComboBox.setRequiredIndicatorVisible(true);
		channelUIComboBox.setDataProvider(getChannelUIList());
		channelUIComboBox.setItemLabelGenerator(ChannelUI::getChannelName);
		channelUIComboBox.setClearButtonVisible(true);
		channelUIComboBox.setWidth("100%");

		transactionCodeComboBox.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.txnCodeName"));
		transactionCodeComboBox.setRequiredIndicatorVisible(true);
		transactionCodeComboBox.setDataProvider(getTransactionCodeList());
		transactionCodeComboBox.setItemLabelGenerator(TransactionCode::getTransactionName);
		transactionCodeComboBox.setClearButtonVisible(true);
		transactionCodeComboBox.setWidth("100%");

//		description.getStyle().set("maxHeight", "120px");
//		description.getStyle().set("maxWidth", "150px");
		description.setRequiredIndicatorVisible(true);
		description.setRequired(true);
		description.setSizeFull();

	}

	private void initiateKeyBinder(){

		this.keyBinder.forField(ruleName)
				.withValidator(ruleName -> ruleName != null ,"Kindly provide rule name")
				.withValidator(ruleName -> !ruleNameExists(ruleName), "Rule Name Already Present")
				.bind(TxnBlockKey::getRuleName, TxnBlockKey::setRuleName);

		this.keyBinder.forField(channelUIComboBox)
				.withValidator(channelUIComboBox -> channelUIComboBox != null ,"Kindly select Channel")
				.bind(TxnBlockKey::getChannelUI, TxnBlockKey::setChannelUI);

		this.keyBinder.forField(transactionCodeComboBox)
				.withValidator(transactionCodeComboBox -> transactionCodeComboBox != null ,"Kindly select transaction type")
				.bind(TxnBlockKey::getTransactionCode, TxnBlockKey::setTransactionCode);

		this.keyBinder.forField(description)
				.withValidator(description -> description != null ,"Kindly provide description")
				.bind(TxnBlockKey::getDesc, TxnBlockKey::setDesc);

		this.keyBinder.readBean(this.keyEntity);
	}

	private void initiateKeyForm(){
		this.keyForm = new FormLayout();
		this.keyForm.addClassNames(LumoStyles.Padding.Bottom.L,
				LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
		this.keyForm.setResponsiveSteps(
				new FormLayout.ResponsiveStep("0", 1,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("600px", 2,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("1024px", 2,
						FormLayout.ResponsiveStep.LabelsPosition.TOP));

		this.keyForm.add(new H4(getTranslation("FRM.TransactionFieldRule.Key.createRuleInfoMessage")));
		this.keyForm.addFormItem(ruleName, getTranslation("FRM.TransactionType.Key.ruleName"));
		this.keyForm.addFormItem(channelUIComboBox, getTranslation("FRM.TransactionType.Key.channelUI"));
		this.keyForm.addFormItem(transactionCodeComboBox, getTranslation("FRM.TransactionFieldRule.Key.txnCodeName"));
		this.keyForm.addFormItem(description, getTranslation("FRM.TransactionType.Key.description"));
		this.keyForm.add(new Divider("30px"));

		save = UIUtils.createPrimaryButton(getTranslation("FRM.TransactionFieldRule.Key.createRuleInfo"));
		cancel = UIUtils.createContrastPrimaryButton(getTranslation("main.Reset"));


		save.addClickListener(e -> {
			try {
				if (this.keyBinder.isValid()) {
					this.keyBinder.writeBean(this.keyEntityUpdated);

//              if(hasId) {
//                 updateObject(this.keyEntityUpdated);
//              }else{
//                 insertObject(this.keyEntityUpdated);
//              }

					Logger.info("Temporary Save/Update Successful for " + getClass().getSimpleName() + " with id: " + this.keyEntityUpdated.getId());
					presentCustomNotification("FRM.TransactionFieldRule.Key.notification.createRule");
					this.addRule.setEnabled(true);
					this.resetRule.setEnabled(true);

					this.ruleName.setEnabled(false);
					this.channelUIComboBox.setEnabled(false);
					this.transactionCodeComboBox.setEnabled(false);
					this.description.setEnabled(false);
					this.save.setEnabled(false);
					this.cancel.setEnabled(false);


//              detailsDrawer.hide();
				}
				else {
					BinderValidationStatus<TxnBlockKey> validate = this.keyBinder.validate();
					String errorText = validate.getFieldValidationStatuses()
							.stream().filter(BindingValidationStatus::isError)
							.map(BindingValidationStatus::getMessage)
							.map(Optional::get).distinct()
							.collect(Collectors.joining(", "));

					Logger.info("Validation Error: " + errorText);
				}
//
			}catch(Exception ex){
				this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
				this.keyBinder.readBean(this.keyEntity);
				presentUnsucessfulNotification(ex);
//                ex.printStackTrace();
			}
		});


		cancel.addClickListener(e -> {
			this.keyBinder.readBean(this.keyEntity);
			this.detailsDrawer.hide();
		});

		// Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(save, cancel);
		actions.setJustifyContentMode(JustifyContentMode.START);
		this.keyForm.add(actions,1);
	}

//	private void updateObject(TxnBlockKey entity){
//		entity.setTxnCodeName(entity.getTransactionCode() != null ? entity.getTransactionCode().getTransactionName(): "");
//		entity.setChannelName(entity.getChannelUI() != null ? entity.getChannelUI().getChannelName(): "");
//
//		entity.setCreatorUser((User) SpringVaadinSession.getCurrent().getAttribute("User"));
//		this.fraudConfigurationImplementation.save(entity);
//		secLog(UserAction.UPDATE, entity);
//	}
//
//	private void insertObject(TxnBlockKey entity){
//		entity.setTxnCodeName(entity.getTransactionCode() != null ? entity.getTransactionCode().getTransactionName(): "");
//		entity.setChannelName(entity.getChannelUI() != null ? entity.getChannelUI().getChannelName(): "");
//
//		entity.setEnabled(EnumCaptions.EnableDisableEnum.ENABLED.getKey());
//		entity.setIsSystemRule(EnumCaptions.YesNoEnum.NO.getKey());
//		entity.setCreationDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("YYYYMMddHHmmss")));
//		entity.setCreatorUser((User)SpringVaadinSession.getCurrent().getAttribute("User"));
//		this.fraudConfigurationImplementation.save(entity);
//		secLog(UserAction.CREATE, entity);
//	}

	private Boolean ruleNameExists(String ruleName){
		if(!hasId && this.fraudConfigurationImplementation.countDistinctFieldRuleKeyByRuleName(ruleName) > 0){
			return true;
		}
		return false;
	}

	private DataProvider getTransactionCodeList(){
		return (new TransactionCodeDataProvider(this.fraudConfigurationImplementation.getTransactionCodeImplementation())).getDataProvider();
	}

	private DataProvider getChannelUIList(){
		return (new ChannelUIDataProvider(this.fraudConfigurationImplementation.getChannelUIImplementation())).getDataProvider();
	}

	//End///////////////////////////////////////////////////////////////////////////////////////////////////////////////


	//Start/////////////////////////////////////////////////////////////////////////////////////////////////////////////
//	Rule Block

	private void makeRuleForm(){
		initiateRuleFormFields();
		initiateRuleBinder();
		initiateRuleForm();
		this.add(this.ruleForm);
	}

	private void initiateRuleFormFields(){
		this.fieldInfoComboBox.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.fieldID"));
		this.fieldInfoComboBox.setRequiredIndicatorVisible(true);
		this.fieldInfoComboBox.setDataProvider(getFieldInfoList());
	//	this.fieldInfoComboBox.setItemLabelGenerator(FieldInfo ->FieldInfo.getFieldName());
		this.fieldInfoComboBox.setClearButtonVisible(true);

		List<EnumCaptions.OperatorConditions> operatorConditions = EnumCaptions.OperatorConditions.listOfValues();
		operatorConditions.remove(EnumCaptions.OperatorConditions.DEFAULT);
		operatorConditions.remove(EnumCaptions.OperatorConditions.RANGE);
		this.conditionsComboBox.setItems(operatorConditions);
		this.conditionsComboBox.setItemLabelGenerator(item -> getTranslation(item.getName()));
		this.conditionsComboBox.setClearButtonVisible(true);
		this.conditionsComboBox.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.condition"));

		this.value.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.value"));
		this.value.setRequiredIndicatorVisible(true);

		this.frmResponseComboBox.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.response"));
		this.frmResponseComboBox.setRequiredIndicatorVisible(true);
		this.frmResponseComboBox.setDataProvider(getFRMResponseList());
		this.frmResponseComboBox.setItemLabelGenerator(FRMResponse::getDescription);
		this.frmResponseComboBox.setClearButtonVisible(true);

		this.priority.setPlaceholder(getTranslation("FRM.TransactionFieldRule.Key.priority"));
		this.priority.setRequiredIndicatorVisible(true);
	}

	private void initiateRuleBinder(){
		this.ruleBinder.forField(fieldInfoComboBox)
				.withValidator(fieldInfo ->  fieldInfo != null ,"Kindly provide data element")
				.bind(TxnBlockRule::getFieldInfo, TxnBlockRule::setFieldInfo);

		this.ruleBinder.forField(conditionsComboBox)
				.withValidator(operatorCondition  -> operatorCondition != null && operatorCondition.getKey() != null && !operatorCondition.getKey().equals("") , "Kindly select condition")
				.bind(entity1 ->    EnumCaptions.OperatorConditions.valueOfKey(entity1.getCondition())
						, (entity1, operatorConditions) -> entity1.setCondition(operatorConditions != null ? operatorConditions.getKey() : "")
				);

		this.ruleBinder.forField(value)
				.withValidator(value -> value != null ,"Kindly provide value")
				.bind(TxnBlockRule::getValue, TxnBlockRule::setValue);

		this.ruleBinder.forField(frmResponseComboBox)
				.withValidator(switchRespCodes ->  switchRespCodes != null ,"Kindly provide response")
				.bind(TxnBlockRule::getFrmResponse, TxnBlockRule::setFrmResponse);

		this.ruleBinder.forField(priority)
				.withValidator(priority -> priority != null ,"Kindly provide priority")
				.bind(TxnBlockRule::getPriority, TxnBlockRule::setPriority);

		this.ruleBinder.readBean(this.ruleEntity);
	}

	private void initiateRuleForm(){
		this.ruleForm = new FormLayout();

		this.ruleForm.addClassNames(LumoStyles.Padding.Bottom.L,
				LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
		this.ruleForm.setResponsiveSteps(
				new FormLayout.ResponsiveStep("0", 1,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("600px", 2,
						FormLayout.ResponsiveStep.LabelsPosition.TOP),
				new FormLayout.ResponsiveStep("1024px", 2,
						FormLayout.ResponsiveStep.LabelsPosition.TOP));

		this.ruleForm.add(new H4(getTranslation("FRM.TransactionFieldRule.Detail.addRuleMessage")));
		this.ruleForm.addFormItem(fieldInfoComboBox, getTranslation("FRM.TransactionFieldRule.Key.fieldID"));
		this.ruleForm.addFormItem(conditionsComboBox, getTranslation("FRM.TransactionFieldRule.Key.condition"));
		this.ruleForm.addFormItem(value, getTranslation("FRM.TransactionFieldRule.Key.value"));
		this.ruleForm.addFormItem(frmResponseComboBox, getTranslation("FRM.TransactionFieldRule.Key.response"));
		this.ruleForm.addFormItem(priority, getTranslation("FRM.TransactionFieldRule.Key.priority"));
		this.ruleForm.add(new Divider("30px"));

		addRule = UIUtils.createPrimaryButton(getTranslation("FRM.TransactionFieldRule.Detail.addRule"));
		addRule.setEnabled(false);
		resetRule = UIUtils.createContrastPrimaryButton(getTranslation("main.Reset"));
		resetRule.setEnabled(false);

		addRule.addClickListener(e -> {
			try {
				if (this.ruleBinder.isValid()) {
					this.ruleBinder.writeBean(this.ruleEntityUpdated);

//					if(hasId) {
//						updateObject(this.ruleEntityUpdated);
//					}else{
//						insertObject(this.ruleEntityUpdated);
//					}

					this.ruleEntityUpdated.setEnabled(EnumCaptions.EnableDisableEnum.ENABLED.getKey());
					this.ruleEntityUpdated.setTxnBlockKey(this.keyEntityUpdated);
					this.txnBlockRulesList.add(this.ruleEntityUpdated);
					this.rulesDp.refreshAll();

					this.ruleEntity = new TxnBlockRule();
					this.ruleEntityUpdated = this.ruleEntity;

					Logger.info("Temporary Save/Update Successful for "+ getClass().getSimpleName() +" with id: " + this.ruleEntityUpdated.getId());
					presentCustomNotification("FRM.TransactionFieldRule.Detail.notification.addRule");
//					detailsDrawer.hide();
				}
				else {
					BinderValidationStatus<TxnBlockRule> validate = this.ruleBinder.validate();
					String errorText = validate.getFieldValidationStatuses()
							.stream().filter(BindingValidationStatus::isError)
							.map(BindingValidationStatus::getMessage)
							.map(Optional::get).distinct()
							.collect(Collectors.joining(", "));

					Logger.info("Validation Error: " + errorText);
				}
//
			}catch(Exception ex){
				this.ruleBinder.readBean(this.ruleEntity);
				presentUnsucessfulNotification(ex);
				this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
			}
		});
		resetRule.addClickListener(e -> {
			this.ruleBinder.readBean(this.ruleEntity);
		});

		// Button bar
		HorizontalLayout actions = new HorizontalLayout();
		actions.add(addRule, resetRule);
		actions.setJustifyContentMode(JustifyContentMode.START);
		this.ruleForm.add(actions,1);
	}

//	private void updateObject(TxnBlockRule entity){
//		this.fraudConfigurationImplementation.save(entity);
//		secLog(UserAction.UPDATE, entity);
//		this.dp.refreshAll();
//	}
//
//	private void insertObject(TxnBlockRule entity){
//		entity.setEnabled(EnumCaptions.EnableDisableEnum.ENABLED.getKey());
//		this.fraudConfigurationImplementation.save(entity);
//		secLog(UserAction.CREATE, entity);
//		this.dp.refreshAll();
//	}

	private DataProvider getFRMResponseList(){
		return (new FRMResponseDataProvider(this.fraudConfigurationImplementation.getFrmResponseImplementation())).getDataProvider();
	}

	private DataProvider getFieldInfoList(){
		return (new FieldInfoDataProvider(this.fraudConfigurationImplementation.getFieldInfoImplementation())).getDataProvider();
	}

	//End///////////////////////////////////////////////////////////////////////////////////////////////////////////////

	//Rule Grid Start///////////////////////////////////////////////////////////////////////////////////////////////////

	private Component makeConfirmButtom(){
		FlexBoxLayout gridBox = new FlexBoxLayout();
		gridBox.setFlexDirection(FlexDirection.COLUMN);
		gridBox.setBoxSizing(BoxSizing.BORDER_BOX);
		gridBox.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);

		Button saveAllButton = UIUtils.createPrimaryButton(getTranslation("FRM.TransactionFieldRule.Key.saveAll"));
		saveAllButton.addClickListener(event -> {
			if(this.keyEntityUpdated != null && this.txnBlockRulesList.size() > 0) {
				saveAllElements(this.keyEntityUpdated, this.txnBlockRulesList);
				presentSuccessfulNotification();
				this.detailsDrawer.hide();
			}else{
				presentCustomNotification("FRM.TransactionFieldRule.Key.notification.fillFormCompletely");
			}
		});

		saveAllButton.setMaxWidth("200px");

		gridBox.add(new H5(getTranslation("FRM.TransactionFieldRule.Key.saveAllMessage")), saveAllButton);
//		this.add(gridBox);
		return gridBox;
	}

	private Component createMZGrid(){
		this.mzGrid = new MZGrid(createGrid(), this.PageSize);
		this.mzGrid.getMZGridWithHeader().setVisible(false);
		this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
		this.mzGrid.setWidthFull();
		this.mzGrid.setMinWidth("500px");
		this.mzGrid.add(new Divider("30px"), makeConfirmButtom());
		return this.mzGrid;
	}

	private PaginatedGrid createGrid() {
		this.grid = new PaginatedGrid<>();

		this.grid.setSelectionMode(Grid.SelectionMode.SINGLE);
		this.grid.setWidthFull();
		this.grid.setHeightByRows(true);

		Header fieldInfoHeader = new Header();
		fieldInfoHeader.addClassName("form-header");
		fieldInfoHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.fieldID"));
		Grid.Column fieldInfo = grid.addColumn(entity ->  entity.getFieldInfo() != null  ? entity.getFieldInfo().getFieldName() : "NA")
				.setAutoWidth(true)
				.setHeader(fieldInfoHeader)
//                .setFrozen(true)
				.setFlexGrow(0)
				.setTextAlign(ColumnTextAlign.END);
		fieldInfo.setKey("fieldInfo");
		fieldInfo.setSortProperty("fieldInfo").setSortable(true).setResizable(true);

		ComponentRenderer<Badge, TxnBlockRule> conditionBadgeRenderer = new ComponentRenderer<>(
				frmTransactionTypeRuleDetail ->  {
					EnumCaptions.OperatorConditions operatorConditions = EnumCaptions.OperatorConditions.valueOfKey(frmTransactionTypeRuleDetail.getCondition());
					Badge badge = new Badge(getTranslation(operatorConditions.getName()), operatorConditions.getTheme());
					return badge;
				}
		);

		Header conditionHeader = new Header();
		conditionHeader.addClassName("form-header");
		conditionHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.condition"));
		Grid.Column condition = grid.addColumn(conditionBadgeRenderer)
				.setAutoWidth(true)
				.setHeader(conditionHeader)
				.setFlexGrow(0)
				.setTextAlign(ColumnTextAlign.END);
		condition.setKey("condition");
		condition.setSortProperty("condition").setSortable(true).setResizable(true);

		Header valueHeader = new Header();
		valueHeader.addClassName("form-header");
		valueHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.value"));
		Grid.Column value = grid.addColumn(entity ->  entity.getValue() != null  ? entity.getValue() : "NA")
				.setAutoWidth(true)
				.setHeader(valueHeader)
				.setFlexGrow(0)
				.setTextAlign(ColumnTextAlign.END);
		value.setKey("value");
		value.setSortProperty("value").setSortable(true).setResizable(true);

		Header responseHeader = new Header();
		responseHeader.addClassName("form-header");
		responseHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.response"));
		Grid.Column response = grid.addColumn(entity ->  entity.getFrmResponse() != null  ? entity.getFrmResponse().toString() : "NA")
				.setAutoWidth(true)
				.setHeader(responseHeader)
				.setFlexGrow(0)
				.setTextAlign(ColumnTextAlign.END);
		response.setKey("switchRespCodes");
		response.setSortProperty("switchRespCodes").setSortable(true).setResizable(true);


		Header priorityHeader = new Header();
		priorityHeader.addClassName("form-header");
		priorityHeader.setText(getTranslation("FRM.TransactionFieldRule.Key.priority"));
		Grid.Column priority = grid.addColumn(entity ->  entity.getPriority() != null  ? entity.getPriority() : "NA")
				.setAutoWidth(true)
				.setHeader(priorityHeader)
				.setFlexGrow(0)
				.setTextAlign(ColumnTextAlign.END);
		priority.setKey("priority");
		priority.setSortProperty("priority").setSortable(true).setResizable(true);

		ComponentRenderer<Badge, TxnBlockRule> EnabledBadgeRenderer = new ComponentRenderer<>(
				TxnBlockRule ->  {
					EnumCaptions.YesNoEnum yesNoEnum = EnumCaptions.YesNoEnum.valueOfKey(TxnBlockRule.getEnabled());
					Badge badge = new Badge(getTranslation(yesNoEnum.getName()), yesNoEnum.getTheme());
					return badge;
				}
		);

		Header enabledHeader = new Header();
		enabledHeader.addClassName("form-header");
		enabledHeader.setText(getTranslation("FRM.TransactionType.Key.enabled"));
		Grid.Column enabled = this.grid.addColumn(EnabledBadgeRenderer)
				.setAutoWidth(true)
				.setHeader(enabledHeader)
				.setFlexGrow(0)
				.setTextAlign(ColumnTextAlign.END);
		enabled.setWidth("100px");
		enabled.setKey("enabled").setResizable(true);


        Header deleteHeader = new Header();
        deleteHeader.addClassName("form-header");
        deleteHeader.setText(getTranslation("FRM.TransactionType.Key.delete"));
        Grid.Column delete = this.grid.addColumn(new ComponentRenderer<>(this::makeDeleteIcon))
                .setAutoWidth(true)
                .setHeader(deleteHeader)
                .setFlexGrow(0)
                .setTextAlign(ColumnTextAlign.END);
        delete.setWidth("100px");
        delete.setKey("delete").setResizable(true);

		return grid;
	}

	private Component makeDeleteIcon(TxnBlockRule entity) {
		Button button = UIUtils.createTertiaryButton(VaadinIcon.CLOSE);
		UIUtils.setTextColor( LumoStyles.Color.Error._100, button.getIcon());
		button.addClickListener(event -> {
			removeElement(entity);
		});

		ListItem item = new ListItem("", button);
		item.setPadding(Vertical.XS);
		item.setSpacing(Right.M);
		return item;
	}

	public boolean removeElement(TxnBlockRule c){
		for(int initializer = 0; initializer < this.txnBlockRulesList.size(); initializer++){
			if(
					this.txnBlockRulesList.get(initializer).getFieldInfo().equals(c.getFieldInfo())
							&& this.txnBlockRulesList.get(initializer).getFrmResponse().equals(c.getFrmResponse())
							&& this.txnBlockRulesList.get(initializer).getCondition().equals(c.getCondition())
							&& this.txnBlockRulesList.get(initializer).getValue().equals(c.getValue())
							&& this.txnBlockRulesList.get(initializer).getPriority().equals(c.getPriority())
			){
				this.txnBlockRulesList.remove(initializer);
				this.rulesDp.refreshAll();
				return true;
			}
		}
		return false;
	}

	private ConfigurableFilterDataProvider<TxnBlockRule,Void, TransactionFieldRuleDetailFilter> getGridDataProvider(){
		DataProvider<TxnBlockRule, TransactionFieldRuleDetailFilter> dataProvider =

				DataProvider.fromFilteringCallbacks(
						query -> {
							Optional<TransactionFieldRuleDetailFilter> filter = query.getFilter();

//							List<TxnBlockRule> list =
//									this.fraudConfigurationImplementation.findFRMTransactionFieldRuleDetailByFilterCriteria(
//											query.getOffset(),
//											query.getLimit(),
//											query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
//											filter.map(f -> f.getTxnBlockKey()).orElse(null)
//
//									);

							this.mzGrid.updateGrid(this.txnBlockRulesList);
							return txnBlockRulesList.stream();
						},

						query -> {
							Optional<TransactionFieldRuleDetailFilter> filter = query.getFilter();
							return this.fraudConfigurationImplementation.countFRMTransactionFieldRuleDetailByFilterCriteria(
									filter.map(f -> f.getTxnBlockKey()).orElse(null)
							);
						});


		this.rulesDp = dataProvider.withConfigurableFilter();
//		this.dp.setFilter(this.);
		return this.rulesDp;

	}

	private void saveAllElements(TxnBlockKey txnBlockKey, List<TxnBlockRule> txnBlockRulesList){
		try {
			txnBlockKey.setTxnCodeName(txnBlockKey.getTransactionCode() != null ? txnBlockKey.getTransactionCode().getTransactionName(): "");
			txnBlockKey.setChannelName(txnBlockKey.getChannelUI() != null ? txnBlockKey.getChannelUI().getChannelName(): "");

			txnBlockKey.setEnabled(EnumCaptions.EnableDisableEnum.ENABLED.getKey());
			txnBlockKey.setIsSystemRule(EnumCaptions.YesNoEnum.NO.getKey());
//			txnBlockKey.setCreationDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("YYYYMMddHHmmss")));
			txnBlockKey.setCreationDate(LocalDateTime.now().toString());
			txnBlockKey.setCreatorUser((User) SpringVaadinSession.getCurrent().getAttribute("User"));

			this.fraudConfigurationImplementation.saveAllTransactionBlockKeyAndTransactionBlockRules(txnBlockKey, txnBlockRulesList);
			//this.dp.refreshAll();
			secLog(UserAction.CREATE, txnBlockKey);
		}catch(Exception e){
			this.Logger.error("Error save/create: \n" + ExceptionUtils.getStackTrace(e));
			presentUnsucessfulNotification(e);
		}
	}


	//End///////////////////////////////////////////////////////////////////////////////////////////////////////////////


	private void presentSuccessfulNotification(){
		Notification notification = new Notification();
		notification.setPosition(Notification.Position.BOTTOM_START);
		notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
		notification.setDuration(10000);
		notification.setText(getTranslation("main.SaveSuccessful"));
		notification.setOpened(true);
	}

	private void presentCustomNotification(String message){
		Notification notification = new Notification();
		notification.setPosition(Notification.Position.BOTTOM_START);
		notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
		notification.setDuration(10000);
		notification.setText(getTranslation(message));
		notification.setOpened(true);
	}

	private void presentUnsucessfulNotification(Exception message){
		Notification notification = new Notification();
		notification.setPosition(Notification.Position.BOTTOM_END);
		notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
		notification.setDuration(10000);
		notification.setText("Error: " + message.getCause().getMessage());
		notification.setOpened(true);
	}

	private void secLog(UserAction action, Object object){
		((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
	}
}
