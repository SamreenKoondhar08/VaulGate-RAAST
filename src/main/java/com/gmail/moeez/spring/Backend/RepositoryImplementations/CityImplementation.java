package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.contact.City;
import com.gmail.moeez.spring.Backend.Repositories.CityRepository;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 3/6/2020.
 */
@Service
public class CityImplementation {
//
        @Autowired
        private CityRepository cityRepository;

        public CityImplementation(CityRepository cityRepository) {
            this.cityRepository = cityRepository;
        }

        public List<City> findAllCities(){
            return this.cityRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        }

        public List<City> findAllCities(
                @Param("offset") Integer offset,
                @Param("limit")Integer limit,
                @Param("name") String name,
                @Param("state") long state

        ){
            Pageable pageable = new OffsetBasedPageRequest(offset, limit);
            return this.cityRepository.findAllCities(name,state, pageable);
        }

        public Integer countAll(@Param("name") String name,
                                @Param("state") long state){
            return this.cityRepository.countAllBy(name,state);
        }
}
