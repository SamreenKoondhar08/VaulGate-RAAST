package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

/**
 * Created by HP on 04/01/2019.
 */
@Entity
@Table(name = "FRM_PROFILE")
public class FRMProfile implements IEntity<Long> {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "TABLENAME")
    private String tableName;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "FRM_RESP_CODE", insertable = true, updatable = true)
    @Cascade(value = org.hibernate.annotations.CascadeType.EVICT )
    @ForeignKey(name="FRM_PRO_RESP_CODE_FK1")
    private SwitchRespCodes frm_resp_code;

    @Column(name = "TABLE_DESC")
    private String tableDescription;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

//    public String getFrmResponseCode() {
//        return frmResponseCode;
//    }
//
//    public void setFrmResponseCode(String frmResponseCode) {
//        this.frmResponseCode = frmResponseCode;
//    }


    public String getTableDescription() {
        return tableDescription;
    }

    public void setTableDescription(String tableDescription) {
        this.tableDescription = tableDescription;
    }

    @Override
    public String toString() {
        return tableDescription;
    }
}
