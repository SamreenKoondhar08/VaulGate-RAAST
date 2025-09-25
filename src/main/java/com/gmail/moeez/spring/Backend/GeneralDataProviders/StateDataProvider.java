package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.contact.State;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.StateImplementation;
import com.vaadin.flow.data.provider.DataProvider;

import java.util.List;
import java.util.Optional;

/**
 * Created by Dawood on 3/6/2020.
 */
public class StateDataProvider {
//
    private StateImplementation stateImplementation;
    private DataProvider<State, String> dataProvider;

    public StateDataProvider(StateImplementation StateImplementation,long country) {
        this.stateImplementation = StateImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.stateImplementation.findAllStates(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null),
                                    country
                            ).stream();
                        },

                        query -> {
                            return this.stateImplementation.countAll(query.getFilter().map(f -> f).orElse(null),country);
                        });
    }


    public DataProvider<State, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<State, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}



