package com.gmail.moeez.spring.Backend.Repositories.FraudRepository.Profiles;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.Fraud.FRMCustomerProfile;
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
public interface CustomerProfileRepository extends JpaRepository<FRMCustomerProfile, Long> {

    @Query("select entity from FRMCustomerProfile entity WHERE" +
            "(:customerId is null or entity.customerID.customerId =:customerId ) " +
            "and (:cmsProduct is null or entity.cmsProduct =:cmsProduct ) " +
            "and (:channelUI is null or entity.channel =:channelUI ) " +
            "and (:transactionCode is null or entity.transactionID =:transactionCode ) " +
            "order by entity.id desc "
    )
    List<FRMCustomerProfile> findFRMCustomerProfileByFilterCriteria(
            @Param("customerId") String customerId,
            @Param("channelUI") ChannelUI channelUI,
            @Param("transactionCode") TransactionCode transactionCode,
            @Param("cmsProduct") CMSProduct cmsProduct,
            Pageable sort);

    @Query("select count(entity) from FRMCustomerProfile entity WHERE" +
            "(:customerId is null or entity.customerID.customerId =:customerId ) " +
            "and (:cmsProduct is null or entity.cmsProduct =:cmsProduct ) " +
            "and (:channelUI is null or entity.channel =:channelUI ) " +
            "and (:transactionCode is null or entity.transactionID =:transactionCode ) " +
            "order by entity.id desc "
    )
    Integer countFRMCustomerProfileByFilterCriteria(
            @Param("customerId") String customerId,
            @Param("channelUI") ChannelUI channelUI,
            @Param("transactionCode") TransactionCode transactionCode,
            @Param("cmsProduct") CMSProduct cmsProduct
    );
}
