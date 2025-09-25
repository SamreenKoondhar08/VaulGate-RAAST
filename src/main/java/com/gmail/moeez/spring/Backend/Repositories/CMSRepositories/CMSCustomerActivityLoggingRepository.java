package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CustomerActivityLogging;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Transactional
@Repository
public interface CMSCustomerActivityLoggingRepository extends JpaRepository<CustomerActivityLogging,Long> {


    @Query("select entity from CustomerActivityLogging entity " +
            "WHERE" +
            "(:mobileNumber is null or entity.mw_mobile_number = :mobileNumber)" +
            "order by entity.id desc"
    )
    List<CustomerActivityLogging> findByCLAFilterCriteria(
            @Param("mobileNumber") String mobileNumber,
            Pageable pageable
    );

    @Query("select count(entity) from CustomerActivityLogging entity " +
            "WHERE " +
            "(:mobileNumber is null or entity.mw_mobile_number = :mobileNumber)"
    )
    Integer countByCLAFilterCriteria(
            @Param("mobileNumber") String mobileNumber
    );



}
