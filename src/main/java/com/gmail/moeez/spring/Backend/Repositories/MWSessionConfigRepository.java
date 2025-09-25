package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.MWSessionConfig;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Transactional
@Repository
public interface MWSessionConfigRepository extends JpaRepository<MWSessionConfig, Long> {
    List<MWSessionConfig> findAll();

    @Query("select entity from MWSessionConfig entity " +
            " where (:customerType is null or lower(entity.customerType) like lower(:customerType))" +
            "and (:deviceBinding is null or lower(entity.deviceBinding) like concat('%',lower(:deviceBinding),'%'))"
            + "order by entity.id desc"
    )
    List<MWSessionConfig> findAllSessionConfig(@Param("customerType")String customerType,
                                               @Param("deviceBinding")String deviceBinding,
                                               Pageable pageable);

    @Query("select count(entity) from MWSessionConfig entity " +
            " where (:customerType is null or lower(entity.customerType) like lower(:customerType))"+
            "and (:deviceBinding is null or lower(entity.deviceBinding) like concat('%',lower(:deviceBinding),'%'))"
            + "order by entity.id desc"
    )
    Integer countAllBy(  @Param("customerType")String customerType,
                         @Param("deviceBinding")String deviceBinding);
}
