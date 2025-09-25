package com.gmail.moeez.spring.Backend.Models.CMS;


import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@DynamicUpdate
@Table(name = "CMS_CUST_NOTIF_CONFIG")
public class CMSCustomerNotificationConfiguration extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_CUST_NOTIF_CONF_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_CUST_NOTIF_CONF_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_CUST_NOTIF_CONF_SEQ")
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

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "U_USER_ID")
    private User user;

    @Column(name = "CREATEDATE")
    private LocalDateTime createdDate;

    @Column(name = "LASTUPDATEDATE")
    private LocalDateTime lastUpdateDate;

    @Column(name = "SMS_CONF_NAME")
    private String configurationName;

    @Column(name = "PREFIX")
    private String prefix;

    @Column(name = "POSTFIX")
    private String postfix;

    @Column(name = "NOTIF_TYPE")
    private String notificationType;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getLastUpdateDate() {
        return lastUpdateDate;
    }

    public void setLastUpdateDate(LocalDateTime lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public String getConfigurationName() {
        return configurationName;
    }

    public void setConfigurationName(String configurationName) {
        this.configurationName = configurationName;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getPostfix() {
        return postfix;
    }

    public void setPostfix(String postfix) {
        this.postfix = postfix;
    }

    public String getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }
}
