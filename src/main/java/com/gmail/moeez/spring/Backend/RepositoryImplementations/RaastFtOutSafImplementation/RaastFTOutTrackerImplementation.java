package com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastFtOutSafImplementation;

import com.gmail.moeez.spring.Backend.Models.RaastFtOutSaf.RaastFTOutTracker;
import com.gmail.moeez.spring.Backend.Repositories.RaastFtOutSafRepo.RaastFTOutTrackerRepo;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
/**
 * Created by Samreen Koondhar on 2025/10/1.
 */
@Service
public class RaastFTOutTrackerImplementation {

    @Autowired
    private RaastFTOutTrackerRepo raastFTOutTrackerRepository;

    private Date getEndOfDay(Date date) {
        if (date == null) return null;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTime();
    }


    public List<RaastFTOutTracker> findRaastRecordsForSearch(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
            @Param("logDateStart") Date logDateStart,
            @Param("serviceName") String serviceName,
            @Param("origDataElement") String origDataElement
    ) {
        if (serviceName != null && serviceName.trim().isEmpty()) {
            serviceName = null;
        }
        if (origDataElement != null && origDataElement.trim().isEmpty()) {
            origDataElement = null;
        }

        Date logDateEnd = getEndOfDay(logDateStart);

        return this.raastFTOutTrackerRepository.findRaastOutboundRecordsByFilters(
                logDateStart,
                logDateEnd,
                serviceName,
                origDataElement,
                new OffsetBasedPageRequest(
                        offset,
                        limit,
                        Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }


    public Integer countRaastRecordsForSearch(
            @Param("logDateStart") Date logDateStart,
            @Param("serviceName") String serviceName,
            @Param("origDataElement") String origDataElement
    ) {
        if (serviceName != null && serviceName.trim().isEmpty()) {
            serviceName = null;
        }
        if (origDataElement != null && origDataElement.trim().isEmpty()) {
            origDataElement = null;
        }

        Date logDateEnd = getEndOfDay(logDateStart);

        return this.raastFTOutTrackerRepository.countRaastOutboundRecordsByFilters(
                logDateStart,
                logDateEnd,
                serviceName,
                origDataElement
        );
    }


    /// //Added by Samreen Koondhar on 05/11/2025///////////////
    /**
     * Finds all Raast Outbound records based on filters for Bulk Download.
     */
    public List<RaastFTOutTracker> findAllRaastOutRecordsForDownload(
            Date logDateStart,
            Date logDateEnd,
            String serviceName,
            String origDataElement
    ) {

        return this.raastFTOutTrackerRepository.findAllForDownload(
                logDateStart,
                logDateEnd,
                serviceName,
                origDataElement
        );
    }
    /// ////////////////////end///////////////////////


}