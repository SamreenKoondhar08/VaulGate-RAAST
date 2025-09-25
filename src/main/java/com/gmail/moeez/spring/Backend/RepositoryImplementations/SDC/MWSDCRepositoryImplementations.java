package com.gmail.moeez.spring.Backend.RepositoryImplementations.SDC;

import com.gmail.moeez.spring.Backend.Models.SDC.MWSDC;
import com.gmail.moeez.spring.Backend.Models.SDC.MWSDCSessionLog;
import com.gmail.moeez.spring.Backend.Repositories.SDCRepositories.MWSDCSessionLogRepository;
import com.gmail.moeez.spring.Backend.Repositories.SDCRepositories.SDCRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MWSDCRepositoryImplementations {

    @Autowired
    private SDCRepository sdcRepository;

    @Autowired
    private MWSDCSessionLogRepository mwsdcSessionLogRepository;

    public List<MWSDC> findMWSDCByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("username") String username,
            @Param("businessname") String businessname,
            @Param("emailaddress") String emailaddress,
            @Param("MobileNumber") String MobileNumber,
            @Param("sdcid") String sdcid,
            @Param("sdccode") String sdccode
    ){
        return this.sdcRepository.findByFilterCriteria(
                username,
                businessname,
                emailaddress,
                MobileNumber,
                sdcid,
                sdccode,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }

    public Integer countMWSDCByFilterCriteria(
            @Param("username") String username,
            @Param("businessname") String businessname,
            @Param("emailaddress") String emailaddress,
            @Param("MobileNumber") String MobileNumber,
            @Param("sdcid") String sdcid,
            @Param("sdccode") String sdccode
    ){
        return this.sdcRepository.countByFilterCriteria(
                username,
                businessname,
                emailaddress,
                MobileNumber,
                sdcid,
                sdccode
        );
    }

    public List<MWSDCSessionLog> findMWSDCSessionByFilterCriteria(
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
        return this.mwsdcSessionLogRepository.findByFilterCriteria(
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

    public Integer countMWSDCSessionByFilterCriteria(
            @Param("username") String username,
            @Param("businessname") String businessname,
            @Param("MobileNumber") String MobileNumber,
            @Param("merchantid") String merchantid,
            @Param("merchantcode") String merchantcode,
            @Param("token") String token
    ){
        return this.mwsdcSessionLogRepository.countByFilterCriteria(
                username,
                businessname,
                MobileNumber,
                merchantid,
                merchantcode,
                token
        );
    }

    public MWSDCSessionLog save (@Param("mwsdcSessionLog") MWSDCSessionLog mwsdcSessionLog) {

        return  this.mwsdcSessionLogRepository.save(mwsdcSessionLog);
    }


}
