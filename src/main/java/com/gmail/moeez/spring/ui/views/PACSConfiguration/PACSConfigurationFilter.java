package com.gmail.moeez.spring.ui.views.PACSConfiguration;

import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Samreen Koondhar on 2025/09/29.
 */
public class PACSConfigurationFilter {
    // Filter fields from the PACSConfiguration Search Form
    private String reqTypeFilter = null;
    private String origMsgTypeFilter = null;
    private String tranStatusFilter = null;
    private String reasonCodeFilter = null;
    private Integer isEnabledFilter = null; // Integer for 1 (Enable) or 0 (Disable)
    private Integer actionRevertFilter = null; // Integer for 1 (Yes) or 0 (No)

    public Binder<PACSConfigurationFilter> binder = null;

    public PACSConfigurationFilter() {
        this.binder = new Binder<>();
    }

    // --- Getters and Setters ---

    public String getReqTypeFilter() {
        return reqTypeFilter;
    }

    public void setReqTypeFilter(String reqTypeFilter) {
        this.reqTypeFilter = reqTypeFilter;
    }

    public String getOrigMsgTypeFilter() {
        return origMsgTypeFilter;
    }

    public void setOrigMsgTypeFilter(String origMsgTypeFilter) {
        this.origMsgTypeFilter = origMsgTypeFilter;
    }

    public String getTranStatusFilter() {
        return tranStatusFilter;
    }

    public void setTranStatusFilter(String tranStatusFilter) {
        this.tranStatusFilter = tranStatusFilter;
    }

    public String getReasonCodeFilter() {
        return reasonCodeFilter;
    }

    public void setReasonCodeFilter(String reasonCodeFilter) {
        this.reasonCodeFilter = reasonCodeFilter;
    }

    public Integer getIsEnabledFilter() {
        return isEnabledFilter;
    }

    public void setIsEnabledFilter(Integer isEnabledFilter) {
        this.isEnabledFilter = isEnabledFilter;
    }

    public Integer getActionRevertFilter() {
        return actionRevertFilter;
    }

    public void setActionRevertFilter(Integer actionRevertFilter) {
        this.actionRevertFilter = actionRevertFilter;
    }

    public Binder<PACSConfigurationFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<PACSConfigurationFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "PACSConfigurationFilter{" +
                "reqTypeFilter='" + reqTypeFilter + '\'' +
                ", origMsgTypeFilter='" + origMsgTypeFilter + '\'' +
                ", tranStatusFilter='" + tranStatusFilter + '\'' +
                ", reasonCodeFilter='" + reasonCodeFilter + '\'' +
                ", isEnabledFilter=" + isEnabledFilter +
                ", actionRevertFilter=" + actionRevertFilter +
                '}';
    }
}
