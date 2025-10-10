package com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFTInTracker;

import com.vaadin.flow.data.binder.Binder;
import java.util.Date;

/**
 * Created by Samreen Koondhar on 01/10/2025.
 */
public class RaastFTInTrackerFilter {

    private Date logDateStart;
    private String serviceName;
    private String origDataElement;


    public Binder<RaastFTInTrackerFilter> binder = null;

    public RaastFTInTrackerFilter() {
        this.binder = new Binder<>();
    }

    // --- Getters and Setters ---

    public Date getLogDateStart() {
        return logDateStart;
    }

    public void setLogDateStart(Date logDateStart) {
        this.logDateStart = logDateStart;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getOrigDataElement() {
        return origDataElement;
    }

    public void setOrigDataElement(String origDataElement) {
        this.origDataElement = origDataElement;
    }

    public Binder<RaastFTInTrackerFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<RaastFTInTrackerFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "RaastFTInTrackerFilter{" +
                "logDateStart=" + logDateStart +
                ", serviceName='" + serviceName + '\'' +
                ", origDataElement='" + origDataElement + '\'' +
                '}';
    }
}