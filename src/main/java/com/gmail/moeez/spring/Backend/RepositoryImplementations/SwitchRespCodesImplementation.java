package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Repositories.SwitchRespCodesRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SwitchRespCodesImplementation {
    @Autowired
    private SwitchRespCodesRepository switchRespCodesRepository;

    public SwitchRespCodesImplementation() {
    }

    public SwitchRespCodesImplementation(SwitchRespCodesRepository switchRespCodesRepository) {
        this.switchRespCodesRepository = switchRespCodesRepository;
    }

    public List<SwitchRespCodes> findAllSwitchRespCodes(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("displayName") String displayName,
            @Param("code") String code,
            @Param("englishDescription") String englishDescription
            // Removed: @Param("frenchDescription") String frenchDescription
    ){
        // Removed 'frenchDescription' from method call
        return this.switchRespCodesRepository.findAllSwitchRespCodes(displayName,code,englishDescription,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(@Param("displayName") String displayName,
                            @Param("code") String code,
                            @Param("englishDescription") String englishDescription){
        // Removed: @Param("frenchDescription") String frenchDescription){
        // Removed 'frenchDescription' from method call
        return this.switchRespCodesRepository.countAllBy(displayName,code,englishDescription);
    }


    public List<SwitchRespCodes> findAllSwitchRespCodes(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("codeOrDescription") String codeOrDescription
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);

        return this.switchRespCodesRepository.findAllSwitchRespCodes(codeOrDescription, pageable);
    }

    public Integer countAll(@Param("codeOrDescription") String codeOrDescription){
        return this.switchRespCodesRepository.countAllBy(codeOrDescription);
    }

    public SwitchRespCodes save(SwitchRespCodes switchRespCodes){
        return this.switchRespCodesRepository.save(switchRespCodes);
    }


    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----START ---

    public List<SwitchRespCodes> findAllForDownload(
            @Param("displayName") String displayName,
            @Param("code") String code,
            @Param("englishDescription") String englishDescription
    ){
        return this.switchRespCodesRepository.findAllForDownload(displayName, code, englishDescription);
    }
    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----END ---
}