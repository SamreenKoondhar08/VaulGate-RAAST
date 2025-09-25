package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEnum;

import javax.persistence.Embeddable;

/**
 * Created by HP on 10/23/2018.
 */
@Embeddable
public class CMSMemoType implements IEnum {
    public static final int INFORMATION_VALUE = 1;
    public static final int RESOLUTION_VALUE = 2;
    public static final int COMPLAINT_VALUE = 3;

    public static final CMSMemoType Information = new CMSMemoType(INFORMATION_VALUE);
    public static final CMSMemoType Resolution = new CMSMemoType(RESOLUTION_VALUE);
    public static final CMSMemoType Complaint = new CMSMemoType(COMPLAINT_VALUE);

    private int MEMO_TYPE;

    public CMSMemoType() {
    }

    public CMSMemoType(int MemoType) {
        this.MEMO_TYPE = MemoType;
    }

    public int getType() {
        return MEMO_TYPE;
    }

    public void setType(int MemoType)
    {
        this.MEMO_TYPE = MemoType;
    }

    public int hashCode() {
        return MEMO_TYPE;
    }

    public boolean equals(Object obj) {
        if(obj != null && obj instanceof CMSMemoType) {
            CMSMemoType that = (CMSMemoType)obj;
            return this.MEMO_TYPE == that.MEMO_TYPE;
        } else {
            return false;
        }
    }

    public String toString() {
        switch(MEMO_TYPE) {
            case INFORMATION_VALUE:
                return "Information";
            case RESOLUTION_VALUE:
                return "Resolution";
            case COMPLAINT_VALUE:
                return "Complaint";
            default:
                return "";
        }
    }
}
