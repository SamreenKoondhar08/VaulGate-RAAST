package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.services.EnumCaptions;
import org.apache.commons.csv.CSVRecord;

import java.time.LocalDateTime;

public class BulkPaymentTransaction {
    private String id;
    private String bulkpaymentsummaryid;
    private String stan;
    private String rrn;
    private String transdatetime;
    private String respcode;

    private String towallet;
    private String amounttransaction;
    private String currency;


    public BulkPaymentTransaction() {
    }

    public BulkPaymentTransaction(CSVRecord csvRecord, String mapByType) {

        if (mapByType.equals("name")) {

            if (csvRecord.get("TO_MOBILE_NUMBER") != null && !(csvRecord.get("TO_MOBILE_NUMBER").equals(""))) {
                this.setTowallet(csvRecord.get("TO_MOBILE_NUMBER"));
            }

            if (csvRecord.get("AMOUNT") != null && !(csvRecord.get("AMOUNT").equals(""))) {
                this.setAmounttransaction(csvRecord.get("AMOUNT"));
            }

            if (csvRecord.get("CURRENCY") != null && !(csvRecord.get("CURRENCY").equals(""))) {
                this.setCurrency(csvRecord.get("CURRENCY"));
            }
        }
    }

    public LocalDateTime getTransactiondatetimeDT() {
        if(this.transdatetime == null){return null;}
        if(this.transdatetime.length()!=0 && this.transdatetime.length()==14){
            return LocalDateTime.of(
                    Integer.parseInt(this.transdatetime.substring(0,4))
                    , Integer.parseInt(this.transdatetime.substring(4,6))
                    , Integer.parseInt(this.transdatetime.substring(6,8))
                    , Integer.parseInt(this.transdatetime.substring(8,10))
                    , Integer.parseInt(this.transdatetime.substring(10,12))
                    , Integer.parseInt(this.transdatetime.substring(12,14))
            );
        }

        return null;
    }

    public EnumCaptions.TransactionResponseCodeEnum getTransactionResponseCodeEnumName() {
        return EnumCaptions.TransactionResponseCodeEnum.valueOfKey(this.respcode);
//        return transactionResponseCode;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBulkpaymentsummaryid() {
        return bulkpaymentsummaryid;
    }

    public void setBulkpaymentsummaryid(String bulkpaymentsummaryid) {
        this.bulkpaymentsummaryid = bulkpaymentsummaryid;
    }

    public String getStan() {
        return stan;
    }

    public void setStan(String stan) {
        this.stan = stan;
    }

    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public String getTransdatetime() {
        return transdatetime;
    }

    public void setTransdatetime(String transdatetime) {
        this.transdatetime = transdatetime;
    }

    public String getRespcode() {
        return respcode;
    }

    public void setRespcode(String respcode) {
        this.respcode = respcode;
    }

    public String getTowallet() {
        return towallet;
    }

    public void setTowallet(String towallet) {
        this.towallet = towallet;
    }

    public String getAmounttransaction() {
        return amounttransaction;
    }

    public void setAmounttransaction(String amounttransaction) {
        this.amounttransaction = amounttransaction;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
