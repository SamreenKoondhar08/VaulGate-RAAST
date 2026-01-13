package com.gmail.moeez.spring.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.gmail.moeez.spring.Backend.Models.CMS.CustomerSendSecurityQuestionsHistory;
import com.gmail.moeez.spring.Configuration.ApplicationProperties;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.PortalProperties;
import com.gmail.moeez.spring.Configuration.TranslationProvider;
import com.gmail.moeez.spring.Backend.Models.*;
import com.gmail.moeez.spring.Backend.Models.graphModels.CombinedDashboardGraph;
import com.gmail.moeez.spring.Configuration.security.SecurityUtils;
import com.gmail.moeez.spring.ui.views.Logs.NotificationsLogs.NotificationsLogsListView;
import com.sun.jersey.api.client.AsyncWebResource;
import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientHandlerException;
import com.sun.jersey.api.client.WebResource;
//import com.sun.media.jfxmedia.logging.Logger;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import javax.ws.rs.core.MediaType;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

import static java.util.Locale.ENGLISH;

public class RequestHandler {
    //    public Map<Object, String> responseCodes =new HashMap<Object, String>();
    PortalProperties portalProperties = new PortalProperties();
    protected MyLogger Logger = MyLogger.getLogger(RequestHandler.class);
    private Client client;
    private AgentPortalWsEntity agentPortalWsEntity;
    private Notification notification = new Notification();
    private Integer connectionTimeout = 60000;
    private Integer connectionReadTimeout = 60000;
    ApplicationProperties applicationProperties = new ApplicationProperties();

//    public static final String AGENT_FIRST_LOGIN = "1010";
//    public static final String AGENT_CHANGE_PASSWORD = "1011";
//    public static final String AGENT_APPROVED = "1000";
//    public static final String TransactionApproved = "00";

    private TranslationProvider translationProvider = new TranslationProvider();
//    private final String ENCRYPT_KEY = "DL4ZJ0ZqiqOPSSIlEB2dSQ+H1n1A5sFRDXgpADedKzgL2lgc+SrvM959RqG7UPqC9hq9wv+beu0JYSq5IpcEfcmyxNfWQENQrYxW5hk46lOoOJ1QJopQR7tKT5pQPF81";
    private final String ENCRYPT_KEY = "3lm3l90cwIo9LANfqnF1lOVeWvcvCyg2/hsJ5sBm/ar/tRpbNFD2DMjQK3eA96c3+09pLVx2j7TabsCOrgbdZ+rgUROEibfNh6+ElPLl14e0YSG6ZyuZBbOk/0Y7UNY4";
    private final String ENCRYPT_KEY_RESEND = "gHcm4/La6Cs34fvA8SkfsrMD71LA6wSA9ewIYoMtraAFj0TDvzjb37Ok4W/DTtUC1hSr4WLilpzB+AKBkOEsOg8Yljrkp00NvXBrovojwLHuccdyRLa3KBe3O9vI/kuU";
    private final String ENCRYPT_KEY_SEND_SECURITY_QUESTIONS = "HxigAS9s8pidBb/01rXYSA9toiXW/ENAF1duhiuivR5icIMnVewL5YmevIruC+PIxuv9+4r+KAXye71ILPG5BVVLSS+sI25JslfHnikNFq1t/Oo1qUttMRezd88ae3zT";


    public static String rawopenapi,rawmiddleware , apiServiceGateway; // Added by Affan on 14-September-23
    private final String key = "9852075794EF6B4923F88F439D4ADF8C";
    private final int keySize = 168;


