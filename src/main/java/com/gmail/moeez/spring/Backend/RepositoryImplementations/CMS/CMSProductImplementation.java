package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSProductRepository;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CMSProductImplementation {
    @Autowired
    private CMSProductRepository cmsProductRepository;

    public CMSProductImplementation(CMSProductRepository cmsProductRepository) {
        this.cmsProductRepository = cmsProductRepository;
    }

    public List<CMSProduct> findAllCMSProduct(){
        return this.cmsProductRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<CMSProduct> findAllCMSProduct(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("productIdOrProductName") String productIdOrProductName
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.cmsProductRepository.findAllCMSProduct(productIdOrProductName, pageable);
    }

    public Integer countAll(
            @Param("productIdOrProductName") String productIdOrProductName
    ){
        return this.cmsProductRepository.countAllBy(productIdOrProductName);
    }
}
