package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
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
public interface TransactionFieldRuleKeyRepository extends JpaRepository<TxnBlockKey, Long> {

    TxnBlockKey findFRMTransactionFieldRuleKeyById(Integer Id);

    @Query("select entity from TxnBlockKey entity where entity.ruleName = :ruleName")
    TxnBlockKey findFRMTransactionFieldRuleKeyByRuleName(String ruleName);

    @Query("select entity from TxnBlockKey entity order by entity.id")
    List<TxnBlockKey> findAllOrderById();

    @Query("select count(entity) from TxnBlockKey entity")
    Long countAll();

    TxnBlockKey findById(Integer Id);


    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search TxnBlockKey by filters Block
     */
    @Query("select entity from TxnBlockKey entity WHERE" +
            "(:channelUI is null or entity.channelUI =:channelUI ) " +
            "and (:transactionCode is null or entity.transactionCode =:transactionCode) " +
            "and (:ruleName is null or entity.ruleName =:ruleName) " +
            "order by entity.id desc "
    ) List<TxnBlockKey> findFRMTransactionFieldRuleKeyByFilterCriteria(
			@Param("ruleName") String ruleName,
			@Param("channelUI") ChannelUI channelUI,
			@Param("transactionCode") TransactionCode transactionCode,
			Pageable sort);

    @Query("select count(entity) from TxnBlockKey entity WHERE" +
            "(:channelUI is null or entity.channelUI =:channelUI ) " +
            "and (:transactionCode is null or entity.transactionCode =:transactionCode) " +
            "and (:ruleName is null or entity.ruleName =:ruleName) " +
            "order by entity.id desc "
    ) Integer countFRMTransactionFieldRuleKeyByFilterCriteria(
			@Param("ruleName") String ruleName,
			@Param("channelUI") ChannelUI channelUI,
			@Param("transactionCode") TransactionCode transactionCode
	);

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////

    @Query("select distinct count(entity) from TxnBlockKey entity WHERE entity.ruleName = :ruleName" )
    Integer countDistinctByRuleName(@Param("ruleName") String ruleName);

    Integer countTxnBlockKeyByRuleName(@Param("ruleName") String ruleName);

}
