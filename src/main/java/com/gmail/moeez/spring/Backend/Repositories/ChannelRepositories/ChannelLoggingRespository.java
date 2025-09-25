package com.gmail.moeez.spring.Backend.Repositories.ChannelRepositories;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelLogging;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface ChannelLoggingRespository extends JpaRepository<ChannelLogging,Long> {

    @Query("select channel from ChannelLogging channel " +
            "WHERE (:channelIp is null or channel.newIp = :channelIp) " +
            "and (:channelPort is null or channel.newPort = :channelPort) " +
            "order by channel.id desc"
    )
    List<ChannelLogging> findAllChannelConfigurationLogging(
            @Param("channelIp")String channelIp,
            @Param("channelPort")String channelPort,
            Pageable pageable);


    @Query("select count(channel) from ChannelLogging channel " +
            "WHERE (:channelIp is null or channel.newIp = :channelIp) " +
            "and (:channelPort is null or channel.newPort = :channelPort) " +
            "order by channel.id desc"
    )
    Integer countAllChannelConfigurationLogging(
            @Param("channelIp")String channelIp,
            @Param("channelPort")String channelPort);



}
