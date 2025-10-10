package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.gmail.moeez.spring.Backend.Models.Fraud.FieldInfo;

import java.util.List;

public interface FieldInfoRepository extends JpaRepository<FieldInfo, Long> {

    @Query("select switchRespCodes from FieldInfo switchRespCodes " +
            " where (:fieldIdOrName is null or lower(switchRespCodes.fieldName) like lower(concat('%', :fieldIdOrName, '%'))" +
            "or switchRespCodes.fieldID = :fieldIdOrName " +
            ")"
    )
    List<FieldInfo> findAllFieldInfo(@Param("fieldIdOrName") String fieldIdOrName, Pageable pageable);

    @Query("select count(switchRespCodes) from FieldInfo switchRespCodes " +
            " where (:fieldIdOrName is null or lower(switchRespCodes.fieldName) like lower(concat('%', :fieldIdOrName, '%'))" +
            "or switchRespCodes.fieldID = :fieldIdOrName " +
            ")"
    )
    Integer countAllBy(@Param("fieldIdOrName") String fieldIdOrName);


}
