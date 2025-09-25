package com.gmail.moeez.spring.Backend.RepositoryImplementations.MRMSettlementBank;

import com.gmail.moeez.spring.Backend.Models.Merchants.MRMSettlementBank;
import com.gmail.moeez.spring.Backend.Repositories.MRMSettlementRepository.MRMSettlementBankRepository;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 3/6/2020.
 */
@Service
public class MRMSettlementBankImplementation {
    @Autowired
    private MRMSettlementBankRepository mrmSettlementBankRepository;

    public List<MRMSettlementBank> findAllMRMSettlementBank(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("bankname") String bankname
    ){
        return this.mrmSettlementBankRepository.findAllMRMSettlementBank(bankname, new OffsetBasedPageRequest(offset, limit));
    }

    public Integer countAll(
            @Param("bankname") String bankname
    ){
        return this.mrmSettlementBankRepository.countAllBy(bankname);
    }
}
