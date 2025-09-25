package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.Biller.BillerConfiguration;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Biller.BillerConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
import com.vaadin.flow.data.provider.DataProvider;

import java.util.Optional;

/**
 * Created by Dawood on 3/19/2020.
 */
public class BillerConfigDataProvider {

    private BillerConfigImplementation billerConfigImplementation;
    private DataProvider<BillerConfiguration, String> dataProvider;

    public BillerConfigDataProvider(BillerConfigImplementation billerConfigImplementation) {
        this.billerConfigImplementation = billerConfigImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<String> filter = query.getFilter();
                            return this.billerConfigImplementation.findAllBillerConfiguration(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.billerConfigImplementation.countAll(
                                    query.getFilter().map(f -> f).orElse(null)
                            );
                        });
    }

    public DataProvider<BillerConfiguration, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<BillerConfiguration, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
