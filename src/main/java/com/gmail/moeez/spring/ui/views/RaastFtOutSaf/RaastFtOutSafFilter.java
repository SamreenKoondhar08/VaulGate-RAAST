package com.gmail.moeez.spring.ui.views.RaastFtOutSaf;

import com.vaadin.flow.data.binder.Binder;
import java.util.Date;

/**
 * Created by Samreen Koondhar on 30/09/2025.
 */
public class RaastFtOutSafFilter {

    private Date logDateStart;
    private String isDeleted;
    private String respcode;
    private String retransmitSignal;
    private String isFirstAttempt;
    private String txnRefNum;
    private String serviceName;
    private String isOnlyReversal;

    public Binder<RaastFtOutSafFilter> binder = null;

    public RaastFtOutSafFilter() {
        this.binder = new Binder<>();
    }

    // --- Getters and Setters ---

    public Date getLogDateStart() {
        return logDateStart;
    }

    public void setLogDateStart(Date logDateStart) {
        this.logDateStart = logDateStart;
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
                ", isDeleted='" + isDeleted + '\'' +
                ", respcode='" + respcode + '\'' +
                ", retransmitSignal='" + retransmitSignal + '\'' +
                ", isFirstAttempt='" + isFirstAttempt + '\'' +
                ", txnRefNum='" + txnRefNum + '\'' +
                ", serviceName='" + serviceName + '\'' +
                ", isOnlyReversal='" + isOnlyReversal + '\'' +
                '}';
    }
}