package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by HP on 5/14/2018.
 */
@Entity
@Table(name = "AGENT_CHANNELS")
//@PrimaryKeyJoinColumn(name = "ID")
public class AgentChannels extends BaseEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="AGENT_CHANNELS_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "AGENT_CHANNELS_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "AGENT_CHANNELS_ID_SEQ")
            })
    private Long Id;

    @Column(name="AGENT_ID")
    private Long AgentID;

    @Column(name="CHANNEL_ID")
    private String channelID;

    public AgentChannels()
    {}

    @Override
    public Long getId() {
        return Id;
    }

    @Override
    public void setId(Long id) {
        Id = id;
    }

    public Long getAgentID() {
        return AgentID;
    }

    public void setAgentID(Long agentID) {
        AgentID = agentID;
    }

    public String getChannelID() {
        return channelID;
    }

    public void setChannelID(String channelID) {
        this.channelID = channelID;
    }
}
