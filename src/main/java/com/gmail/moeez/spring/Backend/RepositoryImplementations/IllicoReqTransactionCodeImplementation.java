package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.IllicoRequestTransactionCodes;
import com.gmail.moeez.spring.Backend.Repositories.IllicoReqTransactionCodesRepository;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IllicoReqTransactionCodeImplementation {

    @Autowired
    private IllicoReqTransactionCodesRepository illicoReqTransactionCodesRepository;

    public IllicoReqTransactionCodeImplementation(IllicoReqTransactionCodesRepository illicoReqTransactionCodesRepository) {
        this.illicoReqTransactionCodesRepository = illicoReqTransactionCodesRepository;
    }

    public List<IllicoRequestTransactionCodes> findAllTransactionCode(){
        return this.illicoReqTransactionCodesRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<IllicoRequestTransactionCodes> findAllTransactionCode(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("txnCodeOrTxnName") String txnCodeOrTxnName
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.illicoReqTransactionCodesRepository.findAllTransactionCode(txnCodeOrTxnName, pageable);
    }

    public Integer countAll(@Param("txnCodeOrTxnName") String txnCodeOrTxnName){
        return this.illicoReqTransactionCodesRepository.countAllBy(txnCodeOrTxnName);
    }


}
