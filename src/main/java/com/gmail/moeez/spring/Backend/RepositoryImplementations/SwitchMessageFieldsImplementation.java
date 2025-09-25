package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.SwitchMessageFields;
import com.gmail.moeez.spring.Backend.Repositories.SwitchMessageFieldsRepository;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 3/30/2020.
 */
@Service
public class SwitchMessageFieldsImplementation {

    @Autowired
    private SwitchMessageFieldsRepository switchMessageFieldsRepository;

    public SwitchMessageFieldsImplementation(SwitchMessageFieldsRepository switchMessageFieldsRepository) {
        this.switchMessageFieldsRepository = switchMessageFieldsRepository;
    }

    public List<SwitchMessageFields> findAllSwitchMessageFields(){
        return this.switchMessageFieldsRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }


    public SwitchMessageFields findByFieldCode(@Param("fieldsCode") String fieldsCode){
        return this.switchMessageFieldsRepository.findByFieldCode(fieldsCode);
    }

    public List<SwitchMessageFields> findAllSwitchMessageFields(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("fieldName")String fieldName
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.switchMessageFieldsRepository.findAllSwitchMessageFields(fieldName, pageable);
    }

    public Integer countAll(@Param("fieldName")String fieldName){
        return this.switchMessageFieldsRepository.countAll(fieldName);
    }

}
