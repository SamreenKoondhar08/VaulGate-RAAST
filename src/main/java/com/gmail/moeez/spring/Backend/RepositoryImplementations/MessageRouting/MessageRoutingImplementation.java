package com.gmail.moeez.spring.Backend.RepositoryImplementations.MessageRouting;

import com.gmail.moeez.spring.Backend.Models.MessageRouting.MessageRoutingUI;
import com.gmail.moeez.spring.Backend.Repositories.MessageRoutingRepository.MessageRoutingRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 3/4/2020.
 */
@Service
public class MessageRoutingImplementation {

    @Autowired
    private MessageRoutingRepository messageRoutingRepository;

    public MessageRoutingImplementation(MessageRoutingRepository messageRoutingRepository) {
        this.messageRoutingRepository = messageRoutingRepository;
    }

    public List<MessageRoutingUI> findAllMessageRoutes(){
        return this.messageRoutingRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<MessageRoutingUI> findAllMessageRoutes(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("bin")String bin,
            @Param("mti")String mti
    ){

        return this.messageRoutingRepository.findAllMessageRoutes(bin,mti,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(@Param("bin")String bin, @Param("mti")String mti){
        return this.messageRoutingRepository.countAllMessageRoutes(bin,mti);
    }

    public MessageRoutingUI save(MessageRoutingUI messageRoutingUI){
        return this.messageRoutingRepository.save(messageRoutingUI);
    }
}
