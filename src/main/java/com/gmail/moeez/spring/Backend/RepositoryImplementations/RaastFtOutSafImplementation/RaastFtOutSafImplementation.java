package com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastFtOutSafImplementation;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFtOutSaf;
import com.gmail.moeez.spring.Backend.Repositories.RaastFtOutSafRepo.RaastFtOutSafRepo;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class RaastFtOutSafImplementation {

    @Autowired
    private RaastFtOutSafRepo raastFtOutSafRepository;


    public List<RaastFtOutSaf> findRaastRecordsForSearch(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
            @Param("logDateStart") Date logDateStart,
            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal
    ) {

        return this.raastFtOutSafRepository.findRaastOutboundRecordsByFilters(
                logDateStart,

                isDeleted,
                respcode,
                retransmitSignal,
                isFirstAttempt,
                txnRefNum,
                serviceName,
                isOnlyReversal,
                new OffsetBasedPageRequest(
                        offset,
                        limit,
                        Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }


    public Integer countRaastRecordsForSearch(
            @Param("logDateStart") Date logDateStart,

            @Param("isDeleted") String isDeleted,
            @Param("respcode") String respcode,
            @Param("retransmitSignal") String retransmitSignal,
            @Param("isFirstAttempt") String isFirstAttempt,
            @Param("txnRefNum") String txnRefNum,
            @Param("serviceName") String serviceName,
            @Param("isOnlyReversal") String isOnlyReversal
    ) {
        return this.raastFtOutSafRepository.countRaastOutboundRecordsByFilters(
                logDateStart,
                isDeleted,
                respcode,
                retransmitSignal,
                isFirstAttempt,
                txnRefNum,
                serviceName,
                isOnlyReversal
        );
    }

}