package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by Hp on 27-Dec-18.
 */

@Entity
@Table(name = "SWITCH_FIELD_ISO")
//@PrimaryKeyJoinColumn(name = "FIELD_ID")
//public class FieldInfo  implements IEntity<Long> {
public class FieldInfo  extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="FIELD_INFO_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FIELD_INFO_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FIELD_INFO_SEQ")
            })
    private Long id;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    //////////////////////////////////////////////////////////////////////////////////

    @Column(name = "FIELD_ID", unique = true)
    private String fieldID;

    @Column(name = "NAME")
    private String fieldName;

    @Column(name = "REGEX")
    private String regexExpression;

    @Column(name = "IS_TXN_BLOCK")
    private String enabled;

    @Column(name = "IS_FEE")
    private String isFee;
    //////////////////////////////////////////////////////////////////////////////////


    public String getFieldID() {
        return fieldID;
    }

    public void setFieldID(String fieldID) {
        this.fieldID = fieldID;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getRegexExpression() {
        return regexExpression;
    }

    public void setRegexExpression(String regexExpression) {
        this.regexExpression = regexExpression;
    }

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }

    @Override
    public String toString() {
        return this.fieldID+"-"+this.fieldName;
    }

//    public String checkEnabled(){
//        return EnumsCaptions.IS_ENABLED.get(enabled);
//    }

    public String getIsFee() {
        return isFee;
    }

    public void setIsFee(String isFee) {
        this.isFee = isFee;
    }
}
