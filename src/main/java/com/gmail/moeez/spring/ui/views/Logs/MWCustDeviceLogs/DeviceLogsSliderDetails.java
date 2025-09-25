package com.gmail.moeez.spring.ui.views.Logs.MWCustDeviceLogs;

import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

public class DeviceLogsSliderDetails extends Div {

    protected MyLogger Logger = MyLogger.getLogger(DeviceLogsSliderDetails.class);
    private MWCustDeviceLog deviceLog;

    public DeviceLogsSliderDetails(MWCustDeviceLog deviceLog) {
        this.deviceLog = deviceLog;
        try {
            add(createDivSection(deviceLog));
        }catch(Exception e){
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(MWCustDeviceLog deviceLog){
        Div div = new Div();

        // Customer Information
        CustomListItem customer = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER),
                deviceLog.getCustomerId() != null ?
                        (deviceLog.getCustomerId().getFirstname() + " " +
                                (deviceLog.getCustomerId().getLastname() != null ? deviceLog.getCustomerId().getLastname() : "")) : "NA",
                getTranslation("DeviceLogs.Customer"));
        customer.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customer.getContent().setSpacing(Bottom.XS);
        customer.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customer);

        CustomListItem mobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.PHONE),
                deviceLog.getCustomerId() != null ? deviceLog.getCustomerId().getMobileNumber() : "NA",
                getTranslation("DeviceLogs.CustomerMobileNumber"));
        mobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        mobileNumber.getContent().setSpacing(Bottom.XS);
        mobileNumber.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(mobileNumber);

        // Device Information
        CustomListItem deviceModel = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.MOBILE),
                textGenerator(deviceLog.getDeviceModel()),
                getTranslation("DeviceLogs.DeviceModel"));
        deviceModel.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        deviceModel.getContent().setSpacing(Bottom.XS);
        deviceModel.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(deviceModel);

        CustomListItem deviceId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.BARCODE),
                textGenerator(deviceLog.getDeviceId()),
                getTranslation("DeviceLogs.DeviceId"));
        deviceId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        deviceId.getContent().setSpacing(Bottom.XS);
        deviceId.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(deviceId);

        CustomListItem operatingSystem = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.COG),
                textGenerator(deviceLog.getOperatingSystem()),
                getTranslation("DeviceLogs.OperatingSystem"));
        operatingSystem.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        operatingSystem.getContent().setSpacing(Bottom.XS);
        operatingSystem.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(operatingSystem);

        CustomListItem screenResolution = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.DESKTOP),
                textGenerator(deviceLog.getScreen_resolution()),
                getTranslation("DeviceLogs.ScreenResolution"));
        screenResolution.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        screenResolution.getContent().setSpacing(Bottom.XS);
        screenResolution.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(screenResolution);

        // Security Information
        CustomListItem isRooted = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.SHIELD),
                deviceLog.getIsRooted() != null ?
                        ("true".equals(deviceLog.getIsRooted()) ? "Yes" : "No") : "Unknown",
                getTranslation("DeviceLogs.IsRooted"));
        isRooted.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isRooted.getContent().setSpacing(Bottom.XS);
        isRooted.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(isRooted);

        CustomListItem baseIntegrity = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CHECK_CIRCLE),
                deviceLog.getBaseIntegrity() != null ?
                        ("true".equals(deviceLog.getBaseIntegrity()) ? "Yes" : "No") : "Unknown",
                getTranslation("DeviceLogs.BaseIntegrity"));
        baseIntegrity.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        baseIntegrity.getContent().setSpacing(Bottom.XS);
        baseIntegrity.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(baseIntegrity);

        CustomListItem ctsProfile = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.DIPLOMA),
                deviceLog.getCtsProfile() != null ?
                        ("true".equals(deviceLog.getCtsProfile()) ? "Yes" : "No") : "Unknown",
                getTranslation("DeviceLogs.CtsProfile"));
        ctsProfile.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        ctsProfile.getContent().setSpacing(Bottom.XS);
        ctsProfile.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(ctsProfile);

        // Device Identifiers
        CustomListItem imei = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.HASH),
                textGenerator(deviceLog.getIMEI()),
                getTranslation("DeviceLogs.IMEI"));
        imei.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        imei.getContent().setSpacing(Bottom.XS);
        imei.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(imei);

        CustomListItem agent = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INFO_CIRCLE),
                textGenerator(deviceLog.getAgent()),
                getTranslation("DeviceLogs.Agent"));
        agent.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        agent.getContent().setSpacing(Bottom.XS);
        agent.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(agent);

        return div;
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("")) ? text : "NA";
    }
}