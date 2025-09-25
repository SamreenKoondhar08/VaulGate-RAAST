package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Table;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Created by HP on 04/04/2019.
 */
@Entity
@Table(name = "pan_encryption")
public class PANEncryption implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="PAN_ENCRYPTION_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "PAN_ENCRYPTION_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "PAN_ENCRYPTION_ID_SEQ")
            })
    private Long id;

    @Column(name = "PRODUCT_ID")
    private String productId;

    @Column(name = "LAYER")
    private String layer;

    @Column(name = "ALGORITHM")
    private String algorithm;

    @Column(name = "KEY")
    private String key;

    @Column(name = "ENCRYPTION_MODE")
    private String mode;

    @Column(name = "HASH_ALGORITHM")
    private String hashAlgo;

    @Column(name = "IS_ENABLE")
    private String isEnable;

    @Column(name = "CREATE_DATE", updatable = false)
    private String createDate;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getLayer() {
        return layer;
    }

    public void setLayer(String layer) {
        this.layer = layer;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getHashAlgo() {
        return hashAlgo;
    }

    public void setHashAlgo(String hashAlgo) {
        this.hashAlgo = hashAlgo;
    }

    public String getIsEnable() {
        return isEnable;
    }

    public void setIsEnable(String isEnable) {
        this.isEnable = isEnable;
    }

    public String getCreateDate() {

        DateFormat format = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
        Date lastSettDate = null;

        try {
            lastSettDate = format.parse(createDate);

            DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
            createDate = df.format(lastSettDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    @Override
    public String toString() {
        return productId;
    }
}
