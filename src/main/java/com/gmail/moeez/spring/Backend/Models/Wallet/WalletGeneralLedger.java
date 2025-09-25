package com.gmail.moeez.spring.Backend.Models.Wallet;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSAccount;
import com.gmail.moeez.spring.Backend.Models.Currency;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.annotations.Cascade;

import javax.persistence.*;

/**
 * Created by HP on 22/01/2019.
 */
@Entity
@Table(name = "WALLET_GENERAL_LEDGER")
public class WalletGeneralLedger implements IEntity<Long> {
    @Id
    @Column(name = "ID")
    private Long id;

//    @OneToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "TRANSACTION", referencedColumnName = "transactionName",insertable = true, updatable = true)
//    private TransactionCode transaction;

    @Column(name = "TXN_NAME")
    private String transactionName;

    @Column(name = "TXN_REF")
    private String transactionReferenceNumber;

//    @DateTimeFormat(pattern = "yyyyMMddHHmmss")
    @Column(name = "TRANS_DT", updatable = false)
    private String transmissionDateTime;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "TRANSACTION")
    private TransactionLog transactionLog;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "DEBIT_ACCOUNT", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//    @ForeignKey(name="WALLET_GL_DA_CMS_ACC_FK1")
    private CMSAccount debitAccount;

    @Column(name = "DEBIT_AMOUNT")
    private String debitAmount;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CREDIT_ACCOUNT", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//    @ForeignKey(name="WALLET_GL_CA_CMS_ACC_FK1")
    private CMSAccount creditAccount;

    @Column(name = "CREDIT_AMOUNT")
    private String creditAmount;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CURRENCY", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.ALL )
//    @ForeignKey(name="WALLET_GL_CURR_FK1")
    private Currency currency;

    @Column(name = "TXNFLAG")
    private String transactionFlag;

    @Column(name = "WALLETFLAG")
    private boolean walletFlag;

//    Edited By Moeez
    @Column(name = "MERCHANT_ID")
    private String merchant;
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "MERCHANT_ID", referencedColumnName = "CODE")
//    private Merchant merchant;

    @Column(name = "SETTLEMENT_ACCOUNT")
    private String settlementAccount;

    @Transient
    private String maskcreditAccount;

    @Transient
    private String maskdebitAccount;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

//    public TransactionCode getTransactionName() {
//        return transaction;
//    }
//
//    public void setTransactionName(TransactionCode transaction) {
//        this.transaction = transaction;
//    }


    public String getTransactionName() {
        return transactionName;
    }

    public void setTransactionName(String transaction) {
        this.transactionName = transaction;
    }


//    public TransactionCode getTransactionName() {
//        return transaction;
//    }
//
//    public void setTransactionName(TransactionCode transaction) {
//        this.transaction = transaction;
//    }

    public String getTransactionReferenceNumber() {
        return transactionReferenceNumber;
    }

    public void setTransactionReferenceNumber(String transactionID) {
        this.transactionReferenceNumber = transactionID;
    }

    public String getTransmissionDateTime() {
//        DateFormat format = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
//        Date lastSettDate = null;
//
//        try {
//            lastSettDate = format.parse(transmissionDateTime);
//
//            DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
//            transmissionDateTime = df.format(lastSettDate);
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }
        return transmissionDateTime;
    }

    public void setTransmissionDateTime(String transmissionDateTime) {
        this.transmissionDateTime = transmissionDateTime;
    }

    public CMSAccount getDebitAccount() {
        return debitAccount;
    }

    public void setDebitAccount(CMSAccount debitAccount) {
        this.debitAccount = debitAccount;
    }

    public String getDebitAmount() {
        return presentAmountCharacters(debitAmount);
    }

    public void setDebitAmount(String debitAmount) {
        this.debitAmount = removeAmountCharacters(debitAmount);
    }

    public CMSAccount getCreditAccount() {
        return creditAccount;
    }

    public void setCreditAccount(CMSAccount creditAccount) {
        this.creditAccount = creditAccount;
    }

    public String getCreditAmount() {
        return presentAmountCharacters(creditAmount);
    }

    public void setCreditAmount(String creditAmount) {
        this.creditAmount = removeAmountCharacters(creditAmount);
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public String getTransactionFlag() {
        return transactionFlag;
    }

    public void setTransactionFlag(String transactionFlag) {
        this.transactionFlag = transactionFlag;
    }

    public boolean isWalletFlag() {
        return walletFlag;
    }

    public void setWalletFlag(boolean walletFlag) {
        this.walletFlag = walletFlag;
    }

//    public Merchant getMerchant() {
//        return merchant;
//    }
//
//    public void setMerchant(Merchant merchant) {
//        this.merchant = merchant;
//    }


    public String getMerchant() {
        return merchant;
    }

    public void setMerchant(String merchant) {
        this.merchant = merchant;
    }

    public String getSettlementAccount() {
        return settlementAccount;
    }

    public void setSettlementAccount(String settlementAccount) {
        this.settlementAccount = settlementAccount;
    }

    public String getMaskcreditAccount() {
        return maskcreditAccount;
    }

    public void setMaskcreditAccount(String maskcreditAccount) {
        this.maskcreditAccount = maskcreditAccount;
    }

    public String getMaskdebitAccount() {
        return maskdebitAccount;
    }

    public void setMaskdebitAccount(String maskdebitAccount) {
        this.maskdebitAccount = maskdebitAccount;
    }

    //  This method removes "." and assigns appropriate decimal place values if not present
    public String removeAmountCharacters(String value){
        if(value != null) {
            if (value.contains(".")) {
                return StringUtils.leftPad(value.replace(".", ""), 12, "0");
            }
            return StringUtils.leftPad(value.concat("00"), 12, "0"); //Else return concatenated value
        }
        return value;
    }

    //  This method presents "." and  appropriate decimal place values in the input string amount
    public String presentAmountCharacters(String value){
        if(value != null  ){
            value = String.valueOf(Long.parseLong(value));
            if(value.length()<3){
                value = StringUtils.rightPad(value,3,"0");
            }
            return value.substring(0, value.length() - 2) + "." + value.substring(value.length() - 2, value.length());
        }
        return value;
    }


    public TransactionLog getTransactionLog() {
        return transactionLog;
    }

    public void setTransactionLog(TransactionLog transactionLog) {
        this.transactionLog = transactionLog;
    }
}
