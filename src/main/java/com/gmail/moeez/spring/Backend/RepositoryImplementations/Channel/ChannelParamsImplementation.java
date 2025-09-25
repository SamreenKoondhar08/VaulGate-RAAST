package com.gmail.moeez.spring.Backend.RepositoryImplementations.Channel;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelParams;
import com.gmail.moeez.spring.Backend.Repositories.ChannelRepositories.ChannelParamsRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 2/28/2020.
 */
@Service
public class ChannelParamsImplementation {

        @Autowired
        private ChannelParamsRepository channelParamsRepository;

        public ChannelParamsImplementation(ChannelParamsRepository channelParamsRepository) {
            this.channelParamsRepository = channelParamsRepository;
        }

        public List<ChannelParams> findAllChannelParams(){
            return this.channelParamsRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        }


    public List<ChannelParams> findAllChannelParams(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("channelIp")String channelIp
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.channelParamsRepository.findAllChannelParams(channelIp, pageable);
    }

    public Integer countAllChannelParams(@Param("channelIp")String channelIp){
        return this.channelParamsRepository.countAllBy(channelIp);
    }


        public List<ChannelParams> findAllChannelParams(
                @Param("offset") Integer offset,
                @Param("limit")Integer limit,
                @Param("sortOrders") List<GridSortFields>sortFields,
                @Param("channelIp")String channelIp,
                @Param("channelPort")String channelPort
        ){

            return this.channelParamsRepository.findAllChannelParams(channelIp,channelPort,
                    new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
        }

        public Integer countAll(@Param("channelIp")String channelIp,@Param("channelPort")String channelPort){
            return this.channelParamsRepository.countAllBy(channelIp,channelPort);
        }

    public ChannelParams save(ChannelParams channelParams){
        return this.channelParamsRepository.save(channelParams);
    }

}
