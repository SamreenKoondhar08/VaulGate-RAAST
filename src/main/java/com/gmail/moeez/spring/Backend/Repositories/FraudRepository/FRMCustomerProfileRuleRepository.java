package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.Fraud.FRMCustomerProfileRule;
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
public interface FRMCustomerProfileRuleRepository extends JpaRepository<FRMCustomerProfileRule, Long> {

    @Query("select entity from FRMCustomerProfileRule entity WHERE" +
            "(:rulename is null or entity.ruleName =:rulename ) " +
            "and (:channel is null or entity.channelUI =:channel ) " +
            "and (:transaction is null or entity.transactionCode =:transaction ) " +
            "and (:response is null or entity.response =:response ) " +
            "order by entity.id desc "
    )
    List<FRMCustomerProfileRule> findFRMCustomerProfileRuleByFilterCriteria(
            @Param("rulename") String rulename,
            @Param("channel") ChannelUI channel,
            @Param("transaction") TransactionCode transaction,
            @Param("response") FRMResponse response,
            Pageable sort);

    @Query("select count(entity) from FRMCustomerProfileRule entity WHERE" +
            "(:rulename is null or entity.ruleName =:rulename ) " +
            "and (:channel is null or entity.channelUI =:channel ) " +
            "and (:transaction is null or entity.transactionCode =:transaction ) " +
            "and (:response is null or entity.response =:response ) " +
            "order by entity.id desc "
    )
    Integer countFRMCustomerProfileRuleByFilterCriteria(
            @Param("rulename") String rulename,
            @Param("channel") ChannelUI channel,
            @Param("transaction") TransactionCode transaction,
            @Param("response") FRMResponse response
    );

    @Query("select distinct count(entity) from FRMCustomerProfileRule entity WHERE entity.ruleName = :ruleName" )
    Integer countDistinctByRuleName(@Param("ruleName") String ruleName);
}