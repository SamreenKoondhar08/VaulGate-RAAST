package com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories;

import com.gmail.moeez.spring.Backend.Models.Merchants.MRMMerchant;
import com.gmail.moeez.spring.Backend.Models.MessageRouting.MessageRoutingUI;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/5/2020.
 */
@Transactional
@Repository
    public interface MRMMerchantRepository extends JpaRepository<MRMMerchant, Long> {

             List<MRMMerchant> findAll();


            @Query("select merchant from MRMMerchant merchant " +
                    "WHERE" +
                    " (:merchantId is null or merchant.merchantID = :merchantId)" +
                    "and (:merchantName is null or merchant.merchantName like concat('%', :merchantName, '%'))" +
                    "and (:legalName is null or merchant.legalName like concat('%', :legalName, '%'))" +
                    "and (:accountNumber is null or merchant.accountNumber = :accountNumber)" +
                    "and (:accountTitle is null or merchant.accountTitle like concat('%', :accountTitle, '%'))" +
                    "and (:makerCheckerStatus is null or merchant.mccStatus = :makerCheckerStatus)" +
                    "and (:isOnline is null or merchant.isOnline = :isOnline)" +
                    "and (merchant.merchantType = :merchantType)" +
                    "order by merchant.id desc"
                   )
              List<MRMMerchant> findAllMerchants(
                @Param("merchantId")String merchantId,
                @Param("merchantName")String merchantName,
                @Param("legalName")String legalName,
                @Param("accountNumber")String accountNumber,
                @Param("accountTitle")String accountTitle,
                @Param("makerCheckerStatus")String makerCheckerStatus,
                @Param("isOnline")String isOnline,
                @Param("merchantType")String merchantType,
                Pageable pageable);

              @Query("select count(merchant) from MRMMerchant merchant " +
                "WHERE" +
                " (:merchantId is null or merchant.merchantID = :merchantId)" +
                "and (:merchantName is null or merchant.merchantName like concat('%', :merchantName, '%'))" +
                "and (:legalName is null or merchant.legalName like concat('%', :legalName, '%'))" +
                "and (:accountNumber is null or merchant.accountNumber = :accountNumber)" +
                "and (:accountTitle is null or merchant.accountTitle like concat('%', :accountTitle, '%'))" +
                "and (:makerCheckerStatus is null or merchant.mccStatus = :makerCheckerStatus)" +
                "and (:isOnline is null or merchant.isOnline = :isOnline)" +
                "and (merchant.merchantType = :merchantType)" +
                "order by merchant.id desc"
                )
             Integer countAllMerchants(@Param("merchantId")String merchantId,
                                     @Param("merchantName")String merchantName,
                                     @Param("legalName")String legalName,
                                     @Param("accountNumber")String accountNumber,
                                     @Param("accountTitle")String accountTitle,
                                     @Param("makerCheckerStatus")String makerCheckerStatus,
                                     @Param("isOnline")String isOnline,
                                     @Param("merchantType")String merchantType
                                    );

            @Query("select merchant from MRMMerchant merchant " +
                    "WHERE" +
                    " (:merchantId is null or merchant.merchantID = :merchantId)" +
                    "and (:merchantName is null or merchant.merchantName like concat('%', :merchantName, '%'))" +
                    "and (:legalName is null or merchant.legalName like concat('%', :legalName, '%'))" +
                    "and (:accountNumber is null or merchant.accountNumber = :accountNumber)" +
                    "and (:accountTitle is null or merchant.accountTitle like concat('%', :accountTitle, '%'))" +
                    "and (:makerCheckerStatus is null or merchant.mccStatus = :makerCheckerStatus)" +
                    "and (:isOnline is null or merchant.isOnline = :isOnline)" +
                    "and (merchant.merchantType = :merchantType)" +
                    "order by merchant.id desc"
            )
            List<MRMMerchant> findAllMerchantsBranch(
                    @Param("merchantId")String merchantId,
                    @Param("merchantName")String merchantName,
                    @Param("legalName")String legalName,
                    @Param("accountNumber")String accountNumber,
                    @Param("accountTitle")String accountTitle,
                    @Param("makerCheckerStatus")String makerCheckerStatus,
                    @Param("isOnline")String isOnline,
                    @Param("merchantType")String merchantType,
                    Pageable pageable);

            @Query("select count(merchant) from MRMMerchant merchant " +
                    "WHERE" +
                    " (:merchantId is null or merchant.merchantID = :merchantId)" +
                    "and (:merchantName is null or merchant.merchantName like concat('%', :merchantName, '%'))" +
                    "and (:legalName is null or merchant.legalName like concat('%', :legalName, '%'))" +
                    "and (:accountNumber is null or merchant.accountNumber = :accountNumber)" +
                    "and (:accountTitle is null or merchant.accountTitle like concat('%', :accountTitle, '%'))" +
                    "and (:makerCheckerStatus is null or merchant.mccStatus = :makerCheckerStatus)" +
                    "and (:isOnline is null or merchant.isOnline = :isOnline)" +
                    "and (merchant.merchantType = :merchantType)" +
                    " order by merchant.id desc"
            )
            Integer countAllMerchantsBranch(@Param("merchantId")String merchantId,
                                      @Param("merchantName")String merchantName,
                                      @Param("legalName")String legalName,
                                      @Param("accountNumber")String accountNumber,
                                      @Param("accountTitle")String accountTitle,
                                      @Param("makerCheckerStatus")String makerCheckerStatus,
                                      @Param("isOnline")String isOnline,
                                      @Param("merchantType")String merchantType);


            @Query("select merchant from MRMMerchant merchant " +
                    "WHERE" +
                    " (:merchantId is null or merchant.merchantID = :merchantId)" +
                    "and (:merchantName is null or merchant.merchantName like concat('%', :merchantName, '%'))" +
                    "and (:legalName is null or merchant.legalName like concat('%', :legalName, '%'))" +
                    "and (:accountNumber is null or merchant.accountNumber = :accountNumber)" +
                    "and (:accountTitle is null or merchant.accountTitle like concat('%', :accountTitle, '%'))" +
                    "and (:makerCheckerStatus is null or merchant.mccStatus = :makerCheckerStatus)" +
                    "and (:isOnline is null or merchant.isOnline = :isOnline)" +
                    "and (merchant.merchantType = :merchantType)" +
                    "order by merchant.id desc"
            )
            List<MRMMerchant> findAllMerchantsShop(
                    @Param("merchantId")String merchantId,
                    @Param("merchantName")String merchantName,
                    @Param("legalName")String legalName,
                    @Param("accountNumber")String accountNumber,
                    @Param("accountTitle")String accountTitle,
                    @Param("makerCheckerStatus")String makerCheckerStatus,
                    @Param("isOnline")String isOnline,
                    @Param("merchantType")String merchantType,
                    Pageable pageable);

            @Query("select count(merchant) from MRMMerchant merchant " +
                    "WHERE" +
                    " (:merchantId is null or merchant.merchantID = :merchantId)" +
                    "and (:merchantName is null or merchant.merchantName like concat('%', :merchantName, '%'))" +
                    "and (:legalName is null or merchant.legalName like concat('%', :legalName, '%'))" +
                    "and (:accountNumber is null or merchant.accountNumber = :accountNumber)" +
                    "and (:accountTitle is null or merchant.accountTitle like concat('%', :accountTitle, '%'))" +
                    "and (:makerCheckerStatus is null or merchant.mccStatus = :makerCheckerStatus)" +
                    "and (:isOnline is null or merchant.isOnline = :isOnline)" +
                    "and (merchant.merchantType = :merchantType)" +
                    "order by merchant.id desc"
            )
            Integer countAllMerchantsShop(@Param("merchantId")String merchantId,
                                            @Param("merchantName")String merchantName,
                                            @Param("legalName")String legalName,
                                            @Param("accountNumber")String accountNumber,
                                            @Param("accountTitle")String accountTitle,
                                            @Param("makerCheckerStatus")String makerCheckerStatus,
                                            @Param("isOnline")String isOnline,
                                            @Param("merchantType")String merchantType);

            @Query("select merchants from MRMMerchant merchants " +
                    "where ((:merchantName is null or merchants.merchantName = :merchantName)" +
                    "and merchants.merchantType = :merchantType" +
                    ")"
            )
            List<MRMMerchant> findAllMerchants(
                    @Param("merchantName")String merchantName,
                    @Param("merchantType")String merchantType,
                    Pageable pageable);

            @Query("select count(merchants) from MRMMerchant merchants " +
                    "where ((:merchantName is null or merchants.merchantName = :merchantName)" +
                    "and merchants.merchantType = :merchantType" +
                    ")"
            )
            Integer countAllMerchants( @Param("merchantName")String merchantName,@Param("merchantType")String merchantType);


            @Query("select entity from MRMMerchant entity where entity.id = :id")
            MRMMerchant findMerchantById(@Param ("id") Long id);


            @Query("select entity from MRMMerchant entity where entity.merchantID = :parentMerchantId")
            MRMMerchant findMerchantByMerchantId(@Param ("parentMerchantId") String parentMerchantId);


        @Query(value = "select MRM_MERCHANT_ID_SEQ.nextval from dual", nativeQuery = true)
        Long getMerchantsSeq();

}

