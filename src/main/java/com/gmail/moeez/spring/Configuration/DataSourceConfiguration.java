//package com.gmail.moeez.spring.Configuration;
//
//import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
//import org.apache.commons.lang3.exception.ExceptionUtils;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.jdbc.DataSourceBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Primary;
//import javax.crypto.Cipher;
//import javax.crypto.spec.GCMParameterSpec;
//import javax.crypto.spec.SecretKeySpec;
//import javax.sql.DataSource;
//import java.security.MessageDigest;
//import java.util.Base64;
//
//// Added by Affan on 12-JAN-23
//@Configuration
//public class DataSourceConfiguration
//{
//    private MyLogger myLogger = MyLogger.getLogger(this.getClass());
//    private String key = "4B6250655368566D597133743677397A244226452948404D635166546A576E5A";
//
//    @Value("${spring.datasource.url}")
//    private String url;
//
//    @Value("${spring.datasource.username}")
//    private String username;
//
//    @Value("${spring.datasource.password}")
//    private String password;
//
//    @Bean
//    @Primary
//    public DataSource getDataSource() {
//        try {
//            DataSourceBuilder dataSourceBuilder = DataSourceBuilder.create();
////            myLogger.info("Decrypted URL: " + this.url);
////            myLogger.info("Decrypted Username: " + this.username);
////            myLogger.info("Decrypted Password: " + this.password);
//            dataSourceBuilder.url(AES256GCMDecryptWithoutVector(this.url));
//            dataSourceBuilder.username(AES256GCMDecryptWithoutVector(this.username));
//            dataSourceBuilder.password(AES256GCMDecryptWithoutVector(this.password));
//            return dataSourceBuilder.build();
//        }catch(Exception e){
//            myLogger.error("Error in datasource connection : " + ExceptionUtils.getStackTrace(e));
//        }
//        return null;
//    }
//
//    public String AES256GCMDecryptWithoutVector(String encryptedText) throws Exception {
//        // Hash key.
//        MessageDigest digest = MessageDigest.getInstance("SHA-256");
//        digest.update(this.key.getBytes("UTF-8"));
//        byte[] keyBytes = new byte[16];
//        System.arraycopy(digest.digest(), 0, keyBytes, 0, keyBytes.length);
//        SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, "AES");
//        // Decrypt.
//        Cipher cipher = Cipher.getInstance("AES/GCM/PKCS5Padding", "SunJCE");
//        byte[] iv = new byte[128];
//        for (int i=0; i<128; i++)
//            iv[i] = 0;
//        GCMParameterSpec spec = new GCMParameterSpec(128, iv);
//        cipher.init(Cipher.DECRYPT_MODE, secretKeySpec, spec);
//        return new String(cipher.doFinal(Base64.getDecoder().decode(encryptedText)));
//    }
//}