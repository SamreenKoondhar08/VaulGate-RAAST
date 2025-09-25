package com.gmail.moeez.spring.ui.views.MWCustomerActivityLogging;//package com.gmail.moeez.spring.ui.views.MWCustomerActivityLogging;
//
//import com.gmail.moeez.spring.Backend.Models.CustomerActivityLogging;
//import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
//import com.gmail.moeez.spring.services.EnumCaptions;
//import com.gmail.moeez.spring.ui.components.CustomListItem;
//import com.gmail.moeez.spring.ui.layout.size.Bottom;
//import com.gmail.moeez.spring.ui.util.UIUtils;
//import com.vaadin.flow.component.html.Div;
//import com.vaadin.flow.component.icon.VaadinIcon;
//import com.vaadin.flow.component.orderedlayout.FlexComponent;
//import org.apache.commons.lang3.exception.ExceptionUtils;
//
//public class MWCustomerActivityLoggingSliderDetails extends Div {
//    protected MyLogger Logger = MyLogger.getLogger(this.getClass());
//
//    public MWCustomerActivityLoggingSliderDetails(CustomerActivityLogging entity) {
//        try {
//            add(createDivSection(entity));
//        }catch(Exception e){
//            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
//        }
//    }
//
//    private Div createDivSection(CustomerActivityLogging entity){
//        Div div = new Div();
//
//        CustomListItem token = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
//                entity.getToken() != null ? entity.getToken() : "NA",  getTranslation("MWMerchant.token"));
//        token.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        token.getContent().setSpacing(Bottom.XS);
//        div.add(token);
//
//
//
////        CustomListItem customerid = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
////                entity.getMwCustomerSearchEntity().getCustomer_id() != null ? entity.getMwCustomerSearchEntity().getCustomer_id() : "NA",  getTranslation("MWCustomer.customerid"));
////        customerid.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
////        customerid.getContent().setSpacing(Bottom.XS);
////        div.add(customerid);
//
////        CustomListItem merchantcode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
////                entity.getMerchant() != null ? entity.getMerchant().getMerchantcode() : "NA",  getTranslation("MWMerchant.merchantcode"));
////        merchantcode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
////        merchantcode.getContent().setSpacing(Bottom.XS);
////        div.add(merchantcode);
//
//        CustomListItem mobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
//                entity.getMwCustomerSearchEntity() != null ? entity.getMwCustomerSearchEntity().getMobileNumber() : "NA",  getTranslation("MWCustomer.mobileNumber"));
//        mobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        mobileNumber.getContent().setSpacing(Bottom.XS);
//        div.add(mobileNumber);
//
////        CustomListItem businessname = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
////                entity.getMerchant() != null ? entity.getMerchant().getBusinessname() : "NA", getTranslation("MWMerchant.businessname"));
////        businessname.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
////        businessname.getContent().setSpacing(Bottom.XS);
////        div.add(businessname);
//
//        CustomListItem createddatetime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
//                entity.getCreatedatetime() != null ? UIUtils.getLocalDateTimeString(entity.getCreatedatetime()) : "NA", getTranslation("MWMerchant.createddatetime"));
//        createddatetime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        createddatetime.getContent().setSpacing(Bottom.XS);
//        div.add(createddatetime);
//
//        CustomListItem expiredatetime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
//                entity.getExpiredatetime() != null ? UIUtils.getLocalDateTimeString(entity.getExpiredatetime()) : "NA", getTranslation("MWMerchant.expiredatetime"));
//        expiredatetime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        expiredatetime.getContent().setSpacing(Bottom.XS);
//        div.add(expiredatetime);
//
//        CustomListItem isExpired = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
//                entity.getExpired() != null ? getTranslation(EnumCaptions.YesNoBooleanEnum.valueOfKey(entity.getExpired()).getName()) : "NA", getTranslation("MWMerchantSession.isexpire"));
//        isExpired.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        isExpired.getContent().setSpacing(Bottom.XS);
//        div.add(isExpired);
//
//        return div;
//    }
//
//    public String textGenerator(String text){
//        return (text != null && !text.equals("") )? text : "NA";
//    }
//}
