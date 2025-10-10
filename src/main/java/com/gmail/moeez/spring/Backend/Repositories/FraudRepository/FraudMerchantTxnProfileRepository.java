package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.AML.AMLMerchant;
import com.gmail.moeez.spring.Backend.Models.Fraud.FraudMerchantTxnProfile;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface FraudMerchantTxnProfileRepository extends JpaRepository<FraudMerchantTxnProfile, Long> {

    @Query("select entity from FraudMerchantTxnProfile entity WHERE" +
            "(:merchantId is null or entity.merchant = :merchantId ) " +
            "order by entity.id desc "
    )
    List<FraudMerchantTxnProfile> findFraudMerchantTxnProfileByFilterCriteria(
            @Param("merchantId") AMLMerchant merchantId,
            Pageable sort);


    @Query("select count(entity) from FraudMerchantTxnProfile entity WHERE" +
            "(:merchantId is null or entity.merchant = :merchantId ) " +
            "order by entity.id desc "
    )
    Integer countFraudMerchantTxnProfileByFilterCriteria(
            @Param("merchantId") AMLMerchant merchantId
    );
}