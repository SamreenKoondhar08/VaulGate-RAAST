package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.contact.State;
import com.gmail.moeez.spring.Backend.Repositories.StateRepository;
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
public class StateImplementation {
    @Autowired
    private StateRepository stateRepository;

    public StateImplementation(StateRepository stateRepository) {
        this.stateRepository = stateRepository;
    }

    public List<State> findAllStates(){
        return this.stateRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }


    public List<State> findAllStatesByCountry(String countryCode){
        return this.stateRepository.findAllStatesByCountry(countryCode);
    }

    public List<State> findAllStates(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("name") String name,
            @Param("country") long country

    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        //stateList.stream().map(x -> x.getCountry().equals(country));
        return this.stateRepository.findAllStates(name,country, pageable);
    }

    public Integer countAll(@Param("name") String name,@Param("country") long country){
        return this.stateRepository.countAllBy(name,country);
    }
}
