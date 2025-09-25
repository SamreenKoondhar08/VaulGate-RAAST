package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMICustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSWalletBalanceLog;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CMSWalletBalanceLogRepository extends JpaRepository<CMSWalletBalanceLog, Long> {

    @Query("select cmsWalletBalanceLog from CMSWalletBalanceLog cmsWalletBalanceLog ")
    List<CMSWalletBalanceLog> findAll();

    @Query("select cmsWalletBalanceLog from CMSWalletBalanceLog cmsWalletBalanceLog "
            + "WHERE"
            + " (:account is null or cmsWalletBalanceLog.account.AccountNumber = :account)"
            + "and (:linkedAccount is null or (cmsWalletBalanceLog.linkedAccount = (select cmsLinkedAccount from CMSLinkedAccount cmsLinkedAccount where cmsLinkedAccount.AccountNumber = :linkedAccount)))"
            + "and (:emiWallet is null or (cmsWalletBalanceLog.emiWallet = (select emiWallet from CMSEMIWallet emiWallet where emiWallet.accountNumber = :emiWallet)))"
            + "and (:rrn is null or cmsWalletBalanceLog.transactionLog.rrn = :rrn)"
            + "and (:channel is null or cmsWalletBalanceLog.channel = :channel)"
    )
    List<CMSWalletBalanceLog> findByFilterCriteria(
            @Param("account") String account,
            @Param("linkedAccount") String linkedAccount,
            @Param("emiWallet") String emiWallet,
            @Param("rrn") String rrn,
            @Param("channel") ChannelUI channel,
            Pageable sort
    );

    @Query("select count(cmsWalletBalanceLog) from CMSWalletBalanceLog cmsWalletBalanceLog "
            + "WHERE"
            + " (:account is null or cmsWalletBalanceLog.account.AccountNumber = :account)"
            + "and (:linkedAccount is null or (cmsWalletBalanceLog.linkedAccount = (select cmsLinkedAccount from CMSLinkedAccount cmsLinkedAccount where cmsLinkedAccount.AccountNumber = :linkedAccount)))"
            + "and (:emiWallet is null or (cmsWalletBalanceLog.emiWallet = (select emiWallet from CMSEMIWallet emiWallet where emiWallet.accountNumber = :emiWallet)))"
            + "and (:rrn is null or cmsWalletBalanceLog.transactionLog.rrn = :rrn)"
            + "and (:channel is null or cmsWalletBalanceLog.channel = :channel)"
    )
    Integer countFindByFilterCriteria(
            @Param("account") String account,
            @Param("linkedAccount") String linkedAccount,
            @Param("emiWallet") String emiWallet,
            @Param("rrn") String rrn,
            @Param("channel") ChannelUI channel
    );


}
