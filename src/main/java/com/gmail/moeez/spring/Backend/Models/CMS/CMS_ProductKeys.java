package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.List;

/**
 * Created by HP on 15/02/2019.
 */
@Entity
@Table(name="cms_productkeys")
public class CMS_ProductKeys implements IEntity<Long> {
    @Id
    private Long id;

    @Column(name = "product_id")
    private String cmsProductId;

    @Column(name="key_type")
    private String keyType;

    @Column(name="key_value")
    private String keyValue;

    @Column(name="key_check_value")
    private String keyCheckValue;

    @Column(name="key_scheme")
    private String keyScheme;

    @Column(name="pvk_indicator")
    private String pvkIndicator;

    @Column(name="hsm_type")
    private String hsmType;

    @Override
    public Long getId() {
        return null;
    }

    @Override
    public void setId(Long id) {

    }

    public String getCmsProductId() {
        return cmsProductId;
    }

    public void setCmsProductId(String cmsProductId) {
        this.cmsProductId = cmsProductId;
    }

    public String getKeyType() {
        return keyType;
    }

    public void setKeyType(String keyType) {
        this.keyType = keyType;
    }

    public String getKeyValue() {
        return keyValue;
    }

    public void setKeyValue(String keyValue) {
        this.keyValue = keyValue;
    }

    public String getKeyCheckValue() {
        return keyCheckValue;
    }

    public void setKeyCheckValue(String keyCheckValue) {
        this.keyCheckValue = keyCheckValue;
    }

    public String getKeyScheme() {
        return keyScheme;
    }

    public void setKeyScheme(String keyScheme) {
        this.keyScheme = keyScheme;
    }

    public String getPvkIndicator() {
        return pvkIndicator;
    }

    public void setPvkIndicator(String pvkIndicator) {
        this.pvkIndicator = pvkIndicator;
    }

    public String getHsmType() {
        return hsmType;
    }

    public void setHsmType(String hsmType) {
        this.hsmType = hsmType;
    }

    public static CMS_ProductKeys getKeyByType(String keyType, List<CMS_ProductKeys> keySet) {

        for (int i=0; i<keySet.size(); i++) {
            if (keySet.get(i).getKeyType().equals(keyType))
                return keySet.get(i);
        }
        return null;
    }

    public static CMS_ProductKeys getPVKKeyByIndex(String pvkIndicator, List<CMS_ProductKeys> keySet) {

        for (int i=0; i<keySet.size(); i++) {
            if (keySet.get(i).getKeyType().equals(HSMConst.PVK_TYPE)
                    && keySet.get(i).getPvkIndicator().equals(pvkIndicator))
                return keySet.get(i);
        }
        return null;
    }
}
