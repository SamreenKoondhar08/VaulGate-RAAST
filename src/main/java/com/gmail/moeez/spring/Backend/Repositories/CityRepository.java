package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.Merchants.MRMSettlementBank;
import com.gmail.moeez.spring.Backend.Models.contact.City;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/6/2020.
 */
@Transactional
@Repository
public interface CityRepository extends JpaRepository<City, Long> {

//    List<City> findAll();
//
        @Query("select distinct city from City city " +
                " where (:name is null or lower(city.name) like lower(concat('%', :name, '%'))" +
                " and city.state.code = :state" +
                ")"
        )
        List<City> findAllCities(@Param("name") String name,@Param("state") long state, Pageable pageable);

        @Query("select distinct count(city) from City city " +
                " where (:name is null or lower(city.name) like lower(concat('%', :name, '%'))" +
                " and city.state.code = :state" +
                ")"
        )
        Integer countAllBy(@Param("name") String name,@Param("state") long state);
}

