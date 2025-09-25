package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SwitchRespCodesImplementation;
import com.vaadin.flow.data.provider.DataProvider;

import java.time.LocalDateTime;

public class SwitchRespCodesDataProvider {
    private SwitchRespCodesImplementation switchRespCodesImplementation;
    private DataProvider<SwitchRespCodes, String> dataProvider;

    public SwitchRespCodesDataProvider(SwitchRespCodesImplementation switchRespCodesImplementation) {
        this.switchRespCodesImplementation = switchRespCodesImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.switchRespCodesImplementation.findAllSwitchRespCodes(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.switchRespCodesImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<SwitchRespCodes, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<SwitchRespCodes, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
