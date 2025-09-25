package com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories;

import com.gmail.moeez.spring.Backend.Models.Merchants.MWMerchantSessionLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface MWMerchantSessionLogRepository extends JpaRepository<MWMerchantSessionLog, Long> {

    @Query("select entity from MWMerchantSessionLog entity " +
            "WHERE" +
            " (:username is null or entity.merchant.username like (:username))" +
            " and (:businessname is null or entity.merchant.businessname like (:businessname))" +
            "and (:MobileNumber is null or entity.merchant.mobilenumber = :MobileNumber)" +
            "and (:merchantid is null or entity.merchant.merchantid = :merchantid)" +
            "and (:merchantcode is null or entity.merchant.merchantcode = :merchantcode)" +
            "and (:token is null or entity.token = :token)" +
            "and entity.isExpired = false" +
            " order by entity.id desc"
    )
    List<MWMerchantSessionLog> findByFilterCriteria(@Param("username") String username,
                                                    @Param("businessname") String businessname,
                                                    @Param("MobileNumber") String MobileNumber,
                                                    @Param("merchantid") String merchantid,
                                                    @Param("merchantcode") String merchantcode,
                                                    @Param("token") String token,
                                                    Pageable pageable
    );

    @Query("select count(entity) from MWMerchantSessionLog entity " +
            "WHERE" +
            " (:username is null or entity.merchant.username like (:username))" +
            " and (:businessname is null or entity.merchant.businessname like (:businessname))" +
            "and (:MobileNumber is null or entity.merchant.mobilenumber = :MobileNumber)" +
            "and (:merchantid is null or entity.merchant.merchantid = :merchantid)" +
            "and (:merchantcode is null or entity.merchant.merchantcode = :merchantcode)" +
            "and entity.isExpired = false" +
            " and (:token is null or entity.token = :token)"
    )
    Integer countByFilterCriteria(@Param("username") String username,
                                  @Param("businessname") String businessname,
                                  @Param("MobileNumber") String MobileNumber,
                                  @Param("merchantid") String merchantid,
                                  @Param("merchantcode") String merchantcode,
                                  @Param("token") String token

    );

}
