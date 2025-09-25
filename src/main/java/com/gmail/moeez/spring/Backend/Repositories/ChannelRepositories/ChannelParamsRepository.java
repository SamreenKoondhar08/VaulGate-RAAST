package com.gmail.moeez.spring.Backend.Repositories.ChannelRepositories;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelParams;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created by Dawood on 2/28/2020.
 */
@Transactional
@Repository
public interface ChannelParamsRepository extends JpaRepository<ChannelParams, Long> {
//    List<ChannelParams> findAll();

    @Query("select channel from ChannelParams channel " +
            "where ((:channelIp is null or channel.ip = :channelIp)" +
            ")"
    )
    List<ChannelParams> findAllChannelParams(
            @Param("channelIp")String channelIp,
            Pageable pageable);

    //    @Query("select count(channel) from ChannelParams channel " +
//            "where (:channelIp is null or channel.ip like concat('%', :channelIp, '%')" +
////            " or channel.channelId = :channelIdOrName " +
//            ")"
    @Query("select count(channel) from ChannelParams channel " +
            "where ((:channelIp is null or channel.ip = :channelIp)" +
            ")"
    )
    Integer countAllBy( @Param("channelIp")String channelIp);



    @Query("select channel from ChannelParams channel " +
            "where ((:channelIp is null or channel.ip = :channelIp)" +
            "and (:channelPort is null or channel.port = :channelPort)" +
            ")"
    )
    List<ChannelParams> findAllChannelParams(
            @Param("channelIp")String channelIp,
            @Param("channelPort")String channelPort,
            Pageable pageable);

//    @Query("select count(channel) from ChannelParams channel " +
//            "where (:channelIp is null or channel.ip like concat('%', :channelIp, '%')" +
////            " or channel.channelId = :channelIdOrName " +
//            ")"
    @Query("select count(channel) from ChannelParams channel " +
        "where ((:channelIp is null or channel.ip = :channelIp)" +
            "and (:channelPort is null or channel.port = :channelPort)" +
        ")"
    )
    Integer countAllBy( @Param("channelIp")String channelIp,@Param("channelPort")String channelPort);
}

