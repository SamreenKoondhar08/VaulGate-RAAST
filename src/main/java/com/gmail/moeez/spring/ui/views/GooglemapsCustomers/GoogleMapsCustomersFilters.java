package com.gmail.moeez.spring.ui.views.GooglemapsCustomers;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSKycStatus;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

public class GoogleMapsCustomersFilters {

    private String mobilenumberFilter = null;
    private MWCustomer mwCustomerFilter = null;
    private EnumCaptions.YesNoBooleanEnum isOnlineFilter = null;
    private CMSKycStatus kycStatusFilter = null;
    private EnumCaptions.YesNoBooleanEnum checkFirstTimeLoginLocationFilter = null;

    public Binder<GoogleMapsCustomersFilters> binder = null;

    public GoogleMapsCustomersFilters() {
        this.setBinder(new Binder<>());
    }

    public String getMobilenumberFilter() {
        return mobilenumberFilter;
    }

    public void setMobilenumberFilter(String mobilenumberFilter) {
        this.mobilenumberFilter = mobilenumberFilter;
    }

    public MWCustomer getMwCustomerFilter() {
        return mwCustomerFilter;
    }

    public void setMwCustomerFilter(MWCustomer mwCustomerFilter) {
        this.mwCustomerFilter = mwCustomerFilter;
    }

    public EnumCaptions.YesNoBooleanEnum getIsOnlineFilter() {
        return isOnlineFilter;
    }

    public void setIsOnlineFilter(EnumCaptions.YesNoBooleanEnum isOnlineFilter) {
        this.isOnlineFilter = isOnlineFilter;
    }

    public CMSKycStatus getKycStatusFilter() {
        return kycStatusFilter;
    }

    public void setKycStatusFilter(CMSKycStatus kycStatusFilter) {
        this.kycStatusFilter = kycStatusFilter;
    }

    public EnumCaptions.YesNoBooleanEnum getCheckFirstTimeLoginLocationFilter() {
        return checkFirstTimeLoginLocationFilter;
    }

    public void setCheckFirstTimeLoginLocationFilter(EnumCaptions.YesNoBooleanEnum checkFirstTimeLoginLocationFilter) {
        this.checkFirstTimeLoginLocationFilter = checkFirstTimeLoginLocationFilter;
    }

    @Override
    public String toString() {
        return "GoogleMapsCustomersFilters{" +
                "mobileNumberFilter=" + mobilenumberFilter +
                ", customerFilter=" + mwCustomerFilter +
                ", kycStatusFilter=" + kycStatusFilter +
                ", isOnlineFilter=" + isOnlineFilter +
                ", isFirstTimeLoginLocationFilter=" + checkFirstTimeLoginLocationFilter +
                '}';
    }


    public Binder<GoogleMapsCustomersFilters> getBinder() {
        return binder;
    }

    public void setBinder(Binder<GoogleMapsCustomersFilters> binder) {
        this.binder = binder;
    }
}
