package com.gmail.moeez.spring.Backend.Repositories.WalletRepositories;

import com.gmail.moeez.spring.Backend.Models.Wallet.WalletGeneralLedger;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface WalletGeneralLedgerRepository extends JpaRepository<WalletGeneralLedger, Long> {

    @Query("select walletGeneralLedger from WalletGeneralLedger walletGeneralLedger "
            + " WHERE" +
            " (:rrn is null or walletGeneralLedger.transactionLog.rrn = :rrn)"
            + "and (:transaction is null or walletGeneralLedger.transactionName = :transaction)"

            + "and ((:transmissionDateFrom is null or :transmissionDateTo is null) or "
            + "walletGeneralLedger.transmissionDateTime between :transmissionDateFrom and :transmissionDateTo)"

//            + "and (:transmissionDateFrom is null  or walletGeneralLedger.transmissionDateTime >= :transmissionDateFrom)"
//            + "and (:transmissionDateTo is null  or walletGeneralLedger.transmissionDateTime < :transmissionDateTo)"

            + "and (:debitAccount is null or walletGeneralLedger.debitAccount in " +
            "(select cmsAccount from CMSAccount cmsAccount where (:debitAccount is null or cmsAccount.AccountNumber = :debitAccount)))"

            + "and (:creditAccount is null or walletGeneralLedger.creditAccount in " +
            "(select cmsAccount from CMSAccount cmsAccount where (:creditAccount is null or cmsAccount.AccountNumber = :creditAccount)))"

    )List<WalletGeneralLedger> findByFilterCriteria(@Param("rrn") String rrn,
                                              @Param("debitAccount") String debitAccount,
                                              @Param("creditAccount") String creditAccount,
                                              @Param("transaction") String transaction,
                                              @Param("transmissionDateFrom") String transmissionDateFrom,
                                              @Param("transmissionDateTo") String transmissionDateTo
                                                ,Pageable sort
    );

    @Query("select count(walletGeneralLedger) from WalletGeneralLedger walletGeneralLedger "
            + " WHERE" +
            " (:rrn is null or walletGeneralLedger.transactionLog.rrn = :rrn)"
            + "and (:transaction is null or walletGeneralLedger.transactionName = :transaction)"

            + "and ((:transmissionDateFrom is null or :transmissionDateTo is null) or "
            + "walletGeneralLedger.transmissionDateTime between :transmissionDateFrom and :transmissionDateTo)"

//            + "and (:transmissionDateFrom is null  or walletGeneralLedger.transmissionDateTime >= :transmissionDateFrom)"
//            + "and (:transmissionDateTo is null  or walletGeneralLedger.transmissionDateTime < :transmissionDateTo)"

            + "and (:debitAccount is null or walletGeneralLedger.debitAccount in " +
            "(select cmsAccount from CMSAccount cmsAccount where (:debitAccount is null or cmsAccount.AccountNumber = :debitAccount)))"

            + "and (:creditAccount is null or walletGeneralLedger.creditAccount in " +
            "(select cmsAccount from CMSAccount cmsAccount where (:creditAccount is null or cmsAccount.AccountNumber = :creditAccount)))"

    )Integer countFindByFilterCriteria(@Param("rrn") String rrn,
                                                    @Param("debitAccount") String debitAccount,
                                                    @Param("creditAccount") String creditAccount,
                                                    @Param("transaction") String transaction,
                                                    @Param("transmissionDateFrom") String transmissionDateFrom,
                                                    @Param("transmissionDateTo") String transmissionDateTo
//                                                    ,Pageable sort

    );



}
