package com.gmail.moeez.spring.ui.views.RaastMessageLog;

import com.vaadin.flow.data.binder.Binder;
import java.time.LocalDate;

/**
 * Created By Samreen Koondhar on 2025/10/28.
 * Filter bean for RAAST_MESSAGE_LOG table search criteria.
 */
public class RaastMessageLogFilter {

    private String traceRefNum;
    private String msgType;
    private LocalDate logDateStart;
    private LocalDate logDateEnd;

    public Binder<RaastMessageLogFilter> binder = null;

    public RaastMessageLogFilter() {
        this.binder = new Binder<>();
    }

    // --- Getters and Setters ---

    public String getTraceRefNum() {
        return traceRefNum;
    }

    public void setTraceRefNum(String traceRefNum) {
        this.traceRefNum = traceRefNum;
    }

    public String getMsgType() {
        return msgType;
    }

    public void setMsgType(String msgType) {
        this.msgType = msgType;
    }

    public LocalDate getLogDateStart() {
        return logDateStart;
    }

    public void setLogDateStart(LocalDate logDateStart) {
        this.logDateStart = logDateStart;
    }

    public LocalDate getLogDateEnd() {
        return logDateEnd;
    }

    public void setLogDateEnd(LocalDate logDateEnd) {
        this.logDateEnd = logDateEnd;
    }

    public Binder<RaastMessageLogFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<RaastMessageLogFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "RaastMessageLogFilter{" +
                "traceRefNum='" + traceRefNum + '\'' +
                ", msgType='" + msgType + '\'' +
                ", logDateStart=" + logDateStart +
                ", logDateEnd=" + logDateEnd +
                '}';
    }
}