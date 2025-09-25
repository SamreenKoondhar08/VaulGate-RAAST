package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSKycStatus;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSKycStatusImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class CMSKYCStatusDataProvider {
    private CMSKycStatusImplementation cmsKycStatusImplementation;
    private DataProvider<CMSKycStatus, String> dataProvider;

    public CMSKYCStatusDataProvider(CMSKycStatusImplementation cmsKycStatusImplementation) {
        this.cmsKycStatusImplementation = cmsKycStatusImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.cmsKycStatusImplementation.findAllCMSKycStatusByFilter(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.cmsKycStatusImplementation.countAllCMSKycStatusByFilter(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<CMSKycStatus, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<CMSKycStatus, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
