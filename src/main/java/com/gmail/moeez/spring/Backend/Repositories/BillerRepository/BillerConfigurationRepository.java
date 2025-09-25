package com.gmail.moeez.spring.Backend.Repositories.BillerRepository;

import com.gmail.moeez.spring.Backend.Models.Biller.BillerConfiguration;
import com.gmail.moeez.spring.Backend.Models.NetworkTransactions.NetworkTransactions;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/18/2020.
 */
@Transactional
@Repository
public interface BillerConfigurationRepository extends JpaRepository<BillerConfiguration, Long> {

        List<BillerConfiguration> findAll();

//        @Query("select entity from BillerConfiguration entity " +
//                "where ((:billerName is null or entity.billerName like concat('%', :billerName, '%'))" +
//                "and (:channel is null or entity.channelID.channelId = :channel) " +
//                "and (:currency is null or entity.accountCurrency = :currency) " +
//                ")"
//        )
//        List<BillerConfiguration> findAllBillerConfigurations(
//                @Param("billerName")String billerName,
//                @Param("channel")String channel,
//                @Param("currency")String currency,
//                Pageable pageable);
//
//        @Query("select count(entity) from BillerConfiguration entity " +
//                "where ((:billerName is null or entity.billerName like concat('%', :billerName, '%'))" +
//                "and (:channel is null or entity.channelID.channelId = :channel) " +
//                "and (:currency is null or entity.accountCurrency = :currency) " +
//                ")"
//        )
//        Integer countAllBillerConfigurations(@Param("billerName")String billerName,
//                                             @Param("channel")String channel,
//                                             @Param("currency")String currency);
//


        @Query("select entity from BillerConfiguration entity " +
                "where (:billerName is null or lower(entity.billerName) like lower(concat('%', :billerName, '%'))" +
                ")"
        )
        List<BillerConfiguration> findAllBillerConfiguration(
                @Param("billerName")String billerName,
                Pageable pageable);

        @Query("select count(entity) from BillerConfiguration entity " +
                "where (:billerName is null or lower(entity.billerName) like lower(concat('%', :billerName, '%'))" +
                ")"
        )
        Integer countAllBillerConfiguration( @Param("billerName")String billerName);




}
