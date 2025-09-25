package com.gmail.moeez.spring.Backend.Models.CMS;


import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.util.Date;

@Entity
@DynamicUpdate
@Table(name = "CMS_ACCOUNT_TYPE")
public class CMSAccountType extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_ACCOUNT_TYPE_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_ACCOUNT_TYPE_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_ACCOUNT_TYPE_SEQ")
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

    @Column(name = "ACCT_TYPE")
    private String accountType;

    @Column(name = "DESCRIPTION")
    private String description;

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
