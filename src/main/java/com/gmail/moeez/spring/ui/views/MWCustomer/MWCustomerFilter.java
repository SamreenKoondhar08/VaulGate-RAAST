package com.gmail.moeez.spring.ui.views.MWCustomer;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

public class MWCustomerFilter {
    private String customerIdFilter = null;
    private String firstNameFilter = null;
    private String lastNameFilter = null;
    private String cnicFilter = null;
    private String mobileNumberFilter = null;
    private EnumCaptions.CMSCustomerStatus cmsCustomerStatusFilter = null;
    private EnumCaptions.YesNoEnum isMigrateActive = null;
    private EnumCaptions.YesNoEnum isMigrated = null;
    private EnumCaptions.YesNoEnum firstLogin = null;

    private EnumCaptions.CustomerType customerType = null;
    private EnumCaptions.YesNoEnum hasWallet = null;
    private EnumCaptions.YesNoEnum migrateBalanceEnabled = null;

    public Binder<MWCustomerFilter> binder;

    public MWCustomerFilter() {
        this.binder = new Binder<>();
    }

    public MWCustomerFilter(String customerIdFilter, String firstNameFilter, String lastNameFilter, String cnicFilter, String passportFilter, String drivingLicenseFilter, String EmailIdFilter, String mobileNumberFilter, String tranTimeToFilter, String transmissionFromDateTime, String transmissionToDateTime) {
        this.customerIdFilter = customerIdFilter;
        this.firstNameFilter = firstNameFilter;
        this.lastNameFilter = lastNameFilter;
        this.cnicFilter = cnicFilter;
        this.mobileNumberFilter = mobileNumberFilter;
    }

    public MWCustomerFilter(String customerIdFilter, String firstNameFilter, String lastNameFilter, String cnicFilter, String mobileNumberFilter, EnumCaptions.CMSCustomerStatus cmsCustomerStatusFilter, EnumCaptions.YesNoEnum isMigrateActive, EnumCaptions.YesNoEnum isMigrated, EnumCaptions.YesNoEnum firstLogin) {
        this.customerIdFilter = customerIdFilter;
        this.firstNameFilter = firstNameFilter;
        this.lastNameFilter = lastNameFilter;
        this.cnicFilter = cnicFilter;
        this.mobileNumberFilter = mobileNumberFilter;
        this.cmsCustomerStatusFilter = cmsCustomerStatusFilter;
        this.isMigrateActive = isMigrateActive;
        this.isMigrated = isMigrated;
        this.firstLogin = firstLogin;
        this.binder = new Binder<>();
    }

    public MWCustomerFilter(String customerIdFilter, String firstNameFilter, String lastNameFilter, String cnicFilter, String mobileNumberFilter, EnumCaptions.CMSCustomerStatus cmsCustomerStatusFilter, EnumCaptions.YesNoEnum isMigrateActive, EnumCaptions.YesNoEnum isMigrated, EnumCaptions.YesNoEnum firstLogin, EnumCaptions.CustomerType customerType, EnumCaptions.YesNoEnum hasWallet, EnumCaptions.YesNoEnum migrateBalanceEnabled) {
        this.customerIdFilter = customerIdFilter;
        this.firstNameFilter = firstNameFilter;
        this.lastNameFilter = lastNameFilter;
        this.cnicFilter = cnicFilter;
        this.mobileNumberFilter = mobileNumberFilter;
        this.cmsCustomerStatusFilter = cmsCustomerStatusFilter;
        this.isMigrateActive = isMigrateActive;
        this.isMigrated = isMigrated;
        this.firstLogin = firstLogin;
        this.customerType = customerType;
        this.hasWallet = hasWallet;
        this.migrateBalanceEnabled = migrateBalanceEnabled;
        this.binder = new Binder<>();
    }
    public MWCustomerFilter(String CustomerIdFilter){
        this.customerIdFilter = customerIdFilter;
        this.binder = new Binder<>();

    }

