package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

@Entity
@DynamicUpdate
@Table(name = "ILLICO_REQ_TRANCODES")
public class IllicoRequestTransactionCodes extends BaseEntity<Long> {
    @Id
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TRANCODE_TXN_CODE", referencedColumnName = "txn_CODE")
    private TransactionCode tranCode;

    @Column(name = "DESCRIPTION")
    private String description;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public TransactionCode getTranCode() {
        return tranCode;
    }

    public void setTranCode(TransactionCode tranCode) {
        this.tranCode = tranCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
