package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;


import com.gmail.moeez.spring.Backend.Models.CustomerActivityLogout;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CMSCustomerActivityLogoutRepository extends JpaRepository<CustomerActivityLogout,Long> {


    @Query("select entity from CustomerActivityLogout entity " +
            "WHERE" +
            "(:mobileNumber is null or entity.mw_mobilenumber = :mobileNumber)" +
            "order by entity.id desc"
    )
    List<CustomerActivityLogout> findByCLAFilterCriteria(
            @Param("mobileNumber") String mobileNumber,
            Pageable pageable
    );

    @Query("select count(entity) from CustomerActivityLogout entity " +
            "WHERE " +
            "(:mobileNumber is null or entity.mw_mobilenumber = :mobileNumber)"
    )
    Integer countByCLAFilterCriteria(
            @Param("mobileNumber") String mobileNumber
    );


}
