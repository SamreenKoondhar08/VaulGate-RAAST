package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.User.PasswordHistory;
import com.gmail.moeez.spring.Backend.Models.User.UserPwdPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface PasswordHistoryRepository extends JpaRepository<UserPwdPolicy, Long> {


//    @Query("select u from User u order by u.id")
//    List<User> findAllOrderById();
//
//    @Query("select count(u) from User u")
//    Long countAllBy();

    @Query("select passwordHistory from PasswordHistory passwordHistory " +
            "WHERE" +
            " (:userId is null or passwordHistory.userId = :userId)"
            )
    List<PasswordHistory> findByUserId(@Param("userId") String userId);



    @Query("select passwordHistory from PasswordHistory passwordHistory " +
            "WHERE" +
            " (:userId is null or passwordHistory.userId like :userId)" +
            "and (:modifiedByUser is null or passwordHistory.modifiedByUser = :modifiedByUser)" +
            "and ((:pwdChangeDateFrom is null or :pwdChangeDateTo is null) or passwordHistory.passwordChangeDate between :pwdChangeDateFrom and :pwdChangeDateTo)"
    )
    List<PasswordHistory> findByCriteria(@Param("userId") String userId,
                                         @Param("modifiedByUser") String modifiedByUser,
                                         @Param("pwdChangeDateFrom") String pwdChangeDateFrom,
                                         @Param("pwdChangeDateTo") String pwdChangeDateTo );

    @Query("select count(passwordHistory) from PasswordHistory passwordHistory " +
            "WHERE" +
            " (:userId is null or passwordHistory.userId like :userId)" +
            "and (:modifiedByUser is null or passwordHistory.modifiedByUser = :modifiedByUser)" +
            "and ((:pwdChangeDateFrom is null or :pwdChangeDateTo is null) or passwordHistory.passwordChangeDate between :pwdChangeDateFrom and :pwdChangeDateTo)"
    )
    Long countByCriteria(@Param("userId") String userId,
                                         @Param("modifiedByUser") String modifiedByUser,
                                         @Param("pwdChangeDateFrom") String pwdChangeDateFrom,
                                         @Param("pwdChangeDateTo") String pwdChangeDateTo );
}
