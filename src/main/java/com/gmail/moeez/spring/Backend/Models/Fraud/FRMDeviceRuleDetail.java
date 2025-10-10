package com.gmail.moeez.spring.Backend.Models.Fraud;


import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

@Entity
@Table(name = "FRM_DEVICE_RULE_DETAIL")
public class FRMDeviceRuleDetail implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="FRM_DEVICE_RULE_DETAIL_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "FRM_DEVICE_RULE_DETAIL_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "FRM_DEVICE_RULE_DETAIL_SEQ")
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FRM_DEVICE_RULE_KEY_ID", referencedColumnName = "ID")
    private FRMDeviceRuleKey frmDeviceRuleKey;


//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "ENTITY", referencedColumnName = "FIELD_ID")
//    private FieldInfo entity;

    @Column(name="ENTITY")
    private String entity;

    @Column(name = "OPERATOR")
    private String operator;

    @Column(name = "VALUE")
    private String value;

    @Column(name = "PRIORITY")
    private String priority;

    @Column(name = "ENABLED")
    private String enabled;

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }
    @Transient
    private String upperRange;

    @Transient
    private String lowerRange;

//    @Transient
//    private String rangesCommaSeparated;
//
//    public String getRangesCommaSeparated() {
//        if(operator!=null){
//            if(operator.equals("range") && Util.hasText(upperRange) && Util.hasText(lowerRange)){
//                return lowerRange+","+upperRange;
//            }
//
//            if(!operator.equals("range") ){
//                return value;
//            }
//        }
//        return rangesCommaSeparated;
//    }
//
//    public void setRangesCommaSeparated(String rangesCommaSeparated) {
//        this.rangesCommaSeparated = rangesCommaSeparated;
//    }

    public String getUpperRange() {
        return upperRange;
    }

    public void setUpperRange(String upperRange) {
        this.upperRange = upperRange;
    }

    public String getLowerRange() {
        return lowerRange;
    }

    public void setLowerRange(String lowerRange) {
        this.lowerRange = lowerRange;
    }


    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getValue() {
        if(operator!=null){
//            if(operator.equals("range") && Util.hasText(upperRange) && Util.hasText(lowerRange)){
            if(operator.equals("range") && (upperRange != null && !upperRange.equals("")) && (lowerRange != null && !lowerRange.equals(""))){
                return lowerRange+","+upperRange;
            }

            if(!operator.equals("range") ){
                return value;
            }
        }
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }


    public FRMDeviceRuleKey getFrmDeviceRuleKey() {
        return frmDeviceRuleKey;
    }

    public void setFrmDeviceRuleKey(FRMDeviceRuleKey frmDeviceRuleKey) {
        this.frmDeviceRuleKey = frmDeviceRuleKey;
    }

    public String getEntity() {
        return entity;
    }

    public void setEntity(String entity) {
        this.entity = entity;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }


}
