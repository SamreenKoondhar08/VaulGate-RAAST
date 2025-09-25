package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class MWIsMigratedActiveCustomerDataProvider {
    private MWCustomerImplementation mwCustomerImplementation;
    private DataProvider<MWCustomer, String> dataProvider;

    public MWIsMigratedActiveCustomerDataProvider(MWCustomerImplementation mwCustomerImplementation) {
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.mwCustomerImplementation.findAllMWCustomerIsMigratedActive(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.mwCustomerImplementation.countAllMWCustomerIsMigratedActive(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<MWCustomer, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<MWCustomer, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
