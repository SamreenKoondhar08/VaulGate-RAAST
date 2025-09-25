package com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityQuestions;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.CustomerSecurityQuestions;
import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.SecurityQuestions;
import com.gmail.moeez.spring.Backend.Repositories.SecurityQuestionsRepository.CustomerSecurityQuestionsRepository;
import com.gmail.moeez.spring.Backend.Repositories.SecurityQuestionsRepository.SecurityQuestionsRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerSecurityQuestionsImplementation {
    @Autowired
    private CustomerSecurityQuestionsRepository customerSecurityQuestionsRepository;

    public CustomerSecurityQuestionsImplementation() {
    }

    public CustomerSecurityQuestionsImplementation(CustomerSecurityQuestionsRepository customerSecurityQuestionsRepository) {
        this.customerSecurityQuestionsRepository = customerSecurityQuestionsRepository;
    }

    public List<CustomerSecurityQuestions> findByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("mwCustomer") MWCustomer mwCustomer
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.customerSecurityQuestionsRepository.findByFilterCriteria(mwCustomer, new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(@Param("mwCustomer") MWCustomer mwCustomer){
        return this.customerSecurityQuestionsRepository.countByFilterCriteria(mwCustomer);
    }

}
