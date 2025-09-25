package com.gmail.moeez.spring.ui.views.AdvertisementConfig;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Dawood on 4/3/2020.
 */
public class AdvertisementConfigFilter {
    private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;

    public Binder<AdvertisementConfigFilter> binder = null;

    public AdvertisementConfigFilter() {
        this.binder = new Binder<>();
    }

    public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
        return customerTypeEnumFilter;
    }

    public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public Binder<AdvertisementConfigFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<AdvertisementConfigFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "AdvertisementConfigFilter{" +
                "customerType=" + customerTypeEnumFilter +
                '}';
    }

}
