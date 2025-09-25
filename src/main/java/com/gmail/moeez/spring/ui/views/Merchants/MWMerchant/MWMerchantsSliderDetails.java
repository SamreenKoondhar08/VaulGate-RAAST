package com.gmail.moeez.spring.ui.views.Merchants.MWMerchant;

import com.gmail.moeez.spring.Backend.Models.Merchants.MWMerchant;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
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

public class MWMerchantsSliderDetails extends Div {
    protected MyLogger Logger = MyLogger.getLogger(this.getClass());

    public MWMerchantsSliderDetails(MWMerchant entity) {
        try {
            add(createDivSection(entity));
        }catch(Exception e){
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(MWMerchant entity){
        Div div = new Div();

        CustomListItem merchantid = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(entity.getMerchantid()),  getTranslation("MWMerchant.merchantid"));
        merchantid.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        merchantid.getContent().setSpacing(Bottom.XS);
        div.add(merchantid);

        CustomListItem merchantcode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(entity.getMerchantcode()),  getTranslation("MWMerchant.merchantcode"));
        merchantcode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        merchantcode.getContent().setSpacing(Bottom.XS);
        div.add(merchantcode);

        CustomListItem mobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(entity.getMobilenumber()),  getTranslation("MWMerchant.mobilenumber"));
        mobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        mobileNumber.getContent().setSpacing(Bottom.XS);
        div.add(mobileNumber);

        CustomListItem firstname = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(entity.getFirstname()),  getTranslation("MWCustomer.Firstname"));
        firstname.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        firstname.getContent().setSpacing(Bottom.XS);
        div.add(firstname);

        CustomListItem lastname = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(entity.getLastname()),  getTranslation("MWCustomer.lastname"));
        lastname.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        lastname.getContent().setSpacing(Bottom.XS);
        div.add(lastname);

        CustomListItem emailaddress = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(entity.getEmailaddress()),  getTranslation("MWMerchant.emailaddress"));
        emailaddress.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        emailaddress.getContent().setSpacing(Bottom.XS);
        div.add(emailaddress);

        CustomListItem businessname = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                entity.getStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getStatus()).getName()) : "NA", getTranslation("MWMerchant.emailaddress"));
        businessname.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        businessname.getContent().setSpacing(Bottom.XS);
        div.add(businessname);

        CustomListItem cnic = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(entity.getCnic()),  getTranslation("MWCustomer.identification"));
        cnic.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        cnic.getContent().setSpacing(Bottom.XS);
        div.add(cnic);

        CustomListItem firstLogin = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                entity.getFirstlogin() != null ? getTranslation(EnumCaptions.YesNoEnumBoolean.valueOfKey(entity.getFirstlogin().equals("1") ? true : false).getName()) : "NA",  getTranslation("MWCustomer.firstLogin"));
        firstLogin.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        firstLogin.getContent().setSpacing(Bottom.XS);
        div.add(firstLogin);

        CustomListItem status = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                entity.getStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getStatus()).getName()) : "NA",  getTranslation("MWCustomer.status"));
        status.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        status.getContent().setSpacing(Bottom.XS);
        div.add(status);

        CustomListItem IdentificationType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                entity.getIdentificationtype() != null ? entity.getIdentificationtype() : "",
                getTranslation("MWCustomer.IdentificationType"));
        IdentificationType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        IdentificationType.getContent().setSpacing(Bottom.XS);
        div.add(IdentificationType);

        CustomListItem DateofBirth = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR_CLOCK),
                entity.getDateofbirth() != null ? entity.getDateofbirth().toString() : "NA",  getTranslation("MWCustomer.DateofBirth"));
        DateofBirth.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        DateofBirth.getContent().setSpacing(Bottom.XS);
        div.add(DateofBirth);

        CustomListItem address = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                entity.getAddress() != null ? entity.getAddress() : "",
                getTranslation("MWCustomer.Address"));
        address.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        address.getContent().setSpacing(Bottom.XS);
        div.add(address);

        FlexBoxLayout customerPictureLayout = new FlexBoxLayout();
        CustomListItem customerPicture = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                getTranslation("MWCustomer.CustomerPicture"));
        customerPictureLayout.add(customerPicture);
        customerPictureLayout.add(createPicture(entity.getCustomerpicture()));
        customerPictureLayout.setFlexDirection(FlexDirection.COLUMN);
        div.add(customerPictureLayout);

        FlexBoxLayout cnicPictureFrontLayout = new FlexBoxLayout();
        CustomListItem cnicPictureFront = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                getTranslation("MWCustomer.CnicFrontImage"));
        cnicPictureFrontLayout.add(cnicPictureFront);
        cnicPictureFrontLayout.add(createPicture(entity.getCnicpicturefront()));
        cnicPictureFrontLayout.setFlexDirection(FlexDirection.COLUMN);
        div.add(cnicPictureFrontLayout);

        FlexBoxLayout cnicPictureBackLayout = new FlexBoxLayout();
        CustomListItem cnicPictureBack = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                getTranslation("MWCustomer.CnicBackImage"));
        cnicPictureBackLayout.add(cnicPictureBack);
        cnicPictureBackLayout.add(createPicture(entity.getCnicpictureback()));
        cnicPictureBackLayout.setFlexDirection(FlexDirection.COLUMN);
        div.add(cnicPictureBackLayout);



        return div;
    }

    private FlexBoxLayout createPicture(String picture) {
        FlexBoxLayout imageLayout = new FlexBoxLayout();
        imageLayout.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.XL);
        if(picture != null) {
            Image image = convertToImage(Base64.getDecoder().decode((picture)), "Picture");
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
