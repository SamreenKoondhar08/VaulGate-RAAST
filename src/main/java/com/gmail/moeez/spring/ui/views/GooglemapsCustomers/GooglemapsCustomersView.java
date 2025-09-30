package com.gmail.moeez.spring.ui.views.GooglemapsCustomers;

import com.flowingcode.vaadin.addons.googlemaps.*;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerDeviceSessionLog;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSKycStatusImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog.TransactionLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.FontSize;
import com.gmail.moeez.spring.ui.util.TextColor;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BoxSizing;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SecurityQuestions.CustomerSecurityQuestions.CustomerSecurityQuestionsFilter;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.gmail.moeez.spring.ui.views.UserManagement.Users.UsersSearchForm;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

@Route(value="googlemapscustomers", layout = MainLayout.class)
public class GooglemapsCustomersView extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(GooglemapsCustomersView.class);
    private Notification notification = new Notification();

    private double lat = 0.0D;
    private double lon = 0.0D;

    private FlexBoxLayout flexBoxLayout;

    @Autowired
    TransactionLogImplementation transactionLogImplementation;

    @Autowired
    private MWCustomerImplementation mwCustomerImplementation;

    @Autowired
    private CMSKycStatusImplementation cmsKycStatusImplementation;


    List<GoogleMapMarker> newMarkersList = new ArrayList<>();
    List<GoogleMapMarker> oldMarkersList = new ArrayList<>();


    private String greenIconUrl = "images/logos/Location-Green-48x48.png";
    private String RedIconUrl = "images/logos/Location-Red-48x48.png";
