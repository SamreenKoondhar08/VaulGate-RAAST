package com.gmail.moeez.spring.ui.views.TransactionFieldRule.TransactionFieldRuleDetail;

import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockRule;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

@CssImport("./styles/components/details-drawer.css")
public class TransactionFieldRuleDetailSliderDetails extends Div {
	private MyLogger Logger = MyLogger.getLogger(TransactionFieldRuleDetailSliderDetails.class);

	public TransactionFieldRuleDetailSliderDetails(TxnBlockRule entity, TxnBlockKey parent) {
		try {
            Logger.info("TransactionFieldRuleDetailSliderDetails started");
			add(createDivSection(entity, parent));
		}catch(Exception e){
			Logger.error("Error in attaching view(TransactionFieldRuleDetailSliderDetails) : \n" + ExceptionUtils.getStackTrace(e));
		}
	}

	private Div createDivSection(TxnBlockRule entity, TxnBlockKey parent){
		Div div = new Div();

		CustomListItem frmTransactionTypeRuleKey = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				parent != null ?  parent.getRuleName() : "NA"
				, getTranslation("FRM.TransactionType.Detail.frmTransactionTypeRuleKey")
		);
		frmTransactionTypeRuleKey.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		frmTransactionTypeRuleKey.getContent().setSpacing(Bottom.XS);
		div.add(frmTransactionTypeRuleKey);

		CustomListItem fieldInfo = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getFieldInfo() != null ? entity.getFieldInfo().getFieldName() : "NA"
				, getTranslation("FRM.TransactionFieldRule.Key.fieldID")
		);
		fieldInfo.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		fieldInfo.getContent().setSpacing(Bottom.XS);
		div.add(fieldInfo);

		CustomListItem condition = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getCondition() != null ?  getTranslation(EnumCaptions.OperatorConditions.valueOfKey(entity.getCondition()).getName()) : "NA"
				, getTranslation("FRM.TransactionFieldRule.Key.condition")
		);
		condition.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		condition.getContent().setSpacing(Bottom.XS);
		div.add(condition);

		CustomListItem value = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getValue())
				, getTranslation("FRM.TransactionFieldRule.Key.value")
		);
		value.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		value.getContent().setSpacing(Bottom.XS);
		div.add(value);

		CustomListItem switchRespCodes = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getFrmResponse() != null ? entity.getFrmResponse().toString() : "NA"
				, getTranslation("FRM.TransactionFieldRule.Key.response")
		);
		switchRespCodes.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		switchRespCodes.getContent().setSpacing(Bottom.XS);
		div.add(switchRespCodes);

		CustomListItem priority = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getPriority())
				, getTranslation("FRM.TransactionFieldRule.Key.priority")
		);
		priority.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		priority.getContent().setSpacing(Bottom.XS);
		div.add(priority);


		CustomListItem enabled = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				getTranslation(EnumCaptions.YesNoEnum.valueOfKey(entity.getEnabled()).getName())
				, getTranslation("FRM.TransactionType.Key.enabled")
		);
		enabled.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		enabled.getContent().setSpacing(Bottom.XS);
		div.add(enabled);

		return div;
	}

	public String textGenerator(String text){
		return (text != null && !text.equals("") )? text : "NA";
	}

}
