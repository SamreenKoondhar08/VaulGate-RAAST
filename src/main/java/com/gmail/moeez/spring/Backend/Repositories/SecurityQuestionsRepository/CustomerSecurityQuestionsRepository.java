package com.gmail.moeez.spring.Backend.Repositories.SecurityQuestionsRepository;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.CustomerSecurityQuestions;
import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.SecurityQuestions;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CustomerSecurityQuestionsRepository extends JpaRepository<CustomerSecurityQuestions, Long> {

    @Query("select entity from CustomerSecurityQuestions entity WHERE (:mwCustomer is null or entity.mwCustomer = :mwCustomer) order by entity.id desc ")
    List<CustomerSecurityQuestions> findByFilterCriteria(@Param("mwCustomer") MWCustomer MWCustomer, Pageable sort);

    @Query("select count(entity) from CustomerSecurityQuestions entity WHERE (:mwCustomer is null or entity.mwCustomer = :mwCustomer) order by entity.id desc ")
    Integer countByFilterCriteria(@Param("mwCustomer") MWCustomer mwCustomer);

    List<CustomerSecurityQuestions> findAll();
}
