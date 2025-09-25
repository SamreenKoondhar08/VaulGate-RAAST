package com.gmail.moeez.spring.Backend.RepositoryImplementations.WalletGeneralLedger;

import com.gmail.moeez.spring.Backend.Models.Wallet.WalletGeneralLedger;
import com.gmail.moeez.spring.Backend.Repositories.WalletRepositories.WalletGeneralLedgerRepository;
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
public class WalletGeneralLedgerImplementation{

    @Autowired
    private WalletGeneralLedgerRepository walletGeneralLedgerRepository;

//    @Autowired
//    private TransactionCodeRepository transactionCodeRepository;

    public WalletGeneralLedgerImplementation() {
    }

    public WalletGeneralLedgerImplementation(WalletGeneralLedgerRepository walletGeneralLedgerRepository) {
        this.walletGeneralLedgerRepository = walletGeneralLedgerRepository;
    }
//    public WalletGeneralLedgerImplementation(TransactionCodeRepository transactionCodeRepository) {
//        this.transactionCodeRepository = transactionCodeRepository;
//    }

//    public WalletGeneralLedgerImplementation(WalletGeneralLedgerRepository walletGeneralLedgerRepository, TransactionCodeRepository transactionCodeRepository) {
//        this.walletGeneralLedgerRepository = walletGeneralLedgerRepository;
//        this.transactionCodeRepository = transactionCodeRepository;
//    }

//    public List<WalletGeneralLedger> findWalletLedgerByFilterCriteria(WalletGeneralLedgerCriteria walletGeneralLedgerCriteria, Integer offset, Integer limit){
    public List<WalletGeneralLedger> findWalletLedgerByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("rrn") String rrn,
            @Param("debitAccount") String debitAccount,
            @Param("creditAccount") String creditAccount,
//          @Param("merchant") String merchant,
            @Param("transaction") String transaction,
            @Param("transmissionDateFrom") String transmissionDateFrom,
            @Param("transmissionDateTo") String transmissionDateTo
            ){


        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(orders));
//        Pageable pageable = new OffsetBasedPageRequest(offset, 10, Sort.by(orders));
        return this.walletGeneralLedgerRepository.findByFilterCriteria(
                rrn,
                debitAccount,
                creditAccount,
                transaction,
                transmissionDateFrom,
                transmissionDateTo
                ,pageable
        );

    }

    public Integer countFindWalletLedgerByFilterCriteria(
            @Param("rrn") String rrn,
            @Param("debitAccount") String debitAccount,
            @Param("creditAccount") String creditAccount,
            @Param("transaction") String transaction,
            @Param("transmissionDateFrom") String transmissionDateFrom,
            @Param("transmissionDateTo") String transmissionDateTo
    ){
        return this.walletGeneralLedgerRepository.countFindByFilterCriteria(
                rrn,
                debitAccount,
                creditAccount,
                transaction,
                transmissionDateFrom,
                transmissionDateTo
        );

    }




//    public List<TransactionCode> findAllTransactionCode(){
//        return this.transactionCodeRepository.findAllCUSTOMER(Sort.by(Sort.Direction.ASC, "id"));
//    }



}
