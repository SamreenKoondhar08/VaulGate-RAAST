package com.gmail.moeez.spring.ui.views.NotificationsConfig;

import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

/**
 * Created by Dawood on 4/1/2020.
 */
public class NotificationsConfigSliderDetails extends Div {

    protected MyLogger Logger = MyLogger.getLogger(NotificationsConfigSliderDetails.class);
    private NotificationsConfig notificationsConfig;

    public NotificationsConfigSliderDetails(NotificationsConfig notificationsConfig) {
        this.notificationsConfig = notificationsConfig;
        try {
            add(createDivSection(notificationsConfig));
        } catch (Exception e) {
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(NotificationsConfig notificationsConfig) {
        Div div = new Div();

        CustomListItem customerType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(notificationsConfig.getCustomerType()), getTranslation("NotificationsConfig.CustomerType"));
        customerType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customerType.getContent().setSpacing(Bottom.XS);
        customerType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customerType);

        CustomListItem notificationsCount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(notificationsConfig.getNotificationCount()), getTranslation("NotificationsConfig.NotificationsCount"));
        notificationsCount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        notificationsCount.getContent().setSpacing(Bottom.XS);
        notificationsCount.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(notificationsCount);

        CustomListItem category = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(notificationsConfig.getCategory()), getTranslation("NotificationsConfig.Category"));
        category.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        category.getContent().setSpacing(Bottom.XS);
        category.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(category);

        CustomListItem patterntoreplace = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(notificationsConfig.getPatternToReplace()), getTranslation("NotificationsConfig.PatternToReplace"));
        patterntoreplace.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        patterntoreplace.getContent().setSpacing(Bottom.XS);
        patterntoreplace.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(patterntoreplace);

        CustomListItem patternreplacedby = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(notificationsConfig.getPatternReplacedBy()), getTranslation("NotificationsConfig.PatternReplacedBy"));
        patternreplacedby.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        patternreplacedby.getContent().setSpacing(Bottom.XS);
        patternreplacedby.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(patternreplacedby);


        return div;
    }
    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }
}
