package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;


import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSessionLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CMSCustomerSessionRepository extends JpaRepository<MWCustomerSessionLog, Long> {

    @Query("select entity from MWCustomerSessionLog entity " +
            "WHERE (:username is null or entity.mwCustomerSearchEntity.username = :username)" +
            "and (:customerId is null or entity.mwCustomerSearchEntity.customer_id = :customerId)" +
            "and (:mobileNumber is null or entity.mwCustomerSearchEntity.MobileNumber = :mobileNumber)" +
            "and entity.isExpired=false " +
            " order by entity.id desc"
    )
    List<MWCustomerSessionLog> findByFilterCriteria(@Param("username") String username,
                                                    @Param("customerId") String customerId,
                                                    @Param("mobileNumber") String mobileNumber,
                                                    Pageable pageable
    );

    @Query("select count(entity) from MWCustomerSessionLog entity " +
            "WHERE (:username is null or entity.mwCustomerSearchEntity.username = :username)" +
            "and (:customerId is null or entity.mwCustomerSearchEntity.customer_id = :customerId)" +
            "and (:mobileNumber is null or entity.mwCustomerSearchEntity.MobileNumber = :mobileNumber)" +
            "and entity.isExpired=false "

    )
    Integer countByFilterCriteria(@Param("username") String username,
                                  @Param("customerId") String customerId,
                                  @Param("mobileNumber") String mobileNumber
    );

}
