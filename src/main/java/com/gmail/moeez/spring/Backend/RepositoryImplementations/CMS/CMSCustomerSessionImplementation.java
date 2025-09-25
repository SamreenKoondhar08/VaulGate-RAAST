package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSessionLog;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerSessionRepository;
import org.springframework.stereotype.Service;

import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CMSCustomerSessionImplementation {


    @Autowired
    private CMSCustomerSessionRepository customerSessionRepository;

    public List<MWCustomerSessionLog> findMWMerchantsByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("username") String username,
            @Param("customerId") String customerId,
            @Param("mobileNumber") String mobileNumber
    ){
        return this.customerSessionRepository.findByFilterCriteria(
                username,
                customerId,
                mobileNumber,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }

    public Integer countMWMerchantsSessionByFilterCriteria(
            @Param("username") String username,
            @Param("customerId") String customerId,
            @Param("mobileNumber") String mobileNumber
    ){
        return this.customerSessionRepository.countByFilterCriteria(
                username,
                customerId,
                mobileNumber
        );
    }


    public MWCustomerSessionLog save(@Param("mwCustomerSessionLog")MWCustomerSessionLog mwCustomerSessionLog){

        return this.customerSessionRepository.save(mwCustomerSessionLog);

    }



}


