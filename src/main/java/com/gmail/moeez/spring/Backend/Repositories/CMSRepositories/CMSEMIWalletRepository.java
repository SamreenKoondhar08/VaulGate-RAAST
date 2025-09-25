package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMICustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMIWallet;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CMSEMIWalletRepository extends JpaRepository<CMSEMIWallet, Long> {

    @Query("select cmsEMIWallet from CMSEMIWallet cmsEMIWallet where cmsEMIWallet.cmsemiCustomer=:cmsCustomer ")
    CMSEMIWallet findByCustomer(@Param("cmsCustomer") CMSCustomer cmsCustomer);

    @Query("select cmsEMIWallet from CMSEMIWallet cmsEMIWallet ")
    List<CMSEMIWallet> findAll();

    @Query("select cmsEMIWallet from CMSEMIWallet cmsEMIWallet " +
            "WHERE" +
            " (:cmsemiCustomer is null or cmsEMIWallet.cmsemiCustomer = :cmsemiCustomer)" +
            "and (:cmsProduct is null or cmsEMIWallet.cmsProduct =:cmsProduct)" +
            "and (:accountTitle is null or cmsEMIWallet.accountTitle like concat('%', :accountTitle, '%'))" +
            "and (:accountNumber is null or cmsEMIWallet.accountNumber = :accountNumber)" +
            "and (:cnic is null or cmsEMIWallet.cmsemiCustomer.cnic = :cnic)" +
            "order by cmsEMIWallet.id desc "
    )
    List<CMSEMIWallet> findByFilterCriteria(
            @Param("cmsemiCustomer") CMSEMICustomer cmsemiCustomer,
            @Param("cmsProduct") CMSProduct cmsProduct,
            @Param("accountTitle") String accountTitle,
            @Param("accountNumber") String accountNumber,
            @Param("cnic") String cnic,
            Pageable sort
    );

    @Query("select count(cmsEMIWallet) from CMSEMIWallet cmsEMIWallet " +
            "WHERE" +
            " (:cmsemiCustomer is null or cmsEMIWallet.cmsemiCustomer = :cmsemiCustomer)" +
            "and (:cmsProduct is null or cmsEMIWallet.cmsProduct =:cmsProduct)" +
            "and (:accountTitle is null or cmsEMIWallet.accountTitle like concat('%', :accountTitle, '%'))" +
            "and (:accountNumber is null or cmsEMIWallet.accountNumber = :accountNumber)" +
            "and (:cnic is null or cmsEMIWallet.cmsemiCustomer.cnic = :cnic)" +
            "order by cmsEMIWallet.id desc "

    )
    Integer countFindByFilterCriteria(
            @Param("cmsemiCustomer") CMSEMICustomer cmsemiCustomer,
            @Param("cmsProduct") CMSProduct cmsProduct,
            @Param("accountTitle") String accountTitle,
            @Param("accountNumber") String accountNumber,
            @Param("cnic") String cnic
    );


    Integer countDistinctByAccountNumber(@Param("accountNumber")String accountNumber);



    //For Dropdown Purposes
    @Query("select cmsemiWallet from CMSEMIWallet cmsemiWallet " +
            " where (:accountNumberOrAccountTitle is null or lower(cmsemiWallet.accountTitle) like lower(concat('%', :accountNumberOrAccountTitle, '%'))" +
//            "or cmsemiWallet.accountNumber = :accountNumberOrAccountTitle " +
            ")"
            )
    List<CMSEMIWallet> findAllCMSEMIWallet(@Param("accountNumberOrAccountTitle")String accountNumberOrAccountTitle, Pageable pageable);

    @Query("select count(cmsemiWallet) from CMSEMIWallet cmsemiWallet " +
            " where (:accountNumberOrAccountTitle is null or lower(cmsemiWallet.accountTitle) like lower(concat('%', :accountNumberOrAccountTitle, '%'))" +
//            "or cmsemiWallet.accountNumber = :accountNumberOrAccountTitle " +
            ")"
    )
    Integer countAllBy(@Param("accountNumberOrAccountTitle")String accountNumberOrAccountTitle);

}
