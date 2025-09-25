package com.gmail.moeez.spring.ui.views.Logs.NotificationsLogs;

import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsLogs;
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
import com.vaadin.flow.data.renderer.LocalDateTimeRenderer;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Created by Dawood on 3/31/2020.
 */
public class NotificationsLogsSliderDetails  extends Div {

    private Notification notification = new Notification();

    protected MyLogger Logger = MyLogger.getLogger(NotificationsLogsSliderDetails.class);
    private NotificationsLogs notificationsLogs;
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    public NotificationsLogsSliderDetails(NotificationsLogs notificationsLogs, SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.notificationsLogs = notificationsLogs;
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
        try {
            add(createDivSection(notificationsLogs));
        }catch(Exception e){
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(NotificationsLogs notificationsLogs){
        Div div = new Div();

        CustomListItem customerType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(notificationsLogs.getCustomerType()),  getTranslation("NotificationsLogs.CustomerType"));
        customerType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customerType.getContent().setSpacing(Bottom.XS);
        customerType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customerType);

        CustomListItem category = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(notificationsLogs.getCategory()),  getTranslation("NotificationsLogs.Category"));
        category.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        category.getContent().setSpacing(Bottom.XS);
        category.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(category);

        CustomListItem title = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(notificationsLogs.getNotificationTitle()),  getTranslation("NotificationsLogs.NotificationTitle"));
        title.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        title.getContent().setSpacing(Bottom.XS);
        title.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(title);
        /////// hiba 7 Nov
        /////// hiding it for confidentiality

//        CustomListItem smsMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//                textGenerator(notificationsLogs.getNotificationBody()),  getTranslation("NotificationsLogs.NotificationBody"));
//        smsMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        smsMessage.getContent().setSpacing(Bottom.XS);
//        smsMessage.getContent().setFlexWrap(FlexWrap.WRAP);
//        div.add(smsMessage);


        CustomListItem reason = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(notificationsLogs.getReason()),  getTranslation("NotificationsLogs.Reason"));
        reason.getContent().setSpacing(Bottom.XS);
        reason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reason.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(reason);

        CustomListItem sentDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                notificationsLogs.getSentDateTime() != null ? UIUtils.getLocalDateTimeString(notificationsLogs.getSentDateTime()) : "NA"
                ,  getTranslation("NotificationsLogs.SentDateTime"));
        sentDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        sentDateTime.getContent().setSpacing(Bottom.XS);
        sentDateTime.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(sentDateTime);
        CustomListItem createdDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                notificationsLogs.getCreationDateTime() != null ? UIUtils.getLocalDateTimeString(notificationsLogs.getCreationDateTime()).toString() : "NA",
                 getTranslation("NotificationsLogs.CreatedDateTime"));
        createdDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        createdDateTime.getContent().setSpacing(Bottom.XS);
        createdDateTime.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(createdDateTime);

        return div;
    }

//    private String setMessageBody(String body, String fieldCodes) {
//        StringBuilder messageBody = new StringBuilder(body != null ? body : "");
//        String[] fields = null;
//        fields = fieldCodes.split(",");
//        int iterator = 0;
//        for (int initializer = 0; initializer < messageBody.length(); initializer++) {
//            if (messageBody.charAt(initializer) == '%') {
//                messageBody.replace(initializer, initializer + 1, " " + (this.switchMessageFieldsImplementation.
//                        findByFieldCode(fields[iterator]) != null ? this.switchMessageFieldsImplementation.
//                        findByFieldCode(fields[iterator]).getFieldName().toString() : "") + " ");
//                iterator = iterator != fields.length - 1 ? iterator + 1 : 0;
//            }
//        }
//        return messageBody.toString();
//    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }

    private String boolToText(boolean bool){
        return (bool == false ? "False" : "True");
    }
}
