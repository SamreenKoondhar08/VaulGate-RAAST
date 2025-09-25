package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEnum;

/**
 * Created by HP on 10/23/2018.
 */
public class CMSMemoTATDuration implements IEnum {
    public static final int MINUTES_VALUE = 1;
    public static final int HOURS_VALUE = 2;
    public static final int DAYS_VALUE = 3;

    public static final CMSMemoTATDuration Minutes = new CMSMemoTATDuration(MINUTES_VALUE);
    public static final CMSMemoTATDuration Hours = new CMSMemoTATDuration(HOURS_VALUE);
    public static final CMSMemoTATDuration Days = new CMSMemoTATDuration(DAYS_VALUE);

    private int MEMO_TAT_DURATION;

    public CMSMemoTATDuration() {
    }

    public CMSMemoTATDuration(int memoTATDuration) {
        this.MEMO_TAT_DURATION = memoTATDuration;
    }

    public int getType() {
        return MEMO_TAT_DURATION;
    }

    public void setType(int memoTATDuration)
    {
        this.MEMO_TAT_DURATION = memoTATDuration;
    }

    public int hashCode() {
        return MEMO_TAT_DURATION;
    }

    public boolean equals(Object obj) {
        if(obj != null && obj instanceof CMSMemoTATDuration) {
            CMSMemoTATDuration that = (CMSMemoTATDuration)obj;
            return this.MEMO_TAT_DURATION == that.MEMO_TAT_DURATION;
        } else {
            return false;
        }
    }

    public String toString() {
        switch(MEMO_TAT_DURATION) {
            case MINUTES_VALUE:
                return "Minutes";
            case HOURS_VALUE:
                return "Hours";
            case DAYS_VALUE:
                return "Days";
            default:
                return "";
        }
    }
}
