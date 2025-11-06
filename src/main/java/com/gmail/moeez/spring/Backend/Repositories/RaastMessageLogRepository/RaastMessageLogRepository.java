package com.gmail.moeez.spring.Backend.Repositories.RaastMessageLogRepository;

import com.gmail.moeez.spring.Backend.Models.RaastMessageLog.RaastMessageLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * Created By Samreen Koondhar on 2025/10/28. //
 * Repository for RAAST_MESSAGE_LOG table with filtering capabilities.
 */

@Transactional
@Repository
public interface RaastMessageLogRepository extends JpaRepository<RaastMessageLog, Long> {

    @Query("SELECT r FROM RaastMessageLog r " +
            "WHERE (:traceRefNum IS NULL OR UPPER(r.traceRefNum) LIKE CONCAT('%', UPPER(:traceRefNum), '%')) " +
            "AND (:msgType IS NULL OR UPPER(r.msgType) LIKE CONCAT('%', UPPER(:msgType), '%')) " +
            "AND (:logDateStart IS NULL OR r.logDate >= :logDateStart) " +
            "AND (:logDateEnd IS NULL OR r.logDate <= :logDateEnd) " +
            "ORDER BY r.id DESC"
    )
    List<RaastMessageLog> findRaastMessageLogsByFilters(
            @Param("traceRefNum") String traceRefNum,
            @Param("msgType") String msgType,
            @Param("logDateStart") LocalDate logDateStart,
            @Param("logDateEnd") LocalDate logDateEnd,
            Pageable pageable);





    @Query("SELECT COUNT(r) FROM RaastMessageLog r " +
            "WHERE (:traceRefNum IS NULL OR UPPER(r.traceRefNum) LIKE CONCAT('%', UPPER(:traceRefNum), '%')) " +
            "AND (:msgType IS NULL OR UPPER(r.msgType) LIKE CONCAT('%', UPPER(:msgType), '%')) " +
            "AND (:logDateStart IS NULL OR r.logDate >= :logDateStart) " +
            "AND (:logDateEnd IS NULL OR r.logDate <= :logDateEnd) "
    )
    Long countRaastMessageLogsByFilters(
            @Param("traceRefNum") String traceRefNum,
            @Param("msgType") String msgType,
            @Param("logDateStart") LocalDate logDateStart,
            @Param("logDateEnd") LocalDate logDateEnd);

    // --- BULK EXPORT/DOWNLOAD METHOD ---
    @Query("SELECT r FROM RaastMessageLog r " +
            "WHERE (:traceRefNum IS NULL OR UPPER(r.traceRefNum) LIKE CONCAT('%', UPPER(:traceRefNum), '%')) " +
            "AND (:msgType IS NULL OR UPPER(r.msgType) LIKE CONCAT('%', UPPER(:msgType), '%')) " +
            "AND (:logDateStart IS NULL OR r.logDate >= :logDateStart) " +
            "AND (:logDateEnd IS NULL OR r.logDate <= :logDateEnd) " +
            "ORDER BY r.id DESC"
    )
    List<RaastMessageLog> findAllRaastMessageLogsForDownload(
            @Param("traceRefNum") String traceRefNum,
            @Param("msgType") String msgType,
            @Param("logDateStart") LocalDate logDateStart,
            @Param("logDateEnd") LocalDate logDateEnd);
    // ------------------------------------
}