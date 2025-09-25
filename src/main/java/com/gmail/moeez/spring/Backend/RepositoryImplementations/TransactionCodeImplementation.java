package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Repositories.TransactionCodeRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionCodeImplementation {
    @Autowired
    private TransactionCodeRepository transactionCodeRepository;

    public TransactionCodeImplementation(TransactionCodeRepository transactionCodeRepository) {
        this.transactionCodeRepository = transactionCodeRepository;
    }

    public List<TransactionCode> findAllTransactionCode(){
        return this.transactionCodeRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<TransactionCode> findAllNetworkTransactionsByCode(@Param("txnCode") List<String> codes){
        return this.transactionCodeRepository.findAllByCode(codes);
    }

    public TransactionCode findByTransactionCode(@Param("transactionCode") String transactionCode){
        return this.transactionCodeRepository.findByTransactionCode(transactionCode);
    }

    public List<TransactionCode> findAllTransactionCode(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("txnCodeOrTxnName") String txnCodeOrTxnName
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.transactionCodeRepository.findAllTransactionCode(txnCodeOrTxnName, pageable);
    }

    public Integer countAll(@Param("txnCodeOrTxnName") String txnCodeOrTxnName){
        return this.transactionCodeRepository.countAllBy(txnCodeOrTxnName);
    }

    //Transaction Type Data Provider, only financial transactions i-e : Is_Financial = 1

    public List<TransactionCode> findAllTransactionType(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("txnCodeOrTxnName") String txnCodeOrTxnName
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.transactionCodeRepository.findAllTransactionType(txnCodeOrTxnName, pageable);
    }

    public Integer countAllTransactionType(@Param("txnCodeOrTxnName") String txnCodeOrTxnName){
        return this.transactionCodeRepository.countAllByTransactionType(txnCodeOrTxnName);
    }


}
