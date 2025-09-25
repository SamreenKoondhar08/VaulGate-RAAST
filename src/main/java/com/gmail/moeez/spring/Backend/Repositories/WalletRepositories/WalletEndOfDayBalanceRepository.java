package com.gmail.moeez.spring.Backend.Repositories.WalletRepositories;

import com.gmail.moeez.spring.Backend.Models.Wallet.WalletEODBalance;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface WalletEndOfDayBalanceRepository extends JpaRepository<WalletEODBalance, Long> {

    @Query("select walletEODBalance from WalletEODBalance walletEODBalance "
            + " WHERE"

//            "((:eodStartDate is null or :eodEndDate is null) or "
//            + "walletEODBalance.dateTime between :eodStartDate and :eodEndDate)"

            + " (:eodStartDate is null  or walletEODBalance.startEOD >= :eodStartDate)"
            + "and (:eodEndDate is null  or walletEODBalance.endEOD < :eodEndDate)"

    )List<WalletEODBalance> findByFilterCriteria(   @Param("eodStartDate") String eodStartDate,
                                                    @Param("eodEndDate") String eodEndDate
                                                    ,Pageable sort
    );

    @Query("select count(walletEODBalance) from WalletEODBalance walletEODBalance "
            + " WHERE"

//            "((:eodStartDate is null or :eodEndDate is null) or "
//            + "walletEODBalance.dateTime between :eodStartDate and :eodEndDate)"

            + " (:eodStartDate is null  or walletEODBalance.startEOD >= :eodStartDate)"
            + "and (:eodEndDate is null  or walletEODBalance.endEOD < :eodEndDate)"

    )Integer countFindByFilterCriteria(     @Param("eodStartDate") String eodStartDate,
                                            @Param("eodEndDate") String eodEndDate
    //                                     ,Pageable sort

    );


}
