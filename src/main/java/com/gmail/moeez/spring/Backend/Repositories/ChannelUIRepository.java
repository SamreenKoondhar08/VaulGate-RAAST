package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface ChannelUIRepository extends JpaRepository<ChannelUI, Long> {
    List<ChannelUI> findAll();

    @Query("select channel from ChannelUI channel " +
            "where (:channelIdOrName is null or lower(channel.channelName) like lower(concat('%', :channelIdOrName, '%'))" +
//            " or channel.channelId = :channelIdOrName " +
            ")"
    )
    List<ChannelUI> findAllChannelUI(
            @Param("channelIdOrName")String channelIdOrName,
            Pageable pageable);

    @Query("select count(channel) from ChannelUI channel " +
            "where (:channelIdOrName is null or lower(channel.channelName) like lower(concat('%', :channelIdOrName, '%'))" +
//            " or channel.channelId = :channelIdOrName " +
            ")"
    )
    Integer countAllBy( @Param("channelIdOrName")String channelIdOrName);


//    @Query("select channel from ChannelUI channel " +
//            "where (:channelName is null or lower(channel.channelName) like lower(concat('%', :channelName, '%'))" +
//            "and (:channelIp is null or channel.ip = :channelIp)" +
//            ")"
//    )
//    List<ChannelUI> findAllChannelConfigurationUI(
//            @Param("channelName")String channelName,
//            @Param("channelIp")String channelIp,
//            Pageable pageable);
//
//    @Query("select count(channel) from ChannelUI channel " +
//            "where (:channelName is null or lower(channel.channelName) like lower(concat('%', :channelName, '%'))" +
//            "and (:channelIp is null or channel.ip = :channelIp)" +
//            ")"
//    )
//    Integer countAllChannelConfigurationUI( @Param("channelName")String channelName,
//                        @Param("channelIp")String channelIp);


    @Query("select channel from ChannelUI channel " +
            "WHERE (:channelIp is null or channel.ip = :channelIp) " +
            "and (:channelPort is null or channel.port = :channelPort) " +
            "and channel.ui_flag = '1' " +
            "order by channel.id desc"
    )

    List<ChannelUI> findAllChannelConfigurationUI(
            @Param("channelIp")String channelIp,
            @Param("channelPort")String channelPort,
            Pageable pageable);

    @Query("select count(channel) from ChannelUI channel " +
            "WHERE (:channelIp is null or channel.ip = :channelIp) " +
            "and (:channelPort is null or channel.port = :channelPort) " +
            "and channel.ui_flag = '1' " +
            "order by channel.id desc"
    )


    Integer countAllChannelConfigurationUI(
            @Param("channelIp")String channelIp,
            @Param("channelPort")String channelPort);



    //////////////////////////////////////////////////////////////////


    @Query("select channel from ChannelUI channel " +
            "WHERE (channel.id=:id)"
    )
    ChannelUI findByid(@Param("id") long id);


    //////////////////////////////////////////////////////////////////
    ChannelUI findByChannelName(String name);

}

