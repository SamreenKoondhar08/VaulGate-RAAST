package com.gmail.moeez.spring.ui.views.RaastAccessToken;

import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Samreen Koondhar on 01/10/2025.
 */
public class RaastAccessTokenFilter {

    private Long createdDateStart;
    private Long createdDateEnd;
    private Long createdTimeStart;
    private Long createdTimeEnd;
    private Integer isExpired;

    public Binder<RaastAccessTokenFilter> binder = null;

    public RaastAccessTokenFilter() {
        this.binder = new Binder<>();
    }

    // --- Getters and Setters ---

    public Long getCreatedDateStart() {
        return createdDateStart;
    }

    public void setCreatedDateStart(Long createdDateStart) {
        this.createdDateStart = createdDateStart;
    }

    public Long getCreatedDateEnd() {
        return createdDateEnd;
    }

    public void setCreatedDateEnd(Long createdDateEnd) {
        this.createdDateEnd = createdDateEnd;
    }

    public Long getCreatedTimeStart() {
        return createdTimeStart;
    }

    public void setCreatedTimeStart(Long createdTimeStart) {
        this.createdTimeStart = createdTimeStart;
    }

    public Long getCreatedTimeEnd() {
        return createdTimeEnd;
    }

    public void setCreatedTimeEnd(Long createdTimeEnd) {
        this.createdTimeEnd = createdTimeEnd;
    }

    public Integer getIsExpired() {
        return isExpired;
    }

    public void setIsExpired(Integer isExpired) {
        this.isExpired = isExpired;
    }

    public Binder<RaastAccessTokenFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<RaastAccessTokenFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "RaastAccessTokenFilter{" +
                "createdDateStart=" + createdDateStart +
                ", createdDateEnd=" + createdDateEnd +
                ", createdTimeStart=" + createdTimeStart +
                ", createdTimeEnd=" + createdTimeEnd +
                ", isExpired=" + isExpired +
                '}';
    }
}