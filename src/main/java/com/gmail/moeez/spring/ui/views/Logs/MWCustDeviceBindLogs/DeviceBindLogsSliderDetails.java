package com.gmail.moeez.spring.ui.views.Logs.MWCustDeviceBindLogs;

import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.format.DateTimeFormatter;

public class DeviceBindLogsSliderDetails extends Div {

    protected MyLogger Logger = MyLogger.getLogger(DeviceBindLogsSliderDetails.class);
    private MWCustDeviceBindLog deviceBindLog;

    public DeviceBindLogsSliderDetails(MWCustDeviceBindLog deviceBindLog) {
        this.deviceBindLog = deviceBindLog;
        try {
            add(createDivSection(deviceBindLog));
        } catch (Exception e) {
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(MWCustDeviceBindLog deviceBindLog) {
        Div div = new Div();


        CustomListItem customer = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER),
                deviceBindLog.getCustomerId() != null ?
                        (deviceBindLog.getCustomerId().getFirstname() + " " +
                                (deviceBindLog.getCustomerId().getLastname() != null ? deviceBindLog.getCustomerId().getLastname() : "")) : "NA",
                getTranslation("DeviceBindLogs.CustomerName"));
        customer.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customer.getContent().setSpacing(Bottom.XS);
        customer.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customer);

        CustomListItem customerMobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER),
                deviceBindLog.getCustomerId() != null ?
                        (deviceBindLog.getCustomerId().getMobileNumber()) : "NA",
                getTranslation("DeviceBindLogs.CustomerMobileNumber"));
        customerMobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customerMobileNumber.getContent().setSpacing(Bottom.XS);
        customerMobileNumber.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customerMobileNumber);

        CustomListItem status = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INFO_CIRCLE),
                textGenerator(deviceBindLog.getStatus()), getTranslation("DeviceBindLogs.Status"));
        status.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        status.getContent().setSpacing(Bottom.XS);
        status.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(status);

        CustomListItem device = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.MOBILE),
                deviceBindLog.getDeviceId() != null ?
                        deviceBindLog.getDeviceId().getDeviceModel() : "NA",
                getTranslation("DeviceBindLogs.Device"));
        device.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        device.getContent().setSpacing(Bottom.XS);
        device.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(device);

        CustomListItem reason = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.COMMENT),
                textGenerator(deviceBindLog.getReason()), getTranslation("DeviceBindLogs.Reason"));
        reason.getContent().setSpacing(Bottom.XS);
        reason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reason.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(reason);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        CustomListItem createDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR),
                deviceBindLog.getCreateDate() != null ? deviceBindLog.getCreateDate().format(formatter) : "NA",
                getTranslation("DeviceBindLogs.CreateDate"));
        createDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        createDate.getContent().setSpacing(Bottom.XS);
        createDate.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(createDate);

        CustomListItem updateDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR_CLOCK),
                deviceBindLog.getUpdateDate() != null ? deviceBindLog.getUpdateDate().format(formatter) : "NA",
                getTranslation("DeviceBindLogs.UpdateDate"));
        updateDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        updateDate.getContent().setSpacing(Bottom.XS);
        updateDate.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(updateDate);

        return div;
    }

    public String textGenerator(String text) {
        return (text != null && !text.equals("")) ? text : "NA";
    }
}
