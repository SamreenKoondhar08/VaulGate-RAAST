package com.gmail.moeez.spring.Backend.Models.Merchants;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Created by Dawood on 3/5/2020.
 */
@Entity
@Table(name = "MRM_SETTLEMENT_INSTITUTION")
public class MRMSettlementBank implements IEntity<Long> {
        @Id
        @GeneratedValue(generator="MRM_SETT_BANK_ID_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "MRM_SETT_BANK_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MRM_SETT_BANK_ID_SEQ")
                })
        private Long id;


        @Column(name = "BANK_NAME")
        private String bankName;

        @Column(name = "BANK_CODE")
        private String bankCode;

        @Column(name = "SETT_ACCOUNT_NO")
        private String accountNo;

        @Column(name = "SWIFT_CODE")
        private String swiftCode;

        @Column(name = "AVAILABLE_BALANCE")
        private String availBalance;

        @Column(name = "LEDGER_BALANCE")
        private String ledgerBalance;

        @Column(name = "STATUS")
        private String status;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "CREATOR_USER", updatable = false)
        protected User creatorUser;

        @Column(name = "CREATION_DATE", updatable = false)
        private String creationDate;

        @Transient
        private String maskAccountNo;

        @Override
        public Long getId() {
            return id;
        }

        @Override
        public void setId(Long id) {
            this.id = id;
        }

        public String getBankName() {
            return bankName;
        }

        public void setBankName(String bankName) {
            this.bankName = bankName;
        }

        public String getBankCode() {
            return bankCode;
        }

        public void setBankCode(String bankCode) {
            this.bankCode = bankCode;
        }

        public String getAccountNo() {
            return accountNo;
        }

        public void setAccountNo(String accountNo) {
            this.accountNo = accountNo;
        }

        public String getSwiftCode() {
            return swiftCode;
        }

        public void setSwiftCode(String swiftCode) {
            this.swiftCode = swiftCode;
        }

        public String getAvailBalance() {
            return availBalance;
        }

        public void setAvailBalance(String availBalance) {
            this.availBalance = availBalance;
        }

        public String getLedgerBalance() {
            return ledgerBalance;
        }

        public void setLedgerBalance(String ledgerBalance) {
            this.ledgerBalance = ledgerBalance;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public User getCreatorUser() {
            return creatorUser;
        }

        public void setCreatorUser(User creatorUser) {
            this.creatorUser = creatorUser;
        }

        public String getCreationDate() {
            DateFormat format = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
            Date lastSettDate = null;

            try {
                lastSettDate = format.parse(creationDate);

                DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                creationDate = df.format(lastSettDate);
            } catch (ParseException e) {
                e.printStackTrace();
            }

            return creationDate;
        }

        public void setCreationDate(String creationDate) {
            Date lastSettDate = new Date();
            try {
                DateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
                creationDate = df.format(lastSettDate);
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.creationDate = creationDate;
        }

        public String getMaskAccountNo() {
            return maskAccountNo;
        }

        public void setMaskAccountNo(String maskAccountNo) {
            this.maskAccountNo = maskAccountNo;
        }

//        @Override
//        public String toString() {
//            return bankName + " - " + bankCode;
//        }
         @Override
        public String toString() {
            return bankName;
        }

}
