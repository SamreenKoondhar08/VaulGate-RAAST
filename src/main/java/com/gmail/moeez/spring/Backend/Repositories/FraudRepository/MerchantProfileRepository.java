package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.AML.AMLMerchant;
import com.gmail.moeez.spring.Backend.Models.Fraud.FraudMerchantProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MerchantProfileRepository extends JpaRepository<FraudMerchantProfile, Long> {

    @Query("select entity from FraudMerchantProfile entity " +
            " where entity.merchant = :amlMerchant "
    )
    FraudMerchantProfile findAllMerchantProfile(@Param("amlMerchant") AMLMerchant amlMerchant);
}
