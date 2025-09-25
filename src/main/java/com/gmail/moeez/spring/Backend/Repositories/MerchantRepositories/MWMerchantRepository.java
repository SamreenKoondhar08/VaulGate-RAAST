package com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories;

import com.gmail.moeez.spring.Backend.Models.Merchants.MWMerchant;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface MWMerchantRepository extends JpaRepository<MWMerchant, Long> {

    @Query("select entity from MWMerchant entity " +
            "WHERE" +
            " (:username is null or entity.username like (:username))" +
            " and (:businessname is null or entity.businessname like (:businessname))" +
            " and (:emailaddress is null or entity.emailaddress like (:emailaddress))" +
            "and (:MobileNumber is null or entity.mobilenumber = :MobileNumber)" +
            "and (:merchantid is null or entity.merchantid = :merchantid)" +
            "and (:merchantcode is null or entity.merchantcode = :merchantcode)" +
            " order by entity.id desc"
    )
    List<MWMerchant> findByFilterCriteria(@Param("username") String username,
                                          @Param("businessname") String businessname,
                                          @Param("emailaddress") String emailaddress,
                                          @Param("MobileNumber") String MobileNumber,
                                          @Param("merchantid") String merchantid,
                                          @Param("merchantcode") String merchantcode,
                                          Pageable pageable
    );

    @Query("select count(entity) from MWMerchant entity " +
            "WHERE" +
            " (:username is null or entity.username like (:username))" +
            " and (:businessname is null or entity.businessname like (:businessname))" +
            " and (:emailaddress is null or entity.emailaddress like (:emailaddress))" +
            "and (:MobileNumber is null or entity.mobilenumber = :MobileNumber)" +
            "and (:merchantid is null or entity.merchantid = :merchantid)" +
            "and (:merchantcode is null or entity.merchantcode = :merchantcode)"
    )
    Integer countByFilterCriteria(@Param("username") String username,
                                  @Param("businessname") String businessname,
                                  @Param("emailaddress") String emailaddress,
                                  @Param("MobileNumber") String MobileNumber,
                                  @Param("merchantid") String merchantid,
                                  @Param("merchantcode") String merchantcode
    );

}
