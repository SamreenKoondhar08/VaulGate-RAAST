package com.gmail.moeez.spring.Backend.Repositories.SystemConfigRepo;


import com.gmail.moeez.spring.Backend.Models.SystemConfig.SystemConfig;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;

import java.util.List;

@Transactional
@Repository
public interface SystemConfigRepo extends JpaRepository<SystemConfig, Long> {


    @Query("select sc from SystemConfig sc " +
            "WHERE (:identifier is null or UPPER(sc.identifier) LIKE UPPER(CONCAT('%', :identifier, '%'))) " +
            "order by sc.id desc"
    )
    List<SystemConfig> findSystemConfigsByIdentifier(
            @Param("identifier") String identifier,
            Pageable pageable);

    @Query("select count(sc) from SystemConfig sc " +
            "WHERE (:identifier is null or UPPER(sc.identifier) LIKE UPPER(CONCAT('%', :identifier, '%'))) "
    )
    Integer countSystemConfigsByIdentifier(
            @Param("identifier") String identifier);



}