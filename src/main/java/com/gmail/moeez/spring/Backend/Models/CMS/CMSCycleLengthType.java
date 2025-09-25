package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEnum;

/**
 * Created by HP on 7/21/2017.
 */
public class CMSCycleLengthType implements IEnum {
    public static final int UNKNOWN_VALUE = 0;
    public static final int DAILY_VALUE = 1;
    public static final int WEEKLY_VALUE = 2;
    public static final int MONTHLY_VALUE = 3;
    public static final int YEARLY_VALUE = 4;

    public static final CMSCycleLengthType Unknown = new CMSCycleLengthType(UNKNOWN_VALUE);
    public static final CMSCycleLengthType Daily = new CMSCycleLengthType(DAILY_VALUE);
    public static final CMSCycleLengthType Weekly = new CMSCycleLengthType(WEEKLY_VALUE);
    public static final CMSCycleLengthType Monthly = new CMSCycleLengthType(MONTHLY_VALUE);
    public static final CMSCycleLengthType Yearly = new CMSCycleLengthType(YEARLY_VALUE);

    private int CYCLE_LENGTH_TYPE;

    public CMSCycleLengthType() {
    }

    public CMSCycleLengthType(int CycleLengthType) {
        this.CYCLE_LENGTH_TYPE = CycleLengthType;
    }

    public int getType() {
        return CYCLE_LENGTH_TYPE;
    }

    public void setType(int CycleLengthType)
    {
        this.CYCLE_LENGTH_TYPE = CycleLengthType;
    }

    public int hashCode() {
        return CYCLE_LENGTH_TYPE;
    }

    public boolean equals(Object obj) {
        if(obj != null && obj instanceof CMSCycleLengthType) {
            CMSCycleLengthType that = (CMSCycleLengthType)obj;
            return this.CYCLE_LENGTH_TYPE == that.CYCLE_LENGTH_TYPE;
        } else {
            return false;
        }
    }

    public String toString() {
        switch(CYCLE_LENGTH_TYPE) {
            case UNKNOWN_VALUE:
                return "Unknown";
            case DAILY_VALUE:
                return "Daily";
            case WEEKLY_VALUE:
                return "Weekly";
            case MONTHLY_VALUE:
                return "Monthly";
            case YEARLY_VALUE:
                return "Yearly";
            default:
                return "";
        }
    }
}
