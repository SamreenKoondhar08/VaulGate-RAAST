package com.gmail.moeez.spring.ui.views.CustomerNotificationsConfig;

import com.gmail.moeez.spring.Backend.Models.Notifications.CustomerNotificationsConfig;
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
public class CustomerNotificationsConfigSliderDetails extends Div {

    protected MyLogger Logger = MyLogger.getLogger(CustomerNotificationsConfigSliderDetails.class);
    private CustomerNotificationsConfig customerNotificationsConfig;
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;

    public CustomerNotificationsConfigSliderDetails(CustomerNotificationsConfig customerNotificationsConfig,SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.customerNotificationsConfig = customerNotificationsConfig;
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
        try {
            add(createDivSection(customerNotificationsConfig));
        } catch (Exception e) {
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(CustomerNotificationsConfig customerNotificationsConfig) {
        Div div = new Div();

        CustomListItem customerType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                customerNotificationsConfig.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(customerNotificationsConfig.getCustomerType()).toString() : "NA",  getTranslation("CustomerNotificationsConfig.CustomerType"));
        customerType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customerType.getContent().setSpacing(Bottom.XS);
        customerType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customerType);

        CustomListItem smsType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(customerNotificationsConfig.getCategory()),  getTranslation("CustomerNotificationsConfig.Category"));
        smsType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        smsType.getContent().setSpacing(Bottom.XS);
        smsType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(smsType);

        CustomListItem title = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(customerNotificationsConfig.getEngTitle()),  getTranslation("CustomerNotificationsConfig.EnglishTitle"));
        title.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        title.getContent().setSpacing(Bottom.XS);
        title.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(title);

        CustomListItem smsMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                setMessageBody(customerNotificationsConfig.getEngBody(),customerNotificationsConfig.getFields()),  getTranslation("CustomerNotificationsConfig.EnglishMessage"));
        smsMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        smsMessage.getContent().setSpacing(Bottom.XS);
        smsMessage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(smsMessage);


        CustomListItem reason = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(customerNotificationsConfig.getReason()),  getTranslation("CustomerNotificationsConfig.Reason"));
        reason.getContent().setSpacing(Bottom.XS);
        reason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reason.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(reason);

        CustomListItem FrenchTitle = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(customerNotificationsConfig.getFraTitle()),  getTranslation("CustomerNotificationsConfig.FrenchTitle"));
        title.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        title.getContent().setSpacing(Bottom.XS);
        title.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(FrenchTitle);

        CustomListItem FrenchSmsMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                setMessageBody(customerNotificationsConfig.getFraBody(),customerNotificationsConfig.getFields()),  getTranslation("CustomerNotificationsConfig.FrenchMessage"));
        smsMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        smsMessage.getContent().setSpacing(Bottom.XS);
        smsMessage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(FrenchSmsMessage);

        CustomListItem DestEnglishTitle = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(customerNotificationsConfig.getDestEngTitle()),  getTranslation("CustomerNotificationsConfig.DestEnglishTitle"));
        title.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        title.getContent().setSpacing(Bottom.XS);
        title.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(DestEnglishTitle);

        CustomListItem DestEnglishSmsMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                customerNotificationsConfig.getDestEngBody() != null ? setMessageBody(customerNotificationsConfig.getDestEngBody(),customerNotificationsConfig.getDestFields())
                 : "NA",  getTranslation("CustomerNotificationsConfig.DestEnglishMessage"));
        smsMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        smsMessage.getContent().setSpacing(Bottom.XS);
        smsMessage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(DestEnglishSmsMessage);


        CustomListItem DestFrenchTitle = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(customerNotificationsConfig.getDestFraTitle()),  getTranslation("CustomerNotificationsConfig.DestFrenchTitle"));
        title.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        title.getContent().setSpacing(Bottom.XS);
        title.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(DestFrenchTitle);

        CustomListItem DestFrenchSmsMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                customerNotificationsConfig.getDestFraBody() != null ?  setMessageBody(customerNotificationsConfig.getDestFraBody(),customerNotificationsConfig.getDestFields()) : "NA",  getTranslation("CustomerNotificationsConfig.DestFrenchMessage"));
        smsMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        smsMessage.getContent().setSpacing(Bottom.XS);
        smsMessage.getContent().setFlexWrap(FlexWrap.WRAP);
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
