package com.gmail.moeez.spring.Backend.RepositoryImplementations.Channel;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelLogging;
import com.gmail.moeez.spring.Backend.Repositories.ChannelRepositories.ChannelLoggingRespository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChannelLoggingImplementation {

       @Autowired
       private ChannelLoggingRespository channelLoggingRespository;

        public ChannelLogging save (@Param("channelLogging")ChannelLogging channelLogging ){

            return this.channelLoggingRespository.save(channelLogging);
        }


    public List<ChannelLogging> findAllChannelConfigurationLogging(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("channelIp")String channelIp,
            @Param("channelPort")String channelPort
    ){

        return this.channelLoggingRespository.findAllChannelConfigurationLogging(channelIp,channelPort,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }


    public Integer countAllChannelConfigurationLogging(@Param("channelIp")String channelIp,
                                                       @Param("channelPort")String channelPort){
        return this.channelLoggingRespository.countAllChannelConfigurationLogging(channelIp,channelPort);
    }

}
