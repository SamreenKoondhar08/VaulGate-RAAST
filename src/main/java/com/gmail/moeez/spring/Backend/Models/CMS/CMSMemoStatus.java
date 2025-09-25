package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEnum;

import javax.persistence.Embeddable;

/**
 * Created by HP on 10/23/2018.
 */
@Embeddable
public class CMSMemoStatus implements IEnum {
    public static final int OPEN_VALUE = 0;
    public static final int CLOSED_VALUE = 1;

    public static final CMSMemoStatus Open = new CMSMemoStatus(OPEN_VALUE);
    public static final CMSMemoStatus Closed = new CMSMemoStatus(CLOSED_VALUE);

    private int MEMO_STATUS;

    public CMSMemoStatus() {
    }

    public CMSMemoStatus(int MemoStatus) {
        this.MEMO_STATUS = MemoStatus;
    }

    public int getType() {
        return MEMO_STATUS;
    }

    public void setType(int MemoStatus)
    {
        this.MEMO_STATUS = MemoStatus;
    }

    public int hashCode() {
        return MEMO_STATUS;
    }

    public boolean equals(Object obj) {
        if(obj != null && obj instanceof CMSMemoStatus) {
            CMSMemoStatus that = (CMSMemoStatus)obj;
            return this.MEMO_STATUS == that.MEMO_STATUS;
        } else {
            return false;
        }
    }

    public String toString() {
        switch(MEMO_STATUS) {
            case OPEN_VALUE:
                return "Open";
            case CLOSED_VALUE:
                return "Closed";
            default:
                return "";
        }
    }
}
