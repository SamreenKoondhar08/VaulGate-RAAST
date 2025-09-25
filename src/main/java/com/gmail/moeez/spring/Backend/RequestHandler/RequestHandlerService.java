package com.gmail.moeez.spring.Backend.RequestHandler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSAuthorization;
import com.gmail.moeez.spring.Backend.Models.CMS.CustomerSendPINHistory;
import com.gmail.moeez.spring.Configuration.DecryptPinService;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.PortalProperties;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientHandlerException;
import com.sun.jersey.api.client.WebResource;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import javax.ws.rs.core.MediaType;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

@Service
public class RequestHandlerService {
    private Client client;
    //    private AgentPortalWsEntity agentPortalWsEntity;
    private AgentPortalWsEntity agentPortalWsEntity;

    private MyLogger Logger = MyLogger.getLogger(RequestHandlerService.class);

    private Integer connectionTimeout = 60000;
    private Integer connectionReadTimeout = 60000;

    private final String ENCRYPT_KEY = "Pu3733743LnsRxqBBF2mfbraqGnIH/AMSeV4hcgNem/u/wW/6ml0Y5yaZQ7mYnTLPJkdhNEd+H9y3df5iux0qwTY97j8QfeeyWmnmoQ0Gx3aPyLEjbzyCRY1m2Aq+cJ6";
    private final String BROADCAST_ENCRYPT_KEY = "uy+fkz7Ab4gU+ThWlv5X/U07ZfDZ2Ql2CQQRMO519/NDNhG15G+l2eTScTg1b8DWi7h6Ug1bhvYivZgYdGQRfSJ2j0h1PsHwekVh+v59a8mnJ917H0LiyTLSPLe0+dIq";
    private final String ENCRYPT_KEY_SMS_NOTIFICATION = "HxigAS9s8pidBb/01rXYSA9toiXW/ENAF1duhiuivR5icIMnVewL5YmevIruC+PIxuv9+4r+KAXye71ILPG5BVVLSS+sI25JslfHnikNFq1t/Oo1qUttMRezd88ae3zT";
    private final String key = "9852075794EF6B4923F88F439D4ADF8C";
    private final int keySize = 168;
    private PortalProperties portalProperties = new PortalProperties();

    @Value("${openapi.URL}")
    private String rawopenapi;

    @Autowired
    private DecryptPinService decryptPinService;

    public RequestHandlerService() {
    }

    // Type: Post,  View: CustomerSendSecurityQuestionForm, Issue Security Questions/Answers of a Customer through Message
    public AgentPortalWsEntity issueFinancialPINAPICall(CustomerSendPINHistory entity) {
        String Tpk = "9852075794EF6B4923F88F439D4ADF8C"; //This will be fetched from Table Secur_secure_key table of VaulPurse

        this.agentPortalWsEntity = new AgentPortalWsEntity();
        client = Client.create();
        client.setConnectTimeout(connectionTimeout);
        client.setReadTimeout(connectionReadTimeout);

        try {
            Logger.info("Request Handler: issueFinancialPINAPICall issued");

            WebResource webResource = client.resource(rawopenapi + this.portalProperties.getPropertyValue("openapi.core.RAWOpenAPIServiceGateway.sendsmsnotification.endpoint"));    //"dashboardGraphTestAPI");
//            WebResource webResource = client.resource(this.applicationProperties.getPropertyValue("middleware.SMSandNotification.URL") );    //"dashboardGraphTestAPI");

            this.agentPortalWsEntity.setEncryptkey(ENCRYPT_KEY_SMS_NOTIFICATION);
            this.agentPortalWsEntity.setMobilenumber(entity.getMwCustomer().getMobileNumber());
            this.agentPortalWsEntity.setFwdchannelid("9001");
            this.agentPortalWsEntity.setServicename("SendSMSNotification");
            this.agentPortalWsEntity.setOriginalapi("sendsmsnotification");

            this.agentPortalWsEntity.setPindata(entity.getMwCustomer().getMigratedPIN());

            this.agentPortalWsEntity.setTitle("illicocash");
            this.agentPortalWsEntity.setBody("Dear " + entity.getMwCustomer().getFirstname() + ", Your Pin is " + this.agentPortalWsEntity.getPindata() + ".");

            this.agentPortalWsEntity.setFrtitle("illicocash");
            this.agentPortalWsEntity.setFrbody("Dear " + entity.getMwCustomer().getFirstname() + ", Your Pin is " + this.agentPortalWsEntity.getPindata() + ".");

            this.agentPortalWsEntity.setTypefilter("SEND_PIN");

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

            Logger.info("Request Handler: issueFinancialPINAPICall successful");


            return agentPortalWsEntity;
        } catch (Exception e) {
            Logger.error("Error in broadcastMessage : \n" + ExceptionUtils.getStackTrace(e));
            Notification notification = makeErrorNotification();


            if (e instanceof ClientHandlerException) {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
                //Setting Custom response code value to return, For smooth behaviour
                this.agentPortalWsEntity.setRespcode("TIMEOUT1000");
            } else {
                notification.setText("Unfortunately an error have occured. Kindly try again later.");
                notification.setOpened(true);
            }
        } finally {
            client.destroy();
        }
        return this.agentPortalWsEntity;
    }


