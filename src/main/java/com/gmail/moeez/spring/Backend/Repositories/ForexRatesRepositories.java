package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.ForexRates.ForexRates;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/4/2020.
 */
@Transactional
@Repository
public interface ForexRatesRepositories extends JpaRepository<ForexRates, Long> {

    List<ForexRates> findAll();

        @Query("select forex from ForexRates forex " +
                "where ((:currency is null or forex.currency = :currency)" +
                ")"
        )
        List<ForexRates> findAllForexRates(
                @Param("currency")String currency,
                Pageable pageable);
        @Query("select count(forex) from ForexRates forex " +
                "where ((:currency is null or forex.currency = :currency)" +
                ")"
        )
        Integer countAllForexRates( @Param("currency")String currency);

}