    public RequestHandler() {
////        responseCodes.put("UI1000","Error caught");
//        responseCodes.put("00","Approved");
//        responseCodes.put("01","Limit Exceeded");
//        responseCodes.put("02","Invalid Account");
//        responseCodes.put("03","Account Inactive");
//        responseCodes.put("04","Low Balance");
//        responseCodes.put("05","Invalid Card");
//        responseCodes.put("06","Invalid IMD");
//        responseCodes.put("07","Invalid Card Data");
//        responseCodes.put("08","Invalid Card Record");
//        responseCodes.put("09","Field Error");
//        responseCodes.put("10","Duplicate Transaction");
//        responseCodes.put("11","Bad Transaction Code");
//        responseCodes.put("12","Invalid Card Status");
//        responseCodes.put("13","Internal Database Error");
//        responseCodes.put("14","Warm Card");
//        responseCodes.put("15","Hot Card");
//        responseCodes.put("16","Bad Card Status");
//        responseCodes.put("17","Unknown Auth Mode");
//        responseCodes.put("18","Invalid Transaction Date");
//        responseCodes.put("19","Invalid Currency Code");
//        responseCodes.put("20","No Transaction On IMD");
//        responseCodes.put("21","No Transaction On Account");
//        responseCodes.put("22","Bad Card Cycle Date");
//        responseCodes.put("23","Bad Card Cycle Length");
//        responseCodes.put("24","Bad PIN");
//        responseCodes.put("25","Card Expired");
//        responseCodes.put("26","Access Token Expired/Missing");
//        responseCodes.put("27","Duplicate Customer");
//        responseCodes.put("28","No Account Linked");
//        responseCodes.put("29","Internal Error 29");
//        responseCodes.put("30","Original Transaction Not Found");
//        responseCodes.put("31","WalletGeneralLedger in Provisional State");
//        responseCodes.put("32","Customer Inactive");
//        responseCodes.put("33","Duplicate Linked Account");
//        responseCodes.put("34","Original Not Authorized");
//        responseCodes.put("35","Original already reversed");
//        responseCodes.put("36","Acquirer Reversal");
//        responseCodes.put("37","Invalid Replacement Amount");
//        responseCodes.put("38","Transaction Code Mismatch");
//        responseCodes.put("39","Bad Transaction Type");
//        responseCodes.put("40","Sms Gateway Down");
//        responseCodes.put("41","Expiry Date Mismatch");
//        responseCodes.put("42","Acquirer Adjustment");
//        responseCodes.put("43","Acquirer Nack");
//        responseCodes.put("44","Original Already Nacked");
//        responseCodes.put("45","T2 Data Mismatch");
//        responseCodes.put("46","Unable To Process");
//        responseCodes.put("47","Err Currency Conversion");
//        responseCodes.put("48","Bad Amount");
//        responseCodes.put("49","Internal Error 49");
//        responseCodes.put("50","Host Status Unknown");
//        responseCodes.put("51","Host Not Processing");
//        responseCodes.put("52","Host In Standin Mode");
//        responseCodes.put("53","Host In Bal Downld Mode");
//        responseCodes.put("54","SAF Transmit Mode");
//        responseCodes.put("55","Host Link Down");
//        responseCodes.put("56","Sent To Host");
//        responseCodes.put("57","Bank Link Down");
//        responseCodes.put("58","Transaction Timeout");
//        responseCodes.put("59","Host Reject");
//        responseCodes.put("60","PIN Retries Exhausted");
//        responseCodes.put("61","Transaction Rejected Switch To Contact Interface");
//        responseCodes.put("62","Transaction Rejected Perform With Cardholder Authentication");
//        responseCodes.put("63","Destination Not Found");
//        responseCodes.put("64","Destination Not Registered");
//        responseCodes.put("65","Cash Transaction Not Allowed");
//        responseCodes.put("66","No Transaction Allowed");
//        responseCodes.put("67","Invalid Account Status");
//        responseCodes.put("68","Invalid To Account");
//        responseCodes.put("69","Bad Pin Compare");
//        responseCodes.put("70","Refused Imd");
//        responseCodes.put("71","No Profile Available");
//        responseCodes.put("72","Currency Not Allowed");
//        responseCodes.put("73","Check Digit Failed");
//        responseCodes.put("74","Transaction Source Not Allowed");
//        responseCodes.put("75","Unknown Transaction Source");
//        responseCodes.put("76","Manual Entry Not Allowed");
//        responseCodes.put("77","Refer To Issuer");
//        responseCodes.put("78","Invalid Merchant");
//        responseCodes.put("79","Honour With Id");
//        responseCodes.put("80","Message Format Error");
//        responseCodes.put("81","Security Violation");
//        responseCodes.put("82","Mail Order Not Allowed");
//        responseCodes.put("83","No Comms Key");
//        responseCodes.put("84","No Pin Key");
//        responseCodes.put("85","No Dec Tab");
//        responseCodes.put("86","Incorrect Pin Length");
//        responseCodes.put("87","Cash Retract");
//        responseCodes.put("88","Faulty Dispense");
//        responseCodes.put("89","Short Dispense");
//        responseCodes.put("90","Customer Not Found");
//        responseCodes.put("91","Issuer Reversal");
//        responseCodes.put("92","Account Locked");
//        responseCodes.put("93","Customer Relation Not Found");
//        responseCodes.put("94","Permission Denied");
//        responseCodes.put("95","Transaction Rejected");
//        responseCodes.put("96","Original Already Rejected");
//        responseCodes.put("97","Bad Expiry Date");
//        responseCodes.put("98","Original Amount Incorrect");
//        responseCodes.put("99","Original Data Element Mismatch");
//        responseCodes.put("104","Invalid Company Code");
//        responseCodes.put("101","Mandatory Change Pin");
//        responseCodes.put("102","Refrence Number Is Expire");
//        responseCodes.put("103","Incorrect Online Ref number");
//        responseCodes.put("105","Hotcard Not Approved");
//        responseCodes.put("161","Restricted Min Withdrawal Amount");
//
//        //Raza Adding for NayaPay start
//        responseCodes.put("E01","Error Mobilenum");
//        responseCodes.put("E02","Error Cnic");
//        responseCodes.put("E03","Error Cnic Pic");
//        responseCodes.put("E04","Error Cust Pic");
//        responseCodes.put("E05","Error Mother name");
//        responseCodes.put("E06","Error Father name");
//        responseCodes.put("E07","Error Date of birth");
//        responseCodes.put("E08","Error Nayapay id");
//        responseCodes.put("E09","Error Account num");
//        responseCodes.put("E10","Error Orig pin data");
//        responseCodes.put("E11","Error New pin data");
//        responseCodes.put("E12","Error Bank code");
//        responseCodes.put("E13","Error Bank name");
//        responseCodes.put("E14","Error Otp");
//        responseCodes.put("E15","Error WalletGeneralLedger currency");
//        responseCodes.put("E16","Error Pin data");
//        responseCodes.put("E17","Error Biometric data");
//        responseCodes.put("E18","Error Bank form data");
//        responseCodes.put("E19","Error Amount");
//        responseCodes.put("E20","Error WalletGeneralLedger account");
//        responseCodes.put("E21","Error Account currency");
//        responseCodes.put("E22","Error Src charges");
//        responseCodes.put("E23","Error Dest  charges");
//        responseCodes.put("E24","Error Dest WalletGeneralLedger Account");
//        responseCodes.put("E25","Error Dest WalletGeneralLedger Currency");
//        responseCodes.put("E26","Error General Error");
//        responseCodes.put("E27","Error Txn Ref Num");
//        responseCodes.put("E28","Error Trans Date Time");
//        responseCodes.put("E29","Error Duplicate Customer");
//        responseCodes.put("E30","Error Invalid Cnic");
//        responseCodes.put("E31","Error Invalid Mobile Number");
//        responseCodes.put("E32","Error Unkown");
//        responseCodes.put("E33","Error Cnic Expiry");
//        responseCodes.put("E34","Error Province");
//        responseCodes.put("E35","Error Placeofbirth");
//        responseCodes.put("E36","Error Telecom Provider");
//        responseCodes.put("E37","Error Dest Bank Code");
//        responseCodes.put("E38","Error Dest Account");
//        responseCodes.put("E39","Error Dest Account Currency");
//        responseCodes.put("E40","Error Dest Cnic");
//        responseCodes.put("E41","Error Customer Name");
//        responseCodes.put("E42","Error Invalid Nayapay Id");
//        responseCodes.put("E43","Error Invalid Bank Code");
//        responseCodes.put("E44","Error Orig Data Element");
//        responseCodes.put("E45","Error Atm Id");
//        responseCodes.put("E46","Error Resp Code");
//        responseCodes.put("E47","Error Core Bank Code");
//        responseCodes.put("E48","Error Core Account");
//        responseCodes.put("E49","Error Core Currency");
//        responseCodes.put("E50","Error Card Num");
//        responseCodes.put("E51","Error Card Pin");
//        responseCodes.put("E52","Error Encrypt Data");
//        responseCodes.put("E53","Error Enable Flag");
//        responseCodes.put("E54","Error Invalid Core Account");
//        responseCodes.put("E55","Error Invalid Dest Nayapay Id");
//        responseCodes.put("E56","Error Invalid Dest Bank Code");
//
//        //Raza Adding for NayaPay Askari start
//        responseCodes.put("E57","Error Total Amount");
//        responseCodes.put("E58","Error Bank Charges");
//        responseCodes.put("E59","Error Bank Tax Amount");
//        responseCodes.put("E60","Error Nayapay Charges");
//        responseCodes.put("E61","Error Nayapay Tax Amount");
//        responseCodes.put("E62","Error Deposit Amount");
//        responseCodes.put("E63","Error Credit Txn Ref Num");
//        responseCodes.put("E64","Error Credit Trn Date Time");
//        responseCodes.put("E65","Error Branch Code");
//        responseCodes.put("E66","Error Branch Name");
//        responseCodes.put("E67","Error Deposit Slip");
//        responseCodes.put("E68","Error Teller Id");
//        responseCodes.put("E69","Error Chequeiss Bank Code");
//        responseCodes.put("E70","Error Chequeiss Bank Name");
//        responseCodes.put("E71","Error Chequeiss Branch Name");
//        responseCodes.put("E72","Error Instrument Number");
//        responseCodes.put("E73","Error Cheque Pic");
//        responseCodes.put("E74","Error Cheque Bounce Code");
//        responseCodes.put("E75","Error Cheque Bounce Desc");
//        responseCodes.put("E76","Error Eta Cheque Clearing");
//        responseCodes.put("E77","Error Cheque Trans Date Time");
//        responseCodes.put("E78","Error Principal Amount");
//        responseCodes.put("E79","Error Tran Currency");
//        //Raza Adding for NayaPay Askari end
//
//        responseCodes.put("E80","Error Merchant Id");
//        responseCodes.put("E81","Error Merchant Cat List");
//        responseCodes.put("E82","Error Merchant List");
//        responseCodes.put("E83","Error Daily Limit");
//        responseCodes.put("E84","Error Monthly Limit");
//        responseCodes.put("E85","Error Yearly Limit");
//        responseCodes.put("E86","Error Merchant No Found");
//        responseCodes.put("E87","Error Merchant List No Found");
//        responseCodes.put("E88","Error Merchant Cat List No Found");
//        responseCodes.put("E89","Error Fraud Profile Not Found");
//        responseCodes.put("E90","Error ChannelParams Id");
//        responseCodes.put("E91","Error Allowed Flag");
//        responseCodes.put("E92","Error Delete Type");
//        responseCodes.put("E93","Error Comments");
//        responseCodes.put("E94","Error User Id");
//        responseCodes.put("E95","Error Stan");
//        responseCodes.put("E96","Error Rrn");
//        responseCodes.put("E97","Error Acct Id");
//        responseCodes.put("E98","Error Acct Alias");
//        responseCodes.put("E99","Error Primary");
//        responseCodes.put("E100","Error Acct Balance");
//        responseCodes.put("E101","Error Acct Limit");
//        responseCodes.put("E102","Error Dest User Id");
//        responseCodes.put("E103","Error Address");
//        responseCodes.put("E104","Error City");
//        responseCodes.put("E105","Error Country");
//        responseCodes.put("E106","Error Adv Flag");
//        responseCodes.put("E107","Error Sec Num");
//        responseCodes.put("E108","Error Avail Limit");
//        responseCodes.put("E109","Error Avail Freq");
//        responseCodes.put("E110","Error State");
//        responseCodes.put("E111","Error Reqtime");
//        responseCodes.put("E112","Error Acttime");
//        responseCodes.put("E113","Error Status");
//        responseCodes.put("E114","Error Np Limit");
//        responseCodes.put("E115","Error Lnk Accounts");
//        responseCodes.put("E116","Error Prov WalletGeneralLedger");
//        responseCodes.put("E117","Error Currency");
//        responseCodes.put("E118","Error Transactions");
//        responseCodes.put("E119","Error Acct List");
//        responseCodes.put("E120","Error User Token");
//        responseCodes.put("E121","Error In Out Filter");
//        responseCodes.put("E122","Error Type Filter");
//        responseCodes.put("E123","Error Utility Text");
//        responseCodes.put("E124","Error User Name");
//        responseCodes.put("E125","Error Gps Latitude");
//        responseCodes.put("E126","Error Gps Longitude");
//        responseCodes.put("E127","Error Parent Id");
//        responseCodes.put("E128","Error Merchant Name");
//        responseCodes.put("E129","Error Merchant Cat Id");
//        responseCodes.put("E130","Error Trusted Flag");
//        responseCodes.put("E131","Error Phone Number");
//        responseCodes.put("E132","Error Txn Limit");
//        responseCodes.put("E133","Error Merchant Cat Name");
//        responseCodes.put("E134","Error Merchant State");
//        responseCodes.put("E135","Error Merchant Enabled");
//        responseCodes.put("E136","Error Merchant Blocked");
//        responseCodes.put("E137","Error Min Amount");
//        responseCodes.put("E138","Error Max Amount");
//        responseCodes.put("E139","Error Src Charge Type");
//        responseCodes.put("E140","Error Dest Charge Type");
//        responseCodes.put("E141","Error Consumer Num");
//        responseCodes.put("E142","Error Util Comp Id");
//        responseCodes.put("E143","Error Consumer Detail");
//        responseCodes.put("E144","Error Bill Status");
//        responseCodes.put("E145","Error Due Date");
//        responseCodes.put("E146","Error AMT Within Due Date");
//        responseCodes.put("E147","Error AMT After Due Date");
//        responseCodes.put("E148","Error Bill Month");
//        responseCodes.put("E149","Error Date Paid");
//        responseCodes.put("E150","Error AMT Paid");
//        responseCodes.put("E151","Error Trn Auth Id");
//        responseCodes.put("E152","Error Reserved");
//        responseCodes.put("E153","Error Ident No");
//        responseCodes.put("E154","Error Ping");
//        responseCodes.put("E155","Error Nayapay Trn Type");
//        responseCodes.put("E156","Error Dest Nayapay Id");
//        responseCodes.put("E157","Error Dest User Name");
//        responseCodes.put("E158","Error Agent Id");
//        responseCodes.put("E159","Error Ref No");
//        responseCodes.put("E160","Error Invoice Id");
//        responseCodes.put("E161","Error Verified Flag");
//        responseCodes.put("E162","Error Start Date");
//        responseCodes.put("E163","Error End Date");
//        responseCodes.put("E164","Error Bank Txn Flag");
//        responseCodes.put("E165","Error Blocked Flag");
//        responseCodes.put("E166","Error Nayapay Txn Id");
//        responseCodes.put("E167","Error User Txns");
//        responseCodes.put("E168","Error Create Date");
//        responseCodes.put("E169","Error Merchant Rates");
//        responseCodes.put("E170","Error Merchant Category");
//        responseCodes.put("E171","Error Merchant Category Rates");
//        responseCodes.put("E172","Error Merchant Transaction List");
//        responseCodes.put("E173","Error Merchantt Ransaction Not Found");
//        responseCodes.put("E174","Error Txn Detail");
//        responseCodes.put("E175","Error Limit Exhausted");
//        responseCodes.put("E176","Error Acq Bin");
//        responseCodes.put("E177","Error Slip Number");
//        responseCodes.put("E200","Error Encrypt Key");
//        //Raza Adding for NayaPay end
//
//        //Raza Adding for Device start
////        responseCodes.put("1000","Device Approved");
////        responseCodes.put("1001","Device Duplicate Customer");
////        responseCodes.put("1002","Device Permission Denied");
////        responseCodes.put("1003","Device User Already Logged In");
////        responseCodes.put("1004","Device Customer Not Found");
////        responseCodes.put("1005","Device Invalid Mobile Session");
////        responseCodes.put("1006","Device Session Expired");
//        //Raza Adding for Device end
//
//        //Raza Adding for Agent Portal start
//        responseCodes.put("1000","Agent Approved");
//        responseCodes.put("1001","Agent Duplicate Agent");
//        responseCodes.put("1002","Agent No Agent Found");
//        responseCodes.put("1003","Agent Not Found");
//        responseCodes.put("1004","Agent Invalid Status");
//        responseCodes.put("1005","Agent Invalid Username Pass");
//        responseCodes.put("1006","Agent Permission Denied");
//        responseCodes.put("1007","Agent Already Logged In");
//        responseCodes.put("1008","Agent Invalid Portal Session");
//        responseCodes.put("1009","Agent Session Expired");
//        responseCodes.put("1010","Agent First Login");
//        responseCodes.put("1011","Agent Change Password");
//        responseCodes.put("1012","Agent Duplicate Username");
//        //Raza Adding for Agent Portal end
//
//        //Raza Adding for Merchant Portal start
////        responseCodes.put("1000","Merchant Approved");
////        responseCodes.put("1001","Merchant Duplicate Merchant");
////        responseCodes.put("1002","Merchant No Merchant Found");
////        responseCodes.put("1003","Merchant Not Found");
////        responseCodes.put("1004","Merchant Invalid Status");
////        responseCodes.put("1005","Merchant Invalid Username Pass");
////        responseCodes.put("1006","Merchant Permission Denied");
////        responseCodes.put("1007","Merchant Already Logged In");
////        responseCodes.put("1008","Merchant Invalid Portal Session");
////        responseCodes.put("1009","Merchant Session Expired");
////        responseCodes.put("1010","Merchant First Login");
////        responseCodes.put("1011","Merchant Change Password");
////        responseCodes.put("1012","Merchant Duplicate Username");
//        //Raza Adding for Merchant Portal end
//
//        //Not supposed to in Raza version, Remove it later
//        responseCodes.put("12","Error Transaction Invalid");
////        responseCodes.put("12","Transaction Invalid");

    }

//    public RequestHandler(Client client, AgentPortalWsEntity agentPortalWsEntity) {
//        this.client = client;
//        this.agentPortalWsEntity = agentPortalWsEntity;
//    }


