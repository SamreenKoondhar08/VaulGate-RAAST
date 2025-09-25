package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog.TransactionLogImplementation;
import com.vaadin.flow.data.provider.DataProvider;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionLogDataProvider {
    private TransactionLogImplementation transactionLogImplementation;
    private DataProvider<TransactionLog, String> dataProvider;

    public TransactionLogDataProvider(TransactionLogImplementation transactionLogImplementation){
        this.transactionLogImplementation = transactionLogImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.transactionLogImplementation.findAllTransactionLog(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.transactionLogImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<TransactionLog, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<TransactionLog, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
