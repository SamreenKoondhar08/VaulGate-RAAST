package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
import com.vaadin.flow.data.provider.DataProvider;

import java.util.List;
import java.util.Optional;

public class ChannelUIDataProvider {
    private ChannelUIImplementation channelUIImplementation;
    private DataProvider<ChannelUI, String> dataProvider;

    public ChannelUIDataProvider(ChannelUIImplementation channelUIImplementation) {
        this.channelUIImplementation = channelUIImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<String> filter = query.getFilter();
                            return this.channelUIImplementation.findAllChannelUI(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.channelUIImplementation.countAll(
                                    query.getFilter().map(f -> f).orElse(null)
                            );
                        });
    }

    public DataProvider<ChannelUI, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<ChannelUI, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
