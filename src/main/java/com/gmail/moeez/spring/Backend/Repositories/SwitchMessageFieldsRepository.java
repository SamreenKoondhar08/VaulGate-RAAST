package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.SwitchMessageFields;
import com.gmail.moeez.spring.Backend.Models.contact.State;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/30/2020.
 */
@Transactional
@Repository
public interface SwitchMessageFieldsRepository extends JpaRepository<SwitchMessageFields, Long> {

    List<SwitchMessageFields> findAll();

    @Query("select entity from SwitchMessageFields entity " +
            "where (:fieldName is null or lower(entity.fieldName) like concat('%', lower(:fieldName), '%') )" +
            " and entity.UIDisplay = '1'"
    )
    List<SwitchMessageFields> findAllSwitchMessageFields(
            @Param("fieldName")String fieldName,
            Pageable pageable);

    @Query("select count(entity) from SwitchMessageFields entity " +
            "where (:fieldName is null or lower(entity.fieldName) like concat('%', lower(:fieldName), '%') )" +
            "and entity.UIDisplay = '1'"
    )
    Integer countAll( @Param("fieldName")String fieldName);

    @Query("select entity from SwitchMessageFields entity where entity.UIDisplay = '1' and entity.field = :fieldCode ")
    SwitchMessageFields findByFieldCode(@Param("fieldCode") String fieldCode);


}
