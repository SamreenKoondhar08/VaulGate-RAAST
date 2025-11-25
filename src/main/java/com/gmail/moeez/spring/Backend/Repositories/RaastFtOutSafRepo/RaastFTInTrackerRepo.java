package com.gmail.moeez.spring.Backend.Repositories.RaastFtOutSafRepo;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFTInTracker;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
/**
 * Created by Samreen Koondhar on 2025/10/1.
 */

@Transactional
@Repository
public interface RaastFTInTrackerRepo extends JpaRepository<RaastFTInTracker, Long> {

    @Query("SELECT r FROM RaastFTInTracker r " +
            "WHERE (:logDateStart IS NULL OR (r.logDate >= :logDateStart AND r.logDate <= :logDateEnd)) " +
            "AND (:serviceName IS NULL OR UPPER(r.serviceName) LIKE UPPER(CONCAT('%', :serviceName, '%'))) " +
            "AND (:origDataElement IS NULL OR UPPER(r.origDataElement) LIKE UPPER(CONCAT('%', :origDataElement, '%'))) " +
            "ORDER BY r.id DESC"
    )
    List<RaastFTInTracker> findRaastInboundRecordsByFilters(
            @Param("logDateStart") Date logDateStart,
            @Param("logDateEnd") Date logDateEnd,
            @Param("serviceName") String serviceName,
            @Param("origDataElement") String origDataElement,
            Pageable pageable);

    @Query("SELECT COUNT(r) FROM RaastFTInTracker r " +

            "WHERE (:logDateStart IS NULL OR (r.logDate >= :logDateStart AND r.logDate <= :logDateEnd)) " +
            "AND (:serviceName IS NULL OR UPPER(r.serviceName) LIKE UPPER(CONCAT('%', :serviceName, '%'))) " +
            "AND (:origDataElement IS NULL OR UPPER(r.origDataElement) LIKE UPPER(CONCAT('%', :origDataElement, '%'))) "
    )
    Integer countRaastInboundRecordsByFilters(
            @Param("logDateStart") Date logDateStart,
            @Param("logDateEnd") Date logDateEnd,
            @Param("serviceName") String serviceName,
            @Param("origDataElement") String origDataElement);



    // --- BULK DOWNLOAD METHOD Added by Samreen koondhar on 05/11/2025 ---
    @Query("SELECT r FROM RaastFTInTracker r " +
            "WHERE (:logDateStart IS NULL OR (r.logDate >= :logDateStart AND r.logDate <= :logDateEnd)) " +
            "AND (:serviceName IS NULL OR UPPER(r.serviceName) LIKE UPPER(CONCAT('%', :serviceName, '%'))) " +
            "AND (:origDataElement IS NULL OR UPPER(r.origDataElement) LIKE UPPER(CONCAT('%', :origDataElement, '%'))) " +
            "ORDER BY r.id DESC"
    )
    List<RaastFTInTracker> findAllForDownload(
            @Param("logDateStart") Date logDateStart,
            @Param("logDateEnd") Date logDateEnd,
            @Param("serviceName") String serviceName,
            @Param("origDataElement") String origDataElement
    );
    // end ------------------------------------------------------------------
}