//    private String illicoURLForCenter = "images/logos/illico-48x48.png";
private String illicoURLForCenter = "images/logos/RAAST_48x32.png";


    String apiKey = "AIzaSyD1M51o0v-ceUaeT9zHCdRM6JpeiCQeL70";
    private HorizontalLayout identifiersLayout;

    private GoogleMapsCustomersSearchForm googleMapsCustomersSearchForm;

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!UserSessionUtility.checkUserHasPermission(Access.VDN_APPUSERS_GOOGLEMAPS_LIST)){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        Logger.info("GooglemapsCustomersView Page Started");
        UI.getCurrent().getPage().setTitle(getTranslation("main.CustomersMaps"));
        try {
            notification.setDuration(1000);
            notification.setPosition(Notification.Position.BOTTOM_START);
            super.onAttach(attachEvent);
            this.setLat(-4.322447);
            this.setLon(15.307045);


            createMainInstructions();
            secLog(UserAction.VIEW_PAGE, "Page Started");

        }catch(Exception e){
//                e.printStackTrace();
            Logger.error("Error in attaching view(" + GooglemapsCustomersView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        try {
            super.onDetach(detachEvent);
        }catch(Exception e){
            Logger.error("Error in detaching view(" + GooglemapsCustomersView.class + "): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private void createMainInstructions(){
        setViewContent(createContent());
    }

    private Component createContent(){
        flexBoxLayout = new FlexBoxLayout(createSearchForm(),createIdentifiers(),createGoogleMaps());

        flexBoxLayout.setFlexDirection(FlexDirection.COLUMN);
        flexBoxLayout.setBoxSizing(BoxSizing.BORDER_BOX);
        flexBoxLayout.setPadding(Horizontal.RESPONSIVE_X, Vertical.RESPONSIVE_X);
        return flexBoxLayout;
    }

    private HorizontalLayout createIdentifiers(){

        HorizontalLayout centerComponent = new HorizontalLayout(
                new Image(this.illicoURLForCenter,"CENTRE"),
                UIUtils.createLabel(FontSize.L,TextColor.HEADER," CENTRE"));
        centerComponent.setAlignItems(FlexComponent.Alignment.CENTER);
        centerComponent.setSpacing(true);

        HorizontalLayout onlineComponent = new HorizontalLayout(
                new Image(this.greenIconUrl,"ONLINE"),
                UIUtils.createLabel(FontSize.L,TextColor.HEADER," ONLINE"));
        onlineComponent.setAlignItems(FlexComponent.Alignment.CENTER);
        onlineComponent.setSpacing(true);


        HorizontalLayout offlineComponent =  new HorizontalLayout(
                new Image(this.RedIconUrl,"OFFLINE"),
                UIUtils.createLabel(FontSize.L,TextColor.HEADER," OFFLINE"));
        offlineComponent.setAlignItems(FlexComponent.Alignment.CENTER);
        offlineComponent.setSpacing(true);

        identifiersLayout = new HorizontalLayout(centerComponent,onlineComponent,offlineComponent);
        identifiersLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        identifiersLayout.setMargin(true);
        identifiersLayout.setPadding(true);
        identifiersLayout.setSpacing(true);
        return identifiersLayout;
    }

    private Component createSearchForm() {
        this.googleMapsCustomersSearchForm = new GoogleMapsCustomersSearchForm(this.mwCustomerImplementation,this.cmsKycStatusImplementation);
        this.googleMapsCustomersSearchForm.cancel.addClickListener(e -> {
            this.googleMapsCustomersSearchForm.googleMapsCustomersFilters.binder.readBean(null);
        });

        FlexBoxLayout content = new FlexBoxLayout(this.googleMapsCustomersSearchForm);
        content.setPadding(Horizontal.XS, Vertical.S);
        return content;
    }

    private GoogleMap createGoogleMaps(){
        GoogleMap googleMap = new GoogleMap(apiKey,null,null);
        googleMap.setMapType(GoogleMap.MapType.TERRAIN);
        googleMap.setSizeFull();
        googleMap.setCenter(new LatLon(this.getLat(),this.getLon()));

        googleMap.addMarker("CENTRE - KINSHASA", new LatLon(this.getLat(),this.getLon()), true, this.illicoURLForCenter);

        this.googleMapsCustomersSearchForm.search.addClickListener( event -> {
            try {
                googleMap.setZoom(1);
                if(this.googleMapsCustomersSearchForm.googleMapsCustomersFilters.binder.isValid()) {
                    this.oldMarkersList = newMarkersList;
//                    List<TransactionLog> listTransactionLog = getTransactionListFromFilters(this.googleMapsCustomersSearchForm.googleMapsCustomersFilters);
//                    this.newMarkersList = getMapsCustomerLocations(listTransactionLog,this.RedIconUrl,this.greenIconUrl);
                    if(this.googleMapsCustomersSearchForm.googleMapsCustomersFilters != null && this.googleMapsCustomersSearchForm.googleMapsCustomersFilters.getCheckFirstTimeLoginLocationFilter() != null
                        && this.googleMapsCustomersSearchForm.googleMapsCustomersFilters.getCheckFirstTimeLoginLocationFilter().getKey().equals(EnumCaptions.YesNoBooleanEnum.YES.getKey())) {
                        this.newMarkersList = getFirstTimeLoginCustomersMarkers(this.googleMapsCustomersSearchForm.googleMapsCustomersFilters);
                    }
                    else {
                        this.newMarkersList = getCustomersMarkersFromFilters(this.googleMapsCustomersSearchForm.googleMapsCustomersFilters);
                    }

                    int listSize = this.oldMarkersList.size();


//                    for(GoogleMapMarker googleMapMarker : this.oldMarkersList){
//                        if(googleMapMarker != null){
//                            googleMap.removeMarker(googleMapMarker);
//                        }
//                    }
                    Logger.info("Removing previous markers..");
                    for(int iterator = 0 ; iterator < listSize ; iterator++){
                        if(this.oldMarkersList != null && this.oldMarkersList.get(iterator) != null){
                            googleMap.removeMarker(this.oldMarkersList.get(iterator));
                        }
                    }
                    Logger.info("Removing previous markers completed..");


                    listSize = this.newMarkersList.size();

                    Logger.info("Adding new markers..");
                    for(int iterator = 0 ; iterator < listSize ; iterator++){
                        if(this.newMarkersList != null && this.newMarkersList.get(iterator) != null){
                            googleMap.addMarker(this.newMarkersList.get(iterator));
                        }
                    }
                    Logger.info("Adding new markers completed..");


//                    for(GoogleMapMarker googleMapMarker : this.newMarkersList){
//                        if(googleMapMarker != null){
//                            googleMap.addMarker(googleMapMarker);
//                        }
//                    }



                    secLog(UserAction.SEARCH,this.googleMapsCustomersSearchForm.googleMapsCustomersFilters);
                } else {
                    BinderValidationStatus<GoogleMapsCustomersFilters> validate = this.googleMapsCustomersSearchForm.googleMapsCustomersFilters.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
//
            } catch (Exception ex) {
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
                presentUnsucessfulNotification(ex);
            }
        });

        googleMap.setWidthFull();
        googleMap.setHeight("760px");

        return googleMap;
    }

//    private  List<TransactionLog> getTransactionListFromObject(List<Object[]> objectList,GoogleMapsCustomersFilters googleMapsCustomersFilters){
//        String regex = "[0-9]+";
//        List<TransactionLog> listTransactionLog = new ArrayList<>();
//        for(Object[] obj : objectList){
//            if(obj != null) {
//                String transactionDateTime = String.valueOf(obj[0]);
//                String mobileNumber = String.valueOf(obj[1]);
//                System.out.println("TransactionDateTime : " + transactionDateTime + " mobilenumber : "+mobileNumber);
//                if(mobileNumber.matches(regex)) {
//                    listTransactionLog.add(this.transactionLogImplementation.findAllTransactionLogByDateTimeandMobile(mobileNumber, transactionDateTime,
//                                googleMapsCustomersFilters.getKycStatusFilter() != null ? googleMapsCustomersFilters.getKycStatusFilter().getKey() : null,
//                                googleMapsCustomersFilters.getIsOnlineFilter() != null ? googleMapsCustomersFilters.getIsOnlineFilter().getKey() : null
//                                ));
//                    }
//            }
//        }
//        return listTransactionLog;
//    }

//    private  List<TransactionLog> getTransactionListFromFilters(GoogleMapsCustomersFilters googleMapsCustomersFilters){
//        if(googleMapsCustomersFilters.getCheckFirstTimeLoginLocationFilter() != null &&
//                googleMapsCustomersFilters.getCheckFirstTimeLoginLocationFilter().getKey().equals(EnumCaptions.YesNoBooleanEnum.YES.getKey()))  {
//            return this.transactionLogImplementation.findFirstLoginCustomersCoordinates(
//                    googleMapsCustomersFilters.getMobilenumberFilter() != null ? googleMapsCustomersFilters.getMobilenumberFilter() : null
//            );
//        }
//        else {
//            return this.transactionLogImplementation.findAllCustomersCoordinates(
//                    googleMapsCustomersFilters.getMwCustomerFilter() != null ? googleMapsCustomersFilters.getMwCustomerFilter().getMobileNumber() : null,
//                    googleMapsCustomersFilters.getMobilenumberFilter() != null ? googleMapsCustomersFilters.getMobilenumberFilter() : null,
//                    googleMapsCustomersFilters.getKycStatusFilter() != null ? googleMapsCustomersFilters.getKycStatusFilter().getId() : null,
//                    googleMapsCustomersFilters.getIsOnlineFilter() != null ?
//                            googleMapsCustomersFilters.getIsOnlineFilter().getKey() ? false : true : null
//            );
//        }
//    }

    private  List<GoogleMapMarker> getCustomersMarkersFromFilters(GoogleMapsCustomersFilters googleMapsCustomersFilters){
        List<GoogleMapMarker> markersList = new ArrayList<>();
        List<MWCustomer> customerList = new ArrayList<>();
        boolean isLoginFlag = false;

        Logger.info("Fetching Customers start..");

        if(googleMapsCustomersFilters.getIsOnlineFilter() != null && googleMapsCustomersFilters.getIsOnlineFilter().getKey().equals(EnumCaptions.YesNoBooleanEnum.YES.getKey())) {
            isLoginFlag = true;
            customerList = this.mwCustomerImplementation.findAllCustomersLocationsOnline(
                    googleMapsCustomersFilters.getMwCustomerFilter() != null ? googleMapsCustomersFilters.getMwCustomerFilter() : null,
                    googleMapsCustomersFilters.getMobilenumberFilter() != null ? googleMapsCustomersFilters.getMobilenumberFilter() : null,
                    googleMapsCustomersFilters.getKycStatusFilter() != null ? googleMapsCustomersFilters.getKycStatusFilter().getId() : null
            );
        } else if (googleMapsCustomersFilters.getIsOnlineFilter() != null && googleMapsCustomersFilters.getIsOnlineFilter().getKey().equals(EnumCaptions.YesNoBooleanEnum.NO.getKey())){
            isLoginFlag = false;
            customerList = this.mwCustomerImplementation.findAllCustomersLocationsOffline(
                    googleMapsCustomersFilters.getMwCustomerFilter() != null ? googleMapsCustomersFilters.getMwCustomerFilter() : null,
                    googleMapsCustomersFilters.getMobilenumberFilter() != null ? googleMapsCustomersFilters.getMobilenumberFilter() : null,
                    googleMapsCustomersFilters.getKycStatusFilter() != null ? googleMapsCustomersFilters.getKycStatusFilter().getId() : null
            );
        }
        else {
            customerList = this.mwCustomerImplementation.findAllCustomersLocations(
                    googleMapsCustomersFilters.getMwCustomerFilter() != null ? googleMapsCustomersFilters.getMwCustomerFilter() : null,
                    googleMapsCustomersFilters.getMobilenumberFilter() != null ? googleMapsCustomersFilters.getMobilenumberFilter() : null,
                    googleMapsCustomersFilters.getKycStatusFilter() != null ? googleMapsCustomersFilters.getKycStatusFilter().getId() : null
            );
        }
            for (MWCustomer mwCustomer : customerList) {
                if (mwCustomer != null) {
//                List<MWCustomerDeviceSessionLog> mwCustomerDeviceSessionLogs = this.mwCustomerImplementation.findIsCustomerActive(mwCustomer);
                    if (googleMapsCustomersFilters.getIsOnlineFilter() != null && googleMapsCustomersFilters.getIsOnlineFilter().getKey() != null) {
                        mwCustomer.setLoggedIn(isLoginFlag);
                    }
                    else{
                        Logger.info("Finding customer session : " + mwCustomer.getId());
                        List<MWCustomerDeviceSessionLog> mwCustomerDeviceSessionLog = this.mwCustomerImplementation.findIsCustomerActive(mwCustomer);
                        if(mwCustomerDeviceSessionLog != null && !mwCustomerDeviceSessionLog.isEmpty()){
                            mwCustomer.setLoggedIn(true);
                        }else {
                            mwCustomer.setLoggedIn(false);
                        }
                    }

                    if (googleMapsCustomersFilters.getIsOnlineFilter() != null && googleMapsCustomersFilters.getIsOnlineFilter().getKey().equals(EnumCaptions.YesNoBooleanEnum.YES.getKey())
                            && mwCustomer.getLoggedIn()
                    ) {
                        markersList.add(new GoogleMapMarker(((mwCustomer.getUsername() != null ? mwCustomer.getUsername() : "").toUpperCase() + " - " + (mwCustomer.getKYCStatus() != null ? mwCustomer.getKYCStatus().getName().toUpperCase() : "NA") + " - " + mwCustomer.getMobileNumber()),
                                new LatLon(Double.valueOf(mwCustomer.getLastLoginLatitude() != null ? mwCustomer.getLastLoginLatitude() : "0"),
                                        Double.valueOf(mwCustomer.getLastLoginLongitude() != null ? mwCustomer.getLastLoginLongitude() : "0")),
                                true,
                                this.greenIconUrl)
                        );
                    } else if (googleMapsCustomersFilters.getIsOnlineFilter() != null && googleMapsCustomersFilters.getIsOnlineFilter().getKey().equals(EnumCaptions.YesNoBooleanEnum.NO.getKey())
                            && !mwCustomer.getLoggedIn()
                    ) {
                        markersList.add(new GoogleMapMarker(((mwCustomer.getUsername() != null ? mwCustomer.getUsername() : "").toUpperCase() + " - " + (mwCustomer.getKYCStatus() != null ? mwCustomer.getKYCStatus().getName().toUpperCase() : "NA") + " - " + mwCustomer.getMobileNumber()),
                                new LatLon(Double.valueOf(mwCustomer.getLastLoginLatitude() != null ? mwCustomer.getLastLoginLatitude() : "0"),
                                        Double.valueOf(mwCustomer.getLastLoginLongitude() != null ? mwCustomer.getLastLoginLongitude() : "0")),
                                true, this.RedIconUrl));
                    } else if (googleMapsCustomersFilters.getIsOnlineFilter() == null) {
                        markersList.add(new GoogleMapMarker(((mwCustomer.getUsername() != null ? mwCustomer.getUsername() : "").toUpperCase() + " - " + (mwCustomer.getKYCStatus() != null ? mwCustomer.getKYCStatus().getName().toUpperCase() : "NA") + " - " + mwCustomer.getMobileNumber()

                        ),
                                new LatLon(Double.valueOf(mwCustomer.getLastLoginLatitude() != null ? mwCustomer.getLastLoginLatitude() : "0"),
                                        Double.valueOf(mwCustomer.getLastLoginLongitude() != null ? mwCustomer.getLastLoginLongitude() : "0")),
                                true,
                                mwCustomer.getLoggedIn() ? this.greenIconUrl : this.RedIconUrl));
                    }
                }
            }
        Logger.info("Fetching Customers completed..");
        return markersList;
    }

    private  List<GoogleMapMarker> getFirstTimeLoginCustomersMarkers(GoogleMapsCustomersFilters googleMapsCustomersFilters){
        List<GoogleMapMarker> markersList = new ArrayList<>();
        List<MWCustomer> customerList = this.mwCustomerImplementation.findAllCustomersLocations(
                googleMapsCustomersFilters.getMwCustomerFilter() != null ? googleMapsCustomersFilters.getMwCustomerFilter() : null,
                googleMapsCustomersFilters.getMobilenumberFilter() != null ? googleMapsCustomersFilters.getMobilenumberFilter() : null,
                googleMapsCustomersFilters.getKycStatusFilter() != null ? googleMapsCustomersFilters.getKycStatusFilter().getId() : null
        );
        for(MWCustomer mwCustomer : customerList) {
            if(mwCustomer != null) {
                List<MWCustomerDeviceSessionLog> mwCustomerDeviceSessionLog = this.mwCustomerImplementation.findIsCustomerActive(mwCustomer);
                if(mwCustomerDeviceSessionLog != null && !mwCustomerDeviceSessionLog.isEmpty()){
                    mwCustomer.setLoggedIn(true);
                }else {
                    mwCustomer.setLoggedIn(false);
                }
                markersList.add(new GoogleMapMarker(((mwCustomer.getUsername() + " - " + mwCustomer.getKYCStatus().getName()) + " - " + mwCustomer.getMobileNumber()).toUpperCase(),
                        new LatLon(Double.valueOf(mwCustomer.getFirstLoginLatitude() != null ? mwCustomer.getFirstLoginLatitude() : "0"),
                                Double.valueOf(mwCustomer.getFirstLoginLongitude() != null ? mwCustomer.getFirstLoginLongitude() : "0")),
                        true,
                        mwCustomer.getLoggedIn() ? this.greenIconUrl : this.RedIconUrl)
                );
            }
        }
        return markersList;
    }



//    private List<GoogleMapMarker> getMapsCustomerLocations(List<TransactionLog> coordinatesList, String RedIcon, String GreenIcon) {
//        List<GoogleMapMarker> markersList = new ArrayList<>();
//        for (TransactionLog transactionLog : coordinatesList) {
//            if (transactionLog != null && transactionLog.getWebServiceSecurityParameters() != null) {
//                if (transactionLog.getWebServiceSecurityParameters().getGPSLatitude() != null && transactionLog.getWebServiceSecurityParameters().getGPSLongtitude() != null) {
//                    if (transactionLog.getMwCustomerDeviceSessionLog() != null) {
//                        markersList.add(new GoogleMapMarker((transactionLog.getMwCustomerDeviceSessionLog().getCustomer().getUsername() + " - " + transactionLog.getMwCustomerDeviceSessionLog().getCustomer().getKYCStatus().getName() + " - " + transactionLog.getMobileNumber()).toUpperCase(),
//                                new LatLon(Double.valueOf(transactionLog.getWebServiceSecurityParameters().getGPSLatitude()),
//                                        Double.valueOf(transactionLog.getWebServiceSecurityParameters().getGPSLongtitude())),
//                                true,
//                                transactionLog.getMwCustomerDeviceSessionLog().getExpired() ? RedIcon : GreenIcon)
//                        );
//                    }
//                }
//            }
//        }
//        return markersList;
//    }


    private void presentSuccessfulNotification(String message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_START);
        this.notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        this.notification.setDuration(10000);
        this.notification.setText(message);
        this.notification.setOpened(true);
    }

    private void presentUnsucessfulNotification(Exception message){
        this.notification.removeAll();
        this.notification.setPosition(Notification.Position.BOTTOM_END);
        this.notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        this.notification.setDuration(10000);
        this.notification.setText("Error: " + message.getCause().getMessage());
        this.notification.setOpened(true);
    }


    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }


    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public double getLon() {
        return lon;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }
}

