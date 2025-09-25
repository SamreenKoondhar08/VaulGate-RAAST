package com.gmail.moeez.spring.ui.views.EmailsConfig;

import com.gmail.moeez.spring.Backend.Models.Emails.EmailsConfig;
import com.gmail.moeez.spring.Backend.Models.Notifications.CustomerNotificationsConfig;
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
 * Created by Hritik on 14/06/2023.
 */

public class EmailsConfigSliderDetails extends Div {

    protected MyLogger Logger = MyLogger.getLogger(EmailsConfigSliderDetails.class);
    private EmailsConfig emailsConfig;
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;


    public EmailsConfigSliderDetails(EmailsConfig emailsConfig, SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.emailsConfig = emailsConfig;
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;

        try {
            add(createDivSection(emailsConfig));
        } catch (Exception e) {
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }


    private Div createDivSection(EmailsConfig emailsConfig) {
        Div div = new Div();

        CustomListItem customerType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                emailsConfig.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(emailsConfig.getCustomerType()).toString() : "NA",  getTranslation("EmailsConfig.CustomerType"));
        customerType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customerType.getContent().setSpacing(Bottom.XS);
        customerType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customerType);

        CustomListItem emailType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getCategory()),  getTranslation("EmailsConfig.Category"));
        emailType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        emailType.getContent().setSpacing(Bottom.XS);
        emailType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(emailType);

        CustomListItem subject = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getEngSubject()),  getTranslation("EmailsConfig.EnglishSubject"));
        subject.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        subject.getContent().setSpacing(Bottom.XS);
        subject.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(subject);

        CustomListItem emailMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                setMessageBody(emailsConfig.getEngMessage(),emailsConfig.getFields()),  getTranslation("EmailsConfig.EnglishMessage"));
        emailMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        emailMessage.getContent().setSpacing(Bottom.XS);
        emailMessage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(emailMessage);


        CustomListItem reason = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getReason()),  getTranslation("EmailsConfig.Reason"));
        reason.getContent().setSpacing(Bottom.XS);
        reason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reason.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(reason);

        CustomListItem FrenchSubject = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getFraSubject()),  getTranslation("EmailsConfig.FrenchSubject"));
        subject.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        subject.getContent().setSpacing(Bottom.XS);
        subject.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(FrenchSubject);

        CustomListItem FrenchEmailMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                setMessageBody(emailsConfig.getFraMessage(),emailsConfig.getFields()),  getTranslation("EmailsConfig.FrenchMessage"));
        emailMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        emailMessage.getContent().setSpacing(Bottom.XS);
        emailMessage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(FrenchEmailMessage);

        CustomListItem DestEnglishTitle = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getDestEngSubject()),  getTranslation("EmailsConfig.DestEnglishSubject"));
        subject.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        subject.getContent().setSpacing(Bottom.XS);
        subject.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(DestEnglishTitle);

        CustomListItem DestEnglishSmsMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                emailsConfig.getDestEngMessage() != null ? setMessageBody(emailsConfig.getDestEngSubject(),emailsConfig.getDestFields())
                        : "NA",  getTranslation("EmailsConfig.DestEnglishMessage"));
        emailMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        emailMessage.getContent().setSpacing(Bottom.XS);
        emailMessage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(DestEnglishSmsMessage);


        CustomListItem DestFrenchTitle = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getDestFraSubject()),  getTranslation("EmailsConfig.DestFrenchSubject"));
        subject.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        subject.getContent().setSpacing(Bottom.XS);
        subject.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(DestFrenchTitle);

        CustomListItem DestFrenchSmsMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                emailsConfig.getDestFraMessage() != null ?  setMessageBody(emailsConfig.getDestFraSubject(),emailsConfig.getDestFields()) : "NA",  getTranslation("EmailsConfig.DestFrenchMessage"));
        emailMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        emailMessage.getContent().setSpacing(Bottom.XS);
        emailMessage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(DestFrenchSmsMessage);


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