    //GET REQUESTS

    // Type: Get,   View: Super Agent,   Get Super Agent Details Request
    public AgentPortalWsEntity superAgentDetailsRequest() {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.superAgentDetailsRequest"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
//            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }


    // Type: Get,   View: AccountsView, Get Wallets and linked accounts of the Agent Hiearchy
    public AgentPortalWsEntity walletsAndLinkedAccountListAPICall() {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.walletsAndLinkedAccounts"));

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));


            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("WalletGeneralLedger and Linked Account List");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }


    //API Not developed yet by raza bhai
    // Type: Get,   View: Home,  First API Call of Home Page
    public AgentPortalWsEntity onLoadGraphAPICall(String name) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.dashboardAPI"));        //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);
            this.agentPortalWsEntity.setCombineddashboardgraph(new CombinedDashboardGraph(name));

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, agentPortalWsEntity);


            //If response code is not 0K the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }


    //API Not developed yet by raza bhai
    // Type: Get,   View: Transfers, Get Sub Agents' all fellow Sub Agents
    public AgentPortalWsEntity getSubAgentsListAPICall() {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.getSubAgentsListRequest"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

//            this.agentPortalWsEntity.setUserid(((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getUserID());

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Get Fellow Sub Agents");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }


    //API Not developed yet by raza bhai
    // Type: Get,   View: Transfers, Get Super Agents' all Sub Agents
    public AgentPortalWsEntity getSuperAgentsSubAgentsListAPICall() {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.getSuperAgentsSubAgentsListRequest"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
//            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

//            this.agentPortalWsEntity.setParentid(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentID());
            this.agentPortalWsEntity.setParentid(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getAgentID());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

//            this.agentPortalWsEntity.setUserid(((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getUserID());

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);


            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Get Sub Agents");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }


    //Not develeped yet by Raza Bhai
    // Type: Get,   View: Transfers, Get Super Agent transfers to sub agents, TransactionPortal objects based on search Form
    public AgentPortalWsEntity superAgentToSubAgentTransfersListAPICall(TransactionSearch transactionSearch) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.getsuperagenttoagenttransferlist"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setOrigdataelement(transactionSearch.getTxnRefNumber());
            this.agentPortalWsEntity.setStartdate(transactionSearch.getTranDateTimeFrom());
            this.agentPortalWsEntity.setEnddate(transactionSearch.getTranDateTimeTo());
            this.agentPortalWsEntity.setRespfilter(transactionSearch.getRespCode());
            this.agentPortalWsEntity.setTrancurrency(transactionSearch.getTranCurrency());
            this.agentPortalWsEntity.setAgentfilter(transactionSearch.getToSubAgent());
            this.agentPortalWsEntity.setRatingfilter(transactionSearch.getRating());

            this.agentPortalWsEntity.setPagecount("1");
            this.agentPortalWsEntity.setPagesize("100");

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Super Agent to sub agents Liquidity Transfers Utility Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }


    //Not develeped yet by Raza Bhai
    // Type: Get,   View: Transfers, Get Sub Agent transfers to sub agents, TransactionPortal objects based on search Form
    public AgentPortalWsEntity subAgentToSubAgentTransfersListAPICall(TransactionSearch transactionSearch) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.getagenttoagenttransferlist"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setOrigdataelement(transactionSearch.getTxnRefNumber());
            this.agentPortalWsEntity.setStartdate(transactionSearch.getTranDateTimeFrom());
            this.agentPortalWsEntity.setEnddate(transactionSearch.getTranDateTimeTo());
            this.agentPortalWsEntity.setRespfilter(transactionSearch.getRespCode());
            this.agentPortalWsEntity.setTrancurrency(transactionSearch.getTranCurrency());

            this.agentPortalWsEntity.setAgentfilter(transactionSearch.getToSubAgent());
            this.agentPortalWsEntity.setRatingfilter(transactionSearch.getRating());

            this.agentPortalWsEntity.setInoutfilter(transactionSearch.getCreditDebit());

            this.agentPortalWsEntity.setPagecount("1");
            this.agentPortalWsEntity.setPagesize("100");

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Sub Agent to sub agents Liquidity Transfers Utility Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }


    //Not develeped yet by Raza Bhai
    // Type: Get,   View: Transfers, Get Super Agent perspective (sub agent to sub agents), TransactionPortal objects based on search Form
    public AgentPortalWsEntity superAgentPerspectiveAgentToAgentTransfersListAPICall(TransactionSearch transactionSearch) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.getSuperAgentPerspectiveAgentToAgentTransferList"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setOrigdataelement(transactionSearch.getTxnRefNumber());
            this.agentPortalWsEntity.setStartdate(transactionSearch.getTranDateTimeFrom());
            this.agentPortalWsEntity.setEnddate(transactionSearch.getTranDateTimeTo());
            this.agentPortalWsEntity.setRespfilter(transactionSearch.getRespCode());
            this.agentPortalWsEntity.setTrancurrency(transactionSearch.getTranCurrency());

            //From agent
            this.agentPortalWsEntity.setAgentfilter(transactionSearch.getFromSubAgent());

            //To agent
            this.agentPortalWsEntity.setDestagentfilter(transactionSearch.getToSubAgent());

            this.agentPortalWsEntity.setPagesize("100");
            this.agentPortalWsEntity.setPagecount("1");

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));


            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Super Agent to sub agents Liquidity Transfers Utility Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }


    //API Not finalised by raza bhai
    // Type: Get,   View: OnlineTransactions, Get payments (recursively)
    public AgentPortalWsEntity paymentsMonitoringAPICall(String name) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.paymentsMonitoringAPI"));        //"dashboardGraphTestAPI");

            //NEEDS TO DISCUSS WITH RAZA BHAI
