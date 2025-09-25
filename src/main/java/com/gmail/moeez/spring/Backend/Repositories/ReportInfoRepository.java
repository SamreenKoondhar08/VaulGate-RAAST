package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.ReportInformation;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created by Dawood on 2/13/2020.
 */
@Transactional
@Repository
public interface ReportInfoRepository extends JpaRepository<ReportInformation, Long> {

    @Query("select reportinfo from ReportInformation reportinfo ")
    List<ReportInformation> findAll();

    @Query("select reportinfo from ReportInformation reportinfo "
            + "WHERE" +
            " (:reportName is null or reportinfo.reportName like concat('%', :reportName,'%'))" +
            "and (:reportExtension is null or lower(reportinfo.reportFileExt) = lower(:reportExtension))"
            + " order by reportinfo.id desc ")
    List<ReportInformation> findNOTAWIDGETByFilter(
            @Param("reportName") String reportName,
            @Param("reportExtension") String reportExtension
    );

    @Query("select reportinfo from ReportInformation reportinfo "
        + "WHERE" +
            " (:reportName is null or reportinfo.reportName like concat('%', :reportName,'%'))" +
            "and (:reportExtension is null or lower(reportinfo.reportFileExt) = lower(:reportExtension))" + " order by reportinfo.id desc " )
            List<ReportInformation> findByFilterCriteria(
                @Param("reportName") String reportName,
                @Param("reportExtension") String reportExtension,
                Pageable sort
    );

    @Query("select count(reportinfo) from ReportInformation reportinfo "
            + "WHERE" +
            " (:reportName is null or reportinfo.reportName like concat('%', :reportName,'%'))" +
            "and (:reportExtension is null or lower(reportinfo.reportFileExt) = lower(:reportExtension))" + " order by reportinfo.id desc " )
            Integer countFindByFilterCriteria(
            @Param("reportName") String reportName,
            @Param("reportExtension") String reportExtension);

    @Modifying
    @Query("Delete from ReportInformation reportinfo " + "WHERE" + " (reportinfo.id =:reportInformationId)")
    Integer delete(@Param("reportInformationId") long reportInformationId);
//
//


//    @Query("select transactionLog from TransactionLog transactionLog " +
//            "where (:rrn is null or transactionLog.rrn like concat('%', :rrn, '%'))"
//    )
//    List<TransactionLog> findAllTransactionLog(@Param("rrn") String rrn, Pageable pageable);
//
//    @Query("select count(transactionLog) from TransactionLog transactionLog "
//            + " where (:rrn is null or transactionLog.rrn like concat('%', :rrn, '%'))"
//    )
//    Integer countAllBy(@Param("rrn") String rrn);
}

