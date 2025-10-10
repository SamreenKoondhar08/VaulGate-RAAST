package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.Fraud.FRMCustomerInfo;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CustomerInfoRepository extends JpaRepository<FRMCustomerInfo, Long> {

    @Query("select entity from FRMCustomerInfo entity WHERE" +
            "(:customerId is null or entity.customerID.customerId =:customerId ) " +
            "and (:imei is null or entity.imei =:imei ) " +
            "and (:lastip is null or entity.lastIP =:lastip ) " +
            "order by entity.id desc "
    )
    List<FRMCustomerInfo> findFRMCustomerInfoByFilterCriteria(
            @Param("customerId") String customerId,
            @Param("imei") String imei,
            @Param("lastip") String lastip,
            Pageable sort);

    @Query("select count(entity) from FRMCustomerInfo entity WHERE" +
            "(:customerId is null or entity.customerID.customerId =:customerId ) " +
            "and (:imei is null or entity.imei =:imei ) " +
            "and (:lastip is null or entity.lastIP =:lastip ) " +
            "order by entity.id desc "
    )
    Integer countFRMCustomerInfoByFilterCriteria(
            @Param("customerId") String customerId,
            @Param("imei") String imei,
            @Param("lastip") String lastip
    );

}
