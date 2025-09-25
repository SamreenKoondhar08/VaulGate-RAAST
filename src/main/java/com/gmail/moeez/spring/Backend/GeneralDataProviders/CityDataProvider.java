package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.contact.City;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CityImplementation;
import com.vaadin.flow.data.provider.DataProvider;

/**
 * Created by Dawood on 3/6/2020.
 */
public class CityDataProvider {
//
    private CityImplementation cityImplementation;
    private DataProvider<City, String> dataProvider;

    public CityDataProvider(CityImplementation cityImplementation,long state) {
        this.cityImplementation = cityImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.cityImplementation.findAllCities(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null),
                                    state
                            ).stream();
                        },

                        query -> {
                            return this.cityImplementation.countAll(query.getFilter().map(f -> f).orElse(null),state);
                        });
    }

    public DataProvider<City, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<City, String> dataProvider) {
        this.dataProvider = dataProvider;
    }

}
