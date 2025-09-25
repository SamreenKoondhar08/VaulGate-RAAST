package com.gmail.moeez.spring.Backend.GeneralDataProviders.MRMMerchants;

import com.gmail.moeez.spring.Backend.Models.Merchants.MRMMerchant;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants.MRMMerchantImplementation;
import com.vaadin.flow.data.provider.DataProvider;

/**
 * Created by Dawood on 3/9/2020.
 */
public class MerchantsDataProvider {
    private MRMMerchantImplementation merchantImplementation;
    private DataProvider<MRMMerchant, String> dataProvider;

    public MerchantsDataProvider(MRMMerchantImplementation mrmMerchantImplementation,String type) {
        this.merchantImplementation = mrmMerchantImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.merchantImplementation.findAllMerchants(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null),
                                    type
                            ).stream();
                        },

                        query -> {
                            return this.merchantImplementation.countAllMerchants(query.getFilter().map(f -> f).orElse(null),
                                    type
                            );
                        });
    }

    public DataProvider<MRMMerchant, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<MRMMerchant, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
