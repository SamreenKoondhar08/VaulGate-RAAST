package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockKey;
import com.gmail.moeez.spring.Backend.Models.Fraud.TxnBlockRule;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface TransactionFieldRuleDetailRepository extends JpaRepository<TxnBlockRule, Long> {

    TxnBlockRule findFRMTransactionFieldRuleDetailByCode(Long code);
    TxnBlockRule findByCode(Long code);

    @Query("select entity from TxnBlockRule entity where entity.txnBlockKey = :txnBlockKey")
    List<TxnBlockRule> findFRMTransactionFieldRuleDetailByRuleName(@Param("txnBlockKey") TxnBlockKey txnBlockKey);

    @Query("select entity from TxnBlockRule entity order by entity.code")
    List<TxnBlockRule> findAllOrderById();

    @Query("select count(entity) from TxnBlockRule entity")
    Long countAll();



    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search FRMTransactionFieldRuleDetail by filters Block
     */
    @Query("select entity from TxnBlockRule entity WHERE" +
            "(:txnBlockKey is null or entity.txnBlockKey =:txnBlockKey ) " +
            "order by entity.code desc "
    ) List<TxnBlockRule> findFRMTransactionFieldRuleDetailByFilterCriteria(
			@Param("txnBlockKey") TxnBlockKey txnBlockKey,
			Pageable sort);

    @Query("select count(entity) from TxnBlockRule entity WHERE" +
            "(:txnBlockKey is null or entity.txnBlockKey =:txnBlockKey ) " +
            "order by entity.code desc "
    ) Integer countFRMTransactionFieldRuleDetailByFilterCriteria(
			@Param("txnBlockKey") TxnBlockKey txnBlockKey
	);

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////

    @Query("select distinct count(entity) from TxnBlockRule entity WHERE entity.txnBlockKey = :txnBlockKey" )
    Integer countDistinctByTransactionTypeRuleKey(@Param("txnBlockKey") TxnBlockKey txnBlockKey);


}
