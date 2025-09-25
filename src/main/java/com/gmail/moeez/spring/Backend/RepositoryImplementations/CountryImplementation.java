package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.contact.Country;
import com.gmail.moeez.spring.Backend.Repositories.CountryRepository;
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
    public class CountryImplementation {
        @Autowired
        private CountryRepository countryRepository;

        public CountryImplementation(CountryRepository countryRepository) {
            this.countryRepository = countryRepository;
        }

//        public List<Country> findAllCountries(){
//            return this.countryRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
//        }

        public List<Country> findAllCountries(
                @Param("offset") Integer offset,
                @Param("limit")Integer limit,
                @Param("name") String name
        ){
            Pageable pageable = new OffsetBasedPageRequest(offset, limit);
            return this.countryRepository.findAllCountries(name, pageable);
        }

        public Integer countAll(@Param("name") String name){
            return this.countryRepository.countAllBy(name);
        }

        public String findCountryByCode(@Param("countryCode") Long countryCode){
            return this.countryRepository.findCountryByCode(countryCode);
        }

}