//            this.agentPortalWsEntity.setPaymentMonitoringRequest(new PaymentMonitoringRequest(name));

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);
            this.agentPortalWsEntity.setTypefilter(name);
            this.agentPortalWsEntity.setPagecount("1");
            this.agentPortalWsEntity.setPagesize("10");

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Online Payments Recursive Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }

    //API Not finalised by raza bhai
    // Type: Get,   View: Reporting, Get TransactionPortal objects based on search Form
    public AgentPortalWsEntity transactionSearchAPICall(TransactionSearch transactionSearch) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.transactionSearchAPI"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

//            this.agentPortalWsEntity.setTransactionSearch(transactionSearch);
//            this.agentPortalWsEntity.setTranrefnumber(transactionSearch.getTxnRefNumber());
            this.agentPortalWsEntity.setOrigdataelement(transactionSearch.getTxnRefNumber());
            this.agentPortalWsEntity.setStartdate(transactionSearch.getTranDateTimeFrom());
            this.agentPortalWsEntity.setEnddate(transactionSearch.getTranDateTimeTo());
            this.agentPortalWsEntity.setRespfilter(transactionSearch.getRespCode());
            this.agentPortalWsEntity.setPaymentmethod(transactionSearch.getPaymentMethod());
            this.agentPortalWsEntity.setTrancurrency(transactionSearch.getTranCurrency());

            this.agentPortalWsEntity.setAgentfilter(transactionSearch.getToSubAgent());
            this.agentPortalWsEntity.setRatingfilter(transactionSearch.getRating());

            this.agentPortalWsEntity.setPagecount("1");
            this.agentPortalWsEntity.setPagesize("100");

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Online Reporting Utility Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }


    //API Not finalised by raza bhai
    // Type: Get,   View: Bulk Payment, Get Files uploaded data based on search form
    public AgentPortalWsEntity bulkPaymentSummarySearchAPICall(TransactionSearch transactionSearch) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.getbulkpaymentsummarylist"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setStartdate(transactionSearch.getTranDateTimeFrom());
            this.agentPortalWsEntity.setEnddate(transactionSearch.getTranDateTimeTo());
            this.agentPortalWsEntity.setFilename(transactionSearch.getFileName());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));


            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Bulk Payment Summary Utility Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }

    //API Not finalised by raza bhai
    // Type: Get,   View: Bulk Payment, Get Transaction uploaded data of BulkPaymentSummary
    public AgentPortalWsEntity getBulkPaymentTransactionListAPICall(BulkPaymentSummary bulkPaymentSummary) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.getbulkpaymenttransactionlist"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setBulkpaymentsummary(bulkPaymentSummary);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));


            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Bulk Payment Summary Utility Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
            e.printStackTrace();
        } finally {
            client.destroy();

            //Setting Custom response code value to return, For smooth behaviour
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            notification.setOpened(false);
        }
        return this.agentPortalWsEntity;
    }

    // Type: Post,  View: CustomerSendSecurityQuestionForm, Issue Security Questions/Answers of a Customer through Message
    public AgentPortalWsEntity issueSecurityQuestionAnswerAPICall(CustomerSendSecurityQuestionsHistory customerSendSecurityQuestionsHistory) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            Logger.info("Request Handler: issueSecurityQuestionAnswerAPICall issued");

//            WebResource webResource = client.resource(this.portalProperties.getPropertyValue("middleware.URL.SecurityQuestions") + this.portalProperties.getPropertyValue("middleware.sendSecurityQuestions"));
            WebResource webResource = client.resource(rawopenapi + this.portalProperties.getPropertyValue("middleware.sendSecurityQuestions"));
//            this.agentPortalWsEntity.setOriginalapi("MerchantQRSendMoney");
//            this.agentPortalWsEntity.setOrigdataelement(transactionLog.getRrn() + transactionLog.getTranDateTime());
//            this.agentPortalWsEntity.setServicename("ChargeBackReversal");
//            this.agentPortalWsEntity.setCustomerid(customerSendSecurityQuestionsHistory.getCmsCustomer().getId().toString());

            this.agentPortalWsEntity.setFwdchannelid("9001");
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY_SEND_SECURITY_QUESTIONS);
            this.agentPortalWsEntity.setMobilenumber(customerSendSecurityQuestionsHistory.getMWCustomer().getMobileNumber());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
