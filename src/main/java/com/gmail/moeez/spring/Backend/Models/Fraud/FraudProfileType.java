package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Configuration.persistence.IEnum;

import javax.persistence.Embeddable;

/**
 * Created by HP on 8/2/2018.
 */
@Embeddable
public class FraudProfileType implements IEnum {
    public static final int P2P_VALUE = 0;
    public static final int C2M_VALUE = 1;
    public static final int IND_CON_VALUE = 2;

    public static final FraudProfileType P2P = new FraudProfileType(P2P_VALUE);
    public static final FraudProfileType C2M = new FraudProfileType(C2M_VALUE);
    public static final FraudProfileType IndCon = new FraudProfileType(IND_CON_VALUE);

    private int PROFILE_TYPE;

    public FraudProfileType() {
    }

    public FraudProfileType(int FraudProfileType) {
        this.PROFILE_TYPE = FraudProfileType;
    }

    public int getType() {
        return PROFILE_TYPE;
    }

    public void setType(int FraudProfileType)
    {
        this.PROFILE_TYPE = FraudProfileType;
    }

    public int hashCode() {
        return PROFILE_TYPE;
    }

    public boolean equals(Object obj) {
        if(obj != null && obj instanceof FraudProfileType) {
            FraudProfileType that = (FraudProfileType)obj;
            return this.PROFILE_TYPE == that.PROFILE_TYPE;
        } else {
            return false;
        }
    }

    public String toString() {
        switch(PROFILE_TYPE) {
            case P2P_VALUE:
                return "Peer - Peer";
            case C2M_VALUE:
                return "Consumer - Merchant";
            case IND_CON_VALUE:
                return "Individual Consumer";
            default:
                return "";
        }
    }
}