    public String getCustomerIdFilter() {
        return customerIdFilter;
    }

    public void setCustomerIdFilter(String customerIdFilter) {
        this.customerIdFilter = customerIdFilter;
    }

    public String getFirstNameFilter() {
        return firstNameFilter;
    }

    public void setFirstNameFilter(String firstNameFilter) {
        this.firstNameFilter = firstNameFilter;
    }

    public String getLastNameFilter() {
        return lastNameFilter;
    }

    public void setLastNameFilter(String lastNameFilter) {
        this.lastNameFilter = lastNameFilter;
    }

    public String getCnicFilter() {
        return cnicFilter;
    }

    public void setCnicFilter(String cnicFilter) {
        this.cnicFilter = cnicFilter;
    }

    public String getMobileNumberFilter() {
        return mobileNumberFilter;
    }

    public void setMobileNumberFilter(String mobileNumberFilter) {
        this.mobileNumberFilter = mobileNumberFilter;
    }

    public Binder<MWCustomerFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<MWCustomerFilter> binder) {
        this.binder = binder;
    }
	
	    public EnumCaptions.CMSCustomerStatus getCmsCustomerStatusFilter() {
        return cmsCustomerStatusFilter;    }
		
	public void setCmsCustomerStatusFilter(EnumCaptions.CMSCustomerStatus cmsCustomerStatusFilter) {      this.cmsCustomerStatusFilter = cmsCustomerStatusFilter;}

    public EnumCaptions.YesNoEnum getIsMigrateActive() {
        return isMigrateActive;
    }

    public void setIsMigrateActive(EnumCaptions.YesNoEnum isMigrateActive) {
        this.isMigrateActive = isMigrateActive;
    }

    public EnumCaptions.YesNoEnum getIsMigrated() {
        return isMigrated;
    }

    public void setIsMigrated(EnumCaptions.YesNoEnum isMigrated) {
        this.isMigrated = isMigrated;
    }

    public EnumCaptions.YesNoEnum getFirstLogin() {
        return firstLogin;
    }

    public void setFirstLogin(EnumCaptions.YesNoEnum firstLogin) {
        this.firstLogin = firstLogin;
    }

    public EnumCaptions.CustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(EnumCaptions.CustomerType customerType) {
        this.customerType = customerType;
    }

    public EnumCaptions.YesNoEnum getHasWallet() {
        return hasWallet;
    }

    public void setHasWallet(EnumCaptions.YesNoEnum hasWallet) {
        this.hasWallet = hasWallet;
    }

    public EnumCaptions.YesNoEnum getMigrateBalanceEnabled() {
        return migrateBalanceEnabled;
    }

    public void setMigrateBalanceEnabled(EnumCaptions.YesNoEnum migrateBalanceEnabled) {
        this.migrateBalanceEnabled = migrateBalanceEnabled;
    }

    @Override
    public String toString() {
        return "MWCustomerFilter{" +
                "customerIdFilter='" + customerIdFilter + '\'' +
                ", firstNameFilter='" + firstNameFilter + '\'' +
                ", lastNameFilter='" + lastNameFilter + '\'' +
                ", cnicFilter='" + cnicFilter + '\'' +
                ", mobileNumberFilter='" + mobileNumberFilter + '\'' +
                ", cmsCustomerStatusFilter=" + cmsCustomerStatusFilter +
                ", isMigrateActive=" + isMigrateActive +
                ", isMigrated=" + isMigrated +
                ", firstLogin=" + firstLogin +
                ", customerType=" + customerType +
                ", hasWallet=" + hasWallet +
                ", migrateBalanceEnabled=" + migrateBalanceEnabled +
                '}';
    }

    private String maskValue(String value, int maskNumber){
        return value != null ? value.length() > 5 ? value.substring(0, maskNumber) + "******" : value : "";
    }
}
