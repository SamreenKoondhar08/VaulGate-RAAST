package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.Fraud.FRMResponse;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Repositories.FraudRepository.FRMResponseRepository;
import com.gmail.moeez.spring.Backend.Repositories.TransactionCodeRepository;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FRMResponseImplementation {

    @Autowired
    public FRMResponseRepository frmResponseRepository;

    public FRMResponseImplementation() {
    }

    public List<FRMResponse> findAllFRMResponse(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("codeOrDescription") String codeOrDescription
    ){ return this.frmResponseRepository.findAllFRMResponse(codeOrDescription, new OffsetBasedPageRequest(offset, limit)); }

    public Integer countAllFRMResponseInIntegers(@Param("codeOrDescription") String codeOrDescription){
        return this.frmResponseRepository.countAllBy(codeOrDescription);
    }

}
