package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSAccountType;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMIWallet;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSTransactionLedgerMap;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSAccountTypeRepository;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSTransactionLedgerMapRepository;
import com.gmail.moeez.spring.Backend.Repositories.TransactionLogRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CMSTransactionLedgerMapImplementation {
    @Autowired
    private CMSTransactionLedgerMapRepository cmsTransactionLedgerMapRepository;

    @Autowired
    private CMSAccountTypeRepository cmsAccountTypeRepository;

    public CMSTransactionLedgerMapImplementation() {
    }

    public List<CMSTransactionLedgerMap> findCMSTransactionLedgerMapByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("rrn") String rrn,
            @Param("debitAccountType") CMSAccountType debitAccountType,
            @Param("creditAccountType") CMSAccountType creditAccountType,
            @Param("cmsemiWallet") CMSEMIWallet cmsemiWallet
    ){
        return this.cmsTransactionLedgerMapRepository.findByFilterCriteria(
                rrn,
                debitAccountType,
                creditAccountType,
                cmsemiWallet,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindCMSTransactionLedgerMapByFilterCriteria(
            @Param("rrn") String rrn,
            @Param("debitAccountType") CMSAccountType debitAccountType,
            @Param("creditAccountType") CMSAccountType creditAccountType,
            @Param("cmsemiWallet") CMSEMIWallet cmsemiWallet
    ){
        return this.cmsTransactionLedgerMapRepository.countFindByFilterCriteria(
                rrn,
                debitAccountType,
                creditAccountType,
                cmsemiWallet
        );

    }

    public CMSTransactionLedgerMap save(CMSTransactionLedgerMap cmsTransactionLedgerMap){
        return this.cmsTransactionLedgerMapRepository.save(cmsTransactionLedgerMap);
    }


    //Get All CMS Account Types for Drop Down purposes
    public List<CMSAccountType> findAllCMSAccountType(){
        return this.cmsAccountTypeRepository.findAll();
    }

}
