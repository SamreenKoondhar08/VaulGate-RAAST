package com.gmail.moeez.spring.ui.views.SMSConfiguration;

import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

/**
 * Created by Dawood on 4/2/2020.
 */
public class SMSConfigSliderDetails extends Div {

    protected MyLogger Logger = MyLogger.getLogger(SMSConfigSliderDetails.class);
    private SMSConfig smsConfig;
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    public SMSConfigSliderDetails(SMSConfig smsConfig, SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.smsConfig = smsConfig;
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
        try {
            add(createDivSection(smsConfig));
        } catch (Exception e) {
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(SMSConfig smsConfig) {
        Div div = new Div();

        CustomListItem customerType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                smsConfig.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(smsConfig.getCustomerType()).toString() : "NA",  getTranslation("SmsConfig.CustomerType"));
        customerType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customerType.getContent().setSpacing(Bottom.XS);
        customerType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customerType);

        CustomListItem smsType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                smsConfig.getCategory(),  getTranslation("SmsConfig.Category"));
        smsType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        smsType.getContent().setSpacing(Bottom.XS);
        smsType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(smsType);

        CustomListItem smsMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                setMessageBody(smsConfig.getEngMessage(),smsConfig.getFields()),  getTranslation("SmsConfig.EnglishMessage"));
        smsMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        smsMessage.getContent().setSpacing(Bottom.XS);
        smsMessage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(smsMessage);

//        CustomListItem FrenchMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//                setMessageBody(smsConfig.getFraMessage(),smsConfig.getFields()),  getTranslation("SmsConfig.FrenchMessage"));
//       FrenchMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//       FrenchMessage.getContent().setSpacing(Bottom.XS);
//       FrenchMessage.getContent().setFlexWrap(FlexWrap.WRAP);
//       div.add(FrenchMessage);

        CustomListItem DestinationEnglishMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                setMessageBody(smsConfig.getDestEngMesage(),smsConfig.getDestFields()),  getTranslation("SmsConfig.DestinationEnglishMessage"));
        DestinationEnglishMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        DestinationEnglishMessage.getContent().setSpacing(Bottom.XS);
        DestinationEnglishMessage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(DestinationEnglishMessage);


//        CustomListItem DestinationFrenchMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//                setMessageBody(smsConfig.getDestFraMessage(),smsConfig.getDestFields()),  getTranslation("SmsConfig.DestinationFrenchMessage"));
//        DestinationFrenchMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        DestinationFrenchMessage.getContent().setSpacing(Bottom.XS);
//        DestinationFrenchMessage.getContent().setFlexWrap(FlexWrap.WRAP);
//        div.add(DestinationFrenchMessage);

        CustomListItem reason = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(smsConfig.getReason()),  getTranslation("SmsLogs.Reason"));
        reason.getContent().setSpacing(Bottom.XS);
        reason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reason.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(reason);

        return div;
    }

    private String setMessageBody(String body, String fieldCodes) {
        StringBuilder messageBody = new StringBuilder(body != null ? body : "");
        String[] fields = null;
        int iterator = 0;
        if(fieldCodes != null && !fieldCodes.equals("")) {
            fields = fieldCodes.split(",");
            for (int initializer = 0; initializer < messageBody.length(); initializer++) {
                if (messageBody.charAt(initializer) == '%') {
                    messageBody.replace(initializer, initializer + 1, " " + (this.switchMessageFieldsImplementation.
                            findByFieldCode(fields[iterator]) != null ? this.switchMessageFieldsImplementation.
                            findByFieldCode(fields[iterator]).getFieldName().toString() : "") + " ");
                    iterator = iterator != fields.length - 1 ? iterator + 1 : 0;
                }
            }
        }
        return messageBody.toString();
    }


    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }
}