//            System.out.println("Agent Status Update Call");
            Logger.info("Request Handler: issueSecurityQuestionAnswerAPICall successful");


            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            } else {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }

            Logger.error("Error in issueSecurityQuestionAnswerAPICall : \n" + ExceptionUtils.getStackTrace(e));

        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    // Samreen Koondhar: Updated RequestDuplicate API mapping 01-01-2026
    public AgentPortalWsEntity requestDuplicateAPICall(TransactionLog transactionLog) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(apiServiceGateway + this.portalProperties.getPropertyValue("middleware.requestDuplicate"));

            // Samreen Koondhar: Setting payload as per user requirement 01-01-2026
            this.agentPortalWsEntity.setEpstrantype("RequestDuplicate");
            this.agentPortalWsEntity.setChannelid("9954");

            this.agentPortalWsEntity.setTranrefnumber("RD"+transactionLog.getTxnRefNumber());
            this.agentPortalWsEntity.setTransdatetime(transactionLog.getTranDateTime());
            this.agentPortalWsEntity.setOrigdataelement(transactionLog.getTxnRefNumber());
            this.agentPortalWsEntity.setOriginalapi(transactionLog.getServiceName());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals("200")))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            return agentPortalWsEntity;
        } catch (Exception e) {
            // Samreen Koondhar: Exception handling for duplicate call 01-01-2026
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            Logger.error("Error in requestDuplicateAPICall : \n" + ExceptionUtils.getStackTrace(e));
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }

    public AgentPortalWsEntity requestForCancellationAPICall(TransactionLog transactionLog) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(apiServiceGateway + this.portalProperties.getPropertyValue("middleware.requestForCancellation"));

            this.agentPortalWsEntity.setEpstrantype("RequestForCancellation");
            this.agentPortalWsEntity.setChannelid("9954");

            this.agentPortalWsEntity.setTranrefnumber("RC"+transactionLog.getTxnRefNumber());
            this.agentPortalWsEntity.setTransdatetime(transactionLog.getTranDateTime());
            this.agentPortalWsEntity.setOrigdataelement(transactionLog.getTxnRefNumber());
            this.agentPortalWsEntity.setOriginalapi(transactionLog.getServiceName());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            Logger.info("Request For Cancellation API Call Payload: "+new ObjectMapper().writeValueAsString(this.agentPortalWsEntity));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            if (this.agentPortalWsEntity.getRespcode() == null ||
                (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                    && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey()))
                    && !(this.agentPortalWsEntity.getRespcode().equals("200")))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            return agentPortalWsEntity;
        } catch (Exception e) {
            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            Logger.error("Error in requestForCancellation : \n" + ExceptionUtils.getStackTrace(e));
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }



//    // Type: Get,   View: MerchantDetails, Get Merchant and merchant terminals objects based on search Form
//    public AgentPortalWsEntity merchantDetailsRequest(){
//        notification.setDuration(10000);
//        this.agentPortalWsEntity = new AgentPortalWsEntity();
//        client = Client.create();
//        client.setConnectTimeout(connectionTimeout);
//        client.setReadTimeout(connectionReadTimeout);
//
//        try {
//            WebResource webResource = client.resource(rawmiddleware+ this.portalProperties.getPropertyValue("middleware.merchantDetailsRequest"));	//"dashboardGraphTestAPI");
//
////            this.agentPortalWsEntity.setUserProfile(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")));
////            this.agentPortalWsEntity.getUserProfile().setProfilePicture(null);
////			agentPortalWsEntity.setMerchantDetailsRequest(merchantDetails);
//
//            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
//                    .accept(MediaType.APPLICATION_JSON)
//                    .post(AgentPortalWsEntity.class, agentPortalWsEntity);
//
//            //If response code is not 0 the handle the response code
//            if( this.agentPortalWsEntity.getRespcode()== null || !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) ){
//                handleResponseCodes(this.agentPortalWsEntity);
//            }
//
//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
//            return agentPortalWsEntity;
////            return agentPortalWsEntity;
//        }
//        catch(Exception e){
//            if(e instanceof ClientHandlerException){
//                notification.setText("Unfortunately an error have occured. Kindly try again later.");
//                notification.setOpened(true);
//            }
//            e.printStackTrace();
//        }
//        finally {
//            client.destroy();
//
//            //Setting Custom response code value to return, For smooth behaviour
//            this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
////            notification.setOpened(false);
//        }
//        return this.agentPortalWsEntity;
//    }
//


    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    //POST REQUESTS


//    // Type: Post,  View: None,  Push and Pull Money from wallet to linked account and vice versa
//    public AgentPortalWsEntity walletsAndLinkedAccountPushMoneyAPICall(PushPullTransferMoney pushPullTransferMoney){
//        notification.setDuration(10000);
//        this.agentPortalWsEntity = new AgentPortalWsEntity();
//        client = Client.create();
//        client.setConnectTimeout(connectionTimeout);
//        client.setReadTimeout(connectionReadTimeout);
//        try {
//            WebResource webResource = client.resource(rawmiddleware+ this.portalProperties.getPropertyValue("middleware.PushPullAPI"));	//"dashboardGraphTestAPI");
//
//            this.agentPortalWsEntity.setUserProfile(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")));
//            this.agentPortalWsEntity.getUserProfile().setProfilePicture(null);
////            this.agentPortalWsEntity.setPushPullTransferMoney(pushPullTransferMoney);
//
//            this.agentPortalWsEntity.setAmounttransaction(pushPullTransferMoney.getAmount());
//            this.agentPortalWsEntity.setPindata(pushPullTransferMoney.getNewPin());
//            this.agentPortalWsEntity.setSrcWalletType(pushPullTransferMoney.getWalletType());
//            this.agentPortalWsEntity.setUsername(	((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getUserID()	);
//
//            //If WalletGeneralLedger CFD Then Setting Account number of CFD
//            if( pushPullTransferMoney.getWalletType().equals(EnumCaptions.WalletTypesEnum.CDF.getKey())
//                    || pushPullTransferMoney.getWalletType().equals(EnumCaptions.WalletTypesEnum.COMMISSION_CDF.getKey())
//            ){
//                this.agentPortalWsEntity.setCdfaccountnumber(pushPullTransferMoney.getLinkedAccount().getAccountNumberFilter());
//            }
//
//            //If WalletGeneralLedger USD Then Setting Account number of USD
//            if(pushPullTransferMoney.getWalletType().equals(EnumCaptions.WalletTypesEnum.USD.getKey())
//                    || pushPullTransferMoney.getWalletType().equals(EnumCaptions.WalletTypesEnum.COMMISSION_USD.getKey())
//            ){
//                this.agentPortalWsEntity.setUsdaccountnumber(pushPullTransferMoney.getLinkedAccount().getAccountNumberFilter());
//            }
//
//            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
//                    .accept(MediaType.APPLICATION_JSON)
//                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);
//
//            //If response code is not 0 the handle the response code
//            if( this.agentPortalWsEntity.getRespcode()== null || !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())) ){
//                handleResponseCodes(this.agentPortalWsEntity);
//            }
//
////            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
//            System.out.println("Push and Pull Money Call");
//
//            return agentPortalWsEntity;
////            return agentPortalWsEntity;
//        }
//        catch(Exception e){
//            if(e instanceof ClientHandlerException){
//                notification.setText("Unfortunately an error have occured. Kindly try again later.");
//                notification.setOpened(true);
//
//                //Setting Custom response code value to return, For smooth behaviour
////              notification.setOpened(false);
//                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
//            }
//            e.printStackTrace();
//        }
//        finally {
//            client.destroy();
//        }
//        return this.agentPortalWsEntity;
//    }


    // Type: Post,  View: None,  Transfer Money From Super Agent WalletGeneralLedger to Sub Agent WalletGeneralLedger
    public AgentPortalWsEntity transferMoneyAPICall(PushPullTransferMoney pushPullTransferMoney) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {

            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.superAgentToAgentTransferRequest"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setAmounttransaction(pushPullTransferMoney.getAmount());

            //            this.agentPortalWsEntity.setPindata(pushPullTransferMoney.getPin());
            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), pushPullTransferMoney.getPin()).toUpperCase());

            this.agentPortalWsEntity.setWallettype(pushPullTransferMoney.getWalletType());
            this.agentPortalWsEntity.setDestagentid(pushPullTransferMoney.getAgentInformation().getAgentID());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Super Agent to Agent WalletGeneralLedger Transfer");

            return this.agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();


        }
        return this.agentPortalWsEntity;
    }

    // Type: Post,  View: Wallets and linked Account,  Get balance of linked account linked account
    public AgentPortalWsEntity getBalanceAPICall(LinkedAccount linkedAccount) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.getbankaccountdetail"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
//            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);
            this.agentPortalWsEntity.setAccountnumber(linkedAccount.getAccountNumber());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Get Bank Account Detail");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    // Type: Post,  View: Wallets and linked Account,  Push Money from wallet to linked account
    public AgentPortalWsEntity walletsAndLinkedAccountPushMoneyAPICall(PushPullTransferMoney pushPullTransferMoney) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.pushfunds"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setAmounttransaction(pushPullTransferMoney.getAmount());

//            this.agentPortalWsEntity.setPindata(pushPullTransferMoney.getPin());
            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), pushPullTransferMoney.getPin()).toUpperCase());

            this.agentPortalWsEntity.setWallettype(pushPullTransferMoney.getWalletType());
            this.agentPortalWsEntity.setAcctid(pushPullTransferMoney.getLinkedAccount().getAccountID());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));
