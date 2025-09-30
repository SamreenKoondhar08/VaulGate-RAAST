//package com.gmail.moeez.spring.ui.views.SystemConfiguration;
//
//import com.gmail.moeez.spring.Backend.Models.SystemConfig.SystemConfig;
//import com.gmail.moeez.spring.Backend.RepositoryImplementations.SystemConfigImplementation.SystemConfigImplementation;
//import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
//import com.gmail.moeez.spring.ui.components.CustomListItem;
//import com.gmail.moeez.spring.ui.layout.size.Bottom;
//import com.gmail.moeez.spring.ui.util.UIUtils;
//import com.gmail.moeez.spring.ui.util.css.FlexWrap;
//import com.vaadin.flow.component.html.Div;
//import com.vaadin.flow.component.icon.VaadinIcon;
//import com.vaadin.flow.component.orderedlayout.FlexComponent;
//import org.apache.commons.lang3.exception.ExceptionUtils;
//
//
//public class SystemConfigurationSliderDetails extends Div {
//    protected MyLogger Logger = MyLogger.getLogger(SystemConfigurationSliderDetails.class);
//    private SystemConfig systemConfig;
//    private SystemConfigImplementation systemConfigImplementation;
//
//    public SystemConfigurationSliderDetails(SystemConfig systemConfig, SystemConfigImplementation systemConfigImplementation) {
//
//        this.systemConfig = systemConfig;
//        this.systemConfigImplementation = systemConfigImplementation;
//        try {
//            add(createDivSection(systemConfig));
//        }catch(Exception e){
//            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
//        }
//    }
//
//
//    private Div createDivSection(SystemConfig systemConfig){
//        Div div = new Div();
//
//        CustomListItem identifier = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INFO_CIRCLE),
//                textGenerator(systemConfig.getIdentifier()),  getTranslation("SystemConfig.Identifier"));
//        identifier.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        identifier.getContent().setSpacing(Bottom.XS);
//        identifier.getContent().setFlexWrap(FlexWrap.WRAP);
//        div.add(identifier);
//
//        CustomListItem value = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INPUT),
//                textGenerator(systemConfig.getValue()),  getTranslation("SystemConfig.Value"));
//        value.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        value.getContent().setSpacing(Bottom.XS);
//        value.getContent().setFlexWrap(FlexWrap.WRAP);
//        div.add(value);
//
//        return div;
//    }
//
//    public String textGenerator(String text){
//        return (text != null && !text.equals("") )? text : "NA";
//    }
//
//}