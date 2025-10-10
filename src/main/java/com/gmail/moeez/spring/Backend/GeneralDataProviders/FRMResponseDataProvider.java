package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.Fraud.FRMResponse;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.FRMResponseImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class FRMResponseDataProvider {
    private FRMResponseImplementation frmResponseImplementation;
    private DataProvider<FRMResponse, String> dataProvider;

    public FRMResponseDataProvider(FRMResponseImplementation frmResponseImplementation) {
        this.frmResponseImplementation = frmResponseImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.frmResponseImplementation.findAllFRMResponse(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.frmResponseImplementation.countAllFRMResponseInIntegers(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<FRMResponse, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<FRMResponse, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
