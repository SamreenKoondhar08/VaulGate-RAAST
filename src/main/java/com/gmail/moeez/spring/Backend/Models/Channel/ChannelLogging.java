package com.gmail.moeez.spring.Backend.Models.Channel;


import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by Raza on 24-Apr-17.
 */
@Entity
@DynamicUpdate
@Table(name = "CMS_NETWORK_INFO_LOGGING")
public class ChannelLogging extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="CMS_NETWORK_INFO_LOGGING_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_NETWORK_INFO_LOGGING_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_NETWORK_INFO_LOGGING_SEQ")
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
    @JoinColumn(name = "UPDATEBY_USERID")
    private User updateByUser;

    @Column(name = "UPDATE_DATETIME")
    private String updateDateTime;

    @Column(name = "OLD_IP")
    private String oldIp;

    @Column(name = "OLD_PORT")
    private String oldPort;

    @Column(name="NEW_IP")
    private String newIp;

    @Column(name = "NEW_PORT")
    private String newPort;

    @Column(name="CHANNEL_ID")
    private String channelId;

    public String getChannelId() {
        return channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }


    public User getUpdateByUser() {
        return updateByUser;
    }

    public void setUpdateByUser(User scrutinyUser) {
        this.updateByUser = scrutinyUser;
    }

    public String getUpdateDateTime() {
        return updateDateTime;
    }

    public void setUpdateDateTime(String updateDateTime) {
        this.updateDateTime = updateDateTime;
    }

    public String getOldIp() { return oldIp; }

    public void setOldIp(String oldIp) { this.oldIp = oldIp; }

    public String getOldPort() { return oldPort; }

    public void setOldPort(String oldPort) { this.oldPort = oldPort; }

    public String getNewIp() { return newIp; }

    public void setNewIp(String newIp) { this.newIp = newIp; }

    public String getNewPort() { return newPort; }

    public void setNewPort(String newPort) { this.newPort = newPort; }

}
