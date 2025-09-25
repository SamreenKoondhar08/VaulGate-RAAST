package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMICustomer;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSEMICustomerImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class CMSEMICustomerDataProvider {
    private CMSEMICustomerImplementation cmsemiCustomerImplementation;
    private DataProvider<CMSEMICustomer, String> dataProvider;

    public CMSEMICustomerDataProvider(CMSEMICustomerImplementation cmsemiCustomerImplementation) {
        this.cmsemiCustomerImplementation = cmsemiCustomerImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.cmsemiCustomerImplementation.findAllCMSEMICustomer(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.cmsemiCustomerImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<CMSEMICustomer, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<CMSEMICustomer, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
