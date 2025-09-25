package com.gmail.moeez.spring.Backend.RepositoryImplementations.WalletEndOfDay;

import com.gmail.moeez.spring.Backend.Models.Wallet.WalletEODBalance;
import com.gmail.moeez.spring.Backend.Repositories.WalletRepositories.WalletEndOfDayBalanceRepository;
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
public class WalletEndOfDayBalanceImplementation {
    @Autowired
    private WalletEndOfDayBalanceRepository walletEndOfDayBalanceRepository;

    public WalletEndOfDayBalanceImplementation() {
    }

    public WalletEndOfDayBalanceImplementation(WalletEndOfDayBalanceRepository walletEndOfDayBalanceRepository) {
        this.walletEndOfDayBalanceRepository= walletEndOfDayBalanceRepository;
    }

    public List<WalletEODBalance> findWalletEndOfDayBalanceByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("eodStartDate") String eodStartDate,
            @Param("eodEndDate") String eodEndDate
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
        return this.walletEndOfDayBalanceRepository.findByFilterCriteria(eodStartDate, eodEndDate, pageable);
    }

    public Integer countFindWalletEndOfDayBalanceByFilterCriteria(
            @Param("eodStartDate") String eodStartDate,
            @Param("eodEndDate") String eodEndDate
    ){
        return this.walletEndOfDayBalanceRepository.countFindByFilterCriteria(eodStartDate, eodEndDate);
    }



}