//            this.agentPortalWsEntity.setAcctid(pushPullTransferMoney.getLinkedAccount().getAccountNumberFilter());

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Push Money Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    // Type: Post,  View: None, Pull Money from wallet to linked account
    public AgentPortalWsEntity walletsAndLinkedAccountPullMoneyAPICall(PushPullTransferMoney pushPullTransferMoney) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.pullfunds"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setAmounttransaction(pushPullTransferMoney.getAmount());

//            this.agentPortalWsEntity.setPindata(pushPullTransferMoney.getPin());
            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), pushPullTransferMoney.getPin()).toUpperCase());


            this.agentPortalWsEntity.setWallettype(pushPullTransferMoney.getWalletType());
            this.agentPortalWsEntity.setAcctid(pushPullTransferMoney.getLinkedAccount().getAccountID());
//            this.agentPortalWsEntity.setAcctid(pushPullTransferMoney.getLinkedAccount().getAccountNumberFilter());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));


            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Pull Money Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    // Type: Post,  View: None,  Transfer from Commission WalletGeneralLedger to WalletGeneralLedger
    public AgentPortalWsEntity transferMoneySelfCommissionWalletToWalletAPICall(PushPullTransferMoney pushPullTransferMoney) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.commissiontowallet"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);


            this.agentPortalWsEntity.setAmounttransaction(pushPullTransferMoney.getAmount());

//            this.agentPortalWsEntity.setPindata(pushPullTransferMoney.getPin());
            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), pushPullTransferMoney.getPin()).toUpperCase());

            this.agentPortalWsEntity.setWallettype(pushPullTransferMoney.getWalletType());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

//            this.agentPortalWsEntity.setSrcWalletType(pushPullTransferMoney.getFromWalletType());
//            this.agentPortalWsEntity.setDestWalletType(pushPullTransferMoney.getToWalletType());
//            this.agentPortalWsEntity.setUsername(	((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getUserID()	);

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Transfer (Self) Commission WalletGeneralLedger To WalletGeneralLedger");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    // Type: Post,  View: None,  Transfer from Commission WalletGeneralLedger to Linked Account
    public AgentPortalWsEntity transferMoneySelfCommissionWalletToBankAPICall(PushPullTransferMoney pushPullTransferMoney) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.commissiontobank"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setAmounttransaction(pushPullTransferMoney.getAmount());

//            this.agentPortalWsEntity.setPindata(pushPullTransferMoney.getPin());
            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), pushPullTransferMoney.getPin()).toUpperCase());

            this.agentPortalWsEntity.setWallettype(pushPullTransferMoney.getWalletType());
            this.agentPortalWsEntity.setAcctid(pushPullTransferMoney.getLinkedAccount().getAccountID());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));
//            this.agentPortalWsEntity.setAcctid(pushPullTransferMoney.getLinkedAccount().getAccountNumberFilter());


            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Transfer (Self) Commission WalletGeneralLedger To Linked Account");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    // Type: Post,  View: None,  Push and Pull Money from wallet to linked account and vice versa
    public AgentPortalWsEntity transferMoneySubAgentWalletToAnotherSubAgentWalletAPICall(PushPullTransferMoney pushPullTransferMoney) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);
        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.agenttoagent"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setAmounttransaction(pushPullTransferMoney.getAmount());

//            this.agentPortalWsEntity.setPindata(pushPullTransferMoney.getPin());
            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), pushPullTransferMoney.getPin()).toUpperCase());

            this.agentPortalWsEntity.setWallettype(pushPullTransferMoney.getWalletType());
            //NO MOBILE NUMBER IS TO BE USED BRAHH

            //Just setting values based on my understanding. editing later
            this.agentPortalWsEntity.setAgentid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getAgentID());
//            this.agentPortalWsEntity.setAgentid(pushPullTransferMoney.getAgentInformation().getAgentID());
            this.agentPortalWsEntity.setDestagentid(pushPullTransferMoney.getAgentListObj().getAgentid());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Transfer To Fellow Sub Agent");
            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    //Inaccurate , Review
    // Type: Post,  View: Transaction,  Refund Reporting
    public AgentPortalWsEntity paymentRefundAPICall(TransactionRefund transactionRefund) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.paymentRefundAPI"));    //"dashboardGraphTestAPI");

//            this.agentPortalWsEntity.setUserProfile(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")));
//            this.agentPortalWsEntity.getUserProfile().setProfilePicture(null);
//            this.agentPortalWsEntity.setTransactionRefund(transactionRefund);

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setMemo(transactionRefund.getMemo());

//            this.agentPortalWsEntity.setPindata(transactionRefund.getPin());
            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), transactionRefund.getPin()).toUpperCase());

            this.agentPortalWsEntity.setOrigdataelement(transactionRefund.getTransactionPortal().getTxnRefNumber() + transactionRefund.getTransactionPortal().getTranDateTime() );


            ////////            this.agentPortalWsEntity.setTranrefnumber(transactionRefund.getTransactionPortal().getTxnRefNumber());


//            IN ACCURACIES DETECTED. Kindly deal with it(this is a robotic response)

//            this.agentPortalWsEntity.setUploaddatetime(transactionRefund.getUploadDateTime());
//            this.agentPortalWsEntity.setDocumentname(transactionRefund.getDocumentName());
//            this.agentPortalWsEntity.setDocumentpic(transactionRefund.getDocumentBase64());
//
//            this.agentPortalWsEntity.setTypefilter(WHAT TYPE FILTER);
//            this.agentPortalWsEntity.getOrigdataelement(WHAT ORIG DATA ELEMENT);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Refund Funds Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();


        }
        return this.agentPortalWsEntity;
    }


    // Type: Post,  View: ForgotPasswordComponent, Password Reset API Call
    public AgentPortalWsEntity passwordResetAPICall(String username) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.passwordResetAPI"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(username);
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Forgot Password Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();


        }
        return this.agentPortalWsEntity;
    }


    // Type: Post,  View: ChangePassword After ForgotPassword issued UpdatePasswordComponent,
    public AgentPortalWsEntity updatePasswordAPICall(ForgotPasswordModel forgotPasswordModel) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.updatePasswordAPI"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(forgotPasswordModel.getUsername());
            this.agentPortalWsEntity.setNewpassword(forgotPasswordModel.getNewPassword());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            } else {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
                e.printStackTrace();
            }
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    // Type: Post,  View: First Login page UpdatePasswordComponent,
    public AgentPortalWsEntity firstLoginAPICall(ForgotPasswordModel forgotPasswordModel) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.updateCredentialsAPI"));    //"dashboardGraphTestAPI");


            this.agentPortalWsEntity.setUsername(forgotPasswordModel.getUsername());
            this.agentPortalWsEntity.setNewusername(forgotPasswordModel.getNewUsername());
            this.agentPortalWsEntity.setNewpassword(forgotPasswordModel.getNewPassword());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

//            this.agentPortalWsEntity.setNewpindata(forgotPasswordModel.getNewPin());
//            this.agentPortalWsEntity.setNewpindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumberFilter(), forgotPasswordModel.getNewPin()).toUpperCase());

//            this.agentPortalWsEntity.setPindata(forgotPasswordModel.getPin());
//            this.agentPortalWsEntity.setPindata("1234567891011121");
//            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumberFilter(), forgotPasswordModel.getPin()).toUpperCase());
            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), forgotPasswordModel.getNewPin()).toUpperCase());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            } else {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
                e.printStackTrace();
            }
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }

    // Type: Post,  View: First Login page UpdatePasswordComponent,
    public AgentPortalWsEntity updatePINAPICall(ForgotPasswordModel forgotPasswordModel) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.updatepin"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);


//            this.agentPortalWsEntity.setNewpindata(forgotPasswordModel.getNewPin());
            this.agentPortalWsEntity.setNewpindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), forgotPasswordModel.getNewPin()).toUpperCase());

//            this.agentPortalWsEntity.setPindata(forgotPasswordModel.getPin());
            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), forgotPasswordModel.getPin()).toUpperCase());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            } else {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
                e.printStackTrace();
            }
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }



    // Type: Post,  View: Regular Login page ForgotPasswordComponent,
    public AgentPortalWsEntity loginApiCall(AgentPortalWsEntity agentPortalWsEntity) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.loginAPI"));

