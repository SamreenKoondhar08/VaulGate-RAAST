package com.gmail.moeez.spring.Backend.Models.Wallet;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Created by HP on 22/01/2019.
 */
@Entity
@Table(name = "WALLET_EOD_BAL")
public class WalletEODBalance implements IEntity<Long> {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "DT")
    private String dateTime;

    @Column(name = "START_EOD")
    private String startEOD;

    @Column(name = "END_EOD")
    private String endEOD;

    @Column(name = "CLOSING_BALANCE")
    private String closingBalance;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getStartEOD() {
        return startEOD;
    }

    public void setStartEOD(String startEOD) {
        this.startEOD = startEOD;
    }

    public String getEndEOD() {
        return endEOD;
    }

    public void setEndEOD(String endEOD) {
        this.endEOD = endEOD;
    }

    public String getClosingBalance() {
        return closingBalance;
    }


}
