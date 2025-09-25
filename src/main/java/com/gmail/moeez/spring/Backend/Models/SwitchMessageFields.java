package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Created by Dawood on 3/30/2020.
 */
@Entity
@DynamicUpdate
@Table(name = "SWITCH_MSG_FIELDS")
public class SwitchMessageFields implements IEntity<Long> {

        @Id
        @Column(name="ID")
        private Long id;

        @Column(name = "FIELD")
        private String field;

        @Column(name = "FIELDNAME")
        private String fieldName;

        @Column(name="FIELDDESC")
        private String fieldDescription;

        @Column(name="RESPCODE")
        private String respCode;

        @Column(name="UI_DISPLAY")
        private String UIDisplay;


        @Override
        public Long getId() {
            return id;
        }

        @Override
        public void setId(Long id) {
            this.id = id;
        }

        public String getField() {
            return field;
        }

        public void setField(String field) {
            this.field = field;
        }

        public String getFieldName() {
            return fieldName;
        }

        public void setFieldName(String fieldName) {
            this.fieldName = fieldName;
        }

        public String getFieldDescription() {
            return fieldDescription;
        }

        public void setFieldDescription(String fieldDescription) {
            this.fieldDescription = fieldDescription;
        }

        public String getRespCode() {
            return respCode;
        }

        public void setRespCode(String respCode) {
            this.respCode = respCode;
        }

    public String getUIDisplay() {
        return UIDisplay;
    }

    public void setUIDisplay(String UIDisplay) {
        this.UIDisplay = UIDisplay;
    }
}
