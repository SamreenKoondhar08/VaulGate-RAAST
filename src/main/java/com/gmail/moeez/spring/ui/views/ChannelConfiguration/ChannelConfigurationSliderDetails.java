package com.gmail.moeez.spring.ui.views.ChannelConfiguration;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Channel.ChannelLoggingImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

/**

 * Created by Babar on 27/9/2022.

 **/

public class ChannelConfigurationSliderDetails extends Div {
    protected MyLogger Logger = MyLogger.getLogger(ChannelConfigurationSliderDetails.class);
    private ChannelUI channelUI;
    private ChannelUIImplementation channelUIImplementation;
    private ChannelLoggingImplementation channelLoggingImplementation;


    public ChannelConfigurationSliderDetails(ChannelUI channelUI, ChannelUIImplementation channelUIImplementation, ChannelLoggingImplementation channelLoggingImplementation) {

        this.channelUI = channelUI;
        this.channelUIImplementation=channelUIImplementation;
        this.channelLoggingImplementation=channelLoggingImplementation;

        try {
            add(createDivSection(channelUI));
        }catch(Exception e){
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }



    private Div createDivSection(ChannelUI channelUI){
        Div div = new Div();

        CustomListItem channelName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(channelUI.getChannelName()),  getTranslation("ChannelConfiguration.ChannelName"));
        channelName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        channelName.getContent().setSpacing(Bottom.XS);
        channelName.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(channelName);

        CustomListItem channelIp = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(channelUI.getIp()),  getTranslation("ChannelConfiguration.Ip"));
        channelIp.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        channelIp.getContent().setSpacing(Bottom.XS);
        channelIp.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(channelIp);

        CustomListItem channelPort = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(channelUI.getPort()),  getTranslation("ChannelConfiguration.Port"));
        channelPort.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        channelPort.getContent().setSpacing(Bottom.XS);
        channelPort.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(channelPort);

        CustomListItem channelType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(channelUI.getChannelType()),  getTranslation("ChannelConfiguration.ChannelType"));
        channelType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        channelType.getContent().setSpacing(Bottom.XS);
        channelType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(channelType);

        CustomListItem timeOut = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(channelUI.getTimeOut()),  getTranslation("ChannelConfiguration.TimeOut"));
        timeOut.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        timeOut.getContent().setSpacing(Bottom.XS);
        timeOut.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(timeOut);

        CustomListItem networkType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(channelUI.getNetworkType()),  getTranslation("ChannelConfiguration.NetworkType"));
        networkType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        networkType.getContent().setSpacing(Bottom.XS);
        networkType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(networkType);

        CustomListItem ioFilter = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(channelUI.getIoFilter()),  getTranslation("ChannelConfiguration.ioFilter"));
        ioFilter.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        ioFilter.getContent().setSpacing(Bottom.XS);
        ioFilter.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(ioFilter);

        CustomListItem method = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(channelUI.getMethod()),  getTranslation("ChannelConfiguration.Method"));
        method.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        method.getContent().setSpacing(Bottom.XS);
        method.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(method);

        CustomListItem endPoint = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(channelUI.getEndPoint()),  getTranslation("ChannelConfiguration.endPoint"));
        endPoint.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        endPoint.getContent().setSpacing(Bottom.XS);
        endPoint.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(endPoint);

        CustomListItem macEnable = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(boolToText(channelUI.getMacEnable())),  getTranslation("ChannelConfiguration.macEnable"));
        macEnable.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        macEnable.getContent().setSpacing(Bottom.XS);
        macEnable.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(macEnable);

        CustomListItem pinEnable = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(boolToText(channelUI.getPinEnable())),  getTranslation("ChannelConfiguration.pinEnable"));
        pinEnable.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        pinEnable.getContent().setSpacing(Bottom.XS);
        pinEnable.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(pinEnable);


        return div;
    }


    private String boolToText(boolean bool){
        return (bool == false ? "False" : "True");
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }


}
