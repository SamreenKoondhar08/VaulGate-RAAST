package com.gmail.moeez.spring.Backend.Models.graphModels;

public class CombinedDashboardGraph {
//    private TimePeriod timePeriod;
    private String timePeriod;

    private Double successfulSeries;
    private String successfulAmountUSD;
    private String successfulAmountCDF;

    private Double failedSeries;
    private String failedAmountUSD;
    private String failedAmountCDF;

    public CombinedDashboardGraph() {
    }

    public CombinedDashboardGraph(String timePeriod) {
        this.timePeriod = timePeriod;
    }

    public Double getSuccessfulSeries() {
        return successfulSeries;
    }

    public void setSuccessfulSeries(Double successfulSeries) {
        this.successfulSeries = successfulSeries;
    }

    public String getSuccessfulAmountUSD() {
        return successfulAmountUSD;
    }

    public void setSuccessfulAmountUSD(String successfulAmountUSD) {
        this.successfulAmountUSD = successfulAmountUSD;
    }

    public String getSuccessfulAmountCDF() {
        return successfulAmountCDF;
    }

    public void setSuccessfulAmountCDF(String successfulAmountCDF) {
        this.successfulAmountCDF = successfulAmountCDF;
    }

    public Double getFailedSeries() {
        return failedSeries;
    }

    public void setFailedSeries(Double failedSeries) {
        this.failedSeries = failedSeries;
    }

    public String getFailedAmountUSD() {
        return failedAmountUSD;
    }

    public void setFailedAmountUSD(String failedAmountUSD) {
        this.failedAmountUSD = failedAmountUSD;
    }

    public String getFailedAmountCDF() {
        return failedAmountCDF;
    }

    public void setFailedAmountCDF(String failedAmountCDF) {
        this.failedAmountCDF = failedAmountCDF;
    }

    public String getTimePeriod() {
        return timePeriod;
    }

    public void setTimePeriod(String timePeriod) {
        this.timePeriod = timePeriod;
    }

}
