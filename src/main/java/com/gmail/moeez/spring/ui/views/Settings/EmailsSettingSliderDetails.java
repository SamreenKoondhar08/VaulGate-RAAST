package com.gmail.moeez.spring.ui.views.Settings;

import com.gmail.moeez.spring.Backend.Models.SettingModels.EmailsSetting;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.views.EmailsConfig.EmailsConfigSliderDetails;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

public class EmailsSettingSliderDetails extends Div {


    protected MyLogger Logger = MyLogger.getLogger(EmailsConfigSliderDetails.class);
    private EmailsSetting emailsSetting;
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;


    public EmailsSettingSliderDetails(EmailsSetting emailsSetting) {
        this.emailsSetting = emailsSetting;

        try {
            add(createDivSection(emailsSetting));
        } catch (Exception e) {
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }

    private Div createDivSection(EmailsSetting emailsConfig) {
        Div div = new Div();

        CustomListItem customerType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                emailsConfig.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(emailsConfig.getCustomerType()).toString() : "NA",  getTranslation("EmailsConfig.CustomerType"));
        customerType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customerType.getContent().setSpacing(Bottom.XS);
        customerType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customerType);

        CustomListItem data = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getData_type()),  "Data Type");
        data.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        data.getContent().setSpacing(Bottom.XS);
        data.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(data);

        CustomListItem status = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getEnabled()),  "Status");
        status.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        status.getContent().setSpacing(Bottom.XS);
        status.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(status);

        CustomListItem length = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getLength()),  "Length");
        length.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        length.getContent().setSpacing(Bottom.XS);
        length.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(length);


        CustomListItem type = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getTran_type()),  "Transaction Type");
        type.getContent().setSpacing(Bottom.XS);
        type.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        type.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(type);

        CustomListItem id = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(emailsConfig.getId().toString()),  "ID");
        id.getContent().setSpacing(Bottom.XS);
        id.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        id.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(id);

        return div;
    }



}
