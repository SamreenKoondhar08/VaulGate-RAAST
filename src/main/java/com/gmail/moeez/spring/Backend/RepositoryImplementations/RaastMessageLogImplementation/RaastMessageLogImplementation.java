package com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastMessageLogImplementation;

import com.gmail.moeez.spring.Backend.Models.RaastMessageLog.RaastMessageLog;
import com.gmail.moeez.spring.Backend.Repositories.RaastMessageLogRepository.RaastMessageLogRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


/**
 * Created by Samreen Koondhar on 2025/10/28.
 * Implementation class for RAAST_MESSAGE_LOG repository operations.
 */

@Service
public class RaastMessageLogImplementation {

    @Autowired
    private RaastMessageLogRepository raastMessageLogRepository;

    /**
     * Finds RAAST message logs based on search filters with pagination and sorting.
     */
    public List<RaastMessageLog> findRaastMessageLogsForSearch(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
            @Param("traceRefNum") String traceRefNum,
            @Param("msgType") String msgType,
            @Param("logDateStart") LocalDate logDateStart,
            @Param("logDateEnd") LocalDate logDateEnd
    ) {

        return this.raastMessageLogRepository.findRaastMessageLogsByFilters(
                traceRefNum,
                msgType,
                logDateStart,
                logDateEnd,
                new OffsetBasedPageRequest(
                        offset,
                        limit,
                        Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }

    /**
     * Counts the total number of RAAST message logs matching the search filters.
     */
    public Long countRaastMessageLogsForSearch(
            @Param("traceRefNum") String traceRefNum,
            @Param("msgType") String msgType,
            @Param("logDateStart") LocalDate logDateStart,
            @Param("logDateEnd") LocalDate logDateEnd
    ) {

        return this.raastMessageLogRepository.countRaastMessageLogsByFilters(
                traceRefNum,
                msgType,
                logDateStart,
                logDateEnd
        );
    }

    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen---
    /**
     * Retrieves all RAAST message logs matching the filters for bulk download (no pagination).
     */
    public List<RaastMessageLog> findAllRaastMessageLogsForDownload(
            @Param("traceRefNum") String traceRefNum,
            @Param("msgType") String msgType,
            @Param("logDateStart") LocalDate logDateStart,
            @Param("logDateEnd") LocalDate logDateEnd
    ) {

        return this.raastMessageLogRepository.findAllRaastMessageLogsForDownload(
                traceRefNum,
                msgType,
                logDateStart,
                logDateEnd
        );
    }
    // end ------------------------------------

}