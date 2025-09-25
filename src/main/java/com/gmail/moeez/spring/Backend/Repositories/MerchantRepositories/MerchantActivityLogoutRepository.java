package com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories;

import com.gmail.moeez.spring.Backend.Models.Merchants.MerchantActivityLogout;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface MerchantActivityLogoutRepository extends JpaRepository<MerchantActivityLogout,Long> {


    @Query("select entity from MerchantActivityLogout entity " +
            "WHERE" +
            "(:mobileNumber is null or entity.mw_mobilenumber = :mobileNumber)" +
            "order by entity.id desc"
    )
    List<MerchantActivityLogout> findByCLAFilterCriteria(
            @Param("mobileNumber") String mobileNumber,
            Pageable pageable
    );

    @Query("select count(entity) from MerchantActivityLogout entity " +
            "WHERE " +
            "(:mobileNumber is null or entity.mw_mobilenumber = :mobileNumber)"
    )
    Integer countByCLAFilterCriteria(
            @Param("mobileNumber") String mobileNumber
    );


}







