package com.gmail.moeez.spring.Backend.Repositories.NetworkTransactionsRepository;


import com.gmail.moeez.spring.Backend.Models.Merchants.MRMMerchant;
import com.gmail.moeez.spring.Backend.Models.NetworkTransactions.NetworkTransactions;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/11/2020.
 */
@Transactional
@Repository
public interface NetworkTransactionsRepository extends JpaRepository<NetworkTransactions, Long> {

    List<NetworkTransactions> findAll();

    @Query("select networktransactions from NetworkTransactions networktransactions " +
            "where ((:srcChannel is null or networktransactions.srcChannel.channelName like concat('%', :srcChannel, '%'))" +
            "and (:destChannel is null or networktransactions.destChannel.channelName like concat('%', :destChannel, '%'))" +
            ")"
    )
    List<NetworkTransactions> findAllNetworkTransactions(
            @Param("srcChannel")String srcChannel,
            @Param("destChannel")String destChannel,
            Pageable pageable);

    @Query("select count(networktransactions) from NetworkTransactions networktransactions " +
            "where ((:srcChannel is null or networktransactions.srcChannel.channelName like concat('%', :srcChannel, '%'))" +
            "and (:destChannel is null or networktransactions.destChannel.channelName like concat('%', :destChannel, '%'))" +
            ")"
    )
    Integer countAllNetworkTransactions( @Param("srcChannel")String srcChannel, @Param("destChannel")String destChannel);
}
