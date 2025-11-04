package com.gmail.moeez.spring.ui.views.RaastRejectCode;

import com.gmail.moeez.spring.Backend.Models.RaastRejectCode.RaastRejectCode;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

public class RaastRejectCodeSliderDetails extends Div {

    protected MyLogger Logger = MyLogger.getLogger(RaastRejectCodeSliderDetails.class);
    private RaastRejectCode raastRejectCode;

    public RaastRejectCodeSliderDetails(RaastRejectCode raastRejectCode) {
        this.raastRejectCode = raastRejectCode;
        try {
            add(createDivSection(raastRejectCode));
        } catch (Exception e) {
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(RaastRejectCode raastRejectCode) {
        Div div = new Div();

        // 1. SYSTEM_RESP_CODE
        CustomListItem systemRespCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INFO_CIRCLE),
                textGenerator(raastRejectCode.getSystemRespCode()), getTranslation("RaastRejectCode.SystemRespCode"));
        systemRespCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        systemRespCode.getContent().setSpacing(Bottom.XS);
        systemRespCode.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(systemRespCode);

        // 2. CODE
        CustomListItem code = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CODE),
                textGenerator(raastRejectCode.getCode()), getTranslation("RaastRejectCode.Code"));
        code.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        code.getContent().setSpacing(Bottom.XS);
        code.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(code);

        // 3. DESCRIPTION
        CustomListItem description = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CLIPBOARD_TEXT),
                textGenerator(raastRejectCode.getDescription()), getTranslation("RaastRejectCode.Description"));
        description.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        description.getContent().setSpacing(Bottom.XS);
        description.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(description);

        return div;
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }
}