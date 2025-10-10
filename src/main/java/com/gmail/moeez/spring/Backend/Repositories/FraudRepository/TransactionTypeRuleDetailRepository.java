package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.Fraud.FRMTransactionTypeRuleDetail;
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
public interface TransactionTypeRuleDetailRepository extends JpaRepository<FRMTransactionTypeRuleDetail, Long> {

    FRMTransactionTypeRuleDetail findFRMTransactionTypeRuleDetailById(Integer Id);
    FRMTransactionTypeRuleDetail findById(Integer Id);

    @Query("select entity from FRMTransactionTypeRuleDetail entity where entity.frmTransactionTypeRuleKey = :frmTransactionTypeRuleKey")
    List<FRMTransactionTypeRuleDetail> findFRMTransactionTypeRuleDetailByRuleName(@Param("frmTransactionTypeRuleKey")FRMTransactionTypeRuleKey frmTransactionTypeRuleKey);

    @Query("select entity from FRMTransactionTypeRuleDetail entity order by entity.id")
    List<FRMTransactionTypeRuleDetail> findAllOrderById();

    @Query("select count(entity) from FRMTransactionTypeRuleDetail entity")
    Long countAll();



    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search FRMTransactionTypeRuleDetail by filters Block
     */
    @Query("select entity from FRMTransactionTypeRuleDetail entity WHERE" +
            "(:frmTransactionTypeRuleKey is null or entity.frmTransactionTypeRuleKey =:frmTransactionTypeRuleKey ) " +
            "order by entity.id desc "
    ) List<FRMTransactionTypeRuleDetail> findFRMTransactionTypeRuleDetailByFilterCriteria(
            @Param("frmTransactionTypeRuleKey")FRMTransactionTypeRuleKey frmTransactionTypeRuleKey,
            Pageable sort);

    @Query("select count(entity) from FRMTransactionTypeRuleDetail entity WHERE" +
            "(:frmTransactionTypeRuleKey is null or entity.frmTransactionTypeRuleKey =:frmTransactionTypeRuleKey ) " +
            "order by entity.id desc "
    ) Integer countFRMTransactionTypeRuleDetailByFilterCriteria(
            @Param("frmTransactionTypeRuleKey")FRMTransactionTypeRuleKey frmTransactionTypeRuleKey
    );

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////

    @Query("select distinct count(entity) from FRMTransactionTypeRuleDetail entity WHERE entity.frmTransactionTypeRuleKey = :frmTransactionTypeRuleKey" )
    Integer countDistinctByTransactionTypeRuleKey(@Param("frmTransactionTypeRuleKey")FRMTransactionTypeRuleKey frmTransactionTypeRuleKey);


}
