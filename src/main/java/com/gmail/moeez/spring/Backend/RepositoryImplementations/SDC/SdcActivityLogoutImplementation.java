package com.gmail.moeez.spring.Backend.RepositoryImplementations.SDC;


import com.gmail.moeez.spring.Backend.Models.SDC.SdcActivityLogout;
import com.gmail.moeez.spring.Backend.Repositories.SDCRepositories.SDCActivityLogoutRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SdcActivityLogoutImplementation {

    @Autowired
    private SDCActivityLogoutRepository sdcActivityLoggingRepository;

    public SdcActivityLogout save(@Param("sdcActivityLogout") SdcActivityLogout sdcActivityLogout) {

        return this.sdcActivityLoggingRepository.save(sdcActivityLogout);

     }


    public List<SdcActivityLogout> findMWCLAByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("mobileNumber") String mobileNumber
    ){
        return this.sdcActivityLoggingRepository.findByCLAFilterCriteria(
                mobileNumber,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }

    public Integer countCLAByFilterCriteria(
            @Param("mobileNumber") String mobileNumber
    ){
        return this.sdcActivityLoggingRepository.countByCLAFilterCriteria(
                mobileNumber
        );
    }



}