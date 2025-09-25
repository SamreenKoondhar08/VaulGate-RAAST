package com.gmail.moeez.spring.Backend.Models;

import java.util.List;

public class AgentListObj {

    private String agentid;

    private String businessname;

    private String parentid;

    private String agenttype;

    private String cnic;

    private String identificationtype;

    private String address;

    private String mobilenumber;

    private List<SubAgentListObj> subagents;

    public AgentListObj() {
    }

    public AgentListObj(String agentid) {
        this.agentid = agentid;
    }

    public String getAgentid() {
        return agentid;
    }

    public void setAgentid(String agentid) {
        this.agentid = agentid;
    }

    public String getBusinessname() {
        return businessname;
    }

    public void setBusinessname(String businessname) {
        this.businessname = businessname;
    }

    public String getParentid() {
        return parentid;
    }

    public void setParentid(String parentid) {
        this.parentid = parentid;
    }

    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }

    public String getIdentificationtype() {
        return identificationtype;
    }

    public void setIdentificationtype(String identificationtype) {
        this.identificationtype = identificationtype;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<SubAgentListObj> getSubagents() {
        return subagents;
    }

    public void setSubagents(List<SubAgentListObj> subagents) {
        this.subagents = subagents;
    }

    public String getAgenttype() {
        return agenttype;
    }

    public void setAgenttype(String agenttype) {
        this.agenttype = agenttype;
    }

    public String getMobilenumber() {
        return mobilenumber;
    }

    public void setMobilenumber(String mobilenumber) {
        this.mobilenumber = mobilenumber;
    }
}
