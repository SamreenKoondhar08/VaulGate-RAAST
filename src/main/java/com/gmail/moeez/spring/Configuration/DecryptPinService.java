package com.gmail.moeez.spring.Configuration;

import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.Base64;

@Service
public class DecryptPinService {
    private MyLogger Logger = MyLogger.getLogger(this.getClass());
    private final String ZERO_PAD = "0000000000000000";

    public String GetPinfromOffset(String pan, String offset, String Tpk) {
        try {
            return GetPinfromClearPinBlock(pan, AES256Decrypt(offset, Tpk));
        } catch (Exception e) {
            Logger.error("Error in GetPinfromOffset : \n" + ExceptionUtils.getStackTrace(e));
            return null;
        }
    }

    public String GetPinfromClearPinBlock(String pan, String clearPinBlock) {
        try {
            Logger.info("*******Getting Pin from PinBlock [" + clearPinBlock + "] Pan [" + pan + "]");

            byte[] pinBlock = hexStringToByteArray(clearPinBlock);
            int[] intpinblockarray = new int[pinBlock.length];
            int[] paddedCard = padCard(pan);
            for (int i = 0; i < pinBlock.length; i++) {
                intpinblockarray[i] = pinBlock[i] & 0xff; // Range 0 to 255, not -128 to 127
            }

            byte[] decryptpinBlock = new byte[8];
            for (int cnt = 0; cnt < 8; cnt++) {
                decryptpinBlock[cnt] = (byte) (intpinblockarray[cnt] ^ paddedCard[cnt]);
            }
            //System.out.println("Clear Pin from ClearPinBlock [" + getHexString(decryptpinBlock).substring(2,6) + "]");
            return getHexString(decryptpinBlock).substring(2, 6);
        } catch (Exception e) {
            Logger.error("Error in GetPinfromClearPinBlock : \n" + ExceptionUtils.getStackTrace(e));
            return null;
        }

    }

    public String AES256Decrypt(String encryptedIvTextBytes, String key) throws Exception {
        byte[] updatedencryptedIvTextBytes = Base64.getDecoder().decode(encryptedIvTextBytes);
        int ivSize = 16;
        int keySize = 16;

        // Extract IV.
        byte[] iv = new byte[ivSize];
        System.arraycopy(updatedencryptedIvTextBytes, 0, iv, 0, iv.length);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(iv);

        // Extract encrypted part.
        int encryptedSize = updatedencryptedIvTextBytes.length - ivSize;
        byte[] encryptedBytes = new byte[encryptedSize];
        System.arraycopy(updatedencryptedIvTextBytes, ivSize, encryptedBytes, 0, encryptedSize);

        // Hash key.
        byte[] keyBytes = new byte[keySize];
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(key.getBytes());
        System.arraycopy(md.digest(), 0, keyBytes, 0, keyBytes.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, "AES");

        // Decrypt.
        Cipher cipherDecrypt = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipherDecrypt.init(Cipher.DECRYPT_MODE, secretKeySpec, ivParameterSpec);
        byte[] decrypted = cipherDecrypt.doFinal(encryptedBytes);

        return new String(decrypted);
    }

    public byte[] hexStringToByteArray(String s) {
        int len = s.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4)
                    + Character.digit(s.charAt(i + 1), 16));
        }
        return data;
    }

    private int[] padCard(String cardNumber)
            throws IllegalBlockSizeException {
        cardNumber = ZERO_PAD + cardNumber;
        int cardNumberLength = cardNumber.length();
        int beginIndex = cardNumberLength - 13;
        String acctNumber = "0000"
                + cardNumber.substring(beginIndex, cardNumberLength - 1);
        Logger.info("--acctNumber [" + acctNumber + "]");
        return getHexIntArray(acctNumber);
    }

    private String getHexString(byte[] input) {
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

    private int[] getHexIntArray(String input)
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
}
