package com.gmail.moeez.spring.Backend.Models.SystemConfig;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Samreen on 29/09/2025.
 */
@Entity
@DynamicUpdate
@Table(name = "SYSTEM_CONFIG")
public class SystemConfig extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="SYSTEM_CONFIG_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "SYSTEM_CONFIG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "SYSTEM_CONFIG_SEQ") // Sequence ka naam database mein
            })
    private Long id;

    // IDENTIFIER column
    @Column(name = "IDENTIFIER", length = 50)
    private String identifier;

    // VALUE column
    @Column(name = "VALUE", length = 500)
    private String value;


    // --- Getters aur Setters ---

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }


}
