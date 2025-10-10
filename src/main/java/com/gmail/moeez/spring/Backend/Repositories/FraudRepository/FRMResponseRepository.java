package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.Fraud.FRMResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface FRMResponseRepository extends JpaRepository<FRMResponse, Long> {

    @Query("select entity from FRMResponse entity " +
            " where (:codeOrDescription is null or lower(entity.code) like lower(concat('%', :codeOrDescription, '%'))" +
            "or (:codeOrDescription is null or lower(entity.description) like lower(concat('%', :codeOrDescription, '%')))" +
            ")"
    )
    List<FRMResponse> findAllFRMResponse(@Param("codeOrDescription") String codeOrDescription, Pageable pageable);


    @Query("select count(entity) from FRMResponse entity " +
            " where (:codeOrDescription is null or lower(entity.code) like lower(concat('%', :codeOrDescription, '%'))" +
            "or (:codeOrDescription is null or lower(entity.description) like lower(concat('%', :codeOrDescription, '%')))" +
            ")"
    )
    Integer countAllBy(@Param("codeOrDescription") String codeOrDescription);
}
