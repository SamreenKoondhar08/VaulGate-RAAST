package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.contact.State;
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
public interface StateRepository extends JpaRepository<State, Long> {
       // List<State> findAll();

        @Query("select state from State state " +
                " where (state.country = :country" +
                ")"
        )
        List<State> findAllStatesByCountry(@Param("country") String country);


        @Query("select state from State state " +
                " where ((:name is null or state.name = :name)" +
                " and state.country.code = :country" +
                ")"
        )
        List<State> findAllStates(@Param("name") String name,
                                  @Param("country") long country,
                                   Pageable pageable);

        @Query("select count(state) from State state " +
                " where ((:name is null or state.name = :name)" +
                " and state.country.code = :country" +
                ")"
        )
        Integer countAllBy(@Param("name") String name,@Param("country") long country);
}

