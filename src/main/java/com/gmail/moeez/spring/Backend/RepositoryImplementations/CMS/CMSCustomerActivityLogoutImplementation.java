package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;


import com.gmail.moeez.spring.Backend.Models.CustomerActivityLogout;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerActivityLogoutRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CMSCustomerActivityLogoutImplementation {

    @Autowired
    private CMSCustomerActivityLogoutRepository cmsCustomerActivityLogout;

    public CustomerActivityLogout save(@Param("customerActivityLogout") CustomerActivityLogout customerActivityLogout){

      return this.cmsCustomerActivityLogout.save(customerActivityLogout);

    }

    public List<CustomerActivityLogout> findMWCLAByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("mobileNumber") String mobileNumber
    ){
        return this.cmsCustomerActivityLogout.findByCLAFilterCriteria(
                mobileNumber,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }

    public Integer countCLAByFilterCriteria(
            @Param("mobileNumber") String mobileNumber
    ){
        return this.cmsCustomerActivityLogout.countByCLAFilterCriteria(
                mobileNumber
        );
    }


}
