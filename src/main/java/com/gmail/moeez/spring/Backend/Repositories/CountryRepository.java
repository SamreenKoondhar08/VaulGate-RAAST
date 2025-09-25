package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.contact.Country;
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
public interface CountryRepository extends JpaRepository<Country, Long> {
        List<Country> findAll();

        @Query("select country from Country country " +
                " where (:name is null or country.name = :name" +
                ")"
        )
        List<Country> findAllCountries(@Param("name") String name, Pageable pageable);

        @Query("select count(country) from Country country " +
                " where (:name is null or country.name = :name" +
                ")"
        )
        Integer countAllBy(@Param("name") String name);

        @Query("select country.name from Country country " +
                " where (country.code = :countryCode" +
                ")"
        )
        String findCountryByCode(@Param("countryCode") Long countryCode);
}
