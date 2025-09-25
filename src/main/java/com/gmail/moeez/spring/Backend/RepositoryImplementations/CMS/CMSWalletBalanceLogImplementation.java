package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSWalletBalanceLog;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSWalletBalanceLogRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CMSWalletBalanceLogImplementation {
    @Autowired
    CMSWalletBalanceLogRepository cmsWalletBalanceLogRepository;

    public CMSWalletBalanceLogImplementation() {
    }

    public CMSWalletBalanceLogImplementation(CMSWalletBalanceLogRepository cmsWalletBalanceLogRepository) {
        this.cmsWalletBalanceLogRepository = cmsWalletBalanceLogRepository;
    }

    public List<CMSWalletBalanceLog> findCMSEMICustomerByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("account") String account,
            @Param("linkedAccount") String linkedAccount,
            @Param("emiWallet") String emiWallet,
            @Param("rrn") String rrn,
            @Param("channel") ChannelUI channel
    ){
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
        return this.cmsWalletBalanceLogRepository.findByFilterCriteria(
                account,
                linkedAccount,
                emiWallet,
                rrn,
                channel,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindCMSEMICustomerByFilterCriteria(
            @Param("account") String account,
            @Param("linkedAccount") String linkedAccount,
            @Param("emiWallet") String emiWallet,
            @Param("rrn") String rrn,
            @Param("channel") ChannelUI channel
            ){
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
        return this.cmsWalletBalanceLogRepository.countFindByFilterCriteria(
                account,
                linkedAccount,
                emiWallet,
                rrn,
                channel
        );

    }


}
