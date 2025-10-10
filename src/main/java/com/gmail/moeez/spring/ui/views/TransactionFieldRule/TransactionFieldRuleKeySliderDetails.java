package com.gmail.moeez.spring.ui.views.TransactionFieldRule;

import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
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
public class TransactionFieldRuleKeySliderDetails extends Div {
	private MyLogger Logger = MyLogger.getLogger(TransactionFieldRuleKeySliderDetails.class);

	public TransactionFieldRuleKeySliderDetails(TxnBlockKey entity) {
		try {
            Logger.info("Transaction Field Rule Key Slider Details opened");
			add(createDivSection(entity));
		}catch(Exception e){
			Logger.error("Error in attaching view(TransactionFieldRuleKeySliderDetails) : \n" + ExceptionUtils.getStackTrace(e));
		}
	}

	private Div createDivSection(TxnBlockKey entity){
		Div div = new Div();

		CustomListItem ruleName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getRuleName())
				, getTranslation("FRM.TransactionType.Key.ruleName")
		);
		ruleName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		ruleName.getContent().setSpacing(Bottom.XS);
		div.add(ruleName);

		CustomListItem description = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getDesc())
				, getTranslation("FRM.TransactionType.Key.description")
		);
		description.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		description.getContent().setSpacing(Bottom.XS);
		div.add(description);

		CustomListItem channelUI = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getChannelUI() != null ? entity.getChannelUI().getChannelName() : "NA"
				, getTranslation("FRM.TransactionType.Key.channelUI")
		);
		channelUI.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		channelUI.getContent().setSpacing(Bottom.XS);
		div.add(channelUI);


		CustomListItem creatorUser = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getCreatorUser() != null ? entity.getCreatorUser().getUsername() : "NA"
				, getTranslation("FRM.TransactionType.Key.creatorUser")
		);
		creatorUser.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		creatorUser.getContent().setSpacing(Bottom.XS);
		div.add(creatorUser);

		CustomListItem enabled = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getEnabled()!= null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(entity.getEnabled()).getName()) : "NA"
				, getTranslation("FRM.TransactionType.Key.enabled")
		);
		enabled.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		enabled.getContent().setSpacing(Bottom.XS);
		div.add(enabled);

		CustomListItem isSystemRule = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getIsSystemRule()!= null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(entity.getIsSystemRule()).getName()) : "NA"
				, getTranslation("FRM.TransactionType.Key.isSystemRule")
		);
		isSystemRule.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		isSystemRule.getContent().setSpacing(Bottom.XS);
		div.add(isSystemRule);

		CustomListItem creationDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getCreationDate() != null ? entity.getCreationDate() : "NA"
//				UIUtils.getLocalDateTime(entity.getCreationDate())
				, getTranslation("FRM.TransactionType.Key.creationDate")
		);
		creationDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		creationDate.getContent().setSpacing(Bottom.XS);
		div.add(creationDate);

		return div;
	}

	public String textGenerator(String text){
		return (text != null && !text.equals("") )? text : "NA";
	}

}
