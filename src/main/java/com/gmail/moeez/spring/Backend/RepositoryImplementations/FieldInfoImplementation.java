package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Repositories.FraudRepository.FieldInfoRepository;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import com.gmail.moeez.spring.Backend.Models.Fraud.FieldInfo;
import java.util.List;

@Service
public class FieldInfoImplementation {
    @Autowired
    private FieldInfoRepository fieldInfoRepository;

    public FieldInfoImplementation() {
    }

    public FieldInfoImplementation(FieldInfoRepository fieldInfoRepository) {
        this.fieldInfoRepository = fieldInfoRepository;
    }

    public List<FieldInfo> findAllFieldInfo(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("fieldIdOrName") String fieldIdOrName
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);

        return this.fieldInfoRepository.findAllFieldInfo(fieldIdOrName, pageable);
    }

    public Integer countAll(@Param("fieldIdOrName") String fieldIdOrName){
        return this.fieldInfoRepository.countAllBy(fieldIdOrName);
    }
}
