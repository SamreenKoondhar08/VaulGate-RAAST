package com.gmail.moeez.spring.Backend.Repositories.SecurityQuestionsRepository;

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
public interface SecurityQuestionsRepository extends JpaRepository<SecurityQuestions, Long> {

    @Query("select entity from SecurityQuestions entity WHERE (" +
            ":frQuestion is null or entity.frQuestion like concat('%', :frQuestion,'%')" +
            "and :question is null or entity.question like concat('%', :question,'%'))"
    )
    List<SecurityQuestions> findByFilterCriteria(@Param("question") String question, @Param("frQuestion") String frQuestion, Pageable sort);

    @Query("select count(entity) from SecurityQuestions entity WHERE (" +
            ":frQuestion is null or entity.frQuestion like concat('%', :frQuestion,'%')" +
            "and :question is null or entity.question like concat('%', :question,'%'))"
    )
    Integer countFindByFilterCriteria(@Param("question") String question, @Param("frQuestion") String frQuestion);


    ///////////////////////////////////////////////////////////////////////////////////////
    List<SecurityQuestions> findAll();

    @Query("select entity from SecurityQuestions entity WHERE (" +
            ":frQuestion is null or entity.frQuestion like concat('%', :frQuestion,'%')" +
            "and :question is null or entity.question like concat('%', :question,'%'))"
    )
    List<SecurityQuestions> findAllSecurityQuestions(@Param("question") String question, @Param("frQuestion") String frQuestion, Pageable sort);

    @Query("select count(entity) from SecurityQuestions entity WHERE (" +
            ":frQuestion is null or entity.frQuestion like concat('%', :frQuestion,'%')" +
            "and :question is null or entity.question like concat('%', :question,'%'))"
    )
    Integer countAllBy(@Param("question") String question, @Param("frQuestion") String frQuestion);

}
