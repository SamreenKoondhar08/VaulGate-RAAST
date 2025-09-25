package com.gmail.moeez.spring.Backend.RepositoryImplementations.SettingRepos;

import com.gmail.moeez.spring.Backend.Models.Emails.EmailsConfig;
import com.gmail.moeez.spring.Backend.Models.SettingModels.EmailsSetting;
import com.gmail.moeez.spring.Backend.Repositories.SettingRepos.EmailsSettingRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;

@Service
public class EmailsSettingImplementation {

    @Autowired
    private EmailsSettingRepository repo;

    public EmailsSettingImplementation(EmailsSettingRepository r) {
        this.repo = r;
    }

    public List<EmailsSetting> findAllEmailsSettings(@Param("offset") Integer offset,
                                                   @Param("limit")Integer limit,
                                                   @Param("sortOrders") List<GridSortFields> collect,
                                                   @Param("customerType")String customerType) {

        System.out.println(" Printing parametters: cuystomer Type is: " + customerType);

        return this.repo.findAllEmailsSettings(customerType,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(collect))));
    }

    public Integer countAll(@Param("customerType")String customerType) {
        return repo.countAll(customerType);
    }

    public void save(EmailsSetting emailss) {
        repo.save(emailss);
    }


    // todo  EmailsSettingImplementaion
}
