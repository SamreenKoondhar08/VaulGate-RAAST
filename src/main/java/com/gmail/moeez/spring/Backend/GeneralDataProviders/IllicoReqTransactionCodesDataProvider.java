package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.IllicoRequestTransactionCodes;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.IllicoReqTransactionCodeImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class IllicoReqTransactionCodesDataProvider {
    private IllicoReqTransactionCodeImplementation illicoReqTransactionCodeImplementation;
    private DataProvider<IllicoRequestTransactionCodes, String> dataProvider;

    public IllicoReqTransactionCodesDataProvider(IllicoReqTransactionCodeImplementation illicoReqTransactionCodeImplementation) {
        this.illicoReqTransactionCodeImplementation = illicoReqTransactionCodeImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.illicoReqTransactionCodeImplementation.findAllTransactionCode(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.illicoReqTransactionCodeImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<IllicoRequestTransactionCodes, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<IllicoRequestTransactionCodes, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
