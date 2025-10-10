package com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFTOutTracker;

import com.vaadin.flow.data.binder.Binder;
import java.util.Date;

public class RaastFTOutTrackerFilter {

    private Date logDateStart;
    private String serviceName;
    private String origDataElement;


    public Binder<RaastFTOutTrackerFilter> binder = null;

    public RaastFTOutTrackerFilter() {
        this.binder = new Binder<>();
    }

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

    public Binder<RaastFTOutTrackerFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<RaastFTOutTrackerFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "RaastFTOutTrackerFilter{" +
                "logDateStart=" + logDateStart +
                ", serviceName='" + serviceName + '\'' +
                ", origDataElement='" + origDataElement + '\'' +
                '}';
    }
}