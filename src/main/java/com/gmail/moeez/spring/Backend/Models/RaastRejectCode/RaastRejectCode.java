package com.gmail.moeez.spring.Backend.Models.RaastRejectCode;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
/**
 * Created by Samreen Koondhar on 23/10/2025.
 */
@Entity
@DynamicUpdate
@Table(name = "RAAST_REJECT_CODE")
public class RaastRejectCode extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="RAAST_REJECT_CODE_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "RAAST_REJECT_CODE_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "RAAST_REJECT_CODE_SEQ")
            })
    @Column(name = "ID")
    private Long id;

    @Column(name = "SYSTEM_RESP_CODE", length = 20)
    private String systemRespCode;

    @Column(name = "CODE", length = 255)
    private String code;

    @Column(name = "DESCRIPTION", length = 255)
    private String description;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getSystemRespCode() {
        return systemRespCode;
    }

    public void setSystemRespCode(String systemRespCode) {
        this.systemRespCode = systemRespCode;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}