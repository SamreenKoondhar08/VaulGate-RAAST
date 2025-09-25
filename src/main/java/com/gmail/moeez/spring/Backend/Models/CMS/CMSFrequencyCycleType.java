package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEnum;

import javax.persistence.Embeddable;

/**
 * Created by HP on 7/25/2017.
 */
@Embeddable
public class CMSFrequencyCycleType implements IEnum {
    public static final int UNKNOWN_VALUE = 0;
    public static final int DAILY_VALUE = 1;
    public static final int WEEKLY_VALUE = 2;
    public static final int MONTHLY_VALUE = 3;
    public static final int YEARLY_VALUE = 4;

    public static final CMSFrequencyCycleType Unknown = new CMSFrequencyCycleType(UNKNOWN_VALUE);
    public static final CMSFrequencyCycleType Daily = new CMSFrequencyCycleType(DAILY_VALUE);
    public static final CMSFrequencyCycleType Weekly = new CMSFrequencyCycleType(WEEKLY_VALUE);
    public static final CMSFrequencyCycleType Monthly = new CMSFrequencyCycleType(MONTHLY_VALUE);
    public static final CMSFrequencyCycleType Yearly = new CMSFrequencyCycleType(YEARLY_VALUE);

    private int FREQUENCY_TYPE;

    public CMSFrequencyCycleType() {
    }

    public CMSFrequencyCycleType(int FrequencyCycleType) {
        this.FREQUENCY_TYPE = FrequencyCycleType;
    }

    public int getType() {
        return FREQUENCY_TYPE;
    }

    public void setType(int FrequencyCycleType)
    {
        this.FREQUENCY_TYPE = FrequencyCycleType;
    }

    public int hashCode() {
        return FREQUENCY_TYPE;
    }

    public boolean equals(Object obj) {
        if(obj != null && obj instanceof CMSFrequencyCycleType) {
            CMSFrequencyCycleType that = (CMSFrequencyCycleType)obj;
            return this.FREQUENCY_TYPE == that.FREQUENCY_TYPE;
        } else {
            return false;
        }
    }

    public String toString() {
        switch(FREQUENCY_TYPE) {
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
