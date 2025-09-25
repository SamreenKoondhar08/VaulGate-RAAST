package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.AdvertisementConfiguration.AdvertisementConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 4/3/2020.
 */
@Transactional
@Repository
public interface AdvertisementConfigRepository extends JpaRepository<AdvertisementConfig, Long> {
        List<AdvertisementConfig> findAll();

        @Query("select entity from AdvertisementConfig entity " +
                " where (:customerType is null or lower(entity.customerType) like lower(:customerType))"
                + "order by entity.id desc"
        )
        List<AdvertisementConfig> findAllAdvertisementConfig(@Param("customerType")String customerType,
                                         Pageable pageable);

        @Query("select count(entity) from AdvertisementConfig entity " +
                " where (:customerType is null or lower(entity.customerType) like lower(:customerType))"
                + "order by entity.id desc"
        )
        Integer countAllBy(  @Param("customerType")String customerType);
}