//            See CustomAuthenticationProvider.java for authentication procedure
//            See CustomAuthenticationProvider.java for authentication procedure
//            See CustomAuthenticationProvider.java for authentication procedure

            agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Login Call");

            return this.agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
                e.printStackTrace();
            } else {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
                e.printStackTrace();
            }
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }

    // Type: Post,  View: None,  Logout API
    public AgentPortalWsEntity logoutAPICall() {
//        Logic: Whenever the Logout response is issued or this method is called,
//                this method will 1. create an asynchronous resource call to logout api
//                and 2. close vaadin spring session immediately, without waiting for the api response.
//                if the response is not recieved within time out time, it wouldnt matter,
//                because the portal session is already logged out , the user will have to wait
//                till middleware login becomes available.



        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {

//            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.superAgentToAgentTransferRequest"));    //"dashboardGraphTestAPI");
            AsyncWebResource webResource = client.asyncResource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.logoutAPI"));
            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

//            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
//            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
//            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
//                    .accept(MediaType.APPLICATION_JSON)
//                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            webResource.type(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

//            //If response code is not 0 the handle the response code
//            if (this.agentPortalWsEntity.getRespcode() == null ||
//                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
//                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
//            ) {
//                handleResponseCodes(this.agentPortalWsEntity);
//            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Logout Agent");

            return this.agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();


        }
        return this.agentPortalWsEntity;
    }



    // Type: Post,  View: Sub Agent Details, Enable or disable Agent
    public AgentPortalWsEntity changeAgentStatusAPICall(AgentStatusChangeModel agentStatusChangeModel) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.changeAgentStatusAPI"));    //"dashboardGraphTestAPI");

            //Raza bhai requested not to use this fields
//            this.agentPortalWsEntity.setParentid(((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
//            this.agentPortalWsEntity.setLastupdateuser(WHAT LAST UPDATE USER BRAHHHH);


            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);
            this.agentPortalWsEntity.setAgentfilter(agentStatusChangeModel.getAgentInformation().getAgentID());
            this.agentPortalWsEntity.setReason(agentStatusChangeModel.getAgentInformation().getUpdateReason());

            if (agentStatusChangeModel.getAgentStatusEnum().equals(EnumCaptions.AgentStatusEnum.ENABLE)) {
                this.agentPortalWsEntity.setEnableflag("true");
            }
            if (agentStatusChangeModel.getAgentStatusEnum().equals(EnumCaptions.AgentStatusEnum.DISABLE)) {
                this.agentPortalWsEntity.setEnableflag("false");
            }

            // ADDED THIS LINE ON 9TH DEC 2019, on Raza bhai's call
            this.agentPortalWsEntity.setParentid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getAgentID());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

//            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            System.out.println("Agent Status Update Call");

            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            } else {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
                e.printStackTrace();
            }
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    // Type: Post,  View: Sub Agent Details, Close Agent
    public AgentPortalWsEntity closeAgentAPICall(AgentStatusChangeModel agentStatusChangeModel) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.closeagent"));    //"dashboardGraphTestAPI");

            //Raza bhai requested not to use this fields
//            this.agentPortalWsEntity.setParentid(((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
//            this.agentPortalWsEntity.setLastupdateuser(WHAT LAST UPDATE USER BRAHHHH);

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);
            this.agentPortalWsEntity.setAgentfilter(agentStatusChangeModel.getAgentInformation().getAgentID());
            this.agentPortalWsEntity.setReason(agentStatusChangeModel.getAgentInformation().getUpdateReason());

            // ADDED THIS LINE ON 9TH DEC 2019, on Raza bhai's call
            this.agentPortalWsEntity.setParentid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getAgentID());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not APPROVED the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            } else {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
                e.printStackTrace();
            }
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }

    public AgentPortalWsEntity resendSMSAndNotification(String typeFilter,String reason, String searchText) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawopenapi + this.portalProperties.getPropertyValue("middleware.resendsmsandnotification"));    //"resendsmsandnotificationapi");
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY_RESEND);
            this.agentPortalWsEntity.setFwdchannelid("9001");
            this.agentPortalWsEntity.setTypefilter(typeFilter);
            this.agentPortalWsEntity.setSearchtext(searchText);
            this.agentPortalWsEntity.setReason(reason);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not APPROVED the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey()))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            } else {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
                e.printStackTrace();
            }
            Logger.error("Error : \n"+ ExceptionUtils.getStackTrace(e));

        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }



    // Type: Post,  View: My Profile, Update Merchant Profile Picture
    public AgentPortalWsEntity updateAgentProfilePictureAPICall(String pictureBase64) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.updateagentprofileAPI"));    //"dashboardGraphTestAPI");


            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
//            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());
            this.agentPortalWsEntity.setToken(((userProfile)SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

            this.agentPortalWsEntity.setCustomerpicture(pictureBase64);

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not APPROVED the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            return agentPortalWsEntity;
//            return merchantPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            } else {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
                e.printStackTrace();
            }
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    // Type: Post,  View: Bulk Payment,  Bulk Payment API Call
    public AgentPortalWsEntity bulkPaymentAPICall(List<BulkPaymentTransaction> bulkPaymentTransactionList, String pin, String filename) {
        notification.setDuration(10000);
        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {

            WebResource webResource = client.resource(rawmiddleware + this.portalProperties.getPropertyValue("middleware.bulkpayment"));    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setUsername(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUsername());
            this.agentPortalWsEntity.setUserid(((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getUserID());

            this.agentPortalWsEntity.setToken(((userProfile) SpringVaadinSession.getCurrent().getAttribute("userProfile")).getToken());
            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY);

//            this.agentPortalWsEntity.setBulkpaymentsmodellist(bulkPaymentTransactionList);
            this.agentPortalWsEntity.setFilename(filename);
            this.agentPortalWsEntity.setBulkpaymenttransactionlist(bulkPaymentTransactionList);

//            this.agentPortalWsEntity.setPindata(pin);
            this.agentPortalWsEntity.setPindata(encryptPinBlock( ((userProfile) VaadinSession.getCurrent().getAttribute("userProfile")).getMobileNumber(), pin).toUpperCase());

            ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
            String json = ow.writeValueAsString(this.agentPortalWsEntity);
            Logger.info("json object: "+json);
            Logger.info("URI: "+String.valueOf(webResource.getURI()));

            this.agentPortalWsEntity = webResource.type(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .post(AgentPortalWsEntity.class, this.agentPortalWsEntity);

            //If response code is not 0 the handle the response code
            if (this.agentPortalWsEntity.getRespcode() == null ||
                    (!(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_APPROVED.getKey()))
                            && !(this.agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.APPROVED.getKey())))
            ) {
                handleResponseCodes(this.agentPortalWsEntity);
            }

            System.out.println("Response Received [" + this.agentPortalWsEntity.toString() + "]");
            return agentPortalWsEntity;
//            return agentPortalWsEntity;
        } catch (Exception e) {
            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);

                //Setting Custom response code value to return, For smooth behaviour
//              notification.setOpened(false);
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            }
            e.printStackTrace();
        } finally {
            client.destroy();


        }
        return this.agentPortalWsEntity;
    }


    ////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////
    private void handleResponseCodes(AgentPortalWsEntity agentPortalWsEntity) {
//        String message;
        //Starting Block
        notification.setDuration(10000);
        notification.setPosition(Notification.Position.BOTTOM_END);
//        notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);


        //Response Code Management Block

        //When no response received
        if (agentPortalWsEntity.getRespcode() == null || agentPortalWsEntity.getRespcode().equals("")) {
            notification.setText(this.translationProvider.getTranslation("ResponseCode.UnfortunatelyErrorOccured", ENGLISH));
            notification.setOpened(true);
        }

        //When session logout response recieved
        if (agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_SESSION_EXPIRED.getKey())) {
            notification.setText(this.translationProvider.getTranslation("ResponseCode.RequestTimeOut", ENGLISH));
//            logoutAPICall();
            SecurityUtils.logOut();
            notification.setOpened(true);
        }
//        } else {
////            notification.setText(UI.getCurrent().getTranslation(EnumCaptions.TransactionResponseCodeEnum.valueOfKey(agentPortalWsEntity.getRespcode()).getName()));
////            notification.setText(this.translationProvider.getTranslation(EnumCaptions.TransactionResponseCodeEnum.valueOfKey(agentPortalWsEntity.getRespcode()).getName(), ENGLISH));
//            notification.setOpened(true);
//        }

        //Ending Block
