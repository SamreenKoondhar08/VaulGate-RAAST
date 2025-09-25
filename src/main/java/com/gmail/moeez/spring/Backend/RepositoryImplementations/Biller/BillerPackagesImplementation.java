package com.gmail.moeez.spring.Backend.RepositoryImplementations.Biller;

import com.gmail.moeez.spring.Backend.Models.Biller.BillerPackages;
import com.gmail.moeez.spring.Backend.Repositories.BillerRepository.BillerPackageRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 3/19/2020.
 */
@Service
public class BillerPackagesImplementation {

    @Autowired
    private BillerPackageRepository billerPackageRepository;

    public BillerPackagesImplementation(BillerPackageRepository billerPackageRepository) {
        this.billerPackageRepository = billerPackageRepository;
    }

    public List<BillerPackages> findAllBillerPackages(){
        return this.billerPackageRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<BillerPackages> findAllBillerPackages(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("packageName")String packageName,
            @Param("billerID")String billerID,
            @Param("currency")String currency
    ){

        return this.billerPackageRepository.findAllBillerPackages(packageName,billerID,currency,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(@Param("packageName")String packageName,
                            @Param("billerID")String billerID,
                            @Param("currency")String currency){
        return this.billerPackageRepository.countAllBillerPackages(packageName,billerID,currency);
    }

    public BillerPackages save(BillerPackages billerPackages){
        return this.billerPackageRepository.save(billerPackages);
    }
}
