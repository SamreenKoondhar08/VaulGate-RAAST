package com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants;


import com.gmail.moeez.spring.Backend.Models.Merchants.MerchantActivityLogout;
import com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories.MerchantActivityLogoutRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MerchantActivityLogoutImplementation {

    @Autowired
    private MerchantActivityLogoutRepository merchantActivityLogoutRepository;

    public MerchantActivityLogout save(@Param("merchantActivityLogout") MerchantActivityLogout merchantActivityLogout){

        return this.merchantActivityLogoutRepository.save(merchantActivityLogout);

}



    public List<MerchantActivityLogout> findMWCLAByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("mobileNumber") String mobileNumber
    ){
        return this.merchantActivityLogoutRepository.findByCLAFilterCriteria(
                mobileNumber,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }

    public Integer countCLAByFilterCriteria(
            @Param("mobileNumber") String mobileNumber
    ){
        return this.merchantActivityLogoutRepository.countByCLAFilterCriteria(
                mobileNumber
        );
    }



}
