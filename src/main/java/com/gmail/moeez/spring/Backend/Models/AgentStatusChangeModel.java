package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Backend.Models.Agents.AgentInformation;
import com.gmail.moeez.spring.services.EnumCaptions;

public class AgentStatusChangeModel {
    private AgentInformation agentInformation;
    private EnumCaptions.AgentStatusEnum agentStatusEnum;
//    private String pin;


    public AgentStatusChangeModel() {
    }


    public EnumCaptions.AgentStatusEnum getAgentStatusEnum() {
        return agentStatusEnum;
    }

    public void setAgentStatusEnum(EnumCaptions.AgentStatusEnum agentStatusEnum) {
        this.agentStatusEnum = agentStatusEnum;
    }

    public AgentInformation getAgentInformation() {
        return agentInformation;
    }

    public void setAgentInformation(AgentInformation agentInformation) {
        this.agentInformation = agentInformation;
    }
//    public String getNewPin() {
//        return pin;
//    }
//
//    public void setNewPin(String pin) {
//        this.pin = pin;
//    }
}
