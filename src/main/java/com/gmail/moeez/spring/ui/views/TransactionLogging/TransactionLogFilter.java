package com.gmail.moeez.spring.ui.views.TransactionLogging;

import com.gmail.moeez.spring.Backend.Models.Biller.BillerConfiguration;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.IllicoRequestTransactionCodes;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class TransactionLogFilter {
    private String rrnFilter = null;
    private String origDataElement = null;
    private SwitchRespCodes respCodeFilter = null;
    private TransactionCode transactionCode = null;
    private IllicoRequestTransactionCodes illicoRequestTransactionCodes = null;
    private EnumCaptions.YesNoBooleanEnum isFinancialFilter = null;
    private EnumCaptions.CurrencyEnum tranCurrencyFilter = null;
    private ChannelUI channelUIFilter = null;
    private BillerConfiguration billerConfigurationFilter = null;

    private String stanFilter = null;
    private String cnicFilter = null;
    private String cardNumberFilter = null;
    private String accountNumberFilter = null;
    private String mobileNumberFilter = null;
    private String serviceNameFilter = null;
    private String apiNameFilter = null;
    private String destinationMobileFilter = null;
    private String consumerNumberFilter = null;

    private LocalDate tranDateFromFilter = null;
    private LocalTime tranTimeFromFilter = null;
    private LocalDate tranDateToFilter = null;
    private LocalTime tranTimeToFilter = null;

    private String tranTimeFilter = null;

    private String transactionFromDateTime;
    private String transactionToDateTime;
    private String fileRefNumberFilter = null;


    public Binder<TransactionLogFilter> binder;

    public TransactionLogFilter() {
        this.binder = new Binder<>();
    }

    public TransactionLogFilter(String rrnFilter,String origDataElement, SwitchRespCodes respCodeFilter, String stanFilter, String cnicFilter, String cardNumberFilter, String accountNumberFilter, String mobileNumberFilter, LocalDate tranDateFromFilter, LocalTime tranTimeFromFilter, LocalDate tranDateToFilter, LocalTime tranTimeToFilter, String tranTimeFilter, String transactionFromDateTime, String transactionToDateTime
                                ,String apiNameFilter,String serviceNameFilter,String destinationMobileFilter,
                                TransactionCode transactionCode,
                                IllicoRequestTransactionCodes illicoRequestTransactionCodes,EnumCaptions.YesNoBooleanEnum isFinancialFilter
                                ,EnumCaptions.CurrencyEnum tranCurrencyFilter, ChannelUI channelUI,
                                String consumerNumberFilter) {
        this.rrnFilter = rrnFilter;
        this.origDataElement = origDataElement;
        this.respCodeFilter = respCodeFilter;
        this.stanFilter = stanFilter;
        this.cnicFilter = cnicFilter;
        this.cardNumberFilter = cardNumberFilter;
        this.accountNumberFilter = accountNumberFilter;
        this.mobileNumberFilter = mobileNumberFilter;
        this.serviceNameFilter = serviceNameFilter;
        this.apiNameFilter = apiNameFilter;
        this.destinationMobileFilter = destinationMobileFilter;
        this.consumerNumberFilter = consumerNumberFilter;

        this.tranDateFromFilter = tranDateFromFilter;
        this.tranTimeFromFilter = tranTimeFromFilter;
        this.tranDateToFilter = tranDateToFilter;
        this.tranTimeToFilter = tranTimeToFilter;

        this.tranTimeFilter = tranTimeFilter;

        this.illicoRequestTransactionCodes = illicoRequestTransactionCodes;
        this.isFinancialFilter = isFinancialFilter;
        this.setTranCurrencyFilter(tranCurrencyFilter);
        this.channelUIFilter = channelUI;

        this.transactionFromDateTime = transactionFromDateTime;
        this.transactionToDateTime = transactionToDateTime;

        this.transactionCode = transactionCode;
        this.binder = new Binder<>();
    }

    public void setTransactionDateTime() {
        this.transactionFromDateTime =
                (this.tranDateFromFilter != null ? this.tranDateFromFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                        .concat(
                                this.tranTimeFilter != null ? tranTimeFilter.replaceAll(":", "") : "000000"
                        ) : null);
    }

    public String getTransactionFromDateTime() {
        return transactionFromDateTime;
    }

    public void setTransactionFromDateTime() {
        this.transactionFromDateTime =
                    (this.tranDateFromFilter != null ? this.tranDateFromFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                        .concat(
                                this.tranTimeFromFilter != null && !this.tranTimeFromFilter.equals("") ? this.tranTimeFromFilter.format(DateTimeFormatter.ofPattern("HHmmss")) : "000000"
                        ) : null);
    }

    public String getTransactionToDateTime() {
        return transactionToDateTime;
    }

    public void setTransactionToDateTime() {
        this.transactionToDateTime =
                (this.tranDateToFilter != null ? this.tranDateToFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                        .concat(
                                this.tranTimeToFilter != null && !this.tranTimeToFilter.equals("") ? this.tranTimeToFilter.format(DateTimeFormatter.ofPattern("HHmmss")) : "235959"
                        ) : null);

    }

    public String getRrnFilter() {
        return rrnFilter;
    }

    public void setRrnFilter(String rrnFilter) {
        this.rrnFilter = rrnFilter;
    }

    public String getOrigDataElement() {
        return origDataElement;
    }

    public void setOrigDataElement(String origDataElement) {
        this.origDataElement = origDataElement;
    }

    public SwitchRespCodes getRespCodeFilter() {
        return respCodeFilter;
    }

    public void setRespCodeFilter(SwitchRespCodes respCodeFilter) {
        this.respCodeFilter = respCodeFilter;
    }

    public String getStanFilter() {
        return stanFilter;
    }

    public void setStanFilter(String stanFilter) {
        this.stanFilter = stanFilter;
    }

    public String getCnicFilter() {
        return cnicFilter;
    }

    public void setCnicFilter(String cnicFilter) {
        this.cnicFilter = cnicFilter;
    }

    public String getCardNumberFilter() {
        return cardNumberFilter;
    }

    public void setCardNumberFilter(String cardNumberFilter) {
        this.cardNumberFilter = cardNumberFilter;
    }

    public String getAccountNumberFilter() {
        return accountNumberFilter;
    }

    public void setAccountNumberFilter(String accountNumberFilter) {
        this.accountNumberFilter = accountNumberFilter;
    }

    public String getMobileNumberFilter() {
        return mobileNumberFilter;
    }

    public void setMobileNumberFilter(String mobileNumberFilter) {
        this.mobileNumberFilter = mobileNumberFilter;
    }

    public LocalDate getTranDateFromFilter() {
        return tranDateFromFilter;
    }

    public void setTranDateFromFilter(LocalDate tranDateFromFilter) {
        this.tranDateFromFilter = tranDateFromFilter;
    }

    public LocalTime getTranTimeFromFilter() {
        return tranTimeFromFilter;
    }

    public void setTranTimeFromFilter(LocalTime tranTimeFromFilter) {
        this.tranTimeFromFilter = tranTimeFromFilter;
    }

    public LocalDate getTranDateToFilter() {
        return tranDateToFilter;
    }

    public void setTranDateToFilter(LocalDate tranDateToFilter) {
        this.tranDateToFilter = tranDateToFilter;
    }

    public LocalTime getTranTimeToFilter() {
        return tranTimeToFilter;
    }

    public void setTranTimeToFilter(LocalTime tranTimeToFilter) {
        this.tranTimeToFilter = tranTimeToFilter;
    }

    public void setTransactionFromDateTime(String transactionFromDateTime) {
        this.transactionFromDateTime = transactionFromDateTime;
    }

    public void setTransactionToDateTime(String transactionToDateTime) {
        this.transactionToDateTime = transactionToDateTime;
    }

    public String getTranTimeFilter() {
        return tranTimeFilter;
    }

    public void setTranTimeFilter(String tranTimeFilter) {
        this.tranTimeFilter = tranTimeFilter;
    }

    public Binder<TransactionLogFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<TransactionLogFilter> binder) {
        this.binder = binder;
    }
	
    public String getFileRefNumberFilter() {
        return fileRefNumberFilter;
    }

    public void setFileRefNumberFilter(String fileRefNumberFilter) {
        this.fileRefNumberFilter = fileRefNumberFilter;
    }

    public TransactionCode getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(TransactionCode transactionCode) {
        this.transactionCode = transactionCode;
    }

    private String maskValue(String value, int maskNumber){
        return value != null ? value.length() > 5 ? value.substring(0, maskNumber) + "******" : value :"";
    }

    public String getServiceNameFilter() {
        return serviceNameFilter;
    }

    public void setServiceNameFilter(String serviceNameFilter) {
        this.serviceNameFilter = serviceNameFilter;
    }

    public String getApiNameFilter() {
        return apiNameFilter;
    }

    public void setApiNameFilter(String apiNameFilter) {
        this.apiNameFilter = apiNameFilter;
    }

    public String getDestinationMobileFilter() {
        return destinationMobileFilter;
    }

    public void setDestinationMobileFilter(String destinationMobileFilter) {
        this.destinationMobileFilter = destinationMobileFilter;
    }

    public IllicoRequestTransactionCodes getIllicoRequestTransactionCodes() {
        return illicoRequestTransactionCodes;
    }

    public void setIllicoRequestTransactionCodes(IllicoRequestTransactionCodes illicoRequestTransactionCodes) {
        this.illicoRequestTransactionCodes = illicoRequestTransactionCodes;
    }

    public EnumCaptions.YesNoBooleanEnum getIsFinancialFilter() {
        return isFinancialFilter;
    }

    public void setIsFinancialFilter(EnumCaptions.YesNoBooleanEnum isFinancialFilter) {
        this.isFinancialFilter = isFinancialFilter;
    }

    public EnumCaptions.CurrencyEnum getTranCurrencyFilter() {
        return tranCurrencyFilter;
    }

    public void setTranCurrencyFilter(EnumCaptions.CurrencyEnum tranCurrencyFilter) {
        this.tranCurrencyFilter = tranCurrencyFilter;
    }

    public ChannelUI getChannelUIFilter() {
        return channelUIFilter;
    }

    public void setChannelUIFilter(ChannelUI channelUIFilter) {
        this.channelUIFilter = channelUIFilter;
    }

    public BillerConfiguration getBillerConfigurationFilter() {
        return billerConfigurationFilter;
    }

    public void setBillerConfigurationFilter(BillerConfiguration billerConfigurationFilter) {
        this.billerConfigurationFilter = billerConfigurationFilter;
    }

    public String getConsumerNumberFilter() {
        return consumerNumberFilter;
    }

    public void setConsumerNumberFilter(String consumerNumberFilter) {
        this.consumerNumberFilter = consumerNumberFilter;
    }

    @Override
    public String toString() {
        return "TransactionLogFilter{" +
                "rrnFilter='" + rrnFilter + '\'' +
                ", respCodeFilter=" + respCodeFilter +
                ", stanFilter='" + stanFilter + '\'' +
                ", cnicFilter='" + maskValue(cnicFilter, 5) + '\'' +
                ", cardNumberFilter='" + cardNumberFilter + '\'' +
                ", accountNumberFilter='" + accountNumberFilter + '\'' +
                ", mobileNumberFilter='" + mobileNumberFilter + '\'' +
                ", tranDateFromFilter=" + tranDateFromFilter +
                ", tranTimeFromFilter=" + tranTimeFromFilter +
                ", tranDateToFilter=" + tranDateToFilter +
                ", tranTimeToFilter=" + tranTimeToFilter +
                ", tranTimeFilter='" + tranTimeFilter + '\'' +
                ", transactionFromDateTime='" + transactionFromDateTime + '\'' +
                ", transactionToDateTime='" + transactionToDateTime + '\'' +
                ", transactionCode='" + transactionCode + '\'' +
                ", illicotransactionCode='" + illicoRequestTransactionCodes + '\'' +
                ", isFinancial='" + isFinancialFilter + '\'' +
                ", tranCurrency='" + tranCurrencyFilter + '\'' +
                ", channel='" + channelUIFilter + '\'' +
                ", biller='" + billerConfigurationFilter + '\'' +
                ", consumerNumber='" + consumerNumberFilter + '\'' +
                '}';
    }
}
