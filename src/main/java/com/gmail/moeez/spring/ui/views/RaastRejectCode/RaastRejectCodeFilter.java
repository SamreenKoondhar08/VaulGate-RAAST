
package com.gmail.moeez.spring.ui.views.RaastRejectCode;

import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Samreen Koondhar on 23/10/2025.
 */

public class RaastRejectCodeFilter {

    private String systemRespCodeFilter = null;
    private String codeFilter = null;
    private String descriptionFilter = null;


    public Binder<RaastRejectCodeFilter> binder = null;

    public RaastRejectCodeFilter() {
        this.binder = new Binder<>();
    }

    // --- Getters and Setters ---

    public String getSystemRespCodeFilter() {
        return systemRespCodeFilter;
    }

    public void setSystemRespCodeFilter(String systemRespCodeFilter) {
        this.systemRespCodeFilter = systemRespCodeFilter;
    }


    public String getCodeFilter() {
        return codeFilter;
    }

    public void setCodeFilter(String codeFilter) {
        this.codeFilter = codeFilter;
    }


    public String getDescriptionFilter() {
        return descriptionFilter;
    }

    public void setDescriptionFilter(String descriptionFilter) {
        this.descriptionFilter = descriptionFilter;
    }


    public Binder<RaastRejectCodeFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<RaastRejectCodeFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "RaastRejectCodeFilter{" +
                "systemRespCodeFilter='" + systemRespCodeFilter + '\'' +
                ", codeFilter='" + codeFilter + '\'' +
                ", descriptionFilter='" + descriptionFilter + '\'' +
                '}';
    }
}