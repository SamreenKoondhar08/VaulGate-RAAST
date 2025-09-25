package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.contact.Country;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CountryImplementation;
import com.vaadin.flow.data.provider.DataProvider;

/**
 * Created by Dawood on 3/6/2020.
 */
public class CountryDataProvider {

        private CountryImplementation countryImplementation;
        private DataProvider<Country, String> dataProvider;

        public CountryDataProvider(CountryImplementation countryImplementation) {
            this.countryImplementation = countryImplementation;
            this.dataProvider =
                    DataProvider.fromFilteringCallbacks(
                            query -> {
                                return this.countryImplementation.findAllCountries(
                                        query.getOffset(),
                                        query.getLimit(),
                                        query.getFilter().map(f -> f).orElse(null)
                                ).stream();
                            },

                            query -> {
                                return this.countryImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                            });
        }

        public DataProvider<Country, String> getDataProvider() {
            return dataProvider;
        }

        public void setDataProvider(DataProvider<Country, String> dataProvider) {
            this.dataProvider = dataProvider;
        }
}

