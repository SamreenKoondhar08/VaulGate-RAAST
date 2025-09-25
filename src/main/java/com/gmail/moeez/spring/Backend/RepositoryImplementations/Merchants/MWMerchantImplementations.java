package com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants;

import com.gmail.moeez.spring.Backend.Models.Merchants.MWMerchant;
import com.gmail.moeez.spring.Backend.Models.Merchants.MWMerchantSessionLog;
import com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories.MWMerchantRepository;
import com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories.MWMerchantSessionLogRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MWMerchantImplementations {

    @Autowired
    private MWMerchantRepository mwMerchantRepository;

    @Autowired
    private MWMerchantSessionLogRepository mwMerchantSessionLogRepository;

    public List<MWMerchant> findMWMerchantsByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("username") String username,
            @Param("businessname") String businessname,
            @Param("emailaddress") String emailaddress,
            @Param("MobileNumber") String MobileNumber,
            @Param("merchantid") String merchantid,
            @Param("merchantcode") String merchantcode
    ){
        return this.mwMerchantRepository.findByFilterCriteria(
                username,
                businessname,
                emailaddress,
                MobileNumber,
                merchantid,
                merchantcode,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }

    public Integer countMWMerchantsSessionByFilterCriteria(
            @Param("username") String username,
            @Param("businessname") String businessname,
            @Param("emailaddress") String emailaddress,
            @Param("MobileNumber") String MobileNumber,
            @Param("merchantid") String merchantid,
            @Param("merchantcode") String merchantcode
    ){
        return this.mwMerchantRepository.countByFilterCriteria(
                username,
                businessname,
                emailaddress,
                MobileNumber,
                merchantid,
                merchantcode
        );
    }

    public List<MWMerchantSessionLog> findMWMerchantsSessionByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("username") String username,
            @Param("businessname") String businessname,
            @Param("MobileNumber") String MobileNumber,
            @Param("merchantid") String merchantid,
            @Param("merchantcode") String merchantcode,
            @Param("token") String token
    ){
        return this.mwMerchantSessionLogRepository.findByFilterCriteria(
                username,
                businessname,
                MobileNumber,
                merchantid,
                merchantcode,
                token,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }

    public Integer countMWMerchantsByFilterCriteria(
            @Param("username") String username,
            @Param("businessname") String businessname,
            @Param("MobileNumber") String MobileNumber,
            @Param("merchantid") String merchantid,
            @Param("merchantcode") String merchantcode,
            @Param("token") String token
    ){
        return this.mwMerchantSessionLogRepository.countByFilterCriteria(
                username,
                businessname,
                MobileNumber,
                merchantid,
                merchantcode,
                token
        );
    }


    /////////////////////////////////////// Babar Added on 15/09/22 ///////////////////////////////


    public  MWMerchantSessionLog save(@Param("merchantSessionLog") MWMerchantSessionLog merchantSessionLog){

        return  this.mwMerchantSessionLogRepository.save(merchantSessionLog);
    }

    /////////////////////////////////////// Babar Added on 15/09/22 ///////////////////////////////



}
