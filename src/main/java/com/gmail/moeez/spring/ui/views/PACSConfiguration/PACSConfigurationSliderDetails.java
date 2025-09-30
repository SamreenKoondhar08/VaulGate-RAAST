package com.gmail.moeez.spring.ui.views.PACSConfiguration;

import com.gmail.moeez.spring.Backend.Models.PACSConfiguration.PACSConfiguration;
// import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation; // REMOVED
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

/**
 * Created by Samreen Koondhar on 2025/09/29.
 */
public class PACSConfigurationSliderDetails extends Div {

    protected MyLogger Logger = MyLogger.getLogger(PACSConfigurationSliderDetails.class);
    private PACSConfiguration pacsConfig;
    // private SwitchMessageFieldsImplementation switchMessageFieldsImplementation; // REMOVED

    public PACSConfigurationSliderDetails(PACSConfiguration pacsConfig) { // Constructor updated
        this.pacsConfig = pacsConfig;
        // this.switchMessageFieldsImplementation = switchMessageFieldsImplementation; // REMOVED
        try {
            add(createDivSection(pacsConfig));
        } catch (Exception e) {
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(PACSConfiguration pacsConfig) {
        Div div = new Div();

        // 1. REQTYPE
        CustomListItem reqType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.FILE_TEXT),
                textGenerator(pacsConfig.getReqType()),  getTranslation("PACSConfig.ReqType"));
        reqType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reqType.getContent().setSpacing(Bottom.XS);
        reqType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(reqType);

        // 2. ORIGMSGTYPE
        CustomListItem origMsgType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.FILE_TEXT_O),
                textGenerator(pacsConfig.getOrigMsgType()),  getTranslation("PACSConfig.OrigMsgType"));
        origMsgType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        origMsgType.getContent().setSpacing(Bottom.XS);
        origMsgType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(origMsgType);

        // 3. TRANSTATUS
        CustomListItem tranStatus = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CLUSTER),
                textGenerator(pacsConfig.getTranStatus()),  getTranslation("PACSConfig.TranStatus"));
        tranStatus.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        tranStatus.getContent().setSpacing(Bottom.XS);
        tranStatus.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(tranStatus);

        // 4. REASONCODE
        CustomListItem reasonCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TAG),
                textGenerator(pacsConfig.getReasonCode()),  getTranslation("PACSConfig.ReasonCode"));
        reasonCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reasonCode.getContent().setSpacing(Bottom.XS);
        reasonCode.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(reasonCode);

        // 5. ISENABLED (Number to String)
        String isEnabledText = (pacsConfig.getIsEnabled() != null && pacsConfig.getIsEnabled() == 1) ? "Enable" : "Disable";
        CustomListItem isEnabled = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CHECK_SQUARE),
                isEnabledText,  getTranslation("PACSConfig.IsEnabled"));
        isEnabled.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isEnabled.getContent().setSpacing(Bottom.XS);
        isEnabled.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(isEnabled);

        // 6. ACTIONREVERT (Number to String)
        String actionRevertText = (pacsConfig.getActionRevert() != null && pacsConfig.getActionRevert() == 1) ? "Yes" : "No";
        CustomListItem actionRevert = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.ROTATE_LEFT),
                actionRevertText,  getTranslation("PACSConfig.ActionRevert"));
        actionRevert.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        actionRevert.getContent().setSpacing(Bottom.XS);
        actionRevert.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(actionRevert);

        // 7. REASONDESC (Reason Description)
        CustomListItem reasonDesc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.COMMENT),
                textGenerator(pacsConfig.getReasonDesc()),  getTranslation("PACSConfig.ReasonDesc"));
        reasonDesc.getContent().setSpacing(Bottom.XS);
        reasonDesc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reasonDesc.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(reasonDesc);

        return div;
    }

    // setMessageBody method ki ab zaroorat nahi hai
    // private String setMessageBody(String body, String fieldCodes) {
    //    ...
    // }


    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }
}