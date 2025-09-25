package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class CMSCustomerDataProvider {
    private CMSCustomerImplementation cmsCustomerImplementation;
    private DataProvider<CMSCustomer, String> dataProvider;

//    public CMSCustomerDataProvider(CMSCustomerImplementation cmsCustomerImplementation) {
//        this.cmsCustomerImplementation = cmsCustomerImplementation;
//        this.dataProvider =
//                DataProvider.fromCallbacks(
//                        query -> {
//                            return this.cmsCustomerImplementation.findAllCMSCustomer(
//                                    query.getOffset(),
//                                    query.getLimit()
//                            ).stream();
//                        },
//
//                        query -> {
//                            return this.cmsCustomerImplementation.countAll();
//                        });
//    }

    public CMSCustomerDataProvider(CMSCustomerImplementation cmsCustomerImplementation) {
        this.cmsCustomerImplementation = cmsCustomerImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.cmsCustomerImplementation.findAllCMSCustomer(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.cmsCustomerImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<CMSCustomer, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<CMSCustomer, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
