package com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastRejectCodeImplementation;

import com.gmail.moeez.spring.Backend.Models.RaastRejectCode.RaastRejectCode;
import com.gmail.moeez.spring.Backend.Repositories.RaastRejectCodeRepo.RaastRejectCodeRepo;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RaastRejectCodeImplementation {

    @Autowired
    private RaastRejectCodeRepo raastRejectCodeRepository;


    public List<RaastRejectCode> findRaastRejectCodesForSearch(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
            @Param("systemRespCodeFilter") String systemRespCodeFilter, // New Parameter
            @Param("codeFilter") String codeFilter,                     // New Parameter
            @Param("descriptionFilter") String descriptionFilter         // New Parameter
    ) {

        // findRaastRejectCodesByAllFilters method ko call kiya gaya
        return this.raastRejectCodeRepository.findRaastRejectCodesByAllFilters(
                systemRespCodeFilter,
                codeFilter,
                descriptionFilter,
                new OffsetBasedPageRequest(
                        offset,
                        limit,
                        Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }


    public Integer countRaastRejectCodesForSearch(
            @Param("systemRespCodeFilter") String systemRespCodeFilter,
            @Param("codeFilter") String codeFilter,
            @Param("descriptionFilter") String descriptionFilter
    ) {

        return this.raastRejectCodeRepository.countRaastRejectCodesByAllFilters(
                systemRespCodeFilter,
                codeFilter,
                descriptionFilter
        );
    }

    // --- Bulk Export/Download Service Method Added by Samreen Koondhar on 05/11/2025 ---
    /**
     * Finds all Raast Reject Codes based on provided filters for bulk download.
     */
    public List<RaastRejectCode> findAllRaastRejectCodeForDownload(
            @Param("systemRespCodeFilter") String systemRespCodeFilter,
            @Param("codeFilter") String codeFilter,
            @Param("descriptionFilter") String descriptionFilter
    ) {
        return this.raastRejectCodeRepository.findAllForDownload(
                systemRespCodeFilter,
                codeFilter,
                descriptionFilter
        );
    }
    // end --------------------------------------------------------------------------------

}