package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.IllicoRequestTransactionCodes;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface IllicoReqTransactionCodesRepository extends JpaRepository<IllicoRequestTransactionCodes, Long> {
    List<IllicoRequestTransactionCodes> findAll();

    @Query("select transactionCode from IllicoRequestTransactionCodes transactionCode " +
            " where (:txnCodeOrTxnName is null or lower(transactionCode.description) like lower(concat('%', :txnCodeOrTxnName, '%'))" +
            ")"
    )
    List<IllicoRequestTransactionCodes> findAllTransactionCode(@Param("txnCodeOrTxnName") String txnCodeOrTxnName, Pageable pageable);

    @Query("select count(transactionCode) from IllicoRequestTransactionCodes transactionCode " +
            " where (:txnCodeOrTxnName is null or lower(transactionCode.description) like lower(concat('%', :txnCodeOrTxnName, '%'))" +
            ")"
    )
    Integer countAllBy(@Param("txnCodeOrTxnName") String txnCodeOrTxnName);
}
