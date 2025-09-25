package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CustomerSendPINHistory;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.User.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Transactional
@Repository
public interface CMSCustomerSendPINHistoryRepository extends JpaRepository<CustomerSendPINHistory, Long> {

//////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * Note: Customer Send PIN History List
     * @param user
     * @param pinSendFromDate
     * @param pinSendToDate
     * @param sort
     * @return
     */

    @Query("select entity from CustomerSendPINHistory entity "
            + " WHERE" +
            " (:user is null or entity.user = :user) " +
            "and (:mwCustomer is null or entity.mwCustomer = :mwCustomer)" +
            "and (:pinSendFromDate is null  or entity.pinSendDate >= :pinSendFromDate)" +
            "and (:pinSendToDate is null  or entity.pinSendDate < :pinSendToDate)" +
            "and (:mwCustomer is null or entity.mwCustomer = :mwCustomer)" +
            "order by entity.id desc "

    )
    List<CustomerSendPINHistory> findCustomerSendPINHistoryByFilter(
            @Param("user") User user,
            @Param("mwCustomer") MWCustomer mwCustomer,
            @Param("pinSendFromDate") LocalDateTime pinSendFromDate,
            @Param("pinSendToDate") LocalDateTime pinSendToDate,
            Pageable sort
    );

    @Query("select count(entity) from CustomerSendPINHistory entity "
            + " WHERE" +
            " (:user is null or entity.user = :user) " +
            "and (:mwCustomer is null or entity.mwCustomer = :mwCustomer)" +
            "and (:pinSendFromDate is null  or entity.pinSendDate >= :pinSendFromDate)" +
            "and (:pinSendToDate is null  or entity.pinSendDate < :pinSendToDate)" +
            "and (:mwCustomer is null or entity.mwCustomer = :mwCustomer)" +
            "order by entity.id desc "

    )Integer countCustomerSendPINHistoryByFilter(
            @Param("user") User user,
            @Param("mwCustomer") MWCustomer mwCustomer,
            @Param("pinSendFromDate") LocalDateTime pinSendFromDate,
            @Param("pinSendToDate") LocalDateTime pinSendToDate
    );

    /////////////////////////////////////////////////////////////////////////////////////////////
}
