package com.gmail.moeez.spring.Backend.RepositoryImplementations.PACSConfigurationImplementation;


import com.gmail.moeez.spring.Backend.Models.PACSConfiguration.PACSConfiguration;
import com.gmail.moeez.spring.Backend.Repositories.PACSConfigurationRepository.PACSConfigurationRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Samreen Koondhar on 2025/09/29.
 */
@Service
public class PACSConfigurationImplementation {

    @Autowired
    private PACSConfigurationRepository pacsConfigurationRepository;

    public PACSConfigurationImplementation(PACSConfigurationRepository pacsConfigurationRepository) {
        this.pacsConfigurationRepository = pacsConfigurationRepository;
    }

    public List<PACSConfiguration> findAllPACSConfig(){

        return this.pacsConfigurationRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }


    public List<PACSConfiguration> findAllPACSConfig(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            // Filter fields jo image mein the
            @Param("reqType") String reqType,
            @Param("origMsgType") String origMsgType,
            @Param("tranStatus") String tranStatus,
            @Param("reasonCode") String reasonCode,
            @Param("isEnabled") Integer isEnabled,
            @Param("actionRevert") Integer actionRevert
    ){

        return this.pacsConfigurationRepository.findAllPACSConfig(
                reqType,
                origMsgType,
                tranStatus,
                reasonCode,
                isEnabled,
                actionRevert,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }


    public Integer countAll(@Param("reqType") String reqType,
                            @Param("origMsgType") String origMsgType,
                            @Param("tranStatus") String tranStatus,
                            @Param("reasonCode") String reasonCode,
                            @Param("isEnabled") Integer isEnabled,
                            @Param("actionRevert") Integer actionRevert){
        return this.pacsConfigurationRepository.countAllBy(
                reqType,
                origMsgType,
                tranStatus,
                reasonCode,
                isEnabled,
                actionRevert);
    }

    // Save/Update method
    public PACSConfiguration save(PACSConfiguration pacsConfiguration){
        return this.pacsConfigurationRepository.save(pacsConfiguration);
    }
}