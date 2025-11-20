package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.User.SecurityLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Transactional
@Repository
public interface SecurityLogRepository extends JpaRepository<SecurityLog, Long> {

    @Query("select entity from SecurityLog entity "
            + " WHERE" +
            " (:username is null or UPPER(entity.username) LIKE UPPER(CONCAT('%', :username, '%')))" // 💡 FIX Applied Here
            + "and (:action is null or entity.action = :action)"
            + "and (:DateFrom is null  or entity.logTime >= :DateFrom)"
            + "and (:DateTo is null  or entity.logTime <= :DateTo)"

            + "order by entity.id desc "

    )List<SecurityLog> findByFilterCriteria(
            @Param("username") String username,
            @Param("action") UserAction action,
            @Param("DateFrom") LocalDateTime DateFrom,
            @Param("DateTo") LocalDateTime DateTo
            , Pageable sort
    );

    @Query("select count(entity) from SecurityLog entity "
            + " WHERE" +
            " (:username is null or UPPER(entity.username) LIKE UPPER(CONCAT('%', :username, '%')))" // 💡 FIX Applied Here
            + "and (:action is null or entity.action = :action)"
            + "and (:DateFrom is null  or entity.logTime >= :DateFrom)"
            + "and (:DateTo is null  or entity.logTime <= :DateTo)"
            + "order by entity.id desc "

    )Integer countFindByFilterCriteria(
            @Param("username") String username,
            @Param("action") UserAction action,
            @Param("DateFrom") LocalDateTime DateFrom,
            @Param("DateTo") LocalDateTime DateTo
    );

    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----START ---

    @Query("select entity from SecurityLog entity "
            + " WHERE" +
            " (:username is null or UPPER(entity.username) LIKE UPPER(CONCAT('%', :username, '%')))" // 💡 FIX Applied Here
            + "and (:action is null or entity.action = :action)"
            + "and (:DateFrom is null  or entity.logTime >= :DateFrom)"
            + "and (:DateTo is null  or entity.logTime <= :DateTo)"
            + "order by entity.id desc "
    )List<SecurityLog> findAllForDownload(
            @Param("username") String username,
            @Param("action") UserAction action,
            @Param("DateFrom") LocalDateTime DateFrom,
            @Param("DateTo") LocalDateTime DateTo
    );
    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----END ---

}
