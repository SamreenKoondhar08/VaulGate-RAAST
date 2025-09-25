package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.AdvertisementConfiguration.AdvertisementConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.Repositories.AdvertisementConfigRepository;
import com.gmail.moeez.spring.Backend.Repositories.SmsRepository.SMSConfigRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 4/3/2020.
 */
@Service
public class AdvertisementConfigImplementation {
        @Autowired
        private AdvertisementConfigRepository advertisementConfigRepository;

        public AdvertisementConfigImplementation(AdvertisementConfigRepository advertisementConfigRepository) {
            this.advertisementConfigRepository = advertisementConfigRepository;
        }

        public List<AdvertisementConfig> findAllAdvertisementConfig(){
            return this.advertisementConfigRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        }

        public List<AdvertisementConfig> findAllAdvertisementConfig(
                @Param("offset") Integer offset,
                @Param("limit")Integer limit,
                @Param("sortOrders") List<GridSortFields>sortFields,
                @Param("customerType")String customerType
        ){

            return this.advertisementConfigRepository.findAllAdvertisementConfig(customerType,
                    new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
        }

        public Integer countAll(@Param("customerType")String customerType){
            return this.advertisementConfigRepository.countAllBy(customerType);
        }

        public AdvertisementConfig save(AdvertisementConfig advertisementConfig){
            return this.advertisementConfigRepository.save(advertisementConfig);
        }
}
