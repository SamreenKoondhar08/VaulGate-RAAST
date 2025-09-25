package com.gmail.moeez.spring.Backend.Models.graphModels;

public class RecruitmentDashboardGraph {
    private String timePeriod;

    private Double agent;
    private String numberOfAgentRecruitment;

    private Double application;
    private String numberOfApplicationRegistrations;

    public RecruitmentDashboardGraph() {
    }


    public RecruitmentDashboardGraph(String timePeriod) {
        this.timePeriod = timePeriod;
    }

    public String getTimePeriod() {
        return timePeriod;
    }

    public void setTimePeriod(String timePeriod) {
        this.timePeriod = timePeriod;
    }

    public Double getAgent() {
        return agent;
    }

    public void setAgent(Double agent) {
        this.agent = agent;
    }

    public String getNumberOfAgentRecruitment() {
        return numberOfAgentRecruitment;
    }

    public void setNumberOfAgentRecruitment(String numberOfAgentRecruitment) {
        this.numberOfAgentRecruitment = numberOfAgentRecruitment;
    }

    public Double getApplication() {
        return application;
    }

    public void setApplication(Double application) {
        this.application = application;
    }

    public String getNumberOfApplicationRegistrations() {
        return numberOfApplicationRegistrations;
    }

    public void setNumberOfApplicationRegistrations(String numberOfApplicationRegistrations) {
        this.numberOfApplicationRegistrations = numberOfApplicationRegistrations;
    }
}
