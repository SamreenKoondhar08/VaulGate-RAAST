package com.gmail.moeez.spring.Backend.Models.Channel;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

/**
 * Created by HP on 10/7/2019.
 */
@Entity
@DynamicUpdate
@Table(name = "CHANNEL_PARAMS")
public class ChannelParams implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="IP_CONFIG_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "IP_CONFIG_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "IP_CONFIG_SEQ")
            })
    @Column(name="ID")
    private Long id;

    @Column(name = "IP_ADDRESS")
    private String ip;

    @Column(name = "PORT")
    private String port;

    @Column(name="IS_ASSIGNED")
    private String isAssigned;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public String getIsAssigned() {
        return isAssigned;
    }

    public void setIsAssigned(String isAssigned) {
        this.isAssigned = isAssigned;
    }

    @Override
    public String toString() {
        return ip+":"+port;
    }
}

