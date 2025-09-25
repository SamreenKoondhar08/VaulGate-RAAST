package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "CMS_CARD_FEE")
public class CMSCardFee  extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_CARD_FEE_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_CARD_FEE_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CARD_FEE_SEQ")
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

    @Column(name = "FEE_CODE")
    private String feeCode;

    @Column(name = "FEE_NAME")
    private String feeName;

    @Column(name = "FEE_DESC")
    private String description;

    @Column(name = "FEE_CATEGORY")
    private String feeCategory;

    @Column(name= "FEE_AMOUNT")
    private String feeAmount;


    public String getFeeCode() {
        return feeCode;
    }

    public void setFeeCode(String feeCode) {
        this.feeCode = feeCode;
    }

    public String getFeeName() {
        return feeName;
    }

    public void setFeeName(String feeName) {
        this.feeName = feeName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFeeCategory() {
        return feeCategory;
    }

    public void setFeeCategory(String feeCategory) {
        this.feeCategory = feeCategory;
    }

    public String getFeeAmount() {
        return presentAmountCharacters(feeAmount);
    }

    public void setFeeAmount(String feeAmount) {
        this.feeAmount = removeAmountCharacters(feeAmount);
    }


    //  This method removes "." and assigns appropriate decimal place values if not present
    public String removeAmountCharacters(String value){
        if (value.contains(".")) {
            if ((value.length() - (value.indexOf(".")) - 1) == 2) {return value.replace(".", "");}
            if ((value.length() - (value.indexOf(".")) - 1) < 2) {return value.replace(".", "").concat("0");}
        }
        return value.concat(".00"); //Else return concatenated value
    }

    //  This method presents "." and  appropriate decimal place values in the input string amount
    public String presentAmountCharacters(String value){
        if(value != null  ){
            return value.substring(0, value.length() - 2) + "." + value.substring(value.length() - 2, value.length());
        }
        return value;
    }

}
