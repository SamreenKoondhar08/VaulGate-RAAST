package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelParams;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Channel.ChannelParamsImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.SortDirection;

import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by Dawood on 3/3/2020.
 */
public class ChannelParamsDataProvider {
    private ChannelParamsImplementation channelParamsImplementation;
    private DataProvider<ChannelParams, String> dataProvider;

    public ChannelParamsDataProvider(ChannelParamsImplementation channelParamsImplementation) {
        this.channelParamsImplementation = channelParamsImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<String> filter = query.getFilter();
                            return this.channelParamsImplementation.findAllChannelParams(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.channelParamsImplementation.countAllChannelParams(
                                    query.getFilter().map(f -> f).orElse(null)
                            );
                        });
    }

    public DataProvider<ChannelParams, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<ChannelParams, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}

