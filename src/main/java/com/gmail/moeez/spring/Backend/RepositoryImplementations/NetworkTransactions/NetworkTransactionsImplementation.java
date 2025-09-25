package com.gmail.moeez.spring.Backend.RepositoryImplementations.NetworkTransactions;


import com.gmail.moeez.spring.Backend.Models.NetworkTransactions.NetworkTransactions;
import com.gmail.moeez.spring.Backend.Repositories.NetworkTransactionsRepository.NetworkTransactionsRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import javax.websocket.server.ServerEndpoint;
import java.util.List;

/**
 * Created by Dawood on 3/11/2020.
 */
@Service
public class NetworkTransactionsImplementation {

    @Autowired
    private NetworkTransactionsRepository networkTransactionsRepository;

    public NetworkTransactionsImplementation(NetworkTransactionsRepository networkTransactionsRepository) {
        this.networkTransactionsRepository = networkTransactionsRepository;
    }

    public List<NetworkTransactions> findAllNetworkTransactions(){
        return this.networkTransactionsRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<NetworkTransactions> findAllNetworkTransactions(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("srcChannel")String srcChannel,
            @Param("destChannel")String destChannel
    ){

        return this.networkTransactionsRepository.findAllNetworkTransactions(srcChannel,destChannel,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(@Param("srcChannel")String srcChannel, @Param("destChannel")String destChannel){
        return this.networkTransactionsRepository.countAllNetworkTransactions(srcChannel,destChannel);
    }

    public NetworkTransactions save(NetworkTransactions networkTransactions){
        return this.networkTransactionsRepository.save(networkTransactions);
    }
}
