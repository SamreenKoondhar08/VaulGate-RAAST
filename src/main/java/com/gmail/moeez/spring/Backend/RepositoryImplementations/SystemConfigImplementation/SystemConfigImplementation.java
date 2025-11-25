package com.gmail.moeez.spring.Backend.RepositoryImplementations.SystemConfigImplementation;

import com.gmail.moeez.spring.Backend.Models.SystemConfig.SystemConfig;
import com.gmail.moeez.spring.Backend.Repositories.SystemConfigRepo.SystemConfigRepo;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class SystemConfigImplementation {

    @Autowired
    private SystemConfigRepo systemConfigRepository;


    public List<SystemConfig> findSystemConfigsForSearch(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
            @Param("identifier") String identifier
    ) {

        return this.systemConfigRepository.findSystemConfigsByIdentifier(
                identifier,
                new OffsetBasedPageRequest(
                        offset,
                        limit,
                        Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );
    }


    public Integer countSystemConfigsForSearch(@Param("identifier") String identifier) {
        return this.systemConfigRepository.countSystemConfigsByIdentifier(identifier);
    }
    /// //Added by Samreen Koondhar on 05/11/2025///////////////
    public List<SystemConfig> findAllSystemRecordsForDownload(
            String identifier
    ) {

        return this.systemConfigRepository.findAllForDownload(identifier);
    }
    /// ////////////////////end///////

}