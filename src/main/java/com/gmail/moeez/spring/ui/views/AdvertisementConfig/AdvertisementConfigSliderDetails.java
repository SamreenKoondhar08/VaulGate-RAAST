package com.gmail.moeez.spring.ui.views.AdvertisementConfig;

import com.gmail.moeez.spring.Backend.Models.AdvertisementConfiguration.AdvertisementConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSProductImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Size;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.server.InputStreamFactory;
import com.vaadin.flow.server.StreamResource;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Base64;

/**
 * Created by Dawood on 4/3/2020.
 */
public class AdvertisementConfigSliderDetails extends Div {

    protected MyLogger Logger = MyLogger.getLogger(AdvertisementConfigSliderDetails.class);
    private AdvertisementConfig advertisementConfig;

    public AdvertisementConfigSliderDetails(AdvertisementConfig advertisementConfig) {
        this.advertisementConfig = advertisementConfig;
        try {
            add(createDivSection(advertisementConfig));
        } catch (Exception e) {
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(AdvertisementConfig advertisementConfig) {
        Div div = new Div();

        CustomListItem customerType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                advertisementConfig.getCustomerType() != null ? EnumCaptions.CustomerTypeEnum.valueOfKey(advertisementConfig.getCustomerType()).toString() : "NA",  getTranslation("AdvertisementConfig.CustomerType"));
        customerType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        customerType.getContent().setSpacing(Bottom.XS);
        customerType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(customerType);

//        CustomListItem product = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//                advertisementConfig.getProduct() != null ? advertisementConfig.getProduct().getPRODUCT_NAME() : "NA",  getTranslation("AdvertisementConfig.CustomerType"));
//        product.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        product.getContent().setSpacing(Bottom.XS);
//        product.getContent().setFlexWrap(FlexWrap.WRAP);
//        div.add(product);

        CustomListItem smsType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                advertisementConfig.getCategory(),  getTranslation("AdvertisementConfig.Category"));
        smsType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        smsType.getContent().setSpacing(Bottom.XS);
        smsType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(smsType);

        CustomListItem age = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                advertisementConfig.getAge(),  getTranslation("AdvertisementConfig.Age"));
        age.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        age.getContent().setSpacing(Bottom.XS);
        age.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(age);


        CustomListItem advertisementType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(advertisementConfig.getAdvertisementType()),  getTranslation("AdvertisementConfig.AdvertisementType"));
        advertisementType.getContent().setSpacing(Bottom.XS);
        advertisementType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        advertisementType.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(advertisementType);

        CustomListItem imageOne = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                "",getTranslation("AdvertisementConfig.FirstAdvertisement"));
        imageOne.getContent().setSpacing(Bottom.XS);
        imageOne.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        imageOne.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(imageOne);
        div.add(createLogoSection(advertisementConfig.getAdvertisementFirstImage()));

        CustomListItem secondImage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                "",getTranslation("AdvertisementConfig.SecondAdvertisement"));
        secondImage.getContent().setSpacing(Bottom.XS);
        secondImage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        secondImage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(secondImage);
        div.add(createLogoSection(advertisementConfig.getAdvertisementSecondImage()));

        CustomListItem thirdImage = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                "",getTranslation("AdvertisementConfig.ThirdAdvertisement"));
        thirdImage.getContent().setSpacing(Bottom.XS);
        thirdImage.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        thirdImage.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(thirdImage);
        div.add(createLogoSection(advertisementConfig.getAdvertisementThirdImage()));

        return div;
    }

    private FlexBoxLayout createLogoSection(String picture) {
        FlexBoxLayout imageLayout = new FlexBoxLayout();
        imageLayout.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.XL);
        if(picture != null) {
            Image image = convertToImage(Base64.getDecoder().decode((picture)), "Advertisement Picture");
            image.setHeight("200px");
            image.setWidth("200px");
            imageLayout.add(image);
        }
        else{
            imageLayout.add("Not Found");
        }
        return imageLayout;

    }

    private Image convertToImage(byte[] imageData, String alterLabel){
        StreamResource streamResource = new StreamResource("", new InputStreamFactory() {
            @Override
            public InputStream createInputStream() {
                return new ByteArrayInputStream(imageData);
            }
        });
        return new Image(streamResource, alterLabel);
    }


    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }
}
