package com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants;

import com.gmail.moeez.spring.Backend.Models.Merchants.MRMMerchant;
import com.gmail.moeez.spring.Backend.Models.Merchants.MerchantCategory;
import com.gmail.moeez.spring.Backend.Models.contact.State;
import com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories.MRMMerchantRepository;
import com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories.MerchantCategoryRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 3/9/2020.
 */

    @Service
    public class MerchantCategoryImplementation {


        @Autowired
        private MerchantCategoryRepository merchantCategoryRepository;

        public MerchantCategoryImplementation(MerchantCategoryRepository merchantCategoryRepository) {
            this.merchantCategoryRepository = merchantCategoryRepository;
        }

//        public List<MerchantCategory> findAllCategores(){
//            return this.mrmMerchantRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
//        }

    public List<MerchantCategory> findAllMerchantCategories(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("name") String name
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        //stateList.stream().map(x -> x.getCountry().equals(country));
        return this.merchantCategoryRepository.findAllMerchantCategories(name, pageable);
    }

    public Integer countAll(@Param("name") String name){
        return this.merchantCategoryRepository.countAll(name);
    }

}
