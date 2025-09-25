package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMIWallet;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSEMIWalletImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class CMSEMIWalletDataProvider {
    private CMSEMIWalletImplementation cmsemiWalletImplementation;
    private DataProvider<CMSEMIWallet, String> dataProvider;

    public CMSEMIWalletDataProvider(CMSEMIWalletImplementation cmsemiWalletImplementation) {
        this.cmsemiWalletImplementation = cmsemiWalletImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.cmsemiWalletImplementation.findAllCMSEMIWallet(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.cmsemiWalletImplementation.countAll(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<CMSEMIWallet, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<CMSEMIWallet, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
