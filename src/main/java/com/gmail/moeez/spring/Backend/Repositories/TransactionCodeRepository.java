package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface TransactionCodeRepository extends JpaRepository<TransactionCode, Long> {
    List<TransactionCode> findAll();


    @Query("select transactionCode from TransactionCode transactionCode "
            + " where transactionCode.transactionCode IN :txnCode"
    )
    List<TransactionCode> findAllByCode(@Param("txnCode")List<String> txnCode);

    @Query("select transactionCode from TransactionCode transactionCode " +
            " where (:txnCodeOrTxnName is null or lower(transactionCode.transactionName) like lower(concat('%', :txnCodeOrTxnName, '%'))" +
//            "or transactionCode.transactionCode = :txnCodeOrTxnName" +
            ")"
    )
    List<TransactionCode> findAllTransactionCode(@Param("txnCodeOrTxnName") String txnCodeOrTxnName, Pageable pageable);

    @Query("select count(transactionCode) from TransactionCode transactionCode " +
            " where (:txnCodeOrTxnName is null or lower(transactionCode.transactionName) like lower(concat('%', :txnCodeOrTxnName, '%'))" +
//            "or transactionCode.transactionCode = :txnCodeOrTxnName" +
            ")"
    )
    Integer countAllBy(@Param("txnCodeOrTxnName") String txnCodeOrTxnName);


    //Transaction Type Data Provider query, only financial transactions i-e : Is_Financial = 1

    @Query("select transactionCode from TransactionCode transactionCode " +
            " where (:txnCodeOrTxnName is null or lower(transactionCode.transactionName) like lower(concat('%', :txnCodeOrTxnName, '%')))" +
            "and transactionCode.isFinancial = true"
    )
    List<TransactionCode> findAllTransactionType(@Param("txnCodeOrTxnName") String txnCodeOrTxnName, Pageable pageable);

    @Query("select count(transactionCode) from TransactionCode transactionCode " +
            " where (:txnCodeOrTxnName is null or lower(transactionCode.transactionName) like lower(concat('%', :txnCodeOrTxnName, '%')))" +
            "and transactionCode.isFinancial = true"
    )
    Integer countAllByTransactionType(@Param("txnCodeOrTxnName") String txnCodeOrTxnName);


    ///////////////////////////////////////////////////////////////////////////////
    /*
    Note: Moeez Added Finding transactionCode by trancode
     */

    @Query("select entity from TransactionCode entity where entity.transactionCode = :transactionCode")
    TransactionCode findByTransactionCode(@Param("transactionCode") String transactionCode);

}
