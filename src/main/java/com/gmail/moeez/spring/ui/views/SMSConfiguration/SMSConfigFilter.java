package com.gmail.moeez.spring.ui.views.SMSConfiguration;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Dawood on 4/2/2020.
 */
public class SMSConfigFilter {
    private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;
    private String englishMessageFilter = null;
    private String frenchMessageFilter = null;
    private String destinationEnglishMessageFilter = null;
    private String destinationFrenchMessageFilter = null;
    private String categoryFilter = null;

    public Binder<SMSConfigFilter> binder = null;

    public SMSConfigFilter() {
        this.binder = new Binder<>();
    }

    public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
        return customerTypeEnumFilter;
    }

    public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public String getEnglishMessageFilter() {
        return englishMessageFilter;
    }

    public void setEnglishMessageFilter(String englishMessageFilter) {
        this.englishMessageFilter = englishMessageFilter;
    }

    public String getFrenchMessageFilter() {
        return frenchMessageFilter;
    }

    public void setFrenchMessageFilter(String frenchMessageFilter) {
        this.frenchMessageFilter = frenchMessageFilter;
    }

    public String getDestinationEnglishMessageFilter() {
        return destinationEnglishMessageFilter;
    }

    public void setDestinationEnglishMessageFilter(String destinationEnglishMessageFilter) {
        this.destinationEnglishMessageFilter = destinationEnglishMessageFilter;
    }

    public String getDestinationFrenchMessageFilter() {
        return destinationFrenchMessageFilter;
    }

    public void setDestinationFrenchMessageFilter(String destinationFrenchMessageFilter) {
        this.destinationFrenchMessageFilter = destinationFrenchMessageFilter;
    }

    public Binder<SMSConfigFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<SMSConfigFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "SMSConfigFilter{" +
                ", englishMessage=" + englishMessageFilter +
                ", frenchMessage=" + frenchMessageFilter +
                ", destinationEnglishMessage=" + destinationEnglishMessageFilter +
                ", destinationFrenchMessage=" + destinationFrenchMessageFilter +
                ", customerType=" + customerTypeEnumFilter +
                '}';
    }

    public String getCategoryFilter() {
        return categoryFilter;
    }

    public void setCategoryFilter(String categoryFilter) {
        this.categoryFilter = categoryFilter;
    }
}
