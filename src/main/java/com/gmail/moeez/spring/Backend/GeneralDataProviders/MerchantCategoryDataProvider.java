package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.Merchants.MerchantCategory;
import com.gmail.moeez.spring.Backend.Models.contact.State;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants.MerchantCategoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.StateImplementation;
import com.vaadin.flow.data.provider.DataProvider;

/**
 * Created by Dawood on 3/9/2020.
 */
public class MerchantCategoryDataProvider {
    private MerchantCategoryImplementation merchantCategoryImplementation;
    private DataProvider<MerchantCategory, String> dataProvider;

    public MerchantCategoryDataProvider(MerchantCategoryImplementation merchantCategoryImplementation) {
        this.merchantCategoryImplementation = merchantCategoryImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.merchantCategoryImplementation.findAllMerchantCategories(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.merchantCategoryImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }


    public DataProvider<MerchantCategory, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<MerchantCategory, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}




