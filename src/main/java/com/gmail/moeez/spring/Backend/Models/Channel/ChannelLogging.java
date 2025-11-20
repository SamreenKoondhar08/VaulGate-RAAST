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

    public ChannelLogging() {
    }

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
    private User update_user;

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


    ////
//    @Column(name = "NETNAME")
//    private String channelName;
//

//    @Column(name = "NET_TYPE")
//    private String networkType;
//
//
//    @Column(name = "UIFLAG")
//    private String ui_flag;


//    public String getUi_flag() {
//        return ui_flag;
//    }
//
//    public void setUi_flag(String ui_flag) {
//        this.ui_flag = ui_flag;
//    }

    ////
//    public String getChannelName() {
//        return channelName;
//    }
//
//    public void setChannelName(String channelName) {
//        this.channelName = channelName;
//    }
//
//    public String getNetworkType() {
//        return networkType;
//    }
//
//    public void setNetworkType(String networkType) {
//        this.networkType = networkType;
//    }
//
//
//    public String getIp() {
//        return ip;
//    }
//
//    public void setIp(String ip) {
//        this.ip = ip;
//    }
//
//    public String getPort() {
//        return port;
//    }
//
//    public void setPort(String port) {
//        this.port = port;
//    }

    ///



    public String getChannelId() {
        return channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public User getUpdate_user() {
        return update_user;
    }

    public void setUpdate_user(User update_user) {
        this.update_user = update_user;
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
