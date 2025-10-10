package com.gmail.moeez.spring.Backend.Repositories.FraudRepository;

import com.gmail.moeez.spring.Backend.Models.Fraud.FRMDeviceRuleKey;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.gmail.moeez.spring.Backend.Models.Fraud.FRMDeviceRuleDetail;

import java.util.List;

@Transactional
@Repository
public interface DeviceRuleDetailRepository extends JpaRepository<FRMDeviceRuleDetail, Long> {

    FRMDeviceRuleDetail findFRMDeviceRuleDetailById(Long id);
//    FRMDeviceRuleDetail findById(Long id);

    @Query("select entity from FRMDeviceRuleDetail entity where entity.frmDeviceRuleKey = :frmDeviceRuleKey")
    List<FRMDeviceRuleDetail> findFRMDeviceRuleDetailByRuleName(@Param("frmDeviceRuleKey") FRMDeviceRuleKey frmDeviceRuleKey);

    @Query("select entity from FRMDeviceRuleDetail entity order by entity.id")
    List<FRMDeviceRuleDetail> findAllOrderById();

    @Query("select count(entity) from FRMDeviceRuleDetail entity")
    Long countAll();



    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search FRMDeviceRuleDetail by filters Block
     */
    @Query("select entity from FRMDeviceRuleDetail entity WHERE" +
            "(:frmDeviceRuleKey is null or entity.frmDeviceRuleKey =:frmDeviceRuleKey ) " +
            "order by entity.id desc "
    ) List<FRMDeviceRuleDetail> findFRMDeviceRuleDetailByFilterCriteria(
			@Param("frmDeviceRuleKey") FRMDeviceRuleKey frmDeviceRuleKey,
			Pageable sort);

    @Query("select count(entity) from FRMDeviceRuleDetail entity WHERE" +
            "(:frmDeviceRuleKey is null or entity.frmDeviceRuleKey =:frmDeviceRuleKey ) " +
            "order by entity.id desc "
    ) Integer countFRMDeviceRuleDetailByFilterCriteria(
			@Param("frmDeviceRuleKey") FRMDeviceRuleKey frmDeviceRuleKey
	);

    @Query("select count(entity) from FRMDeviceRuleDetail entity WHERE" +
            " entity.frmDeviceRuleKey =:frmDeviceRuleKey and entity.priority = :priority "
    ) Integer countFRMDeviceRuleDetailByFRMDeviceRuleKeyAndPriority(
            @Param("frmDeviceRuleKey") FRMDeviceRuleKey frmDeviceRuleKey,@Param("priority") String priority
    );

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////

    @Query("select distinct count(entity) from FRMDeviceRuleDetail entity WHERE entity.frmDeviceRuleKey = :frmDeviceRuleKey" )
    Integer countDistinctByTransactionTypeRuleKey(@Param("frmDeviceRuleKey") FRMDeviceRuleKey frmDeviceRuleKey);


}
