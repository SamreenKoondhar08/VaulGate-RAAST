package com.gmail.moeez.spring.Backend.Models.User;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.*;

/**
 * Created by HP on 30/01/2019.
 */
@Entity
@Table(name = "CONF_MASKINGFIELDS")
public class ConfMaskingFields  implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CONF_MASKINGFIELDS_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CONF_MASKINGFIELDS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CONF_MASKINGFIELDS_ID_SEQ")
            })
    private Long id;

    @Column(name = "FIELD_CODE")
    private String fieldCode;

    @Column(name = "FIELD_DESC")
    private String fieldDescription;

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getFieldCode() {
        return fieldCode;
    }

    public void setFieldCode(String fieldCode) {
        this.fieldCode = fieldCode;
    }

    public String getFieldDescription() {
        return fieldDescription;
    }

    public void setFieldDescription(String fieldDescription) {
        this.fieldDescription = fieldDescription;
    }

    @Override
    public String toString() {
        return fieldDescription;
    }
}
