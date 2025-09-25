package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Configuration.persistence.IEnum;

import javax.persistence.Embeddable;

/**
 * Created by HP on 5/17/2017.
 */
@Embeddable
public class CMSLimitType implements IEnum {
    public static final int CARD_LIMIT_VALUE = 1;
    public static final int ACCOUNT_LIMIT_VALUE = 2;
    public static final int CUSTOMER_LIMIT_VALUE = 3;
    public static final int WALLET_LIMIT_VALUE = 4;

    public static final CMSLimitType Card = new CMSLimitType(CARD_LIMIT_VALUE);
    public static final CMSLimitType Account = new CMSLimitType(ACCOUNT_LIMIT_VALUE);
    public static final CMSLimitType Customer = new CMSLimitType(CUSTOMER_LIMIT_VALUE);
    public static final CMSLimitType WALLET = new CMSLimitType(WALLET_LIMIT_VALUE);

    private int LIMIT_TYPE;

    public CMSLimitType() {
    }

    public CMSLimitType(int LimitType) {
        this.LIMIT_TYPE = LimitType;
    }

    public int getType() {
        return LIMIT_TYPE;
    }

    public void setType(int LimitType)
    {
        this.LIMIT_TYPE = LimitType;
    }

    public int hashCode() {
        return LIMIT_TYPE;
    }

    public boolean equals(Object obj) {
        if(obj != null && obj instanceof CMSLimitType) {
            CMSLimitType that = (CMSLimitType)obj;
            return this.LIMIT_TYPE == that.LIMIT_TYPE;
        } else {
            return false;
        }
    }

    public String toString() {
        switch(LIMIT_TYPE) {
            case CARD_LIMIT_VALUE:
                return "Card Based";
            case ACCOUNT_LIMIT_VALUE:
                return "Account Based";
            case CUSTOMER_LIMIT_VALUE:
                return "Customer Based";
            case WALLET_LIMIT_VALUE:
                return "WalletGeneralLedger Based";
            default:
                return "";
        }
    }
}
