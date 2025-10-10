package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.AML.AMLMerchant;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface AMLMerchantRepository extends JpaRepository<AMLMerchant, Long> {

    @Query("select entity from AMLMerchant entity WHERE" +
            "(:merchantId is null or entity.merchantId =:merchantId ) " +
            "and (:cnic is null or entity.cnic =:cnic ) " +
            "and (:amlstatus is null or entity.amlStatus =:amlstatus ) " +
            "order by entity.h_id desc "
    )
    List<AMLMerchant> findFRMMerchantProfileByFilterCriteria(
            @Param("merchantId") String merchantId,
            @Param("cnic") String cnic,
            @Param("amlstatus") String amlstatus,
            Pageable sort
    );

    @Query("select count(entity) from AMLMerchant entity WHERE" +
            "(:merchantId is null or entity.merchantId =:merchantId ) " +
            "and (:cnic is null or entity.cnic =:cnic ) " +
            "and (:amlstatus is null or entity.amlStatus =:amlstatus ) " +
            "order by entity.h_id desc "
    )
    Integer countFRMMerchantProfileByFilterCriteria(
            @Param("merchantId") String merchantId,
            @Param("cnic") String cnic,
            @Param("amlstatus") String amlstatus
    );

}
