package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSKycStatus;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSKycStatusRepository;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CMSKycStatusImplementation {

    @Autowired
    private CMSKycStatusRepository cmsKycStatusRepository;

    public CMSKycStatusImplementation(CMSKycStatusRepository cmsKycStatusRepository){
        this.cmsKycStatusRepository = cmsKycStatusRepository;
    }

    public CMSKycStatus findKycStatusByKey(@Param("kycstatus")String kycstatus){
        return this.cmsKycStatusRepository.findKycStatusByKey(kycstatus);
    }

    public CMSKycStatus findKycStatusByDescription(@Param("description")String description){
        return this.cmsKycStatusRepository.findKycStatusByDescription(description);
    }

    public List<CMSKycStatus> findAllCMSKycStatusByFilter(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("kycstatus") String kycstatus
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.cmsKycStatusRepository.findAllKycStatusByFilter(kycstatus, pageable);
    }

    public Integer countAllCMSKycStatusByFilter(
            @Param("kycstatus") String kycstatus
    ){
        return this.cmsKycStatusRepository.countAllKycStatusByFilter(kycstatus);
    }

}
