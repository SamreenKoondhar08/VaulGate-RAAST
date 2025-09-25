package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSProductImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class CMSProductDataProvider {
    private CMSProductImplementation cmsCustomerImplementation;
    private DataProvider<CMSProduct, String> dataProvider;

    public CMSProductDataProvider(CMSProductImplementation cmsCustomerImplementation) {
        this.cmsCustomerImplementation = cmsCustomerImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.cmsCustomerImplementation.findAllCMSProduct(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.cmsCustomerImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<CMSProduct, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<CMSProduct, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
