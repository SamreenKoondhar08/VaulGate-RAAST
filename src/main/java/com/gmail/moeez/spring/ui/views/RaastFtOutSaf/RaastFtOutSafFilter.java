package com.gmail.moeez.spring.ui.views.RaastFtOutSaf;

import com.vaadin.flow.data.binder.Binder;
import java.util.Date;
import java.util.Calendar;
import java.util.TimeZone;

/**
 * Created by Samreen Koondhar on 30/09/2025.
 */

public class RaastFtOutSafFilter {

    private Date logDateStart;
    private Date logDateEnd; // 💡
    private String isDeleted;
    private String respcode;
    private String retransmitSignal;
    private String isFirstAttempt;
    private String txnRefNum;
    private String serviceName;
    private String isOnlyReversal;


    private Boolean isRetransmitCandidate = false;

    public Binder<RaastFtOutSafFilter> binder = null;

    public RaastFtOutSafFilter() {
        this.binder = new Binder<>();
    }

    // --- Getters and Setters ---

    public Date getLogDateStart() {
        if (logDateStart == null) {
            return null;
        }

        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTime(logDateStart);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    public void setLogDateStart(Date logDateStart) {
        this.logDateStart = logDateStart;
    }


    public Date getLogDateEnd() {
        if (logDateEnd == null) {
            return null;
        }

        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTime(logDateEnd);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);

        return calendar.getTime();
    }

    public void setLogDateEnd(Date logDateEnd) {
        this.logDateEnd = logDateEnd;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getRespcode() {
        return respcode;
    }

    public void setRespcode(String respcode) {
        this.respcode = respcode;
    }

    public String getRetransmitSignal() {
        return retransmitSignal;
    }

    public void setRetransmitSignal(String retransmitSignal) {
        this.retransmitSignal = retransmitSignal;
    }

    public String getIsFirstAttempt() {
        return isFirstAttempt;
    }

    public void setIsFirstAttempt(String isFirstAttempt) {
        this.isFirstAttempt = isFirstAttempt;
    }

    public String getTxnRefNum() {
        return txnRefNum;
    }

    public void setTxnRefNum(String txnRefNum) {
        this.txnRefNum = txnRefNum;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getIsOnlyReversal() {
        return isOnlyReversal;
    }

    public void setIsOnlyReversal(String isOnlyReversal) {
        this.isOnlyReversal = isOnlyReversal;
    }

    public Boolean getIsRetransmitCandidate() {
        return isRetransmitCandidate;
    }

    public void setIsRetransmitCandidate(Boolean isRetransmitCandidate) {
        this.isRetransmitCandidate = isRetransmitCandidate;
    }

    public Binder<RaastFtOutSafFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<RaastFtOutSafFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "RaastFtOutSafFilter{" +
                "logDateStart=" + logDateStart +
                ", logDateEnd=" + logDateEnd +
                ", isDeleted='" + isDeleted + '\'' +
                ", respcode='" + respcode + '\'' +
                ", retransmitSignal='" + retransmitSignal + '\'' +
                ", isFirstAttempt='" + isFirstAttempt + '\'' +
                ", txnRefNum='" + txnRefNum + '\'' +
                ", serviceName='" + serviceName + '\'' +
                ", isOnlyReversal='" + isOnlyReversal + '\'' +
                ", isRetransmitCandidate=" + isRetransmitCandidate +
                '}';
    }
}