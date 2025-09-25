package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.vaadin.flow.data.provider.DataProvider;

import java.util.Optional;

public class RoleDataProvider {
    private RoleRepositoryImplementation roleRepositoryImplementation;
    private DataProvider<Role, String> dataProvider;

    public RoleDataProvider(RoleRepositoryImplementation roleRepositoryImplementation) {
        this.roleRepositoryImplementation = roleRepositoryImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<String> filter = query.getFilter();
                            return this.roleRepositoryImplementation.findAllEnabledRoles(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.roleRepositoryImplementation.countAllEnabledRoles(
                                    query.getFilter().map(f -> f).orElse(null)
                            );
                        });
    }

    public DataProvider<Role, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<Role, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
