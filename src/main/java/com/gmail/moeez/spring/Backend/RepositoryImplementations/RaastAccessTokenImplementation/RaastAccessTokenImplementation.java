package com.gmail.moeez.spring.Backend.RepositoryImplementations.RaastAccessTokenImplementation;

import com.gmail.moeez.spring.Backend.Models.RaastAccessToken.RaastAccessToken;
import com.gmail.moeez.spring.Backend.Repositories.RaastAccessTokenRepository.RaastAccessTokenRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Samreen Koondhar on 2025/10/1.
 */

@Service
public class RaastAccessTokenImplementation {

    @Autowired
    private RaastAccessTokenRepository raastAccessTokenRepository;


    public List<RaastAccessToken> findRaastAccessTokensForSearch(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
            @Param("createdDateStart") Long createdDateStart,
            @Param("createdDateEnd") Long createdDateEnd,
            @Param("createdTimeStart") Long createdTimeStart,
            @Param("createdTimeEnd") Long createdTimeEnd,
            @Param("isExpired") Integer isExpired
    ) {

        return this.raastAccessTokenRepository.findRaastAccessTokensByFilters(
                createdDateStart,
                createdDateEnd,
                createdTimeStart,
                createdTimeEnd,
                isExpired,
                new OffsetBasedPageRequest(
                        offset,
                        limit,
                        Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }


    public Integer countRaastAccessTokensForSearch(
            @Param("createdDateStart") Long createdDateStart,
            @Param("createdDateEnd") Long createdDateEnd,
            @Param("createdTimeStart") Long createdTimeStart,
            @Param("createdTimeEnd") Long createdTimeEnd,
            @Param("isExpired") Integer isExpired
    ) {

        return this.raastAccessTokenRepository.countRaastAccessTokensByFilters(
                createdDateStart,
                createdDateEnd,
                createdTimeStart,
                createdTimeEnd,
                isExpired
        );
    }

    /// //Added by Samreen Koondhar on 05/11/2025///////////////
    public List<RaastAccessToken> findAllRaastRecordsForDownload(
            Long createdDateStart,
            Long createdDateEnd,
            Long createdTimeStart,
            Long createdTimeEnd,
            Integer isExpired
    ) {

        return this.raastAccessTokenRepository.findAllForDownload(
                createdDateStart,
                createdDateEnd,
                createdTimeStart,
                createdTimeEnd,
                isExpired
        );
    }
    /// ////////////////////end///////

}