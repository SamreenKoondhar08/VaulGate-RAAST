package com.gmail.moeez.spring.ui.views.SwitchResponseCodes;

import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.aspectj.apache.bcel.classfile.Code;

import javax.swing.text.html.parser.Entity;

public class SwitchResponseCodesSliderDetails extends Div {

    protected MyLogger Logger = MyLogger.getLogger(SwitchResponseCodesSliderDetails.class);

    public SwitchResponseCodesSliderDetails(SwitchRespCodes entity) {
        try {
            add(createDivSection(entity));
        } catch (Exception e) {
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(SwitchRespCodes switchRespCodes) {
        Div div = new Div();

        CustomListItem Entity = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(switchRespCodes.getEntity()), getTranslation("SwitchResponseCodes.Entity"));
        Entity.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        Entity.getContent().setSpacing(Bottom.XS);
        Entity.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(Entity);

        CustomListItem codes = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(switchRespCodes.getCode()), getTranslation("SwitchResponseCodes.Code"));
        codes.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        codes.getContent().setSpacing(Bottom.XS);
        codes.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(codes);

        CustomListItem displayName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(switchRespCodes.getDisplayName()), getTranslation("SwitchResponseCodes.DisplayName"));
        displayName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        displayName.getContent().setSpacing(Bottom.XS);
        displayName.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(displayName);

        CustomListItem title = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(switchRespCodes.getTitle()), getTranslation("SwitchResponseCodes.Title"));
        title.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        title.getContent().setSpacing(Bottom.XS);
        title.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(title);

        // REMOVED: French Title
        // CustomListItem frenchTitle = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
        //         textGenerator(switchRespCodes.getFraTitle()), getTranslation("SwitchResponseCodes.FrenchTitle"));
        // frenchTitle.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        // frenchTitle.getContent().setSpacing(Bottom.XS);
        // frenchTitle.getContent().setFlexWrap(FlexWrap.WRAP);
        // div.add(frenchTitle);

        CustomListItem description = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(switchRespCodes.getDescription()), getTranslation("SwitchResponseCodes.Description"));
        description.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        description.getContent().setSpacing(Bottom.XS);
        description.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(description);

        // REMOVED: French Description
        // CustomListItem fraDescription = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
        //         textGenerator(switchRespCodes.getFraDescription()), getTranslation("SwitchResponseCodes.FrenchDescription"));
        // fraDescription.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        // fraDescription.getContent().setSpacing(Bottom.XS);
        // fraDescription.getContent().setFlexWrap(FlexWrap.WRAP);
        // div.add(fraDescription);


        return div;
    }
    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }
}