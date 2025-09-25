package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserPwdPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
//public interface repSchedulerDefinitionRepository extends CrudRepository<RepSchedulerDefinition, Long> {
public interface UserPwdPolicyRepository extends JpaRepository<User, Long> {

    @Query("select userPwdPolicy from UserPwdPolicy userPwdPolicy WHERE" +
            " (:policyCode is null or userPwdPolicy.policyCode = :policyCode)"
    )
    UserPwdPolicy findByCode(@Param("policyCode") String policyCode);

    @Query("select userPwdPolicy from UserPwdPolicy userPwdPolicy WHERE" +
            " (:policyType is null or userPwdPolicy.policyType = :policyType)"
    )
    List<UserPwdPolicy> findByType(@Param("policyType") String policyType);



    @Query("select userPasswordHistory from UserPwdPolicy userPasswordHistory " +
            "WHERE" +
            " (:policyName is null or userPasswordHistory.policyName like :policyName)" +
            " and (:policyType is null or userPasswordHistory.policyType = :policyType)" +
            " and (:isApplicable is null or userPasswordHistory.isApplicable = :isApplicable)" +
            " and ((:creationDateFrom is null or :creationDateTo is null) or userPasswordHistory.creationDate between :creationDateFrom and :creationDateTo)"
    )
    List<UserPwdPolicy> findByCriteria(@Param("policyName") String policyName,
                                       @Param("policyType") String policyType,
                                       @Param("isApplicable") Boolean isApplicable,
                                       @Param("creationDateFrom") String creationDateFrom ,
                                       @Param("creationDateTo") String creationDateTo );


    @Query("select count(userPasswordHistory) from UserPwdPolicy userPasswordHistory " +
            "WHERE" +
            " (:policyName is null or userPasswordHistory.policyName like :policyName)" +
            " and (:policyType is null or userPasswordHistory.policyType = :policyType)" +
            " and (:isApplicable is null or userPasswordHistory.isApplicable = :isApplicable)" +
            " and ((:creationDateFrom is null or :creationDateTo is null) or userPasswordHistory.creationDate between :creationDateFrom and :creationDateTo)"
    )
    Long countByCriteria(@Param("policyName") String policyName,
                         @Param("policyType") String policyType,
                         @Param("isApplicable") Boolean isApplicable,
                         @Param("creationDateFrom") String creationDateFrom ,
                         @Param("creationDateTo") String creationDateTo );
}
