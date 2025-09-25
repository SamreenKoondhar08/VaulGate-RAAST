package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.SwitchMessageFields;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchMessageFieldsImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionCodeImplementation;
import com.vaadin.flow.data.provider.DataProvider;

/**
 * Created by Dawood on 4/2/2020.
 */
public class SwitchMessageFieldsDataProvider {
    private SwitchMessageFieldsImplementation switchMessageFieldsImplementation;
    private DataProvider<SwitchMessageFields, String> dataProvider;

    public SwitchMessageFieldsDataProvider(SwitchMessageFieldsImplementation switchMessageFieldsImplementation) {
        this.switchMessageFieldsImplementation = switchMessageFieldsImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.switchMessageFieldsImplementation.findAllSwitchMessageFields(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.switchMessageFieldsImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<SwitchMessageFields, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<SwitchMessageFields, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
