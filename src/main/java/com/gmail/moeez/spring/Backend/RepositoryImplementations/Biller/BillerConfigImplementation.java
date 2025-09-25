package com.gmail.moeez.spring.Backend.RepositoryImplementations.Biller;

import com.gmail.moeez.spring.Backend.Models.Biller.BillerConfiguration;
import com.gmail.moeez.spring.Backend.Models.NetworkTransactions.NetworkTransactions;
import com.gmail.moeez.spring.Backend.Repositories.BillerRepository.BillerConfigurationRepository;
import com.gmail.moeez.spring.Backend.Repositories.NetworkTransactionsRepository.NetworkTransactionsRepository;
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
 * Created by Dawood on 3/18/2020.
 */
@Service
public class BillerConfigImplementation {

    @Autowired
    private BillerConfigurationRepository billerConfigurationRepository;

    public BillerConfigImplementation(BillerConfigurationRepository billerConfigurationRepository) {
        this.billerConfigurationRepository = billerConfigurationRepository;
    }

    public List<BillerConfiguration> findAllBillerConfigurations(){
        return this.billerConfigurationRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

//    public List<BillerConfiguration> findAllBillerConfigurations(
//            @Param("offset") Integer offset,
//            @Param("limit")Integer limit,
//            @Param("sortOrders") List<GridSortFields>sortFields,
//            @Param("billerName")String billerName,
//            @Param("channel")String channel,
//            @Param("currency")String currency
//    ){
//
//        return this.billerConfigurationRepository.findAllBillerConfigurations(billerName,channel,currency,
//                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
//    }
//
//    public Integer countAll(@Param("billerName")String billerName,
//                            @Param("channel")String channel,
//                            @Param("currency")String currency){
//        return this.billerConfigurationRepository.countAllBillerConfigurations(billerName,channel,currency);
//    }


    public List<BillerConfiguration> findAllBillerConfiguration(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("billerName")String billerName
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.billerConfigurationRepository.findAllBillerConfiguration(billerName, pageable);
    }

    public Integer countAll(@Param("billerName")String billerName){
        return this.billerConfigurationRepository.countAllBillerConfiguration(billerName);
    }



    public BillerConfiguration save(BillerConfiguration billerConfiguration){
        return this.billerConfigurationRepository.save(billerConfiguration);
    }
}
