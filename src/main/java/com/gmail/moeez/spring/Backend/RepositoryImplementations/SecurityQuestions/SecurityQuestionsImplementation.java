package com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityQuestions;

import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.SecurityQuestions;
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
public class SecurityQuestionsImplementation {
    @Autowired
    private SecurityQuestionsRepository securityQuestionsRepository;

    public SecurityQuestionsImplementation() {
    }

    public SecurityQuestionsImplementation(SecurityQuestionsRepository securityQuestionsRepository) {
        this.securityQuestionsRepository = securityQuestionsRepository;
    }

    public List<SecurityQuestions> findByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("question") String question,
            @Param("frQuestion") String frQuestion
    ){
        return this.securityQuestionsRepository.findByFilterCriteria(question, frQuestion, new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(@Param("question") String question, @Param("frQuestion") String frQuestion){
        return this.securityQuestionsRepository.countFindByFilterCriteria(question, frQuestion);
    }


    /**
     * For Dropdowns
     */
    public List<SecurityQuestions> findAllSecurityQuestions(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("question") String question,
            @Param("frQuestion") String frQuestion
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.securityQuestionsRepository.findAllSecurityQuestions(question, frQuestion, pageable);
    }

    public Integer countAllBy(@Param("question") String question, @Param("frQuestion") String frQuestion){
        return this.securityQuestionsRepository.countAllBy(question, frQuestion);
    }
}
