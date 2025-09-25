package com.gmail.moeez.spring.ui.views.Logs.SmsLogs;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import com.gmail.moeez.spring.Backend.Models.SwitchMessageFields;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.stream.IntStream;

/**
 * Created by Dawood on 3/30/2020.
 */
public class SmsLogsDetails extends Div {

    private Notification notification = new Notification();

    protected MyLogger Logger = MyLogger.getLogger(SmsLogsDetails.class);
    private SMSLogs smsLogs;
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    public SmsLogsDetails(SMSLogs smsLogs, SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.smsLogs = smsLogs;
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
        try {
            add(createDivSection(smsLogs));
        }catch(Exception e){
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }



    private Div createDivSection(SMSLogs smsLogs){
        Div div = new Div();

        CustomListItem mobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(smsLogs.getMobileNumber()),  getTranslation("SmsLogs.MobileNumber"));
        mobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        mobileNumber.getContent().setSpacing(Bottom.XS);
        mobileNumber.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(mobileNumber);

        CustomListItem customerType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                smsLogs.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(smsLogs.getCustomerType()).toString() : "NA",  getTranslation("SmsLogs.CustomerType"));
        customerType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customerType.getContent().setSpacing(Bottom.XS);
        customerType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customerType);

        CustomListItem smsType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                smsLogs.getCategory(),  getTranslation("SmsLogs.Category"));
        smsType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        smsType.getContent().setSpacing(Bottom.XS);
        smsType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(smsType);

        ///// hiba 7 Nov
        ///// hiding it for confidentiality

//        CustomListItem smsMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//                textGenerator(smsLogs.getSmsMessage()),  getTranslation("SmsLogs.Message"));
//        smsMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        smsMessage.getContent().setSpacing(Bottom.XS);
//        smsMessage.getContent().setFlexWrap(FlexWrap.WRAP);
//        div.add(smsMessage);


        CustomListItem reason = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(smsLogs.getReason()),  getTranslation("SmsLogs.Reason"));
        reason.getContent().setSpacing(Bottom.XS);
        reason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reason.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(reason);

        CustomListItem sentDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                UIUtils.getLocalDateTimeString(smsLogs.getSentDateTime()),  getTranslation("SmsLogs.SentDateTime"));
        sentDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        sentDateTime.getContent().setSpacing(Bottom.XS);
        sentDateTime.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(sentDateTime);

        CustomListItem createdDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                UIUtils.getLocalDateTimeString(smsLogs.getCreationDateTime()),  getTranslation("SmsLogs.CreatedDateTime"));
        createdDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        createdDateTime.getContent().setSpacing(Bottom.XS);
        createdDateTime.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(createdDateTime);

        return div;
    }
//
//    private String setMessageBody(String body, String fieldCodes) {
//        StringBuilder messageBody = new StringBuilder(body);
//        String[] fields = null;
//        int iterator = 0;
//        if(fieldCodes != null && !fieldCodes.equals("")) {
//            fields = fieldCodes.split(",");
//            for (int initializer = 0; initializer < messageBody.length(); initializer++) {
//                if (messageBody.charAt(initializer) == '%') {
//                    messageBody.replace(initializer, initializer + 1, " " + (this.switchMessageFieldsImplementation.
//                            findByFieldCode(fields[iterator]) != null ? this.switchMessageFieldsImplementation.
//                            findByFieldCode(fields[iterator]).getFieldName().toString() : "") + " ");
//                    iterator = iterator != fields.length - 1 ? iterator + 1 : 0;
//                }
//            }
//        }
//        return messageBody.toString();
//    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }

}