//        notification.setOpened(true);
    }



    /**
     * Encrypts the security pin for a card and gives the Hex representation of the encrypted pin block.
     * @param mobileNumber Card number for which the Pin is encrypted
     * @param pin Pin to be encrypted
//     * @param key Clear Key to be used for encryption
//     * @param keySize Key strnght
     * @return The Hex representation of the encrypted pin block bytes
     * @throws NoSuchAlgorithmException
     * @throws NoSuchPaddingException
     * @throws InvalidKeyException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     */
    public  String encryptPinBlock(String mobileNumber, String pin
//                                         ,String key, int keySize
    ) throws NoSuchAlgorithmException,
            NoSuchPaddingException, InvalidKeyException,
            IllegalBlockSizeException, BadPaddingException {
        byte[] keyBytes = getEncryptionKey(this.key, this.keySize);
        byte[] pinBlock = getPinBlock(mobileNumber, pin);
//        System.out.println("Clear PinBlock [" + getHexString(pinBlock) + "]");
        SecretKey secretKey = new SecretKeySpec(keyBytes, "DESede");

        //SecretKey secretKey = new SecretKeySpec(keyBytes, "BC");
        //Cipher cipher = Cipher.getInstance("DESede/CBC/NoPadding");
        Cipher cipher = Cipher.getInstance("DESede/ECB/NoPadding");

        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedPinBlock = cipher.doFinal(pinBlock);

        return getHexString(encryptedPinBlock);

    }

    /**
     * Takes the Card number and Pin as input and generates the Pin Block Out of it.
     * First get the card padded (16 Char) which when converted to Hex gives an array of 8
     * Get the Pin Padded (16 Char) which when converted to Hex gives an array of 8
     * XOR the resulting arrays to get the pin block
     * @param mobileNumber
     * @param pin
     * @return
     * @throws IllegalBlockSizeException
     */
    private static byte[] getPinBlock(String mobileNumber, String pin)
            throws IllegalBlockSizeException {
        int[] paddedPin = padPin(pin);
        int[] paddedCard = padCard(mobileNumber);

        byte[] pinBlock = new byte[8];
        for (int cnt = 0; cnt < 8; cnt++) {
            pinBlock[cnt] = (byte) (paddedPin[cnt] ^ paddedCard[cnt]);
        }
        return pinBlock;
    }

    private static final String PIN_PAD = "FFFFFFFFFFFFFF";

    /**
     * Generates a 16 digit block, with following Components
     * Two digit pin length (left padded with zero if length less than 10)
     * Pin Number
     * Right padded with F to make it 16 char long.
     * FOr example for a 5 digit Pin 12345 the outout would be
     * 0512 345F FFFF FFFF
     * @param pin
     * @return
     * @throws IllegalBlockSizeException
     */
    private static int[] padPin(String pin) throws IllegalBlockSizeException {
        String pinBlockString = "0" + pin.length() + pin + PIN_PAD;
        pinBlockString = pinBlockString.substring(0, 16);
        return getHexIntArray(pinBlockString);

    }

    private static final String ZERO_PAD = "0000000000000000";

    /**
     * Using the Card Number it generates a 16-digit block with 4 zeroes and and
     * the 12 right most digits of the card number, excluding the check digit
     * (which is the last digit of the card number.
     * For Example for a Card 5259 5134 8115 5074
     * 4 Will be the check digit
     * Right most 12 digits would be 951348115507
     * Hence the output would be 0000 9513 4811 5507
     * @param cardNumber
     * @return
     * @throws IllegalBlockSizeException
     */
    private static int[] padCard(String cardNumber)
            throws IllegalBlockSizeException {
        cardNumber = ZERO_PAD + cardNumber;
        int cardNumberLength = cardNumber.length();
        int beginIndex = cardNumberLength - 13;
        String acctNumber = "0000"
                + cardNumber.substring(beginIndex, cardNumberLength - 1);
        return getHexIntArray(acctNumber);
    }

    /**
     * Takes Hex representation of the key, validates the length and returns the
     * equivallent bytes
     *
     * @param keyString
     *            Hex representation of the key. THe allowed length of the
     *            string are 16 (56 bit), 32 (112 bit), 32 or 48 (for 168 bit).
     *            If the key Strength is 168 bit and the key length is 32 the
     *            first 16 chars are repeated.
     * @param keySize
     *            Valid values are 56, 112, 168
     * @return
     * @throws IllegalBlockSizeException
     * @throws InvalidKeyException
     *
     */
    private static byte[] getEncryptionKey(String keyString, int keySize)
            throws IllegalBlockSizeException, InvalidKeyException {
        int keyLength = keyString.length();
        switch (keySize) {
            case 56:
                if (keyLength != 16)
                    throw new InvalidKeyException(
                            "Hex Key length should be 16 for a 56 Bit Encryption, found ["
                                    + keyLength + "]");
                break;
            case 112:
                if (keyLength != 32)
                    throw new InvalidKeyException(
                            "Hex Key length should be 32 for a 112 Bit Encryption, found["
                                    + keyLength + "]");
                break;
            case 168:
                if (keyLength != 32 && keyLength != 48)
                    throw new InvalidKeyException(
                            "Hex Key length should be 32 or 48 for a 168 Bit Encryption, found["
                                    + keyLength + "]");
                if (keyLength == 32) {
                    keyString = keyString + keyString.substring(0, 16);
                }
                break;
            default:
                throw new InvalidKeyException(
                        "Invalid Key Size, expected one of [56, 112, 168], found["
                                + keySize + "]");
        }

        byte[] keyBytes = getHexByteArray(keyString);
        return keyBytes;

    }

    /**
     * Converts a Hex string representation to an byte array
     *
     * @param input
     *            Every two character of the string is assumed to be
     * @return byte array containing the Hex String input
     * @throws IllegalBlockSizeException
     */
    private static byte[] getHexByteArray(String input)
            throws IllegalBlockSizeException {

        int[] resultHex = getHexIntArray(input);
        byte[] returnBytes = new byte[resultHex.length];
        for (int cnt = 0; cnt < resultHex.length; cnt++) {
            returnBytes[cnt] = (byte) resultHex[cnt];
        }
        return returnBytes;
    }

    /**
     * Converts a Hex string representation to an int array
     *
     * @param input
     *            Every two character of the string is assumed to be
     * @return int array containing the Hex String input
     * @throws IllegalBlockSizeException
     */
    private static int[] getHexIntArray(String input)
            throws IllegalBlockSizeException {
        if (input.length() % 2 != 0) {
            throw new IllegalBlockSizeException(
                    "Invalid Hex String, Hex representation length is not a multiple of 2");
        }
        int[] resultHex = new int[input.length() / 2];
        for (int iCnt1 = 0; iCnt1 < input.length(); iCnt1++) {
            String byteString = input.substring(iCnt1, ++iCnt1 + 1);
            int hexOut = Integer.parseInt(byteString, 16);
            resultHex[iCnt1 / 2] = (hexOut & 0x000000ff);
        }
        return resultHex;
    }

    private static String getHexString(byte[] input) {
        StringBuilder strBuilder = new StringBuilder();
        for (byte hexByte : input) {
            int res = 0xFF & hexByte;
            String hexString = Integer.toHexString(res);
            if (hexString.length() == 1) {
                strBuilder.append(0);
            }
            strBuilder.append(hexString);

        }

        return strBuilder.toString();
    }

//
//    private String responseCodesMessages(String respCode){
//
//        ////////////////////////////////////////////////////////////////////////////////////////////////////////////
//        //        Agent Response Codes Start
//        ////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//        //When session logout response recieved
//        if(agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_SESSION_EXPIRED.getKey())){
//            return "An illegal request has occured which has caused the session to timeout.";
//        }
//
//        //When session logout response recieved
//        if(agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_SESSION_EXPIRED.getKey())){
//            return "An illegal request has occured which has caused the session to timeout.";
//        }
//
//        //When session logout response recieved
//        if(agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_SESSION_EXPIRED.getKey())){
//            return "An illegal request has occured which has caused the session to timeout.";
//        }
//
//        //When session logout response recieved
//        if(agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.AGENT_SESSION_EXPIRED.getKey())){
//            return "An illegal request has occured which has caused the session to timeout.";
//        }
//
//        ////////////////////////////////////////////////////////////////////////////////////////////////////////////
//        //        Agent Response Codes End
//        ////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//
//
//
//
//        return "";
//    }

//    public String getAGENT_APPROVED() {
//        return APPROVED;
//    }

//    public String getTransactionApproved() {
//        return TransactionApproved;
//    }
}
