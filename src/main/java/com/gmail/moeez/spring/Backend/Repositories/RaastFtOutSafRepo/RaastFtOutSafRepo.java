package com.gmail.moeez.spring.Backend.Repositories.RaastFtOutSafRepo;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFtOutSaf;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Transactional
@Repository
public interface RaastFtOutSafRepo extends JpaRepository<RaastFtOutSaf, Long> {

    @Query("SELECT r FROM RaastFtOutSaf r " +
            // logDateEnd hata diya gaya hai. Ab sirf logDateStart ka filter lagayega.
            "WHERE (CAST(:logDateStart AS date) IS NULL OR r.logDate >= :logDateStart) " +
            "AND (:isDeleted IS NULL OR r.isDeleted = :isDeleted) " +
            "AND (:respcode IS NULL OR r.respcode LIKE CONCAT('%', :respcode, '%')) " +
            "AND (:retransmitSignal IS NULL OR r.retransmitSignal = :retransmitSignal) " +
            "AND (:isFirstAttempt IS NULL OR r.isFirstAttempt = :isFirstAttempt) " +
            "AND (:txnRefNum IS NULL OR UPPER(r.txnRefNum) LIKE UPPER(CONCAT('%', :txnRefNum, '%'))) " +
            "AND (:serviceName IS NULL OR UPPER(r.serviceName) LIKE UPPER(CONCAT('%', :serviceName, '%'))) " +
            "AND (:isOnlyReversal IS NULL OR r.isOnlyReversal = :isOnlyReversal) " +
            "ORDER BY r.id DESC"
    )
    List<RaastFtOutSaf> findRaastOutboundRecordsByFilters(
            @Param("logDateStart") Date logDateStart,
            // @Param("logDateEnd") Date logDateEnd, <-- Hata Diya Gaya
            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal,
            Pageable pageable);

    @Query("SELECT COUNT(r) FROM RaastFtOutSaf r " +
            // logDateEnd hata diya gaya hai. Ab sirf logDateStart ka filter lagayega.
            "WHERE (CAST(:logDateStart AS date) IS NULL OR r.logDate >= :logDateStart) " +
            "AND (:isDeleted IS NULL OR r.isDeleted = :isDeleted) " +
            "AND (:respcode IS NULL OR r.respcode LIKE CONCAT('%', :respcode, '%')) " +
            "AND (:retransmitSignal IS NULL OR r.retransmitSignal = :retransmitSignal) " +
            "AND (:isFirstAttempt IS NULL OR r.isFirstAttempt = :isFirstAttempt) " +
            "AND (:txnRefNum IS NULL OR UPPER(r.txnRefNum) LIKE UPPER(CONCAT('%', :txnRefNum, '%'))) " +
            "AND (:serviceName IS NULL OR UPPER(r.serviceName) LIKE UPPER(CONCAT('%', :serviceName, '%'))) " +
            "AND (:isOnlyReversal IS NULL OR r.isOnlyReversal = :isOnlyReversal) "
    )
    Integer countRaastOutboundRecordsByFilters(
            @Param("logDateStart") Date logDateStart,
            // @Param("logDateEnd") Date logDateEnd, <-- Hata Diya Gaya
            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal);
}