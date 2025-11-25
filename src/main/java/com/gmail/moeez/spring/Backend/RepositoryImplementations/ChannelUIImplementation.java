package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Repositories.ChannelUIRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChannelUIImplementation {
    @Autowired
    private ChannelUIRepository channelUIRepository;

    public ChannelUIImplementation(ChannelUIRepository channelUIRepository) {
        this.channelUIRepository = channelUIRepository;
    }

    public List<ChannelUI> findAllChannelUI(){
        return this.channelUIRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<ChannelUI> findAllChannelUI(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("channelIdOrName")String channelIdOrName
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.channelUIRepository.findAllChannelUI(channelIdOrName, pageable);
    }

    public Integer countAll(@Param("channelIdOrName")String channelIdOrName){
        return this.channelUIRepository.countAllBy(channelIdOrName);
    }

//    public List<ChannelUI> findAllChannelConfigurationUI(
//            @Param("offset") Integer offset,
//            @Param("limit")Integer limit,
//            @Param("sortOrders") List<GridSortFields>sortFields,
//            @Param("channelName")String channelName,
//            @Param("channelIp")String channelIp
//    ){
//
//        return this.channelUIRepository.findAllChannelConfigurationUI(channelName,channelIp,
//                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
//    }
//
//    public Integer countAllChannelConfigurationUI(@Param("channelName")String channelName,
//                            @Param("channelIp")String channelIp){
//        return this.channelUIRepository.countAllChannelConfigurationUI(channelName,channelIp);
//    }

    public ChannelUI save(ChannelUI channelUI){
        return this.channelUIRepository.save(channelUI);
    }

    public List<ChannelUI> findAllChannelConfigurationUI(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("channelIp")String channelIp,
            @Param("channelPort")String channelPort
    ){

        return this.channelUIRepository.findAllChannelConfigurationUI(channelIp,channelPort,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAllChannelConfigurationUI(@Param("channelIp")String channelIp,
                                                  @Param("channelPort")String channelPort){
        return this.channelUIRepository.countAllChannelConfigurationUI(channelIp,channelPort);
    }


    ///////////////////////////////////////////////////////////


    public ChannelUI findById(@Param("id")long id){
        return this.channelUIRepository.findByid(id);
    }

    ///////////////////////////////////////////////////////////

}



