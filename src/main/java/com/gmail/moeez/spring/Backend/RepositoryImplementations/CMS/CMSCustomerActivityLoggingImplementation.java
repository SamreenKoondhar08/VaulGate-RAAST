package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;


import com.gmail.moeez.spring.Backend.Models.CustomerActivityLogging;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerActivityLoggingRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CMSCustomerActivityLoggingImplementation {

    @Autowired
    private CMSCustomerActivityLoggingRepository cmsCustomerActivityLoggingRepository;

    public CustomerActivityLogging save(@Param("") CustomerActivityLogging customerActivityLogging){

      return   this.cmsCustomerActivityLoggingRepository.save(customerActivityLogging);
    }


    public List<CustomerActivityLogging> findMWCLAByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("mobileNumber") String mobileNumber
    ){
        return this.cmsCustomerActivityLoggingRepository.findByCLAFilterCriteria(
                mobileNumber,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }

    public Integer countCLAByFilterCriteria(
            @Param("mobileNumber") String mobileNumber
    ){
        return this.cmsCustomerActivityLoggingRepository.countByCLAFilterCriteria(
                mobileNumber
        );
    }



}
