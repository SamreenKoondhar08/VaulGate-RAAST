package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.Fraud.FRMResponse;
import com.gmail.moeez.spring.Backend.Models.Fraud.TransactionLogDetails;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface TransactionDetailRepository extends JpaRepository<TransactionLogDetails, Long> {

    @Query("select entity from TransactionLog entity " +
            " where (" +
            "(:service is null or entity.serviceName = :service)" +
            "and (:switchrespcode is null or entity.respCode = :switchrespcode)" +
            "and (:fraudrespcode is null or entity.FRMResponseCode = :fraudrespcode)" +
            "and (:cardnumber is null or entity.cardNumber = :cardnumber)" +
            "and (:cnic is null or entity.cnic = :cnic)" +
            "and (:rrn is null or entity.rrn = :rrn))" +
            " order by entity.id desc"
    )
    List<TransactionLogDetails> findAllTransactionDetailsList(@Param("service") String service,
                                         @Param("switchrespcode") SwitchRespCodes switchrespcode,
                                         @Param("fraudrespcode") FRMResponse fraudrespcode,
                                         @Param("cardnumber") String cardnumber,
                                         @Param("cnic") String cnic, @Param("rrn") String rrn,Pageable pageable);


    @Query("select count(entity) from TransactionLog entity " +
            " where (" +
            "(:service is null or entity.serviceName = :service)" +
            "and (:switchrespcode is null or entity.respCode = :switchrespcode)" +
            "and (:fraudrespcode is null or entity.FRMResponseCode = :fraudrespcode)" +
            "and (:cardnumber is null or entity.cardNumber = :cardnumber)" +
            "and (:cnic is null or entity.cnic = :cnic)" +
            "and (:rrn is null or entity.rrn = :rrn))" +
            " order by entity.id desc"
    )
    Integer countAllTransactionDetailsList(@Param("service") String service,
                                           @Param("switchrespcode") SwitchRespCodes switchrespcode,
                                           @Param("fraudrespcode") FRMResponse fraudrespcode,
                                           @Param("cardnumber") String cardnumber,
                                           @Param("cnic") String cnic, @Param("rrn") String rrn);
}
