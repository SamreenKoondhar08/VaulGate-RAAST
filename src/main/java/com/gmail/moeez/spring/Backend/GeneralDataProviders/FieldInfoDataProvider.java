package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.RepositoryImplementations.FieldInfoImplementation;
import com.vaadin.flow.data.provider.DataProvider;
import com.gmail.moeez.spring.Backend.Models.Fraud.FieldInfo;

public class FieldInfoDataProvider {
    private FieldInfoImplementation fieldInfoImplementation;
    private DataProvider<FieldInfo, String> dataProvider;

    public FieldInfoDataProvider(FieldInfoImplementation fieldInfoImplementation) {
        this.fieldInfoImplementation = fieldInfoImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.fieldInfoImplementation.findAllFieldInfo(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.fieldInfoImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<FieldInfo, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<FieldInfo, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
