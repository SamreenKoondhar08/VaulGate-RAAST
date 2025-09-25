package com.gmail.moeez.spring.Backend.GeneralDataProviders;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Repositories.UserRepository;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.vaadin.flow.data.provider.DataProvider;

public class UserDataProvider {
    private UserRepositoryImplementation userRepositoryImplementation;
    private DataProvider<User, String> dataProvider;

    public UserDataProvider(UserRepositoryImplementation userRepositoryImplementation) {
        this.userRepositoryImplementation = userRepositoryImplementation;
        this.dataProvider =
                DataProvider.fromFilteringCallbacks(
                        query -> {
                            return this.userRepositoryImplementation.findAllUser(
                                    query.getOffset(),
                                    query.getLimit(),
                                    query.getFilter().map(f -> f).orElse(null)
                            ).stream();
                        },

                        query -> {
                            return this.userRepositoryImplementation.countAllInIntegers(query.getFilter().map(f -> f).orElse(null));
                        });
    }

    public DataProvider<User, String> getDataProvider() {
        return dataProvider;
    }

    public void setDataProvider(DataProvider<User, String> dataProvider) {
        this.dataProvider = dataProvider;
    }
}
