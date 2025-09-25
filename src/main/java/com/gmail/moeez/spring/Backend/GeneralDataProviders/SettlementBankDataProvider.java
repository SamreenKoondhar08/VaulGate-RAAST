package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.Merchants.MRMSettlementBank;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.MRMSettlementBank.MRMSettlementBankImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionCodeImplementation;
import com.vaadin.flow.data.provider.DataProvider;

/**
 * Created by Dawood on 3/6/2020.
 */
public class SettlementBankDataProvider {

    private MRMSettlementBankImplementation mrmSettlementBankImplementation;
    private DataProvider<MRMSettlementBank, String> dataProvider;

    public SettlementBankDataProvider(MRMSettlementBankImplementation mrmSettlementBankImplementation) {
        this.mrmSettlementBankImplementation = mrmSettlementBankImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.mrmSettlementBankImplementation.findAllMRMSettlementBank(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.mrmSettlementBankImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<MRMSettlementBank, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<MRMSettlementBank, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
