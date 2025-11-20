package com.gmail.moeez.spring.Backend.Repositories.RaastFtOutSafRepo;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFtOutSaf;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Transactional
@Repository
public interface RaastFtOutSafRepo extends
        JpaRepository<RaastFtOutSaf, Long>,
        JpaSpecificationExecutor<RaastFtOutSaf> {

    @Query("SELECT r FROM RaastFtOutSaf r " +
            "WHERE (:logDateStart IS NULL OR r.logDate >= :logDateStart) " +
            "AND (:logDateEnd IS NULL OR r.logDate <= :logDateEnd) " +
            "AND (:isDeleted IS NULL OR r.isDeleted = :isDeleted) " +
            "AND (:respcode IS NULL OR UPPER(r.respcode) LIKE UPPER(CONCAT('%', :respcode, '%'))) " + // 💡 **FIX Applied Here**
            "AND (:retransmitSignal IS NULL OR r.retransmitSignal = :retransmitSignal) " +
            "AND (:isFirstAttempt IS NULL OR r.isFirstAttempt = :isFirstAttempt) " +
            "AND (:txnRefNum IS NULL OR UPPER(r.txnRefNum) LIKE UPPER(CONCAT('%', :txnRefNum, '%'))) " +
            "AND (:serviceName IS NULL OR UPPER(r.serviceName) LIKE UPPER(CONCAT('%', :serviceName, '%'))) " +
            "AND (:isOnlyReversal IS NULL OR r.isOnlyReversal = :isOnlyReversal) " +
            "ORDER BY r.id DESC"
    )
    List<RaastFtOutSaf> findRaastOutboundRecordsByFilters(
            @Param("logDateStart") Date logDateStart,
            @Param("logDateEnd") Date logDateEnd, // 💡 Naya Parameter
            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal,
            Pageable pageable);

    //---

    @Query("SELECT COUNT(r) FROM RaastFtOutSaf r " +
            "WHERE (:logDateStart IS NULL OR r.logDate >= :logDateStart) " +
            "AND (:logDateEnd IS NULL OR r.logDate <= :logDateEnd) " +
            "AND (:isDeleted IS NULL OR r.isDeleted = :isDeleted) " +
            "AND (:respcode IS NULL OR UPPER(r.respcode) LIKE UPPER(CONCAT('%', :respcode, '%'))) " + // 💡 **FIX Applied Here**
            "AND (:retransmitSignal IS NULL OR r.retransmitSignal = :retransmitSignal) " +
            "AND (:isFirstAttempt IS NULL OR r.isFirstAttempt = :isFirstAttempt) " +
            "AND (:txnRefNum IS NULL OR UPPER(r.txnRefNum) LIKE UPPER(CONCAT('%', :txnRefNum, '%'))) " +
            "AND (:serviceName IS NULL OR UPPER(r.serviceName) LIKE UPPER(CONCAT('%', :serviceName, '%'))) " +
            "AND (:isOnlyReversal IS NULL OR r.isOnlyReversal = :isOnlyReversal) "
    )
    Integer countRaastOutboundRecordsByFilters(
            @Param("logDateStart") Date logDateStart,
            @Param("logDateEnd") Date logDateEnd,
            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal);

    //---

    @Modifying
    @Query(value = "UPDATE vaulpay.RAAST_FT_OUT_SAF SET COUNTER = 1, IS_DELETED = '0', RETRANSMIT_SIGNAL = '1', INQUIRY_DOCUMENT = NULL, INQ_TRANSACTION = NULL, IS_FIRST_ATTEMPT = '1' WHERE ID = :recordId",
            nativeQuery = true)
    void updateRecordForRetransmit(@Param("recordId") Long recordId);




// --- BULK DOWNLOAD METHOD Added by Samreen koondhar on 04/11/2025 ---

    @Query("SELECT r FROM RaastFtOutSaf r " +
            "WHERE (:logDateStart IS NULL OR r.logDate >= :logDateStart) " +
            "AND (:logDateEnd IS NULL OR r.logDate <= :logDateEnd) " +
            "AND (:isDeleted IS NULL OR r.isDeleted = :isDeleted) " +
            "AND (:respcode IS NULL OR UPPER(r.respcode) LIKE UPPER(CONCAT('%', :respcode, '%'))) " + // 💡 **FIX Applied Here**
            "AND (:retransmitSignal IS NULL OR r.retransmitSignal = :retransmitSignal) " +
            "AND (:isFirstAttempt IS NULL OR r.isFirstAttempt = :isFirstAttempt) " +
            "AND (:txnRefNum IS NULL OR UPPER(r.txnRefNum) LIKE UPPER(CONCAT('%', :txnRefNum, '%'))) " +
            "AND (:serviceName IS NULL OR UPPER(r.serviceName) LIKE UPPER(CONCAT('%', :serviceName, '%'))) " +
            "AND (:isOnlyReversal IS NULL OR r.isOnlyReversal = :isOnlyReversal) " +
            "ORDER BY r.id DESC"
    )
    List<RaastFtOutSaf> findAllForDownload(
            @Param("logDateStart") Date logDateStart,
            @Param("logDateEnd") Date logDateEnd,
            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal

    );

// end ------------------------------------------------------------------

}