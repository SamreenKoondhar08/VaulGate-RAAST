package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.Fraud.FRMDeviceRuleKey;
import com.gmail.moeez.spring.Backend.Models.Fraud.FRMResponse;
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
public interface DeviceRuleKeyRepository extends JpaRepository<FRMDeviceRuleKey, Long> {

    FRMDeviceRuleKey findFRMDeviceRuleKeyById(Integer Id);

    @Query("select entity from FRMDeviceRuleKey entity where entity.ruleName = :ruleName")
    FRMDeviceRuleKey findFRMDeviceRuleKeyByRuleName(String ruleName);

    @Query("select entity from FRMDeviceRuleKey entity order by entity.id")
    List<FRMDeviceRuleKey> findAllOrderById();

    @Query("select count(entity) from FRMDeviceRuleKey entity")
    Long countAll();

    FRMDeviceRuleKey findById(Integer Id);


    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search FRMDeviceRuleKey by filters Block
     */
    @Query("select entity from FRMDeviceRuleKey entity WHERE" +
            "(:channelUI is null or entity.channelUI =:channelUI ) " +
			"and (:transactionCode is null or entity.transactionCode =:transactionCode) " +
			"and (:frmResponse is null or entity.respCodes =:frmResponse) " +
            "and (:ruleName is null or entity.ruleName =:ruleName) " +
            "order by entity.id desc "
    ) List<FRMDeviceRuleKey> findFRMDeviceRuleKeyByFilterCriteria(
			@Param("ruleName") String ruleName,
			@Param("channelUI") ChannelUI channelUI,
			@Param("transactionCode") TransactionCode transactionCode,
			@Param("frmResponse")FRMResponse frmResponse,
			Pageable sort);

    @Query("select count(entity) from FRMDeviceRuleKey entity WHERE" +
            "(:channelUI is null or entity.channelUI =:channelUI ) " +
            "and (:transactionCode is null or entity.transactionCode =:transactionCode) " +
			"and (:frmResponse is null or entity.respCodes =:frmResponse) " +
			"and (:ruleName is null or entity.ruleName =:ruleName) " +
            "order by entity.id desc "
    ) Integer countFRMDeviceRuleKeyByFilterCriteria(
			@Param("ruleName") String ruleName,
			@Param("channelUI") ChannelUI channelUI,
			@Param("transactionCode") TransactionCode transactionCode,
			@Param("frmResponse")FRMResponse frmResponse
	);

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////

    @Query("select distinct count(entity) from FRMDeviceRuleKey entity WHERE entity.ruleName = :ruleName" )
    Integer countDistinctByRuleName(@Param("ruleName") String ruleName);

    Integer countFRMDeviceRuleKeyByRuleName(@Param("ruleName") String ruleName);

}
