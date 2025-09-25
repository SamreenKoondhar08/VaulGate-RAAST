package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEnum;

/**
 * Created by HP on 10/23/2018.
 */
public class CMSMemoSeverity implements IEnum {
    public static final int LOW_VALUE = 1;
    public static final int MEDIUM_VALUE = 2;
    public static final int HIGH_VALUE = 3;

    public static final CMSMemoSeverity Low = new CMSMemoSeverity(LOW_VALUE);
    public static final CMSMemoSeverity Medium = new CMSMemoSeverity(MEDIUM_VALUE);
    public static final CMSMemoSeverity High = new CMSMemoSeverity(HIGH_VALUE);

    private int SEVERITY;

    public CMSMemoSeverity() {
    }

    public CMSMemoSeverity(int severity) {
        this.SEVERITY = severity;
    }

    public int getType() {
        return SEVERITY;
    }

    public void setType(int severity)
    {
        this.SEVERITY = severity;
    }

    public int hashCode() {
        return SEVERITY;
    }

    public boolean equals(Object obj) {
        if(obj != null && obj instanceof CMSMemoSeverity) {
            CMSMemoSeverity that = (CMSMemoSeverity)obj;
            return this.SEVERITY == that.SEVERITY;
        } else {
            return false;
        }
    }

    public String toString() {
        switch(SEVERITY) {
            case LOW_VALUE:
                return "Low";
            case MEDIUM_VALUE:
                return "Medium";
            case HIGH_VALUE:
                return "High";
            default:
                return "";
        }
    }
}
