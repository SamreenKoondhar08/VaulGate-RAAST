package com.gmail.moeez.spring.ui.views.Logs.SmsOTPLogs;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.UserService;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

/**
 * Created by Dawood on 3/30/2020.
 */
public class SmsOTPDetails extends Div {

    private Notification notification = new Notification();

    protected MyLogger Logger = MyLogger.getLogger(SmsOTPDetails.class);
    private SMSOTPLogs smsotpLogs;

    public SmsOTPDetails(SMSOTPLogs smsotpLogs) {
        this.smsotpLogs = smsotpLogs;
        try {
            add(createDivSection(smsotpLogs));
        }catch(Exception e){
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(SMSOTPLogs smsOTPLogs){
        Div div = new Div();

        CustomListItem mobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(smsOTPLogs.getMobileNumber()),  getTranslation("SmsOTPLogs.MobileNumber"));
        mobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        mobileNumber.getContent().setSpacing(Bottom.XS);
        mobileNumber.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(mobileNumber);

        CustomListItem customerType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                smsOTPLogs.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(smsOTPLogs.getCustomerType()).toString() : "NA",  getTranslation("SmsOTPLogs.CustomerType"));
        customerType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customerType.getContent().setSpacing(Bottom.XS);
        customerType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customerType);

        CustomListItem smsType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                smsOTPLogs.getOTP(),  getTranslation("SmsOTPLogs.OTP"));
        smsType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        smsType.getContent().setSpacing(Bottom.XS);
        smsType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(smsType);

        CustomListItem isVerified = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
            boolToText(smsOTPLogs.isVerified()),  getTranslation("SmsOTPLogs.IsVerified"));
        isVerified.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isVerified.getContent().setSpacing(Bottom.XS);
        isVerified.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(isVerified);

        CustomListItem isExpired = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                boolToText(smsOTPLogs.isExpired()),  getTranslation("SmsOTPLogs.isExpired"));
        isExpired.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isExpired.getContent().setSpacing(Bottom.XS);
        isExpired.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(isExpired);
           /////// hiba 7 Nov
        /////// hiding it for confidentiality
//        if(UserService.isRoot((User) SpringVaadinSession.getCurrent().getAttribute("User"))){
//            CustomListItem smsMessage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//                    textGenerator(smsOTPLogs.getSmsMessage()), getTranslation("SmsOTPLogs.Message"));
//            smsMessage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//            smsMessage.getContent().setSpacing(Bottom.XS);
//            smsMessage.getContent().setFlexWrap(FlexWrap.WRAP);
//            div.add(smsMessage);
//        }

        CustomListItem reason = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(smsOTPLogs.getReason()),  getTranslation("SmsOTPLogs.Reason"));
        reason.getContent().setSpacing(Bottom.XS);
        reason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reason.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(reason);

        CustomListItem txnRef = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(smsOTPLogs.getTxnRefNumber()),  getTranslation("SmsOTPLogs.TransactionReferenceNumber"));
        txnRef.getContent().setSpacing(Bottom.XS);
        txnRef.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        txnRef.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(txnRef);

        CustomListItem sentDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                smsOTPLogs.getSentDateTime() != null ? UIUtils.getLocalDateTimeString(smsOTPLogs.getSentDateTime()) : "NA",  getTranslation("SmsOTPLogs.SentDateTime"));
        sentDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        sentDateTime.getContent().setSpacing(Bottom.XS);
        sentDateTime.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(sentDateTime);

        CustomListItem verifyDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
               smsOTPLogs.getVerifyDateTime() != null ? UIUtils.getLocalDateTimeString(smsOTPLogs.getVerifyDateTime()) : "NA",  getTranslation("SmsOTPLogs.VerifyDateTime"));
        verifyDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        verifyDateTime.getContent().setSpacing(Bottom.XS);
        verifyDateTime.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(verifyDateTime);

        CustomListItem createdDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                smsOTPLogs.getCreationDateTime() != null ? UIUtils.getLocalDateTimeString(smsOTPLogs.getCreationDateTime()) : "NA",  getTranslation("SmsOTPLogs.CreatedDateTime"));
        createdDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        createdDateTime.getContent().setSpacing(Bottom.XS);
        createdDateTime.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(createdDateTime);

        CustomListItem expiryDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                smsOTPLogs.getExpiryDateTime() != null ? UIUtils.getLocalDateTimeString(smsOTPLogs.getExpiryDateTime()) : "NA",  getTranslation("SmsOTPLogs.ExpireDateTime"));
        expiryDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        expiryDateTime.getContent().setSpacing(Bottom.XS);
        expiryDateTime.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(expiryDateTime);



        return div;
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }

    private String boolToText(boolean bool){
        return (bool == false ? "False" : "True");
    }
}
