package com.gmail.moeez.spring.ui.views.NotificationsConfig;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Dawood on 4/1/2020.
 */
public class NotificationsConfigFilter {
    private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;

    public Binder<NotificationsConfigFilter> binder = null;

    public NotificationsConfigFilter() {
        this.binder = new Binder<>();
    }

    public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
        return customerTypeEnumFilter;
    }

    public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public Binder<NotificationsConfigFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<NotificationsConfigFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "NotificationsConfigFilter{" +
                "customerType=" + customerTypeEnumFilter +
                '}';
    }

}
