package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by HP on 4/27/2017.
 */
@Entity
@Table(name = "CMS_PRODUCTCHANNELSTRANS")
//@PrimaryKeyJoinColumn(name = "PRODUCTCHANNELS_KEY")
public class CMSProdChannelTran extends BaseEntity<String> {
    @Id
    private String PRODUCTCHANNELS_KEY;
    private String PRODUCT_ID;
    private String CHANNEL_ID;
    private String TRAN_CODES;

    public CMSProdChannelTran()
    {}

    @Override
    public String getId() {
        return PRODUCTCHANNELS_KEY;
    }

    @Override
    public void setId(String s) {
        PRODUCTCHANNELS_KEY = s;
    }

    public String getPRODUCT_ID() {
        return PRODUCT_ID;
    }

    public void setPRODUCT_ID(String productID) {
        this.PRODUCT_ID = productID;
    }

    public String getCHANNEL_ID() {
        return CHANNEL_ID;
    }

    public void setCHANNEL_ID(String channelID) {
        this.CHANNEL_ID = channelID;
    }

    @Column(name="TRAN_CODE")
    public String getTRAN_CODES() {
        return TRAN_CODES;
    }

    public void setTRAN_CODES(String tranCodes) {
        this.TRAN_CODES = tranCodes;
    }
}
