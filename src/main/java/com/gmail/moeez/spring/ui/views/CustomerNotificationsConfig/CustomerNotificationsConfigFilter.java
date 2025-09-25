package com.gmail.moeez.spring.ui.views.CustomerNotificationsConfig;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Dawood on 4/2/2020.
 */
public class CustomerNotificationsConfigFilter {
    private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;
    private String englishTitleFilter = null;
    private String frenchTitleFilter = null;
    private String destinationEnglishFilter = null;
    private String destinationFrenchFilter = null;
    private String categoryFilter = null;


    public Binder<CustomerNotificationsConfigFilter> binder = null;

    public CustomerNotificationsConfigFilter() {
        this.binder = new Binder<>();
    }

    public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
        return customerTypeEnumFilter;
    }

    public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public String getEnglishTitleFilter() {
        return englishTitleFilter;
    }

    public void setEnglishTitleFilter(String englishTitleFilter) {
        this.englishTitleFilter = englishTitleFilter;
    }

    public String getFrenchTitleFilter() {
        return frenchTitleFilter;
    }

    public void setFrenchTitleFilter(String frenchTitleFilter) {
        this.frenchTitleFilter = frenchTitleFilter;
    }

    public String getDestinationEnglishFilter() {
        return destinationEnglishFilter;
    }

    public void setDestinationEnglishFilter(String destinationEnglishFilter) {
        this.destinationEnglishFilter = destinationEnglishFilter;
    }

    public String getDestinationFrenchFilter() {
        return destinationFrenchFilter;
    }

    public void setDestinationFrenchFilter(String destinationFrenchFilter) {
        this.destinationFrenchFilter = destinationFrenchFilter;
    }

    public Binder<CustomerNotificationsConfigFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<CustomerNotificationsConfigFilter> binder) {
        this.binder = binder;
    }


    @Override
    public String toString() {
        return "CustomerNotificationsConfigFilter{" +
                "customerType=" + customerTypeEnumFilter +
                ", englishTitle=" + englishTitleFilter +
                ", frenchTitle=" + frenchTitleFilter +
                ", destinationEnglishTitle=" + destinationEnglishFilter +
                ", destinationFrenchTitle=" + destinationFrenchFilter +
                '}';
    }

    public String getCategoryFilter() {
        return categoryFilter;
    }

    public void setCategoryFilter(String categoryFilter) {
        this.categoryFilter = categoryFilter;
    }
}
