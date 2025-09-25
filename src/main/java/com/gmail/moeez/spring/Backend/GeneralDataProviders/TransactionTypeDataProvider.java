package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionCodeImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class TransactionTypeDataProvider {
    private TransactionCodeImplementation transactionCodeImplementation;
    private DataProvider<TransactionCode, String> dataProvider;

    public TransactionTypeDataProvider(TransactionCodeImplementation transactionCodeImplementation) {
        this.transactionCodeImplementation = transactionCodeImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.transactionCodeImplementation.findAllTransactionType(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.transactionCodeImplementation.countAllTransactionType(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<TransactionCode, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<TransactionCode, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