    ////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////


    private Notification makeSuccessNotification() {
        Notification notification = new Notification();
        notification.setDuration(10000);
        notification.setPosition(Notification.Position.BOTTOM_END);
        notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        return notification;
    }

    private Notification makeErrorNotification() {
        Notification notification = new Notification();
        notification.setDuration(10000);
        notification.setPosition(Notification.Position.BOTTOM_END);
        notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        return notification;
    }


    private void handleResponseCodes(AgentPortalWsEntity agentPortalWsEntity) {
        Notification notification = makeSuccessNotification();

        //When no response recieved
        if (agentPortalWsEntity.getRespcode() == null || agentPortalWsEntity.getRespcode().equals("")) {
            notification.setText(UI.getCurrent().getTranslation("ResponseCode.UnfortunatelyErrorOccured"));
            notification.setOpened(true);
        }

//        //When session logout response recieved
//        else if(agentPortalWsEntity.getRespcode().equals(EnumCaptions.TransactionResponseCodeEnum.MERCHANT_SESSION_EXPIRED.getKey())){
//            notification.setText(UI.getCurrent().getTranslation("ResponseCode.RequestTimeOut"));
////            notification.setText(agentPortalWsEntity.getRespcodedesc());
//            SecurityUtils.logOut();
//            notification.setOpened(true);
//        }

        else {
//            notification.setText(UI.getCurrent().getTranslation(EnumCaptions.TransactionResponseCodeEnum.valueOfKey(agentPortalWsEntity.getRespcode()).getName()));
            notification.setText("Response: " + this.agentPortalWsEntity.getRespcode() + ", Description: " + this.agentPortalWsEntity.getRespcodedesc());
//            notification.setText(agentPortalWsEntity.getRespcodedesc());
            notification.setOpened(true);
        }

        Logger.info("Response Code (not approved). " + (agentPortalWsEntity.getRespcode() != null ? "Response Code: " + agentPortalWsEntity.getRespcode() : "") + (agentPortalWsEntity.getRespcodedesc() != null ? ", ".concat(agentPortalWsEntity.getRespcodedesc()) : agentPortalWsEntity.getRespcode() != null ? ", ".concat(agentPortalWsEntity.getRespcode()) : ""));

    }

    ;


    /**
     * Encrypts the security pin for a card and gives the Hex representation of the encrypted pin block.
     *
     * @param mobileNumber Card number for which the Pin is encrypted
     * @param pin          Pin to be encrypted
     *                     //     * @param key Clear Key to be used for encryption
     *                     //     * @param keySize Key strnght
     * @return The Hex representation of the encrypted pin block bytes
     * @throws NoSuchAlgorithmException
     * @throws NoSuchPaddingException
     * @throws InvalidKeyException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     */
    public String encryptPinBlock(String mobileNumber, String pin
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
     *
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
     *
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
     *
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
     * @param keyString Hex representation of the key. THe allowed length of the
     *                  string are 16 (56 bit), 32 (112 bit), 32 or 48 (for 168 bit).
     *                  If the key Strength is 168 bit and the key length is 32 the
     *                  first 16 chars are repeated.
     * @param keySize   Valid values are 56, 112, 168
     * @return
     * @throws IllegalBlockSizeException
     * @throws InvalidKeyException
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
     * @param input Every two character of the string is assumed to be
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
     * @param input Every two character of the string is assumed to be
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
//            System.out.println(byteString);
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


}
