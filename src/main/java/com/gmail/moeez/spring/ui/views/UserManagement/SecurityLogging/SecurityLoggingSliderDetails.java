package com.gmail.moeez.spring.ui.views.UserManagement.SecurityLogging;

import com.gmail.moeez.spring.Backend.Models.ReportInformation;
import com.gmail.moeez.spring.Backend.Models.User.SecurityLog;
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
public class SecurityLoggingSliderDetails extends Div {
    protected MyLogger Logger = MyLogger.getLogger(SecurityLoggingSliderDetails.class);

    public SecurityLoggingSliderDetails(SecurityLog securityLog) {
        try {
            add(createDivSection(securityLog));
        }catch(Exception e){
            Logger.error("Error in attaching view (SecurityLoggingSliderDetails) : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(SecurityLog securityLog){
        Div div = new Div();

        CustomListItem username = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER),
                textGenerator(securityLog.getUsername()),  getTranslation("SecurityLog.username"));
        username.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        username.getContent().setSpacing(Bottom.XS);
        div.add(username);

        CustomListItem action = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.FACTORY),
                securityLog.getAction() != null ? securityLog.getAction().toString() : "NA",  getTranslation("SecurityLog.action"));
        action.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        action.getContent().setSpacing(Bottom.XS);
        div.add(action);

        CustomListItem accessName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER_HEART),
                textGenerator(securityLog.getAccessName()),  getTranslation("SecurityLog.accessName"));
        accessName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        accessName.getContent().setSpacing(Bottom.XS);
        div.add(accessName);

        CustomListItem accessDesc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.DESKTOP),
                textGenerator(securityLog.getAccessDesc()),  getTranslation("SecurityLog.accessDesc"));
        accessDesc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        accessDesc.getContent().setSpacing(Bottom.XS);
        div.add(accessDesc);

        CustomListItem requestIp = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.PAPERCLIP),
                textGenerator(securityLog.getRequestIp()),  getTranslation("SecurityLog.requestIp"));
        requestIp.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        requestIp.getContent().setSpacing(Bottom.XS);
        div.add(requestIp);

        CustomListItem logLevel = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.LEVEL_UP),
                textGenerator(securityLog.getLogLevel().name()),  getTranslation("SecurityLog.logLevel"));
        logLevel.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        logLevel.getContent().setSpacing(Bottom.XS);
        div.add(logLevel);

        CustomListItem logTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TIMER),
                UIUtils.getLocalDateTime(securityLog.getActivityTime()),  getTranslation("SecurityLog.logTime"));
        logTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        logTime.getContent().setSpacing(Bottom.XS);
        div.add(logTime);

        return div;
    }


    public String textGenerator(String text){
        return (text != null && !text.equals("")) ? text : "NA";
    }
}
