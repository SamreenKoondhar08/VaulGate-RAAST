package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSAccountType;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMIWallet;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSTransactionLedgerMap;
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
public interface CMSTransactionLedgerMapRepository extends JpaRepository<CMSTransactionLedgerMap, Long> {
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    Pagination QUERIES

    @Query("select cmsTransactionLedgerMap from CMSTransactionLedgerMap cmsTransactionLedgerMap " +
            "WHERE" +
            " (:rrn is null or cmsTransactionLedgerMap.transactionLog = (select transactionLog from TransactionLog transactionLog where transactionLog.rrn = :rrn))" +
            "and (:debitAccountType is null or cmsTransactionLedgerMap.debitAccountType = : debitAccountType)" +
            "and (:creditAccountType is null or cmsTransactionLedgerMap.creditAccountType = : creditAccountType)" +
            "and (:cmsemiWallet is null or cmsTransactionLedgerMap.cmsemiWallet = :cmsemiWallet)"
    )
    List<CMSTransactionLedgerMap> findByFilterCriteria(
            @Param("rrn") String rrn,
            @Param("debitAccountType") CMSAccountType debitAccountType,
            @Param("creditAccountType") CMSAccountType creditAccountType,
            @Param("cmsemiWallet") CMSEMIWallet cmsemiWallet,
            Pageable sort
    );

    @Query("select count(cmsTransactionLedgerMap) from CMSTransactionLedgerMap cmsTransactionLedgerMap " +
            "WHERE" +
            " (:rrn is null or cmsTransactionLedgerMap.transactionLog = (select transactionLog from TransactionLog transactionLog where transactionLog.rrn = :rrn))" +
            "and (:debitAccountType is null or cmsTransactionLedgerMap.debitAccountType = : debitAccountType)" +
            "and (:creditAccountType is null or cmsTransactionLedgerMap.creditAccountType = : creditAccountType)" +
            "and (:cmsemiWallet is null or cmsTransactionLedgerMap.cmsemiWallet = :cmsemiWallet)"
    )
    Integer countFindByFilterCriteria(
            @Param("rrn") String rrn,
            @Param("debitAccountType") CMSAccountType debitAccountType,
            @Param("creditAccountType") CMSAccountType creditAccountType,
            @Param("cmsemiWallet") CMSEMIWallet cmsemiWallet
    );


    ///////////////////////////////////////////////////////////////////////////////////////
    List<CMSTransactionLedgerMap> findAll();

    @Query("select cmsTransactionLedgerMap from CMSTransactionLedgerMap cmsTransactionLedgerMap ")
    List<CMSTransactionLedgerMap> findAllCMSTransactionLedgerMap(Pageable pageable);

    Integer countAllBy();
}
