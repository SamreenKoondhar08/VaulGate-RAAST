package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class MWCustomerDataProvider {
    private MWCustomerImplementation mwCustomerImplementation;
    private DataProvider<MWCustomer, String> dataProvider;

    public MWCustomerDataProvider(MWCustomerImplementation mwCustomerImplementation) {
        this.mwCustomerImplementation = mwCustomerImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.mwCustomerImplementation.findAllMWCustomer(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.mwCustomerImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<MWCustomer, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<MWCustomer, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
