package com.gmail.moeez.spring.Backend.RepositoryImplementations.Emails;

import com.gmail.moeez.spring.Backend.Models.Emails.EmailsConfig;
import com.gmail.moeez.spring.Backend.Repositories.EmailsRepository.EmailsConfigRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Hritik on 13/06/2023.
 */

@Service
public class EmailsConfigImplementaion {

    @Autowired
    private EmailsConfigRepository emailsConfigRepository;

    public EmailsConfigImplementaion(EmailsConfigRepository emailsConfigRepository) {
        this.emailsConfigRepository = emailsConfigRepository;
    }

    public List<EmailsConfig> findAllEmailsConfig(){
        return this.emailsConfigRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    public List<EmailsConfig> findAllEmailsConfig(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
            //@Param("customerType")String customerType,
            @Param("englishSubject")String englishSubject,
            @Param("frenchSubject")String frenchSubject,
            @Param("destinationEnglishSubject")String destinationEnglishSubject,
            @Param("destinationFrenchSubject")String destinationFrenchSubject,
            @Param("category")String category)
    {
        return this.emailsConfigRepository.findAllEmailsConfig(englishSubject, frenchSubject,
                destinationEnglishSubject, destinationFrenchSubject, category,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(//@Param("customerType")String customerType,
                            @Param("englishSubject")String englishSubject,
                            @Param("frenchSubject")String frenchSubject,
                            @Param("destinationEnglishSubject")String destinationEnglishSubject,
                            @Param("destinationFrenchSubject")String destinationFrenchSubject,
                            @Param("category")String category)
    {
        return this.emailsConfigRepository.countAllBy(englishSubject,frenchSubject,destinationEnglishSubject,destinationFrenchSubject,category);
    }

    public EmailsConfig save(EmailsConfig emailsConfig)
    {
        return this.emailsConfigRepository.save(emailsConfig);
    }


}
