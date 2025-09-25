package com.gmail.moeez.spring.ui.views.EmailsConfig;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

/**
 * Created by Hritik on 13/06/2023.
 */

public class EmailsConfigFilter {
    private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;
    private String englishSubjectFilter = null;
    private String frenchSubjectFilter = null;
    private String destinationEnglishFilter = null;
    private String destinationFrenchFilter = null;
    private String categoryFilter = null;

    public Binder<EmailsConfigFilter> binder = null;

    public EmailsConfigFilter() {
        this.binder = new Binder<>();
    }

    public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
        return customerTypeEnumFilter;
    }

    public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
        this.customerTypeEnumFilter = customerTypeEnumFilter;
    }

    public String getEnglishSubjectFilter() {
        return englishSubjectFilter;
    }

    public void setEnglishSubjectFilter(String englishSubjectFilter) {
        this.englishSubjectFilter = englishSubjectFilter;
    }

    public String getFrenchSubjectFilter() {
        return frenchSubjectFilter;
    }

    public void setFrenchSubjectFilter(String frenchSubjectFilter) {
        this.frenchSubjectFilter = frenchSubjectFilter;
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

    public String getCategoryFilter() {
        return categoryFilter;
    }

    public void setCategoryFilter(String categoryFilter) {
        this.categoryFilter = categoryFilter;
    }

    public Binder<EmailsConfigFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<EmailsConfigFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "EmailsConfigFilter{" +
                "customerType=" + customerTypeEnumFilter +
                ", englishSubject='" + englishSubjectFilter + '\'' +
                ", frenchSubject='" + frenchSubjectFilter + '\'' +
                ", destinationEnglishSubject='" + destinationEnglishFilter + '\'' +
                ", destinationFrenchSubject='" + destinationFrenchFilter + '\'' +
                '}';
    }
}
