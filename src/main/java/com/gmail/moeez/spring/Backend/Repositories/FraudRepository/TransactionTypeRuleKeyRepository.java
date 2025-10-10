package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.Fraud.FRMResponse;
import com.gmail.moeez.spring.Backend.Models.Fraud.FRMTransactionTypeRuleKey;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface TransactionTypeRuleKeyRepository extends JpaRepository<FRMTransactionTypeRuleKey, Long> {

    FRMTransactionTypeRuleKey findFRMTransactionTypeRuleKeyById(Integer Id);

    @Query("select entity from FRMTransactionTypeRuleKey entity where entity.ruleName = :ruleName")
    FRMTransactionTypeRuleKey findFRMTransactionTypeRuleKeyByRuleName(String ruleName);

    @Query("select entity from FRMTransactionTypeRuleKey entity order by entity.id")
    List<FRMTransactionTypeRuleKey> findAllOrderById();

    @Query("select count(entity) from FRMTransactionTypeRuleKey entity")
    Long countAll();

    FRMTransactionTypeRuleKey findById(Integer Id);


    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search FRMTransactionTypeRuleKey by filters Block
     */
    @Query("select entity from FRMTransactionTypeRuleKey entity WHERE" +
            "(:channelUI is null or entity.channelUI =:channelUI ) " +
            "and (:respCodes is null or entity.respCodes =:respCodes) " +
            "and (:ruleName is null or entity.ruleName =:ruleName) " +
            "order by entity.id desc "
    ) List<FRMTransactionTypeRuleKey> findFRMTransactionTypeRuleKeyByFilterCriteria(
            @Param("ruleName") String ruleName,
            @Param("channelUI") ChannelUI channelUI,
            @Param("respCodes") FRMResponse respCodes,
            Pageable sort);

    @Query("select count(entity) from FRMTransactionTypeRuleKey entity WHERE" +
            "(:channelUI is null or entity.channelUI =:channelUI ) " +
            "and (:respCodes is null or entity.respCodes =:respCodes) " +
            "and (:ruleName is null or entity.ruleName =:ruleName) " +
            "order by entity.id desc "
    ) Integer countFRMTransactionTypeRuleKeyByFilterCriteria(
            @Param("ruleName") String ruleName,
            @Param("channelUI") ChannelUI channelUI,
            @Param("respCodes") FRMResponse respCodes
    );

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////

    @Query("select distinct count(entity) from FRMTransactionTypeRuleKey entity WHERE entity.ruleName = :ruleName" )
    Integer countDistinctByRuleName(@Param("ruleName") String ruleName);


}
